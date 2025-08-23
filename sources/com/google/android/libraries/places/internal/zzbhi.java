package com.google.android.libraries.places.internal;

import mm3.C52605m;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzbhi extends zzavv {
    private final zzatg zza;
    private final zzawq zzb;
    private final zzawu zzc;
    private final zzavt zzd;

    public zzbhi(zzawu zzawuVar, zzawq zzawqVar, zzatg zzatgVar, zzavt zzavtVar) {
        this.zzc = (zzawu) C52609q.m165297r(zzawuVar, "method");
        this.zzb = (zzawq) C52609q.m165297r(zzawqVar, "headers");
        this.zza = (zzatg) C52609q.m165297r(zzatgVar, "callOptions");
        this.zzd = (zzavt) C52609q.m165297r(zzavtVar, "pickDetailsConsumer");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzbhi.class == obj.getClass()) {
            zzbhi zzbhiVar = (zzbhi) obj;
            if (C52605m.m165271a(this.zza, zzbhiVar.zza) && C52605m.m165271a(this.zzb, zzbhiVar.zzb) && C52605m.m165271a(this.zzc, zzbhiVar.zzc) && C52605m.m165271a(this.zzd, zzbhiVar.zzd)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return C52605m.m165272b(this.zza, this.zzb, this.zzc, this.zzd);
    }

    public final String toString() {
        zzatg zzatgVar = this.zza;
        zzawq zzawqVar = this.zzb;
        String strValueOf = String.valueOf(this.zzc);
        String strValueOf2 = String.valueOf(zzawqVar);
        String strValueOf3 = String.valueOf(zzatgVar);
        int length = strValueOf.length();
        StringBuilder sb4 = new StringBuilder(length + 17 + strValueOf2.length() + 13 + strValueOf3.length() + 1);
        sb4.append("[method=");
        sb4.append(strValueOf);
        sb4.append(" headers=");
        sb4.append(strValueOf2);
        sb4.append(" callOptions=");
        sb4.append(strValueOf3);
        sb4.append("]");
        return sb4.toString();
    }

    @Override // com.google.android.libraries.places.internal.zzavv
    public final zzatg zza() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzavv
    public final zzawq zzb() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzavv
    public final zzawu zzc() {
        return this.zzc;
    }
}
