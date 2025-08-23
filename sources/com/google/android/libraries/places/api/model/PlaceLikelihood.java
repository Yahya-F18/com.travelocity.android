package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import com.expedia.p125lx.common.MapConstants;
import mm3.C52609q;
import nm3.C55505k1;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public abstract class PlaceLikelihood implements Parcelable {
    public static final double LIKELIHOOD_MAX_VALUE = 1.0d;
    public static final double LIKELIHOOD_MIN_VALUE = 0.0d;

    @RecentlyNonNull
    public static PlaceLikelihood newInstance(@RecentlyNonNull Place place, double d14) {
        Double dValueOf = Double.valueOf(MapConstants.DEFAULT_COORDINATE);
        Double dValueOf2 = Double.valueOf(1.0d);
        C55505k1 c55505k1M172875d = C55505k1.m172875d(dValueOf, dValueOf2);
        Double dValueOf3 = Double.valueOf(d14);
        C52609q.m165293n(c55505k1M172875d.m172882g(dValueOf3), "Likelihood must not be out-of-range: %s to %s, but was: %s.", dValueOf, dValueOf2, dValueOf3);
        return new zzdk(place, d14);
    }

    public abstract double getLikelihood();

    @RecentlyNonNull
    public abstract Place getPlace();
}
