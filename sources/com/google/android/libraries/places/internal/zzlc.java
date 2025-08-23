package com.google.android.libraries.places.internal;

import android.os.Parcel;
import android.os.Parcelable;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public enum zzlc implements Parcelable {
    FRAGMENT,
    INTENT;

    public static final Parcelable.Creator<zzlc> CREATOR = new Parcelable.Creator() { // from class: com.google.android.libraries.places.internal.zzlb
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
            return (zzlc) Enum.valueOf(zzlc.class, (String) C52609q.m165296q(parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Object[] newArray(int i14) {
            return new zzlc[i14];
        }
    };

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i14) {
        parcel.writeString(name());
    }
}
