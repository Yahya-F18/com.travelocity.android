package com.google.android.gms.tapandpay.issuer;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: com.google.android.gms:play-services-tapandpay@@18.3.3 */
@SafeParcelable.Class(creator = "TokenInfoCreator")
/* loaded from: classes10.dex */
public final class TokenInfo extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<TokenInfo> CREATOR = new zzk();

    @SafeParcelable.Field(m49763id = 1)
    final String zza;

    @SafeParcelable.Field(m49763id = 2)
    final String zzb;

    @SafeParcelable.Field(m49763id = 3)
    final String zzc;

    @SafeParcelable.Field(m49763id = 4)
    final String zzd;

    @SafeParcelable.Field(m49763id = 5)
    final int zze;

    @SafeParcelable.Field(m49763id = 6)
    final int zzf;

    @SafeParcelable.Field(m49763id = 7)
    final int zzg;

    @SafeParcelable.Field(m49763id = 8)
    final boolean zzh;

    @SafeParcelable.Field(m49763id = 9)
    final String zzi;

    @SafeParcelable.Constructor
    public TokenInfo(@SafeParcelable.Param(m49764id = 1) String str, @SafeParcelable.Param(m49764id = 2) String str2, @SafeParcelable.Param(m49764id = 3) String str3, @SafeParcelable.Param(m49764id = 4) String str4, @SafeParcelable.Param(m49764id = 5) int i14, @SafeParcelable.Param(m49764id = 6) int i15, @SafeParcelable.Param(m49764id = 7) int i16, @SafeParcelable.Param(m49764id = 8) boolean z14, @SafeParcelable.Param(m49764id = 9) String str5) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = str4;
        this.zze = i14;
        this.zzf = i15;
        this.zzg = i16;
        this.zzh = z14;
        this.zzi = str5;
    }

    @NonNull
    public String getDpanLastFour() {
        return this.zzd;
    }

    @NonNull
    public String getFpanLastFour() {
        return this.zzc;
    }

    public boolean getIsDefaultToken() {
        return this.zzh;
    }

    @NonNull
    public String getIssuerName() {
        return this.zzb;
    }

    @NonNull
    public String getIssuerTokenId() {
        return this.zza;
    }

    public int getNetwork() {
        return this.zzf;
    }

    @NonNull
    public String getPortfolioName() {
        return this.zzi;
    }

    public int getTokenServiceProvider() {
        return this.zze;
    }

    public int getTokenState() {
        return this.zzg;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i14) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, this.zza, false);
        SafeParcelWriter.writeString(parcel, 2, this.zzb, false);
        SafeParcelWriter.writeString(parcel, 3, this.zzc, false);
        SafeParcelWriter.writeString(parcel, 4, this.zzd, false);
        SafeParcelWriter.writeInt(parcel, 5, this.zze);
        SafeParcelWriter.writeInt(parcel, 6, this.zzf);
        SafeParcelWriter.writeInt(parcel, 7, this.zzg);
        SafeParcelWriter.writeBoolean(parcel, 8, this.zzh);
        SafeParcelWriter.writeString(parcel, 9, this.zzi, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
