package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: com.google.android.gms:play-services-location@@21.0.1 */
@ShowFirstParty
@SafeParcelable.Class(creator = "ActivityRecognitionRequestCreator")
@SafeParcelable.Reserved({1000})
/* loaded from: classes10.dex */
public final class zzb extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzb> CREATOR = new zzc();

    @SafeParcelable.Field(getter = "getIntervalMillis", m49763id = 1)
    private final long zza;

    @SafeParcelable.Field(getter = "getTriggerUpdate", m49763id = 2)
    private final boolean zzb;

    @SafeParcelable.Field(getter = "getWorkSource", m49763id = 3)
    private final WorkSource zzc;

    @SafeParcelable.Field(getter = "getTag", m49763id = 4)
    private final String zzd;

    @SafeParcelable.Field(getter = "getNondefaultActivities", m49763id = 5)
    private final int[] zze;

    @SafeParcelable.Field(getter = "getRequestSensorData", m49763id = 6)
    private final boolean zzf;

    @SafeParcelable.Field(getter = "getAccountName", m49763id = 7)
    private final String zzg;

    @SafeParcelable.Field(defaultValueUnchecked = "ActivityRecognitionRequest.DEFAULT_MAX_REPORT_LATENCY_MILLIS", getter = "getMaxReportLatencyMillis", m49763id = 8)
    private final long zzh;

    @SafeParcelable.Field(getter = "getContextAttributionTag", m49763id = 9)
    private String zzi;

    @SafeParcelable.Constructor
    public zzb(@SafeParcelable.Param(m49764id = 1) long j14, @SafeParcelable.Param(m49764id = 2) boolean z14, @SafeParcelable.Param(m49764id = 3) WorkSource workSource, @SafeParcelable.Param(m49764id = 4) String str, @SafeParcelable.Param(m49764id = 5) int[] iArr, @SafeParcelable.Param(m49764id = 6) boolean z15, @SafeParcelable.Param(m49764id = 7) String str2, @SafeParcelable.Param(m49764id = 8) long j15, @SafeParcelable.Param(m49764id = 9) String str3) {
        this.zza = j14;
        this.zzb = z14;
        this.zzc = workSource;
        this.zzd = str;
        this.zze = iArr;
        this.zzf = z15;
        this.zzg = str2;
        this.zzh = j15;
        this.zzi = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i14) {
        Preconditions.checkNotNull(parcel);
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeLong(parcel, 1, this.zza);
        SafeParcelWriter.writeBoolean(parcel, 2, this.zzb);
        SafeParcelWriter.writeParcelable(parcel, 3, this.zzc, i14, false);
        SafeParcelWriter.writeString(parcel, 4, this.zzd, false);
        SafeParcelWriter.writeIntArray(parcel, 5, this.zze, false);
        SafeParcelWriter.writeBoolean(parcel, 6, this.zzf);
        SafeParcelWriter.writeString(parcel, 7, this.zzg, false);
        SafeParcelWriter.writeLong(parcel, 8, this.zzh);
        SafeParcelWriter.writeString(parcel, 9, this.zzi, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    public final zzb zza(String str) {
        this.zzi = str;
        return this;
    }
}
