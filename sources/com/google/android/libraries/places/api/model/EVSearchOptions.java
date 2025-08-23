package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import java.util.List;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public abstract class EVSearchOptions implements Parcelable {

    /* compiled from: com.google.android.libraries.places:places@@4.1.0 */
    public static abstract class Builder {
        @RecentlyNonNull
        public abstract EVSearchOptions build();

        @RecentlyNullable
        public abstract List<EVConnectorType> getConnectorTypes();

        @RecentlyNullable
        public abstract Double getMinimumChargingRateKw();

        @RecentlyNonNull
        public abstract Builder setConnectorTypes(List<EVConnectorType> list);

        @RecentlyNonNull
        public abstract Builder setMinimumChargingRateKw(Double d14);
    }

    @RecentlyNonNull
    public static Builder builder() {
        return new zzs();
    }

    @RecentlyNullable
    public abstract List<EVConnectorType> getConnectorTypes();

    @RecentlyNullable
    public abstract Double getMinimumChargingRateKw();
}
