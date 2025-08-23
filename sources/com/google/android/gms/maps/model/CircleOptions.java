package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.expedia.android.maps.api.DefaultPolylineConfiguration;
import com.expedia.p125lx.common.MapConstants;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-maps@@18.2.0 */
@SafeParcelable.Class(creator = "CircleOptionsCreator")
@SafeParcelable.Reserved({1})
/* loaded from: classes10.dex */
public final class CircleOptions extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<CircleOptions> CREATOR = new zzc();

    @SafeParcelable.Field(getter = "getCenter", m49763id = 2)
    private LatLng zza;

    @SafeParcelable.Field(getter = "getRadius", m49763id = 3)
    private double zzb;

    @SafeParcelable.Field(getter = "getStrokeWidth", m49763id = 4)
    private float zzc;

    @SafeParcelable.Field(getter = "getStrokeColor", m49763id = 5)
    private int zzd;

    @SafeParcelable.Field(getter = "getFillColor", m49763id = 6)
    private int zze;

    @SafeParcelable.Field(getter = "getZIndex", m49763id = 7)
    private float zzf;

    @SafeParcelable.Field(getter = "isVisible", m49763id = 8)
    private boolean zzg;

    @SafeParcelable.Field(getter = "isClickable", m49763id = 9)
    private boolean zzh;

    @SafeParcelable.Field(getter = "getStrokePattern", m49763id = 10)
    private List zzi;

    public CircleOptions() {
        this.zza = null;
        this.zzb = MapConstants.DEFAULT_COORDINATE;
        this.zzc = 10.0f;
        this.zzd = DefaultPolylineConfiguration.color;
        this.zze = 0;
        this.zzf = 0.0f;
        this.zzg = true;
        this.zzh = false;
        this.zzi = null;
    }

    @NonNull
    public CircleOptions center(@NonNull LatLng latLng) {
        Preconditions.checkNotNull(latLng, "center must not be null.");
        this.zza = latLng;
        return this;
    }

    @NonNull
    public CircleOptions clickable(boolean z14) {
        this.zzh = z14;
        return this;
    }

    @NonNull
    public CircleOptions fillColor(int i14) {
        this.zze = i14;
        return this;
    }

    public LatLng getCenter() {
        return this.zza;
    }

    public int getFillColor() {
        return this.zze;
    }

    public double getRadius() {
        return this.zzb;
    }

    public int getStrokeColor() {
        return this.zzd;
    }

    public List<PatternItem> getStrokePattern() {
        return this.zzi;
    }

    public float getStrokeWidth() {
        return this.zzc;
    }

    public float getZIndex() {
        return this.zzf;
    }

    public boolean isClickable() {
        return this.zzh;
    }

    public boolean isVisible() {
        return this.zzg;
    }

    @NonNull
    public CircleOptions radius(double d14) {
        this.zzb = d14;
        return this;
    }

    @NonNull
    public CircleOptions strokeColor(int i14) {
        this.zzd = i14;
        return this;
    }

    @NonNull
    public CircleOptions strokePattern(List<PatternItem> list) {
        this.zzi = list;
        return this;
    }

    @NonNull
    public CircleOptions strokeWidth(float f14) {
        this.zzc = f14;
        return this;
    }

    @NonNull
    public CircleOptions visible(boolean z14) {
        this.zzg = z14;
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i14) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 2, getCenter(), i14, false);
        SafeParcelWriter.writeDouble(parcel, 3, getRadius());
        SafeParcelWriter.writeFloat(parcel, 4, getStrokeWidth());
        SafeParcelWriter.writeInt(parcel, 5, getStrokeColor());
        SafeParcelWriter.writeInt(parcel, 6, getFillColor());
        SafeParcelWriter.writeFloat(parcel, 7, getZIndex());
        SafeParcelWriter.writeBoolean(parcel, 8, isVisible());
        SafeParcelWriter.writeBoolean(parcel, 9, isClickable());
        SafeParcelWriter.writeTypedList(parcel, 10, getStrokePattern(), false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    @NonNull
    public CircleOptions zIndex(float f14) {
        this.zzf = f14;
        return this;
    }

    @SafeParcelable.Constructor
    public CircleOptions(@SafeParcelable.Param(m49764id = 2) LatLng latLng, @SafeParcelable.Param(m49764id = 3) double d14, @SafeParcelable.Param(m49764id = 4) float f14, @SafeParcelable.Param(m49764id = 5) int i14, @SafeParcelable.Param(m49764id = 6) int i15, @SafeParcelable.Param(m49764id = 7) float f15, @SafeParcelable.Param(m49764id = 8) boolean z14, @SafeParcelable.Param(m49764id = 9) boolean z15, @SafeParcelable.Param(m49764id = 10) List list) {
        this.zza = latLng;
        this.zzb = d14;
        this.zzc = f14;
        this.zzd = i14;
        this.zze = i15;
        this.zzf = f15;
        this.zzg = z14;
        this.zzh = z15;
        this.zzi = list;
    }
}
