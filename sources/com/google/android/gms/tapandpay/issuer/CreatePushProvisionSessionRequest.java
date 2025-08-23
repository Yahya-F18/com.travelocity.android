package com.google.android.gms.tapandpay.issuer;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: com.google.android.gms:play-services-tapandpay@@18.3.3 */
@SafeParcelable.Class(creator = "CreatePushProvisionSessionRequestCreator")
/* loaded from: classes10.dex */
public class CreatePushProvisionSessionRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<CreatePushProvisionSessionRequest> CREATOR = new zza();

    @SafeParcelable.Field(getter = "getIntegratorId", m49763id = 1)
    private final String zza;

    /* compiled from: com.google.android.gms:play-services-tapandpay@@18.3.3 */
    public static class Builder {
        private String zza;

        @NonNull
        public CreatePushProvisionSessionRequest build() {
            return new CreatePushProvisionSessionRequest(this.zza);
        }

        @NonNull
        public Builder setIntegratorId(@NonNull String str) {
            this.zza = str;
            return this;
        }
    }

    @SafeParcelable.Constructor
    public CreatePushProvisionSessionRequest(@SafeParcelable.Param(m49764id = 1) String str) {
        this.zza = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i14) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, this.zza, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
