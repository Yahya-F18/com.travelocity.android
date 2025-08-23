package com.google.android.libraries.places.api.net;

import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.tasks.Task;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public interface PlacesClient {
    @RecentlyNonNull
    Task<FetchPhotoResponse> fetchPhoto(@RecentlyNonNull FetchPhotoRequest fetchPhotoRequest);

    @RecentlyNonNull
    Task<FetchPlaceResponse> fetchPlace(@RecentlyNonNull FetchPlaceRequest fetchPlaceRequest);

    @RecentlyNonNull
    Task<FetchResolvedPhotoUriResponse> fetchResolvedPhotoUri(@RecentlyNonNull FetchResolvedPhotoUriRequest fetchResolvedPhotoUriRequest);

    @RecentlyNonNull
    Task<FindAutocompletePredictionsResponse> findAutocompletePredictions(@RecentlyNonNull FindAutocompletePredictionsRequest findAutocompletePredictionsRequest);

    @RecentlyNonNull
    Task<FindCurrentPlaceResponse> findCurrentPlace(@RecentlyNonNull FindCurrentPlaceRequest findCurrentPlaceRequest);

    @RecentlyNonNull
    Task<IsOpenResponse> isOpen(@RecentlyNonNull IsOpenRequest isOpenRequest);

    @RecentlyNonNull
    Task<SearchByTextResponse> searchByText(@RecentlyNonNull SearchByTextRequest searchByTextRequest);

    @RecentlyNonNull
    Task<SearchNearbyResponse> searchNearby(@RecentlyNonNull SearchNearbyRequest searchNearbyRequest);

    void zza();

    @RecentlyNonNull
    Task zzm(@RecentlyNonNull FindAutocompletePredictionsRequest findAutocompletePredictionsRequest, int i14);

    @RecentlyNonNull
    Task zzn(@RecentlyNonNull FetchPhotoRequest fetchPhotoRequest, int i14);

    @RecentlyNonNull
    Task zzo(@RecentlyNonNull FetchResolvedPhotoUriRequest fetchResolvedPhotoUriRequest, int i14);

    @RecentlyNonNull
    Task zzp(@RecentlyNonNull FetchPlaceRequest fetchPlaceRequest, int i14);

    @RecentlyNonNull
    Task zzq(@RecentlyNonNull FindCurrentPlaceRequest findCurrentPlaceRequest, int i14);

    @RecentlyNonNull
    Task zzs(@RecentlyNonNull IsOpenRequest isOpenRequest, int i14);

    @RecentlyNonNull
    Task zzt(@RecentlyNonNull SearchByTextRequest searchByTextRequest, int i14);

    @RecentlyNonNull
    Task zzu(@RecentlyNonNull SearchNearbyRequest searchNearbyRequest, int i14);
}
