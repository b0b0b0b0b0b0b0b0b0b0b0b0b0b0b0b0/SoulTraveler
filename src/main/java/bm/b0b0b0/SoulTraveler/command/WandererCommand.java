package bm.b0b0b0.SoulTraveler.command;

import bm.b0b0b0.SoulTraveler.config.PluginConfig;
import bm.b0b0b0.SoulTraveler.config.SerializedConfigReloader;
import bm.b0b0b0.SoulTraveler.gui.WandererGuiFactory;
import bm.b0b0b0.SoulTraveler.service.MessageService;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public final class WandererCommand implements CommandExecutor {

    private final PluginConfig pluginConfig;
    private final WandererGuiFactory wandererGuiFactory;
    private final MessageService messageService;
    private final SerializedConfigReloader configReloader;

    public WandererCommand(
            PluginConfig pluginConfig,
            WandererGuiFactory wandererGuiFactory,
            MessageService messageService,
            SerializedConfigReloader configReloader
    ) {
        this.pluginConfig = pluginConfig;
        this.wandererGuiFactory = wandererGuiFactory;
        this.messageService = messageService;
        this.configReloader = configReloader;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length > 0 && args[0].equalsIgnoreCase("reload")) {
            if (!sender.hasPermission(pluginConfig.reloadPermission())) {
                send(sender, "messages.no_permission");
                return true;
            }
            configReloader.reload();
            send(sender, "messages.reload_success");
            return true;
        }

        if (!(sender instanceof Player player)) {
            send(sender, "messages.player_only");
            return true;
        }
        if (!player.hasPermission(pluginConfig.openPermission())) {
            send(player, "messages.no_permission");
            return true;
        }
        wandererGuiFactory.open(player);
        return true;
    }

    private void send(CommandSender sender, String path) {
        String locale = sender instanceof Player player
                ? resolveLocale(player.locale().toLanguageTag())
                : pluginConfig.defaultLocale();
        MessageService.PlayerLocale playerLocale = new MessageService.PlayerLocale(locale);
        sender.sendMessage(messageService.component(playerLocale, path));
    }

    private String resolveLocale(String tag) {
        if (tag != null && tag.toLowerCase().startsWith("ru")) {
            return "ru";
        }
        if (tag != null && tag.toLowerCase().startsWith("en")) {
            return "en";
        }
        return pluginConfig.defaultLocale();
    }
}
