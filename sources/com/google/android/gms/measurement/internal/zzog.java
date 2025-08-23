package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
@SafeParcelable.Class(creator = "TriggerUriParcelCreator")
/* loaded from: classes10.dex */
public final class zzog extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzog> CREATOR = new zzoj();

    @SafeParcelable.Field(m49763id = 1)
    public final String zza;

    @SafeParcelable.Field(m49763id = 2)
    public final long zzb;

    @SafeParcelable.Field(m49763id = 3)
    public final int zzc;

    @SafeParcelable.Constructor
    public zzog(@SafeParcelable.Param(m49764id = 1) String str, @SafeParcelable.Param(m49764id = 2) long j14, @SafeParcelable.Param(m49764id = 3) int i14) {
        this.zza = str;
        this.zzb = j14;
        this.zzc = i14;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i14) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, this.zza, false);
        SafeParcelWriter.writeLong(parcel, 2, this.zzb);
        SafeParcelWriter.writeInt(parcel, 3, this.zzc);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
