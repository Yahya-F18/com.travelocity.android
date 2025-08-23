package com.expedia.android.maps.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.EGCameraState;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.Route;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapState.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003JK\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0006\u0010\u001c\u001a\u00020\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020\u001dHÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001J\u0016\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u001dR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006*"}, m122960d2 = {"Lcom/expedia/android/maps/common/MapState;", "Landroid/os/Parcelable;", "cameraState", "Lcom/expedia/android/maps/api/EGCameraState;", "mapFeatureList", "", "Lcom/expedia/android/maps/api/MapFeature;", "routeList", "Lcom/expedia/android/maps/api/Route;", "selectedMapFeature", "selectedRoute", "<init>", "(Lcom/expedia/android/maps/api/EGCameraState;Ljava/util/List;Ljava/util/List;Lcom/expedia/android/maps/api/MapFeature;Lcom/expedia/android/maps/api/Route;)V", "getCameraState", "()Lcom/expedia/android/maps/api/EGCameraState;", "getMapFeatureList", "()Ljava/util/List;", "getRouteList", "getSelectedMapFeature", "()Lcom/expedia/android/maps/api/MapFeature;", "getSelectedRoute", "()Lcom/expedia/android/maps/api/Route;", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class MapState implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<MapState> CREATOR = new Creator();

    @NotNull
    private final EGCameraState cameraState;

    @NotNull
    private final List<MapFeature> mapFeatureList;

    @NotNull
    private final List<Route> routeList;
    private final MapFeature selectedMapFeature;
    private final Route selectedRoute;

    /* compiled from: MapState.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Creator implements Parcelable.Creator<MapState> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MapState createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            EGCameraState eGCameraStateCreateFromParcel = EGCameraState.CREATOR.createFromParcel(parcel);
            int i14 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i14);
            for (int i15 = 0; i15 != i14; i15++) {
                arrayList.add(MapFeature.CREATOR.createFromParcel(parcel));
            }
            int i16 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i16);
            for (int i17 = 0; i17 != i16; i17++) {
                arrayList2.add(Route.CREATOR.createFromParcel(parcel));
            }
            return new MapState(eGCameraStateCreateFromParcel, arrayList, arrayList2, parcel.readInt() == 0 ? null : MapFeature.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? Route.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MapState[] newArray(int i14) {
            return new MapState[i14];
        }
    }

    public MapState(@NotNull EGCameraState cameraState, @NotNull List<MapFeature> mapFeatureList, @NotNull List<Route> routeList, MapFeature mapFeature, Route route) {
        Intrinsics.checkNotNullParameter(cameraState, "cameraState");
        Intrinsics.checkNotNullParameter(mapFeatureList, "mapFeatureList");
        Intrinsics.checkNotNullParameter(routeList, "routeList");
        this.cameraState = cameraState;
        this.mapFeatureList = mapFeatureList;
        this.routeList = routeList;
        this.selectedMapFeature = mapFeature;
        this.selectedRoute = route;
    }

    public static /* synthetic */ MapState copy$default(MapState mapState, EGCameraState eGCameraState, List list, List list2, MapFeature mapFeature, Route route, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            eGCameraState = mapState.cameraState;
        }
        if ((i14 & 2) != 0) {
            list = mapState.mapFeatureList;
        }
        if ((i14 & 4) != 0) {
            list2 = mapState.routeList;
        }
        if ((i14 & 8) != 0) {
            mapFeature = mapState.selectedMapFeature;
        }
        if ((i14 & 16) != 0) {
            route = mapState.selectedRoute;
        }
        Route route2 = route;
        List list3 = list2;
        return mapState.copy(eGCameraState, list, list3, mapFeature, route2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final EGCameraState getCameraState() {
        return this.cameraState;
    }

    @NotNull
    public final List<MapFeature> component2() {
        return this.mapFeatureList;
    }

    @NotNull
    public final List<Route> component3() {
        return this.routeList;
    }

    /* renamed from: component4, reason: from getter */
    public final MapFeature getSelectedMapFeature() {
        return this.selectedMapFeature;
    }

    /* renamed from: component5, reason: from getter */
    public final Route getSelectedRoute() {
        return this.selectedRoute;
    }

    @NotNull
    public final MapState copy(@NotNull EGCameraState cameraState, @NotNull List<MapFeature> mapFeatureList, @NotNull List<Route> routeList, MapFeature selectedMapFeature, Route selectedRoute) {
        Intrinsics.checkNotNullParameter(cameraState, "cameraState");
        Intrinsics.checkNotNullParameter(mapFeatureList, "mapFeatureList");
        Intrinsics.checkNotNullParameter(routeList, "routeList");
        return new MapState(cameraState, mapFeatureList, routeList, selectedMapFeature, selectedRoute);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MapState)) {
            return false;
        }
        MapState mapState = (MapState) other;
        return Intrinsics.m123810e(this.cameraState, mapState.cameraState) && Intrinsics.m123810e(this.mapFeatureList, mapState.mapFeatureList) && Intrinsics.m123810e(this.routeList, mapState.routeList) && Intrinsics.m123810e(this.selectedMapFeature, mapState.selectedMapFeature) && Intrinsics.m123810e(this.selectedRoute, mapState.selectedRoute);
    }

    @NotNull
    public final EGCameraState getCameraState() {
        return this.cameraState;
    }

    @NotNull
    public final List<MapFeature> getMapFeatureList() {
        return this.mapFeatureList;
    }

    @NotNull
    public final List<Route> getRouteList() {
        return this.routeList;
    }

    public final MapFeature getSelectedMapFeature() {
        return this.selectedMapFeature;
    }

    public final Route getSelectedRoute() {
        return this.selectedRoute;
    }

    public int hashCode() {
        int iHashCode = ((((this.cameraState.hashCode() * 31) + this.mapFeatureList.hashCode()) * 31) + this.routeList.hashCode()) * 31;
        MapFeature mapFeature = this.selectedMapFeature;
        int iHashCode2 = (iHashCode + (mapFeature == null ? 0 : mapFeature.hashCode())) * 31;
        Route route = this.selectedRoute;
        return iHashCode2 + (route != null ? route.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MapState(cameraState=" + this.cameraState + ", mapFeatureList=" + this.mapFeatureList + ", routeList=" + this.routeList + ", selectedMapFeature=" + this.selectedMapFeature + ", selectedRoute=" + this.selectedRoute + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.cameraState.writeToParcel(dest, flags);
        List<MapFeature> list = this.mapFeatureList;
        dest.writeInt(list.size());
        Iterator<MapFeature> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        List<Route> list2 = this.routeList;
        dest.writeInt(list2.size());
        Iterator<Route> it4 = list2.iterator();
        while (it4.hasNext()) {
            it4.next().writeToParcel(dest, flags);
        }
        MapFeature mapFeature = this.selectedMapFeature;
        if (mapFeature == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            mapFeature.writeToParcel(dest, flags);
        }
        Route route = this.selectedRoute;
        if (route == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            route.writeToParcel(dest, flags);
        }
    }
}
