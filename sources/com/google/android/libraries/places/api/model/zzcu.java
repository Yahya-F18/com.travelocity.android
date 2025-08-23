package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzcu extends zzad {
    public static final Parcelable.Creator<zzcu> CREATOR = new zzct();

    public zzcu(int i14, int i15) {
        super(i14, i15);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i14) {
        parcel.writeInt(getHours());
        parcel.writeInt(getMinutes());
    }
}
