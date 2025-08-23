package com.google.android.gms.maps;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.StreetViewPanoramaCamera;
import com.google.android.gms.maps.model.StreetViewSource;

/* compiled from: com.google.android.gms:play-services-maps@@18.2.0 */
@SafeParcelable.Class(creator = "StreetViewPanoramaOptionsCreator")
@SafeParcelable.Reserved({1})
/* loaded from: classes10.dex */
public final class StreetViewPanoramaOptions extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<StreetViewPanoramaOptions> CREATOR = new zzaq();

    @SafeParcelable.Field(getter = "getStreetViewPanoramaCamera", m49763id = 2)
    private StreetViewPanoramaCamera zza;

    @SafeParcelable.Field(getter = "getPanoramaId", m49763id = 3)
    private String zzb;

    @SafeParcelable.Field(getter = "getPosition", m49763id = 4)
    private LatLng zzc;

    @SafeParcelable.Field(getter = "getRadius", m49763id = 5)
    private Integer zzd;

    @SafeParcelable.Field(getter = "getUserNavigationEnabledForParcel", m49763id = 6, type = "byte")
    private Boolean zze;

    @SafeParcelable.Field(getter = "getZoomGesturesEnabledForParcel", m49763id = 7, type = "byte")
    private Boolean zzf;

    @SafeParcelable.Field(getter = "getPanningGesturesEnabledForParcel", m49763id = 8, type = "byte")
    private Boolean zzg;

    @SafeParcelable.Field(getter = "getStreetNamesEnabledForParcel", m49763id = 9, type = "byte")
    private Boolean zzh;

    @SafeParcelable.Field(getter = "getUseViewLifecycleInFragmentForParcel", m49763id = 10, type = "byte")
    private Boolean zzi;

    @SafeParcelable.Field(getter = "getSource", m49763id = 11)
    private StreetViewSource zzj;

    public StreetViewPanoramaOptions() {
        Boolean bool = Boolean.TRUE;
        this.zze = bool;
        this.zzf = bool;
        this.zzg = bool;
        this.zzh = bool;
        this.zzj = StreetViewSource.DEFAULT;
    }

    public Boolean getPanningGesturesEnabled() {
        return this.zzg;
    }

    public String getPanoramaId() {
        return this.zzb;
    }

    public LatLng getPosition() {
        return this.zzc;
    }

    public Integer getRadius() {
        return this.zzd;
    }

    @NonNull
    public StreetViewSource getSource() {
        return this.zzj;
    }

    public Boolean getStreetNamesEnabled() {
        return this.zzh;
    }

    public StreetViewPanoramaCamera getStreetViewPanoramaCamera() {
        return this.zza;
    }

    public Boolean getUseViewLifecycleInFragment() {
        return this.zzi;
    }

    public Boolean getUserNavigationEnabled() {
        return this.zze;
    }

    public Boolean getZoomGesturesEnabled() {
        return this.zzf;
    }

    @NonNull
    public StreetViewPanoramaOptions panningGesturesEnabled(boolean z14) {
        this.zzg = Boolean.valueOf(z14);
        return this;
    }

    @NonNull
    public StreetViewPanoramaOptions panoramaCamera(StreetViewPanoramaCamera streetViewPanoramaCamera) {
        this.zza = streetViewPanoramaCamera;
        return this;
    }

    @NonNull
    public StreetViewPanoramaOptions panoramaId(String str) {
        this.zzb = str;
        return this;
    }

    @NonNull
    public StreetViewPanoramaOptions position(LatLng latLng) {
        this.zzc = latLng;
        return this;
    }

    @NonNull
    public StreetViewPanoramaOptions streetNamesEnabled(boolean z14) {
        this.zzh = Boolean.valueOf(z14);
        return this;
    }

    @NonNull
    public String toString() {
        return Objects.toStringHelper(this).add("PanoramaId", this.zzb).add("Position", this.zzc).add("Radius", this.zzd).add("Source", this.zzj).add("StreetViewPanoramaCamera", this.zza).add("UserNavigationEnabled", this.zze).add("ZoomGesturesEnabled", this.zzf).add("PanningGesturesEnabled", this.zzg).add("StreetNamesEnabled", this.zzh).add("UseViewLifecycleInFragment", this.zzi).toString();
    }

    @NonNull
    public StreetViewPanoramaOptions useViewLifecycleInFragment(boolean z14) {
        this.zzi = Boolean.valueOf(z14);
        return this;
    }

    @NonNull
    public StreetViewPanoramaOptions userNavigationEnabled(boolean z14) {
        this.zze = Boolean.valueOf(z14);
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i14) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 2, getStreetViewPanoramaCamera(), i14, false);
        SafeParcelWriter.writeString(parcel, 3, getPanoramaId(), false);
        SafeParcelWriter.writeParcelable(parcel, 4, getPosition(), i14, false);
        SafeParcelWriter.writeIntegerObject(parcel, 5, getRadius(), false);
        SafeParcelWriter.writeByte(parcel, 6, com.google.android.gms.maps.internal.zza.zza(this.zze));
        SafeParcelWriter.writeByte(parcel, 7, com.google.android.gms.maps.internal.zza.zza(this.zzf));
        SafeParcelWriter.writeByte(parcel, 8, com.google.android.gms.maps.internal.zza.zza(this.zzg));
        SafeParcelWriter.writeByte(parcel, 9, com.google.android.gms.maps.internal.zza.zza(this.zzh));
        SafeParcelWriter.writeByte(parcel, 10, com.google.android.gms.maps.internal.zza.zza(this.zzi));
        SafeParcelWriter.writeParcelable(parcel, 11, getSource(), i14, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    @NonNull
    public StreetViewPanoramaOptions zoomGesturesEnabled(boolean z14) {
        this.zzf = Boolean.valueOf(z14);
        return this;
    }

    @NonNull
    public StreetViewPanoramaOptions position(LatLng latLng, @NonNull StreetViewSource streetViewSource) {
        this.zzc = latLng;
        this.zzj = streetViewSource;
        return this;
    }

    @NonNull
    public StreetViewPanoramaOptions position(LatLng latLng, Integer num) {
        this.zzc = latLng;
        this.zzd = num;
        return this;
    }

    @SafeParcelable.Constructor
    public StreetViewPanoramaOptions(@SafeParcelable.Param(m49764id = 2) StreetViewPanoramaCamera streetViewPanoramaCamera, @SafeParcelable.Param(m49764id = 3) String str, @SafeParcelable.Param(m49764id = 4) LatLng latLng, @SafeParcelable.Param(m49764id = 5) Integer num, @SafeParcelable.Param(m49764id = 6) byte b14, @SafeParcelable.Param(m49764id = 7) byte b15, @SafeParcelable.Param(m49764id = 8) byte b16, @SafeParcelable.Param(m49764id = 9) byte b17, @SafeParcelable.Param(m49764id = 10) byte b18, @SafeParcelable.Param(m49764id = 11) StreetViewSource streetViewSource) {
        Boolean bool = Boolean.TRUE;
        this.zze = bool;
        this.zzf = bool;
        this.zzg = bool;
        this.zzh = bool;
        this.zzj = StreetViewSource.DEFAULT;
        this.zza = streetViewPanoramaCamera;
        this.zzc = latLng;
        this.zzd = num;
        this.zzb = str;
        this.zze = com.google.android.gms.maps.internal.zza.zzb(b14);
        this.zzf = com.google.android.gms.maps.internal.zza.zzb(b15);
        this.zzg = com.google.android.gms.maps.internal.zza.zzb(b16);
        this.zzh = com.google.android.gms.maps.internal.zza.zzb(b17);
        this.zzi = com.google.android.gms.maps.internal.zza.zzb(b18);
        this.zzj = streetViewSource;
    }

    @NonNull
    public StreetViewPanoramaOptions position(LatLng latLng, Integer num, @NonNull StreetViewSource streetViewSource) {
        this.zzc = latLng;
        this.zzd = num;
        this.zzj = streetViewSource;
        return this;
    }
}
