package com.google.android.gms.location;

import com.google.android.gms.common.internal.Preconditions;

/* compiled from: com.google.android.gms:play-services-location@@21.0.1 */
/* loaded from: classes10.dex */
public final class zzae {
    public static int zza(int i14) {
        boolean z14 = true;
        if (i14 != 100 && i14 != 102 && i14 != 104) {
            if (i14 == 105) {
                i14 = 105;
            } else {
                z14 = false;
            }
        }
        Preconditions.checkArgument(z14, "priority %d must be a Priority.PRIORITY_* constant", Integer.valueOf(i14));
        return i14;
    }

    public static String zzb(int i14) {
        if (i14 == 100) {
            return "HIGH_ACCURACY";
        }
        if (i14 == 102) {
            return "BALANCED_POWER_ACCURACY";
        }
        if (i14 == 104) {
            return "LOW_POWER";
        }
        if (i14 == 105) {
            return "PASSIVE";
        }
        throw new IllegalArgumentException();
    }
}
