package com.kernotec.chatbootwp.common.util;

import java.time.Instant;

public class TimestampUtil {

    public static long getHourAsSeconds(long hour) {
        return hour * 3600;
    }

    public static long getCurrentTimestamp() {
        return Instant.now()
            .getEpochSecond();
    }
}
