package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
@SafeParcelable.Class(creator = "ConditionalUserPropertyParcelCreator")
/* loaded from: classes10.dex */
public final class zzag extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzag> CREATOR = new zzaj();

    @SafeParcelable.Field(m49763id = 2)
    public String zza;

    @SafeParcelable.Field(m49763id = 3)
    public String zzb;

    @SafeParcelable.Field(m49763id = 4)
    public zzpm zzc;

    @SafeParcelable.Field(m49763id = 5)
    public long zzd;

    @SafeParcelable.Field(m49763id = 6)
    public boolean zze;

    @SafeParcelable.Field(m49763id = 7)
    public String zzf;

    @SafeParcelable.Field(m49763id = 8)
    public zzbl zzg;

    @SafeParcelable.Field(m49763id = 9)
    public long zzh;

    @SafeParcelable.Field(m49763id = 10)
    public zzbl zzi;

    @SafeParcelable.Field(m49763id = 11)
    public long zzj;

    @SafeParcelable.Field(m49763id = 12)
    public zzbl zzk;

    public zzag(zzag zzagVar) {
        Preconditions.checkNotNull(zzagVar);
        this.zza = zzagVar.zza;
        this.zzb = zzagVar.zzb;
        this.zzc = zzagVar.zzc;
        this.zzd = zzagVar.zzd;
        this.zze = zzagVar.zze;
        this.zzf = zzagVar.zzf;
        this.zzg = zzagVar.zzg;
        this.zzh = zzagVar.zzh;
        this.zzi = zzagVar.zzi;
        this.zzj = zzagVar.zzj;
        this.zzk = zzagVar.zzk;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i14) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 2, this.zza, false);
        SafeParcelWriter.writeString(parcel, 3, this.zzb, false);
        SafeParcelWriter.writeParcelable(parcel, 4, this.zzc, i14, false);
        SafeParcelWriter.writeLong(parcel, 5, this.zzd);
        SafeParcelWriter.writeBoolean(parcel, 6, this.zze);
        SafeParcelWriter.writeString(parcel, 7, this.zzf, false);
        SafeParcelWriter.writeParcelable(parcel, 8, this.zzg, i14, false);
        SafeParcelWriter.writeLong(parcel, 9, this.zzh);
        SafeParcelWriter.writeParcelable(parcel, 10, this.zzi, i14, false);
        SafeParcelWriter.writeLong(parcel, 11, this.zzj);
        SafeParcelWriter.writeParcelable(parcel, 12, this.zzk, i14, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    @SafeParcelable.Constructor
    public zzag(@SafeParcelable.Param(m49764id = 2) String str, @SafeParcelable.Param(m49764id = 3) String str2, @SafeParcelable.Param(m49764id = 4) zzpm zzpmVar, @SafeParcelable.Param(m49764id = 5) long j14, @SafeParcelable.Param(m49764id = 6) boolean z14, @SafeParcelable.Param(m49764id = 7) String str3, @SafeParcelable.Param(m49764id = 8) zzbl zzblVar, @SafeParcelable.Param(m49764id = 9) long j15, @SafeParcelable.Param(m49764id = 10) zzbl zzblVar2, @SafeParcelable.Param(m49764id = 11) long j16, @SafeParcelable.Param(m49764id = 12) zzbl zzblVar3) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = zzpmVar;
        this.zzd = j14;
        this.zze = z14;
        this.zzf = str3;
        this.zzg = zzblVar;
        this.zzh = j15;
        this.zzi = zzblVar2;
        this.zzj = j16;
        this.zzk = zzblVar3;
    }
}
