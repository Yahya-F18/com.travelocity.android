package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.common.util.Clock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* loaded from: classes10.dex */
public final class zzme extends zzf {
    private final zznj zza;
    private zzfz zzb;
    private volatile Boolean zzc;
    private final zzbb zzd;
    private final zzoh zze;
    private final List<Runnable> zzf;
    private final zzbb zzg;

    public zzme(zzic zzicVar) {
        super(zzicVar);
        this.zzf = new ArrayList();
        this.zze = new zzoh(zzicVar.zzb());
        this.zza = new zznj(this);
        this.zzd = new zzmk(this, zzicVar);
        this.zzg = new zzmx(this, zzicVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzaq() throws IllegalStateException {
        zzv();
        zzj().zzq().zza("Processing queued up service tasks", Integer.valueOf(this.zzf.size()));
        Iterator<Runnable> it = this.zzf.iterator();
        while (it.hasNext()) {
            try {
                it.next().run();
            } catch (RuntimeException e14) {
                zzj().zzg().zza("Task exception while flushing queue", e14);
            }
        }
        this.zzf.clear();
        this.zzg.zza();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzar() {
        zzv();
        this.zze.zzb();
        this.zzd.zza(zzbn.zzat.zza(null).longValue());
    }

    @Override // com.google.android.gms.measurement.internal.zzf
    public final boolean zzab() {
        return false;
    }

    public final zzap zzac() throws IllegalStateException {
        zzv();
        zzw();
        zzfz zzfzVar = this.zzb;
        if (zzfzVar == null) {
            zzag();
            zzj().zzc().zza("Failed to get consents; not connected to service yet.");
            return null;
        }
        zzp zzpVarZzc = zzc(false);
        Preconditions.checkNotNull(zzpVarZzc);
        try {
            zzap zzapVarZza = zzfzVar.zza(zzpVarZzc);
            zzar();
            return zzapVarZza;
        } catch (RemoteException e14) {
            zzj().zzg().zza("Failed to get consents; remote exception", e14);
            return null;
        }
    }

    public final Boolean zzad() {
        return this.zzc;
    }

    public final void zzae() {
        zzv();
        zzw();
        zza(new zzmw(this, zzc(true)));
    }

    public final void zzaf() throws IllegalStateException {
        zzv();
        zzw();
        zzp zzpVarZzc = zzc(true);
        zzh().zzad();
        zza(new zzmu(this, zzpVarZzc));
    }

    public final void zzag() {
        zzv();
        zzw();
        if (zzal()) {
            return;
        }
        if (zzap()) {
            this.zza.zza();
            return;
        }
        if (zze().zzz()) {
            return;
        }
        List<ResolveInfo> listQueryIntentServices = zza().getPackageManager().queryIntentServices(new Intent().setClassName(zza(), "com.google.android.gms.measurement.AppMeasurementService"), 65536);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            zzj().zzg().zza("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
            return;
        }
        Intent intent = new Intent("com.google.android.gms.measurement.START");
        intent.setComponent(new ComponentName(zza(), "com.google.android.gms.measurement.AppMeasurementService"));
        this.zza.zza(intent);
    }

    public final void zzah() {
        zzv();
        zzw();
        this.zza.zzb();
        try {
            ConnectionTracker.getInstance().unbindService(zza(), this.zza);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.zzb = null;
    }

    public final void zzai() {
        zzv();
        zzw();
        zzp zzpVarZzc = zzc(false);
        zzh().zzac();
        zza(new zzmt(this, zzpVarZzc));
    }

    public final void zzaj() throws IllegalStateException {
        zzv();
        zzw();
        zza(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzmg
            @Override // java.lang.Runnable
            public final void run() throws IllegalStateException {
                zzme.zzd(this.zza);
            }
        });
    }

    public final void zzak() {
        zzv();
        zzw();
        zza(new zzna(this, zzc(true)));
    }

    public final boolean zzal() {
        zzv();
        zzw();
        return this.zzb != null;
    }

    public final boolean zzam() {
        zzv();
        zzw();
        return !zzap() || zzs().zzg() >= 200900;
    }

    public final boolean zzan() {
        zzv();
        zzw();
        return !zzap() || zzs().zzg() >= zzbn.zzcd.zza(null).intValue();
    }

    public final boolean zzao() {
        zzv();
        zzw();
        return !zzap() || zzs().zzg() >= 241200;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean zzap() throws java.lang.IllegalStateException {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzme.zzap():boolean");
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    public final /* bridge */ /* synthetic */ zza zzc() {
        return super.zzc();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf, com.google.android.gms.measurement.internal.zzjh
    public final /* bridge */ /* synthetic */ zzaf zzd() {
        return super.zzd();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ zzbf zzf() {
        return super.zzf();
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    public final /* bridge */ /* synthetic */ zzgj zzh() {
        return super.zzh();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ zzgl zzi() {
        return super.zzi();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf, com.google.android.gms.measurement.internal.zzjh
    public final /* bridge */ /* synthetic */ zzgo zzj() {
        return super.zzj();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ zzha zzk() {
        return super.zzk();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf, com.google.android.gms.measurement.internal.zzjh
    public final /* bridge */ /* synthetic */ zzhv zzl() {
        return super.zzl();
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    public final /* bridge */ /* synthetic */ zzju zzm() {
        return super.zzm();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ zzlp zzn() {
        return super.zzn();
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    public final /* bridge */ /* synthetic */ zzls zzo() {
        return super.zzo();
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    public final /* bridge */ /* synthetic */ zzlz zzp() {
        return super.zzp();
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    public final /* bridge */ /* synthetic */ zzme zzq() {
        return super.zzq();
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    public final /* bridge */ /* synthetic */ zznx zzr() {
        return super.zzr();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ zzpn zzs() {
        return super.zzs();
    }

    @Override // com.google.android.gms.measurement.internal.zzg, com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ void zzt() {
        super.zzt();
    }

    @Override // com.google.android.gms.measurement.internal.zzg, com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ void zzu() {
        super.zzu();
    }

    @Override // com.google.android.gms.measurement.internal.zzg, com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ void zzv() {
        super.zzv();
    }

    private final zzp zzc(boolean z14) {
        return zzg().zza(z14 ? zzj().zzy() : null);
    }

    public static /* synthetic */ void zzd(zzme zzmeVar) throws IllegalStateException {
        zzfz zzfzVar = zzmeVar.zzb;
        if (zzfzVar == null) {
            zzmeVar.zzj().zzg().zza("Failed to send Dma consent settings to service");
            return;
        }
        try {
            zzp zzpVarZzc = zzmeVar.zzc(false);
            Preconditions.checkNotNull(zzpVarZzc);
            zzfzVar.zzg(zzpVarZzc);
            zzmeVar.zzar();
        } catch (RemoteException e14) {
            zzmeVar.zzj().zzg().zza("Failed to send Dma consent settings to the service", e14);
        }
    }

    public static /* synthetic */ void zzf(zzme zzmeVar) throws IllegalStateException {
        zzmeVar.zzv();
        if (zzmeVar.zzal()) {
            zzmeVar.zzj().zzq().zza("Inactivity, disconnecting from the service");
            zzmeVar.zzah();
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzjf, com.google.android.gms.measurement.internal.zzjh
    public final /* bridge */ /* synthetic */ Clock zzb() {
        return super.zzb();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ zzai zze() {
        return super.zze();
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    public final /* bridge */ /* synthetic */ zzgg zzg() {
        return super.zzg();
    }

    public static /* synthetic */ void zzc(zzme zzmeVar) throws IllegalStateException {
        zzfz zzfzVar = zzmeVar.zzb;
        if (zzfzVar == null) {
            zzmeVar.zzj().zzg().zza("Failed to send storage consent settings to service");
            return;
        }
        try {
            zzp zzpVarZzc = zzmeVar.zzc(false);
            Preconditions.checkNotNull(zzpVarZzc);
            zzfzVar.zzi(zzpVarZzc);
            zzmeVar.zzar();
        } catch (RemoteException e14) {
            zzmeVar.zzj().zzg().zza("Failed to send storage consent settings to the service", e14);
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzjf, com.google.android.gms.measurement.internal.zzjh
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    public final void zzb(boolean z14) {
        zzv();
        zzw();
        zza(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzmh
            @Override // java.lang.Runnable
            public final void run() throws IllegalStateException {
                zzme.zzc(this.zza);
            }
        });
    }

    public static /* synthetic */ void zza(zzme zzmeVar, AtomicReference atomicReference, zzp zzpVar, zzop zzopVar) {
        zzfz zzfzVar;
        synchronized (atomicReference) {
            try {
                zzfzVar = zzmeVar.zzb;
            } catch (RemoteException e14) {
                zzmeVar.zzj().zzg().zza("[sgtm] Failed to get upload batches; remote exception", e14);
                atomicReference.notifyAll();
            }
            if (zzfzVar == null) {
                zzmeVar.zzj().zzg().zza("[sgtm] Failed to get upload batches; not connected to service");
                return;
            }
            Preconditions.checkNotNull(zzpVar);
            zzfzVar.zza(zzpVar, zzopVar, new zzmr(zzmeVar, atomicReference));
            zzmeVar.zzar();
        }
    }

    public static /* synthetic */ void zza(zzme zzmeVar, AtomicReference atomicReference, zzp zzpVar, Bundle bundle) {
        zzfz zzfzVar;
        synchronized (atomicReference) {
            try {
                zzfzVar = zzmeVar.zzb;
            } catch (RemoteException e14) {
                zzmeVar.zzj().zzg().zza("Failed to request trigger URIs; remote exception", e14);
                atomicReference.notifyAll();
            }
            if (zzfzVar == null) {
                zzmeVar.zzj().zzg().zza("Failed to request trigger URIs; not connected to service");
                return;
            }
            Preconditions.checkNotNull(zzpVar);
            zzfzVar.zza(zzpVar, bundle, new zzmp(zzmeVar, atomicReference));
            zzmeVar.zzar();
        }
    }

    public static /* synthetic */ void zza(zzme zzmeVar, zzp zzpVar, zzae zzaeVar) throws IllegalStateException {
        zzfz zzfzVar = zzmeVar.zzb;
        if (zzfzVar == null) {
            zzmeVar.zzj().zzg().zza("[sgtm] Discarding data. Failed to update batch upload status.");
            return;
        }
        try {
            zzfzVar.zza(zzpVar, zzaeVar);
            zzmeVar.zzar();
        } catch (RemoteException e14) {
            zzmeVar.zzj().zzg().zza("[sgtm] Failed to update batch upload status, rowId, exception", Long.valueOf(zzaeVar.zza), e14);
        }
    }

    public static /* synthetic */ void zza(zzme zzmeVar, ComponentName componentName) throws IllegalStateException {
        zzmeVar.zzv();
        if (zzmeVar.zzb != null) {
            zzmeVar.zzb = null;
            zzmeVar.zzj().zzq().zza("Disconnected from device MeasurementService", componentName);
            zzmeVar.zzv();
            zzmeVar.zzag();
        }
    }

    public final void zza(com.google.android.gms.internal.measurement.zzdq zzdqVar) throws IllegalStateException {
        zzv();
        zzw();
        zza(new zzmv(this, zzc(false), zzdqVar));
    }

    public final void zza(AtomicReference<String> atomicReference) {
        zzv();
        zzw();
        zza(new zzms(this, atomicReference, zzc(false)));
    }

    public final void zza(com.google.android.gms.internal.measurement.zzdq zzdqVar, String str, String str2) throws IllegalStateException {
        zzv();
        zzw();
        zza(new zznh(this, str, str2, zzc(false), zzdqVar));
    }

    public final void zza(AtomicReference<List<zzag>> atomicReference, String str, String str2, String str3) throws IllegalStateException {
        zzv();
        zzw();
        zza(new zzne(this, atomicReference, str, str2, str3, zzc(false)));
    }

    public final void zza(final AtomicReference<List<zzog>> atomicReference, final Bundle bundle) {
        zzv();
        zzw();
        final zzp zzpVarZzc = zzc(false);
        if (zze().zza(zzbn.zzdd)) {
            zza(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzmi
                @Override // java.lang.Runnable
                public final void run() {
                    zzme.zza(this.zza, atomicReference, zzpVarZzc, bundle);
                }
            });
        } else {
            zza(new zzmo(this, atomicReference, zzpVarZzc, bundle));
        }
    }

    public final void zza(final AtomicReference<zzor> atomicReference, final zzop zzopVar) {
        zzv();
        zzw();
        final zzp zzpVarZzc = zzc(false);
        zza(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzml
            @Override // java.lang.Runnable
            public final void run() {
                zzme.zza(this.zza, atomicReference, zzpVarZzc, zzopVar);
            }
        });
    }

    public final void zza(AtomicReference<List<zzpm>> atomicReference, boolean z14) throws IllegalStateException {
        zzv();
        zzw();
        zza(new zzmm(this, atomicReference, zzc(false), z14));
    }

    public final void zza(com.google.android.gms.internal.measurement.zzdq zzdqVar, String str, String str2, boolean z14) throws IllegalStateException {
        zzv();
        zzw();
        zza(new zzmn(this, str, str2, zzc(false), z14, zzdqVar));
    }

    public final void zza(AtomicReference<List<zzpm>> atomicReference, String str, String str2, String str3, boolean z14) throws IllegalStateException {
        zzv();
        zzw();
        zza(new zzng(this, atomicReference, str, str2, str3, zzc(false), z14));
    }

    public final void zza(zzbl zzblVar, String str) {
        Preconditions.checkNotNull(zzblVar);
        zzv();
        zzw();
        zza(new zznc(this, true, zzc(true), zzh().zza(zzblVar), zzblVar, str));
    }

    public final void zza(com.google.android.gms.internal.measurement.zzdq zzdqVar, zzbl zzblVar, String str) throws IllegalStateException {
        zzv();
        zzw();
        if (zzs().zza(12451000) != 0) {
            zzj().zzr().zza("Not bundling data. Service unavailable or out of date");
            zzs().zza(zzdqVar, new byte[0]);
        } else {
            zza(new zznb(this, zzblVar, str, zzdqVar));
        }
    }

    private final void zza(Runnable runnable) throws IllegalStateException {
        zzv();
        if (zzal()) {
            runnable.run();
        } else {
            if (this.zzf.size() >= 1000) {
                zzj().zzg().zza("Discarding data. Max runnable queue size reached");
                return;
            }
            this.zzf.add(runnable);
            this.zzg.zza(60000L);
            zzag();
        }
    }

    public final void zza(zzfz zzfzVar, AbstractSafeParcelable abstractSafeParcelable, zzp zzpVar) throws Throwable {
        int size;
        long j14;
        long jElapsedRealtime;
        zzv();
        zzw();
        int i14 = 100;
        int i15 = 0;
        for (int i16 = 100; i15 < 1001 && i14 == i16; i16 = 100) {
            ArrayList arrayList = new ArrayList();
            List<AbstractSafeParcelable> listZza = zzh().zza(i16);
            if (listZza != null) {
                arrayList.addAll(listZza);
                size = listZza.size();
            } else {
                size = 0;
            }
            if (abstractSafeParcelable != null && size < i16) {
                arrayList.add(abstractSafeParcelable);
            }
            boolean zZza = zze().zza(zzbn.zzco);
            int size2 = arrayList.size();
            int i17 = 0;
            while (i17 < size2) {
                int i18 = i17 + 1;
                AbstractSafeParcelable abstractSafeParcelable2 = (AbstractSafeParcelable) arrayList.get(i17);
                if (abstractSafeParcelable2 instanceof zzbl) {
                    if (zZza) {
                        try {
                            long jCurrentTimeMillis = this.zzu.zzb().currentTimeMillis();
                            try {
                                jElapsedRealtime = this.zzu.zzb().elapsedRealtime();
                                j14 = jCurrentTimeMillis;
                            } catch (RemoteException e14) {
                                e = e14;
                                jElapsedRealtime = 0;
                                j14 = jCurrentTimeMillis;
                                zzj().zzg().zza("Failed to send event to the service", e);
                                if (!zZza && j14 != 0) {
                                    zzgm.zza(this.zzu).zza(36301, 13, j14, this.zzu.zzb().currentTimeMillis(), (int) (this.zzu.zzb().elapsedRealtime() - jElapsedRealtime));
                                }
                                i17 = i18;
                            }
                        } catch (RemoteException e15) {
                            e = e15;
                            j14 = 0;
                            jElapsedRealtime = 0;
                        }
                    } else {
                        j14 = 0;
                        jElapsedRealtime = 0;
                    }
                    try {
                        zzfzVar.zza((zzbl) abstractSafeParcelable2, zzpVar);
                        if (zZza) {
                            zzj().zzq().zza("Logging telemetry for logEvent from database");
                            zzgm.zza(this.zzu).zza(36301, 0, j14, this.zzu.zzb().currentTimeMillis(), (int) (this.zzu.zzb().elapsedRealtime() - jElapsedRealtime));
                        }
                    } catch (RemoteException e16) {
                        e = e16;
                        zzj().zzg().zza("Failed to send event to the service", e);
                        if (!zZza) {
                        }
                        i17 = i18;
                    }
                } else if (abstractSafeParcelable2 instanceof zzpm) {
                    try {
                        zzfzVar.zza((zzpm) abstractSafeParcelable2, zzpVar);
                    } catch (RemoteException e17) {
                        zzj().zzg().zza("Failed to send user property to the service", e17);
                    }
                } else if (abstractSafeParcelable2 instanceof zzag) {
                    try {
                        zzfzVar.zza((zzag) abstractSafeParcelable2, zzpVar);
                    } catch (RemoteException e18) {
                        zzj().zzg().zza("Failed to send conditional user property to the service", e18);
                    }
                } else {
                    zzj().zzg().zza("Discarding data. Unrecognized parcel type.");
                }
                i17 = i18;
            }
            i15++;
            i14 = size;
        }
    }

    public final void zza(zzag zzagVar) {
        Preconditions.checkNotNull(zzagVar);
        zzv();
        zzw();
        zza(new zznf(this, true, zzc(true), zzh().zza(zzagVar), new zzag(zzagVar), zzagVar));
    }

    public final void zza(boolean z14) {
        zzv();
        zzw();
        if (zzan()) {
            zza(new zznd(this, zzc(false)));
        }
    }

    public final void zza(zzlw zzlwVar) {
        zzv();
        zzw();
        zza(new zzmz(this, zzlwVar));
    }

    public final void zza(Bundle bundle) {
        zzv();
        zzw();
        zza(new zzmy(this, zzc(false), bundle));
    }

    public final void zza(zzfz zzfzVar) throws IllegalStateException {
        zzv();
        Preconditions.checkNotNull(zzfzVar);
        this.zzb = zzfzVar;
        zzar();
        zzaq();
    }

    public final void zza(zzpm zzpmVar) {
        zzv();
        zzw();
        zza(new zzmq(this, zzc(true), zzh().zza(zzpmVar), zzpmVar));
    }

    public final void zza(final zzae zzaeVar) {
        zzv();
        zzw();
        final zzp zzpVarZzc = zzc(true);
        Preconditions.checkNotNull(zzpVarZzc);
        zza(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzmj
            @Override // java.lang.Runnable
            public final void run() throws IllegalStateException {
                zzme.zza(this.zza, zzpVarZzc, zzaeVar);
            }
        });
    }
}
