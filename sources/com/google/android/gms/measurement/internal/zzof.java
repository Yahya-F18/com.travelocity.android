package com.google.android.gms.measurement.internal;

import android.app.ActivityManager;
import android.os.Bundle;
import android.text.TextUtils;
import java.lang.reflect.InvocationTargetException;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* loaded from: classes10.dex */
final class zzof {
    final /* synthetic */ zznx zza;

    public zzof(zznx zznxVar) {
        this.zza = zznxVar;
    }

    private final void zzb(long j14, boolean z14) throws IllegalStateException, IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        this.zza.zzv();
        if (this.zza.zzu.zzae()) {
            this.zza.zzk().zzk.zza(j14);
            this.zza.zzj().zzq().zza("Session started, time", Long.valueOf(this.zza.zzb().elapsedRealtime()));
            long j15 = j14 / 1000;
            this.zza.zzm().zza("auto", "_sid", Long.valueOf(j15), j14);
            this.zza.zzk().zzl.zza(j15);
            this.zza.zzk().zzg.zza(false);
            Bundle bundle = new Bundle();
            bundle.putLong("_sid", j15);
            this.zza.zzm().zza("auto", "_s", j14, bundle);
            String strZza = this.zza.zzk().zzq.zza();
            if (TextUtils.isEmpty(strZza)) {
                return;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("_ffr", strZza);
            this.zza.zzm().zza("auto", "_ssr", j14, bundle2);
        }
    }

    public final void zza() {
        this.zza.zzv();
        if (this.zza.zzk().zza(this.zza.zzb().currentTimeMillis())) {
            this.zza.zzk().zzg.zza(true);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance == 100) {
                this.zza.zzj().zzq().zza("Detected application was in foreground");
                zzb(this.zza.zzb().currentTimeMillis(), false);
            }
        }
    }

    public final void zza(long j14, boolean z14) {
        this.zza.zzv();
        this.zza.zzad();
        if (this.zza.zzk().zza(j14)) {
            this.zza.zzk().zzg.zza(true);
            this.zza.zzg().zzaj();
        }
        this.zza.zzk().zzk.zza(j14);
        if (this.zza.zzk().zzg.zza()) {
            zzb(j14, z14);
        }
    }
}
