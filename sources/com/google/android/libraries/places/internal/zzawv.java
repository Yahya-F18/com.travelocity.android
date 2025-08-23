package com.google.android.libraries.places.internal;

import java.util.HashSet;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzawv {
    private static zzawv zza;

    public zzawv() {
        new HashSet();
    }

    public static synchronized zzawv zza() {
        try {
            if (zza == null) {
                zza = new zzawv();
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return zza;
    }
}
