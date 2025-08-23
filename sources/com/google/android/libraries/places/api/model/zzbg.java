package com.google.android.libraries.places.api.model;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
abstract class zzbg extends SpecialDay {
    private final LocalDate zza;
    private final boolean zzb;

    public zzbg(LocalDate localDate, boolean z14) {
        if (localDate == null) {
            throw new NullPointerException("Null date");
        }
        this.zza = localDate;
        this.zzb = z14;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof SpecialDay) {
            SpecialDay specialDay = (SpecialDay) obj;
            if (this.zza.equals(specialDay.getDate()) && this.zzb == specialDay.isExceptional()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.places.api.model.SpecialDay
    public final LocalDate getDate() {
        return this.zza;
    }

    public final int hashCode() {
        return (true != this.zzb ? 1237 : 1231) ^ ((this.zza.hashCode() ^ 1000003) * 1000003);
    }

    @Override // com.google.android.libraries.places.api.model.SpecialDay
    public final boolean isExceptional() {
        return this.zzb;
    }

    public final String toString() {
        String string = this.zza.toString();
        int length = string.length();
        boolean z14 = this.zzb;
        StringBuilder sb4 = new StringBuilder(length + 30 + String.valueOf(z14).length() + 1);
        sb4.append("SpecialDay{date=");
        sb4.append(string);
        sb4.append(", exceptional=");
        sb4.append(z14);
        sb4.append("}");
        return sb4.toString();
    }
}
