package com.google.android.libraries.places.internal;

import android.text.TextUtils;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.net.FetchPlaceRequest;
import com.google.android.libraries.places.api.net.FetchPlaceResponse;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest;
import com.google.android.libraries.places.api.net.PlacesClient;
import mm3.C52609q;
import nm3.AbstractC55507l0;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzlp implements zzll {
    public static final /* synthetic */ int zza = 0;
    private static final AbstractC55507l0 zzb = AbstractC55507l0.m172890C(Place.Field.ID, Place.Field.TYPES);
    private final PlacesClient zzc;
    private final zzle zzd;
    private final AutocompleteSessionToken zze;
    private zzlm zzf;
    private zzln zzg;

    public zzlp(PlacesClient placesClient, zzle zzleVar, AutocompleteSessionToken autocompleteSessionToken, int i14) {
        this.zzc = placesClient;
        this.zzd = zzleVar;
        this.zze = autocompleteSessionToken;
    }

    @Override // com.google.android.libraries.places.internal.zzll
    public final Task zza(String str, int i14) {
        C52609q.m165283d(!TextUtils.isEmpty(str));
        zzlm zzlmVar = this.zzf;
        if (zzlmVar != null) {
            if (zzlmVar.zzb().equals(str)) {
                return (Task) C52609q.m165296q(zzlmVar.zzc());
            }
            zzlmVar.zza().cancel();
        }
        final zzlj zzljVar = new zzlj(new CancellationTokenSource(), str);
        this.zzf = zzljVar;
        PlacesClient placesClient = this.zzc;
        FindAutocompletePredictionsRequest.Builder builder = FindAutocompletePredictionsRequest.builder();
        builder.setQuery(str);
        builder.setLocationBias(this.zzd.zzf());
        builder.setLocationRestriction(this.zzd.zzg());
        builder.setCountries(this.zzd.zzh());
        builder.setRegionCode(this.zzd.zzm());
        builder.setInputOffset(Integer.valueOf(i14));
        builder.setTypeFilter(this.zzd.zzi());
        builder.setTypesFilter(this.zzd.zzj());
        builder.setSessionToken(this.zze);
        builder.setCancellationToken(zzljVar.zza().getToken());
        Task taskContinueWithTask = placesClient.zzm(builder.build(), 2).continueWithTask(new Continuation() { // from class: com.google.android.libraries.places.internal.zzlr
            @Override // com.google.android.gms.tasks.Continuation
            public final /* synthetic */ Object then(Task task) {
                int i15 = zzlp.zza;
                return zzljVar.zza().getToken().isCancellationRequested() ? Tasks.forCanceled() : task;
            }
        });
        zzljVar.zzd(taskContinueWithTask);
        return taskContinueWithTask;
    }

    @Override // com.google.android.libraries.places.internal.zzll
    public final Task zzb(AutocompletePrediction autocompletePrediction) {
        if (zzb.containsAll(this.zzd.zzb())) {
            Place.Builder builder = Place.builder();
            builder.setId(autocompletePrediction.getPlaceId());
            builder.setTypes(autocompletePrediction.getPlaceTypes().isEmpty() ? null : autocompletePrediction.getPlaceTypes());
            return Tasks.forResult(FetchPlaceResponse.newInstance(builder.build()));
        }
        zzln zzlnVar = this.zzg;
        if (zzlnVar != null) {
            if (zzlnVar.zzb().equals(autocompletePrediction.getPlaceId())) {
                return (Task) C52609q.m165296q(zzlnVar.zzc());
            }
            zzlnVar.zza().cancel();
        }
        final zzlk zzlkVar = new zzlk(new CancellationTokenSource(), autocompletePrediction.getPlaceId());
        this.zzg = zzlkVar;
        PlacesClient placesClient = this.zzc;
        FetchPlaceRequest.Builder builder2 = FetchPlaceRequest.builder(autocompletePrediction.getPlaceId(), this.zzd.zzb());
        builder2.setSessionToken(this.zze);
        builder2.setCancellationToken(zzlkVar.zza().getToken());
        Task taskContinueWithTask = placesClient.zzp(builder2.build(), 2).continueWithTask(new Continuation() { // from class: com.google.android.libraries.places.internal.zzlq
            @Override // com.google.android.gms.tasks.Continuation
            public final /* synthetic */ Object then(Task task) {
                int i14 = zzlp.zza;
                return zzlkVar.zza().getToken().isCancellationRequested() ? Tasks.forCanceled() : task;
            }
        });
        zzlkVar.zzd(taskContinueWithTask);
        return taskContinueWithTask;
    }

    @Override // com.google.android.libraries.places.internal.zzll
    public final void zzc() {
        zzlm zzlmVar = this.zzf;
        if (zzlmVar != null) {
            zzlmVar.zza().cancel();
        }
        zzln zzlnVar = this.zzg;
        if (zzlnVar != null) {
            zzlnVar.zza().cancel();
        }
        this.zzf = null;
        this.zzg = null;
    }

    @Override // com.google.android.libraries.places.internal.zzll
    public final void zzd() {
        this.zzc.zza();
    }
}
