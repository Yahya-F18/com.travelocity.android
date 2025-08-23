package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.expedia.android.maps.api.DefaultPolylineConfiguration;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-maps@@18.2.0 */
@SafeParcelable.Class(creator = "PolygonOptionsCreator")
@SafeParcelable.Reserved({1})
/* loaded from: classes10.dex */
public final class PolygonOptions extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<PolygonOptions> CREATOR = new zzq();

    @SafeParcelable.Field(getter = "getPoints", m49763id = 2)
    private final List zza;

    @SafeParcelable.Field(getter = "getHolesForParcel", m49763id = 3, type = "java.util.List")
    private final List zzb;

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

    @SafeParcelable.Field(getter = "isGeodesic", m49763id = 9)
    private boolean zzh;

    @SafeParcelable.Field(getter = "isClickable", m49763id = 10)
    private boolean zzi;

    @SafeParcelable.Field(getter = "getStrokeJointType", m49763id = 11)
    private int zzj;

    @SafeParcelable.Field(getter = "getStrokePattern", m49763id = 12)
    private List zzk;

    public PolygonOptions() {
        this.zzc = 10.0f;
        this.zzd = DefaultPolylineConfiguration.color;
        this.zze = 0;
        this.zzf = 0.0f;
        this.zzg = true;
        this.zzh = false;
        this.zzi = false;
        this.zzj = 0;
        this.zzk = null;
        this.zza = new ArrayList();
        this.zzb = new ArrayList();
    }

    @NonNull
    public PolygonOptions add(@NonNull LatLng latLng) {
        Preconditions.checkNotNull(latLng, "point must not be null.");
        this.zza.add(latLng);
        return this;
    }

    @NonNull
    public PolygonOptions addAll(@NonNull Iterable<LatLng> iterable) {
        Preconditions.checkNotNull(iterable, "points must not be null.");
        Iterator<LatLng> it = iterable.iterator();
        while (it.hasNext()) {
            this.zza.add(it.next());
        }
        return this;
    }

    @NonNull
    public PolygonOptions addHole(@NonNull Iterable<LatLng> iterable) {
        Preconditions.checkNotNull(iterable, "points must not be null.");
        ArrayList arrayList = new ArrayList();
        Iterator<LatLng> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        this.zzb.add(arrayList);
        return this;
    }

    @NonNull
    public PolygonOptions clickable(boolean z14) {
        this.zzi = z14;
        return this;
    }

    @NonNull
    public PolygonOptions fillColor(int i14) {
        this.zze = i14;
        return this;
    }

    @NonNull
    public PolygonOptions geodesic(boolean z14) {
        this.zzh = z14;
        return this;
    }

    public int getFillColor() {
        return this.zze;
    }

    @NonNull
    public List<List<LatLng>> getHoles() {
        return this.zzb;
    }

    @NonNull
    public List<LatLng> getPoints() {
        return this.zza;
    }

    public int getStrokeColor() {
        return this.zzd;
    }

    public int getStrokeJointType() {
        return this.zzj;
    }

    public List<PatternItem> getStrokePattern() {
        return this.zzk;
    }

    public float getStrokeWidth() {
        return this.zzc;
    }

    public float getZIndex() {
        return this.zzf;
    }

    public boolean isClickable() {
        return this.zzi;
    }

    public boolean isGeodesic() {
        return this.zzh;
    }

    public boolean isVisible() {
        return this.zzg;
    }

    @NonNull
    public PolygonOptions strokeColor(int i14) {
        this.zzd = i14;
        return this;
    }

    @NonNull
    public PolygonOptions strokeJointType(int i14) {
        this.zzj = i14;
        return this;
    }

    @NonNull
    public PolygonOptions strokePattern(List<PatternItem> list) {
        this.zzk = list;
        return this;
    }

    @NonNull
    public PolygonOptions strokeWidth(float f14) {
        this.zzc = f14;
        return this;
    }

    @NonNull
    public PolygonOptions visible(boolean z14) {
        this.zzg = z14;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i14) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeTypedList(parcel, 2, getPoints(), false);
        SafeParcelWriter.writeList(parcel, 3, this.zzb, false);
        SafeParcelWriter.writeFloat(parcel, 4, getStrokeWidth());
        SafeParcelWriter.writeInt(parcel, 5, getStrokeColor());
        SafeParcelWriter.writeInt(parcel, 6, getFillColor());
        SafeParcelWriter.writeFloat(parcel, 7, getZIndex());
        SafeParcelWriter.writeBoolean(parcel, 8, isVisible());
        SafeParcelWriter.writeBoolean(parcel, 9, isGeodesic());
        SafeParcelWriter.writeBoolean(parcel, 10, isClickable());
        SafeParcelWriter.writeInt(parcel, 11, getStrokeJointType());
        SafeParcelWriter.writeTypedList(parcel, 12, getStrokePattern(), false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    @NonNull
    public PolygonOptions zIndex(float f14) {
        this.zzf = f14;
        return this;
    }

    @NonNull
    public PolygonOptions add(@NonNull LatLng... latLngArr) {
        Preconditions.checkNotNull(latLngArr, "points must not be null.");
        this.zza.addAll(Arrays.asList(latLngArr));
        return this;
    }

    @SafeParcelable.Constructor
    public PolygonOptions(@SafeParcelable.Param(m49764id = 2) List list, @SafeParcelable.Param(m49764id = 3) List list2, @SafeParcelable.Param(m49764id = 4) float f14, @SafeParcelable.Param(m49764id = 5) int i14, @SafeParcelable.Param(m49764id = 6) int i15, @SafeParcelable.Param(m49764id = 7) float f15, @SafeParcelable.Param(m49764id = 8) boolean z14, @SafeParcelable.Param(m49764id = 9) boolean z15, @SafeParcelable.Param(m49764id = 10) boolean z16, @SafeParcelable.Param(m49764id = 11) int i16, @SafeParcelable.Param(m49764id = 12) List list3) {
        this.zza = list;
        this.zzb = list2;
        this.zzc = f14;
        this.zzd = i14;
        this.zze = i15;
        this.zzf = f15;
        this.zzg = z14;
        this.zzh = z15;
        this.zzi = z16;
        this.zzj = i16;
        this.zzk = list3;
    }
}
