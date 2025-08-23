package com.google.android.libraries.places.internal;

import android.content.Context;
import com.google.android.gms.location.CurrentLocationRequest;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.TimeUnit;
import p005a3.C0149a;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzdx {
    private static final long zza = TimeUnit.SECONDS.toMillis(30);
    private final FusedLocationProviderClient zzb;
    private final zzjt zzc;
    private final Context zzd;

    public zzdx(Context context, FusedLocationProviderClient fusedLocationProviderClient, zzjt zzjtVar) {
        this.zzd = context;
        this.zzb = fusedLocationProviderClient;
        this.zzc = zzjtVar;
    }

    public final Task zza(CancellationToken cancellationToken) {
        CurrentLocationRequest.Builder builder = new CurrentLocationRequest.Builder();
        long j14 = zza;
        CurrentLocationRequest.Builder durationMillis = builder.setDurationMillis(j14);
        if (C0149a.checkSelfPermission(this.zzd, "android.permission.ACCESS_FINE_LOCATION") == 0) {
            durationMillis.setPriority(100);
        } else {
            durationMillis.setPriority(102);
        }
        return this.zzc.zza(this.zzb.getCurrentLocation(durationMillis.build(), cancellationToken), cancellationToken, j14, "Location timeout.").continueWithTask(new zzdw(this));
    }
}
