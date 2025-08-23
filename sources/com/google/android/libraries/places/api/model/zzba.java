package com.google.android.libraries.places.api.model;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
abstract class zzba extends RouteModifiers {
    private final boolean zza;
    private final boolean zzb;
    private final boolean zzc;
    private final boolean zzd;

    public zzba(boolean z14, boolean z15, boolean z16, boolean z17) {
        this.zza = z14;
        this.zzb = z15;
        this.zzc = z16;
        this.zzd = z17;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof RouteModifiers) {
            RouteModifiers routeModifiers = (RouteModifiers) obj;
            if (this.zza == routeModifiers.isTollAvoided() && this.zzb == routeModifiers.isHighwayAvoided() && this.zzc == routeModifiers.isFerryAvoided() && this.zzd == routeModifiers.isIndoorAvoided()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i14 = true != this.zza ? 1237 : 1231;
        return ((((((i14 ^ 1000003) * 1000003) ^ (true != this.zzb ? 1237 : 1231)) * 1000003) ^ (true != this.zzc ? 1237 : 1231)) * 1000003) ^ (true != this.zzd ? 1237 : 1231);
    }

    @Override // com.google.android.libraries.places.api.model.RouteModifiers
    public final boolean isFerryAvoided() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.api.model.RouteModifiers
    public final boolean isHighwayAvoided() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.model.RouteModifiers
    public final boolean isIndoorAvoided() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.api.model.RouteModifiers
    public final boolean isTollAvoided() {
        return this.zza;
    }

    public final String toString() {
        boolean z14 = this.zza;
        int length = String.valueOf(z14).length();
        boolean z15 = this.zzb;
        int length2 = String.valueOf(z15).length();
        boolean z16 = this.zzc;
        int length3 = String.valueOf(z16).length();
        boolean z17 = this.zzd;
        StringBuilder sb4 = new StringBuilder(length + 44 + length2 + 15 + length3 + 16 + String.valueOf(z17).length() + 1);
        sb4.append("RouteModifiers{tollAvoided=");
        sb4.append(z14);
        sb4.append(", highwayAvoided=");
        sb4.append(z15);
        sb4.append(", ferryAvoided=");
        sb4.append(z16);
        sb4.append(", indoorAvoided=");
        sb4.append(z17);
        sb4.append("}");
        return sb4.toString();
    }
}
