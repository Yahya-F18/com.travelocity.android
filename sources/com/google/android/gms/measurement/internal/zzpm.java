package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
@SafeParcelable.Class(creator = "UserAttributeParcelCreator")
/* loaded from: classes10.dex */
public final class zzpm extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzpm> CREATOR = new zzpl();

    @SafeParcelable.Field(m49763id = 2)
    public final String zza;

    @SafeParcelable.Field(m49763id = 3)
    public final long zzb;

    @SafeParcelable.Field(m49763id = 4)
    public final Long zzc;

    @SafeParcelable.Field(m49763id = 6)
    public final String zzd;

    @SafeParcelable.Field(m49763id = 7)
    public final String zze;

    @SafeParcelable.Field(m49763id = 8)
    public final Double zzf;

    @SafeParcelable.Field(m49763id = 1)
    private final int zzg;

    public zzpm(zzpo zzpoVar) {
        this(zzpoVar.zzc, zzpoVar.zzd, zzpoVar.zze, zzpoVar.zzb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i14) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, this.zzg);
        SafeParcelWriter.writeString(parcel, 2, this.zza, false);
        SafeParcelWriter.writeLong(parcel, 3, this.zzb);
        SafeParcelWriter.writeLongObject(parcel, 4, this.zzc, false);
        SafeParcelWriter.writeFloatObject(parcel, 5, null, false);
        SafeParcelWriter.writeString(parcel, 6, this.zzd, false);
        SafeParcelWriter.writeString(parcel, 7, this.zze, false);
        SafeParcelWriter.writeDoubleObject(parcel, 8, this.zzf, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    public final Object zza() {
        Long l14 = this.zzc;
        if (l14 != null) {
            return l14;
        }
        Double d14 = this.zzf;
        if (d14 != null) {
            return d14;
        }
        String str = this.zzd;
        if (str != null) {
            return str;
        }
        return null;
    }

    public zzpm(String str, long j14, Object obj, String str2) {
        Preconditions.checkNotEmpty(str);
        this.zzg = 2;
        this.zza = str;
        this.zzb = j14;
        this.zze = str2;
        if (obj == null) {
            this.zzc = null;
            this.zzf = null;
            this.zzd = null;
            return;
        }
        if (obj instanceof Long) {
            this.zzc = (Long) obj;
            this.zzf = null;
            this.zzd = null;
        } else if (obj instanceof String) {
            this.zzc = null;
            this.zzf = null;
            this.zzd = (String) obj;
        } else {
            if (!(obj instanceof Double)) {
                throw new IllegalArgumentException("User attribute given of un-supported type");
            }
            this.zzc = null;
            this.zzf = (Double) obj;
            this.zzd = null;
        }
    }

    @SafeParcelable.Constructor
    public zzpm(@SafeParcelable.Param(m49764id = 1) int i14, @SafeParcelable.Param(m49764id = 2) String str, @SafeParcelable.Param(m49764id = 3) long j14, @SafeParcelable.Param(m49764id = 4) Long l14, @SafeParcelable.Param(m49764id = 5) Float f14, @SafeParcelable.Param(m49764id = 6) String str2, @SafeParcelable.Param(m49764id = 7) String str3, @SafeParcelable.Param(m49764id = 8) Double d14) {
        this.zzg = i14;
        this.zza = str;
        this.zzb = j14;
        this.zzc = l14;
        if (i14 == 1) {
            this.zzf = f14 != null ? Double.valueOf(f14.doubleValue()) : null;
        } else {
            this.zzf = d14;
        }
        this.zzd = str2;
        this.zze = str3;
    }
}
