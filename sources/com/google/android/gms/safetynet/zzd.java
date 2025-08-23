package com.google.android.gms.safetynet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: com.google.android.gms:play-services-safetynet@@17.0.1 */
@SafeParcelable.Class(creator = "HarmfulAppsInfoCreator")
@SafeParcelable.Reserved({1})
/* loaded from: classes10.dex */
public final class zzd extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzd> CREATOR = new zze();

    @SafeParcelable.Field(m49763id = 2)
    public final long zza;

    @SafeParcelable.Field(m49763id = 3)
    public final HarmfulAppsData[] zzb;

    @SafeParcelable.Field(m49763id = 4)
    public final int zzc;

    @SafeParcelable.Field(m49763id = 5)
    public final boolean zzd;

    @SafeParcelable.Constructor
    public zzd(@SafeParcelable.Param(m49764id = 2) long j14, @SafeParcelable.Param(m49764id = 3) HarmfulAppsData[] harmfulAppsDataArr, @SafeParcelable.Param(m49764id = 4) int i14, @SafeParcelable.Param(m49764id = 5) boolean z14) {
        this.zza = j14;
        this.zzb = harmfulAppsDataArr;
        this.zzd = z14;
        if (z14) {
            this.zzc = i14;
        } else {
            this.zzc = -1;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i14) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeLong(parcel, 2, this.zza);
        SafeParcelWriter.writeTypedArray(parcel, 3, this.zzb, i14, false);
        SafeParcelWriter.writeInt(parcel, 4, this.zzc);
        SafeParcelWriter.writeBoolean(parcel, 5, this.zzd);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
