package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public abstract class Money implements Parcelable {

    /* compiled from: com.google.android.libraries.places:places@@4.1.0 */
    public static abstract class Builder {
        @RecentlyNonNull
        public Money build() {
            long jLongValue = getUnits().longValue();
            Integer nanos = getNanos();
            if (jLongValue > 0) {
                C52609q.m165291l(nanos.intValue() >= 0, "Unit is positive and nano must be positive or zero, but was: %s.", nanos);
            } else if (jLongValue < 0) {
                C52609q.m165291l(nanos.intValue() <= 0, "Unit is negative and nano must be negative or zero, but was: %s.", nanos);
            }
            return zza();
        }

        @RecentlyNonNull
        public abstract Integer getNanos();

        @RecentlyNonNull
        public abstract Long getUnits();

        @RecentlyNonNull
        public abstract Builder setCurrencyCode(@RecentlyNonNull String str);

        @RecentlyNonNull
        public abstract Builder setNanos(@RecentlyNonNull Integer num);

        @RecentlyNonNull
        public abstract Builder setUnits(@RecentlyNonNull Long l14);

        public abstract Money zza();
    }

    @RecentlyNonNull
    public static Money newInstance(@RecentlyNonNull String str, @RecentlyNonNull Long l14, @RecentlyNonNull Integer num) {
        zzae zzaeVar = new zzae();
        zzaeVar.setCurrencyCode(str);
        zzaeVar.setUnits(l14);
        zzaeVar.setNanos(num);
        return zzaeVar.build();
    }

    @RecentlyNonNull
    public abstract String getCurrencyCode();

    @RecentlyNonNull
    public abstract Integer getNanos();

    @RecentlyNonNull
    public abstract Long getUnits();
}
