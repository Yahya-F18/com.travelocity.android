package com.expedia.android.maps.viewmodel;

import com.expedia.android.maps.BuildConfig;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapUIState.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/android/maps/viewmodel/MapElementsState;", "", "compassEnabled", "", "buildingsEnabled", "myLocationButtonEnabled", "userLocationEnabled", "indoorMapsEnabled", "<init>", "(ZZZZZ)V", "getCompassEnabled", "()Z", "getBuildingsEnabled", "getMyLocationButtonEnabled", "getUserLocationEnabled", "getIndoorMapsEnabled", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class MapElementsState {
    public static final int $stable = 0;
    private final boolean buildingsEnabled;
    private final boolean compassEnabled;
    private final boolean indoorMapsEnabled;
    private final boolean myLocationButtonEnabled;
    private final boolean userLocationEnabled;

    public MapElementsState(boolean z14, boolean z15, boolean z16, boolean z17, boolean z18) {
        this.compassEnabled = z14;
        this.buildingsEnabled = z15;
        this.myLocationButtonEnabled = z16;
        this.userLocationEnabled = z17;
        this.indoorMapsEnabled = z18;
    }

    public static /* synthetic */ MapElementsState copy$default(MapElementsState mapElementsState, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = mapElementsState.compassEnabled;
        }
        if ((i14 & 2) != 0) {
            z15 = mapElementsState.buildingsEnabled;
        }
        if ((i14 & 4) != 0) {
            z16 = mapElementsState.myLocationButtonEnabled;
        }
        if ((i14 & 8) != 0) {
            z17 = mapElementsState.userLocationEnabled;
        }
        if ((i14 & 16) != 0) {
            z18 = mapElementsState.indoorMapsEnabled;
        }
        boolean z19 = z18;
        boolean z24 = z16;
        return mapElementsState.copy(z14, z15, z24, z17, z19);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getCompassEnabled() {
        return this.compassEnabled;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getBuildingsEnabled() {
        return this.buildingsEnabled;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getMyLocationButtonEnabled() {
        return this.myLocationButtonEnabled;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getUserLocationEnabled() {
        return this.userLocationEnabled;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getIndoorMapsEnabled() {
        return this.indoorMapsEnabled;
    }

    @NotNull
    public final MapElementsState copy(boolean compassEnabled, boolean buildingsEnabled, boolean myLocationButtonEnabled, boolean userLocationEnabled, boolean indoorMapsEnabled) {
        return new MapElementsState(compassEnabled, buildingsEnabled, myLocationButtonEnabled, userLocationEnabled, indoorMapsEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MapElementsState)) {
            return false;
        }
        MapElementsState mapElementsState = (MapElementsState) other;
        return this.compassEnabled == mapElementsState.compassEnabled && this.buildingsEnabled == mapElementsState.buildingsEnabled && this.myLocationButtonEnabled == mapElementsState.myLocationButtonEnabled && this.userLocationEnabled == mapElementsState.userLocationEnabled && this.indoorMapsEnabled == mapElementsState.indoorMapsEnabled;
    }

    public final boolean getBuildingsEnabled() {
        return this.buildingsEnabled;
    }

    public final boolean getCompassEnabled() {
        return this.compassEnabled;
    }

    public final boolean getIndoorMapsEnabled() {
        return this.indoorMapsEnabled;
    }

    public final boolean getMyLocationButtonEnabled() {
        return this.myLocationButtonEnabled;
    }

    public final boolean getUserLocationEnabled() {
        return this.userLocationEnabled;
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.compassEnabled) * 31) + Boolean.hashCode(this.buildingsEnabled)) * 31) + Boolean.hashCode(this.myLocationButtonEnabled)) * 31) + Boolean.hashCode(this.userLocationEnabled)) * 31) + Boolean.hashCode(this.indoorMapsEnabled);
    }

    @NotNull
    public String toString() {
        return "MapElementsState(compassEnabled=" + this.compassEnabled + ", buildingsEnabled=" + this.buildingsEnabled + ", myLocationButtonEnabled=" + this.myLocationButtonEnabled + ", userLocationEnabled=" + this.userLocationEnabled + ", indoorMapsEnabled=" + this.indoorMapsEnabled + ")";
    }
}
