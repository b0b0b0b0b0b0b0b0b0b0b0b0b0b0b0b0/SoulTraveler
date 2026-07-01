package bm.b0b0b0.SoulTraveler.service;

public final class DurationFormatter {

    private final MessageService messageService;

    public DurationFormatter(MessageService messageService) {
        this.messageService = messageService;
    }

    public String formatRemaining(long millis, MessageService.PlayerLocale locale) {
        long totalSeconds = Math.max(0L, millis / 1000L);
        long hours = totalSeconds / 3600L;
        long minutes = (totalSeconds % 3600L) / 60L;
        long seconds = totalSeconds % 60L;

        if (hours > 0L) {
            return messageService.string(
                    locale,
                    "gui.wanderer.info.time_hours",
                    java.util.Map.of(
                            "hours", String.valueOf(hours),
                            "minutes", twoDigits(minutes),
                            "seconds", twoDigits(seconds)
                    )
            );
        }
        if (minutes > 0L) {
            return messageService.string(
                    locale,
                    "gui.wanderer.info.time_minutes",
                    java.util.Map.of(
                            "minutes", String.valueOf(minutes),
                            "seconds", twoDigits(seconds)
                    )
            );
        }
        return messageService.string(
                locale,
                "gui.wanderer.info.time_seconds",
                java.util.Map.of("seconds", String.valueOf(seconds))
        );
    }

    private String twoDigits(long value) {
        return value < 10L ? "0" + value : String.valueOf(value);
    }
}
