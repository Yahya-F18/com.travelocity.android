package com.expedia.bookings.androidcommon.map;

import com.expediagroup.p150ui.platform.mojo.protocol.model.SpacingElement;
import com.google.android.gms.maps.CameraUpdate;
import com.google.android.gms.maps.model.LatLngBounds;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGCameraUpdateFactory.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J \u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rH&¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/map/EGCameraUpdateFactory;", "", "newLatLngBounds", "Lcom/google/android/gms/maps/CameraUpdate;", "latLngBounds", "Lcom/google/android/gms/maps/model/LatLngBounds;", SpacingElement.JSON_PROPERTY_PADDING, "", "newLatLngZoom", "lat", "", "lng", "zoom", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface EGCameraUpdateFactory {
    @NotNull
    CameraUpdate newLatLngBounds(@NotNull LatLngBounds latLngBounds, int padding);

    @NotNull
    CameraUpdate newLatLngZoom(double lat, double lng, float zoom);
}
