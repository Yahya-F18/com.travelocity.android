package com.google.android.gms.tapandpay.issuer;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: com.google.android.gms:play-services-tapandpay@@18.3.3 */
@SafeParcelable.Class(creator = "ServerPushProvisionRequestCreator")
/* loaded from: classes10.dex */
public final class ServerPushProvisionRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ServerPushProvisionRequest> CREATOR = new zzj();

    @SafeParcelable.Field(getter = "getSessionContext", m49763id = 1)
    private final PushProvisionSessionContext zza;

    @SafeParcelable.Field(getter = "getDisplayName", m49763id = 2)
    private final String zzb;

    @SafeParcelable.Field(getter = "getUserAddress", m49763id = 3)
    private final UserAddress zzc;

    @SafeParcelable.Field(defaultValueUnchecked = "com.google.android.gms.tapandpay.issuer.ServerPushProvisionRequest.ExtraOptions.defaultOptions()", getter = "getExtraOptions", m49763id = 4)
    private final ExtraOptions zzd;

    /* compiled from: com.google.android.gms:play-services-tapandpay@@18.3.3 */
    public static class Builder {
        private PushProvisionSessionContext zza;
        private String zzb;
        private UserAddress zzc;
        private ExtraOptions zzd;

        @NonNull
        public ServerPushProvisionRequest build() {
            return new ServerPushProvisionRequest(this.zza, this.zzb, this.zzc, this.zzd);
        }

        @NonNull
        public Builder setDisplayName(@NonNull String str) {
            this.zzb = str;
            return this;
        }

        @NonNull
        public Builder setExtraOptions(@NonNull ExtraOptions extraOptions) {
            this.zzd = extraOptions;
            return this;
        }

        @NonNull
        public Builder setSessionContext(@NonNull PushProvisionSessionContext pushProvisionSessionContext) {
            this.zza = pushProvisionSessionContext;
            return this;
        }

        @NonNull
        public Builder setUserAddress(@NonNull UserAddress userAddress) {
            this.zzc = userAddress;
            return this;
        }
    }

    /* compiled from: com.google.android.gms:play-services-tapandpay@@18.3.3 */
    @SafeParcelable.Class(creator = "ExtraOptionsCreator")
    public static class ExtraOptions extends AbstractSafeParcelable implements ReflectedParcelable {

        @NonNull
        public static final Parcelable.Creator<ExtraOptions> CREATOR = new zzb();

        @SafeParcelable.Field(defaultValue = "false", getter = "getServerSideAddressDeliveryEnabled", m49763id = 1)
        private boolean zza;

        @SafeParcelable.Field(defaultValue = "false", getter = "getVirtualCardsSetting", m49763id = 2)
        private boolean zzb;

        @SafeParcelable.Constructor
        public ExtraOptions(@SafeParcelable.Param(m49764id = 1) boolean z14, @SafeParcelable.Param(m49764id = 2) boolean z15) {
            this.zza = z14;
            this.zzb = z15;
        }

        @NonNull
        public static ExtraOptions defaultOptions() {
            return new ExtraOptions(false, false);
        }

        public boolean getServerSideAddressDeliveryEnabled() {
            return this.zza;
        }

        public boolean getVirtualCardsSetting() {
            return this.zzb;
        }

        @NonNull
        public ExtraOptions setServerSideAddressDeliveryEnabled(boolean z14) {
            this.zza = z14;
            return this;
        }

        @NonNull
        public ExtraOptions setVirtualCardsSetting(boolean z14) {
            this.zzb = z14;
            return this;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i14) {
            int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
            SafeParcelWriter.writeBoolean(parcel, 1, getServerSideAddressDeliveryEnabled());
            SafeParcelWriter.writeBoolean(parcel, 2, getVirtualCardsSetting());
            SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
        }
    }

    @SafeParcelable.Constructor
    public ServerPushProvisionRequest(@SafeParcelable.Param(m49764id = 1) PushProvisionSessionContext pushProvisionSessionContext, @SafeParcelable.Param(m49764id = 2) String str, @SafeParcelable.Param(m49764id = 3) UserAddress userAddress, @SafeParcelable.Param(m49764id = 4) ExtraOptions extraOptions) {
        this.zza = pushProvisionSessionContext;
        this.zzb = str;
        this.zzc = userAddress;
        this.zzd = extraOptions;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i14) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 1, this.zza, i14, false);
        SafeParcelWriter.writeString(parcel, 2, this.zzb, false);
        SafeParcelWriter.writeParcelable(parcel, 3, this.zzc, i14, false);
        SafeParcelWriter.writeParcelable(parcel, 4, this.zzd, i14, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
