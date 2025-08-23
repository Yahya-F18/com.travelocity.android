package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-basement@@18.5.0 */
@KeepForSdk
@SafeParcelable.Class(creator = "WakeLockEventCreator")
@Deprecated
/* loaded from: classes10.dex */
public final class WakeLockEvent extends StatsEvent {

    @NonNull
    public static final Parcelable.Creator<WakeLockEvent> CREATOR = new zza();

    @SafeParcelable.VersionField(m49766id = 1)
    final int zza;

    @SafeParcelable.Field(getter = "getTimeMillis", m49763id = 2)
    private final long zzb;

    @SafeParcelable.Field(getter = "getEventType", m49763id = 11)
    private final int zzc;

    @SafeParcelable.Field(getter = "getWakeLockName", m49763id = 4)
    private final String zzd;

    @SafeParcelable.Field(getter = "getSecondaryWakeLockName", m49763id = 10)
    private final String zze;

    @SafeParcelable.Field(getter = "getCodePackage", m49763id = 17)
    private final String zzf;

    @SafeParcelable.Field(getter = "getWakeLockType", m49763id = 5)
    private final int zzg;

    @SafeParcelable.Field(getter = "getCallingPackages", m49763id = 6)
    private final List zzh;

    @SafeParcelable.Field(getter = "getEventKey", m49763id = 12)
    private final String zzi;

    @SafeParcelable.Field(getter = "getElapsedRealtime", m49763id = 8)
    private final long zzj;

    @SafeParcelable.Field(getter = "getDeviceState", m49763id = 14)
    private final int zzk;

    @SafeParcelable.Field(getter = "getHostPackage", m49763id = 13)
    private final String zzl;

    @SafeParcelable.Field(getter = "getBeginPowerPercentage", m49763id = 15)
    private final float zzm;

    @SafeParcelable.Field(getter = "getTimeout", m49763id = 16)
    private final long zzn;

    @SafeParcelable.Field(getter = "getAcquiredWithTimeout", m49763id = 18)
    private final boolean zzo;

    @SafeParcelable.Constructor
    public WakeLockEvent(@SafeParcelable.Param(m49764id = 1) int i14, @SafeParcelable.Param(m49764id = 2) long j14, @SafeParcelable.Param(m49764id = 11) int i15, @SafeParcelable.Param(m49764id = 4) String str, @SafeParcelable.Param(m49764id = 5) int i16, @SafeParcelable.Param(m49764id = 6) List list, @SafeParcelable.Param(m49764id = 12) String str2, @SafeParcelable.Param(m49764id = 8) long j15, @SafeParcelable.Param(m49764id = 14) int i17, @SafeParcelable.Param(m49764id = 10) String str3, @SafeParcelable.Param(m49764id = 13) String str4, @SafeParcelable.Param(m49764id = 15) float f14, @SafeParcelable.Param(m49764id = 16) long j16, @SafeParcelable.Param(m49764id = 17) String str5, @SafeParcelable.Param(m49764id = 18) boolean z14) {
        this.zza = i14;
        this.zzb = j14;
        this.zzc = i15;
        this.zzd = str;
        this.zze = str3;
        this.zzf = str5;
        this.zzg = i16;
        this.zzh = list;
        this.zzi = str2;
        this.zzj = j15;
        this.zzk = i17;
        this.zzl = str4;
        this.zzm = f14;
        this.zzn = j16;
        this.zzo = z14;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i14) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, this.zza);
        SafeParcelWriter.writeLong(parcel, 2, this.zzb);
        SafeParcelWriter.writeString(parcel, 4, this.zzd, false);
        SafeParcelWriter.writeInt(parcel, 5, this.zzg);
        SafeParcelWriter.writeStringList(parcel, 6, this.zzh, false);
        SafeParcelWriter.writeLong(parcel, 8, this.zzj);
        SafeParcelWriter.writeString(parcel, 10, this.zze, false);
        SafeParcelWriter.writeInt(parcel, 11, this.zzc);
        SafeParcelWriter.writeString(parcel, 12, this.zzi, false);
        SafeParcelWriter.writeString(parcel, 13, this.zzl, false);
        SafeParcelWriter.writeInt(parcel, 14, this.zzk);
        SafeParcelWriter.writeFloat(parcel, 15, this.zzm);
        SafeParcelWriter.writeLong(parcel, 16, this.zzn);
        SafeParcelWriter.writeString(parcel, 17, this.zzf, false);
        SafeParcelWriter.writeBoolean(parcel, 18, this.zzo);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final int zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final long zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    @NonNull
    public final String zzc() {
        List list = this.zzh;
        String strJoin = list == null ? "" : TextUtils.join(",", list);
        int i14 = this.zzk;
        String str = this.zze;
        String str2 = this.zzl;
        float f14 = this.zzm;
        String str3 = this.zzf;
        int i15 = this.zzg;
        String str4 = this.zzd;
        boolean z14 = this.zzo;
        StringBuilder sb4 = new StringBuilder();
        sb4.append("\t");
        sb4.append(str4);
        sb4.append("\t");
        sb4.append(i15);
        sb4.append("\t");
        sb4.append(strJoin);
        sb4.append("\t");
        sb4.append(i14);
        sb4.append("\t");
        if (str == null) {
            str = "";
        }
        sb4.append(str);
        sb4.append("\t");
        if (str2 == null) {
            str2 = "";
        }
        sb4.append(str2);
        sb4.append("\t");
        sb4.append(f14);
        sb4.append("\t");
        sb4.append(str3 != null ? str3 : "");
        sb4.append("\t");
        sb4.append(z14);
        return sb4.toString();
    }
}
