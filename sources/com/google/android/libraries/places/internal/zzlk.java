package com.google.android.libraries.places.internal;

import com.google.android.gms.tasks.CancellationTokenSource;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzlk extends zzln {
    private final CancellationTokenSource zza;
    private final String zzb;

    public zzlk(CancellationTokenSource cancellationTokenSource, String str) {
        this.zza = cancellationTokenSource;
        if (str == null) {
            throw new NullPointerException("Null placeId");
        }
        this.zzb = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzln) {
            zzln zzlnVar = (zzln) obj;
            if (this.zza.equals(zzlnVar.zza()) && this.zzb.equals(zzlnVar.zzb())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() ^ 1000003;
        return this.zzb.hashCode() ^ (iHashCode * 1000003);
    }

    public final String toString() {
        String string = this.zza.toString();
        int length = string.length();
        String str = this.zzb;
        StringBuilder sb4 = new StringBuilder(length + 30 + str.length() + 1);
        sb4.append("PlaceRequest{source=");
        sb4.append(string);
        sb4.append(", placeId=");
        sb4.append(str);
        sb4.append("}");
        return sb4.toString();
    }

    @Override // com.google.android.libraries.places.internal.zzlo
    public final CancellationTokenSource zza() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzln
    public final String zzb() {
        return this.zzb;
    }
}
