package com.google.android.libraries.places.api.model;

import java.util.List;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
abstract class zzt extends EVSearchOptions {
    private final Double zza;
    private final List zzb;

    public zzt(Double d14, List list) {
        this.zza = d14;
        this.zzb = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof EVSearchOptions) {
            EVSearchOptions eVSearchOptions = (EVSearchOptions) obj;
            Double d14 = this.zza;
            if (d14 != null ? d14.equals(eVSearchOptions.getMinimumChargingRateKw()) : eVSearchOptions.getMinimumChargingRateKw() == null) {
                List list = this.zzb;
                if (list != null ? list.equals(eVSearchOptions.getConnectorTypes()) : eVSearchOptions.getConnectorTypes() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.places.api.model.EVSearchOptions
    public final List<EVConnectorType> getConnectorTypes() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.model.EVSearchOptions
    public final Double getMinimumChargingRateKw() {
        return this.zza;
    }

    public final int hashCode() {
        Double d14 = this.zza;
        int iHashCode = d14 == null ? 0 : d14.hashCode();
        List list = this.zzb;
        return ((iHashCode ^ 1000003) * 1000003) ^ (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zzb);
        Double d14 = this.zza;
        StringBuilder sb4 = new StringBuilder(String.valueOf(d14).length() + 55 + strValueOf.length() + 1);
        sb4.append("EVSearchOptions{minimumChargingRateKw=");
        sb4.append(d14);
        sb4.append(", connectorTypes=");
        sb4.append(strValueOf);
        sb4.append("}");
        return sb4.toString();
    }
}
