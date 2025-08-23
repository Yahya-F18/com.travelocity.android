package com.google.android.libraries.places.internal;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
class zzbbv implements zzazo {
    private volatile boolean zza;
    private zzazq zzb;
    private zzazo zzc;
    private zzaxs zzd;
    private zzbbu zzf;
    private long zzg;
    private long zzh;
    private List zze = new ArrayList();
    private List zzi = new ArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0024, code lost:
    
        r0 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002c, code lost:
    
        if (r0.hasNext() == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002e, code lost:
    
        ((java.lang.Runnable) r0.next()).run();
     */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    /* renamed from: zzg, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzo() {
        /*
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L5:
            monitor-enter(r3)
            java.util.List r1 = r3.zze     // Catch: java.lang.Throwable -> L1d
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L1d
            if (r1 == 0) goto L1f
            r0 = 0
            r3.zze = r0     // Catch: java.lang.Throwable -> L1d
            r0 = 1
            r3.zza = r0     // Catch: java.lang.Throwable -> L1d
            com.google.android.libraries.places.internal.zzbbu r0 = r3.zzf     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1d
            if (r0 == 0) goto L1c
            r0.zze()
        L1c:
            return
        L1d:
            r0 = move-exception
            goto L3d
        L1f:
            java.util.List r1 = r3.zze     // Catch: java.lang.Throwable -> L1d
            r3.zze = r0     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1d
            java.util.Iterator r0 = r1.iterator()
        L28:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L38
            java.lang.Object r2 = r0.next()
            java.lang.Runnable r2 = (java.lang.Runnable) r2
            r2.run()
            goto L28
        L38:
            r1.clear()
            r0 = r1
            goto L5
        L3d:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1d
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.places.internal.zzbbv.zzo():void");
    }

    private final void zzh(Runnable runnable) {
        C52609q.m165303x(this.zzb != null, "May only be called after start");
        synchronized (this) {
            try {
                if (this.zza) {
                    runnable.run();
                } else {
                    this.zze.add(runnable);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    private final void zzi(zzazq zzazqVar) {
        Iterator it = this.zzi.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.zzi = null;
        this.zzc.zzf(zzazqVar);
    }

    private final void zzq(zzazo zzazoVar) {
        zzazo zzazoVar2 = this.zzc;
        C52609q.m165305z(zzazoVar2 == null, "realStream already set to %s", zzazoVar2);
        this.zzc = zzazoVar;
        this.zzh = System.nanoTime();
    }

    @Override // com.google.android.libraries.places.internal.zzazo
    public final void zza(zzauj zzaujVar) {
        C52609q.m165303x(this.zzb == null, "May only be called before start");
        this.zzi.add(new zzbbk(this, zzaujVar));
    }

    @Override // com.google.android.libraries.places.internal.zzazo
    public final zzatc zzam() {
        throw null;
    }

    @Override // com.google.android.libraries.places.internal.zzazo
    public final void zzb(int i14) {
        C52609q.m165303x(this.zzb == null, "May only be called before start");
        this.zzi.add(new zzbbj(this, i14));
    }

    @Override // com.google.android.libraries.places.internal.zzazo
    public final void zzc(int i14) {
        C52609q.m165303x(this.zzb == null, "May only be called before start");
        this.zzi.add(new zzbbi(this, i14));
    }

    @Override // com.google.android.libraries.places.internal.zzazo
    public final void zzd(zzaum zzaumVar) {
        C52609q.m165303x(this.zzb == null, "May only be called before start");
        C52609q.m165297r(zzaumVar, "decompressorRegistry");
        this.zzi.add(new zzbbh(this, zzaumVar));
    }

    @Override // com.google.android.libraries.places.internal.zzazo
    public final void zzf(zzazq zzazqVar) {
        zzaxs zzaxsVar;
        boolean z14;
        C52609q.m165297r(zzazqVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        C52609q.m165303x(this.zzb == null, "already started");
        synchronized (this) {
            try {
                zzaxsVar = this.zzd;
                z14 = this.zza;
                if (!z14) {
                    zzbbu zzbbuVar = new zzbbu(zzazqVar);
                    this.zzf = zzbbuVar;
                    zzazqVar = zzbbuVar;
                }
                this.zzb = zzazqVar;
                this.zzg = System.nanoTime();
            } catch (Throwable th4) {
                throw th4;
            }
        }
        if (zzaxsVar != null) {
            zzazqVar.zzc(zzaxsVar, zzazp.PROCESSED, new zzawq());
        } else if (z14) {
            zzi(zzazqVar);
        }
    }

    public final Runnable zzj(zzazo zzazoVar) {
        synchronized (this) {
            try {
                if (this.zzc == null) {
                    zzq((zzazo) C52609q.m165297r(zzazoVar, "stream"));
                    zzazq zzazqVar = this.zzb;
                    if (zzazqVar == null) {
                        this.zze = null;
                        this.zza = true;
                    }
                    if (zzazqVar != null) {
                        zzi(zzazqVar);
                        return new zzbbl(this);
                    }
                }
            } finally {
            }
        }
        return null;
    }

    @Override // com.google.android.libraries.places.internal.zzazo
    public final void zzk() {
        C52609q.m165303x(this.zzb != null, "May only be called after start");
        zzh(new zzbbp(this));
    }

    @Override // com.google.android.libraries.places.internal.zzazo
    public void zzl(zzaxs zzaxsVar) {
        boolean z14 = false;
        C52609q.m165303x(this.zzb != null, "May only be called after start");
        C52609q.m165297r(zzaxsVar, "reason");
        synchronized (this) {
            try {
                if (this.zzc == null) {
                    zzq(zzbgn.zza);
                    this.zzd = zzaxsVar;
                } else {
                    z14 = true;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        if (z14) {
            zzh(new zzbbo(this, zzaxsVar));
            return;
        }
        zzo();
        zze(zzaxsVar);
        this.zzb.zzc(zzaxsVar, zzazp.PROCESSED, new zzawq());
    }

    @Override // com.google.android.libraries.places.internal.zzbjz
    public final boolean zzm() {
        if (this.zza) {
            return this.zzc.zzm();
        }
        return false;
    }

    @Override // com.google.android.libraries.places.internal.zzazo
    public void zzn(zzbdg zzbdgVar) {
        synchronized (this) {
            try {
                if (this.zzb == null) {
                    return;
                }
                if (this.zzc != null) {
                    zzbdgVar.zzb("buffered_nanos", Long.valueOf(this.zzh - this.zzg));
                    this.zzc.zzn(zzbdgVar);
                } else {
                    zzbdgVar.zzb("buffered_nanos", Long.valueOf(System.nanoTime() - this.zzg));
                    zzbdgVar.zza("waiting_for_connection");
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public final /* synthetic */ zzazo zzp() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzbjz
    public final void zzr() {
        C52609q.m165303x(this.zzb == null, "May only be called before start");
        this.zzi.add(new zzbbf(this));
    }

    @Override // com.google.android.libraries.places.internal.zzbjz
    public final void zzs(int i14) {
        C52609q.m165303x(this.zzb != null, "May only be called after start");
        if (this.zza) {
            this.zzc.zzs(2);
        } else {
            zzh(new zzbbe(this, 2));
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbjz
    public final void zzt(InputStream inputStream) {
        C52609q.m165303x(this.zzb != null, "May only be called after start");
        C52609q.m165297r(inputStream, GrowthMobileProviderImpl.MESSAGE);
        if (this.zza) {
            this.zzc.zzt(inputStream);
        } else {
            zzh(new zzbbm(this, inputStream));
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbjz
    public final void zzu() {
        C52609q.m165303x(this.zzb != null, "May only be called after start");
        if (this.zza) {
            this.zzc.zzu();
        } else {
            zzh(new zzbbn(this));
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbjz
    public final void zzv(zzatx zzatxVar) {
        C52609q.m165303x(this.zzb == null, "May only be called before start");
        C52609q.m165297r(zzatxVar, "compressor");
        this.zzi.add(new zzbbg(this, zzatxVar));
    }

    public void zze(zzaxs zzaxsVar) {
    }
}
