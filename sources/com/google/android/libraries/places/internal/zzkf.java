package com.google.android.libraries.places.internal;

import com.google.android.gms.tasks.Task;
import com.google.android.libraries.places.api.net.FetchPhotoRequest;
import com.google.android.libraries.places.api.net.FetchPlaceRequest;
import com.google.android.libraries.places.api.net.FetchResolvedPhotoUriRequest;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest;
import com.google.android.libraries.places.api.net.FindCurrentPlaceRequest;
import com.google.android.libraries.places.api.net.SearchByTextRequest;
import com.google.android.libraries.places.api.net.SearchNearbyRequest;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public interface zzkf {
    void zza(FindCurrentPlaceRequest findCurrentPlaceRequest, Task task, long j14, long j15, int i14);

    void zzb(Task task, long j14, long j15, int i14);

    void zzc(FetchPhotoRequest fetchPhotoRequest, int i14);

    void zzd(Task task, long j14, long j15, int i14);

    void zze(SearchByTextRequest searchByTextRequest, int i14);

    void zzf(SearchByTextRequest searchByTextRequest, Task task, long j14, long j15, int i14, com.google.android.libraries.places.api.auth.zzb zzbVar);

    void zzg(FetchResolvedPhotoUriRequest fetchResolvedPhotoUriRequest, int i14);

    void zzh(Task task, long j14, long j15, int i14, com.google.android.libraries.places.api.auth.zzb zzbVar);

    void zzi(SearchNearbyRequest searchNearbyRequest, int i14);

    void zzj(SearchNearbyRequest searchNearbyRequest, Task task, long j14, long j15, int i14, com.google.android.libraries.places.api.auth.zzb zzbVar);

    void zzk(FindAutocompletePredictionsRequest findAutocompletePredictionsRequest, int i14, int i15);

    void zzl(Task task, long j14, long j15, int i14, int i15, com.google.android.libraries.places.api.auth.zzb zzbVar);

    void zzm(FetchPlaceRequest fetchPlaceRequest, int i14, int i15);

    void zzn(Task task, long j14, long j15, int i14, int i15, com.google.android.libraries.places.api.auth.zzb zzbVar);

    void zzo(FetchPlaceRequest fetchPlaceRequest, int i14, int i15);
}
