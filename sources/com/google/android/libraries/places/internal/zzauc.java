package com.google.android.libraries.places.internal;

import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzauc {
    private final zzaub zza;
    private final zzaxs zzb;

    private zzauc(zzaub zzaubVar, zzaxs zzaxsVar) {
        this.zza = (zzaub) C52609q.m165297r(zzaubVar, "state is null");
        this.zzb = (zzaxs) C52609q.m165297r(zzaxsVar, "status is null");
    }

    public static zzauc zza(zzaub zzaubVar) {
        C52609q.m165284e(zzaubVar != zzaub.TRANSIENT_FAILURE, "state is TRANSIENT_ERROR. Use forError() instead");
        return new zzauc(zzaubVar, zzaxs.zza);
    }

    public static zzauc zzb(zzaxs zzaxsVar) {
        C52609q.m165284e(!zzaxsVar.zzj(), "The error status must not be OK");
        return new zzauc(zzaub.TRANSIENT_FAILURE, zzaxsVar);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzauc)) {
            return false;
        }
        zzauc zzaucVar = (zzauc) obj;
        return this.zza.equals(zzaucVar.zza) && this.zzb.equals(zzaucVar.zzb);
    }

    public final int hashCode() {
        return this.zza.hashCode() ^ this.zzb.hashCode();
    }

    public final String toString() {
        if (this.zzb.zzj()) {
            return this.zza.toString();
        }
        zzaub zzaubVar = this.zza;
        zzaxs zzaxsVar = this.zzb;
        String strValueOf = String.valueOf(zzaubVar);
        String strValueOf2 = String.valueOf(zzaxsVar);
        StringBuilder sb4 = new StringBuilder(strValueOf.length() + 1 + strValueOf2.length() + 1);
        sb4.append(strValueOf);
        sb4.append("(");
        sb4.append(strValueOf2);
        sb4.append(")");
        return sb4.toString();
    }

    public final zzaub zzc() {
        return this.zza;
    }

    public final zzaxs zzd() {
        return this.zzb;
    }
}
