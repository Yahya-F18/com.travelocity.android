package com.google.android.libraries.places.api.model;

import java.util.List;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
abstract class zzr extends EVChargeOptions {
    private final Integer zza;
    private final List zzb;

    public zzr(Integer num, List list) {
        this.zza = num;
        if (list == null) {
            throw new NullPointerException("Null connectorAggregations");
        }
        this.zzb = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof EVChargeOptions) {
            EVChargeOptions eVChargeOptions = (EVChargeOptions) obj;
            if (this.zza.equals(eVChargeOptions.getConnectorCount()) && this.zzb.equals(eVChargeOptions.getConnectorAggregations())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.places.api.model.EVChargeOptions
    public final List<ConnectorAggregation> getConnectorAggregations() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.model.EVChargeOptions
    public final Integer getConnectorCount() {
        return this.zza;
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() ^ 1000003;
        return this.zzb.hashCode() ^ (iHashCode * 1000003);
    }

    public final String toString() {
        String string = this.zzb.toString();
        Integer num = this.zza;
        StringBuilder sb4 = new StringBuilder(num.toString().length() + 55 + string.length() + 1);
        sb4.append("EVChargeOptions{connectorCount=");
        sb4.append(num);
        sb4.append(", connectorAggregations=");
        sb4.append(string);
        sb4.append("}");
        return sb4.toString();
    }
}
