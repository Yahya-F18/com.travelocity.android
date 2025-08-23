package com.google.android.gms.location;

/* compiled from: com.google.android.gms:play-services-location@@21.0.1 */
/* loaded from: classes10.dex */
public final class zzai {
    public static String zza(int i14) {
        if (i14 == 0) {
            return "THROTTLE_BACKGROUND";
        }
        if (i14 == 1) {
            return "THROTTLE_ALWAYS";
        }
        if (i14 == 2) {
            return "THROTTLE_NEVER";
        }
        throw new IllegalArgumentException();
    }
}
