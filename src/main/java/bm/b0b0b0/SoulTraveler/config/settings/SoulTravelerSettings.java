package bm.b0b0b0.SoulTraveler.config.settings;

import bm.b0b0b0.SoulTraveler.model.CurrencyType;
import net.elytrium.serializer.annotations.Comment;
import net.elytrium.serializer.annotations.CommentValue;
import net.elytrium.serializer.annotations.NewLine;
import net.elytrium.serializer.language.object.YamlSerializable;

import java.nio.file.Path;

public class SoulTravelerSettings extends YamlSerializable {

    @Comment({@CommentValue("Локаль по умолчанию (файл lang/<locale>.yml)")})
    public String defaultLocale = "ru";

    @NewLine
    @Comment({@CommentValue("Permission на открытие магазина")})
    public String openPermission = "soultraveler.open";

    @Comment({@CommentValue("Permission на /wanderer reload")})
    public String reloadPermission = "soultraveler.admin.reload";

    @NewLine
    @Comment({@CommentValue("Валюта по умолчанию: VAULT или PLAYER_POINTS")})
    public CurrencyType defaultCurrency = CurrencyType.PLAYER_POINTS;

    @Comment({@CommentValue("Если PLAYER_POINTS недоступен — использовать Vault")})
    public boolean fallbackToVault = false;

    @NewLine
    @Comment({@CommentValue("Символ монет Vault в GUI")})
    public String vaultCurrencySymbol = "◎";

    @Comment({@CommentValue("Символ осколков PlayerPoints в GUI")})
    public String playerPointsCurrencySymbol = "◆";

    @NewLine
    @Comment({@CommentValue("Интервал смены товаров (секунды). 21600 = 6 часов")})
    public long rotationIntervalSeconds = 21_600L;

    public SoulTravelerSettings(Path path) {
        super(path, SoulTravelerSerializerConfig.INSTANCE);
    }
}
