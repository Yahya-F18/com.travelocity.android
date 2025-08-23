package com.google.android.gms.tapandpay.quickaccesswallet;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-tapandpay@@18.3.3 */
@ShowFirstParty
@SafeParcelable.Class(creator = "WalletCardIntentExtraCreator")
/* loaded from: classes10.dex */
public final class WalletCardIntentExtra extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<WalletCardIntentExtra> CREATOR = new zzn();

    @SafeParcelable.Field(getter = "getKey", m49763id = 1)
    private String zza;

    @SafeParcelable.Field(getter = "getValueType", m49763id = 2)
    private int zzb;

    @SafeParcelable.Field(getter = "getValueString", m49763id = 3)
    private String zzc;

    @SafeParcelable.Field(getter = "getValueBytes", m49763id = 4)
    private byte[] zzd;

    @SafeParcelable.Field(getter = "getValueBoolean", m49763id = 5)
    private boolean zze;

    @SafeParcelable.Field(getter = "getValueInt", m49763id = 6)
    private int zzf;

    @SafeParcelable.Field(getter = "getValueLong", m49763id = 7)
    private long zzg;

    /* compiled from: com.google.android.gms:play-services-tapandpay@@18.3.3 */
    @ShowFirstParty
    public static final class Builder {
        private final WalletCardIntentExtra zza;

        public Builder() {
            this.zza = new WalletCardIntentExtra(null);
        }

        @NonNull
        public WalletCardIntentExtra build() {
            return this.zza;
        }

        @NonNull
        public Builder setKey(@NonNull String str) {
            this.zza.zza = str;
            return this;
        }

        @NonNull
        public Builder setValueBoolean(boolean z14) {
            this.zza.zze = z14;
            return this;
        }

        @NonNull
        public Builder setValueBytes(byte[] bArr) {
            this.zza.zzd = bArr;
            return this;
        }

        @NonNull
        public Builder setValueInt(int i14) {
            this.zza.zzf = i14;
            return this;
        }

        @NonNull
        public Builder setValueLong(long j14) {
            this.zza.zzg = j14;
            return this;
        }

        @NonNull
        public Builder setValueString(String str) {
            this.zza.zzc = str;
            return this;
        }

        @NonNull
        public Builder setValueType(int i14) {
            this.zza.zzb = i14;
            return this;
        }

        public Builder(@NonNull WalletCardIntentExtra walletCardIntentExtra) {
            WalletCardIntentExtra walletCardIntentExtra2 = new WalletCardIntentExtra(null);
            this.zza = walletCardIntentExtra2;
            walletCardIntentExtra2.zza = walletCardIntentExtra.zza;
            walletCardIntentExtra2.zzb = walletCardIntentExtra.zzb;
            walletCardIntentExtra2.zzc = walletCardIntentExtra.zzc;
            walletCardIntentExtra2.zzd = walletCardIntentExtra.zzd;
            walletCardIntentExtra2.zze = walletCardIntentExtra.zze;
            walletCardIntentExtra2.zzf = walletCardIntentExtra.zzf;
            walletCardIntentExtra2.zzg = walletCardIntentExtra.zzg;
        }
    }

    /* compiled from: com.google.android.gms:play-services-tapandpay@@18.3.3 */
    @Retention(RetentionPolicy.SOURCE)
    public @interface ValueType {
        public static final int BOOLEAN = 3;
        public static final int BYTES = 2;
        public static final int INT = 4;
        public static final int LONG = 5;
        public static final int STRING = 1;
        public static final int VALUE_TYPE_UNKNOWN = 0;
    }

    private WalletCardIntentExtra() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof WalletCardIntentExtra) {
            WalletCardIntentExtra walletCardIntentExtra = (WalletCardIntentExtra) obj;
            if (Objects.equal(this.zza, walletCardIntentExtra.zza) && Objects.equal(Integer.valueOf(this.zzb), Integer.valueOf(walletCardIntentExtra.zzb)) && Objects.equal(this.zzc, walletCardIntentExtra.zzc) && Arrays.equals(this.zzd, walletCardIntentExtra.zzd) && Objects.equal(Boolean.valueOf(this.zze), Boolean.valueOf(walletCardIntentExtra.zze)) && Objects.equal(Integer.valueOf(this.zzf), Integer.valueOf(walletCardIntentExtra.zzf)) && Objects.equal(Long.valueOf(this.zzg), Long.valueOf(walletCardIntentExtra.zzg))) {
                return true;
            }
        }
        return false;
    }

    @NonNull
    public String getKey() {
        return this.zza;
    }

    public boolean getValueBoolean() {
        return this.zze;
    }

    public byte[] getValueBytes() {
        return this.zzd;
    }

    public int getValueInt() {
        return this.zzf;
    }

    public long getValueLong() {
        return this.zzg;
    }

    public String getValueString() {
        return this.zzc;
    }

    public int getValueType() {
        return this.zzb;
    }

    public int hashCode() {
        return Objects.hashCode(this.zza, Integer.valueOf(this.zzb), this.zzc, Integer.valueOf(Arrays.hashCode(this.zzd)), Boolean.valueOf(this.zze), Integer.valueOf(this.zzf), Long.valueOf(this.zzg));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i14) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, getKey(), false);
        SafeParcelWriter.writeInt(parcel, 2, getValueType());
        SafeParcelWriter.writeString(parcel, 3, getValueString(), false);
        SafeParcelWriter.writeByteArray(parcel, 4, getValueBytes(), false);
        SafeParcelWriter.writeBoolean(parcel, 5, getValueBoolean());
        SafeParcelWriter.writeInt(parcel, 6, getValueInt());
        SafeParcelWriter.writeLong(parcel, 7, getValueLong());
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    public /* synthetic */ WalletCardIntentExtra(zzm zzmVar) {
    }

    @SafeParcelable.Constructor
    public WalletCardIntentExtra(@SafeParcelable.Param(m49764id = 1) String str, @SafeParcelable.Param(m49764id = 2) int i14, @SafeParcelable.Param(m49764id = 3) String str2, @SafeParcelable.Param(m49764id = 4) byte[] bArr, @SafeParcelable.Param(m49764id = 5) boolean z14, @SafeParcelable.Param(m49764id = 6) int i15, @SafeParcelable.Param(m49764id = 7) long j14) {
        this.zza = str;
        this.zzb = i14;
        this.zzc = str2;
        this.zzd = bArr;
        this.zze = z14;
        this.zzf = i15;
        this.zzg = j14;
    }
}
