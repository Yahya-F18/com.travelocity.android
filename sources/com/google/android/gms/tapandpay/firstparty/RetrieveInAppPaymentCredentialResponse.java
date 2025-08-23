package com.google.android.gms.tapandpay.firstparty;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: com.google.android.gms:play-services-tapandpay@@18.3.3 */
@ShowFirstParty
@SafeParcelable.Class(creator = "RetrieveInAppPaymentCredentialResponseCreator")
@SafeParcelable.Reserved({1})
/* loaded from: classes10.dex */
public class RetrieveInAppPaymentCredentialResponse extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<RetrieveInAppPaymentCredentialResponse> CREATOR = new zzar();

    @SafeParcelable.Field(m49763id = 2)
    final String zza;

    @SafeParcelable.Field(m49763id = 3)
    final byte[] zzb;

    @SafeParcelable.Field(m49763id = 4)
    final int zzc;

    @SafeParcelable.Field(m49763id = 5)
    final int zzd;

    @SafeParcelable.Field(m49763id = 6)
    final String zze;

    @SafeParcelable.Field(m49763id = 7)
    final String zzf;

    @SafeParcelable.Constructor
    public RetrieveInAppPaymentCredentialResponse(@SafeParcelable.Param(m49764id = 2) String str, @SafeParcelable.Param(m49764id = 3) byte[] bArr, @SafeParcelable.Param(m49764id = 4) int i14, @SafeParcelable.Param(m49764id = 5) int i15, @SafeParcelable.Param(m49764id = 6) String str2, @SafeParcelable.Param(m49764id = 7) String str3) {
        this.zza = str;
        this.zzb = bArr;
        this.zzc = i14;
        this.zzd = i15;
        this.zze = str2;
        this.zzf = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i14) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 2, this.zza, false);
        SafeParcelWriter.writeByteArray(parcel, 3, this.zzb, false);
        SafeParcelWriter.writeInt(parcel, 4, this.zzc);
        SafeParcelWriter.writeInt(parcel, 5, this.zzd);
        SafeParcelWriter.writeString(parcel, 6, this.zze, false);
        SafeParcelWriter.writeString(parcel, 7, this.zzf, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
