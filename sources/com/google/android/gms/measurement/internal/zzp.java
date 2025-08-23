package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.expedia.account.presenter.Presenter;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.webview.WebViewConstants;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.maps.model.PinConfig;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
@SafeParcelable.Class(creator = "AppMetadataCreator")
@SafeParcelable.Reserved({1, 13, 17, 20, WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT})
/* loaded from: classes10.dex */
public final class zzp extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzp> CREATOR = new zzr();

    @SafeParcelable.Field(m49763id = 2)
    public final String zza;

    @SafeParcelable.Field(m49763id = 32)
    public final int zzaa;

    @SafeParcelable.Field(m49763id = Presenter.FLAG_SKIP_ANIMATION_TIME)
    public final long zzab;

    @SafeParcelable.Field(m49763id = PendingPointsDialogFragment.HOTEL_DAYS)
    public final String zzac;

    @SafeParcelable.Field(defaultValue = "", m49763id = 36)
    public final String zzad;

    @SafeParcelable.Field(m49763id = PinConfig.BITMAP_LENGTH_DP)
    public final long zzae;

    @SafeParcelable.Field(m49763id = 38)
    public final int zzaf;

    @SafeParcelable.Field(m49763id = 24)
    private final String zzag;

    @SafeParcelable.Field(m49763id = 3)
    public final String zzb;

    @SafeParcelable.Field(m49763id = 4)
    public final String zzc;

    @SafeParcelable.Field(m49763id = 5)
    public final String zzd;

    @SafeParcelable.Field(m49763id = 6)
    public final long zze;

    @SafeParcelable.Field(m49763id = 7)
    public final long zzf;

    @SafeParcelable.Field(m49763id = 8)
    public final String zzg;

    @SafeParcelable.Field(defaultValue = InterfaceC20301b.a.f69438p, m49763id = 9)
    public final boolean zzh;

    @SafeParcelable.Field(m49763id = 10)
    public final boolean zzi;

    @SafeParcelable.Field(defaultValueUnchecked = "Integer.MIN_VALUE", m49763id = 11)
    public final long zzj;

    @SafeParcelable.Field(m49763id = 12)
    public final String zzk;

    @SafeParcelable.Field(m49763id = 14)
    public final long zzl;

    @SafeParcelable.Field(m49763id = 15)
    public final int zzm;

    @SafeParcelable.Field(defaultValue = InterfaceC20301b.a.f69438p, m49763id = 16)
    public final boolean zzn;

    @SafeParcelable.Field(m49763id = 18)
    public final boolean zzo;

    @SafeParcelable.Field(m49763id = 19)
    public final String zzp;

    @SafeParcelable.Field(m49763id = 21)
    public final Boolean zzq;

    @SafeParcelable.Field(m49763id = 22)
    public final long zzr;

    @SafeParcelable.Field(m49763id = ConnectionResult.API_DISABLED)
    public final List<String> zzs;

    @SafeParcelable.Field(defaultValue = "", m49763id = 25)
    public final String zzt;

    @SafeParcelable.Field(defaultValue = "", m49763id = PinConfig.BITMAP_WIDTH_DP)
    public final String zzu;

    @SafeParcelable.Field(m49763id = 27)
    public final String zzv;

    @SafeParcelable.Field(defaultValue = "false", m49763id = Constants.MAX_NUMBER_OF_DAYS_SELECTED)
    public final boolean zzw;

    @SafeParcelable.Field(m49763id = 29)
    public final long zzx;

    @SafeParcelable.Field(defaultValue = "100", m49763id = 30)
    public final int zzy;

    @SafeParcelable.Field(defaultValue = "", m49763id = 31)
    public final String zzz;

    public zzp(String str, String str2, String str3, long j14, String str4, long j15, long j16, String str5, boolean z14, boolean z15, String str6, long j17, int i14, boolean z16, boolean z17, String str7, Boolean bool, long j18, List<String> list, String str8, String str9, String str10, String str11, boolean z18, long j19, int i15, String str12, int i16, long j24, String str13, String str14, long j25, int i17) {
        Preconditions.checkNotEmpty(str);
        this.zza = str;
        this.zzb = TextUtils.isEmpty(str2) ? null : str2;
        this.zzc = str3;
        this.zzj = j14;
        this.zzd = str4;
        this.zze = j15;
        this.zzf = j16;
        this.zzg = str5;
        this.zzh = z14;
        this.zzi = z15;
        this.zzk = str6;
        this.zzl = j17;
        this.zzm = i14;
        this.zzn = z16;
        this.zzo = z17;
        this.zzp = str7;
        this.zzq = bool;
        this.zzr = j18;
        this.zzs = list;
        this.zzag = null;
        this.zzt = str9;
        this.zzu = str10;
        this.zzv = str11;
        this.zzw = z18;
        this.zzx = j19;
        this.zzy = i15;
        this.zzz = str12;
        this.zzaa = i16;
        this.zzab = j24;
        this.zzac = str13;
        this.zzad = str14;
        this.zzae = j25;
        this.zzaf = i17;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i14) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 2, this.zza, false);
        SafeParcelWriter.writeString(parcel, 3, this.zzb, false);
        SafeParcelWriter.writeString(parcel, 4, this.zzc, false);
        SafeParcelWriter.writeString(parcel, 5, this.zzd, false);
        SafeParcelWriter.writeLong(parcel, 6, this.zze);
        SafeParcelWriter.writeLong(parcel, 7, this.zzf);
        SafeParcelWriter.writeString(parcel, 8, this.zzg, false);
        SafeParcelWriter.writeBoolean(parcel, 9, this.zzh);
        SafeParcelWriter.writeBoolean(parcel, 10, this.zzi);
        SafeParcelWriter.writeLong(parcel, 11, this.zzj);
        SafeParcelWriter.writeString(parcel, 12, this.zzk, false);
        SafeParcelWriter.writeLong(parcel, 14, this.zzl);
        SafeParcelWriter.writeInt(parcel, 15, this.zzm);
        SafeParcelWriter.writeBoolean(parcel, 16, this.zzn);
        SafeParcelWriter.writeBoolean(parcel, 18, this.zzo);
        SafeParcelWriter.writeString(parcel, 19, this.zzp, false);
        SafeParcelWriter.writeBooleanObject(parcel, 21, this.zzq, false);
        SafeParcelWriter.writeLong(parcel, 22, this.zzr);
        SafeParcelWriter.writeStringList(parcel, 23, this.zzs, false);
        SafeParcelWriter.writeString(parcel, 24, this.zzag, false);
        SafeParcelWriter.writeString(parcel, 25, this.zzt, false);
        SafeParcelWriter.writeString(parcel, 26, this.zzu, false);
        SafeParcelWriter.writeString(parcel, 27, this.zzv, false);
        SafeParcelWriter.writeBoolean(parcel, 28, this.zzw);
        SafeParcelWriter.writeLong(parcel, 29, this.zzx);
        SafeParcelWriter.writeInt(parcel, 30, this.zzy);
        SafeParcelWriter.writeString(parcel, 31, this.zzz, false);
        SafeParcelWriter.writeInt(parcel, 32, this.zzaa);
        SafeParcelWriter.writeLong(parcel, 34, this.zzab);
        SafeParcelWriter.writeString(parcel, 35, this.zzac, false);
        SafeParcelWriter.writeString(parcel, 36, this.zzad, false);
        SafeParcelWriter.writeLong(parcel, 37, this.zzae);
        SafeParcelWriter.writeInt(parcel, 38, this.zzaf);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    @SafeParcelable.Constructor
    public zzp(@SafeParcelable.Param(m49764id = 2) String str, @SafeParcelable.Param(m49764id = 3) String str2, @SafeParcelable.Param(m49764id = 4) String str3, @SafeParcelable.Param(m49764id = 5) String str4, @SafeParcelable.Param(m49764id = 6) long j14, @SafeParcelable.Param(m49764id = 7) long j15, @SafeParcelable.Param(m49764id = 8) String str5, @SafeParcelable.Param(m49764id = 9) boolean z14, @SafeParcelable.Param(m49764id = 10) boolean z15, @SafeParcelable.Param(m49764id = 11) long j16, @SafeParcelable.Param(m49764id = 12) String str6, @SafeParcelable.Param(m49764id = 14) long j17, @SafeParcelable.Param(m49764id = 15) int i14, @SafeParcelable.Param(m49764id = 16) boolean z16, @SafeParcelable.Param(m49764id = 18) boolean z17, @SafeParcelable.Param(m49764id = 19) String str7, @SafeParcelable.Param(m49764id = 21) Boolean bool, @SafeParcelable.Param(m49764id = 22) long j18, @SafeParcelable.Param(m49764id = ConnectionResult.API_DISABLED) List<String> list, @SafeParcelable.Param(m49764id = 24) String str8, @SafeParcelable.Param(m49764id = 25) String str9, @SafeParcelable.Param(m49764id = PinConfig.BITMAP_WIDTH_DP) String str10, @SafeParcelable.Param(m49764id = 27) String str11, @SafeParcelable.Param(m49764id = Constants.MAX_NUMBER_OF_DAYS_SELECTED) boolean z18, @SafeParcelable.Param(m49764id = 29) long j19, @SafeParcelable.Param(m49764id = 30) int i15, @SafeParcelable.Param(m49764id = 31) String str12, @SafeParcelable.Param(m49764id = 32) int i16, @SafeParcelable.Param(m49764id = Presenter.FLAG_SKIP_ANIMATION_TIME) long j24, @SafeParcelable.Param(m49764id = PendingPointsDialogFragment.HOTEL_DAYS) String str13, @SafeParcelable.Param(m49764id = 36) String str14, @SafeParcelable.Param(m49764id = PinConfig.BITMAP_LENGTH_DP) long j25, @SafeParcelable.Param(m49764id = 38) int i17) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzj = j16;
        this.zzd = str4;
        this.zze = j14;
        this.zzf = j15;
        this.zzg = str5;
        this.zzh = z14;
        this.zzi = z15;
        this.zzk = str6;
        this.zzl = j17;
        this.zzm = i14;
        this.zzn = z16;
        this.zzo = z17;
        this.zzp = str7;
        this.zzq = bool;
        this.zzr = j18;
        this.zzs = list;
        this.zzag = str8;
        this.zzt = str9;
        this.zzu = str10;
        this.zzv = str11;
        this.zzw = z18;
        this.zzx = j19;
        this.zzy = i15;
        this.zzz = str12;
        this.zzaa = i16;
        this.zzab = j24;
        this.zzac = str13;
        this.zzad = str14;
        this.zzae = j25;
        this.zzaf = i17;
    }
}
