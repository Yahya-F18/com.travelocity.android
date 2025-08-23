package com.google.android.gms.tapandpay.firstparty;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.appsflyer.attribution.RequestError;
import com.expedia.account.presenter.Presenter;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.webview.WebViewConstants;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.maps.model.PinConfig;
import java.util.ArrayList;

/* compiled from: com.google.android.gms:play-services-tapandpay@@18.3.3 */
/* loaded from: classes10.dex */
public final class zzd implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iValidateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        boolean z14 = false;
        boolean z15 = false;
        boolean z16 = false;
        boolean z17 = false;
        int i24 = 0;
        boolean z18 = false;
        int i25 = 0;
        boolean z19 = false;
        int i26 = 0;
        String strCreateString = null;
        String strCreateString2 = null;
        byte[] bArrCreateByteArray = null;
        String strCreateString3 = null;
        String strCreateString4 = null;
        TokenStatus tokenStatus = null;
        String strCreateString5 = null;
        Uri uri = null;
        zzaj zzajVar = null;
        String strCreateString6 = null;
        zzaz zzazVar = null;
        String strCreateString7 = null;
        byte[] bArrCreateByteArray2 = null;
        zzah zzahVar = null;
        zzaf zzafVar = null;
        String strCreateString8 = null;
        zzan[] zzanVarArr = null;
        ArrayList arrayListCreateTypedList = null;
        String strCreateString9 = null;
        String strCreateString10 = null;
        zze zzeVar = null;
        String strCreateString11 = null;
        String strCreateString12 = null;
        long j14 = 0;
        long j15 = 0;
        long j16 = 0;
        long j17 = 0;
        while (parcel.dataPosition() < iValidateObjectHeader) {
            int header = SafeParcelReader.readHeader(parcel);
            switch (SafeParcelReader.getFieldId(header)) {
                case 2:
                    strCreateString = SafeParcelReader.createString(parcel, header);
                    break;
                case 3:
                    bArrCreateByteArray = SafeParcelReader.createByteArray(parcel, header);
                    break;
                case 4:
                    strCreateString3 = SafeParcelReader.createString(parcel, header);
                    break;
                case 5:
                    strCreateString4 = SafeParcelReader.createString(parcel, header);
                    break;
                case 6:
                    i14 = SafeParcelReader.readInt(parcel, header);
                    break;
                case 7:
                    tokenStatus = (TokenStatus) SafeParcelReader.createParcelable(parcel, header, TokenStatus.CREATOR);
                    break;
                case 8:
                    strCreateString5 = SafeParcelReader.createString(parcel, header);
                    break;
                case 9:
                    uri = (Uri) SafeParcelReader.createParcelable(parcel, header, Uri.CREATOR);
                    break;
                case 10:
                    i15 = SafeParcelReader.readInt(parcel, header);
                    break;
                case 11:
                    i16 = SafeParcelReader.readInt(parcel, header);
                    break;
                case 12:
                    zzajVar = (zzaj) SafeParcelReader.createParcelable(parcel, header, zzaj.CREATOR);
                    break;
                case 13:
                    strCreateString6 = SafeParcelReader.createString(parcel, header);
                    break;
                case 14:
                case 19:
                default:
                    SafeParcelReader.skipUnknownField(parcel, header);
                    break;
                case 15:
                    zzazVar = (zzaz) SafeParcelReader.createParcelable(parcel, header, zzaz.CREATOR);
                    break;
                case 16:
                    strCreateString7 = SafeParcelReader.createString(parcel, header);
                    break;
                case 17:
                    bArrCreateByteArray2 = SafeParcelReader.createByteArray(parcel, header);
                    break;
                case 18:
                    i17 = SafeParcelReader.readInt(parcel, header);
                    break;
                case 20:
                    i18 = SafeParcelReader.readInt(parcel, header);
                    break;
                case 21:
                    i19 = SafeParcelReader.readInt(parcel, header);
                    break;
                case 22:
                    zzahVar = (zzah) SafeParcelReader.createParcelable(parcel, header, zzah.CREATOR);
                    break;
                case ConnectionResult.API_DISABLED /* 23 */:
                    zzafVar = (zzaf) SafeParcelReader.createParcelable(parcel, header, zzaf.CREATOR);
                    break;
                case 24:
                    strCreateString8 = SafeParcelReader.createString(parcel, header);
                    break;
                case 25:
                    zzanVarArr = (zzan[]) SafeParcelReader.createTypedArray(parcel, header, zzan.CREATOR);
                    break;
                case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                    z14 = SafeParcelReader.readBoolean(parcel, header);
                    break;
                case 27:
                    arrayListCreateTypedList = SafeParcelReader.createTypedList(parcel, header, zzb.CREATOR);
                    break;
                case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
                    z15 = SafeParcelReader.readBoolean(parcel, header);
                    break;
                case 29:
                    z16 = SafeParcelReader.readBoolean(parcel, header);
                    break;
                case 30:
                    j14 = SafeParcelReader.readLong(parcel, header);
                    break;
                case 31:
                    j15 = SafeParcelReader.readLong(parcel, header);
                    break;
                case 32:
                    z17 = SafeParcelReader.readBoolean(parcel, header);
                    break;
                case WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT /* 33 */:
                    j16 = SafeParcelReader.readLong(parcel, header);
                    break;
                case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
                    strCreateString9 = SafeParcelReader.createString(parcel, header);
                    break;
                case PendingPointsDialogFragment.HOTEL_DAYS /* 35 */:
                    strCreateString10 = SafeParcelReader.createString(parcel, header);
                    break;
                case 36:
                    zzeVar = (zze) SafeParcelReader.createParcelable(parcel, header, zze.CREATOR);
                    break;
                case PinConfig.BITMAP_LENGTH_DP /* 37 */:
                    i24 = SafeParcelReader.readInt(parcel, header);
                    break;
                case 38:
                    z18 = SafeParcelReader.readBoolean(parcel, header);
                    break;
                case 39:
                    strCreateString11 = SafeParcelReader.createString(parcel, header);
                    break;
                case 40:
                    i25 = SafeParcelReader.readInt(parcel, header);
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    z19 = SafeParcelReader.readBoolean(parcel, header);
                    break;
                case 42:
                    j17 = SafeParcelReader.readLong(parcel, header);
                    break;
                case 43:
                    strCreateString12 = SafeParcelReader.createString(parcel, header);
                    break;
                case 44:
                    i26 = SafeParcelReader.readInt(parcel, header);
                    break;
                case PendingPointsDialogFragment.CRUISE_DAYS /* 45 */:
                    strCreateString2 = SafeParcelReader.createString(parcel, header);
                    break;
            }
        }
        SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader);
        return new CardInfo(strCreateString, strCreateString2, bArrCreateByteArray, strCreateString3, strCreateString4, i14, tokenStatus, strCreateString5, uri, i15, i16, zzajVar, strCreateString6, zzazVar, strCreateString7, bArrCreateByteArray2, i17, i18, i19, zzahVar, zzafVar, strCreateString8, zzanVarArr, z14, arrayListCreateTypedList, z15, z16, j14, j15, z17, j16, strCreateString9, strCreateString10, zzeVar, i24, z18, strCreateString11, i25, z19, j17, strCreateString12, i26);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i14) {
        return new CardInfo[i14];
    }
}
