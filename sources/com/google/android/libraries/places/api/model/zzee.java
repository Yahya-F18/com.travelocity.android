package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzee extends zzbk {
    public static final Parcelable.Creator<zzee> CREATOR = new zzed();

    public zzee(LocalDate localDate, DayOfWeek dayOfWeek, LocalTime localTime, boolean z14) {
        super(localDate, dayOfWeek, localTime, z14);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i14) {
        parcel.writeParcelable(getDate(), i14);
        parcel.writeParcelable(getDay(), i14);
        parcel.writeParcelable(getTime(), i14);
        parcel.writeInt(isTruncated() ? 1 : 0);
    }
}
