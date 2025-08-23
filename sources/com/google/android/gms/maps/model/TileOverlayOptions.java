package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.maps.zzao;
import com.google.android.gms.internal.maps.zzap;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;

/* compiled from: com.google.android.gms:play-services-maps@@18.2.0 */
@SafeParcelable.Class(creator = "TileOverlayOptionsCreator")
@SafeParcelable.Reserved({1})
/* loaded from: classes10.dex */
public final class TileOverlayOptions extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<TileOverlayOptions> CREATOR = new zzah();

    @SafeParcelable.Field(getter = "getTileProviderDelegate", m49763id = 2, type = "android.os.IBinder")
    private zzap zza;
    private TileProvider zzb;

    @SafeParcelable.Field(getter = "isVisible", m49763id = 3)
    private boolean zzc;

    @SafeParcelable.Field(getter = "getZIndex", m49763id = 4)
    private float zzd;

    @SafeParcelable.Field(defaultValue = InterfaceC20301b.a.f69438p, getter = "getFadeIn", m49763id = 5)
    private boolean zze;

    @SafeParcelable.Field(getter = "getTransparency", m49763id = 6)
    private float zzf;

    public TileOverlayOptions() {
        this.zzc = true;
        this.zze = true;
        this.zzf = 0.0f;
    }

    @NonNull
    public TileOverlayOptions fadeIn(boolean z14) {
        this.zze = z14;
        return this;
    }

    public boolean getFadeIn() {
        return this.zze;
    }

    public TileProvider getTileProvider() {
        return this.zzb;
    }

    public float getTransparency() {
        return this.zzf;
    }

    public float getZIndex() {
        return this.zzd;
    }

    public boolean isVisible() {
        return this.zzc;
    }

    @NonNull
    public TileOverlayOptions tileProvider(@NonNull TileProvider tileProvider) {
        this.zzb = (TileProvider) Preconditions.checkNotNull(tileProvider, "tileProvider must not be null.");
        this.zza = new zzag(this, tileProvider);
        return this;
    }

    @NonNull
    public TileOverlayOptions transparency(float f14) {
        boolean z14 = false;
        if (f14 >= 0.0f && f14 <= 1.0f) {
            z14 = true;
        }
        Preconditions.checkArgument(z14, "Transparency must be in the range [0..1]");
        this.zzf = f14;
        return this;
    }

    @NonNull
    public TileOverlayOptions visible(boolean z14) {
        this.zzc = z14;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i14) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        zzap zzapVar = this.zza;
        SafeParcelWriter.writeIBinder(parcel, 2, zzapVar == null ? null : zzapVar.asBinder(), false);
        SafeParcelWriter.writeBoolean(parcel, 3, isVisible());
        SafeParcelWriter.writeFloat(parcel, 4, getZIndex());
        SafeParcelWriter.writeBoolean(parcel, 5, getFadeIn());
        SafeParcelWriter.writeFloat(parcel, 6, getTransparency());
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    @NonNull
    public TileOverlayOptions zIndex(float f14) {
        this.zzd = f14;
        return this;
    }

    @SafeParcelable.Constructor
    public TileOverlayOptions(@SafeParcelable.Param(m49764id = 2) IBinder iBinder, @SafeParcelable.Param(m49764id = 3) boolean z14, @SafeParcelable.Param(m49764id = 4) float f14, @SafeParcelable.Param(m49764id = 5) boolean z15, @SafeParcelable.Param(m49764id = 6) float f15) {
        this.zzc = true;
        this.zze = true;
        this.zzf = 0.0f;
        zzap zzapVarZzc = zzao.zzc(iBinder);
        this.zza = zzapVarZzc;
        this.zzb = zzapVarZzc == null ? null : new zzaf(this);
        this.zzc = z14;
        this.zzd = f14;
        this.zze = z15;
        this.zzf = f15;
    }
}
