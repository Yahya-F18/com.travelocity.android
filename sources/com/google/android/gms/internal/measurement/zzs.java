package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* loaded from: classes10.dex */
public enum zzs {
    DEBUG(3),
    ERROR(6),
    INFO(4),
    VERBOSE(2),
    WARN(5);

    zzs(int i14) {
    }

    public static zzs zza(int i14) {
        return i14 != 2 ? i14 != 3 ? i14 != 5 ? i14 != 6 ? INFO : ERROR : WARN : DEBUG : VERBOSE;
    }
}
