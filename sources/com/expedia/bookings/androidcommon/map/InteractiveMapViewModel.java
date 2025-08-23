package com.expedia.bookings.androidcommon.map;

import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.BitmapDescriptor;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: InteractiveMapViewModel.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0012\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006R(\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\u00078&@&X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u00148&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\u00148&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0016R\"\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u0012RL\u0010(\u001a2\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0013\u0012\u00110\"¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\u00040\u001e8&@&X¦\u000e¢\u0006\f\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'RL\u0010+\u001a2\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0013\u0012\u00110\"¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\u00040\u001e8&@&X¦\u000e¢\u0006\f\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'RL\u00101\u001a2\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0013\u0012\u00110,¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(-\u0012\u0004\u0012\u00020.0\u001e8&@&X¦\u000e¢\u0006\f\u001a\u0004\b/\u0010%\"\u0004\b0\u0010'R9\u00105\u001a\u001f\u0012\u0013\u0012\u00110.¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(2\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078&@&X¦\u000e¢\u0006\f\u001a\u0004\b3\u0010\n\"\u0004\b4\u0010\fR$\u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u000e8&@&X¦\u000e¢\u0006\f\u001a\u0004\b6\u0010\u0010\"\u0004\b7\u0010\u0012R$\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001090\u000e8&@&X¦\u000e¢\u0006\f\u001a\u0004\b:\u0010\u0010\"\u0004\b;\u0010\u0012R\"\u0010?\u001a\b\u0012\u0004\u0012\u00020\"0\u000e8&@&X¦\u000e¢\u0006\f\u001a\u0004\b=\u0010\u0010\"\u0004\b>\u0010\u0012R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00180\u00148&X¦\u0004¢\u0006\u0006\u001a\u0004\b@\u0010\u0016R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020\b0\u00148&X¦\u0004¢\u0006\u0006\u001a\u0004\bB\u0010\u0016R\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020\b0\u00148&X¦\u0004¢\u0006\u0006\u001a\u0004\bD\u0010\u0016R(\u0010H\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020\u00040\u00078&@&X¦\u000e¢\u0006\f\u001a\u0004\bF\u0010\n\"\u0004\bG\u0010\fR\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00040\u00148&X¦\u0004¢\u0006\u0006\u001a\u0004\bI\u0010\u0016¨\u0006K"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/map/InteractiveMapViewModel;", "", "Lcom/google/android/gms/maps/GoogleMap;", "googleMap", "", "configureMap", "(Lcom/google/android/gms/maps/GoogleMap;)V", "Lkotlin/Function1;", "Lcom/google/android/gms/maps/model/Marker;", "getOnMarkerClickCompletion", "()Lkotlin/jvm/functions/Function1;", "setOnMarkerClickCompletion", "(Lkotlin/jvm/functions/Function1;)V", "onMarkerClickCompletion", "Lkotlin/Function0;", "getMapInvisibilityCompletion", "()Lkotlin/jvm/functions/Function0;", "setMapInvisibilityCompletion", "(Lkotlin/jvm/functions/Function0;)V", "mapInvisibilityCompletion", "Lvt3/b;", "getMapReadySubject", "()Lvt3/b;", "mapReadySubject", "Lcom/google/android/gms/maps/model/LatLng;", "getCameraMovedSubject", "cameraMovedSubject", "getSuppressCameraMovedBroadcastUntilMapIdle", "setSuppressCameraMovedBroadcastUntilMapIdle", "suppressCameraMovedBroadcastUntilMapIdle", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "latLng", "", "zoomLevel", "getAnimateCamera", "()Lkotlin/jvm/functions/Function2;", "setAnimateCamera", "(Lkotlin/jvm/functions/Function2;)V", "animateCamera", "getMoveCamera", "setMoveCamera", "moveCamera", "Lcom/google/android/gms/maps/model/BitmapDescriptor;", "bitmapDescriptor", "Lcom/google/android/gms/maps/model/MarkerOptions;", "getCreateMarkerOptions", "setCreateMarkerOptions", "createMarkerOptions", "markerOptions", "getAddAndGetMarker", "setAddAndGetMarker", "addAndGetMarker", "getCurrentCameraPosition", "setCurrentCameraPosition", "currentCameraPosition", "Lcom/google/android/gms/maps/model/LatLngBounds;", "getCurrentCameraBounds", "setCurrentCameraBounds", "currentCameraBounds", "getCurrentMapZoomLevel", "setCurrentMapZoomLevel", "currentMapZoomLevel", "getMapClickedSubject", "mapClickedSubject", "getMarkerSelectedSubject", "markerSelectedSubject", "getMarkerDeselectedSubject", "markerDeselectedSubject", "getZoomToBounds", "setZoomToBounds", "zoomToBounds", "getClearMapSubject", "clearMapSubject", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface InteractiveMapViewModel {
    void configureMap(@NotNull GoogleMap googleMap);

    @NotNull
    Function1<MarkerOptions, Marker> getAddAndGetMarker();

    @NotNull
    Function2<LatLng, Float, Unit> getAnimateCamera();

    @NotNull
    C78332b<LatLng> getCameraMovedSubject();

    @NotNull
    C78332b<Unit> getClearMapSubject();

    @NotNull
    Function2<LatLng, BitmapDescriptor, MarkerOptions> getCreateMarkerOptions();

    @NotNull
    Function0<LatLngBounds> getCurrentCameraBounds();

    @NotNull
    Function0<LatLng> getCurrentCameraPosition();

    @NotNull
    Function0<Float> getCurrentMapZoomLevel();

    @NotNull
    C78332b<LatLng> getMapClickedSubject();

    @NotNull
    Function0<Unit> getMapInvisibilityCompletion();

    @NotNull
    C78332b<Unit> getMapReadySubject();

    @NotNull
    C78332b<Marker> getMarkerDeselectedSubject();

    @NotNull
    C78332b<Marker> getMarkerSelectedSubject();

    @NotNull
    Function2<LatLng, Float, Unit> getMoveCamera();

    @NotNull
    Function1<Marker, Unit> getOnMarkerClickCompletion();

    @NotNull
    Function0<Unit> getSuppressCameraMovedBroadcastUntilMapIdle();

    @NotNull
    Function1<LatLngBounds, Unit> getZoomToBounds();

    void setAddAndGetMarker(@NotNull Function1<? super MarkerOptions, ? extends Marker> function1);

    void setAnimateCamera(@NotNull Function2<? super LatLng, ? super Float, Unit> function2);

    void setCreateMarkerOptions(@NotNull Function2<? super LatLng, ? super BitmapDescriptor, ? extends MarkerOptions> function2);

    void setCurrentCameraBounds(@NotNull Function0<LatLngBounds> function0);

    void setCurrentCameraPosition(@NotNull Function0<LatLng> function0);

    void setCurrentMapZoomLevel(@NotNull Function0<Float> function0);

    void setMapInvisibilityCompletion(@NotNull Function0<Unit> function0);

    void setMoveCamera(@NotNull Function2<? super LatLng, ? super Float, Unit> function2);

    void setOnMarkerClickCompletion(@NotNull Function1<? super Marker, Unit> function1);

    void setSuppressCameraMovedBroadcastUntilMapIdle(@NotNull Function0<Unit> function0);

    void setZoomToBounds(@NotNull Function1<? super LatLngBounds, Unit> function1);
}
