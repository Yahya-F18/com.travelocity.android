package com.expedia.hotels.map;

import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.utils.ShoppingDeeplinkValues;
import com.expediagroup.egds.tokens.C18515R;
import com.google.android.gms.maps.model.CircleOptions;
import com.google.android.gms.maps.model.LatLng;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p052c3.C7441b;

/* compiled from: HomeAwayMapCircleOptions.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/hotels/map/HomeAwayMapCircleOptions;", "", "resourceSource", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;)V", "circleRadiusMeter", "", "getCircleOptions", "Lcom/google/android/gms/maps/model/CircleOptions;", ShoppingDeeplinkValues.PARAMS_COORDINATES, "Lcom/google/android/gms/maps/model/LatLng;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HomeAwayMapCircleOptions {
    public static final int $stable = 8;
    private final double circleRadiusMeter;

    @NotNull
    private final IFetchResources resourceSource;

    public HomeAwayMapCircleOptions(@NotNull IFetchResources resourceSource) {
        Intrinsics.checkNotNullParameter(resourceSource, "resourceSource");
        this.resourceSource = resourceSource;
        this.circleRadiusMeter = 400.0d;
    }

    @NotNull
    public final CircleOptions getCircleOptions(@NotNull LatLng latLong) {
        Intrinsics.checkNotNullParameter(latLong, "latLong");
        CircleOptions circleOptions = new CircleOptions();
        int iM31279q = C7441b.m31279q(this.resourceSource.color(C18515R.color.accent__2), 128);
        circleOptions.center(latLong);
        circleOptions.radius(this.circleRadiusMeter);
        circleOptions.fillColor(iM31279q);
        circleOptions.strokeWidth(0.0f);
        return circleOptions;
    }
}
