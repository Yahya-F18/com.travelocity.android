package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.places.api.model.RoutingParameters;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzdu extends zzbc {
    public static final Parcelable.Creator<zzdu> CREATOR = new zzdt();

    public zzdu(LatLng latLng, RoutingParameters.TravelMode travelMode, RouteModifiers routeModifiers, RoutingParameters.RoutingPreference routingPreference) {
        super(latLng, travelMode, routeModifiers, routingPreference);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i14) {
        parcel.writeParcelable(getOrigin(), i14);
        parcel.writeParcelable(getTravelMode(), i14);
        parcel.writeParcelable(getRouteModifiers(), i14);
        parcel.writeParcelable(getRoutingPreference(), i14);
    }
}
