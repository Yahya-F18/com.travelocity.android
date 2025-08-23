package com.google.android.libraries.places.api.model;

import com.google.android.libraries.places.api.model.FuelPrice;
import java.time.Instant;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
abstract class zzy extends FuelPrice {
    private final FuelPrice.FuelType zza;
    private final Money zzb;
    private final Instant zzc;

    public zzy(FuelPrice.FuelType fuelType, Money money, Instant instant) {
        if (fuelType == null) {
            throw new NullPointerException("Null type");
        }
        this.zza = fuelType;
        if (money == null) {
            throw new NullPointerException("Null price");
        }
        this.zzb = money;
        if (instant == null) {
            throw new NullPointerException("Null updateTime");
        }
        this.zzc = instant;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof FuelPrice) {
            FuelPrice fuelPrice = (FuelPrice) obj;
            if (this.zza.equals(fuelPrice.getType()) && this.zzb.equals(fuelPrice.getPrice()) && this.zzc.equals(fuelPrice.getUpdateTime())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.places.api.model.FuelPrice
    public final Money getPrice() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.model.FuelPrice
    public final FuelPrice.FuelType getType() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.model.FuelPrice
    public final Instant getUpdateTime() {
        return this.zzc;
    }

    public final int hashCode() {
        int iHashCode = ((this.zza.hashCode() ^ 1000003) * 1000003) ^ this.zzb.hashCode();
        return this.zzc.hashCode() ^ (iHashCode * 1000003);
    }

    public final String toString() {
        String string = this.zza.toString();
        int length = string.length();
        String string2 = this.zzb.toString();
        int length2 = string2.length();
        String string3 = this.zzc.toString();
        StringBuilder sb4 = new StringBuilder(length + 23 + length2 + 13 + string3.length() + 1);
        sb4.append("FuelPrice{type=");
        sb4.append(string);
        sb4.append(", price=");
        sb4.append(string2);
        sb4.append(", updateTime=");
        sb4.append(string3);
        sb4.append("}");
        return sb4.toString();
    }
}
