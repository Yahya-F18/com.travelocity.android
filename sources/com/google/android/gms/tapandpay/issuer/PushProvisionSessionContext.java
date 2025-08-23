package com.google.android.gms.tapandpay.issuer;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: com.google.android.gms:play-services-tapandpay@@18.3.3 */
@SafeParcelable.Class(creator = "PushProvisionSessionContextCreator")
/* loaded from: classes10.dex */
public final class PushProvisionSessionContext extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<PushProvisionSessionContext> CREATOR = new zzf();

    @SafeParcelable.Field(getter = "getServerSessionId", m49763id = 1)
    private final String zza;

    @SafeParcelable.Field(getter = "getDeviceId", m49763id = 2)
    private final String zzb;

    @SafeParcelable.Field(getter = "getWalletId", m49763id = 3)
    private final String zzc;

    @SafeParcelable.Constructor
    public PushProvisionSessionContext(@NonNull @SafeParcelable.Param(m49764id = 1) String str, @NonNull @SafeParcelable.Param(m49764id = 2) String str2, @NonNull @SafeParcelable.Param(m49764id = 3) String str3) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
    }

    @NonNull
    public String getDeviceId() {
        return this.zzb;
    }

    @NonNull
    public String getServerSessionId() {
        return this.zza;
    }

    @NonNull
    public String getWalletId() {
        return this.zzc;
    }

    @NonNull
    public String toString() {
        return String.format("PushProvisionSessionContext{serverSessionId=%s, deviceId=%s, walletId=%s}", this.zza, this.zzb, this.zzc);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i14) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, getServerSessionId(), false);
        SafeParcelWriter.writeString(parcel, 2, getDeviceId(), false);
        SafeParcelWriter.writeString(parcel, 3, getWalletId(), false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
