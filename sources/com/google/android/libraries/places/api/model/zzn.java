package com.google.android.libraries.places.api.model;

import com.google.android.gms.maps.model.LatLng;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
abstract class zzn extends CircularBounds {
    private final LatLng zza;
    private final double zzb;

    public zzn(LatLng latLng, double d14) {
        if (latLng == null) {
            throw new NullPointerException("Null center");
        }
        this.zza = latLng;
        this.zzb = d14;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CircularBounds) {
            CircularBounds circularBounds = (CircularBounds) obj;
            if (this.zza.equals(circularBounds.getCenter()) && Double.doubleToLongBits(this.zzb) == Double.doubleToLongBits(circularBounds.getRadius())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.places.api.model.CircularBounds
    public final LatLng getCenter() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.model.CircularBounds
    public final double getRadius() {
        return this.zzb;
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() ^ 1000003;
        return ((int) ((Double.doubleToLongBits(this.zzb) >>> 32) ^ Double.doubleToLongBits(this.zzb))) ^ (iHashCode * 1000003);
    }

    public final String toString() {
        String string = this.zza.toString();
        int length = string.length();
        double d14 = this.zzb;
        StringBuilder sb4 = new StringBuilder(length + 31 + String.valueOf(d14).length() + 1);
        sb4.append("CircularBounds{center=");
        sb4.append(string);
        sb4.append(", radius=");
        sb4.append(d14);
        sb4.append("}");
        return sb4.toString();
    }
}
