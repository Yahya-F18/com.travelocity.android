package com.google.android.libraries.places.api.model;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
abstract class zzad extends LocalTime {
    private final int zza;
    private final int zzb;

    public zzad(int i14, int i15) {
        this.zza = i14;
        this.zzb = i15;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof LocalTime) {
            LocalTime localTime = (LocalTime) obj;
            if (this.zza == localTime.getHours() && this.zzb == localTime.getMinutes()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.places.api.model.LocalTime
    public final int getHours() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.model.LocalTime
    public final int getMinutes() {
        return this.zzb;
    }

    public final int hashCode() {
        return this.zzb ^ ((this.zza ^ 1000003) * 1000003);
    }

    public final String toString() {
        int i14 = this.zza;
        int length = String.valueOf(i14).length();
        int i15 = this.zzb;
        StringBuilder sb4 = new StringBuilder(length + 26 + String.valueOf(i15).length() + 1);
        sb4.append("LocalTime{hours=");
        sb4.append(i14);
        sb4.append(", minutes=");
        sb4.append(i15);
        sb4.append("}");
        return sb4.toString();
    }
}
