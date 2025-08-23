package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzea extends zzbg {
    public static final Parcelable.Creator<zzea> CREATOR = new zzdz();

    public zzea(LocalDate localDate, boolean z14) {
        super(localDate, z14);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i14) {
        parcel.writeParcelable(getDate(), i14);
        parcel.writeInt(isExceptional() ? 1 : 0);
    }
}
