package com.expedia.bookings.androidcommon.utils;

import android.content.Context;
import android.os.Build;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.utils.Constants;

/* loaded from: classes3.dex */
public class DebugUtils {
    private static void addBuildInfo(StringBuilder sb4, String str, String str2) {
        if (str2 == null || str2.length() <= 0) {
            return;
        }
        sb4.append(str);
        sb4.append(": ");
        sb4.append(str2);
        sb4.append("\n");
    }

    public static String getBuildInfo() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("BUILD INFO:\n");
        addBuildInfo(sb4, "MODEL", Build.MODEL);
        addBuildInfo(sb4, "RELEASE VERSION", Build.VERSION.RELEASE);
        addBuildInfo(sb4, "ID", Build.ID);
        addBuildInfo(sb4, "FINGERPRINT", Build.FINGERPRINT);
        return sb4.toString().trim();
    }

    public static boolean isLegacyBrand(BuildConfigProvider buildConfigProvider) {
        return buildConfigProvider.getFlavor().equals(Constants.HOMEAWAY_FLAVOR);
    }

    public static boolean isLogEnablerInstalled(Context context) {
        try {
            return context.getPackageManager().checkSignatures(context.getPackageName(), "com.mobiata.logger") == 0;
        } catch (Exception e14) {
            Log.m40557e(Params.LOGGING_TAG, "Could not determine if log enabler is installed.", e14);
            return false;
        }
    }

    public static boolean isVrboBrand(BuildConfigProvider buildConfigProvider) {
        return buildConfigProvider.getFlavor().equals("vrbo");
    }

    public static void sleep(long j14) throws InterruptedException {
        try {
            Thread.sleep(j14);
        } catch (InterruptedException e14) {
            Log.m40571w("Wow, we were actually interrupted during a sleep...", e14);
        }
    }
}
