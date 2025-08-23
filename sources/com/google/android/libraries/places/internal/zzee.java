package com.google.android.libraries.places.internal;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.api.model.EVConnectorType;
import com.google.android.libraries.places.api.model.EVSearchOptions;
import com.google.android.libraries.places.api.model.RouteModifiers;
import com.google.android.libraries.places.api.model.RoutingParameters;
import com.google.android.libraries.places.api.model.RoutingSummary;
import com.google.android.libraries.places.api.model.TypeFilter;
import com.google.android.libraries.places.api.net.FetchPhotoRequest;
import com.google.android.libraries.places.api.net.FetchPlaceRequest;
import com.google.android.libraries.places.api.net.FetchResolvedPhotoUriRequest;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsResponse;
import com.google.android.libraries.places.api.net.FindCurrentPlaceRequest;
import com.google.android.libraries.places.api.net.FindCurrentPlaceResponse;
import com.google.android.libraries.places.api.net.SearchByTextRequest;
import com.google.android.libraries.places.api.net.SearchByTextResponse;
import com.google.android.libraries.places.api.net.SearchNearbyRequest;
import com.google.android.libraries.places.api.net.SearchNearbyResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzee implements zzkf {
    private final zzks zza;
    private final zzkn zzb;
    private final zzkg zzc;

    public zzee(zzks zzksVar, zzkn zzknVar, zzkg zzkgVar) {
        this.zza = zzksVar;
        this.zzb = zzknVar;
        this.zzc = zzkgVar;
    }

    public static final int zzp(Task task) {
        if (task.isSuccessful()) {
            return 2;
        }
        Exception exc = (Exception) C52609q.m165296q(task.getException());
        int statusCode = (exc instanceof ApiException ? (ApiException) exc : new ApiException(new Status(13, exc.getMessage()))).getStatusCode();
        if (statusCode != 7) {
            return statusCode != 15 ? 1 : 3;
        }
        return 4;
    }

    private final zzaek zzq() {
        Locale localeZzg = this.zzc.zzg();
        Locale locale = Locale.getDefault();
        zzaek zzaekVarZza = zzaem.zza();
        zzaekVarZza.zza(localeZzg.toString());
        if (!localeZzg.equals(locale)) {
            zzaekVarZza.zzb(locale.toString());
        }
        return zzaekVarZza;
    }

    private final void zzr(zzadc zzadcVar) {
        this.zza.zza(zzkt.zza(zzadcVar));
    }

    private final void zzs(zzabt zzabtVar, int i14) {
        zzu(zzabtVar, 2, i14, com.google.android.libraries.places.api.auth.zzb.zza);
    }

    private static final zzafl zzt(RoutingParameters routingParameters) {
        zzafk zzafkVarZza = zzafl.zza();
        RoutingParameters.TravelMode travelMode = routingParameters.getTravelMode();
        int i14 = 4;
        if (travelMode != null) {
            EVConnectorType eVConnectorType = EVConnectorType.EV_CONNECTOR_TYPE_UNSPECIFIED;
            RoutingParameters.RoutingPreference routingPreference = RoutingParameters.RoutingPreference.ROUTING_PREFERENCE_UNSPECIFIED;
            int iOrdinal = travelMode.ordinal();
            zzafkVarZza.zzb(iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? 1 : 5 : 4 : 3 : 2);
        }
        RouteModifiers routeModifiers = routingParameters.getRouteModifiers();
        if (routeModifiers != null) {
            zzafi zzafiVarZza = zzafj.zza();
            zzafiVarZza.zza(routeModifiers.isTollAvoided());
            zzafiVarZza.zzb(routeModifiers.isHighwayAvoided());
            zzafiVarZza.zzc(routeModifiers.isFerryAvoided());
            zzafiVarZza.zzd(routeModifiers.isIndoorAvoided());
            zzafkVarZza.zza((zzafj) zzafiVarZza.zzx());
        }
        RoutingParameters.RoutingPreference routingPreference2 = routingParameters.getRoutingPreference();
        if (routingPreference2 != null) {
            EVConnectorType eVConnectorType2 = EVConnectorType.EV_CONNECTOR_TYPE_UNSPECIFIED;
            RoutingParameters.TravelMode travelMode2 = RoutingParameters.TravelMode.TRAVEL_MODE_UNSPECIFIED;
            int iOrdinal2 = routingPreference2.ordinal();
            if (iOrdinal2 == 1) {
                i14 = 2;
            } else if (iOrdinal2 == 2) {
                i14 = 3;
            } else if (iOrdinal2 != 3) {
                i14 = 1;
            }
            zzafkVarZza.zzc(i14);
        }
        return (zzafl) zzafkVarZza.zzx();
    }

    private final void zzu(zzabt zzabtVar, int i14, int i15, com.google.android.libraries.places.api.auth.zzb zzbVar) {
        zzacv zzacvVarZzb = zzkt.zzb(this.zzb, i14, i15, zzbVar);
        zzacvVarZzb.zzm(16);
        zzacvVarZzb.zzf(zzabtVar);
        zzacvVarZzb.zzj(this.zzc.zzf());
        zzr((zzadc) zzacvVarZzb.zzx());
    }

    @Override // com.google.android.libraries.places.internal.zzkf
    public final void zza(FindCurrentPlaceRequest findCurrentPlaceRequest, Task task, long j14, long j15, int i14) {
        int i15 = true == task.isSuccessful() ? 2 : 1;
        zzadn zzadnVarZza = zzadp.zza();
        zzaef zzaefVarZza = zzaeg.zza();
        zzaefVarZza.zza(zzjq.zza(findCurrentPlaceRequest.getPlaceFields()));
        zzadnVarZza.zzb((zzaeg) zzaefVarZza.zzx());
        zzadnVarZza.zza((int) (j15 - j14));
        zzadnVarZza.zzc(i15);
        zzadp zzadpVar = (zzadp) zzadnVarZza.zzx();
        zzacv zzacvVarZzb = zzkt.zzb(this.zzb, 2, i14, com.google.android.libraries.places.api.auth.zzb.zza);
        zzacvVarZzb.zzm(6);
        zzacvVarZzb.zzd(zzadpVar);
        zzacvVarZzb.zzj(this.zzc.zzf());
        zzr((zzadc) zzacvVarZzb.zzx());
    }

    @Override // com.google.android.libraries.places.internal.zzkf
    public final void zzb(Task task, long j14, long j15, int i14) {
        int size = task.isSuccessful() ? ((FindCurrentPlaceResponse) task.getResult()).getPlaceLikelihoods().size() : 0;
        zzaav zzaavVarZza = zzaaw.zza();
        zzaavVarZza.zza(size);
        zzaaw zzaawVar = (zzaaw) zzaavVarZza.zzx();
        zzabo zzaboVarZza = zzabt.zza();
        zzaboVarZza.zzf(4);
        zzaboVarZza.zzc(zzaawVar);
        zzaboVarZza.zzg(zzp(task));
        zzaboVarZza.zza((int) (j15 - j14));
        zzs((zzabt) zzaboVarZza.zzx(), i14);
    }

    @Override // com.google.android.libraries.places.internal.zzkf
    public final void zzc(FetchPhotoRequest fetchPhotoRequest, int i14) {
        zzaec zzaecVarZza = zzaee.zza();
        zzaecVarZza.zza(2);
        zzaee zzaeeVar = (zzaee) zzaecVarZza.zzx();
        zzacv zzacvVarZzb = zzkt.zzb(this.zzb, 2, i14, com.google.android.libraries.places.api.auth.zzb.zza);
        zzacvVarZzb.zzm(5);
        zzacvVarZzb.zzc(zzaeeVar);
        zzacvVarZzb.zzj(this.zzc.zzf());
        zzr((zzadc) zzacvVarZzb.zzx());
    }

    @Override // com.google.android.libraries.places.internal.zzkf
    public final void zzd(Task task, long j14, long j15, int i14) {
        zzabo zzaboVarZza = zzabt.zza();
        zzaboVarZza.zzf(15);
        zzaboVarZza.zzg(zzp(task));
        zzaboVarZza.zza((int) (j15 - j14));
        zzs((zzabt) zzaboVarZza.zzx(), i14);
    }

    @Override // com.google.android.libraries.places.internal.zzkf
    public final void zze(SearchByTextRequest searchByTextRequest, int i14) {
        zzaau zzaauVar;
        zzaet zzaetVarZza = zzaex.zza();
        zzaetVarZza.zzb(searchByTextRequest.isOpenNow());
        zzaef zzaefVarZza = zzaeg.zza();
        zzaefVarZza.zza(zzhp.zza(searchByTextRequest.getPlaceFields()));
        zzaetVarZza.zzg((zzaeg) zzaefVarZza.zzx());
        SearchByTextRequest.RankPreference rankPreference = searchByTextRequest.getRankPreference();
        zzaetVarZza.zzk(rankPreference == null ? 1 : true != rankPreference.equals(SearchByTextRequest.RankPreference.DISTANCE) ? 3 : 2);
        zzaetVarZza.zzf(searchByTextRequest.isStrictTypeFiltering());
        zzaetVarZza.zzj(searchByTextRequest.isRoutingSummariesIncluded());
        String includedType = searchByTextRequest.getIncludedType();
        if (includedType != null) {
            zzaetVarZza.zza(includedType);
        }
        Double minRating = searchByTextRequest.getMinRating();
        if (minRating != null) {
            zzaetVarZza.zzc(minRating.doubleValue());
        }
        Integer maxResultCount = searchByTextRequest.getMaxResultCount();
        if (maxResultCount != null) {
            zzaetVarZza.zzd(maxResultCount.intValue());
        }
        EVSearchOptions evSearchOptions = searchByTextRequest.getEvSearchOptions();
        if (evSearchOptions != null) {
            zzaeu zzaeuVarZza = zzaev.zza();
            Double minimumChargingRateKw = evSearchOptions.getMinimumChargingRateKw();
            if (minimumChargingRateKw != null) {
                zzaeuVarZza.zza(minimumChargingRateKw.doubleValue());
            }
            List<EVConnectorType> connectorTypes = evSearchOptions.getConnectorTypes();
            if (connectorTypes != null) {
                ArrayList arrayList = new ArrayList();
                for (EVConnectorType eVConnectorType : connectorTypes) {
                    EVConnectorType eVConnectorType2 = EVConnectorType.EV_CONNECTOR_TYPE_UNSPECIFIED;
                    RoutingParameters.TravelMode travelMode = RoutingParameters.TravelMode.TRAVEL_MODE_UNSPECIFIED;
                    RoutingParameters.RoutingPreference routingPreference = RoutingParameters.RoutingPreference.ROUTING_PREFERENCE_UNSPECIFIED;
                    int iOrdinal = eVConnectorType.ordinal();
                    if (iOrdinal != 0) {
                        switch (iOrdinal) {
                            case 2:
                                zzaauVar = zzaau.EV_CONNECTOR_TYPE_J1772;
                                break;
                            case 3:
                                zzaauVar = zzaau.EV_CONNECTOR_TYPE_TYPE_2;
                                break;
                            case 4:
                                zzaauVar = zzaau.EV_CONNECTOR_TYPE_CHADEMO;
                                break;
                            case 5:
                                zzaauVar = zzaau.EV_CONNECTOR_TYPE_CCS_COMBO_1;
                                break;
                            case 6:
                                zzaauVar = zzaau.EV_CONNECTOR_TYPE_CCS_COMBO_2;
                                break;
                            case 7:
                                zzaauVar = zzaau.EV_CONNECTOR_TYPE_TESLA;
                                break;
                            case 8:
                                zzaauVar = zzaau.EV_CONNECTOR_TYPE_UNSPECIFIED_GB_T;
                                break;
                            case 9:
                                zzaauVar = zzaau.EV_CONNECTOR_TYPE_UNSPECIFIED_WALL_OUTLET;
                                break;
                            default:
                                zzaauVar = zzaau.EV_CONNECTOR_TYPE_OTHER;
                                break;
                        }
                    } else {
                        zzaauVar = zzaau.EV_CONNECTOR_TYPE_UNSPECIFIED;
                    }
                    arrayList.add(zzaauVar);
                }
                zzaeuVarZza.zzb(arrayList);
            }
            zzaetVarZza.zzh((zzaev) zzaeuVarZza.zzx());
        }
        RoutingParameters routingParameters = searchByTextRequest.getRoutingParameters();
        if (routingParameters != null) {
            zzaetVarZza.zzi(zzt(routingParameters));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Integer num : searchByTextRequest.getPriceLevels()) {
            if (num != null) {
                arrayList2.add(num);
            }
        }
        zzaetVarZza.zze(arrayList2);
        zzaek zzaekVarZzq = zzq();
        zzaekVarZzq.zzh(2);
        zzaekVarZzq.zze((zzaex) zzaetVarZza.zzx());
        zzaem zzaemVar = (zzaem) zzaekVarZzq.zzx();
        zzacv zzacvVarZzb = zzkt.zzb(this.zzb, 3, i14, com.google.android.libraries.places.api.auth.zzb.zza);
        zzacvVarZzb.zzm(1);
        zzacvVarZzb.zzb(zzaemVar);
        zzacvVarZzb.zzj(this.zzc.zzf());
        zzr((zzadc) zzacvVarZzb.zzx());
    }

    @Override // com.google.android.libraries.places.internal.zzkf
    public final void zzf(SearchByTextRequest searchByTextRequest, Task task, long j14, long j15, int i14, com.google.android.libraries.places.api.auth.zzb zzbVar) {
        List<RoutingSummary> routingSummaries;
        int size = task.isSuccessful() ? ((SearchByTextResponse) task.getResult()).getPlaces().size() : 0;
        int size2 = (searchByTextRequest.isRoutingSummariesIncluded() && task.isSuccessful() && (routingSummaries = ((SearchByTextResponse) task.getResult()).getRoutingSummaries()) != null) ? routingSummaries.size() : 0;
        Integer maxResultCount = searchByTextRequest.getMaxResultCount();
        zzafx zzafxVarZza = zzafy.zza();
        zzafxVarZza.zza(maxResultCount != null ? maxResultCount.intValue() : 0);
        zzafxVarZza.zzb(size);
        zzafxVarZza.zzc(size2);
        zzafy zzafyVar = (zzafy) zzafxVarZza.zzx();
        zzabo zzaboVarZza = zzabt.zza();
        zzaboVarZza.zzf(10);
        zzaboVarZza.zze(zzafyVar);
        zzaboVarZza.zzg(zzp(task));
        zzaboVarZza.zza((int) (j15 - j14));
        zzu((zzabt) zzaboVarZza.zzx(), 3, i14, zzbVar);
    }

    @Override // com.google.android.libraries.places.internal.zzkf
    public final void zzg(FetchResolvedPhotoUriRequest fetchResolvedPhotoUriRequest, int i14) {
        zzaec zzaecVarZza = zzaee.zza();
        zzaecVarZza.zza(2);
        zzaee zzaeeVar = (zzaee) zzaecVarZza.zzx();
        zzacv zzacvVarZzb = zzkt.zzb(this.zzb, 3, i14, com.google.android.libraries.places.api.auth.zzb.zza);
        zzacvVarZzb.zzm(5);
        zzacvVarZzb.zzc(zzaeeVar);
        zzacvVarZzb.zzj(this.zzc.zzf());
        zzr((zzadc) zzacvVarZzb.zzx());
    }

    @Override // com.google.android.libraries.places.internal.zzkf
    public final void zzh(Task task, long j14, long j15, int i14, com.google.android.libraries.places.api.auth.zzb zzbVar) {
        zzabo zzaboVarZza = zzabt.zza();
        zzaboVarZza.zzf(15);
        zzaboVarZza.zzg(zzp(task));
        zzaboVarZza.zza((int) (j15 - j14));
        zzu((zzabt) zzaboVarZza.zzx(), 3, i14, zzbVar);
    }

    @Override // com.google.android.libraries.places.internal.zzkf
    public final void zzi(SearchNearbyRequest searchNearbyRequest, int i14) {
        zzaey zzaeyVarZza = zzafa.zza();
        zzaef zzaefVarZza = zzaeg.zza();
        zzaefVarZza.zza(zzhp.zza(searchNearbyRequest.getPlaceFields()));
        zzaeyVarZza.zzf((zzaeg) zzaefVarZza.zzx());
        SearchNearbyRequest.RankPreference rankPreference = searchNearbyRequest.getRankPreference();
        zzaeyVarZza.zzi(rankPreference == null ? 1 : true != rankPreference.equals(SearchNearbyRequest.RankPreference.DISTANCE) ? 3 : 2);
        zzaeyVarZza.zzh(searchNearbyRequest.isRoutingSummariesIncluded());
        List<String> includedTypes = searchNearbyRequest.getIncludedTypes();
        if (includedTypes != null) {
            zzaeyVarZza.zza(includedTypes);
        }
        List<String> excludedTypes = searchNearbyRequest.getExcludedTypes();
        if (excludedTypes != null) {
            zzaeyVarZza.zzb(excludedTypes);
        }
        List<String> includedPrimaryTypes = searchNearbyRequest.getIncludedPrimaryTypes();
        if (includedPrimaryTypes != null) {
            zzaeyVarZza.zzc(includedPrimaryTypes);
        }
        List<String> excludedPrimaryTypes = searchNearbyRequest.getExcludedPrimaryTypes();
        if (excludedPrimaryTypes != null) {
            zzaeyVarZza.zzd(excludedPrimaryTypes);
        }
        Integer maxResultCount = searchNearbyRequest.getMaxResultCount();
        if (maxResultCount != null) {
            zzaeyVarZza.zze(maxResultCount.intValue());
        }
        RoutingParameters routingParameters = searchNearbyRequest.getRoutingParameters();
        if (routingParameters != null) {
            zzaeyVarZza.zzg(zzt(routingParameters));
        }
        zzaek zzaekVarZzq = zzq();
        zzaekVarZzq.zzh(2);
        zzaekVarZzq.zzf((zzafa) zzaeyVarZza.zzx());
        zzaem zzaemVar = (zzaem) zzaekVarZzq.zzx();
        zzacv zzacvVarZzb = zzkt.zzb(this.zzb, 3, i14, com.google.android.libraries.places.api.auth.zzb.zza);
        zzacvVarZzb.zzm(1);
        zzacvVarZzb.zzb(zzaemVar);
        zzacvVarZzb.zzj(this.zzc.zzf());
        zzr((zzadc) zzacvVarZzb.zzx());
    }

    @Override // com.google.android.libraries.places.internal.zzkf
    public final void zzj(SearchNearbyRequest searchNearbyRequest, Task task, long j14, long j15, int i14, com.google.android.libraries.places.api.auth.zzb zzbVar) {
        List<RoutingSummary> routingSummaries;
        int size = task.isSuccessful() ? ((SearchNearbyResponse) task.getResult()).getPlaces().size() : 0;
        int size2 = (searchNearbyRequest.isRoutingSummariesIncluded() && task.isSuccessful() && (routingSummaries = ((SearchNearbyResponse) task.getResult()).getRoutingSummaries()) != null) ? routingSummaries.size() : 0;
        Integer maxResultCount = searchNearbyRequest.getMaxResultCount();
        zzafx zzafxVarZza = zzafy.zza();
        zzafxVarZza.zza(maxResultCount != null ? maxResultCount.intValue() : 0);
        zzafxVarZza.zzb(size);
        zzafxVarZza.zzc(size2);
        zzafy zzafyVar = (zzafy) zzafxVarZza.zzx();
        zzabo zzaboVarZza = zzabt.zza();
        zzaboVarZza.zzf(10);
        zzaboVarZza.zze(zzafyVar);
        zzaboVarZza.zzg(zzp(task));
        zzaboVarZza.zza((int) (j15 - j14));
        zzu((zzabt) zzaboVarZza.zzx(), 3, i14, zzbVar);
    }

    @Override // com.google.android.libraries.places.internal.zzkf
    public final void zzk(FindAutocompletePredictionsRequest findAutocompletePredictionsRequest, int i14, int i15) {
        zzabx zzabxVarZza = zzaby.zza();
        List<String> typesFilter = findAutocompletePredictionsRequest.getTypesFilter();
        TypeFilter typeFilter = findAutocompletePredictionsRequest.getTypeFilter();
        Integer inputOffset = findAutocompletePredictionsRequest.getInputOffset();
        if (!typesFilter.isEmpty()) {
            Iterator<String> it = typesFilter.iterator();
            while (it.hasNext()) {
                zzabxVarZza.zza(it.next());
            }
        } else if (typeFilter != null) {
            zzabxVarZza.zza(zzjr.zza(typeFilter));
        }
        if (inputOffset != null) {
            zzabxVarZza.zzb(inputOffset.intValue());
        }
        zzaby zzabyVar = (zzaby) zzabxVarZza.zzx();
        zzacj zzacjVarZza = zzack.zza();
        if (zzabyVar != null) {
            zzacjVarZza.zza(zzabyVar);
        }
        zzack zzackVar = (zzack) zzacjVarZza.zzx();
        zzaek zzaekVarZzq = zzq();
        zzaekVarZzq.zzh(6);
        zzaekVarZzq.zzd(zzackVar);
        zzaem zzaemVar = (zzaem) zzaekVarZzq.zzx();
        zzacv zzacvVarZzb = zzkt.zzb(this.zzb, i14, i15, com.google.android.libraries.places.api.auth.zzb.zza);
        zzacvVarZzb.zzm(1);
        zzacvVarZzb.zzb(zzaemVar);
        zzacvVarZzb.zzj(this.zzc.zzf());
        AutocompleteSessionToken sessionToken = findAutocompletePredictionsRequest.getSessionToken();
        if (sessionToken != null) {
            zzacvVarZzb.zzh(sessionToken.toString());
        }
        zzr((zzadc) zzacvVarZzb.zzx());
    }

    @Override // com.google.android.libraries.places.internal.zzkf
    public final void zzl(Task task, long j14, long j15, int i14, int i15, com.google.android.libraries.places.api.auth.zzb zzbVar) {
        int size = task.isSuccessful() ? ((FindAutocompletePredictionsResponse) task.getResult()).getAutocompletePredictions().size() : 0;
        zzabb zzabbVarZza = zzabc.zza();
        zzabbVarZza.zza(size);
        zzabc zzabcVar = (zzabc) zzabbVarZza.zzx();
        zzabo zzaboVarZza = zzabt.zza();
        zzaboVarZza.zzf(6);
        zzaboVarZza.zzd(zzabcVar);
        zzaboVarZza.zzg(zzp(task));
        zzaboVarZza.zza((int) (j15 - j14));
        zzu((zzabt) zzaboVarZza.zzx(), i14, i15, zzbVar);
    }

    @Override // com.google.android.libraries.places.internal.zzkf
    public final void zzm(FetchPlaceRequest fetchPlaceRequest, int i14, int i15) {
        zzadh zzadhVarZza = zzadi.zza();
        zzadhVarZza.zza(1);
        zzaef zzaefVarZza = zzaeg.zza();
        zzaefVarZza.zza(zzjq.zza(fetchPlaceRequest.getPlaceFields()));
        zzadhVarZza.zzb((zzaeg) zzaefVarZza.zzx());
        zzadi zzadiVar = (zzadi) zzadhVarZza.zzx();
        zzaek zzaekVarZzq = zzq();
        zzaekVarZzq.zzh(5);
        zzaekVarZzq.zzc(zzadiVar);
        zzaem zzaemVar = (zzaem) zzaekVarZzq.zzx();
        zzacv zzacvVarZzb = zzkt.zzb(this.zzb, i14, i15, com.google.android.libraries.places.api.auth.zzb.zza);
        zzacvVarZzb.zzm(1);
        zzacvVarZzb.zzb(zzaemVar);
        zzacvVarZzb.zzj(this.zzc.zzf());
        AutocompleteSessionToken sessionToken = fetchPlaceRequest.getSessionToken();
        if (sessionToken != null) {
            zzacvVarZzb.zzh(sessionToken.toString());
        }
        zzr((zzadc) zzacvVarZzb.zzx());
    }

    @Override // com.google.android.libraries.places.internal.zzkf
    public final void zzn(Task task, long j14, long j15, int i14, int i15, com.google.android.libraries.places.api.auth.zzb zzbVar) {
        boolean zIsSuccessful = task.isSuccessful();
        zzabg zzabgVarZza = zzabh.zza();
        zzabgVarZza.zza(1);
        zzabgVarZza.zzb(zIsSuccessful ? 1 : 0);
        zzabh zzabhVar = (zzabh) zzabgVarZza.zzx();
        zzabo zzaboVarZza = zzabt.zza();
        zzaboVarZza.zzf(8);
        zzaboVarZza.zzb(zzabhVar);
        zzaboVarZza.zzg(zzp(task));
        zzaboVarZza.zza((int) (j15 - j14));
        zzu((zzabt) zzaboVarZza.zzx(), i14, i15, zzbVar);
    }

    @Override // com.google.android.libraries.places.internal.zzkf
    public final void zzo(FetchPlaceRequest fetchPlaceRequest, int i14, int i15) {
        zzadh zzadhVarZza = zzadi.zza();
        zzadhVarZza.zza(1);
        zzaef zzaefVarZza = zzaeg.zza();
        zzaefVarZza.zza(zzjq.zza(fetchPlaceRequest.getPlaceFields()));
        zzadhVarZza.zzb((zzaeg) zzaefVarZza.zzx());
        zzadi zzadiVar = (zzadi) zzadhVarZza.zzx();
        zzaek zzaekVarZzq = zzq();
        zzaekVarZzq.zzh(5);
        zzaekVarZzq.zzg(zzadiVar);
        zzaem zzaemVar = (zzaem) zzaekVarZzq.zzx();
        zzacv zzacvVarZzb = zzkt.zzb(this.zzb, i14, i15, com.google.android.libraries.places.api.auth.zzb.zza);
        zzacvVarZzb.zzm(1);
        zzacvVarZzb.zzb(zzaemVar);
        zzacvVarZzb.zzj(this.zzc.zzf());
        zzr((zzadc) zzacvVarZzb.zzx());
    }
}
