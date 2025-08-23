package com.expedia.bookings.sdui;

import com.expedia.bookings.androidcommon.map.EGCameraUpdateFactory;
import com.expedia.bookings.androidcommon.map.MapPinFactory;
import com.expedia.bookings.androidcommon.map.MapStyleProvider;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.MarkerOptions;
import com.salesforce.marketingcloud.storage.p158db.C20311h;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w33.InterfaceC78832g;

/* compiled from: TripsMapViewModel.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0005HÂ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\tHÂ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u000bHÂ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\rHÂ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u000fHÂ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\"2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b)\u0010*Jb\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fHÆ\u0001¢\u0006\u0004\b+\u0010,J\u0010\u0010.\u001a\u00020-HÖ\u0001¢\u0006\u0004\b.\u0010/J\u0010\u00101\u001a\u000200HÖ\u0001¢\u0006\u0004\b1\u00102J\u001a\u00106\u001a\u0002052\b\u00104\u001a\u0004\u0018\u000103HÖ\u0003¢\u0006\u0004\b6\u00107R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00108R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u00108R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00109R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010:\u001a\u0004\b;\u0010*R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010<R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010=R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010>R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010?¨\u0006@"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsMapViewModel;", "Lw33/g;", "", C20311h.a.f69492b, C20311h.a.f69493c, "", "zoom", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "tag", "Lcom/expedia/bookings/sdui/EGClickListener;", "clickListener", "Lcom/expedia/bookings/androidcommon/map/MapStyleProvider;", "mapStyleProvider", "Lcom/expedia/bookings/androidcommon/map/EGCameraUpdateFactory;", "cameraUpdateFactory", "Lcom/expedia/bookings/androidcommon/map/MapPinFactory;", "mapPinFactory", "<init>", "(DDFLcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;Lcom/expedia/bookings/sdui/EGClickListener;Lcom/expedia/bookings/androidcommon/map/MapStyleProvider;Lcom/expedia/bookings/androidcommon/map/EGCameraUpdateFactory;Lcom/expedia/bookings/androidcommon/map/MapPinFactory;)V", "component1", "()D", "component2", "component3", "()F", "component5", "()Lcom/expedia/bookings/sdui/EGClickListener;", "component6", "()Lcom/expedia/bookings/androidcommon/map/MapStyleProvider;", "component7", "()Lcom/expedia/bookings/androidcommon/map/EGCameraUpdateFactory;", "component8", "()Lcom/expedia/bookings/androidcommon/map/MapPinFactory;", "Lcom/google/android/gms/maps/GoogleMap;", "map", "", "onMapReady", "(Lcom/google/android/gms/maps/GoogleMap;)V", "Lcom/google/android/gms/maps/MapView;", "mapView", "onMapClick", "(Lcom/google/android/gms/maps/MapView;)V", "component4", "()Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "copy", "(DDFLcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;Lcom/expedia/bookings/sdui/EGClickListener;Lcom/expedia/bookings/androidcommon/map/MapStyleProvider;Lcom/expedia/bookings/androidcommon/map/EGCameraUpdateFactory;Lcom/expedia/bookings/androidcommon/map/MapPinFactory;)Lcom/expedia/bookings/sdui/TripsMapViewModel;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "D", "F", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "getTag", "Lcom/expedia/bookings/sdui/EGClickListener;", "Lcom/expedia/bookings/androidcommon/map/MapStyleProvider;", "Lcom/expedia/bookings/androidcommon/map/EGCameraUpdateFactory;", "Lcom/expedia/bookings/androidcommon/map/MapPinFactory;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripsMapViewModel implements InterfaceC78832g {
    public static final int $stable = 8;

    @NotNull
    private final EGCameraUpdateFactory cameraUpdateFactory;

    @NotNull
    private final EGClickListener clickListener;
    private final double latitude;
    private final double longitude;

    @NotNull
    private final MapPinFactory mapPinFactory;

    @NotNull
    private final MapStyleProvider mapStyleProvider;
    private final SDUIImpressionAnalytics tag;
    private final float zoom;

    public TripsMapViewModel(double d14, double d15, float f14, SDUIImpressionAnalytics sDUIImpressionAnalytics, @NotNull EGClickListener clickListener, @NotNull MapStyleProvider mapStyleProvider, @NotNull EGCameraUpdateFactory cameraUpdateFactory, @NotNull MapPinFactory mapPinFactory) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        Intrinsics.checkNotNullParameter(mapStyleProvider, "mapStyleProvider");
        Intrinsics.checkNotNullParameter(cameraUpdateFactory, "cameraUpdateFactory");
        Intrinsics.checkNotNullParameter(mapPinFactory, "mapPinFactory");
        this.latitude = d14;
        this.longitude = d15;
        this.zoom = f14;
        this.tag = sDUIImpressionAnalytics;
        this.clickListener = clickListener;
        this.mapStyleProvider = mapStyleProvider;
        this.cameraUpdateFactory = cameraUpdateFactory;
        this.mapPinFactory = mapPinFactory;
    }

    /* renamed from: component1, reason: from getter */
    private final double getLatitude() {
        return this.latitude;
    }

    /* renamed from: component2, reason: from getter */
    private final double getLongitude() {
        return this.longitude;
    }

    /* renamed from: component3, reason: from getter */
    private final float getZoom() {
        return this.zoom;
    }

    /* renamed from: component5, reason: from getter */
    private final EGClickListener getClickListener() {
        return this.clickListener;
    }

    /* renamed from: component6, reason: from getter */
    private final MapStyleProvider getMapStyleProvider() {
        return this.mapStyleProvider;
    }

    /* renamed from: component7, reason: from getter */
    private final EGCameraUpdateFactory getCameraUpdateFactory() {
        return this.cameraUpdateFactory;
    }

    /* renamed from: component8, reason: from getter */
    private final MapPinFactory getMapPinFactory() {
        return this.mapPinFactory;
    }

    public static /* synthetic */ TripsMapViewModel copy$default(TripsMapViewModel tripsMapViewModel, double d14, double d15, float f14, SDUIImpressionAnalytics sDUIImpressionAnalytics, EGClickListener eGClickListener, MapStyleProvider mapStyleProvider, EGCameraUpdateFactory eGCameraUpdateFactory, MapPinFactory mapPinFactory, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            d14 = tripsMapViewModel.latitude;
        }
        double d16 = d14;
        if ((i14 & 2) != 0) {
            d15 = tripsMapViewModel.longitude;
        }
        return tripsMapViewModel.copy(d16, d15, (i14 & 4) != 0 ? tripsMapViewModel.zoom : f14, (i14 & 8) != 0 ? tripsMapViewModel.tag : sDUIImpressionAnalytics, (i14 & 16) != 0 ? tripsMapViewModel.clickListener : eGClickListener, (i14 & 32) != 0 ? tripsMapViewModel.mapStyleProvider : mapStyleProvider, (i14 & 64) != 0 ? tripsMapViewModel.cameraUpdateFactory : eGCameraUpdateFactory, (i14 & 128) != 0 ? tripsMapViewModel.mapPinFactory : mapPinFactory);
    }

    /* renamed from: component4, reason: from getter */
    public final SDUIImpressionAnalytics getTag() {
        return this.tag;
    }

    @NotNull
    public final TripsMapViewModel copy(double latitude, double longitude, float zoom, SDUIImpressionAnalytics tag, @NotNull EGClickListener clickListener, @NotNull MapStyleProvider mapStyleProvider, @NotNull EGCameraUpdateFactory cameraUpdateFactory, @NotNull MapPinFactory mapPinFactory) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        Intrinsics.checkNotNullParameter(mapStyleProvider, "mapStyleProvider");
        Intrinsics.checkNotNullParameter(cameraUpdateFactory, "cameraUpdateFactory");
        Intrinsics.checkNotNullParameter(mapPinFactory, "mapPinFactory");
        return new TripsMapViewModel(latitude, longitude, zoom, tag, clickListener, mapStyleProvider, cameraUpdateFactory, mapPinFactory);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsMapViewModel)) {
            return false;
        }
        TripsMapViewModel tripsMapViewModel = (TripsMapViewModel) other;
        return Double.compare(this.latitude, tripsMapViewModel.latitude) == 0 && Double.compare(this.longitude, tripsMapViewModel.longitude) == 0 && Float.compare(this.zoom, tripsMapViewModel.zoom) == 0 && Intrinsics.m123810e(this.tag, tripsMapViewModel.tag) && Intrinsics.m123810e(this.clickListener, tripsMapViewModel.clickListener) && Intrinsics.m123810e(this.mapStyleProvider, tripsMapViewModel.mapStyleProvider) && Intrinsics.m123810e(this.cameraUpdateFactory, tripsMapViewModel.cameraUpdateFactory) && Intrinsics.m123810e(this.mapPinFactory, tripsMapViewModel.mapPinFactory);
    }

    public int hashCode() {
        int iHashCode = ((((Double.hashCode(this.latitude) * 31) + Double.hashCode(this.longitude)) * 31) + Float.hashCode(this.zoom)) * 31;
        SDUIImpressionAnalytics sDUIImpressionAnalytics = this.tag;
        return ((((((((iHashCode + (sDUIImpressionAnalytics == null ? 0 : sDUIImpressionAnalytics.hashCode())) * 31) + this.clickListener.hashCode()) * 31) + this.mapStyleProvider.hashCode()) * 31) + this.cameraUpdateFactory.hashCode()) * 31) + this.mapPinFactory.hashCode();
    }

    @Override // w33.InterfaceC78832g
    public void onMapClick(@NotNull MapView mapView) {
        Intrinsics.checkNotNullParameter(mapView, "mapView");
        this.clickListener.onClick(mapView);
    }

    @Override // w33.InterfaceC78832g
    public void onMapReady(@NotNull GoogleMap map) {
        Intrinsics.checkNotNullParameter(map, "map");
        map.setMapStyle(MapStyleProvider.DefaultImpls.getMapStyle$default(this.mapStyleProvider, 0, 1, null));
        map.moveCamera(this.cameraUpdateFactory.newLatLngZoom(this.latitude, this.longitude, this.zoom));
        map.addMarker(new MarkerOptions().icon(this.mapPinFactory.create()).position(new LatLng(this.latitude, this.longitude)));
        map.setMapType(1);
        map.getUiSettings().setMapToolbarEnabled(false);
    }

    @NotNull
    public String toString() {
        return "TripsMapViewModel(latitude=" + this.latitude + ", longitude=" + this.longitude + ", zoom=" + this.zoom + ", tag=" + this.tag + ", clickListener=" + this.clickListener + ", mapStyleProvider=" + this.mapStyleProvider + ", cameraUpdateFactory=" + this.cameraUpdateFactory + ", mapPinFactory=" + this.mapPinFactory + ")";
    }

    public void zoomToBounds(@NotNull GoogleMap googleMap, LatLngBounds latLngBounds) {
        InterfaceC78832g.a.m247555a(this, googleMap, latLngBounds);
    }

    public void zoomToLatLong(@NotNull GoogleMap googleMap, @NotNull LatLng latLng) {
        InterfaceC78832g.a.m247556b(this, googleMap, latLng);
    }

    @Override // kotlin.InterfaceC7551p
    public SDUIImpressionAnalytics getTag() {
        return this.tag;
    }
}
