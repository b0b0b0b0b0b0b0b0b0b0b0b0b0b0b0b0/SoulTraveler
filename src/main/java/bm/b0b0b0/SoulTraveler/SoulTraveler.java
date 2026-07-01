package bm.b0b0b0.SoulTraveler;

import bm.b0b0b0.SoulTraveler.command.WandererCommand;
import bm.b0b0b0.SoulTraveler.config.ConfigurationLoader;
import bm.b0b0b0.SoulTraveler.config.PluginConfig;
import bm.b0b0b0.SoulTraveler.config.SerializedConfigReloader;
import bm.b0b0b0.SoulTraveler.economy.CurrencyFormatter;
import bm.b0b0b0.SoulTraveler.economy.EconomyService;
import bm.b0b0b0.SoulTraveler.economy.PlayerPointsEconomyProvider;
import bm.b0b0b0.SoulTraveler.economy.VaultEconomyProvider;
import bm.b0b0b0.SoulTraveler.gui.WandererGuiFactory;
import bm.b0b0b0.SoulTraveler.lang.LangLoader;
import bm.b0b0b0.SoulTraveler.listener.RotationTicker;
import bm.b0b0b0.SoulTraveler.listener.WandererGuiListener;
import bm.b0b0b0.SoulTraveler.repository.RotationRepository;
import bm.b0b0b0.SoulTraveler.service.DiscountService;
import bm.b0b0b0.SoulTraveler.service.DurationFormatter;
import bm.b0b0b0.SoulTraveler.service.ItemStackFactory;
import bm.b0b0b0.SoulTraveler.service.MessageService;
import bm.b0b0b0.SoulTraveler.service.ShopRotationService;
import bm.b0b0b0.SoulTraveler.service.ShopService;
import org.bukkit.plugin.java.JavaPlugin;

public final class SoulTraveler extends JavaPlugin {

    private RotationTicker rotationTicker;

    @Override
    public void onEnable() {
        ConfigurationLoader configurationLoader = new ConfigurationLoader(this);
        configurationLoader.load();

        LangLoader langLoader = new LangLoader(this);
        langLoader.load();

        PluginConfig pluginConfig = new PluginConfig(configurationLoader);
        MessageService messageService = new MessageService(pluginConfig, langLoader);
        CurrencyFormatter currencyFormatter = new CurrencyFormatter(pluginConfig);

        VaultEconomyProvider vaultEconomyProvider = new VaultEconomyProvider();
        PlayerPointsEconomyProvider playerPointsEconomyProvider = new PlayerPointsEconomyProvider();
        EconomyService economyService = new EconomyService(
                pluginConfig,
                currencyFormatter,
                vaultEconomyProvider,
                playerPointsEconomyProvider
        );
        economyService.hook();

        RotationRepository rotationRepository = new RotationRepository(this);
        ShopRotationService shopRotationService = new ShopRotationService(pluginConfig, rotationRepository);
        shopRotationService.initialize();

        DiscountService discountService = new DiscountService();
        ItemStackFactory itemStackFactory = new ItemStackFactory(messageService);
        DurationFormatter durationFormatter = new DurationFormatter(messageService);
        ShopService shopService = new ShopService(
                pluginConfig,
                discountService,
                economyService,
                messageService,
                itemStackFactory,
                shopRotationService
        );
        WandererGuiFactory wandererGuiFactory = new WandererGuiFactory(
                pluginConfig,
                shopService,
                messageService,
                economyService,
                itemStackFactory,
                shopRotationService,
                durationFormatter
        );

        SerializedConfigReloader configReloader = new SerializedConfigReloader(
                this,
                configurationLoader,
                langLoader,
                messageService
        );

        getServer().getPluginManager().registerEvents(new WandererGuiListener(shopRotationService), this);
        getCommand("wanderer").setExecutor(new WandererCommand(
                pluginConfig,
                wandererGuiFactory,
                messageService,
                configReloader
        ));

        rotationTicker = new RotationTicker(shopRotationService);
        rotationTicker.start(this);

        getLogger().info("Призрачный странник готов.");
    }

    @Override
    public void onDisable() {
        if (rotationTicker != null) {
            rotationTicker.cancel();
        }
    }
}
