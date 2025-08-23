package com.qualtrics.digital.resolvers;

import android.util.Log;
import com.qualtrics.digital.DurationTimer;

/* loaded from: classes11.dex */
public class TimeSpentInAppResolver {
    private static DurationTimer durationTimer = DurationTimer.instance();

    public boolean evaluateTimeSpentInApp(String str, String str2) throws NumberFormatException {
        try {
            long j14 = Long.parseLong(str2);
            str.getClass();
            if (str.equals("GT")) {
                return durationTimer.getElapsedSeconds() > j14;
            }
            if (str.equals("LT")) {
                return durationTimer.getElapsedSeconds() < j14;
            }
            Log.e("Qualtrics", "Error, unexpected variable operator: " + str);
            return false;
        } catch (Exception unused) {
            Log.e("Qualtrics", "Error, unexpected rightValue: " + str2);
            return false;
        }
    }
}
