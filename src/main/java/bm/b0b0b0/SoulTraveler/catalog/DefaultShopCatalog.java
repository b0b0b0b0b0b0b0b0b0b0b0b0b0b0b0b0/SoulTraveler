package bm.b0b0b0.SoulTraveler.catalog;

import bm.b0b0b0.SoulTraveler.config.settings.ShopItemSettings;
import bm.b0b0b0.SoulTraveler.model.CurrencyType;

import java.util.LinkedHashMap;
import java.util.Map;

public final class DefaultShopCatalog {

    private DefaultShopCatalog() {
    }

    public static Map<String, ShopItemSettings> create() {
        Map<String, ShopItemSettings> items = new LinkedHashMap<>();

        put(items, "netherite_sword", "NETHERITE_SWORD", 1, 22, CurrencyType.PLAYER_POINTS);
        put(items, "netherite_pickaxe", "NETHERITE_PICKAXE", 1, 24, CurrencyType.PLAYER_POINTS);
        put(items, "netherite_axe", "NETHERITE_AXE", 1, 21, CurrencyType.PLAYER_POINTS);
        put(items, "netherite_shovel", "NETHERITE_SHOVEL", 1, 14, CurrencyType.PLAYER_POINTS);
        put(items, "netherite_helmet", "NETHERITE_HELMET", 1, 28, CurrencyType.PLAYER_POINTS);
        put(items, "netherite_chestplate", "NETHERITE_CHESTPLATE", 1, 38, CurrencyType.PLAYER_POINTS);
        put(items, "netherite_leggings", "NETHERITE_LEGGINGS", 1, 32, CurrencyType.PLAYER_POINTS);
        put(items, "netherite_boots", "NETHERITE_BOOTS", 1, 26, CurrencyType.PLAYER_POINTS);

        put(items, "elytra_phantom", "ELYTRA", 1, 48, CurrencyType.PLAYER_POINTS);
        put(items, "totem_ghost", "TOTEM_OF_UNDYING", 1, 30, CurrencyType.PLAYER_POINTS);
        put(items, "beacon_soul", "BEACON", 1, 34, CurrencyType.PLAYER_POINTS);
        put(items, "trident_abyss", "TRIDENT", 1, 33, CurrencyType.PLAYER_POINTS);
        put(items, "mace_crusher", "MACE", 1, 40, CurrencyType.PLAYER_POINTS);

        put(items, "netherite_block_crate", "NETHERITE_BLOCK", 8, 46, CurrencyType.PLAYER_POINTS);
        put(items, "emerald_block_crate", "EMERALD_BLOCK", 64, 27, CurrencyType.PLAYER_POINTS);
        put(items, "diamond_block_crate", "DIAMOND_BLOCK", 64, 25, CurrencyType.PLAYER_POINTS);
        put(items, "gold_block_crate", "GOLD_BLOCK", 64, 15, CurrencyType.PLAYER_POINTS);
        put(items, "ancient_debris_bundle", "ANCIENT_DEBRIS", 32, 26, CurrencyType.PLAYER_POINTS);
        put(items, "netherite_ingot_bundle", "NETHERITE_INGOT", 16, 23, CurrencyType.PLAYER_POINTS);

        put(items, "dragon_egg", "DRAGON_EGG", 1, 50, CurrencyType.PLAYER_POINTS);
        put(items, "nether_star_bundle", "NETHER_STAR", 8, 24, CurrencyType.PLAYER_POINTS);
        put(items, "dragon_head", "DRAGON_HEAD", 1, 20, CurrencyType.PLAYER_POINTS);
        put(items, "wither_skull_trio", "WITHER_SKELETON_SKULL", 3, 17, CurrencyType.PLAYER_POINTS);
        put(items, "end_crystal_bundle", "END_CRYSTAL", 16, 18, CurrencyType.PLAYER_POINTS);
        put(items, "dragon_breath_bundle", "DRAGON_BREATH", 32, 15, CurrencyType.PLAYER_POINTS);

        put(items, "enchanted_golden_apple_crate", "ENCHANTED_GOLDEN_APPLE", 16, 20, CurrencyType.PLAYER_POINTS);
        put(items, "golden_apple_crate", "GOLDEN_APPLE", 64, 11, CurrencyType.PLAYER_POINTS);
        put(items, "heart_of_the_sea_bundle", "HEART_OF_THE_SEA", 8, 14, CurrencyType.PLAYER_POINTS);
        put(items, "conduit_abyssal", "CONDUIT", 1, 22, CurrencyType.PLAYER_POINTS);
        put(items, "sponge_bundle", "SPONGE", 16, 9, CurrencyType.PLAYER_POINTS);

        put(items, "echo_shard_bundle", "ECHO_SHARD", 32, 16, CurrencyType.PLAYER_POINTS);
        put(items, "recovery_compass", "RECOVERY_COMPASS", 1, 12, CurrencyType.PLAYER_POINTS);
        put(items, "heavy_core", "HEAVY_CORE", 1, 36, CurrencyType.PLAYER_POINTS);
        put(items, "breeze_rod_bundle", "BREEZE_ROD", 16, 15, CurrencyType.PLAYER_POINTS);
        put(items, "trial_key_bundle", "TRIAL_KEY", 32, 13, CurrencyType.PLAYER_POINTS);
        put(items, "ominous_trial_key_bundle", "OMINOUS_TRIAL_KEY", 16, 21, CurrencyType.PLAYER_POINTS);
        put(items, "netherite_upgrade_bundle", "NETHERITE_UPGRADE_SMITHING_TEMPLATE", 8, 11, CurrencyType.PLAYER_POINTS);

        put(items, "shulker_box_phantom", "SHULKER_BOX", 1, 9, CurrencyType.PLAYER_POINTS);
        put(items, "ender_chest_token", "ENDER_CHEST", 1, 7, CurrencyType.PLAYER_POINTS);
        put(items, "spawner_relic", "SPAWNER", 1, 45, CurrencyType.PLAYER_POINTS);

        put(items, "music_disc_otherside", "MUSIC_DISC_OTHERSIDE", 1, 42, CurrencyType.PLAYER_POINTS);
        put(items, "music_disc_pigstep", "MUSIC_DISC_PIGSTEP", 1, 35, CurrencyType.PLAYER_POINTS);
        put(items, "music_disc_5", "MUSIC_DISC_5", 1, 31, CurrencyType.PLAYER_POINTS);
        put(items, "music_disc_relic", "MUSIC_DISC_RELIC", 1, 28, CurrencyType.PLAYER_POINTS);
        put(items, "goat_horn_soul", "GOAT_HORN", 1, 13, CurrencyType.PLAYER_POINTS);

        put(items, "amethyst_shard_bundle", "AMETHYST_SHARD", 64, 6, CurrencyType.PLAYER_POINTS);
        put(items, "pearlescent_froglight_bundle", "PEARLESCENT_FROGLIGHT", 16, 11, CurrencyType.PLAYER_POINTS);
        put(items, "sculk_catalyst_bundle", "SCULK_CATALYST", 8, 14, CurrencyType.PLAYER_POINTS);
        put(items, "reinforced_deepslate_bundle", "REINFORCED_DEEPSLATE", 32, 16, CurrencyType.PLAYER_POINTS);
        put(items, "experience_bottle_crate", "EXPERIENCE_BOTTLE", 64, 5, CurrencyType.PLAYER_POINTS);
        put(items, "ghast_tear_bundle", "GHAST_TEAR", 16, 7, CurrencyType.PLAYER_POINTS);
        put(items, "blaze_rod_bundle", "BLAZE_ROD", 64, 8, CurrencyType.PLAYER_POINTS);
        put(items, "nether_wart_bundle", "NETHER_WART", 64, 4, CurrencyType.PLAYER_POINTS);

        put(items, "copper_bulb_lux", "EXPOSED_COPPER_BULB", 32, 5, CurrencyType.PLAYER_POINTS);
        put(items, "gilded_blackstone_bundle", "GILDED_BLACKSTONE", 64, 6, CurrencyType.PLAYER_POINTS);
        put(items, "soul_lantern_bundle", "SOUL_LANTERN", 64, 3, CurrencyType.PLAYER_POINTS);

        return items;
    }

    private static void put(
            Map<String, ShopItemSettings> items,
            String id,
            String material,
            int amount,
            double basePrice,
            CurrencyType currency
    ) {
        ShopItemSettings settings = new ShopItemSettings();
        settings.material = material;
        settings.amount = amount;
        settings.basePrice = basePrice;
        settings.currency = currency;
        items.put(id, settings);
    }
}
