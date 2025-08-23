package com.google.android.libraries.places.internal;

import android.text.TextUtils;
import com.google.android.libraries.places.api.model.TypeFilter;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzio extends zzix {
    public zzio(FindAutocompletePredictionsRequest findAutocompletePredictionsRequest, Locale locale, String str, zzku zzkuVar) {
        super(findAutocompletePredictionsRequest, locale, str, zzkuVar);
    }

    @Override // com.google.android.libraries.places.internal.zzix
    public final Map zze() {
        HashMap map = new HashMap();
        FindAutocompletePredictionsRequest findAutocompletePredictionsRequest = (FindAutocompletePredictionsRequest) zza();
        TypeFilter typeFilter = findAutocompletePredictionsRequest.getTypeFilter();
        List<String> typesFilter = findAutocompletePredictionsRequest.getTypesFilter();
        String query = findAutocompletePredictionsRequest.getQuery();
        zzix.zzg(map, "input", query == null ? null : query.replaceFirst("^\\s+", "").replaceFirst("\\s+$", " "), null);
        if (typesFilter.isEmpty()) {
            zzix.zzg(map, "types", typeFilter != null ? zzjr.zza(typeFilter) : null, null);
        } else {
            zzix.zzg(map, "types", TextUtils.join("|", typesFilter), null);
        }
        zzix.zzg(map, "sessiontoken", findAutocompletePredictionsRequest.getSessionToken(), null);
        zzix.zzg(map, "origin", zzjp.zzc(findAutocompletePredictionsRequest.getOrigin()), null);
        zzix.zzg(map, "locationbias", zzjp.zzd(findAutocompletePredictionsRequest.getLocationBias()), null);
        zzix.zzg(map, "locationrestriction", zzjp.zze(findAutocompletePredictionsRequest.getLocationRestriction()), null);
        List<String> countries = findAutocompletePredictionsRequest.getCountries();
        StringBuilder sb4 = new StringBuilder();
        for (String str : countries) {
            String strConcat = TextUtils.isEmpty(str) ? null : "country:".concat(String.valueOf(str.toLowerCase(Locale.US)));
            if (strConcat != null) {
                if (sb4.length() != 0) {
                    sb4.append('|');
                }
                sb4.append(strConcat);
            }
        }
        zzix.zzg(map, "components", sb4.length() == 0 ? null : sb4.toString(), null);
        return map;
    }

    @Override // com.google.android.libraries.places.internal.zzix
    public final String zzf() {
        return "autocomplete/json";
    }
}
