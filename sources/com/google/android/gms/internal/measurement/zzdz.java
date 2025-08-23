package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
@SafeParcelable.Class(creator = "InitializationParamsCreator")
/* loaded from: classes10.dex */
public final class zzdz extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzdz> CREATOR = new zzec();

    @SafeParcelable.Field(m49763id = 1)
    public final long zza;

    @SafeParcelable.Field(m49763id = 2)
    public final long zzb;

    @SafeParcelable.Field(m49763id = 3)
    public final boolean zzc;

    @SafeParcelable.Field(m49763id = 4)
    public final String zzd;

    @SafeParcelable.Field(m49763id = 5)
    public final String zze;

    @SafeParcelable.Field(m49763id = 6)
    public final String zzf;

    @SafeParcelable.Field(m49763id = 7)
    public final Bundle zzg;

    @SafeParcelable.Field(m49763id = 8)
    public final String zzh;

    @SafeParcelable.Constructor
    public zzdz(@SafeParcelable.Param(m49764id = 1) long j14, @SafeParcelable.Param(m49764id = 2) long j15, @SafeParcelable.Param(m49764id = 3) boolean z14, @SafeParcelable.Param(m49764id = 4) String str, @SafeParcelable.Param(m49764id = 5) String str2, @SafeParcelable.Param(m49764id = 6) String str3, @SafeParcelable.Param(m49764id = 7) Bundle bundle, @SafeParcelable.Param(m49764id = 8) String str4) {
        this.zza = j14;
        this.zzb = j15;
        this.zzc = z14;
        this.zzd = str;
        this.zze = str2;
        this.zzf = str3;
        this.zzg = bundle;
        this.zzh = str4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i14) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeLong(parcel, 1, this.zza);
        SafeParcelWriter.writeLong(parcel, 2, this.zzb);
        SafeParcelWriter.writeBoolean(parcel, 3, this.zzc);
        SafeParcelWriter.writeString(parcel, 4, this.zzd, false);
        SafeParcelWriter.writeString(parcel, 5, this.zze, false);
        SafeParcelWriter.writeString(parcel, 6, this.zzf, false);
        SafeParcelWriter.writeBundle(parcel, 7, this.zzg, false);
        SafeParcelWriter.writeString(parcel, 8, this.zzh, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
