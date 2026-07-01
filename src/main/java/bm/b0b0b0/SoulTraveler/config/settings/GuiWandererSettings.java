package bm.b0b0b0.SoulTraveler.config.settings;

import net.elytrium.serializer.annotations.Comment;
import net.elytrium.serializer.annotations.CommentValue;
import net.elytrium.serializer.annotations.NewLine;
import net.elytrium.serializer.language.object.YamlSerializable;

import java.nio.file.Path;
import java.util.List;

public class GuiWandererSettings extends YamlSerializable {

    @Comment({@CommentValue("Размер инвентаря (кратно 9, макс 54)")})
    public int size = 54;

    @NewLine
    @Comment({@CommentValue("Слоты панелей: ряд 10,12,14,16 — шахматно 20,22,24 и 28,30,32,34")})
    public List<Integer> offerSlots = List.of(
            10, 12, 14, 16,
            20, 22, 24,
            28, 30, 32, 34
    );

    @NewLine
    @Comment({@CommentValue("Заполнитель пустых слотов")})
    public String fillerMaterial = "BLACK_STAINED_GLASS_PANE";

    @Comment({@CommentValue("Стеклянная панель до раскрытия скидки")})
    public String glassMaterial = "PURPLE_STAINED_GLASS_PANE";

    @Comment({@CommentValue("Панель после покупки слота")})
    public String soldMaterial = "GRAY_STAINED_GLASS_PANE";

    @NewLine
    @Comment({@CommentValue("Инфо-кнопка внизу по центру (слот 49 в сетке 6x9)")})
    public int infoSlot = 49;

    @Comment({@CommentValue("Материал инфо-кнопки")})
    public String infoMaterial = "SOUL_LANTERN";

    public GuiWandererSettings(Path path) {
        super(path, SoulTravelerSerializerConfig.INSTANCE);
    }
}
