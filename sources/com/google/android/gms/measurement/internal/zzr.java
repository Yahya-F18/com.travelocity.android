package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.expedia.account.presenter.Presenter;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.webview.WebViewConstants;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.maps.model.PinConfig;
import java.util.ArrayList;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* loaded from: classes10.dex */
public final class zzr implements Parcelable.Creator<zzp> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzp createFromParcel(Parcel parcel) {
        int iValidateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
        String strCreateString = null;
        String strCreateString2 = null;
        String strCreateString3 = null;
        String strCreateString4 = null;
        String strCreateString5 = null;
        String strCreateString6 = null;
        String strCreateString7 = null;
        Boolean booleanObject = null;
        ArrayList<String> arrayListCreateStringList = null;
        String strCreateString8 = null;
        String strCreateString9 = null;
        String strCreateString10 = null;
        long j14 = 0;
        long j15 = 0;
        long j16 = 0;
        long j17 = 0;
        long j18 = 0;
        long j19 = 0;
        long j24 = 0;
        boolean z14 = true;
        boolean z15 = true;
        boolean z16 = false;
        int i14 = 0;
        boolean z17 = false;
        boolean z18 = false;
        int i15 = 0;
        int i16 = 0;
        long j25 = -2147483648L;
        String strCreateString11 = "";
        String strCreateString12 = strCreateString11;
        String strCreateString13 = strCreateString12;
        String strCreateString14 = strCreateString13;
        int i17 = 100;
        while (parcel.dataPosition() < iValidateObjectHeader) {
            int header = SafeParcelReader.readHeader(parcel);
            switch (SafeParcelReader.getFieldId(header)) {
                case 2:
                    strCreateString = SafeParcelReader.createString(parcel, header);
                    break;
                case 3:
                    strCreateString2 = SafeParcelReader.createString(parcel, header);
                    break;
                case 4:
                    strCreateString3 = SafeParcelReader.createString(parcel, header);
                    break;
                case 5:
                    strCreateString4 = SafeParcelReader.createString(parcel, header);
                    break;
                case 6:
                    j14 = SafeParcelReader.readLong(parcel, header);
                    break;
                case 7:
                    j15 = SafeParcelReader.readLong(parcel, header);
                    break;
                case 8:
                    strCreateString5 = SafeParcelReader.createString(parcel, header);
                    break;
                case 9:
                    z14 = SafeParcelReader.readBoolean(parcel, header);
                    break;
                case 10:
                    z16 = SafeParcelReader.readBoolean(parcel, header);
                    break;
                case 11:
                    j25 = SafeParcelReader.readLong(parcel, header);
                    break;
                case 12:
                    strCreateString6 = SafeParcelReader.createString(parcel, header);
                    break;
                case 13:
                case 17:
                case 20:
                case WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT /* 33 */:
                default:
                    SafeParcelReader.skipUnknownField(parcel, header);
                    break;
                case 14:
                    j16 = SafeParcelReader.readLong(parcel, header);
                    break;
                case 15:
                    i14 = SafeParcelReader.readInt(parcel, header);
                    break;
                case 16:
                    z15 = SafeParcelReader.readBoolean(parcel, header);
                    break;
                case 18:
                    z17 = SafeParcelReader.readBoolean(parcel, header);
                    break;
                case 19:
                    strCreateString7 = SafeParcelReader.createString(parcel, header);
                    break;
                case 21:
                    booleanObject = SafeParcelReader.readBooleanObject(parcel, header);
                    break;
                case 22:
                    j17 = SafeParcelReader.readLong(parcel, header);
                    break;
                case ConnectionResult.API_DISABLED /* 23 */:
                    arrayListCreateStringList = SafeParcelReader.createStringList(parcel, header);
                    break;
                case 24:
                    strCreateString8 = SafeParcelReader.createString(parcel, header);
                    break;
                case 25:
                    strCreateString11 = SafeParcelReader.createString(parcel, header);
                    break;
                case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                    strCreateString12 = SafeParcelReader.createString(parcel, header);
                    break;
                case 27:
                    strCreateString9 = SafeParcelReader.createString(parcel, header);
                    break;
                case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
                    z18 = SafeParcelReader.readBoolean(parcel, header);
                    break;
                case 29:
                    j18 = SafeParcelReader.readLong(parcel, header);
                    break;
                case 30:
                    i17 = SafeParcelReader.readInt(parcel, header);
                    break;
                case 31:
                    strCreateString13 = SafeParcelReader.createString(parcel, header);
                    break;
                case 32:
                    i15 = SafeParcelReader.readInt(parcel, header);
                    break;
                case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
                    j19 = SafeParcelReader.readLong(parcel, header);
                    break;
                case PendingPointsDialogFragment.HOTEL_DAYS /* 35 */:
                    strCreateString10 = SafeParcelReader.createString(parcel, header);
                    break;
                case 36:
                    strCreateString14 = SafeParcelReader.createString(parcel, header);
                    break;
                case PinConfig.BITMAP_LENGTH_DP /* 37 */:
                    j24 = SafeParcelReader.readLong(parcel, header);
                    break;
                case 38:
                    i16 = SafeParcelReader.readInt(parcel, header);
                    break;
            }
        }
        SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader);
        return new zzp(strCreateString, strCreateString2, strCreateString3, strCreateString4, j14, j15, strCreateString5, z14, z16, j25, strCreateString6, j16, i14, z15, z17, strCreateString7, booleanObject, j17, arrayListCreateStringList, strCreateString8, strCreateString11, strCreateString12, strCreateString9, z18, j18, i17, strCreateString13, i15, j19, strCreateString10, strCreateString14, j24, i16);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzp[] newArray(int i14) {
        return new zzp[i14];
    }
}
