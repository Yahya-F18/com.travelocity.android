package com.google.android.gms.measurement;

import android.app.Service;
import android.app.job.JobParameters;
import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.NonNull;
import androidx.legacy.content.WakefulBroadcastReceiver;
import com.google.android.gms.measurement.internal.zznr;
import com.google.android.gms.measurement.internal.zznu;

/* compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* loaded from: classes10.dex */
public final class AppMeasurementService extends Service implements zznu {
    private zznr<AppMeasurementService> zza;

    private final zznr<AppMeasurementService> zza() {
        if (this.zza == null) {
            this.zza = new zznr<>(this);
        }
        return this.zza;
    }

    @Override // android.app.Service
    public final IBinder onBind(@NonNull Intent intent) {
        return zza().zza(intent);
    }

    @Override // android.app.Service
    public final void onCreate() throws IllegalStateException {
        super.onCreate();
        zza().zza();
    }

    @Override // android.app.Service
    public final void onDestroy() throws IllegalStateException {
        zza().zzb();
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onRebind(@NonNull Intent intent) throws IllegalStateException {
        zza().zzb(intent);
    }

    @Override // android.app.Service
    public final int onStartCommand(@NonNull Intent intent, int i14, int i15) {
        return zza().zza(intent, i14, i15);
    }

    @Override // android.app.Service
    public final boolean onUnbind(@NonNull Intent intent) {
        return zza().zzc(intent);
    }

    @Override // com.google.android.gms.measurement.internal.zznu
    public final void zza(@NonNull Intent intent) {
        WakefulBroadcastReceiver.completeWakefulIntent(intent);
    }

    @Override // com.google.android.gms.measurement.internal.zznu
    public final void zza(@NonNull JobParameters jobParameters, boolean z14) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.measurement.internal.zznu
    public final boolean zza(int i14) {
        return stopSelfResult(i14);
    }
}
