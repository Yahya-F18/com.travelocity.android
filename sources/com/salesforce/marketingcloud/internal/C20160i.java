package com.salesforce.marketingcloud.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* renamed from: com.salesforce.marketingcloud.internal.i */
/* loaded from: classes11.dex */
public class C20160i {
    private C20160i() {
    }

    @NonNull
    /* renamed from: a */
    public static byte[] m58106a(@NonNull Parcelable parcelable) {
        Parcel parcelObtain = Parcel.obtain();
        parcelable.writeToParcel(parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        return bArrMarshall;
    }

    @NonNull
    /* renamed from: a */
    public static <T> T m58105a(@NonNull byte[] bArr, @NonNull Parcelable.Creator<T> creator) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArr, 0, bArr.length);
        parcelObtain.setDataPosition(0);
        T tCreateFromParcel = creator.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        return tCreateFromParcel;
    }
}
