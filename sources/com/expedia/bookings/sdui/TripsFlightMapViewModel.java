package com.expedia.bookings.sdui;

import com.expedia.bookings.androidcommon.map.EGCameraUpdateFactory;
import com.expedia.bookings.androidcommon.map.EGPolylineOptions;
import com.expedia.bookings.androidcommon.map.MapStyleProvider;
import com.expedia.bookings.androidcommon.utils.VectorToBitmapDescriptorSource;
import com.expedia.bookings.data.Coords;
import com.expedia.bookings.data.sdui.Path;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.model.BitmapDescriptor;
import com.google.android.gms.maps.model.CustomCap;
import com.google.android.gms.maps.model.Dash;
import com.google.android.gms.maps.model.Gap;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.PolylineOptions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import w33.InterfaceC78832g;

/* compiled from: TripsFlightMapViewModel.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÂ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0005HÂ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\tHÂ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u000bHÂ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\rHÂ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u000fHÂ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020!2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b(\u0010)J^\u0010*\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fHÆ\u0001¢\u0006\u0004\b*\u0010+J\u0010\u0010-\u001a\u00020,HÖ\u0001¢\u0006\u0004\b-\u0010.J\u0010\u00100\u001a\u00020/HÖ\u0001¢\u0006\u0004\b0\u00101J\u001a\u00105\u001a\u0002042\b\u00103\u001a\u0004\u0018\u000102HÖ\u0003¢\u0006\u0004\b5\u00106R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u00107R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00108R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u00109\u001a\u0004\b:\u0010)R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010;R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010<R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010=R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010>¨\u0006?"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsFlightMapViewModel;", "Lw33/g;", "", "Lcom/expedia/bookings/data/sdui/Path;", "paths", "Lcom/expedia/bookings/androidcommon/map/EGPolylineOptions;", "polylineOptions", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "tag", "Lcom/expedia/bookings/sdui/EGClickListener;", "clickListener", "Lcom/expedia/bookings/androidcommon/map/MapStyleProvider;", "mapStyleProvider", "Lcom/expedia/bookings/androidcommon/map/EGCameraUpdateFactory;", "cameraUpdateFactory", "Lcom/expedia/bookings/androidcommon/utils/VectorToBitmapDescriptorSource;", "bitmapDescriptorProvider", "<init>", "(Ljava/util/List;Lcom/expedia/bookings/androidcommon/map/EGPolylineOptions;Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;Lcom/expedia/bookings/sdui/EGClickListener;Lcom/expedia/bookings/androidcommon/map/MapStyleProvider;Lcom/expedia/bookings/androidcommon/map/EGCameraUpdateFactory;Lcom/expedia/bookings/androidcommon/utils/VectorToBitmapDescriptorSource;)V", "component1", "()Ljava/util/List;", "component2", "()Lcom/expedia/bookings/androidcommon/map/EGPolylineOptions;", "component4", "()Lcom/expedia/bookings/sdui/EGClickListener;", "component5", "()Lcom/expedia/bookings/androidcommon/map/MapStyleProvider;", "component6", "()Lcom/expedia/bookings/androidcommon/map/EGCameraUpdateFactory;", "component7", "()Lcom/expedia/bookings/androidcommon/utils/VectorToBitmapDescriptorSource;", "Lcom/google/android/gms/maps/GoogleMap;", "map", "", "onMapReady", "(Lcom/google/android/gms/maps/GoogleMap;)V", "Lcom/google/android/gms/maps/MapView;", "mapView", "onMapClick", "(Lcom/google/android/gms/maps/MapView;)V", "component3", "()Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "copy", "(Ljava/util/List;Lcom/expedia/bookings/androidcommon/map/EGPolylineOptions;Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;Lcom/expedia/bookings/sdui/EGClickListener;Lcom/expedia/bookings/androidcommon/map/MapStyleProvider;Lcom/expedia/bookings/androidcommon/map/EGCameraUpdateFactory;Lcom/expedia/bookings/androidcommon/utils/VectorToBitmapDescriptorSource;)Lcom/expedia/bookings/sdui/TripsFlightMapViewModel;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "Lcom/expedia/bookings/androidcommon/map/EGPolylineOptions;", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "getTag", "Lcom/expedia/bookings/sdui/EGClickListener;", "Lcom/expedia/bookings/androidcommon/map/MapStyleProvider;", "Lcom/expedia/bookings/androidcommon/map/EGCameraUpdateFactory;", "Lcom/expedia/bookings/androidcommon/utils/VectorToBitmapDescriptorSource;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final /* data */ class TripsFlightMapViewModel implements InterfaceC78832g {
    public static final int $stable = 8;

    @NotNull
    private final VectorToBitmapDescriptorSource bitmapDescriptorProvider;

    @NotNull
    private final EGCameraUpdateFactory cameraUpdateFactory;

    @NotNull
    private final EGClickListener clickListener;

    @NotNull
    private final MapStyleProvider mapStyleProvider;

    @NotNull
    private final List<Path> paths;

    @NotNull
    private final EGPolylineOptions polylineOptions;
    private final SDUIImpressionAnalytics tag;

    public TripsFlightMapViewModel(@NotNull List<Path> paths, @NotNull EGPolylineOptions polylineOptions, SDUIImpressionAnalytics sDUIImpressionAnalytics, @NotNull EGClickListener clickListener, @NotNull MapStyleProvider mapStyleProvider, @NotNull EGCameraUpdateFactory cameraUpdateFactory, @NotNull VectorToBitmapDescriptorSource bitmapDescriptorProvider) {
        Intrinsics.checkNotNullParameter(paths, "paths");
        Intrinsics.checkNotNullParameter(polylineOptions, "polylineOptions");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        Intrinsics.checkNotNullParameter(mapStyleProvider, "mapStyleProvider");
        Intrinsics.checkNotNullParameter(cameraUpdateFactory, "cameraUpdateFactory");
        Intrinsics.checkNotNullParameter(bitmapDescriptorProvider, "bitmapDescriptorProvider");
        this.paths = paths;
        this.polylineOptions = polylineOptions;
        this.tag = sDUIImpressionAnalytics;
        this.clickListener = clickListener;
        this.mapStyleProvider = mapStyleProvider;
        this.cameraUpdateFactory = cameraUpdateFactory;
        this.bitmapDescriptorProvider = bitmapDescriptorProvider;
    }

    private final List<Path> component1() {
        return this.paths;
    }

    /* renamed from: component2, reason: from getter */
    private final EGPolylineOptions getPolylineOptions() {
        return this.polylineOptions;
    }

    /* renamed from: component4, reason: from getter */
    private final EGClickListener getClickListener() {
        return this.clickListener;
    }

    /* renamed from: component5, reason: from getter */
    private final MapStyleProvider getMapStyleProvider() {
        return this.mapStyleProvider;
    }

    /* renamed from: component6, reason: from getter */
    private final EGCameraUpdateFactory getCameraUpdateFactory() {
        return this.cameraUpdateFactory;
    }

    /* renamed from: component7, reason: from getter */
    private final VectorToBitmapDescriptorSource getBitmapDescriptorProvider() {
        return this.bitmapDescriptorProvider;
    }

    public static /* synthetic */ TripsFlightMapViewModel copy$default(TripsFlightMapViewModel tripsFlightMapViewModel, List list, EGPolylineOptions eGPolylineOptions, SDUIImpressionAnalytics sDUIImpressionAnalytics, EGClickListener eGClickListener, MapStyleProvider mapStyleProvider, EGCameraUpdateFactory eGCameraUpdateFactory, VectorToBitmapDescriptorSource vectorToBitmapDescriptorSource, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = tripsFlightMapViewModel.paths;
        }
        if ((i14 & 2) != 0) {
            eGPolylineOptions = tripsFlightMapViewModel.polylineOptions;
        }
        if ((i14 & 4) != 0) {
            sDUIImpressionAnalytics = tripsFlightMapViewModel.tag;
        }
        if ((i14 & 8) != 0) {
            eGClickListener = tripsFlightMapViewModel.clickListener;
        }
        if ((i14 & 16) != 0) {
            mapStyleProvider = tripsFlightMapViewModel.mapStyleProvider;
        }
        if ((i14 & 32) != 0) {
            eGCameraUpdateFactory = tripsFlightMapViewModel.cameraUpdateFactory;
        }
        if ((i14 & 64) != 0) {
            vectorToBitmapDescriptorSource = tripsFlightMapViewModel.bitmapDescriptorProvider;
        }
        EGCameraUpdateFactory eGCameraUpdateFactory2 = eGCameraUpdateFactory;
        VectorToBitmapDescriptorSource vectorToBitmapDescriptorSource2 = vectorToBitmapDescriptorSource;
        MapStyleProvider mapStyleProvider2 = mapStyleProvider;
        SDUIImpressionAnalytics sDUIImpressionAnalytics2 = sDUIImpressionAnalytics;
        return tripsFlightMapViewModel.copy(list, eGPolylineOptions, sDUIImpressionAnalytics2, eGClickListener, mapStyleProvider2, eGCameraUpdateFactory2, vectorToBitmapDescriptorSource2);
    }

    /* renamed from: component3, reason: from getter */
    public final SDUIImpressionAnalytics getTag() {
        return this.tag;
    }

    @NotNull
    public final TripsFlightMapViewModel copy(@NotNull List<Path> paths, @NotNull EGPolylineOptions polylineOptions, SDUIImpressionAnalytics tag, @NotNull EGClickListener clickListener, @NotNull MapStyleProvider mapStyleProvider, @NotNull EGCameraUpdateFactory cameraUpdateFactory, @NotNull VectorToBitmapDescriptorSource bitmapDescriptorProvider) {
        Intrinsics.checkNotNullParameter(paths, "paths");
        Intrinsics.checkNotNullParameter(polylineOptions, "polylineOptions");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        Intrinsics.checkNotNullParameter(mapStyleProvider, "mapStyleProvider");
        Intrinsics.checkNotNullParameter(cameraUpdateFactory, "cameraUpdateFactory");
        Intrinsics.checkNotNullParameter(bitmapDescriptorProvider, "bitmapDescriptorProvider");
        return new TripsFlightMapViewModel(paths, polylineOptions, tag, clickListener, mapStyleProvider, cameraUpdateFactory, bitmapDescriptorProvider);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsFlightMapViewModel)) {
            return false;
        }
        TripsFlightMapViewModel tripsFlightMapViewModel = (TripsFlightMapViewModel) other;
        return Intrinsics.m123810e(this.paths, tripsFlightMapViewModel.paths) && Intrinsics.m123810e(this.polylineOptions, tripsFlightMapViewModel.polylineOptions) && Intrinsics.m123810e(this.tag, tripsFlightMapViewModel.tag) && Intrinsics.m123810e(this.clickListener, tripsFlightMapViewModel.clickListener) && Intrinsics.m123810e(this.mapStyleProvider, tripsFlightMapViewModel.mapStyleProvider) && Intrinsics.m123810e(this.cameraUpdateFactory, tripsFlightMapViewModel.cameraUpdateFactory) && Intrinsics.m123810e(this.bitmapDescriptorProvider, tripsFlightMapViewModel.bitmapDescriptorProvider);
    }

    public int hashCode() {
        int iHashCode = ((this.paths.hashCode() * 31) + this.polylineOptions.hashCode()) * 31;
        SDUIImpressionAnalytics sDUIImpressionAnalytics = this.tag;
        return ((((((((iHashCode + (sDUIImpressionAnalytics == null ? 0 : sDUIImpressionAnalytics.hashCode())) * 31) + this.clickListener.hashCode()) * 31) + this.mapStyleProvider.hashCode()) * 31) + this.cameraUpdateFactory.hashCode()) * 31) + this.bitmapDescriptorProvider.hashCode();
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
        map.setMapType(1);
        map.getUiSettings().setMapToolbarEnabled(false);
        LatLngBounds.Builder builder = LatLngBounds.builder();
        List<Path> list = this.paths;
        ArrayList<Coords> arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            C41068k.m123544E(arrayList, ((Path) it.next()).getCoordinates());
        }
        for (Coords coords : arrayList) {
            builder.include(new LatLng(coords.getLat(), coords.getLng()));
        }
        LatLngBounds latLngBoundsBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(latLngBoundsBuild, "build(...)");
        map.moveCamera(this.cameraUpdateFactory.newLatLngBounds(latLngBoundsBuild, 4));
        for (Path path : this.paths) {
            PolylineOptions polylineOptions = new PolylineOptions();
            List<Coords> coordinates = path.getCoordinates();
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(coordinates, 10));
            for (Coords coords2 : coordinates) {
                arrayList2.add(new LatLng(coords2.getLat(), coords2.getLng()));
            }
            polylineOptions.addAll(arrayList2);
            polylineOptions.color(this.polylineOptions.getColor());
            polylineOptions.width(this.polylineOptions.getWidth());
            polylineOptions.pattern(C41063f.m123530q(new Dash(30.0f), new Gap(20.0f)));
            polylineOptions.jointType(2);
            polylineOptions.geodesic(true);
            BitmapDescriptor bitmapDescriptorFromVectorResource = this.bitmapDescriptorProvider.fromVectorResource(this.polylineOptions.getCap());
            if (bitmapDescriptorFromVectorResource != null) {
                polylineOptions.startCap(new CustomCap(bitmapDescriptorFromVectorResource, this.polylineOptions.getCapRefWidth()));
                polylineOptions.endCap(new CustomCap(bitmapDescriptorFromVectorResource, this.polylineOptions.getCapRefWidth()));
            }
            map.addPolyline(polylineOptions);
        }
    }

    @NotNull
    public String toString() {
        return "TripsFlightMapViewModel(paths=" + this.paths + ", polylineOptions=" + this.polylineOptions + ", tag=" + this.tag + ", clickListener=" + this.clickListener + ", mapStyleProvider=" + this.mapStyleProvider + ", cameraUpdateFactory=" + this.cameraUpdateFactory + ", bitmapDescriptorProvider=" + this.bitmapDescriptorProvider + ")";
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
