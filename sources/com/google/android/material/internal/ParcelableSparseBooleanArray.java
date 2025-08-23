package com.google.android.material.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import androidx.annotation.NonNull;

/* loaded from: classes10.dex */
public class ParcelableSparseBooleanArray extends SparseBooleanArray implements Parcelable {
    public static final Parcelable.Creator<ParcelableSparseBooleanArray> CREATOR = new C18961a();

    /* renamed from: com.google.android.material.internal.ParcelableSparseBooleanArray$a */
    public class C18961a implements Parcelable.Creator<ParcelableSparseBooleanArray> {
        @Override // android.os.Parcelable.Creator
        @NonNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ParcelableSparseBooleanArray createFromParcel(@NonNull Parcel parcel) {
            int i14 = parcel.readInt();
            ParcelableSparseBooleanArray parcelableSparseBooleanArray = new ParcelableSparseBooleanArray(i14);
            int[] iArr = new int[i14];
            boolean[] zArr = new boolean[i14];
            parcel.readIntArray(iArr);
            parcel.readBooleanArray(zArr);
            for (int i15 = 0; i15 < i14; i15++) {
                parcelableSparseBooleanArray.put(iArr[i15], zArr[i15]);
            }
            return parcelableSparseBooleanArray;
        }

        @Override // android.os.Parcelable.Creator
        @NonNull
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ParcelableSparseBooleanArray[] newArray(int i14) {
            return new ParcelableSparseBooleanArray[i14];
        }
    }

    public ParcelableSparseBooleanArray() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i14) {
        int[] iArr = new int[size()];
        boolean[] zArr = new boolean[size()];
        for (int i15 = 0; i15 < size(); i15++) {
            iArr[i15] = keyAt(i15);
            zArr[i15] = valueAt(i15);
        }
        parcel.writeInt(size());
        parcel.writeIntArray(iArr);
        parcel.writeBooleanArray(zArr);
    }

    public ParcelableSparseBooleanArray(int i14) {
        super(i14);
    }
}
