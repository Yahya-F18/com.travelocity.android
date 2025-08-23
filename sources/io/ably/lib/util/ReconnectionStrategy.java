package io.ably.lib.util;

/* loaded from: classes11.dex */
public class ReconnectionStrategy {
    private static float getBackoffCoefficient(int i14) {
        return Math.min((i14 + 2) / 3.0f, 2.0f);
    }

    private static double getJitterCoefficient() {
        return 1.0d - (Math.random() * 0.2d);
    }

    public static int getRetryTime(long j14, int i14) {
        return Double.valueOf(j14 * getJitterCoefficient() * getBackoffCoefficient(i14)).intValue();
    }
}
