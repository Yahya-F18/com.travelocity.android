package com.google.android.libraries.places.internal;

import mm3.C52605m;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzazs {
    private String zza = "unknown-authority";
    private zzatc zzb = zzatc.zza;
    private String zzc;
    private zzauu zzd;

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzazs)) {
            return false;
        }
        zzazs zzazsVar = (zzazs) obj;
        return this.zza.equals(zzazsVar.zza) && this.zzb.equals(zzazsVar.zzb) && C52605m.m165271a(this.zzc, zzazsVar.zzc) && C52605m.m165271a(this.zzd, zzazsVar.zzd);
    }

    public final int hashCode() {
        return C52605m.m165272b(this.zza, this.zzb, this.zzc, this.zzd);
    }

    public final String zza() {
        return this.zza;
    }

    public final zzazs zzb(String str) {
        this.zza = (String) C52609q.m165297r(str, "authority");
        return this;
    }

    public final zzatc zzc() {
        return this.zzb;
    }

    public final zzazs zzd(zzatc zzatcVar) {
        C52609q.m165297r(zzatcVar, "eagAttributes");
        this.zzb = zzatcVar;
        return this;
    }

    public final String zze() {
        return this.zzc;
    }

    public final zzazs zzf(String str) {
        this.zzc = str;
        return this;
    }

    public final zzauu zzg() {
        return this.zzd;
    }

    public final zzazs zzh(zzauu zzauuVar) {
        this.zzd = zzauuVar;
        return this;
    }
}
