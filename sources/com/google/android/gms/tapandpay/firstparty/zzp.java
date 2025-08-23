package com.google.android.gms.tapandpay.firstparty;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: com.google.android.gms:play-services-tapandpay@@18.3.3 */
@ShowFirstParty
@SafeParcelable.Class(creator = "GetAllCardsResponseCreator")
@SafeParcelable.Reserved({1})
/* loaded from: classes10.dex */
public final class zzp extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzp> CREATOR = new zzq();

    @SafeParcelable.Field(m49763id = 2)
    final CardInfo[] zza;

    @SafeParcelable.Field(m49763id = 3)
    final AccountInfo zzb;

    @SafeParcelable.Field(m49763id = 4)
    final String zzc;

    @SafeParcelable.Field(m49763id = 5)
    final String zzd;

    @SafeParcelable.Field(m49763id = 6)
    final SparseArray zze;

    @SafeParcelable.Field(m49763id = 7)
    final byte[] zzf;

    @SafeParcelable.Constructor
    public zzp(@SafeParcelable.Param(m49764id = 2) CardInfo[] cardInfoArr, @SafeParcelable.Param(m49764id = 3) AccountInfo accountInfo, @SafeParcelable.Param(m49764id = 4) String str, @SafeParcelable.Param(m49764id = 5) String str2, @SafeParcelable.Param(m49764id = 6) SparseArray sparseArray, @SafeParcelable.Param(m49764id = 7) byte[] bArr) {
        this.zza = cardInfoArr;
        this.zzb = accountInfo;
        this.zzc = str;
        this.zzd = str2;
        this.zze = sparseArray;
        this.zzf = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i14) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeTypedArray(parcel, 2, this.zza, i14, false);
        SafeParcelWriter.writeParcelable(parcel, 3, this.zzb, i14, false);
        SafeParcelWriter.writeString(parcel, 4, this.zzc, false);
        SafeParcelWriter.writeString(parcel, 5, this.zzd, false);
        SafeParcelWriter.writeStringSparseArray(parcel, 6, this.zze, false);
        SafeParcelWriter.writeByteArray(parcel, 7, this.zzf, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
