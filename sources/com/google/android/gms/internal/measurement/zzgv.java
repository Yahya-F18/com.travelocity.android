package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* loaded from: classes10.dex */
public final class zzgv {
    private static zzgy zza;

    public static synchronized zzgy zza() {
        try {
            if (zza == null) {
                zza(new zzgx());
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return zza;
    }

    private static synchronized void zza(zzgy zzgyVar) {
        if (zza == null) {
            zza = zzgyVar;
        } else {
            throw new IllegalStateException("init() already called");
        }
    }
}
