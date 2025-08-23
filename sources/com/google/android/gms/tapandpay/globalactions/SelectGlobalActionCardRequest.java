package com.google.android.gms.tapandpay.globalactions;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: com.google.android.gms:play-services-tapandpay@@18.3.3 */
@ShowFirstParty
@SafeParcelable.Class(creator = "SelectGlobalActionCardRequestCreator")
/* loaded from: classes10.dex */
public final class SelectGlobalActionCardRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<SelectGlobalActionCardRequest> CREATOR = new zzh();

    @SafeParcelable.Field(getter = "getCardType", m49763id = 2)
    private int zza;

    @SafeParcelable.Field(getter = "getCardId", m49763id = 3)
    private String zzb;

    @SafeParcelable.Field(getter = "getSelectionTimeoutMs", m49763id = 4)
    private int zzc;

    /* compiled from: com.google.android.gms:play-services-tapandpay@@18.3.3 */
    @ShowFirstParty
    public static final class Builder {
        private final SelectGlobalActionCardRequest zza;

        public Builder() {
            this.zza = new SelectGlobalActionCardRequest(null);
        }

        @NonNull
        public SelectGlobalActionCardRequest build() {
            return this.zza;
        }

        @NonNull
        public Builder setCardId(@NonNull String str) {
            this.zza.zzb = str;
            return this;
        }

        @NonNull
        public Builder setCardType(int i14) {
            this.zza.zza = i14;
            return this;
        }

        @NonNull
        public Builder setSelectionTimeoutMs(int i14) {
            this.zza.zzc = i14;
            return this;
        }

        public Builder(@NonNull SelectGlobalActionCardRequest selectGlobalActionCardRequest) {
            SelectGlobalActionCardRequest selectGlobalActionCardRequest2 = new SelectGlobalActionCardRequest(null);
            this.zza = selectGlobalActionCardRequest2;
            selectGlobalActionCardRequest2.zza = selectGlobalActionCardRequest.zza;
            selectGlobalActionCardRequest2.zzb = selectGlobalActionCardRequest.zzb;
            selectGlobalActionCardRequest2.zzc = selectGlobalActionCardRequest.zzc;
        }
    }

    private SelectGlobalActionCardRequest() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SelectGlobalActionCardRequest) {
            SelectGlobalActionCardRequest selectGlobalActionCardRequest = (SelectGlobalActionCardRequest) obj;
            if (Objects.equal(Integer.valueOf(this.zza), Integer.valueOf(selectGlobalActionCardRequest.zza)) && Objects.equal(this.zzb, selectGlobalActionCardRequest.zzb) && Objects.equal(Integer.valueOf(this.zzc), Integer.valueOf(selectGlobalActionCardRequest.zzc))) {
                return true;
            }
        }
        return false;
    }

    @NonNull
    public String getCardId() {
        return this.zzb;
    }

    public int getCardType() {
        return this.zza;
    }

    public int getSelectionTimeoutMs() {
        return this.zzc;
    }

    public int hashCode() {
        return Objects.hashCode(Integer.valueOf(this.zza), this.zzb, Integer.valueOf(this.zzc));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i14) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 2, getCardType());
        SafeParcelWriter.writeString(parcel, 3, getCardId(), false);
        SafeParcelWriter.writeInt(parcel, 4, getSelectionTimeoutMs());
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    @SafeParcelable.Constructor
    public SelectGlobalActionCardRequest(@SafeParcelable.Param(m49764id = 2) int i14, @SafeParcelable.Param(m49764id = 3) String str, @SafeParcelable.Param(m49764id = 4) int i15) {
        this.zza = i14;
        this.zzb = str;
        this.zzc = i15;
    }

    public /* synthetic */ SelectGlobalActionCardRequest(zzg zzgVar) {
    }
}
