package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzdk extends zzas {
    public static final Parcelable.Creator<zzdk> CREATOR = new zzdj();

    public zzdk(Place place, double d14) {
        super(place, d14);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i14) {
        parcel.writeParcelable(getPlace(), i14);
        parcel.writeDouble(getLikelihood());
    }
}
