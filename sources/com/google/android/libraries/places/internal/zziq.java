package com.google.android.libraries.places.internal;

import android.text.TextUtils;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsResponse;
import com.google.android.libraries.places.api.net.PlacesStatusCodes;
import com.google.android.libraries.places.internal.zzie;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import mm3.C52615w;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zziq {
    public static final FindAutocompletePredictionsResponse zza(zzip zzipVar) throws ApiException {
        int iZza = zzjo.zza(zzipVar.status);
        if (PlacesStatusCodes.isError(iZza)) {
            throw new ApiException(new Status(iZza, zzjo.zzb(zzipVar.status, zzipVar.errorMessage)));
        }
        ArrayList arrayList = new ArrayList();
        zzie[] zzieVarArr = zzipVar.predictions;
        if (zzieVarArr != null) {
            for (zzie zzieVar : zzieVarArr) {
                if (zzieVar == null || TextUtils.isEmpty(zzieVar.zzc())) {
                    throw new ApiException(new Status(8, "Unexpected server error: Place ID not provided for an autocomplete prediction result"));
                }
                AutocompletePrediction.Builder builder = AutocompletePrediction.builder(zzieVar.zzc());
                builder.setDistanceMeters(zzieVar.zzb());
                builder.setPlaceTypes(zzjk.zzf(zzjk.zzd(zzieVar.zze())));
                builder.setTypes(zzjk.zzf(zzjk.zzc(zzieVar.zze())));
                builder.setFullText(C52615w.m165337e(zzieVar.zza()));
                builder.zzb(zzb(zzieVar.zzf()));
                zzie.zza zzaVarZzd = zzieVar.zzd();
                if (zzaVarZzd != null) {
                    builder.setPrimaryText(C52615w.m165337e(zzaVarZzd.zza()));
                    builder.zzc(zzb(zzaVarZzd.zzc()));
                    builder.setSecondaryText(C52615w.m165337e(zzaVarZzd.zzb()));
                    builder.zzd(zzb(zzaVarZzd.zzd()));
                }
                arrayList.add(builder.build());
            }
        }
        return FindAutocompletePredictionsResponse.newInstance(arrayList);
    }

    private static List zzb(List list) throws ApiException {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzie.zzb zzbVar = (zzie.zzb) it.next();
            Status status = new Status(8, "Unexpected server error: Place ID not provided for an autocomplete prediction result");
            if (zzbVar == null) {
                throw new ApiException(status);
            }
            Integer num = zzbVar.offset;
            Integer num2 = zzbVar.length;
            if (num == null || num2 == null) {
                throw new ApiException(status);
            }
            com.google.android.libraries.places.api.model.zzef zzefVarZzc = com.google.android.libraries.places.api.model.zzeg.zzc();
            zzefVarZzc.zza(num.intValue());
            zzefVarZzc.zzb(num2.intValue());
            arrayList.add(zzefVarZzc.zzc());
        }
        return arrayList;
    }
}
