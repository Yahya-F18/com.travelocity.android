package com.google.android.libraries.places.internal;

import android.location.Location;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.libraries.places.api.model.OpeningHours;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.net.FetchPhotoRequest;
import com.google.android.libraries.places.api.net.FetchPhotoResponse;
import com.google.android.libraries.places.api.net.FetchPlaceRequest;
import com.google.android.libraries.places.api.net.FetchPlaceResponse;
import com.google.android.libraries.places.api.net.FetchResolvedPhotoUriRequest;
import com.google.android.libraries.places.api.net.FetchResolvedPhotoUriResponse;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsResponse;
import com.google.android.libraries.places.api.net.FindCurrentPlaceRequest;
import com.google.android.libraries.places.api.net.FindCurrentPlaceResponse;
import com.google.android.libraries.places.api.net.IsOpenRequest;
import com.google.android.libraries.places.api.net.IsOpenResponse;
import com.google.android.libraries.places.api.net.PlacesClient;
import com.google.android.libraries.places.api.net.PlacesStatusCodes;
import com.google.android.libraries.places.api.net.SearchByTextRequest;
import com.google.android.libraries.places.api.net.SearchByTextResponse;
import com.google.android.libraries.places.api.net.SearchNearbyRequest;
import com.google.android.libraries.places.api.net.SearchNearbyResponse;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzex implements PlacesClient {
    private final zzeh zza;
    private final zzdx zzb;
    private final zzeb zzc;
    private final zzkf zzd;
    private final zzdj zze;
    private final zzgm zzf;
    private final zzkg zzg;

    public zzex(zzkg zzkgVar, zzeh zzehVar, zzdx zzdxVar, zzeb zzebVar, zzkf zzkfVar, zzdj zzdjVar, zzgm zzgmVar) {
        this.zzg = zzkgVar;
        this.zza = zzehVar;
        this.zzb = zzdxVar;
        this.zzc = zzebVar;
        this.zzd = zzkfVar;
        this.zze = zzdjVar;
        this.zzf = zzgmVar;
    }

    private static void zzH(zzdt zzdtVar, zzdv zzdvVar) {
        zzdt.zzb(zzdtVar, zzdt.zza("Duration"));
        zzdo.zza();
        zzdo.zza();
        zzdt.zzb(zzdtVar, zzdt.zza("Battery"));
        zzdo.zza();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Task zzI(Task task) {
        ApiException apiException;
        Exception exception = task.getException();
        if (exception == null) {
            return task;
        }
        if (exception instanceof ApiException) {
            apiException = (ApiException) exception;
        } else if (exception instanceof zzaxv) {
            zzaxs zzaxsVarZzb = zzaxs.zzb((zzaxv) exception);
            zzaxp zzaxpVar = zzaxp.OK;
            int iOrdinal = zzaxsVarZzb.zzg().ordinal();
            apiException = iOrdinal != 3 ? iOrdinal != 4 ? iOrdinal != 5 ? iOrdinal != 7 ? iOrdinal != 13 ? iOrdinal != 14 ? new ApiException(new Status(13, zzaxsVarZzb.zzh())) : new ApiException(new Status(7, zzaxsVarZzb.zzh())) : new ApiException(new Status(8, zzaxsVarZzb.zzh())) : new ApiException(new Status(PlacesStatusCodes.REQUEST_DENIED, zzaxsVarZzb.zzh())) : new ApiException(new Status(PlacesStatusCodes.NOT_FOUND, zzaxsVarZzb.zzh())) : new ApiException(new Status(15, zzaxsVarZzb.zzh())) : new ApiException(new Status(PlacesStatusCodes.INVALID_REQUEST, zzaxsVarZzb.zzh()));
        } else {
            apiException = new ApiException(new Status(13, exception.toString()));
        }
        return Tasks.forException(apiException);
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final Task<FetchPhotoResponse> fetchPhoto(FetchPhotoRequest fetchPhotoRequest) {
        return zzn(fetchPhotoRequest, 1);
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final Task<FetchPlaceResponse> fetchPlace(FetchPlaceRequest fetchPlaceRequest) {
        return zzp(fetchPlaceRequest, 1);
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final Task<FetchResolvedPhotoUriResponse> fetchResolvedPhotoUri(FetchResolvedPhotoUriRequest fetchResolvedPhotoUriRequest) {
        return zzo(fetchResolvedPhotoUriRequest, 1);
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final Task<FindAutocompletePredictionsResponse> findAutocompletePredictions(FindAutocompletePredictionsRequest findAutocompletePredictionsRequest) {
        return zzm(findAutocompletePredictionsRequest, 1);
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final Task<FindCurrentPlaceResponse> findCurrentPlace(FindCurrentPlaceRequest findCurrentPlaceRequest) {
        return zzr(findCurrentPlaceRequest, null, 1);
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final Task<IsOpenResponse> isOpen(IsOpenRequest isOpenRequest) {
        return zzs(isOpenRequest, 1);
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final Task<SearchByTextResponse> searchByText(SearchByTextRequest searchByTextRequest) {
        return zzt(searchByTextRequest, 1);
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final Task<SearchNearbyResponse> searchNearby(SearchNearbyRequest searchNearbyRequest) {
        return zzu(searchNearbyRequest, 1);
    }

    public final /* synthetic */ FetchPlaceResponse zzA(FetchPlaceRequest fetchPlaceRequest, int i14, zzdv zzdvVar, Task task) {
        this.zzd.zzm(fetchPlaceRequest, 3, i14);
        zzH(zzdt.zza("GetPlace"), zzdvVar);
        return (FetchPlaceResponse) task.getResult();
    }

    public final /* synthetic */ Task zzB(FindCurrentPlaceRequest findCurrentPlaceRequest, String str, int i14, Location location) {
        C52609q.m165297r(location, "Location must not be null.");
        return this.zza.zzd(findCurrentPlaceRequest, location, this.zzc.zza(null), i14);
    }

    public final /* synthetic */ FindCurrentPlaceResponse zzC(FindCurrentPlaceRequest findCurrentPlaceRequest, long j14, int i14, zzdv zzdvVar, Task task) {
        this.zzd.zza(findCurrentPlaceRequest, task, j14, this.zze.zza(), i14);
        zzH(zzdt.zza("FindCurrentPlace"), zzdvVar);
        return (FindCurrentPlaceResponse) task.getResult();
    }

    public final /* synthetic */ FetchPlaceResponse zzD(FetchPlaceRequest fetchPlaceRequest, int i14, zzdv zzdvVar, Task task) {
        this.zzd.zzo(fetchPlaceRequest, 2, i14);
        zzH(zzdt.zza("IsOpenFetchPlace"), zzdvVar);
        return (FetchPlaceResponse) task.getResult();
    }

    public final /* synthetic */ FetchPlaceResponse zzE(FetchPlaceRequest fetchPlaceRequest, int i14, zzdv zzdvVar, Task task) {
        this.zzd.zzo(fetchPlaceRequest, 3, i14);
        zzH(zzdt.zza("IsOpenGetPlace"), zzdvVar);
        return (FetchPlaceResponse) task.getResult();
    }

    public final /* synthetic */ SearchByTextResponse zzF(SearchByTextRequest searchByTextRequest, int i14, zzdv zzdvVar, Task task) {
        this.zzd.zze(searchByTextRequest, i14);
        zzH(zzdt.zza("SearchByText"), zzdvVar);
        return (SearchByTextResponse) task.getResult();
    }

    public final /* synthetic */ SearchNearbyResponse zzG(SearchNearbyRequest searchNearbyRequest, int i14, zzdv zzdvVar, Task task) {
        this.zzd.zzi(searchNearbyRequest, i14);
        zzH(zzdt.zza("SearchNearby"), zzdvVar);
        return (SearchNearbyResponse) task.getResult();
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final void zza() {
        this.zzf.zza();
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final Task zzm(final FindAutocompletePredictionsRequest findAutocompletePredictionsRequest, final int i14) {
        try {
            C52609q.m165297r(findAutocompletePredictionsRequest, "Request must not be null.");
            zzdo.zza();
            final zzdv zzdvVarZza = zzdv.zza();
            return (!this.zzg.zzh() || i14 == 2) ? this.zza.zza(findAutocompletePredictionsRequest, i14).continueWith(new Continuation() { // from class: com.google.android.libraries.places.internal.zzfw
                @Override // com.google.android.gms.tasks.Continuation
                public final /* synthetic */ Object then(Task task) {
                    return this.zza.zzv(findAutocompletePredictionsRequest, i14, zzdvVarZza, task);
                }
            }).continueWithTask(zzey.zza) : this.zzf.zzl(findAutocompletePredictionsRequest, i14).continueWith(new Continuation() { // from class: com.google.android.libraries.places.internal.zzfj
                @Override // com.google.android.gms.tasks.Continuation
                public final /* synthetic */ Object then(Task task) {
                    return this.zza.zzw(findAutocompletePredictionsRequest, i14, zzdvVarZza, task);
                }
            }).continueWithTask(zzfo.zza);
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final Task zzn(final FetchPhotoRequest fetchPhotoRequest, final int i14) {
        try {
            C52609q.m165297r(fetchPhotoRequest, "Request must not be null.");
            zzdo.zza();
            final zzdv zzdvVarZza = zzdv.zza();
            return this.zza.zzb(fetchPhotoRequest, i14).continueWith(new Continuation() { // from class: com.google.android.libraries.places.internal.zzfp
                @Override // com.google.android.gms.tasks.Continuation
                public final /* synthetic */ Object then(Task task) {
                    return this.zza.zzx(fetchPhotoRequest, i14, zzdvVarZza, task);
                }
            }).continueWithTask(zzfq.zza);
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final Task zzo(final FetchResolvedPhotoUriRequest fetchResolvedPhotoUriRequest, final int i14) {
        try {
            C52609q.m165297r(fetchResolvedPhotoUriRequest, "Request must not be null.");
            zzdo.zza();
            final zzdv zzdvVarZza = zzdv.zza();
            return this.zzf.zzn(fetchResolvedPhotoUriRequest, i14).continueWith(new Continuation() { // from class: com.google.android.libraries.places.internal.zzfr
                @Override // com.google.android.gms.tasks.Continuation
                public final /* synthetic */ Object then(Task task) {
                    return this.zza.zzy(fetchResolvedPhotoUriRequest, i14, zzdvVarZza, task);
                }
            }).continueWithTask(zzfs.zza);
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final Task zzp(final FetchPlaceRequest fetchPlaceRequest, final int i14) {
        try {
            C52609q.m165297r(fetchPlaceRequest, "Request must not be null.");
            zzdo.zza();
            final zzdv zzdvVarZza = zzdv.zza();
            return (!this.zzg.zzh() || i14 == 2) ? this.zza.zzc(fetchPlaceRequest, i14).continueWith(new Continuation() { // from class: com.google.android.libraries.places.internal.zzft
                @Override // com.google.android.gms.tasks.Continuation
                public final /* synthetic */ Object then(Task task) {
                    return this.zza.zzz(fetchPlaceRequest, i14, zzdvVarZza, task);
                }
            }).continueWithTask(zzfu.zza) : this.zzf.zzm(fetchPlaceRequest, i14).continueWith(new Continuation() { // from class: com.google.android.libraries.places.internal.zzfv
                @Override // com.google.android.gms.tasks.Continuation
                public final /* synthetic */ Object then(Task task) {
                    return this.zza.zzA(fetchPlaceRequest, i14, zzdvVarZza, task);
                }
            }).continueWithTask(zzez.zza);
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final Task zzq(FindCurrentPlaceRequest findCurrentPlaceRequest, int i14) {
        return zzr(findCurrentPlaceRequest, null, 3);
    }

    public final Task zzr(final FindCurrentPlaceRequest findCurrentPlaceRequest, String str, final int i14) {
        try {
            C52609q.m165297r(findCurrentPlaceRequest, "Request must not be null.");
            final long jZza = this.zze.zza();
            zzdo.zza();
            final zzdv zzdvVarZza = zzdv.zza();
            final String str2 = null;
            return this.zzb.zza(findCurrentPlaceRequest.getCancellationToken()).onSuccessTask(new SuccessContinuation(findCurrentPlaceRequest, str2, i14) { // from class: com.google.android.libraries.places.internal.zzfa
                private final /* synthetic */ FindCurrentPlaceRequest zzb;
                private final /* synthetic */ int zzc;

                {
                    this.zzc = i14;
                }

                @Override // com.google.android.gms.tasks.SuccessContinuation
                public final /* synthetic */ Task then(Object obj) {
                    return this.zza.zzB(this.zzb, null, this.zzc, (Location) obj);
                }
            }).continueWith(new Continuation() { // from class: com.google.android.libraries.places.internal.zzfb
                @Override // com.google.android.gms.tasks.Continuation
                public final /* synthetic */ Object then(Task task) {
                    return this.zza.zzC(findCurrentPlaceRequest, jZza, i14, zzdvVarZza, task);
                }
            }).continueWithTask(zzfc.zza);
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final Task zzs(IsOpenRequest isOpenRequest, final int i14) {
        List arrayList;
        try {
            C52609q.m165297r(isOpenRequest, "Request must not be null.");
            final Place place = isOpenRequest.getPlace();
            String placeId = isOpenRequest.getPlaceId();
            final long utcTimeMillis = isOpenRequest.getUtcTimeMillis();
            final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            if (place == null) {
                int i15 = com.google.android.libraries.places.api.model.zzen.zza;
                arrayList = Arrays.asList(Place.Field.BUSINESS_STATUS, Place.Field.CURRENT_OPENING_HOURS, Place.Field.OPENING_HOURS, Place.Field.UTC_OFFSET);
            } else {
                arrayList = new ArrayList();
                Place.BusinessStatus businessStatus = place.getBusinessStatus();
                if (businessStatus == null || businessStatus == Place.BusinessStatus.OPERATIONAL) {
                    if (businessStatus == null) {
                        arrayList.add(Place.Field.BUSINESS_STATUS);
                    }
                    if (place.getCurrentOpeningHours() == null) {
                        arrayList.add(Place.Field.CURRENT_OPENING_HOURS);
                    }
                    if (place.getOpeningHours() == null) {
                        arrayList.add(Place.Field.OPENING_HOURS);
                    }
                    if (place.getUtcOffsetMinutes() == null) {
                        arrayList.add(Place.Field.UTC_OFFSET);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                taskCompletionSource.setResult(IsOpenResponse.newInstance(com.google.android.libraries.places.api.model.zzen.zza((Place) C52609q.m165296q(place), utcTimeMillis)));
                return taskCompletionSource.getTask();
            }
            if (place != null) {
                placeId = place.getId();
            }
            FetchPlaceRequest.Builder builder = FetchPlaceRequest.builder((String) C52609q.m165296q(placeId), arrayList);
            builder.setCancellationToken(isOpenRequest.getCancellationToken());
            final FetchPlaceRequest fetchPlaceRequestBuild = builder.build();
            zzdo.zza();
            final zzdv zzdvVarZza = zzdv.zza();
            return this.zzg.zzh() ? this.zzf.zzm(fetchPlaceRequestBuild, i14).continueWith(new Continuation() { // from class: com.google.android.libraries.places.internal.zzfg
                @Override // com.google.android.gms.tasks.Continuation
                public final /* synthetic */ Object then(Task task) {
                    return this.zza.zzE(fetchPlaceRequestBuild, i14, zzdvVarZza, task);
                }
            }).onSuccessTask(new SuccessContinuation() { // from class: com.google.android.libraries.places.internal.zzfh
                @Override // com.google.android.gms.tasks.SuccessContinuation
                public final /* synthetic */ Task then(Object obj) {
                    Place place2 = ((FetchPlaceResponse) obj).getPlace();
                    Place.BusinessStatus businessStatus2 = place2.getBusinessStatus();
                    OpeningHours currentOpeningHours = place2.getCurrentOpeningHours();
                    OpeningHours openingHours = place2.getOpeningHours();
                    Integer utcOffsetMinutes = place2.getUtcOffsetMinutes();
                    Place place3 = place;
                    if (place3 != null) {
                        if (utcOffsetMinutes == null) {
                            utcOffsetMinutes = place3.getUtcOffsetMinutes();
                        }
                        if (businessStatus2 == null) {
                            businessStatus2 = place3.getBusinessStatus();
                        }
                        if (currentOpeningHours == null) {
                            currentOpeningHours = place3.getCurrentOpeningHours();
                        }
                        if (openingHours == null) {
                            openingHours = place3.getOpeningHours();
                        }
                    }
                    TaskCompletionSource taskCompletionSource2 = taskCompletionSource;
                    long j14 = utcTimeMillis;
                    Place.Builder builder2 = Place.builder();
                    builder2.setBusinessStatus(businessStatus2);
                    builder2.setCurrentOpeningHours(currentOpeningHours);
                    builder2.setOpeningHours(openingHours);
                    builder2.setUtcOffsetMinutes(utcOffsetMinutes);
                    taskCompletionSource2.setResult(IsOpenResponse.newInstance(com.google.android.libraries.places.api.model.zzen.zza(builder2.build(), j14)));
                    return taskCompletionSource2.getTask();
                }
            }).continueWithTask(zzfi.zza) : this.zza.zzc(fetchPlaceRequestBuild, i14).continueWith(new Continuation() { // from class: com.google.android.libraries.places.internal.zzfd
                @Override // com.google.android.gms.tasks.Continuation
                public final /* synthetic */ Object then(Task task) {
                    return this.zza.zzD(fetchPlaceRequestBuild, i14, zzdvVarZza, task);
                }
            }).onSuccessTask(new SuccessContinuation() { // from class: com.google.android.libraries.places.internal.zzfe
                @Override // com.google.android.gms.tasks.SuccessContinuation
                public final /* synthetic */ Task then(Object obj) {
                    Place place2 = ((FetchPlaceResponse) obj).getPlace();
                    Place.BusinessStatus businessStatus2 = place2.getBusinessStatus();
                    OpeningHours currentOpeningHours = place2.getCurrentOpeningHours();
                    OpeningHours openingHours = place2.getOpeningHours();
                    Integer utcOffsetMinutes = place2.getUtcOffsetMinutes();
                    Place place3 = place;
                    if (place3 != null) {
                        if (utcOffsetMinutes == null) {
                            utcOffsetMinutes = place3.getUtcOffsetMinutes();
                        }
                        if (businessStatus2 == null) {
                            businessStatus2 = place3.getBusinessStatus();
                        }
                        if (currentOpeningHours == null) {
                            currentOpeningHours = place3.getCurrentOpeningHours();
                        }
                        if (openingHours == null) {
                            openingHours = place3.getOpeningHours();
                        }
                    }
                    TaskCompletionSource taskCompletionSource2 = taskCompletionSource;
                    long j14 = utcTimeMillis;
                    Place.Builder builder2 = Place.builder();
                    builder2.setBusinessStatus(businessStatus2);
                    builder2.setCurrentOpeningHours(currentOpeningHours);
                    builder2.setOpeningHours(openingHours);
                    builder2.setUtcOffsetMinutes(utcOffsetMinutes);
                    taskCompletionSource2.setResult(IsOpenResponse.newInstance(com.google.android.libraries.places.api.model.zzen.zza(builder2.build(), j14)));
                    return taskCompletionSource2.getTask();
                }
            }).continueWithTask(zzff.zza);
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final Task zzt(final SearchByTextRequest searchByTextRequest, final int i14) {
        try {
            C52609q.m165297r(searchByTextRequest, "Request must not be null.");
            zzdo.zza();
            final zzdv zzdvVarZza = zzdv.zza();
            return this.zzf.zzk(searchByTextRequest, i14).continueWith(new Continuation() { // from class: com.google.android.libraries.places.internal.zzfk
                @Override // com.google.android.gms.tasks.Continuation
                public final /* synthetic */ Object then(Task task) {
                    return this.zza.zzF(searchByTextRequest, i14, zzdvVarZza, task);
                }
            }).continueWithTask(zzfl.zza);
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final Task zzu(final SearchNearbyRequest searchNearbyRequest, final int i14) {
        try {
            C52609q.m165297r(searchNearbyRequest, "Request must not be null.");
            zzdo.zza();
            final zzdv zzdvVarZza = zzdv.zza();
            return this.zzf.zzo(searchNearbyRequest, i14).continueWith(new Continuation() { // from class: com.google.android.libraries.places.internal.zzfm
                @Override // com.google.android.gms.tasks.Continuation
                public final /* synthetic */ Object then(Task task) {
                    return this.zza.zzG(searchNearbyRequest, i14, zzdvVarZza, task);
                }
            }).continueWithTask(zzfn.zza);
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
    }

    public final /* synthetic */ FindAutocompletePredictionsResponse zzv(FindAutocompletePredictionsRequest findAutocompletePredictionsRequest, int i14, zzdv zzdvVar, Task task) {
        this.zzd.zzk(findAutocompletePredictionsRequest, 2, i14);
        zzH(zzdt.zza("FindAutocompletePredictions"), zzdvVar);
        return (FindAutocompletePredictionsResponse) task.getResult();
    }

    public final /* synthetic */ FindAutocompletePredictionsResponse zzw(FindAutocompletePredictionsRequest findAutocompletePredictionsRequest, int i14, zzdv zzdvVar, Task task) {
        this.zzd.zzk(findAutocompletePredictionsRequest, 3, i14);
        zzH(zzdt.zza("FindAutocompletePredictionsOnePlatform"), zzdvVar);
        return (FindAutocompletePredictionsResponse) task.getResult();
    }

    public final /* synthetic */ FetchPhotoResponse zzx(FetchPhotoRequest fetchPhotoRequest, int i14, zzdv zzdvVar, Task task) {
        this.zzd.zzc(fetchPhotoRequest, i14);
        zzH(zzdt.zza("FetchPhoto"), zzdvVar);
        return (FetchPhotoResponse) task.getResult();
    }

    public final /* synthetic */ FetchResolvedPhotoUriResponse zzy(FetchResolvedPhotoUriRequest fetchResolvedPhotoUriRequest, int i14, zzdv zzdvVar, Task task) {
        this.zzd.zzg(fetchResolvedPhotoUriRequest, i14);
        zzH(zzdt.zza("GetPhotoMedia"), zzdvVar);
        return (FetchResolvedPhotoUriResponse) task.getResult();
    }

    public final /* synthetic */ FetchPlaceResponse zzz(FetchPlaceRequest fetchPlaceRequest, int i14, zzdv zzdvVar, Task task) {
        this.zzd.zzm(fetchPlaceRequest, 2, i14);
        zzH(zzdt.zza("FetchPlace"), zzdvVar);
        return (FetchPlaceResponse) task.getResult();
    }
}
