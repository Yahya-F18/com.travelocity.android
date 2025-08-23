package com.google.android.gms.tapandpay.issuer;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: com.google.android.gms:play-services-tapandpay@@18.3.3 */
@SafeParcelable.Class(creator = "GetPaymentCredentialsResponseCreator")
/* loaded from: classes10.dex */
public class GetPaymentCredentialsResponse extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<GetPaymentCredentialsResponse> CREATOR = new zzd();

    @SafeParcelable.Field(m49763id = 1)
    final byte[] zza;

    @SafeParcelable.Field(m49763id = 2)
    final byte[] zzb;

    /* compiled from: com.google.android.gms:play-services-tapandpay@@18.3.3 */
    public static class Builder {
        byte[] zza;
        byte[] zzb;

        @NonNull
        public GetPaymentCredentialsResponse build() {
            return new GetPaymentCredentialsResponse(this.zza, this.zzb);
        }

        @NonNull
        public Builder setGoogleOpaquePaymentCard(byte[] bArr) {
            this.zzb = bArr;
            return this;
        }

        @NonNull
        public Builder setOpaquePaymentCard(@NonNull byte[] bArr) {
            this.zza = bArr;
            return this;
        }
    }

    @SafeParcelable.Constructor
    public GetPaymentCredentialsResponse(@SafeParcelable.Param(m49764id = 1) byte[] bArr, @SafeParcelable.Param(m49764id = 2) byte[] bArr2) {
        this.zza = bArr;
        this.zzb = bArr2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i14) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeByteArray(parcel, 1, this.zza, false);
        SafeParcelWriter.writeByteArray(parcel, 2, this.zzb, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
