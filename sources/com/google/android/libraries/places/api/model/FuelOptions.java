package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import java.util.List;
import nm3.AbstractC55507l0;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public abstract class FuelOptions implements Parcelable {

    /* compiled from: com.google.android.libraries.places:places@@4.1.0 */
    public static abstract class Builder {
        @RecentlyNonNull
        public FuelOptions build() {
            setFuelPrices(AbstractC55507l0.m172900u(getFuelPrices()));
            return zza();
        }

        @RecentlyNonNull
        public abstract List<FuelPrice> getFuelPrices();

        @RecentlyNonNull
        public abstract Builder setFuelPrices(@RecentlyNonNull List<FuelPrice> list);

        public abstract FuelOptions zza();
    }

    @RecentlyNonNull
    public static FuelOptions newInstance(@RecentlyNonNull List<FuelPrice> list) {
        zzv zzvVar = new zzv();
        zzvVar.setFuelPrices(list);
        return zzvVar.build();
    }

    @RecentlyNonNull
    public abstract List<FuelPrice> getFuelPrices();
}
