package com.google.android.gms.tapandpay.issuer;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: com.google.android.gms:play-services-tapandpay@@18.3.3 */
@SafeParcelable.Class(creator = "ViewTokenRequestCreator")
/* loaded from: classes10.dex */
public class ViewTokenRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ViewTokenRequest> CREATOR = new zzn();

    @SafeParcelable.Field(m49763id = 1)
    final String zza;

    @SafeParcelable.Field(m49763id = 2)
    final int zzb;

    /* compiled from: com.google.android.gms:play-services-tapandpay@@18.3.3 */
    public static class Builder {
        private String zza;
        private int zzb;

        @NonNull
        public ViewTokenRequest build() {
            return new ViewTokenRequest(this.zza, this.zzb);
        }

        @NonNull
        public Builder setIssuerTokenId(@NonNull String str) {
            this.zza = str;
            return this;
        }

        @NonNull
        public Builder setTokenServiceProvider(int i14) {
            this.zzb = i14;
            return this;
        }
    }

    @SafeParcelable.Constructor
    public ViewTokenRequest(@SafeParcelable.Param(m49764id = 1) String str, @SafeParcelable.Param(m49764id = 2) int i14) {
        this.zza = str;
        this.zzb = i14;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i14) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, this.zza, false);
        SafeParcelWriter.writeInt(parcel, 2, this.zzb);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
