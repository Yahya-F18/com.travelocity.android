package com.expedia.android.maps.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.expedia.android.maps.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGCameraState.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\r\u0010\u0016\u001a\u00060\u0005j\u0002`\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\nHÆ\u0003J?\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\b\u0002\u0010\u0004\u001a\u00060\u0005j\u0002`\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0006\u0010\u001b\u001a\u00020\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u001cHÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001J\u0016\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006)"}, m122960d2 = {"Lcom/expedia/android/maps/api/EGCameraState;", "Landroid/os/Parcelable;", "center", "Lcom/expedia/android/maps/api/EGLatLng;", "zoomLevel", "", "Lcom/expedia/android/maps/api/ZoomLevel;", "bearing", "tilt", "bounds", "Lcom/expedia/android/maps/api/BoundsExhaustive;", "<init>", "(Lcom/expedia/android/maps/api/EGLatLng;FFFLcom/expedia/android/maps/api/BoundsExhaustive;)V", "getCenter", "()Lcom/expedia/android/maps/api/EGLatLng;", "getZoomLevel", "()F", "getBearing", "getTilt", "getBounds", "()Lcom/expedia/android/maps/api/BoundsExhaustive;", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class EGCameraState implements Parcelable {
    public static final int $stable = 0;

    @NotNull
    public static final Parcelable.Creator<EGCameraState> CREATOR = new Creator();
    private final float bearing;

    @NotNull
    private final BoundsExhaustive bounds;

    @NotNull
    private final EGLatLng center;
    private final float tilt;
    private final float zoomLevel;

    /* compiled from: EGCameraState.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Creator implements Parcelable.Creator<EGCameraState> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EGCameraState createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new EGCameraState(EGLatLng.CREATOR.createFromParcel(parcel), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), BoundsExhaustive.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EGCameraState[] newArray(int i14) {
            return new EGCameraState[i14];
        }
    }

    public EGCameraState(@NotNull EGLatLng center, float f14, float f15, float f16, @NotNull BoundsExhaustive bounds) {
        Intrinsics.checkNotNullParameter(center, "center");
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        this.center = center;
        this.zoomLevel = f14;
        this.bearing = f15;
        this.tilt = f16;
        this.bounds = bounds;
    }

    public static /* synthetic */ EGCameraState copy$default(EGCameraState eGCameraState, EGLatLng eGLatLng, float f14, float f15, float f16, BoundsExhaustive boundsExhaustive, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            eGLatLng = eGCameraState.center;
        }
        if ((i14 & 2) != 0) {
            f14 = eGCameraState.zoomLevel;
        }
        if ((i14 & 4) != 0) {
            f15 = eGCameraState.bearing;
        }
        if ((i14 & 8) != 0) {
            f16 = eGCameraState.tilt;
        }
        if ((i14 & 16) != 0) {
            boundsExhaustive = eGCameraState.bounds;
        }
        BoundsExhaustive boundsExhaustive2 = boundsExhaustive;
        float f17 = f15;
        return eGCameraState.copy(eGLatLng, f14, f17, f16, boundsExhaustive2);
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

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final BoundsExhaustive getBounds() {
        return this.bounds;
    }

    @NotNull
    public final EGCameraState copy(@NotNull EGLatLng center, float zoomLevel, float bearing, float tilt, @NotNull BoundsExhaustive bounds) {
        Intrinsics.checkNotNullParameter(center, "center");
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        return new EGCameraState(center, zoomLevel, bearing, tilt, bounds);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGCameraState)) {
            return false;
        }
        EGCameraState eGCameraState = (EGCameraState) other;
        return Intrinsics.m123810e(this.center, eGCameraState.center) && Float.compare(this.zoomLevel, eGCameraState.zoomLevel) == 0 && Float.compare(this.bearing, eGCameraState.bearing) == 0 && Float.compare(this.tilt, eGCameraState.tilt) == 0 && Intrinsics.m123810e(this.bounds, eGCameraState.bounds);
    }

    public final float getBearing() {
        return this.bearing;
    }

    @NotNull
    public final BoundsExhaustive getBounds() {
        return this.bounds;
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

    public int hashCode() {
        return (((((((this.center.hashCode() * 31) + Float.hashCode(this.zoomLevel)) * 31) + Float.hashCode(this.bearing)) * 31) + Float.hashCode(this.tilt)) * 31) + this.bounds.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGCameraState(center=" + this.center + ", zoomLevel=" + this.zoomLevel + ", bearing=" + this.bearing + ", tilt=" + this.tilt + ", bounds=" + this.bounds + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.center.writeToParcel(dest, flags);
        dest.writeFloat(this.zoomLevel);
        dest.writeFloat(this.bearing);
        dest.writeFloat(this.tilt);
        this.bounds.writeToParcel(dest, flags);
    }
}
