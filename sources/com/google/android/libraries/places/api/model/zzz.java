package com.google.android.libraries.places.api.model;

import java.time.Duration;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
abstract class zzz extends Leg {
    private final Duration zza;
    private final int zzb;

    public zzz(Duration duration, int i14) {
        if (duration == null) {
            throw new NullPointerException("Null duration");
        }
        this.zza = duration;
        this.zzb = i14;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Leg) {
            Leg leg = (Leg) obj;
            if (this.zza.equals(leg.getDuration()) && this.zzb == leg.getDistanceMeters()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.places.api.model.Leg
    public final int getDistanceMeters() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.model.Leg
    public final Duration getDuration() {
        return this.zza;
    }

    public final int hashCode() {
        return this.zzb ^ ((this.zza.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        String string = this.zza.toString();
        int length = string.length();
        int i14 = this.zzb;
        StringBuilder sb4 = new StringBuilder(length + 30 + String.valueOf(i14).length() + 1);
        sb4.append("Leg{duration=");
        sb4.append(string);
        sb4.append(", distanceMeters=");
        sb4.append(i14);
        sb4.append("}");
        return sb4.toString();
    }
}
