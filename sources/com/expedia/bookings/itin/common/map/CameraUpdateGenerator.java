package com.expedia.bookings.itin.common.map;

import com.expediagroup.p150ui.platform.mojo.protocol.model.SpacingElement;
import com.google.android.gms.maps.CameraUpdate;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: CameraUpdateGenerator.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nJ\u001c\u0010\u000b\u001a\u00020\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\r2\u0006\u0010\u000e\u001a\u00020\u000fJ$\u0010\u0010\u001a\u00020\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\r2\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/itin/common/map/CameraUpdateGenerator;", "", "<init>", "()V", "getLatLngCameraUpdate", "Lcom/google/android/gms/maps/CameraUpdate;", "latLng", "Lcom/google/android/gms/maps/model/LatLng;", "getLatLngZoomCameraUpdate", "zoom", "", "getLatLngBoundsCameraUpdate", "positions", "", SpacingElement.JSON_PROPERTY_PADDING, "", "getLatLngBoundsWithCenterPointCameraUpdate", "centerPoint", "Companion", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class CameraUpdateGenerator {
    public static final int $stable = 0;
    private static final double EXTRA_PADDING = 0.001d;

    @NotNull
    public final CameraUpdate getLatLngBoundsCameraUpdate(@NotNull List<LatLng> positions, int padding) {
        Intrinsics.checkNotNullParameter(positions, "positions");
        LatLngBounds.Builder builder = LatLngBounds.builder();
        Intrinsics.checkNotNullExpressionValue(builder, "builder(...)");
        Iterator<T> it = positions.iterator();
        while (it.hasNext()) {
            builder.include((LatLng) it.next());
        }
        CameraUpdate cameraUpdateNewLatLngBounds = CameraUpdateFactory.newLatLngBounds(builder.build(), padding);
        Intrinsics.checkNotNullExpressionValue(cameraUpdateNewLatLngBounds, "newLatLngBounds(...)");
        return cameraUpdateNewLatLngBounds;
    }

    @NotNull
    public final CameraUpdate getLatLngBoundsWithCenterPointCameraUpdate(@NotNull List<LatLng> positions, @NotNull LatLng centerPoint, int padding) {
        Intrinsics.checkNotNullParameter(positions, "positions");
        Intrinsics.checkNotNullParameter(centerPoint, "centerPoint");
        LatLngBounds.Builder builder = LatLngBounds.builder();
        Intrinsics.checkNotNullExpressionValue(builder, "builder(...)");
        Iterator<T> it = positions.iterator();
        while (it.hasNext()) {
            builder.include((LatLng) it.next());
        }
        LatLngBounds latLngBoundsBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(latLngBoundsBuild, "build(...)");
        double dMax = Math.max(Math.abs(latLngBoundsBuild.southwest.latitude - centerPoint.latitude), Math.abs(latLngBoundsBuild.northeast.latitude - centerPoint.latitude));
        double dMax2 = Math.max(Math.abs(latLngBoundsBuild.southwest.longitude - centerPoint.longitude), Math.abs(latLngBoundsBuild.northeast.longitude - centerPoint.longitude));
        LatLngBounds.Builder builder2 = LatLngBounds.builder();
        Intrinsics.checkNotNullExpressionValue(builder2, "builder(...)");
        builder2.include(centerPoint);
        builder2.include(new LatLng(centerPoint.latitude + dMax + EXTRA_PADDING, centerPoint.longitude + dMax2 + EXTRA_PADDING));
        builder2.include(new LatLng((centerPoint.latitude - dMax) - EXTRA_PADDING, (centerPoint.longitude - dMax2) - EXTRA_PADDING));
        CameraUpdate cameraUpdateNewLatLngBounds = CameraUpdateFactory.newLatLngBounds(builder2.build(), padding);
        Intrinsics.checkNotNullExpressionValue(cameraUpdateNewLatLngBounds, "newLatLngBounds(...)");
        return cameraUpdateNewLatLngBounds;
    }

    @NotNull
    public final CameraUpdate getLatLngCameraUpdate(@NotNull LatLng latLng) {
        Intrinsics.checkNotNullParameter(latLng, "latLng");
        CameraUpdate cameraUpdateNewLatLng = CameraUpdateFactory.newLatLng(latLng);
        Intrinsics.checkNotNullExpressionValue(cameraUpdateNewLatLng, "newLatLng(...)");
        return cameraUpdateNewLatLng;
    }

    @NotNull
    public final CameraUpdate getLatLngZoomCameraUpdate(@NotNull LatLng latLng, float zoom) {
        Intrinsics.checkNotNullParameter(latLng, "latLng");
        CameraUpdate cameraUpdateNewLatLngZoom = CameraUpdateFactory.newLatLngZoom(latLng, zoom);
        Intrinsics.checkNotNullExpressionValue(cameraUpdateNewLatLngZoom, "newLatLngZoom(...)");
        return cameraUpdateNewLatLngZoom;
    }
}
