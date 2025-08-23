package com.google.android.libraries.places.internal;

import android.text.TextUtils;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnTokenCanceledListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.libraries.places.api.auth.PlacesAppCheckTokenProvider;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.api.model.CircularBounds;
import com.google.android.libraries.places.api.model.EVConnectorType;
import com.google.android.libraries.places.api.model.EVSearchOptions;
import com.google.android.libraries.places.api.model.EncodedPolyline;
import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.model.RectangularBounds;
import com.google.android.libraries.places.api.model.RoutingParameters;
import com.google.android.libraries.places.api.model.SearchAlongRouteParameters;
import com.google.android.libraries.places.api.net.FetchPlaceRequest;
import com.google.android.libraries.places.api.net.FetchPlaceResponse;
import com.google.android.libraries.places.api.net.FetchResolvedPhotoUriRequest;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsResponse;
import com.google.android.libraries.places.api.net.PlacesStatusCodes;
import com.google.android.libraries.places.api.net.SearchByTextRequest;
import com.google.android.libraries.places.api.net.SearchByTextResponse;
import com.google.android.libraries.places.api.net.SearchNearbyRequest;
import com.google.android.libraries.places.api.net.SearchNearbyResponse;
import com.google.common.util.concurrent.C19202j;
import com.google.common.util.concurrent.C19208p;
import com.google.common.util.concurrent.C19212t;
import com.google.common.util.concurrent.InterfaceC19197e;
import com.google.common.util.concurrent.InterfaceFutureC19207o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import mm3.C52609q;
import nm3.AbstractC55507l0;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzgm {
    private final zzamj zza;
    private final zzawg zzb;
    private final zzhi zzc;
    private final zzkf zzd;
    private final zzdj zze;
    private final zzhy zzf;
    private final zzia zzg;
    private final zzic zzh;
    private final zzhj zzi;
    private final zzkg zzj;

    public zzgm(zzkg zzkgVar, zzawg zzawgVar, zzkf zzkfVar, zzdj zzdjVar, zzia zziaVar, zzhy zzhyVar, zzgi zzgiVar, zzgf zzgfVar, zzfy zzfyVar, zzhj zzhjVar, zzhv zzhvVar, zzic zzicVar, zzhi zzhiVar) {
        this.zzj = zzkgVar;
        this.zzb = zzawgVar;
        this.zza = zzamk.zzf(zzawgVar);
        this.zzc = zzhiVar;
        this.zzd = zzkfVar;
        this.zze = zzdjVar;
        this.zzg = zziaVar;
        this.zzf = zzhyVar;
        this.zzi = zzhjVar;
        this.zzh = zzicVar;
    }

    private final InterfaceFutureC19207o zzu() {
        PlacesAppCheckTokenProvider placesAppCheckTokenProviderZzi = this.zzj.zzi();
        if (placesAppCheckTokenProviderZzi == null) {
            return C19202j.m52273d(com.google.android.libraries.places.api.auth.zzb.zza);
        }
        C19212t c19212tM52284a = C19212t.m52284a();
        C19202j.m52270a(placesAppCheckTokenProviderZzi.fetchAppCheckToken(), new zzgl(this, c19212tM52284a), C19208p.m52277a());
        return c19212tM52284a;
    }

    public final void zza() {
        this.zzb.zzd();
    }

    public final /* synthetic */ InterfaceFutureC19207o zzb(String str, SearchByTextRequest searchByTextRequest, com.google.android.libraries.places.api.auth.zzb zzbVar) {
        zzakk zzakkVar;
        int i14 = 2;
        zzamj zzamjVar = (zzamj) this.zza.zze(zzbnz.zza(this.zzc.zza(str, this.zzj.zzf())), zzds.zza(zzbVar.zzb()));
        Locale localeZzg = this.zzj.zzg();
        zzank zzankVarZza = zzant.zza();
        String includedType = searchByTextRequest.getIncludedType();
        if (includedType != null) {
            zzankVarZza.zzd(includedType);
        }
        LocationBias locationBias = searchByTextRequest.getLocationBias();
        if (locationBias != null) {
            boolean z14 = locationBias instanceof RectangularBounds;
            C52609q.m165284e(z14 || (locationBias instanceof CircularBounds), "LocationBias must be of type RectangularBounds or CircularBounds.");
            zzann zzannVarZza = zzano.zza();
            if (z14) {
                zzannVarZza.zza(zzga.zzc((RectangularBounds) locationBias));
            } else {
                zzannVarZza.zzb(zzga.zzb((CircularBounds) locationBias));
            }
            zzankVarZza.zzj((zzano) zzannVarZza.zzx());
        }
        LocationRestriction locationRestriction = searchByTextRequest.getLocationRestriction();
        if (locationRestriction != null) {
            C52609q.m165284e(locationRestriction instanceof RectangularBounds, "LocationRestriction must be of type RectangularBounds.");
            zzanp zzanpVarZza = zzanq.zza();
            zzanpVarZza.zza(zzga.zzc((RectangularBounds) locationRestriction));
            zzankVarZza.zzk((zzanq) zzanpVarZza.zzx());
        }
        Integer maxResultCount = searchByTextRequest.getMaxResultCount();
        if (maxResultCount != null) {
            zzankVarZza.zzg(maxResultCount.intValue());
        }
        Double minRating = searchByTextRequest.getMinRating();
        if (minRating != null) {
            zzankVarZza.zzf(minRating.doubleValue());
        }
        zzankVarZza.zze(searchByTextRequest.isOpenNow());
        List<Integer> priceLevels = searchByTextRequest.getPriceLevels();
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = priceLevels.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (iIntValue == 0) {
                arrayList.add(zzamn.PRICE_LEVEL_FREE);
            } else if (iIntValue == 1) {
                arrayList.add(zzamn.PRICE_LEVEL_INEXPENSIVE);
            } else if (iIntValue == 2) {
                arrayList.add(zzamn.PRICE_LEVEL_MODERATE);
            } else if (iIntValue == 3) {
                arrayList.add(zzamn.PRICE_LEVEL_EXPENSIVE);
            } else if (iIntValue == 4) {
                arrayList.add(zzamn.PRICE_LEVEL_VERY_EXPENSIVE);
            }
        }
        zzankVarZza.zzh(arrayList);
        SearchByTextRequest.RankPreference rankPreference = searchByTextRequest.getRankPreference();
        if (rankPreference != null) {
            EVConnectorType eVConnectorType = EVConnectorType.EV_CONNECTOR_TYPE_UNSPECIFIED;
            i14 = rankPreference.ordinal() != 0 ? 4 : 3;
        }
        zzankVarZza.zzo(i14);
        String regionCode = searchByTextRequest.getRegionCode();
        if (regionCode != null) {
            zzankVarZza.zzc(regionCode);
        }
        zzankVarZza.zzi(searchByTextRequest.isStrictTypeFiltering());
        zzankVarZza.zza(searchByTextRequest.getTextQuery());
        zzankVarZza.zzb(localeZzg.toLanguageTag());
        EVSearchOptions evSearchOptions = searchByTextRequest.getEvSearchOptions();
        if (evSearchOptions != null) {
            zzanl zzanlVarZza = zzanm.zza();
            Double minimumChargingRateKw = evSearchOptions.getMinimumChargingRateKw();
            if (minimumChargingRateKw != null) {
                zzanlVarZza.zza(minimumChargingRateKw.doubleValue());
            }
            List<EVConnectorType> connectorTypes = evSearchOptions.getConnectorTypes();
            if (connectorTypes != null) {
                ArrayList arrayList2 = new ArrayList();
                for (EVConnectorType eVConnectorType2 : connectorTypes) {
                    EVConnectorType eVConnectorType3 = EVConnectorType.EV_CONNECTOR_TYPE_UNSPECIFIED;
                    SearchByTextRequest.RankPreference rankPreference2 = SearchByTextRequest.RankPreference.DISTANCE;
                    switch (eVConnectorType2.ordinal()) {
                        case 1:
                            zzakkVar = zzakk.EV_CONNECTOR_TYPE_OTHER;
                            break;
                        case 2:
                            zzakkVar = zzakk.EV_CONNECTOR_TYPE_J1772;
                            break;
                        case 3:
                            zzakkVar = zzakk.EV_CONNECTOR_TYPE_TYPE_2;
                            break;
                        case 4:
                            zzakkVar = zzakk.EV_CONNECTOR_TYPE_CHADEMO;
                            break;
                        case 5:
                            zzakkVar = zzakk.EV_CONNECTOR_TYPE_CCS_COMBO_1;
                            break;
                        case 6:
                            zzakkVar = zzakk.EV_CONNECTOR_TYPE_CCS_COMBO_2;
                            break;
                        case 7:
                            zzakkVar = zzakk.EV_CONNECTOR_TYPE_TESLA;
                            break;
                        case 8:
                            zzakkVar = zzakk.EV_CONNECTOR_TYPE_UNSPECIFIED_GB_T;
                            break;
                        case 9:
                            zzakkVar = zzakk.EV_CONNECTOR_TYPE_UNSPECIFIED_WALL_OUTLET;
                            break;
                        default:
                            zzakkVar = zzakk.EV_CONNECTOR_TYPE_UNSPECIFIED;
                            break;
                    }
                    arrayList2.add(zzakkVar);
                }
                zzanlVarZza.zzb(arrayList2);
            }
            zzankVarZza.zzl((zzanm) zzanlVarZza.zzx());
        }
        SearchAlongRouteParameters searchAlongRouteParameters = searchByTextRequest.getSearchAlongRouteParameters();
        if (searchAlongRouteParameters != null) {
            zzanr zzanrVarZza = zzans.zza();
            EncodedPolyline encodedPolyline = (EncodedPolyline) searchAlongRouteParameters.getPolyline();
            zzaml zzamlVarZza = zzamm.zza();
            zzamlVarZza.zza(encodedPolyline.getEncodedPolyline());
            zzanrVarZza.zza((zzamm) zzamlVarZza.zzx());
            zzankVarZza.zzn((zzans) zzanrVarZza.zzx());
        }
        RoutingParameters routingParameters = searchByTextRequest.getRoutingParameters();
        if (routingParameters != null) {
            zzankVarZza.zzm(zzht.zza(routingParameters));
        }
        return zzbnw.zza(zzamjVar.zzc().zza(zzamk.zzb(), zzamjVar.zzd()), (zzant) zzankVarZza.zzx());
    }

    public final /* synthetic */ Task zzc(SearchByTextRequest searchByTextRequest, zzanv zzanvVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        List listZza = zzanvVar.zza();
        List listZzc = zzanvVar.zzc();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = listZza.iterator();
        while (it.hasNext()) {
            arrayList.add(this.zzi.zza((zzamh) it.next()));
        }
        Iterator it4 = listZzc.iterator();
        while (it4.hasNext()) {
            arrayList2.add(zzhv.zza((zzanb) it4.next()));
        }
        SearchByTextResponse.Builder builder = SearchByTextResponse.builder(arrayList);
        if (true != searchByTextRequest.isRoutingSummariesIncluded()) {
            arrayList2 = null;
        }
        builder.setRoutingSummaries(arrayList2);
        taskCompletionSource.setResult(builder.build());
        return taskCompletionSource.getTask();
    }

    public final /* synthetic */ InterfaceFutureC19207o zzd(FindAutocompletePredictionsRequest findAutocompletePredictionsRequest, com.google.android.libraries.places.api.auth.zzb zzbVar) {
        zzamj zzamjVar = (zzamj) this.zza.zze(zzbnz.zza(this.zzc.zza("", this.zzj.zzf())), zzds.zza(zzbVar.zzb()));
        Locale localeZzg = this.zzj.zzg();
        zzais zzaisVarZza = zzaix.zza();
        zzaisVarZza.zza((String) C52609q.m165296q(findAutocompletePredictionsRequest.getQuery()));
        zzaisVarZza.zzf(localeZzg.toLanguageTag());
        Integer inputOffset = findAutocompletePredictionsRequest.getInputOffset();
        if (inputOffset != null) {
            zzaisVarZza.zzi(inputOffset.intValue());
        }
        String regionCode = findAutocompletePredictionsRequest.getRegionCode();
        if (regionCode != null) {
            zzaisVarZza.zzg(regionCode);
        }
        LocationBias locationBias = findAutocompletePredictionsRequest.getLocationBias();
        if (locationBias != null) {
            boolean z14 = locationBias instanceof CircularBounds;
            C52609q.m165283d(z14 || (locationBias instanceof RectangularBounds));
            zzait zzaitVarZza = zzaiu.zza();
            if (z14) {
                zzaitVarZza.zzb(zzga.zzb((CircularBounds) locationBias));
            }
            if (locationBias instanceof RectangularBounds) {
                zzaitVarZza.zza(zzga.zzc((RectangularBounds) locationBias));
            }
            zzaisVarZza.zzb((zzaiu) zzaitVarZza.zzx());
        }
        LocationRestriction locationRestriction = findAutocompletePredictionsRequest.getLocationRestriction();
        if (locationRestriction != null) {
            boolean z15 = locationRestriction instanceof CircularBounds;
            C52609q.m165283d(z15 || (locationRestriction instanceof RectangularBounds));
            zzaiv zzaivVarZza = zzaiw.zza();
            if (z15) {
                zzaivVarZza.zzb(zzga.zzb((CircularBounds) locationRestriction));
            }
            if (locationRestriction instanceof RectangularBounds) {
                zzaivVarZza.zza(zzga.zzc((RectangularBounds) locationRestriction));
            }
            zzaisVarZza.zzc((zzaiw) zzaivVarZza.zzx());
        }
        LatLng origin = findAutocompletePredictionsRequest.getOrigin();
        if (origin != null) {
            zzaisVarZza.zzh(zzga.zza(origin));
        }
        Iterator<String> it = findAutocompletePredictionsRequest.getCountries().iterator();
        while (it.hasNext()) {
            zzaisVarZza.zze(it.next());
        }
        AutocompleteSessionToken sessionToken = findAutocompletePredictionsRequest.getSessionToken();
        if (sessionToken != null) {
            zzaisVarZza.zzj(sessionToken.toString());
        }
        Iterator<String> it4 = findAutocompletePredictionsRequest.getTypesFilter().iterator();
        while (it4.hasNext()) {
            zzaisVarZza.zzd(it4.next());
        }
        return zzbnw.zza(zzamjVar.zzc().zza(zzamk.zze(), zzamjVar.zzd()), (zzaix) zzaisVarZza.zzx());
    }

    public final /* synthetic */ Task zze(zzajl zzajlVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        ArrayList arrayList = new ArrayList();
        Iterator it = zzajlVar.zza().iterator();
        while (it.hasNext()) {
            arrayList.add(this.zzh.zza((zzajk) it.next()));
        }
        taskCompletionSource.setResult(FindAutocompletePredictionsResponse.newInstance(arrayList));
        return taskCompletionSource.getTask();
    }

    public final /* synthetic */ InterfaceFutureC19207o zzf(String str, FetchPlaceRequest fetchPlaceRequest, com.google.android.libraries.places.api.auth.zzb zzbVar) {
        zzamj zzamjVar = (zzamj) this.zza.zze(zzbnz.zza(this.zzc.zza(str, this.zzj.zzf())), zzds.zza(zzbVar.zzb()));
        Locale localeZzg = this.zzj.zzg();
        zzaks zzaksVarZza = zzakt.zza();
        zzaksVarZza.zza("places/".concat(String.valueOf(fetchPlaceRequest.getPlaceId())));
        String regionCode = fetchPlaceRequest.getRegionCode();
        if (regionCode != null) {
            zzaksVarZza.zzc(regionCode);
        }
        AutocompleteSessionToken sessionToken = fetchPlaceRequest.getSessionToken();
        if (sessionToken != null) {
            zzaksVarZza.zzd(sessionToken.toString());
        }
        zzaksVarZza.zzb(localeZzg.toLanguageTag());
        return zzbnw.zza(zzamjVar.zzc().zza(zzamk.zzd(), zzamjVar.zzd()), (zzakt) zzaksVarZza.zzx());
    }

    public final /* synthetic */ Task zzg(zzamh zzamhVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        taskCompletionSource.setResult(FetchPlaceResponse.newInstance(this.zzi.zza(zzamhVar)));
        return taskCompletionSource.getTask();
    }

    public final /* synthetic */ InterfaceFutureC19207o zzh(FetchResolvedPhotoUriRequest fetchResolvedPhotoUriRequest, com.google.android.libraries.places.api.auth.zzb zzbVar) {
        zzamj zzamjVar = (zzamj) this.zza.zze(zzbnz.zza(this.zzc.zza("", this.zzj.zzf())), zzds.zza(zzbVar.zzb()));
        zzakq zzakqVarZza = zzakr.zza();
        zzakqVarZza.zza(String.valueOf((String) C52609q.m165296q(fetchResolvedPhotoUriRequest.getPhotoMetadata().zzb())).concat("/media"));
        Integer maxHeight = fetchResolvedPhotoUriRequest.getMaxHeight();
        if (maxHeight != null) {
            zzakqVarZza.zzc(maxHeight.intValue());
        }
        Integer maxWidth = fetchResolvedPhotoUriRequest.getMaxWidth();
        if (maxWidth != null) {
            zzakqVarZza.zzb(maxWidth.intValue());
        }
        zzakqVarZza.zzd(true);
        return zzbnw.zza(zzamjVar.zzc().zza(zzamk.zzc(), zzamjVar.zzd()), (zzakr) zzakqVarZza.zzx());
    }

    public final /* synthetic */ InterfaceFutureC19207o zzi(String str, SearchNearbyRequest searchNearbyRequest, com.google.android.libraries.places.api.auth.zzb zzbVar) {
        zzamj zzamjVar = (zzamj) this.zza.zze(zzbnz.zza(this.zzc.zza(str, this.zzj.zzf())), zzds.zza(zzbVar.zzb()));
        Locale localeZzg = this.zzj.zzg();
        zzanc zzancVarZza = zzanh.zza();
        zzancVarZza.zza(localeZzg.toLanguageTag());
        String regionCode = searchNearbyRequest.getRegionCode();
        if (regionCode != null) {
            zzancVarZza.zzb(regionCode);
        }
        List<String> includedTypes = searchNearbyRequest.getIncludedTypes();
        if (includedTypes != null) {
            zzancVarZza.zzc(includedTypes);
        }
        List<String> excludedTypes = searchNearbyRequest.getExcludedTypes();
        if (excludedTypes != null) {
            zzancVarZza.zzd(excludedTypes);
        }
        List<String> includedPrimaryTypes = searchNearbyRequest.getIncludedPrimaryTypes();
        if (includedPrimaryTypes != null) {
            zzancVarZza.zze(includedPrimaryTypes);
        }
        List<String> excludedPrimaryTypes = searchNearbyRequest.getExcludedPrimaryTypes();
        if (excludedPrimaryTypes != null) {
            zzancVarZza.zzf(excludedPrimaryTypes);
        }
        Integer maxResultCount = searchNearbyRequest.getMaxResultCount();
        if (maxResultCount != null) {
            zzancVarZza.zzg(maxResultCount.intValue());
        }
        RoutingParameters routingParameters = searchNearbyRequest.getRoutingParameters();
        if (routingParameters != null) {
            zzancVarZza.zzi(zzht.zza(routingParameters));
        }
        zzanf zzanfVarZza = zzang.zza();
        zzanfVarZza.zza(zzga.zzb((CircularBounds) searchNearbyRequest.getLocationRestriction()));
        zzancVarZza.zzh((zzang) zzanfVarZza.zzx());
        SearchNearbyRequest.RankPreference rankPreference = searchNearbyRequest.getRankPreference();
        zzancVarZza.zzj(rankPreference != null ? rankPreference.ordinal() != 0 ? 4 : 3 : 2);
        return zzbnw.zza(zzamjVar.zzc().zza(zzamk.zza(), zzamjVar.zzd()), (zzanh) zzancVarZza.zzx());
    }

    public final /* synthetic */ Task zzj(SearchNearbyRequest searchNearbyRequest, zzanj zzanjVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        List listZza = zzanjVar.zza();
        List listZzc = zzanjVar.zzc();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = listZza.iterator();
        while (it.hasNext()) {
            arrayList.add(this.zzi.zza((zzamh) it.next()));
        }
        Iterator it4 = listZzc.iterator();
        while (it4.hasNext()) {
            arrayList2.add(zzhv.zza((zzanb) it4.next()));
        }
        SearchNearbyResponse.Builder builder = SearchNearbyResponse.builder(arrayList);
        if (true != searchNearbyRequest.isRoutingSummariesIncluded()) {
            arrayList2 = null;
        }
        builder.setRoutingSummaries(arrayList2);
        taskCompletionSource.setResult(builder.build());
        return taskCompletionSource.getTask();
    }

    public final Task zzk(final SearchByTextRequest searchByTextRequest, final int i14) {
        List<Place.Field> placeFields = searchByTextRequest.getPlaceFields();
        if (placeFields.isEmpty()) {
            return Tasks.forException(new ApiException(new Status(PlacesStatusCodes.INVALID_REQUEST, "Place fields must not be empty.")));
        }
        if (searchByTextRequest.getTextQuery().isEmpty()) {
            return Tasks.forException(new ApiException(new Status(PlacesStatusCodes.INVALID_REQUEST, "Text query must not be an empty string.")));
        }
        String includedType = searchByTextRequest.getIncludedType();
        if (includedType != null && includedType.isEmpty()) {
            return Tasks.forException(new ApiException(new Status(PlacesStatusCodes.INVALID_REQUEST, "Included type must not be an empty string.")));
        }
        String regionCode = searchByTextRequest.getRegionCode();
        if (regionCode != null && regionCode.isEmpty()) {
            return Tasks.forException(new ApiException(new Status(PlacesStatusCodes.INVALID_REQUEST, "Region code must not be an empty string.")));
        }
        final long jZza = this.zze.zza();
        ArrayList arrayList = new ArrayList();
        if (searchByTextRequest.isRoutingSummariesIncluded()) {
            arrayList.add(zzgd.ROUTING_SUMMARIES);
        }
        final String strZza = zzge.zza(zzhp.zza(placeFields), arrayList);
        final InterfaceFutureC19207o interfaceFutureC19207oZzu = zzu();
        final InterfaceFutureC19207o interfaceFutureC19207oM52275f = C19202j.m52275f(interfaceFutureC19207oZzu, new InterfaceC19197e() { // from class: com.google.android.libraries.places.internal.zzhg
            @Override // com.google.common.util.concurrent.InterfaceC19197e
            public final /* synthetic */ InterfaceFutureC19207o apply(Object obj) {
                return this.zza.zzb(strZza, searchByTextRequest, (com.google.android.libraries.places.api.auth.zzb) obj);
            }
        }, C19208p.m52277a());
        CancellationToken cancellationToken = searchByTextRequest.getCancellationToken();
        if (cancellationToken != null) {
            cancellationToken.onCanceledRequested(new OnTokenCanceledListener() { // from class: com.google.android.libraries.places.internal.zzgy
                @Override // com.google.android.gms.tasks.OnTokenCanceledListener
                public final /* synthetic */ void onCanceled() {
                    interfaceFutureC19207oM52275f.cancel(true);
                }
            });
        }
        return zzdr.zza(interfaceFutureC19207oM52275f).onSuccessTask(new SuccessContinuation() { // from class: com.google.android.libraries.places.internal.zzgn
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final /* synthetic */ Task then(Object obj) {
                return this.zza.zzc(searchByTextRequest, (zzanv) obj);
            }
        }).continueWithTask(new Continuation() { // from class: com.google.android.libraries.places.internal.zzgx
            @Override // com.google.android.gms.tasks.Continuation
            public final /* synthetic */ Object then(Task task) {
                this.zza.zzp(searchByTextRequest, jZza, i14, interfaceFutureC19207oZzu, task);
                return task;
            }
        });
    }

    public final Task zzl(final FindAutocompletePredictionsRequest findAutocompletePredictionsRequest, final int i14) {
        String regionCode = findAutocompletePredictionsRequest.getRegionCode();
        if (regionCode != null && regionCode.isEmpty()) {
            return Tasks.forException(new ApiException(new Status(PlacesStatusCodes.INVALID_REQUEST, "Region code must not be an empty string.")));
        }
        String query = findAutocompletePredictionsRequest.getQuery();
        if (query == null) {
            return Tasks.forException(new ApiException(new Status(PlacesStatusCodes.INVALID_REQUEST, "Query must not be null.")));
        }
        if (TextUtils.isEmpty(query.trim())) {
            return Tasks.forResult(FindAutocompletePredictionsResponse.newInstance(AbstractC55507l0.m172888A()));
        }
        final long jZza = this.zze.zza();
        final InterfaceFutureC19207o interfaceFutureC19207oZzu = zzu();
        final InterfaceFutureC19207o interfaceFutureC19207oM52275f = C19202j.m52275f(interfaceFutureC19207oZzu, new InterfaceC19197e() { // from class: com.google.android.libraries.places.internal.zzgz
            @Override // com.google.common.util.concurrent.InterfaceC19197e
            public final /* synthetic */ InterfaceFutureC19207o apply(Object obj) {
                return this.zza.zzd(findAutocompletePredictionsRequest, (com.google.android.libraries.places.api.auth.zzb) obj);
            }
        }, C19208p.m52277a());
        CancellationToken cancellationToken = findAutocompletePredictionsRequest.getCancellationToken();
        if (cancellationToken != null) {
            cancellationToken.onCanceledRequested(new OnTokenCanceledListener() { // from class: com.google.android.libraries.places.internal.zzhc
                @Override // com.google.android.gms.tasks.OnTokenCanceledListener
                public final /* synthetic */ void onCanceled() {
                    interfaceFutureC19207oM52275f.cancel(true);
                }
            });
        }
        return zzdr.zza(interfaceFutureC19207oM52275f).onSuccessTask(new SuccessContinuation() { // from class: com.google.android.libraries.places.internal.zzha
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final /* synthetic */ Task then(Object obj) {
                return this.zza.zze((zzajl) obj);
            }
        }).continueWithTask(new Continuation() { // from class: com.google.android.libraries.places.internal.zzhb
            @Override // com.google.android.gms.tasks.Continuation
            public final /* synthetic */ Object then(Task task) {
                this.zza.zzq(jZza, i14, interfaceFutureC19207oZzu, task);
                return task;
            }
        });
    }

    public final Task zzm(final FetchPlaceRequest fetchPlaceRequest, final int i14) {
        if (fetchPlaceRequest.getPlaceId().isEmpty()) {
            return Tasks.forException(new ApiException(new Status(PlacesStatusCodes.INVALID_REQUEST, "Place id must not be an empty string.")));
        }
        List<Place.Field> placeFields = fetchPlaceRequest.getPlaceFields();
        if (placeFields.isEmpty()) {
            return Tasks.forException(new ApiException(new Status(PlacesStatusCodes.INVALID_REQUEST, "Place fields must not be empty.")));
        }
        String regionCode = fetchPlaceRequest.getRegionCode();
        if (regionCode != null && regionCode.isEmpty()) {
            return Tasks.forException(new ApiException(new Status(PlacesStatusCodes.INVALID_REQUEST, "Region code must not be an empty string.")));
        }
        final long jZza = this.zze.zza();
        final String strZzb = zzge.zzb(zzhp.zza(placeFields));
        final InterfaceFutureC19207o interfaceFutureC19207oZzu = zzu();
        final InterfaceFutureC19207o interfaceFutureC19207oM52275f = C19202j.m52275f(interfaceFutureC19207oZzu, new InterfaceC19197e() { // from class: com.google.android.libraries.places.internal.zzhd
            @Override // com.google.common.util.concurrent.InterfaceC19197e
            public final /* synthetic */ InterfaceFutureC19207o apply(Object obj) {
                return this.zza.zzf(strZzb, fetchPlaceRequest, (com.google.android.libraries.places.api.auth.zzb) obj);
            }
        }, C19208p.m52277a());
        CancellationToken cancellationToken = fetchPlaceRequest.getCancellationToken();
        if (cancellationToken != null) {
            cancellationToken.onCanceledRequested(new OnTokenCanceledListener() { // from class: com.google.android.libraries.places.internal.zzgo
                @Override // com.google.android.gms.tasks.OnTokenCanceledListener
                public final /* synthetic */ void onCanceled() {
                    interfaceFutureC19207oM52275f.cancel(true);
                }
            });
        }
        return zzdr.zza(interfaceFutureC19207oM52275f).onSuccessTask(new SuccessContinuation() { // from class: com.google.android.libraries.places.internal.zzhe
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final /* synthetic */ Task then(Object obj) {
                return this.zza.zzg((zzamh) obj);
            }
        }).continueWithTask(new Continuation() { // from class: com.google.android.libraries.places.internal.zzhf
            @Override // com.google.android.gms.tasks.Continuation
            public final /* synthetic */ Object then(Task task) {
                this.zza.zzr(jZza, i14, interfaceFutureC19207oZzu, task);
                return task;
            }
        });
    }

    public final Task zzn(final FetchResolvedPhotoUriRequest fetchResolvedPhotoUriRequest, final int i14) {
        final long jZza = this.zze.zza();
        final InterfaceFutureC19207o interfaceFutureC19207oZzu = zzu();
        final InterfaceFutureC19207o interfaceFutureC19207oM52275f = C19202j.m52275f(interfaceFutureC19207oZzu, new InterfaceC19197e() { // from class: com.google.android.libraries.places.internal.zzgp
            @Override // com.google.common.util.concurrent.InterfaceC19197e
            public final /* synthetic */ InterfaceFutureC19207o apply(Object obj) {
                return this.zza.zzh(fetchResolvedPhotoUriRequest, (com.google.android.libraries.places.api.auth.zzb) obj);
            }
        }, C19208p.m52277a());
        CancellationToken cancellationToken = fetchResolvedPhotoUriRequest.getCancellationToken();
        if (cancellationToken != null) {
            cancellationToken.onCanceledRequested(new OnTokenCanceledListener() { // from class: com.google.android.libraries.places.internal.zzgs
                @Override // com.google.android.gms.tasks.OnTokenCanceledListener
                public final /* synthetic */ void onCanceled() {
                    interfaceFutureC19207oM52275f.cancel(true);
                }
            });
        }
        return zzdr.zza(interfaceFutureC19207oM52275f).onSuccessTask(zzgq.zza).continueWithTask(new Continuation() { // from class: com.google.android.libraries.places.internal.zzgr
            @Override // com.google.android.gms.tasks.Continuation
            public final /* synthetic */ Object then(Task task) {
                this.zza.zzs(jZza, i14, interfaceFutureC19207oZzu, task);
                return task;
            }
        });
    }

    public final Task zzo(final SearchNearbyRequest searchNearbyRequest, final int i14) {
        List<Place.Field> placeFields = searchNearbyRequest.getPlaceFields();
        if (placeFields.isEmpty()) {
            return Tasks.forException(new ApiException(new Status(PlacesStatusCodes.INVALID_REQUEST, "Place fields must not be empty.")));
        }
        String regionCode = searchNearbyRequest.getRegionCode();
        if (regionCode != null && regionCode.isEmpty()) {
            return Tasks.forException(new ApiException(new Status(PlacesStatusCodes.INVALID_REQUEST, "Region code must not be an empty string.")));
        }
        final long jZza = this.zze.zza();
        ArrayList arrayList = new ArrayList();
        if (searchNearbyRequest.isRoutingSummariesIncluded()) {
            arrayList.add(zzgd.ROUTING_SUMMARIES);
        }
        final String strZza = zzge.zza(zzhp.zza(placeFields), arrayList);
        final InterfaceFutureC19207o interfaceFutureC19207oZzu = zzu();
        final InterfaceFutureC19207o interfaceFutureC19207oM52275f = C19202j.m52275f(interfaceFutureC19207oZzu, new InterfaceC19197e() { // from class: com.google.android.libraries.places.internal.zzgt
            @Override // com.google.common.util.concurrent.InterfaceC19197e
            public final /* synthetic */ InterfaceFutureC19207o apply(Object obj) {
                return this.zza.zzi(strZza, searchNearbyRequest, (com.google.android.libraries.places.api.auth.zzb) obj);
            }
        }, C19208p.m52277a());
        CancellationToken cancellationToken = searchNearbyRequest.getCancellationToken();
        if (cancellationToken != null) {
            cancellationToken.onCanceledRequested(new OnTokenCanceledListener() { // from class: com.google.android.libraries.places.internal.zzgw
                @Override // com.google.android.gms.tasks.OnTokenCanceledListener
                public final /* synthetic */ void onCanceled() {
                    interfaceFutureC19207oM52275f.cancel(true);
                }
            });
        }
        return zzdr.zza(interfaceFutureC19207oM52275f).onSuccessTask(new SuccessContinuation() { // from class: com.google.android.libraries.places.internal.zzgu
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final /* synthetic */ Task then(Object obj) {
                return this.zza.zzj(searchNearbyRequest, (zzanj) obj);
            }
        }).continueWithTask(new Continuation() { // from class: com.google.android.libraries.places.internal.zzgv
            @Override // com.google.android.gms.tasks.Continuation
            public final /* synthetic */ Object then(Task task) {
                this.zza.zzt(searchNearbyRequest, jZza, i14, interfaceFutureC19207oZzu, task);
                return task;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ Task zzp(SearchByTextRequest searchByTextRequest, long j14, int i14, InterfaceFutureC19207o interfaceFutureC19207o, Task task) {
        if (!task.isCanceled()) {
            this.zzd.zzf(searchByTextRequest, task, j14, this.zze.zza(), i14, (com.google.android.libraries.places.api.auth.zzb) interfaceFutureC19207o.get());
        }
        return task;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ Task zzq(long j14, int i14, InterfaceFutureC19207o interfaceFutureC19207o, Task task) {
        if (task.isCanceled()) {
            return task;
        }
        this.zzd.zzl(task, j14, this.zze.zza(), 3, i14, (com.google.android.libraries.places.api.auth.zzb) interfaceFutureC19207o.get());
        return task;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ Task zzr(long j14, int i14, InterfaceFutureC19207o interfaceFutureC19207o, Task task) {
        if (task.isCanceled()) {
            return task;
        }
        this.zzd.zzn(task, j14, this.zze.zza(), 3, i14, (com.google.android.libraries.places.api.auth.zzb) interfaceFutureC19207o.get());
        return task;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ Task zzs(long j14, int i14, InterfaceFutureC19207o interfaceFutureC19207o, Task task) {
        if (task.isCanceled()) {
            return task;
        }
        this.zzd.zzh(task, j14, this.zze.zza(), i14, (com.google.android.libraries.places.api.auth.zzb) interfaceFutureC19207o.get());
        return task;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ Task zzt(SearchNearbyRequest searchNearbyRequest, long j14, int i14, InterfaceFutureC19207o interfaceFutureC19207o, Task task) {
        if (!task.isCanceled()) {
            this.zzd.zzj(searchNearbyRequest, task, j14, this.zze.zza(), i14, (com.google.android.libraries.places.api.auth.zzb) interfaceFutureC19207o.get());
        }
        return task;
    }
}
