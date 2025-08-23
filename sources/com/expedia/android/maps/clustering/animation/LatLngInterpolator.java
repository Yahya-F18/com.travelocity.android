package com.expedia.android.maps.clustering.animation;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LatLngInterpolator.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001:\u0001\bJ \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003H&¨\u0006\t"}, m122960d2 = {"Lcom/expedia/android/maps/clustering/animation/LatLngInterpolator;", "", "interpolate", "Lcom/expedia/android/maps/api/EGLatLng;", "fraction", "", UrlParamsAndKeys.originKey, UrlParamsAndKeys.destinationKey, "Linear", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface LatLngInterpolator {

    /* compiled from: LatLngInterpolator.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0016¨\u0006\n"}, m122960d2 = {"Lcom/expedia/android/maps/clustering/animation/LatLngInterpolator$Linear;", "Lcom/expedia/android/maps/clustering/animation/LatLngInterpolator;", "<init>", "()V", "interpolate", "Lcom/expedia/android/maps/api/EGLatLng;", "fraction", "", UrlParamsAndKeys.originKey, UrlParamsAndKeys.destinationKey, BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Linear implements LatLngInterpolator {
        public static final int $stable = 0;

        @Override // com.expedia.android.maps.clustering.animation.LatLngInterpolator
        @NotNull
        public EGLatLng interpolate(float fraction, @NotNull EGLatLng from, @NotNull EGLatLng to4) {
            Intrinsics.checkNotNullParameter(from, "from");
            Intrinsics.checkNotNullParameter(to4, "to");
            double d14 = fraction;
            return new EGLatLng(((to4.getLatitude() - from.getLatitude()) * d14) + from.getLatitude(), ((to4.getLongitude() - from.getLongitude()) * d14) + from.getLongitude());
        }
    }

    @NotNull
    EGLatLng interpolate(float fraction, @NotNull EGLatLng from, @NotNull EGLatLng to4);
}
