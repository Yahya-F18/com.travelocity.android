package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.places.api.model.RoutingParameters;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzdt implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        return new zzdu((LatLng) parcel.readParcelable(RoutingParameters.class.getClassLoader()), (RoutingParameters.TravelMode) parcel.readParcelable(RoutingParameters.class.getClassLoader()), (RouteModifiers) parcel.readParcelable(RoutingParameters.class.getClassLoader()), (RoutingParameters.RoutingPreference) parcel.readParcelable(RoutingParameters.class.getClassLoader()));
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i14) {
        return new zzdu[i14];
    }
}
