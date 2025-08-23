package com.expedia.bookings.androidcommon.map;

import com.expediagroup.p150ui.platform.mojo.protocol.model.SpacingElement;
import com.google.android.gms.maps.CameraUpdate;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGCameraUpdateFactory.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/map/EGCameraUpdateFactoryImpl;", "Lcom/expedia/bookings/androidcommon/map/EGCameraUpdateFactory;", "<init>", "()V", "newLatLngZoom", "Lcom/google/android/gms/maps/CameraUpdate;", "lat", "", "lng", "zoom", "", "newLatLngBounds", "latLngBounds", "Lcom/google/android/gms/maps/model/LatLngBounds;", SpacingElement.JSON_PROPERTY_PADDING, "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class EGCameraUpdateFactoryImpl implements EGCameraUpdateFactory {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.androidcommon.map.EGCameraUpdateFactory
    @NotNull
    public CameraUpdate newLatLngBounds(@NotNull LatLngBounds latLngBounds, int padding) {
        Intrinsics.checkNotNullParameter(latLngBounds, "latLngBounds");
        CameraUpdate cameraUpdateNewLatLngBounds = CameraUpdateFactory.newLatLngBounds(latLngBounds, padding);
        Intrinsics.checkNotNullExpressionValue(cameraUpdateNewLatLngBounds, "newLatLngBounds(...)");
        return cameraUpdateNewLatLngBounds;
    }

    @Override // com.expedia.bookings.androidcommon.map.EGCameraUpdateFactory
    @NotNull
    public CameraUpdate newLatLngZoom(double lat, double lng, float zoom) {
        CameraUpdate cameraUpdateNewLatLngZoom = CameraUpdateFactory.newLatLngZoom(new LatLng(lat, lng), zoom);
        Intrinsics.checkNotNullExpressionValue(cameraUpdateNewLatLngZoom, "newLatLngZoom(...)");
        return cameraUpdateNewLatLngZoom;
    }
}
