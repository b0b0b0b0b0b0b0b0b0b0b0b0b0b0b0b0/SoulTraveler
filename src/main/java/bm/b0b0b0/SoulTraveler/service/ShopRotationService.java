package bm.b0b0b0.SoulTraveler.service;

import bm.b0b0b0.SoulTraveler.config.PluginConfig;
import bm.b0b0b0.SoulTraveler.gui.WandererShopMenu;
import bm.b0b0b0.SoulTraveler.model.RotationSnapshot;
import bm.b0b0b0.SoulTraveler.repository.RotationRepository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public final class ShopRotationService {

    private final PluginConfig pluginConfig;
    private final RotationRepository rotationRepository;
    private final Set<WandererShopMenu> openMenus = ConcurrentHashMap.newKeySet();

    private List<String> currentOfferIds = List.of();
    private long nextRotationAtMillis;

    public ShopRotationService(PluginConfig pluginConfig, RotationRepository rotationRepository) {
        this.pluginConfig = pluginConfig;
        this.rotationRepository = rotationRepository;
    }

    public void initialize() {
        int offerCount = requiredOfferCount();
        Optional<RotationSnapshot> saved = rotationRepository.load()
                .filter(snapshot -> snapshot.offerItemIds().size() == offerCount);

        if (saved.isPresent() && System.currentTimeMillis() < saved.get().nextRotationAtMillis()) {
            currentOfferIds = List.copyOf(saved.get().offerItemIds());
            nextRotationAtMillis = saved.get().nextRotationAtMillis();
            return;
        }
        rotate();
    }

    public void rotate() {
        List<String> catalogIds = new ArrayList<>(pluginConfig.items().keySet());
        int offerCount = requiredOfferCount();
        if (catalogIds.isEmpty()) {
            currentOfferIds = List.of();
            nextRotationAtMillis = System.currentTimeMillis() + rotationIntervalMillis();
            persist();
            return;
        }

        Collections.shuffle(catalogIds);
        if (catalogIds.size() >= offerCount) {
            currentOfferIds = List.copyOf(catalogIds.subList(0, offerCount));
        } else {
            List<String> picked = new ArrayList<>(offerCount);
            for (int index = 0; index < offerCount; index++) {
                picked.add(catalogIds.get(index % catalogIds.size()));
            }
            currentOfferIds = List.copyOf(picked);
        }

        nextRotationAtMillis = System.currentTimeMillis() + rotationIntervalMillis();
        persist();
    }

    public boolean tick() {
        if (currentOfferIds.isEmpty()) {
            rotate();
            notifyRotation();
            return true;
        }
        if (System.currentTimeMillis() < nextRotationAtMillis) {
            refreshInfoSlots();
            return false;
        }
        rotate();
        notifyRotation();
        return true;
    }

    public String itemIdForOfferIndex(int index) {
        if (index < 0 || index >= currentOfferIds.size()) {
            return "";
        }
        return currentOfferIds.get(index);
    }

    public long millisUntilRotation() {
        return Math.max(0L, nextRotationAtMillis - System.currentTimeMillis());
    }

    public void registerOpenMenu(WandererShopMenu menu) {
        openMenus.add(menu);
    }

    public void unregisterOpenMenu(WandererShopMenu menu) {
        openMenus.remove(menu);
    }

    private void notifyRotation() {
        for (WandererShopMenu menu : openMenus) {
            menu.onRotationChanged();
        }
    }

    private void refreshInfoSlots() {
        for (WandererShopMenu menu : openMenus) {
            menu.refreshInfoSlot();
        }
    }

    private void persist() {
        rotationRepository.save(new RotationSnapshot(currentOfferIds, nextRotationAtMillis));
    }

    private int requiredOfferCount() {
        return pluginConfig.wandererGui().offerSlots.size();
    }

    private long rotationIntervalMillis() {
        long seconds = pluginConfig.settings().rotationIntervalSeconds;
        return Math.max(60L, seconds) * 1000L;
    }
}
