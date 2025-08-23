package com.google.android.gms.tapandpay.issuer;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: com.google.android.gms:play-services-tapandpay@@18.3.3 */
@SafeParcelable.Class(creator = "GetPaymentCredentialsRequestCreator")
/* loaded from: classes10.dex */
public class GetPaymentCredentialsRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<GetPaymentCredentialsRequest> CREATOR = new zzc();

    @SafeParcelable.Field(m49763id = 1)
    final String zza;

    @SafeParcelable.Field(m49763id = 2)
    final String zzb;

    @SafeParcelable.Field(m49763id = 3)
    final String zzc;

    @SafeParcelable.Field(m49763id = 4)
    final String zzd;

    @SafeParcelable.Field(m49763id = 5)
    final boolean zze;

    /* compiled from: com.google.android.gms:play-services-tapandpay@@18.3.3 */
    public static class Builder {
        private String zza;
        private String zzb;
        private String zzc;
        private String zzd;
        private boolean zze;

        @NonNull
        public GetPaymentCredentialsRequest build() {
            return new GetPaymentCredentialsRequest(this.zza, this.zzb, this.zzc, this.zzd, this.zze);
        }

        @NonNull
        public Builder setGoogleOpaquePaymentCardRequested(boolean z14) {
            this.zze = z14;
            return this;
        }

        @NonNull
        public Builder setServerSessionId(@NonNull String str) {
            this.zzd = str;
            return this;
        }

        @NonNull
        public Builder setStableHardwareId(@NonNull String str) {
            this.zza = str;
            return this;
        }

        @NonNull
        public Builder setTokenRequestorId(@NonNull String str) {
            this.zzc = str;
            return this;
        }

        @NonNull
        public Builder setWalletId(@NonNull String str) {
            this.zzb = str;
            return this;
        }
    }

    @SafeParcelable.Constructor
    public GetPaymentCredentialsRequest(@SafeParcelable.Param(m49764id = 1) String str, @SafeParcelable.Param(m49764id = 2) String str2, @SafeParcelable.Param(m49764id = 3) String str3, @SafeParcelable.Param(m49764id = 4) String str4, @SafeParcelable.Param(m49764id = 5) boolean z14) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = str4;
        this.zze = z14;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i14) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, this.zza, false);
        SafeParcelWriter.writeString(parcel, 2, this.zzb, false);
        SafeParcelWriter.writeString(parcel, 3, this.zzc, false);
        SafeParcelWriter.writeString(parcel, 4, this.zzd, false);
        SafeParcelWriter.writeBoolean(parcel, 5, this.zze);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
