package com.google.android.libraries.places.internal;

import java.util.List;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzavw {
    private List zza;
    private zzatc zzb = zzatc.zza;
    private Object zzc;

    public final zzavw zza(List list) {
        this.zza = list;
        return this;
    }

    public final zzavw zzb(zzatc zzatcVar) {
        this.zzb = zzatcVar;
        return this;
    }

    public final zzavw zzc(Object obj) {
        this.zzc = obj;
        return this;
    }

    public final zzavx zzd() {
        return new zzavx(this.zza, this.zzb, this.zzc, null);
    }
}
