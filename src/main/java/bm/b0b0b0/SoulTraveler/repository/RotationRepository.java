package bm.b0b0b0.SoulTraveler.repository;

import bm.b0b0b0.SoulTraveler.model.RotationSnapshot;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public final class RotationRepository {

    private final Path file;

    public RotationRepository(JavaPlugin plugin) {
        this.file = plugin.getDataFolder().toPath().resolve("rotation.yml");
    }

    public Optional<RotationSnapshot> load() {
        if (!Files.exists(file)) {
            return Optional.empty();
        }
        YamlConfiguration yaml = YamlConfiguration.loadConfiguration(file.toFile());
        List<String> offerIds = yaml.getStringList("offer-ids");
        if (offerIds.isEmpty()) {
            return Optional.empty();
        }
        long nextRotationAt = yaml.getLong("next-rotation-at", 0L);
        return Optional.of(new RotationSnapshot(List.copyOf(offerIds), nextRotationAt));
    }

    public void save(RotationSnapshot snapshot) {
        try {
            Files.createDirectories(file.getParent());
        } catch (IOException exception) {
            throw new IllegalStateException("Не удалось создать папку плагина", exception);
        }
        YamlConfiguration yaml = new YamlConfiguration();
        yaml.set("offer-ids", new ArrayList<>(snapshot.offerItemIds()));
        yaml.set("next-rotation-at", snapshot.nextRotationAtMillis());
        try {
            yaml.save(file.toFile());
        } catch (IOException exception) {
            throw new IllegalStateException("Не удалось сохранить rotation.yml", exception);
        }
    }
}
