package com.google.android.gms.tapandpay.issuer;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: com.google.android.gms:play-services-tapandpay@@18.3.3 */
@SafeParcelable.Class(creator = "IsTokenizedRequestCreator")
/* loaded from: classes10.dex */
public class IsTokenizedRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<IsTokenizedRequest> CREATOR = new zze();

    @SafeParcelable.Field(m49763id = 1)
    final String zza;

    @SafeParcelable.Field(m49763id = 2)
    final int zzb;

    @SafeParcelable.Field(m49763id = 3)
    final int zzc;

    @SafeParcelable.Field(m49763id = 4)
    final String zzd;

    /* compiled from: com.google.android.gms:play-services-tapandpay@@18.3.3 */
    public static class Builder {
        private String zza;
        private int zzb;
        private int zzc;
        private String zzd;

        @NonNull
        public IsTokenizedRequest build() {
            return new IsTokenizedRequest(this.zza, this.zzb, this.zzc, this.zzd);
        }

        @NonNull
        public Builder setIdentifier(@NonNull String str) {
            this.zza = str;
            return this;
        }

        @NonNull
        public Builder setIssuerName(@NonNull String str) {
            this.zzd = str;
            return this;
        }

        @NonNull
        public Builder setNetwork(int i14) {
            this.zzb = i14;
            return this;
        }

        @NonNull
        public Builder setTokenServiceProvider(int i14) {
            this.zzc = i14;
            return this;
        }
    }

    @SafeParcelable.Constructor
    public IsTokenizedRequest(@SafeParcelable.Param(m49764id = 1) String str, @SafeParcelable.Param(m49764id = 2) int i14, @SafeParcelable.Param(m49764id = 3) int i15, @SafeParcelable.Param(m49764id = 4) String str2) {
        this.zza = str;
        this.zzb = i14;
        this.zzc = i15;
        this.zzd = str2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i14) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, this.zza, false);
        SafeParcelWriter.writeInt(parcel, 2, this.zzb);
        SafeParcelWriter.writeInt(parcel, 3, this.zzc);
        SafeParcelWriter.writeString(parcel, 4, this.zzd, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
