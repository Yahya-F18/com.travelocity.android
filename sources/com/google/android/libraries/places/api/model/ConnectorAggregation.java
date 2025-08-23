package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import java.time.Instant;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public abstract class ConnectorAggregation implements Parcelable {

    /* compiled from: com.google.android.libraries.places:places@@4.1.0 */
    public static abstract class Builder {
        @RecentlyNonNull
        public abstract ConnectorAggregation build();

        @RecentlyNullable
        public abstract Instant getAvailabilityLastUpdateTime();

        @RecentlyNullable
        public abstract Integer getAvailableCount();

        @RecentlyNullable
        public abstract Integer getOutOfServiceCount();

        @RecentlyNonNull
        public abstract Builder setAvailabilityLastUpdateTime(Instant instant);

        @RecentlyNonNull
        public abstract Builder setAvailableCount(Integer num);

        @RecentlyNonNull
        public abstract Builder setCount(@RecentlyNonNull Integer num);

        @RecentlyNonNull
        public abstract Builder setMaxChargeRateKw(@RecentlyNonNull Double d14);

        @RecentlyNonNull
        public abstract Builder setOutOfServiceCount(Integer num);

        @RecentlyNonNull
        public abstract Builder setType(@RecentlyNonNull EVConnectorType eVConnectorType);
    }

    @RecentlyNonNull
    public static Builder builder(@RecentlyNonNull EVConnectorType eVConnectorType, @RecentlyNonNull Double d14, @RecentlyNonNull Integer num) {
        zzo zzoVar = new zzo();
        zzoVar.setType(eVConnectorType);
        zzoVar.setMaxChargeRateKw(d14);
        zzoVar.setCount(num);
        return zzoVar;
    }

    @RecentlyNullable
    public abstract Instant getAvailabilityLastUpdateTime();

    @RecentlyNullable
    public abstract Integer getAvailableCount();

    @RecentlyNonNull
    public abstract Integer getCount();

    @RecentlyNonNull
    public abstract Double getMaxChargeRateKw();

    @RecentlyNullable
    public abstract Integer getOutOfServiceCount();

    @RecentlyNonNull
    public abstract EVConnectorType getType();
}
