package com.google.android.gms.internal.measurement;

import mm3.C52609q;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* loaded from: classes10.dex */
public final class zzii {
    private final boolean zza;

    public zzii(zzil zzilVar) {
        C52609q.m165297r(zzilVar, "BuildInfo must be non-null");
        this.zza = !zzilVar.zza();
    }

    public final boolean zza(String str) {
        C52609q.m165297r(str, "flagName must not be null");
        if (this.zza) {
            return zzik.zza.get().mo172835d(str);
        }
        return true;
    }
}
