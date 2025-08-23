package com.google.android.libraries.places.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.model.TypeFilter;
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;
import nm3.AbstractC55507l0;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzkx implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        return new zzky((AutocompleteActivityMode) parcel.readParcelable(zzle.class.getClassLoader()), AbstractC55507l0.m172900u(parcel.readArrayList(Place.Field.class.getClassLoader())), (zzlc) parcel.readParcelable(zzle.class.getClassLoader()), parcel.readInt() == 0 ? parcel.readString() : null, parcel.readInt() == 0 ? parcel.readString() : null, (LocationBias) parcel.readParcelable(zzle.class.getClassLoader()), (LocationRestriction) parcel.readParcelable(zzle.class.getClassLoader()), AbstractC55507l0.m172900u(parcel.readArrayList(String.class.getClassLoader())), (TypeFilter) parcel.readParcelable(zzle.class.getClassLoader()), AbstractC55507l0.m172900u(parcel.readArrayList(String.class.getClassLoader())), parcel.readInt(), parcel.readInt(), parcel.readInt() == 0 ? parcel.readString() : null);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i14) {
        return new zzky[i14];
    }
}
