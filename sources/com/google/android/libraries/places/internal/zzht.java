package com.google.android.libraries.places.internal;

import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.places.api.model.RouteModifiers;
import com.google.android.libraries.places.api.model.RoutingParameters;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzht {
    public zzht(zzga zzgaVar) {
    }

    public static final zzamx zza(RoutingParameters routingParameters) {
        zzamw zzamwVarZza = zzamx.zza();
        LatLng origin = routingParameters.getOrigin();
        if (origin != null) {
            zzamwVarZza.zza(zzga.zza(origin));
        }
        RoutingParameters.TravelMode travelMode = routingParameters.getTravelMode();
        int i14 = 5;
        if (travelMode != null) {
            RoutingParameters.RoutingPreference routingPreference = RoutingParameters.RoutingPreference.ROUTING_PREFERENCE_UNSPECIFIED;
            int iOrdinal = travelMode.ordinal();
            zzamwVarZza.zzc(iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? 2 : 6 : 5 : 4 : 3);
        }
        RouteModifiers routeModifiers = routingParameters.getRouteModifiers();
        if (routeModifiers != null) {
            zzamu zzamuVarZza = zzamv.zza();
            zzamuVarZza.zza(routeModifiers.isTollAvoided());
            zzamuVarZza.zzb(routeModifiers.isHighwayAvoided());
            zzamuVarZza.zzc(routeModifiers.isFerryAvoided());
            zzamuVarZza.zzd(routeModifiers.isIndoorAvoided());
            zzamwVarZza.zzb((zzamv) zzamuVarZza.zzx());
        }
        RoutingParameters.RoutingPreference routingPreference2 = routingParameters.getRoutingPreference();
        if (routingPreference2 != null) {
            RoutingParameters.TravelMode travelMode2 = RoutingParameters.TravelMode.TRAVEL_MODE_UNSPECIFIED;
            int iOrdinal2 = routingPreference2.ordinal();
            if (iOrdinal2 == 1) {
                i14 = 3;
            } else if (iOrdinal2 == 2) {
                i14 = 4;
            } else if (iOrdinal2 != 3) {
                i14 = 2;
            }
            zzamwVarZza.zzd(i14);
        }
        return (zzamx) zzamwVarZza.zzx();
    }
}
