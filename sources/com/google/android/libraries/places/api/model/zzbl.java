package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.places.api.model.Place;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbl implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        return new zzbm((Place.BooleanPlaceAttributeValue) parcel.readParcelable(AccessibilityOptions.class.getClassLoader()), (Place.BooleanPlaceAttributeValue) parcel.readParcelable(AccessibilityOptions.class.getClassLoader()), (Place.BooleanPlaceAttributeValue) parcel.readParcelable(AccessibilityOptions.class.getClassLoader()), (Place.BooleanPlaceAttributeValue) parcel.readParcelable(AccessibilityOptions.class.getClassLoader()));
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i14) {
        return new zzbm[i14];
    }
}
