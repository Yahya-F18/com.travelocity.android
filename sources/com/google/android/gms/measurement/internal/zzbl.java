package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
@SafeParcelable.Class(creator = "EventParcelCreator")
@SafeParcelable.Reserved({1})
/* loaded from: classes10.dex */
public final class zzbl extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbl> CREATOR = new zzbk();

    @SafeParcelable.Field(m49763id = 2)
    public final String zza;

    @SafeParcelable.Field(m49763id = 3)
    public final zzbg zzb;

    @SafeParcelable.Field(m49763id = 4)
    public final String zzc;

    @SafeParcelable.Field(m49763id = 5)
    public final long zzd;

    public zzbl(zzbl zzblVar, long j14) {
        Preconditions.checkNotNull(zzblVar);
        this.zza = zzblVar.zza;
        this.zzb = zzblVar.zzb;
        this.zzc = zzblVar.zzc;
        this.zzd = j14;
    }

    public final String toString() {
        return "origin=" + this.zzc + ",name=" + this.zza + ",params=" + String.valueOf(this.zzb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i14) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 2, this.zza, false);
        SafeParcelWriter.writeParcelable(parcel, 3, this.zzb, i14, false);
        SafeParcelWriter.writeString(parcel, 4, this.zzc, false);
        SafeParcelWriter.writeLong(parcel, 5, this.zzd);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    @SafeParcelable.Constructor
    public zzbl(@SafeParcelable.Param(m49764id = 2) String str, @SafeParcelable.Param(m49764id = 3) zzbg zzbgVar, @SafeParcelable.Param(m49764id = 4) String str2, @SafeParcelable.Param(m49764id = 5) long j14) {
        this.zza = str;
        this.zzb = zzbgVar;
        this.zzc = str2;
        this.zzd = j14;
    }
}
