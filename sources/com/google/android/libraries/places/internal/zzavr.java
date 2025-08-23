package com.google.android.libraries.places.internal;

import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzavr extends zzavz {
    private final zzavu zza;

    public zzavr(zzavu zzavuVar) {
        this.zza = (zzavu) C52609q.m165297r(zzavuVar, "result");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzavr) {
            return this.zza.equals(((zzavr) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zza);
        StringBuilder sb4 = new StringBuilder(strValueOf.length() + 19);
        sb4.append("FixedResultPicker(");
        sb4.append(strValueOf);
        sb4.append(")");
        return sb4.toString();
    }

    @Override // com.google.android.libraries.places.internal.zzavz
    public final zzavu zza(zzavv zzavvVar) {
        return this.zza;
    }
}
