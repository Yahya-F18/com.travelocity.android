package com.google.android.gms.tapandpay.firstparty;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;

/* compiled from: com.google.android.gms:play-services-tapandpay@@18.3.3 */
@ShowFirstParty
@SafeParcelable.Class(creator = "CardRewardsInfoCreator")
/* loaded from: classes10.dex */
public final class zze extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zze> CREATOR = new zzf();

    @SafeParcelable.Field(m49763id = 1)
    final long zza;

    @SafeParcelable.Field(m49763id = 2)
    final String zzb;

    @SafeParcelable.Field(m49763id = 3)
    final String zzc;

    @SafeParcelable.Field(m49763id = 4)
    final String zzd;

    @SafeParcelable.Field(m49763id = 5)
    final String zze;

    @SafeParcelable.Constructor
    public zze(@SafeParcelable.Param(m49764id = 1) long j14, @SafeParcelable.Param(m49764id = 2) String str, @SafeParcelable.Param(m49764id = 3) String str2, @SafeParcelable.Param(m49764id = 4) String str3, @SafeParcelable.Param(m49764id = 5) String str4) {
        this.zza = j14;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = str3;
        this.zze = str4;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zze) {
            zze zzeVar = (zze) obj;
            if (Objects.equal(Long.valueOf(this.zza), Long.valueOf(zzeVar.zza)) && Objects.equal(this.zzb, zzeVar.zzb) && Objects.equal(this.zzc, zzeVar.zzc) && Objects.equal(this.zzd, zzeVar.zzd) && Objects.equal(this.zze, zzeVar.zze)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(Long.valueOf(this.zza), this.zzb, this.zzc, this.zzd, this.zze);
    }

    public final String toString() {
        return Objects.toStringHelper(this).add("expirationTimestamp", Long.valueOf(this.zza)).add("websiteUrl", this.zzb).add("websiteRedirectText", this.zzc).add("legalDisclaimer", this.zzd).add(OTUXParamsKeys.OT_UX_SUMMARY, this.zze).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i14) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeLong(parcel, 1, this.zza);
        SafeParcelWriter.writeString(parcel, 2, this.zzb, false);
        SafeParcelWriter.writeString(parcel, 3, this.zzc, false);
        SafeParcelWriter.writeString(parcel, 4, this.zzd, false);
        SafeParcelWriter.writeString(parcel, 5, this.zze, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
