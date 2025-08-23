package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.api.model.PlaceTypes;
import com.google.android.libraries.places.api.model.TypeFilter;
import nm3.AbstractC55510m0;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzjr {
    private static final AbstractC55510m0 zza = AbstractC55510m0.m172914a().m172937f(TypeFilter.ADDRESS, PlaceTypes.ADDRESS).m172937f(TypeFilter.CITIES, PlaceTypes.CITIES).m172937f(TypeFilter.ESTABLISHMENT, PlaceTypes.ESTABLISHMENT).m172937f(TypeFilter.GEOCODE, PlaceTypes.GEOCODE).m172937f(TypeFilter.REGIONS, PlaceTypes.REGIONS).m172934c();

    public static String zza(TypeFilter typeFilter) {
        String str = (String) zza.get(typeFilter);
        return str == null ? "" : str;
    }
}
