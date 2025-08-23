package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
@SafeParcelable.Class(creator = "BatchUploadStatusParcelCreator")
/* loaded from: classes10.dex */
public final class zzae extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzae> CREATOR = new zzah();

    @SafeParcelable.Field(m49763id = 1)
    public final long zza;

    @SafeParcelable.Field(m49763id = 2)
    public final int zzb;

    @SafeParcelable.Field(m49763id = 3)
    public final long zzc;

    @SafeParcelable.Constructor
    public zzae(@SafeParcelable.Param(m49764id = 1) long j14, @SafeParcelable.Param(m49764id = 2) int i14, @SafeParcelable.Param(m49764id = 3) long j15) {
        this.zza = j14;
        this.zzb = i14;
        this.zzc = j15;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i14) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeLong(parcel, 1, this.zza);
        SafeParcelWriter.writeInt(parcel, 2, this.zzb);
        SafeParcelWriter.writeLong(parcel, 3, this.zzc);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
