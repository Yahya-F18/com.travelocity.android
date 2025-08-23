package com.expedia.android.maps.clustering.utils;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.EGLatLng;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SphericalMercatorProjection.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/android/maps/clustering/utils/SphericalMercatorProjection;", "", "worldWidth", "", "<init>", "(D)V", "toPoint", "Lcom/expedia/android/maps/clustering/utils/Point;", "latLng", "Lcom/expedia/android/maps/api/EGLatLng;", "toLatLng", "point", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class SphericalMercatorProjection {
    public static final int $stable = 0;
    private final double worldWidth;

    public SphericalMercatorProjection(double d14) {
        this.worldWidth = d14;
    }

    @NotNull
    public final EGLatLng toLatLng(@NotNull Point point) {
        Intrinsics.checkNotNullParameter(point, "point");
        double d14 = 2;
        return new EGLatLng(90 - Math.toDegrees(Math.atan(Math.exp(((-(0.5d - (point.getY() / this.worldWidth))) * d14) * 3.141592653589793d)) * d14), ((point.getX() / this.worldWidth) - 0.5d) * 360);
    }

    @NotNull
    public final Point toPoint(@NotNull EGLatLng latLng) {
        Intrinsics.checkNotNullParameter(latLng, "latLng");
        double longitude = (latLng.getLongitude() / 360) + 0.5d;
        double dSin = Math.sin(Math.toRadians(latLng.getLatitude()));
        double d14 = 1;
        double dLog = ((Math.log((d14 + dSin) / (d14 - dSin)) * 0.5d) / (-6.283185307179586d)) + 0.5d;
        double d15 = this.worldWidth;
        return new Point(longitude * d15, dLog * d15);
    }
}
