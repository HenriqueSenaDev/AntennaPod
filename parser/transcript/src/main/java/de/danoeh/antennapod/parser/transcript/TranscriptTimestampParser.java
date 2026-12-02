package de.danoeh.antennapod.parser.transcript;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

final class TranscriptTimestampParser {
    private TranscriptTimestampParser() {
    }

    static long parse(String timestamp, Pattern pattern) {
        Matcher matcher = pattern.matcher(timestamp);
        if (!matcher.matches()) {
            return -1;
        }
        String hourGroup = matcher.group(1);
        long hours = hourGroup == null || hourGroup.isEmpty() ? 0 : Integer.parseInt(hourGroup);
        long minutes = Integer.parseInt(matcher.group(2));
        long seconds = Integer.parseInt(matcher.group(3));
        long milliseconds = Integer.parseInt(matcher.group(4));
        return (hours * 60 * 60 * 1000) + (minutes * 60 * 1000) + (seconds * 1000) + milliseconds;
    }
}
