package com.google.android.libraries.places.api.model;

import java.util.List;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
abstract class zzw extends FuelOptions {
    private final List zza;

    public zzw(List list) {
        if (list == null) {
            throw new NullPointerException("Null fuelPrices");
        }
        this.zza = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof FuelOptions) {
            return this.zza.equals(((FuelOptions) obj).getFuelPrices());
        }
        return false;
    }

    @Override // com.google.android.libraries.places.api.model.FuelOptions
    public final List<FuelPrice> getFuelPrices() {
        return this.zza;
    }

    public final int hashCode() {
        return this.zza.hashCode() ^ 1000003;
    }

    public final String toString() {
        String string = this.zza.toString();
        StringBuilder sb4 = new StringBuilder(string.length() + 24);
        sb4.append("FuelOptions{fuelPrices=");
        sb4.append(string);
        sb4.append("}");
        return sb4.toString();
    }
}
