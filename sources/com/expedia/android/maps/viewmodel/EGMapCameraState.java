package com.expedia.android.maps.viewmodel;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.Bounds;
import com.expedia.android.maps.api.EGLatLng;
import com.expediagroup.p150ui.platform.mojo.protocol.model.SpacingElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGMapCameraState.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0002\f\rB\u0019\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u0082\u0001\u0002\u000e\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/android/maps/viewmodel/EGMapCameraState;", "", "animateCamera", "", "animationDuration", "", "<init>", "(ZI)V", "getAnimateCamera", "()Z", "getAnimationDuration", "()I", "CenteredCamera", "BoundedCamera", "Lcom/expedia/android/maps/viewmodel/EGMapCameraState$BoundedCamera;", "Lcom/expedia/android/maps/viewmodel/EGMapCameraState$CenteredCamera;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class EGMapCameraState {
    public static final int $stable = 0;
    private final boolean animateCamera;
    private final int animationDuration;

    /* compiled from: EGMapCameraState.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/android/maps/viewmodel/EGMapCameraState$BoundedCamera;", "Lcom/expedia/android/maps/viewmodel/EGMapCameraState;", "bounds", "Lcom/expedia/android/maps/api/Bounds;", "_animateCamera", "", "_animationDuration", "", SpacingElement.JSON_PROPERTY_PADDING, "<init>", "(Lcom/expedia/android/maps/api/Bounds;ZII)V", "getBounds", "()Lcom/expedia/android/maps/api/Bounds;", "get_animateCamera", "()Z", "get_animationDuration", "()I", "getPadding", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "toString", "", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class BoundedCamera extends EGMapCameraState {
        public static final int $stable = 0;
        private final boolean _animateCamera;
        private final int _animationDuration;

        @NotNull
        private final Bounds bounds;
        private final int padding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BoundedCamera(@NotNull Bounds bounds, boolean z14, int i14, int i15) {
            super(z14, i14, null);
            Intrinsics.checkNotNullParameter(bounds, "bounds");
            this.bounds = bounds;
            this._animateCamera = z14;
            this._animationDuration = i14;
            this.padding = i15;
        }

        public static /* synthetic */ BoundedCamera copy$default(BoundedCamera boundedCamera, Bounds bounds, boolean z14, int i14, int i15, int i16, Object obj) {
            if ((i16 & 1) != 0) {
                bounds = boundedCamera.bounds;
            }
            if ((i16 & 2) != 0) {
                z14 = boundedCamera._animateCamera;
            }
            if ((i16 & 4) != 0) {
                i14 = boundedCamera._animationDuration;
            }
            if ((i16 & 8) != 0) {
                i15 = boundedCamera.padding;
            }
            return boundedCamera.copy(bounds, z14, i14, i15);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final Bounds getBounds() {
            return this.bounds;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean get_animateCamera() {
            return this._animateCamera;
        }

        /* renamed from: component3, reason: from getter */
        public final int get_animationDuration() {
            return this._animationDuration;
        }

        /* renamed from: component4, reason: from getter */
        public final int getPadding() {
            return this.padding;
        }

        @NotNull
        public final BoundedCamera copy(@NotNull Bounds bounds, boolean _animateCamera, int _animationDuration, int padding) {
            Intrinsics.checkNotNullParameter(bounds, "bounds");
            return new BoundedCamera(bounds, _animateCamera, _animationDuration, padding);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BoundedCamera)) {
                return false;
            }
            BoundedCamera boundedCamera = (BoundedCamera) other;
            return Intrinsics.m123810e(this.bounds, boundedCamera.bounds) && this._animateCamera == boundedCamera._animateCamera && this._animationDuration == boundedCamera._animationDuration && this.padding == boundedCamera.padding;
        }

        @NotNull
        public final Bounds getBounds() {
            return this.bounds;
        }

        public final int getPadding() {
            return this.padding;
        }

        public final boolean get_animateCamera() {
            return this._animateCamera;
        }

        public final int get_animationDuration() {
            return this._animationDuration;
        }

        public int hashCode() {
            return (((((this.bounds.hashCode() * 31) + Boolean.hashCode(this._animateCamera)) * 31) + Integer.hashCode(this._animationDuration)) * 31) + Integer.hashCode(this.padding);
        }

        @NotNull
        public String toString() {
            return "BoundedCamera(bounds=" + this.bounds + ", _animateCamera=" + this._animateCamera + ", _animationDuration=" + this._animationDuration + ", padding=" + this.padding + ")";
        }
    }

    /* compiled from: EGMapCameraState.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\r\u0010\u001a\u001a\u00060\u0005j\u0002`\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003J\t\u0010\u001e\u001a\u00020\fHÆ\u0003JI\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\b\u0002\u0010\u0004\u001a\u00060\u0005j\u0002`\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010 \u001a\u00020\n2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020\fHÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006&"}, m122960d2 = {"Lcom/expedia/android/maps/viewmodel/EGMapCameraState$CenteredCamera;", "Lcom/expedia/android/maps/viewmodel/EGMapCameraState;", "center", "Lcom/expedia/android/maps/api/EGLatLng;", "zoomLevel", "", "Lcom/expedia/android/maps/api/ZoomLevel;", "bearing", "tilt", "_animateCamera", "", "_animationDuration", "", "<init>", "(Lcom/expedia/android/maps/api/EGLatLng;FFFZI)V", "getCenter", "()Lcom/expedia/android/maps/api/EGLatLng;", "getZoomLevel", "()F", "getBearing", "getTilt", "get_animateCamera", "()Z", "get_animationDuration", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "toString", "", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class CenteredCamera extends EGMapCameraState {
        public static final int $stable = 0;
        private final boolean _animateCamera;
        private final int _animationDuration;
        private final float bearing;

        @NotNull
        private final EGLatLng center;
        private final float tilt;
        private final float zoomLevel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CenteredCamera(@NotNull EGLatLng center, float f14, float f15, float f16, boolean z14, int i14) {
            super(z14, i14, null);
            Intrinsics.checkNotNullParameter(center, "center");
            this.center = center;
            this.zoomLevel = f14;
            this.bearing = f15;
            this.tilt = f16;
            this._animateCamera = z14;
            this._animationDuration = i14;
        }

        public static /* synthetic */ CenteredCamera copy$default(CenteredCamera centeredCamera, EGLatLng eGLatLng, float f14, float f15, float f16, boolean z14, int i14, int i15, Object obj) {
            if ((i15 & 1) != 0) {
                eGLatLng = centeredCamera.center;
            }
            if ((i15 & 2) != 0) {
                f14 = centeredCamera.zoomLevel;
            }
            if ((i15 & 4) != 0) {
                f15 = centeredCamera.bearing;
            }
            if ((i15 & 8) != 0) {
                f16 = centeredCamera.tilt;
            }
            if ((i15 & 16) != 0) {
                z14 = centeredCamera._animateCamera;
            }
            if ((i15 & 32) != 0) {
                i14 = centeredCamera._animationDuration;
            }
            boolean z15 = z14;
            int i16 = i14;
            return centeredCamera.copy(eGLatLng, f14, f15, f16, z15, i16);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final EGLatLng getCenter() {
            return this.center;
        }

        /* renamed from: component2, reason: from getter */
        public final float getZoomLevel() {
            return this.zoomLevel;
        }

        /* renamed from: component3, reason: from getter */
        public final float getBearing() {
            return this.bearing;
        }

        /* renamed from: component4, reason: from getter */
        public final float getTilt() {
            return this.tilt;
        }

        /* renamed from: component5, reason: from getter */
        public final boolean get_animateCamera() {
            return this._animateCamera;
        }

        /* renamed from: component6, reason: from getter */
        public final int get_animationDuration() {
            return this._animationDuration;
        }

        @NotNull
        public final CenteredCamera copy(@NotNull EGLatLng center, float zoomLevel, float bearing, float tilt, boolean _animateCamera, int _animationDuration) {
            Intrinsics.checkNotNullParameter(center, "center");
            return new CenteredCamera(center, zoomLevel, bearing, tilt, _animateCamera, _animationDuration);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CenteredCamera)) {
                return false;
            }
            CenteredCamera centeredCamera = (CenteredCamera) other;
            return Intrinsics.m123810e(this.center, centeredCamera.center) && Float.compare(this.zoomLevel, centeredCamera.zoomLevel) == 0 && Float.compare(this.bearing, centeredCamera.bearing) == 0 && Float.compare(this.tilt, centeredCamera.tilt) == 0 && this._animateCamera == centeredCamera._animateCamera && this._animationDuration == centeredCamera._animationDuration;
        }

        public final float getBearing() {
            return this.bearing;
        }

        @NotNull
        public final EGLatLng getCenter() {
            return this.center;
        }

        public final float getTilt() {
            return this.tilt;
        }

        public final float getZoomLevel() {
            return this.zoomLevel;
        }

        public final boolean get_animateCamera() {
            return this._animateCamera;
        }

        public final int get_animationDuration() {
            return this._animationDuration;
        }

        public int hashCode() {
            return (((((((((this.center.hashCode() * 31) + Float.hashCode(this.zoomLevel)) * 31) + Float.hashCode(this.bearing)) * 31) + Float.hashCode(this.tilt)) * 31) + Boolean.hashCode(this._animateCamera)) * 31) + Integer.hashCode(this._animationDuration);
        }

        @NotNull
        public String toString() {
            return "CenteredCamera(center=" + this.center + ", zoomLevel=" + this.zoomLevel + ", bearing=" + this.bearing + ", tilt=" + this.tilt + ", _animateCamera=" + this._animateCamera + ", _animationDuration=" + this._animationDuration + ")";
        }
    }

    public /* synthetic */ EGMapCameraState(boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(z14, i14);
    }

    public final boolean getAnimateCamera() {
        return this.animateCamera;
    }

    public final int getAnimationDuration() {
        return this.animationDuration;
    }

    private EGMapCameraState(boolean z14, int i14) {
        this.animateCamera = z14;
        this.animationDuration = i14;
    }
}
