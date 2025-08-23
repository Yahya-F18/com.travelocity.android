package com.appsflyer.internal;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFg1uSDK;
import com.expedia.bookings.utils.BranchConstants;

/* loaded from: classes12.dex */
public final class AFg1sSDK implements AFg1uSDK {
    private static IntentFilter AFAdRevenueData = new IntentFilter("android.intent.action.BATTERY_CHANGED");

    @Override // com.appsflyer.internal.AFg1uSDK
    @NonNull
    public final AFg1uSDK.AFa1uSDK getRevenue(@NonNull Context context) {
        String str = null;
        float f14 = 0.0f;
        try {
            Intent intentRegisterReceiver = context.registerReceiver(null, AFAdRevenueData);
            if (intentRegisterReceiver != null) {
                if (2 == intentRegisterReceiver.getIntExtra("status", -1)) {
                    int intExtra = intentRegisterReceiver.getIntExtra("plugged", -1);
                    str = intExtra != 1 ? intExtra != 2 ? intExtra != 4 ? "other" : "wireless" : "usb" : "ac";
                } else {
                    str = "no";
                }
                int intExtra2 = intentRegisterReceiver.getIntExtra(BranchConstants.BRANCH_EVENT_LEVEL, -1);
                int intExtra3 = intentRegisterReceiver.getIntExtra("scale", -1);
                if (-1 != intExtra2 && -1 != intExtra3) {
                    f14 = (intExtra2 * 100.0f) / intExtra3;
                }
            }
        } catch (Throwable th4) {
            AFLogger.afErrorLogForExcManagerOnly("Device that failed to register receiver", th4);
        }
        return new AFg1uSDK.AFa1uSDK(f14, str);
    }
}
