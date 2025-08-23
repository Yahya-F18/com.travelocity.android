package com.expedia.bookings.sdui.map;

import com.expedia.bookings.androidcommon.map.MapPinFactory;
import com.expedia.bookings.itin.common.map.CameraUpdateGenerator;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsMapFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/sdui/map/TripsMapFragmentViewModelImpl;", "Lcom/expedia/bookings/sdui/map/TripsMapFragmentViewModel;", "cameraUpdateGenerator", "Lcom/expedia/bookings/itin/common/map/CameraUpdateGenerator;", "mapPinFactory", "Lcom/expedia/bookings/androidcommon/map/MapPinFactory;", "<init>", "(Lcom/expedia/bookings/itin/common/map/CameraUpdateGenerator;Lcom/expedia/bookings/androidcommon/map/MapPinFactory;)V", "onMapReady", "", "map", "Lcom/google/android/gms/maps/GoogleMap;", "latLng", "Lcom/google/android/gms/maps/model/LatLng;", "zoom", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsMapFragmentViewModelImpl extends TripsMapFragmentViewModel {
    public static final int $stable = 8;

    @NotNull
    private final CameraUpdateGenerator cameraUpdateGenerator;

    @NotNull
    private final MapPinFactory mapPinFactory;

    public TripsMapFragmentViewModelImpl(@NotNull CameraUpdateGenerator cameraUpdateGenerator, @NotNull MapPinFactory mapPinFactory) {
        Intrinsics.checkNotNullParameter(cameraUpdateGenerator, "cameraUpdateGenerator");
        Intrinsics.checkNotNullParameter(mapPinFactory, "mapPinFactory");
        this.cameraUpdateGenerator = cameraUpdateGenerator;
        this.mapPinFactory = mapPinFactory;
    }

    @Override // com.expedia.bookings.sdui.map.TripsMapFragmentViewModel
    public void onMapReady(@NotNull GoogleMap map, @NotNull LatLng latLng, int zoom) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(latLng, "latLng");
        map.setMapType(1);
        map.moveCamera(this.cameraUpdateGenerator.getLatLngZoomCameraUpdate(latLng, zoom));
        map.addMarker(new MarkerOptions().icon(this.mapPinFactory.create()).position(latLng));
        map.getUiSettings().setMapToolbarEnabled(false);
    }
}
