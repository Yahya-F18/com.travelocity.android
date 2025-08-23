package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.api.net.FetchPlaceRequest;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzik extends zzix {
    public zzik(FetchPlaceRequest fetchPlaceRequest, Locale locale, String str, zzku zzkuVar) {
        super(fetchPlaceRequest, locale, str, zzkuVar);
    }

    @Override // com.google.android.libraries.places.internal.zzix
    public final Map zze() {
        FetchPlaceRequest fetchPlaceRequest = (FetchPlaceRequest) zza();
        HashMap map = new HashMap();
        zzix.zzg(map, "placeid", fetchPlaceRequest.getPlaceId(), null);
        zzix.zzg(map, "sessiontoken", fetchPlaceRequest.getSessionToken(), null);
        zzix.zzg(map, "fields", zzjq.zzb(fetchPlaceRequest.getPlaceFields()), null);
        return map;
    }

    @Override // com.google.android.libraries.places.internal.zzix
    public final String zzf() {
        return "details/json";
    }
}
