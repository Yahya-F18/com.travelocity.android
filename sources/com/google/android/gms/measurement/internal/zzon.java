package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
@SafeParcelable.Class(creator = "UploadBatchParcelCreator")
/* loaded from: classes10.dex */
public final class zzon extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzon> CREATOR = new zzom();

    @SafeParcelable.Field(m49763id = 1)
    public final long zza;

    @SafeParcelable.Field(m49763id = 2)
    public byte[] zzb;

    @SafeParcelable.Field(m49763id = 3)
    public final String zzc;

    @SafeParcelable.Field(m49763id = 4)
    public final Bundle zzd;

    @SafeParcelable.Field(m49763id = 6)
    public final long zze;

    @SafeParcelable.Field(m49763id = 7)
    public String zzf;

    @SafeParcelable.Field(m49763id = 5)
    private final int zzg;

    public zzon(long j14, byte[] bArr, String str, Bundle bundle, int i14, long j15) {
        this(j14, bArr, str, bundle, i14, j15, "");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i14) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeLong(parcel, 1, this.zza);
        SafeParcelWriter.writeByteArray(parcel, 2, this.zzb, false);
        SafeParcelWriter.writeString(parcel, 3, this.zzc, false);
        SafeParcelWriter.writeBundle(parcel, 4, this.zzd, false);
        SafeParcelWriter.writeInt(parcel, 5, this.zzg);
        SafeParcelWriter.writeLong(parcel, 6, this.zze);
        SafeParcelWriter.writeString(parcel, 7, this.zzf, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    @SafeParcelable.Constructor
    public zzon(@SafeParcelable.Param(m49764id = 1) long j14, @SafeParcelable.Param(m49764id = 2) byte[] bArr, @SafeParcelable.Param(m49764id = 3) String str, @SafeParcelable.Param(m49764id = 4) Bundle bundle, @SafeParcelable.Param(m49764id = 5) int i14, @SafeParcelable.Param(m49764id = 6) long j15, @SafeParcelable.Param(m49764id = 7) String str2) {
        this.zza = j14;
        this.zzb = bArr;
        this.zzc = str;
        this.zzd = bundle;
        this.zzg = i14;
        this.zze = j15;
        this.zzf = str2;
    }
}
