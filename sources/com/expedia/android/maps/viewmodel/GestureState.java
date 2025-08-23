package com.expedia.android.maps.viewmodel;

import com.expedia.android.maps.BuildConfig;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapUIState.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/android/maps/viewmodel/GestureState;", "", "rotationEnabled", "", "zoomEnabled", "scrollEnabled", "tiltEnabled", "<init>", "(ZZZZ)V", "getRotationEnabled", "()Z", "getZoomEnabled", "getScrollEnabled", "getTiltEnabled", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class GestureState {
    public static final int $stable = 0;
    private final boolean rotationEnabled;
    private final boolean scrollEnabled;
    private final boolean tiltEnabled;
    private final boolean zoomEnabled;

    public GestureState(boolean z14, boolean z15, boolean z16, boolean z17) {
        this.rotationEnabled = z14;
        this.zoomEnabled = z15;
        this.scrollEnabled = z16;
        this.tiltEnabled = z17;
    }

    public static /* synthetic */ GestureState copy$default(GestureState gestureState, boolean z14, boolean z15, boolean z16, boolean z17, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = gestureState.rotationEnabled;
        }
        if ((i14 & 2) != 0) {
            z15 = gestureState.zoomEnabled;
        }
        if ((i14 & 4) != 0) {
            z16 = gestureState.scrollEnabled;
        }
        if ((i14 & 8) != 0) {
            z17 = gestureState.tiltEnabled;
        }
        return gestureState.copy(z14, z15, z16, z17);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getRotationEnabled() {
        return this.rotationEnabled;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getZoomEnabled() {
        return this.zoomEnabled;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getScrollEnabled() {
        return this.scrollEnabled;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getTiltEnabled() {
        return this.tiltEnabled;
    }

    @NotNull
    public final GestureState copy(boolean rotationEnabled, boolean zoomEnabled, boolean scrollEnabled, boolean tiltEnabled) {
        return new GestureState(rotationEnabled, zoomEnabled, scrollEnabled, tiltEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GestureState)) {
            return false;
        }
        GestureState gestureState = (GestureState) other;
        return this.rotationEnabled == gestureState.rotationEnabled && this.zoomEnabled == gestureState.zoomEnabled && this.scrollEnabled == gestureState.scrollEnabled && this.tiltEnabled == gestureState.tiltEnabled;
    }

    public final boolean getRotationEnabled() {
        return this.rotationEnabled;
    }

    public final boolean getScrollEnabled() {
        return this.scrollEnabled;
    }

    public final boolean getTiltEnabled() {
        return this.tiltEnabled;
    }

    public final boolean getZoomEnabled() {
        return this.zoomEnabled;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.rotationEnabled) * 31) + Boolean.hashCode(this.zoomEnabled)) * 31) + Boolean.hashCode(this.scrollEnabled)) * 31) + Boolean.hashCode(this.tiltEnabled);
    }

    @NotNull
    public String toString() {
        return "GestureState(rotationEnabled=" + this.rotationEnabled + ", zoomEnabled=" + this.zoomEnabled + ", scrollEnabled=" + this.scrollEnabled + ", tiltEnabled=" + this.tiltEnabled + ")";
    }
}
