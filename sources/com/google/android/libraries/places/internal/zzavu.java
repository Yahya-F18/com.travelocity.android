package com.google.android.libraries.places.internal;

import mm3.C52603k;
import mm3.C52605m;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzavu {
    private static final zzavu zza = new zzavu(null, null, zzaxs.zza, false);
    private final zzavy zzb;
    private final zzatp zzc = null;
    private final zzaxs zzd;
    private final boolean zze;

    private zzavu(zzavy zzavyVar, zzatp zzatpVar, zzaxs zzaxsVar, boolean z14) {
        this.zzb = zzavyVar;
        this.zzd = (zzaxs) C52609q.m165297r(zzaxsVar, "status");
        this.zze = z14;
    }

    public static zzavu zza(zzavy zzavyVar, zzatp zzatpVar) {
        return new zzavu((zzavy) C52609q.m165297r(zzavyVar, "subchannel"), null, zzaxs.zza, false);
    }

    public static zzavu zzb(zzaxs zzaxsVar) {
        C52609q.m165284e(!zzaxsVar.zzj(), "error status shouldn't be OK");
        return new zzavu(null, null, zzaxsVar, false);
    }

    public static zzavu zzc(zzaxs zzaxsVar) {
        C52609q.m165284e(!zzaxsVar.zzj(), "drop status shouldn't be OK");
        return new zzavu(null, null, zzaxsVar, true);
    }

    public static zzavu zzd() {
        return zza;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzavu)) {
            return false;
        }
        zzavu zzavuVar = (zzavu) obj;
        return C52605m.m165271a(this.zzb, zzavuVar.zzb) && C52605m.m165271a(this.zzd, zzavuVar.zzd) && C52605m.m165271a(null, null) && this.zze == zzavuVar.zze;
    }

    public final int hashCode() {
        return C52605m.m165272b(this.zzb, this.zzd, null, Boolean.valueOf(this.zze));
    }

    public final String toString() {
        return C52603k.m165256c(this).m165261d("subchannel", this.zzb).m165261d("streamTracerFactory", null).m165261d("status", this.zzd).m165262e("drop", this.zze).toString();
    }

    public final zzavy zze() {
        return this.zzb;
    }

    public final zzaxs zzf() {
        return this.zzd;
    }

    public final boolean zzg() {
        return this.zze;
    }
}
