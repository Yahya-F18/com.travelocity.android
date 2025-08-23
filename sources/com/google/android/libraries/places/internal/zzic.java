package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.model.Place;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import nm3.AbstractC55507l0;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzic {
    private final zzhq zza;

    public zzic(zzhq zzhqVar) {
        this.zza = zzhqVar;
    }

    public static final List zzb(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzajh zzajhVar = (zzajh) it.next();
            int iZza = zzajhVar.zza();
            int iZzc = zzajhVar.zzc() - zzajhVar.zza();
            com.google.android.libraries.places.api.model.zzef zzefVarZzc = com.google.android.libraries.places.api.model.zzeg.zzc();
            zzefVarZzc.zza(iZza);
            zzefVarZzc.zzb(iZzc);
            arrayList.add(zzefVarZzc.zzc());
        }
        return arrayList;
    }

    public final AutocompletePrediction zza(zzajk zzajkVar) {
        zzajd zzajdVarZzc = zzajkVar.zzc();
        if (!zzajkVar.zza()) {
            throw new IllegalArgumentException("Suggestion does not contain a PlacePrediction.");
        }
        List<Place.Type> listZza = this.zza.zza(zzajdVarZzc.zze());
        if (listZza == null) {
            listZza = AbstractC55507l0.m172888A();
        }
        AutocompletePrediction.Builder builder = AutocompletePrediction.builder(zzajdVarZzc.zza());
        builder.setDistanceMeters(Integer.valueOf(zzajdVarZzc.zzf()));
        builder.setPlaceTypes(listZza);
        builder.setTypes(AbstractC55507l0.m172900u(zzajdVarZzc.zze()));
        builder.setFullText(zzajdVarZzc.zzc().zza());
        builder.zzb(zzb(zzajdVarZzc.zzc().zzc()));
        builder.setPrimaryText(zzajdVarZzc.zzd().zza().zza());
        builder.zzc(zzb(zzajdVarZzc.zzd().zza().zzc()));
        builder.setSecondaryText(zzajdVarZzc.zzd().zzc().zza());
        builder.zzd(zzb(zzajdVarZzc.zzd().zzc().zzc()));
        return builder.build();
    }
}
