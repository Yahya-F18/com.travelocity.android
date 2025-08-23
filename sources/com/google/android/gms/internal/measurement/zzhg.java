package com.google.android.gms.internal.measurement;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Process;
import android.os.UserManager;
import android.util.Log;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* loaded from: classes10.dex */
public class zzhg {
    private static UserManager zza;
    private static volatile boolean zzb = !zza();

    private zzhg() {
    }

    public static boolean zza() {
        return true;
    }

    public static boolean zzb(Context context) {
        return !zza() || zzc(context);
    }

    @TargetApi(24)
    private static boolean zzc(Context context) {
        if (zzb) {
            return true;
        }
        synchronized (zzhg.class) {
            try {
                if (zzb) {
                    return true;
                }
                boolean zZzd = zzd(context);
                if (zZzd) {
                    zzb = zZzd;
                }
                return zZzd;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @TargetApi(24)
    private static boolean zzd(Context context) {
        boolean z14;
        boolean z15 = true;
        int i14 = 1;
        while (true) {
            z14 = false;
            if (i14 > 2) {
                break;
            }
            if (zza == null) {
                zza = (UserManager) context.getSystemService(UserManager.class);
            }
            UserManager userManager = zza;
            if (userManager == null) {
                return true;
            }
            try {
                if (userManager.isUserUnlocked()) {
                    break;
                }
                if (userManager.isUserRunning(Process.myUserHandle())) {
                    z15 = false;
                }
            } catch (NullPointerException e14) {
                Log.w("DirectBootUtils", "Failed to check if user is unlocked.", e14);
                zza = null;
                i14++;
            }
        }
        z14 = z15;
        if (z14) {
            zza = null;
        }
        return z14;
    }

    public static boolean zza(Context context) {
        return zza() && !zzc(context);
    }
}
