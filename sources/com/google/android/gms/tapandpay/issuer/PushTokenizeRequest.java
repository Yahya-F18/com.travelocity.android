package com.google.android.gms.tapandpay.issuer;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.concurrent.Executor;

/* compiled from: com.google.android.gms:play-services-tapandpay@@18.3.3 */
@SafeParcelable.Class(creator = "PushTokenizeRequestCreator")
@SafeParcelable.Reserved({1})
/* loaded from: classes10.dex */
public class PushTokenizeRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<PushTokenizeRequest> CREATOR = new zzi();

    @SafeParcelable.Field(m49763id = 2)
    final int zza;

    @SafeParcelable.Field(m49763id = 3)
    final int zzb;

    @SafeParcelable.Field(m49763id = 4)
    final byte[] zzc;

    @SafeParcelable.Field(m49763id = 5)
    final String zzd;

    @SafeParcelable.Field(m49763id = 6)
    final String zze;

    @SafeParcelable.Field(m49763id = 7)
    final UserAddress zzf;

    @SafeParcelable.Field(m49763id = 8)
    final boolean zzg;

    @SafeParcelable.Field(m49763id = 9)
    final int[] zzh;

    @SafeParcelable.Field(m49763id = 10)
    final IBinder zzi;

    /* compiled from: com.google.android.gms:play-services-tapandpay@@18.3.3 */
    public static class Builder {
        private int zza;
        private int zzb;
        private byte[] zzc;
        private String zzd;
        private String zze;
        private UserAddress zzf;
        private boolean zzg;
        private Executor zzh;
        private WalletAvailabilityChecker zzi;
        private PaymentCredentialsGenerator zzj;

        @NonNull
        public PushTokenizeRequest build() {
            PushTokenizeCallbacks pushTokenizeCallbacksTryCreate = PushTokenizeCallbacks.tryCreate(this.zzh, this.zzi, this.zzj);
            int i14 = this.zza;
            int i15 = this.zzb;
            byte[] bArr = this.zzc;
            String str = this.zzd;
            String str2 = this.zze;
            UserAddress userAddress = this.zzf;
            boolean z14 = this.zzg;
            int[] supportedCallbackRequestTypes = pushTokenizeCallbacksTryCreate == null ? new int[0] : pushTokenizeCallbacksTryCreate.getSupportedCallbackRequestTypes();
            if (pushTokenizeCallbacksTryCreate == null) {
                pushTokenizeCallbacksTryCreate = null;
            }
            return new PushTokenizeRequest(i14, i15, bArr, str, str2, userAddress, z14, supportedCallbackRequestTypes, pushTokenizeCallbacksTryCreate);
        }

        @NonNull
        public Builder setCallbackRequestExecutor(@NonNull Executor executor) {
            this.zzh = executor;
            return this;
        }

        @NonNull
        public Builder setDisplayName(@NonNull String str) {
            this.zze = str;
            return this;
        }

        @NonNull
        public Builder setIsTransit(boolean z14) {
            this.zzg = z14;
            return this;
        }

        @NonNull
        public Builder setLastDigits(@NonNull String str) {
            this.zzd = str;
            return this;
        }

        @NonNull
        public Builder setNetwork(int i14) {
            this.zza = i14;
            return this;
        }

        @NonNull
        public Builder setOpaquePaymentCard(@NonNull byte[] bArr) {
            this.zzc = bArr;
            return this;
        }

        @NonNull
        public Builder setPaymentCredentialsGenerator(@NonNull PaymentCredentialsGenerator paymentCredentialsGenerator) {
            this.zzj = paymentCredentialsGenerator;
            return this;
        }

        @NonNull
        public Builder setTokenServiceProvider(int i14) {
            this.zzb = i14;
            return this;
        }

        @NonNull
        public Builder setUserAddress(@NonNull UserAddress userAddress) {
            this.zzf = userAddress;
            return this;
        }

        @NonNull
        public Builder setWalletAvailabilityChecker(@NonNull WalletAvailabilityChecker walletAvailabilityChecker) {
            this.zzi = walletAvailabilityChecker;
            return this;
        }
    }

    @SafeParcelable.Constructor
    public PushTokenizeRequest(@SafeParcelable.Param(m49764id = 2) int i14, @SafeParcelable.Param(m49764id = 3) int i15, @SafeParcelable.Param(m49764id = 4) byte[] bArr, @SafeParcelable.Param(m49764id = 5) String str, @SafeParcelable.Param(m49764id = 6) String str2, @SafeParcelable.Param(m49764id = 7) UserAddress userAddress, @SafeParcelable.Param(m49764id = 8) boolean z14, @SafeParcelable.Param(m49764id = 9) int[] iArr, @SafeParcelable.Param(m49764id = 10) IBinder iBinder) {
        this.zza = i14;
        this.zzb = i15;
        this.zzc = bArr;
        this.zzd = str;
        this.zze = str2;
        this.zzf = userAddress;
        this.zzg = z14;
        this.zzh = iArr;
        this.zzi = iBinder;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i14) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 2, this.zza);
        SafeParcelWriter.writeInt(parcel, 3, this.zzb);
        SafeParcelWriter.writeByteArray(parcel, 4, this.zzc, false);
        SafeParcelWriter.writeString(parcel, 5, this.zzd, false);
        SafeParcelWriter.writeString(parcel, 6, this.zze, false);
        SafeParcelWriter.writeParcelable(parcel, 7, this.zzf, i14, false);
        SafeParcelWriter.writeBoolean(parcel, 8, this.zzg);
        SafeParcelWriter.writeIntArray(parcel, 9, this.zzh, false);
        SafeParcelWriter.writeIBinder(parcel, 10, this.zzi, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
