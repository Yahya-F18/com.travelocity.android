package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzcg extends zzr {
    public static final Parcelable.Creator<zzcg> CREATOR = new zzcf();

    public zzcg(Integer num, List list) {
        super(num, list);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i14) {
        parcel.writeInt(getConnectorCount().intValue());
        parcel.writeList(getConnectorAggregations());
    }
}
