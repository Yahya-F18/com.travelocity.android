package com.google.android.libraries.places.internal;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
abstract class zzbjd implements zzazo {
    private static final Random zzD;
    private static final zzaxs zza;
    static final zzawm zze;
    static final zzawm zzf;
    private long zzA;
    private zzaxs zzB;
    private boolean zzC;
    private final zzawu zzb;
    private final Executor zzc;
    private final ScheduledExecutorService zzg;
    private final zzawq zzh;
    private final zzbje zzi;
    private final zzbdb zzj;
    private final boolean zzk;
    private final zzbim zzm;
    private final long zzn;
    private final long zzo;
    private final zzbjc zzp;
    private zzbiq zzv;
    private long zzw;
    private zzazq zzx;
    private zzbin zzy;
    private zzbin zzz;
    private final Executor zzd = new zzaya(new zzbhu(this));
    private final Object zzl = new Object();
    private final zzbdg zzq = new zzbdg();
    private volatile zzbis zzr = new zzbis(new ArrayList(8), Collections.EMPTY_LIST, null, null, false, false, false, 0);
    private final AtomicBoolean zzs = new AtomicBoolean();
    private final AtomicInteger zzt = new AtomicInteger();
    private final AtomicInteger zzu = new AtomicInteger();

    static {
        zzawl zzawlVar = zzawq.zza;
        zze = zzawm.zzc("grpc-previous-rpc-attempts", zzawlVar);
        zzf = zzawm.zzc("grpc-retry-pushback-ms", zzawlVar);
        zza = zzaxs.zzb.zze("Stream thrown away because RetriableStream committed");
        zzD = new Random();
    }

    public zzbjd(zzawu zzawuVar, zzawq zzawqVar, zzbim zzbimVar, long j14, long j15, Executor executor, ScheduledExecutorService scheduledExecutorService, zzbje zzbjeVar, zzbdb zzbdbVar, zzbjc zzbjcVar) {
        this.zzb = zzawuVar;
        this.zzm = zzbimVar;
        this.zzn = j14;
        this.zzo = j15;
        this.zzc = executor;
        this.zzg = scheduledExecutorService;
        this.zzh = zzawqVar;
        this.zzi = zzbjeVar;
        if (zzbjeVar != null) {
            this.zzA = zzbjeVar.zzb;
        }
        this.zzj = zzbdbVar;
        C52609q.m165284e(zzbjeVar == null || zzbdbVar == null, "Should not provide both retryPolicy and hedgingPolicy");
        this.zzk = zzbdbVar != null;
        this.zzp = zzbjcVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzaf, reason: merged with bridge method [inline-methods] */
    public final Runnable zzj(zzbjb zzbjbVar) {
        List list;
        Collection collectionSingleton;
        boolean z14;
        Future future;
        Future future2;
        synchronized (this.zzl) {
            try {
                if (this.zzr.zzf != null) {
                    return null;
                }
                Collection collection = this.zzr.zzc;
                zzbis zzbisVar = this.zzr;
                C52609q.m165303x(zzbisVar.zzf == null, "Already committed");
                List list2 = zzbisVar.zzb;
                if (zzbisVar.zzc.contains(zzbjbVar)) {
                    list = null;
                    collectionSingleton = Collections.singleton(zzbjbVar);
                    z14 = true;
                } else {
                    list = list2;
                    collectionSingleton = Collections.EMPTY_LIST;
                    z14 = false;
                }
                this.zzr = new zzbis(list, collectionSingleton, zzbisVar.zzd, zzbjbVar, zzbisVar.zzg, z14, zzbisVar.zzh, zzbisVar.zze);
                this.zzm.zza(-this.zzw);
                zzbin zzbinVar = this.zzy;
                boolean z15 = zzbinVar != null ? zzbinVar.zzc : false;
                if (zzbinVar != null) {
                    Future futureZzb = zzbinVar.zzb();
                    this.zzy = null;
                    future = futureZzb;
                } else {
                    future = null;
                }
                zzbin zzbinVar2 = this.zzz;
                if (zzbinVar2 != null) {
                    Future futureZzb2 = zzbinVar2.zzb();
                    this.zzz = null;
                    future2 = futureZzb2;
                } else {
                    future2 = null;
                }
                return new zzbhw(this, collection, zzbjbVar, future, z15, future2);
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzag, reason: merged with bridge method [inline-methods] */
    public final zzbjb zzp(int i14, boolean z14) {
        int i15;
        do {
            i15 = this.zzu.get();
            if (i15 < 0) {
                return null;
            }
        } while (!this.zzu.compareAndSet(i15, i15 + 1));
        zzbjb zzbjbVar = new zzbjb(i14);
        zzbih zzbihVar = new zzbih(this, new zzbil(this, zzbjbVar));
        zzawq zzawqVar = this.zzh;
        zzawq zzawqVar2 = new zzawq();
        zzawqVar2.zzf(zzawqVar);
        if (i14 > 0) {
            zzawqVar2.zzc(zze, String.valueOf(i14));
        }
        zzbjbVar.zza = zzh(zzawqVar2, zzbihVar, i14, z14);
        return zzbjbVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0037, code lost:
    
        if (r1 == null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0039, code lost:
    
        r9 = (com.google.android.libraries.places.internal.zzaya) r9.zzd;
        r9.zzb(r1);
        r9.zza();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0043, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0044, code lost:
    
        if (r4 != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0046, code lost:
    
        r10.zza.zzf(new com.google.android.libraries.places.internal.zzbja(r9, r10));
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0050, code lost:
    
        r0 = r10.zza;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0056, code lost:
    
        if (r9.zzr.zzf != r10) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0058, code lost:
    
        r9 = r9.zzB;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005b, code lost:
    
        r9 = com.google.android.libraries.places.internal.zzbjd.zza;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005d, code lost:
    
        r0.zzl(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0060, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x008e, code lost:
    
        r2 = r3.size();
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0093, code lost:
    
        if (r5 >= r2) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0095, code lost:
    
        r6 = (com.google.android.libraries.places.internal.zzbik) r3.get(r5);
        r6.zza(r10);
        r4 = r4 | (r6 instanceof com.google.android.libraries.places.internal.zzbir);
        r6 = r9.zzr;
        r8 = r6.zzf;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a5, code lost:
    
        if (r8 == null) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a7, code lost:
    
        if (r8 != r10) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a9, code lost:
    
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ad, code lost:
    
        if (r6.zzg == false) goto L62;
     */
    /* renamed from: zzah, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzq(com.google.android.libraries.places.internal.zzbjb r10) {
        /*
            r9 = this;
            r0 = 0
            r1 = 0
            r2 = r0
            r4 = r2
            r3 = r1
        L5:
            java.lang.Object r5 = r9.zzl
            monitor-enter(r5)
            com.google.android.libraries.places.internal.zzbis r6 = r9.zzr     // Catch: java.lang.Throwable -> L12
            com.google.android.libraries.places.internal.zzbjb r7 = r6.zzf     // Catch: java.lang.Throwable -> L12
            if (r7 == 0) goto L15
            if (r7 == r10) goto L15
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
            goto L37
        L12:
            r9 = move-exception
            goto Lb2
        L15:
            boolean r7 = r6.zzg     // Catch: java.lang.Throwable -> L12
            if (r7 == 0) goto L1b
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
            goto L37
        L1b:
            java.util.List r7 = r6.zzb     // Catch: java.lang.Throwable -> L12
            int r7 = r7.size()     // Catch: java.lang.Throwable -> L12
            if (r2 != r7) goto L61
            com.google.android.libraries.places.internal.zzbis r0 = r6.zza(r10)     // Catch: java.lang.Throwable -> L12
            r9.zzr = r0     // Catch: java.lang.Throwable -> L12
            boolean r0 = r9.zzm()     // Catch: java.lang.Throwable -> L12
            if (r0 != 0) goto L31
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
            return
        L31:
            com.google.android.libraries.places.internal.zzbii r1 = new com.google.android.libraries.places.internal.zzbii     // Catch: java.lang.Throwable -> L12
            r1.<init>(r9)     // Catch: java.lang.Throwable -> L12
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
        L37:
            if (r1 == 0) goto L44
            java.util.concurrent.Executor r9 = r9.zzd
            com.google.android.libraries.places.internal.zzaya r9 = (com.google.android.libraries.places.internal.zzaya) r9
            r9.zzb(r1)
            r9.zza()
            return
        L44:
            if (r4 != 0) goto L50
            com.google.android.libraries.places.internal.zzazo r0 = r10.zza
            com.google.android.libraries.places.internal.zzbja r1 = new com.google.android.libraries.places.internal.zzbja
            r1.<init>(r9, r10)
            r0.zzf(r1)
        L50:
            com.google.android.libraries.places.internal.zzazo r0 = r10.zza
            com.google.android.libraries.places.internal.zzbis r1 = r9.zzr
            com.google.android.libraries.places.internal.zzbjb r1 = r1.zzf
            if (r1 != r10) goto L5b
            com.google.android.libraries.places.internal.zzaxs r9 = r9.zzB
            goto L5d
        L5b:
            com.google.android.libraries.places.internal.zzaxs r9 = com.google.android.libraries.places.internal.zzbjd.zza
        L5d:
            r0.zzl(r9)
            return
        L61:
            boolean r7 = r10.zzb     // Catch: java.lang.Throwable -> L12
            if (r7 == 0) goto L67
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
            return
        L67:
            int r7 = r2 + 128
            java.util.List r8 = r6.zzb     // Catch: java.lang.Throwable -> L12
            int r8 = r8.size()     // Catch: java.lang.Throwable -> L12
            int r7 = java.lang.Math.min(r7, r8)     // Catch: java.lang.Throwable -> L12
            if (r3 != 0) goto L81
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L12
            java.util.List r6 = r6.zzb     // Catch: java.lang.Throwable -> L12
            java.util.List r2 = r6.subList(r2, r7)     // Catch: java.lang.Throwable -> L12
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L12
            goto L8d
        L81:
            r3.clear()     // Catch: java.lang.Throwable -> L12
            java.util.List r6 = r6.zzb     // Catch: java.lang.Throwable -> L12
            java.util.List r2 = r6.subList(r2, r7)     // Catch: java.lang.Throwable -> L12
            r3.addAll(r2)     // Catch: java.lang.Throwable -> L12
        L8d:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
            int r2 = r3.size()
            r5 = r0
        L93:
            if (r5 >= r2) goto Laf
            java.lang.Object r6 = r3.get(r5)
            com.google.android.libraries.places.internal.zzbik r6 = (com.google.android.libraries.places.internal.zzbik) r6
            r6.zza(r10)
            boolean r6 = r6 instanceof com.google.android.libraries.places.internal.zzbir
            r4 = r4 | r6
            com.google.android.libraries.places.internal.zzbis r6 = r9.zzr
            com.google.android.libraries.places.internal.zzbjb r8 = r6.zzf
            if (r8 == 0) goto La9
            if (r8 != r10) goto Laf
        La9:
            boolean r6 = r6.zzg
            int r5 = r5 + 1
            if (r6 == 0) goto L93
        Laf:
            r2 = r7
            goto L5
        Lb2:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.places.internal.zzbjd.zzq(com.google.android.libraries.places.internal.zzbjb):void");
    }

    private final void zzai(zzbik zzbikVar) {
        Collection collection;
        synchronized (this.zzl) {
            try {
                if (!this.zzr.zza) {
                    this.zzr.zzb.add(zzbikVar);
                }
                collection = this.zzr.zzc;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            zzbikVar.zza((zzbjb) it.next());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzaj, reason: merged with bridge method [inline-methods] */
    public final boolean zzy(zzbis zzbisVar) {
        return zzbisVar.zzf == null && zzbisVar.zze < this.zzj.zza && !zzbisVar.zzh;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzak, reason: merged with bridge method [inline-methods] */
    public final void zzz() {
        Future future;
        synchronized (this.zzl) {
            try {
                zzbin zzbinVar = this.zzz;
                future = null;
                if (zzbinVar != null) {
                    Future futureZzb = zzbinVar.zzb();
                    this.zzz = null;
                    future = futureZzb;
                }
                this.zzr = this.zzr.zzb();
            } catch (Throwable th4) {
                throw th4;
            }
        }
        if (future != null) {
            future.cancel(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzal, reason: merged with bridge method [inline-methods] */
    public final void zzA(zzaxs zzaxsVar, zzazp zzazpVar, zzawq zzawqVar) {
        this.zzv = new zzbiq(zzaxsVar, zzazpVar, zzawqVar);
        if (this.zzu.addAndGet(Integer.MIN_VALUE) == Integer.MIN_VALUE) {
            zzaya zzayaVar = (zzaya) this.zzd;
            zzayaVar.zzb(new zzbij(this, zzaxsVar, zzazpVar, zzawqVar));
            zzayaVar.zza();
        }
    }

    public final /* synthetic */ zzawu zzC() {
        return this.zzb;
    }

    public final /* synthetic */ Executor zzD() {
        return this.zzc;
    }

    public final /* synthetic */ Executor zzE() {
        return this.zzd;
    }

    public final /* synthetic */ ScheduledExecutorService zzF() {
        return this.zzg;
    }

    public final /* synthetic */ zzbje zzG() {
        return this.zzi;
    }

    public final /* synthetic */ zzbdb zzH() {
        return this.zzj;
    }

    public final /* synthetic */ boolean zzI() {
        return this.zzk;
    }

    public final /* synthetic */ Object zzJ() {
        return this.zzl;
    }

    public final /* synthetic */ zzbim zzK() {
        return this.zzm;
    }

    public final /* synthetic */ long zzL() {
        return this.zzn;
    }

    public final /* synthetic */ long zzM() {
        return this.zzo;
    }

    public final /* synthetic */ zzbjc zzN() {
        return this.zzp;
    }

    public final /* synthetic */ zzbdg zzO() {
        return this.zzq;
    }

    public final /* synthetic */ zzbis zzP() {
        return this.zzr;
    }

    public final /* synthetic */ void zzQ(zzbis zzbisVar) {
        this.zzr = zzbisVar;
    }

    public final /* synthetic */ AtomicBoolean zzR() {
        return this.zzs;
    }

    public final /* synthetic */ AtomicInteger zzS() {
        return this.zzt;
    }

    public final /* synthetic */ AtomicInteger zzT() {
        return this.zzu;
    }

    public final /* synthetic */ zzbiq zzU() {
        return this.zzv;
    }

    public final /* synthetic */ long zzV() {
        return this.zzw;
    }

    public final /* synthetic */ void zzW(long j14) {
        this.zzw = j14;
    }

    public final /* synthetic */ zzazq zzX() {
        return this.zzx;
    }

    public final /* synthetic */ void zzY(zzbin zzbinVar) {
        this.zzy = zzbinVar;
    }

    public final /* synthetic */ void zzZ(zzbin zzbinVar) {
        this.zzz = zzbinVar;
    }

    @Override // com.google.android.libraries.places.internal.zzazo
    public final void zza(zzauj zzaujVar) {
        zzai(new zzbhy(this, zzaujVar));
    }

    public final /* synthetic */ long zzaa() {
        return this.zzA;
    }

    public final /* synthetic */ void zzab(long j14) {
        this.zzA = j14;
    }

    public final /* synthetic */ boolean zzac() {
        return this.zzC;
    }

    public final /* synthetic */ void zzad(boolean z14) {
        this.zzC = true;
    }

    @Override // com.google.android.libraries.places.internal.zzazo
    public final zzatc zzam() {
        throw null;
    }

    @Override // com.google.android.libraries.places.internal.zzazo
    public final void zzb(int i14) {
        zzai(new zzbid(this, i14));
    }

    @Override // com.google.android.libraries.places.internal.zzazo
    public final void zzc(int i14) {
        zzai(new zzbic(this, i14));
    }

    @Override // com.google.android.libraries.places.internal.zzazo
    public final void zzd(zzaum zzaumVar) {
        zzai(new zzbhz(this, zzaumVar));
    }

    public abstract zzaxs zze();

    @Override // com.google.android.libraries.places.internal.zzazo
    public final void zzf(zzazq zzazqVar) {
        zzbin zzbinVar;
        zzbjc zzbjcVar;
        this.zzx = zzazqVar;
        zzaxs zzaxsVarZze = zze();
        if (zzaxsVarZze != null) {
            zzl(zzaxsVarZze);
            return;
        }
        synchronized (this.zzl) {
            this.zzr.zzb.add(new zzbir(this));
        }
        zzbjb zzbjbVarZzp = zzp(0, false);
        if (zzbjbVarZzp == null) {
            return;
        }
        if (this.zzk) {
            synchronized (this.zzl) {
                try {
                    this.zzr = this.zzr.zzc(zzbjbVarZzp);
                    zzbinVar = null;
                    if (zzy(this.zzr) && ((zzbjcVar = this.zzp) == null || zzbjcVar.zza())) {
                        zzbinVar = new zzbin(this.zzl);
                        this.zzz = zzbinVar;
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            if (zzbinVar != null) {
                zzbinVar.zza(this.zzg.schedule(new zzbip(this, zzbinVar), this.zzj.zzb, TimeUnit.NANOSECONDS));
            }
        }
        zzq(zzbjbVarZzp);
    }

    public abstract void zzg();

    public abstract zzazo zzh(zzawq zzawqVar, zzatp zzatpVar, int i14, boolean z14);

    public final void zzi(Object obj) {
        zzbis zzbisVar = this.zzr;
        if (zzbisVar.zza) {
            zzbisVar.zzf.zza.zzt(this.zzb.zze(obj));
        } else {
            zzai(new zzbig(this, obj));
        }
    }

    @Override // com.google.android.libraries.places.internal.zzazo
    public final void zzk() {
        zzai(new zzbib(this));
    }

    @Override // com.google.android.libraries.places.internal.zzazo
    public final void zzl(zzaxs zzaxsVar) {
        zzbjb zzbjbVar;
        zzbjb zzbjbVar2 = new zzbjb(0);
        zzbjbVar2.zza = new zzbgn();
        Runnable runnableZzj = zzj(zzbjbVar2);
        if (runnableZzj != null) {
            synchronized (this.zzl) {
                this.zzr = this.zzr.zza(zzbjbVar2);
            }
            runnableZzj.run();
            zzA(zzaxsVar, zzazp.PROCESSED, new zzawq());
            return;
        }
        synchronized (this.zzl) {
            try {
                if (this.zzr.zzc.contains(this.zzr.zzf)) {
                    zzbjbVar = this.zzr.zzf;
                } else {
                    this.zzB = zzaxsVar;
                    zzbjbVar = null;
                }
                zzbis zzbisVar = this.zzr;
                this.zzr = new zzbis(zzbisVar.zzb, zzbisVar.zzc, zzbisVar.zzd, zzbisVar.zzf, true, zzbisVar.zza, zzbisVar.zzh, zzbisVar.zze);
            } catch (Throwable th4) {
                throw th4;
            }
        }
        if (zzbjbVar != null) {
            zzbjbVar.zza.zzl(zzaxsVar);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbjz
    public final boolean zzm() {
        Iterator it = this.zzr.zzc.iterator();
        while (it.hasNext()) {
            if (((zzbjb) it.next()).zza.zzm()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.places.internal.zzazo
    public final void zzn(zzbdg zzbdgVar) {
        zzbis zzbisVar;
        synchronized (this.zzl) {
            zzbdgVar.zzb("closed", this.zzq);
            zzbisVar = this.zzr;
        }
        if (zzbisVar.zzf != null) {
            zzbdg zzbdgVar2 = new zzbdg();
            zzbisVar.zzf.zza.zzn(zzbdgVar2);
            zzbdgVar.zzb("committed", zzbdgVar2);
            return;
        }
        zzbdg zzbdgVar3 = new zzbdg();
        for (zzbjb zzbjbVar : zzbisVar.zzc) {
            zzbdg zzbdgVar4 = new zzbdg();
            zzbjbVar.zza.zzn(zzbdgVar4);
            zzbdgVar3.zza(zzbdgVar4);
        }
        zzbdgVar.zzb("open", zzbdgVar3);
    }

    public final /* synthetic */ void zzo(zzbjb zzbjbVar) {
        Runnable runnableZzj = zzj(zzbjbVar);
        if (runnableZzj != null) {
            this.zzc.execute(runnableZzj);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbjz
    public final void zzr() {
        zzai(new zzbie(this));
    }

    @Override // com.google.android.libraries.places.internal.zzbjz
    public final void zzs(int i14) {
        zzbis zzbisVar = this.zzr;
        if (zzbisVar.zza) {
            zzbisVar.zzf.zza.zzs(2);
        } else {
            zzai(new zzbif(this, 2));
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbjz
    public final void zzt(InputStream inputStream) {
        throw new IllegalStateException("RetriableStream.writeMessage() should not be called directly");
    }

    @Override // com.google.android.libraries.places.internal.zzbjz
    public final void zzu() {
        zzbis zzbisVar = this.zzr;
        if (zzbisVar.zza) {
            zzbisVar.zzf.zza.zzu();
        } else {
            zzai(new zzbia(this));
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbjz
    public final void zzv(zzatx zzatxVar) {
        zzai(new zzbhx(this, zzatxVar));
    }

    public final /* synthetic */ void zzx(Integer num) {
        if (num == null) {
            return;
        }
        if (num.intValue() < 0) {
            zzz();
            return;
        }
        synchronized (this.zzl) {
            try {
                zzbin zzbinVar = this.zzz;
                if (zzbinVar == null) {
                    return;
                }
                Future futureZzb = zzbinVar.zzb();
                zzbin zzbinVar2 = new zzbin(this.zzl);
                this.zzz = zzbinVar2;
                if (futureZzb != null) {
                    futureZzb.cancel(false);
                }
                zzbinVar2.zza(this.zzg.schedule(new zzbip(this, zzbinVar2), num.intValue(), TimeUnit.MILLISECONDS));
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
