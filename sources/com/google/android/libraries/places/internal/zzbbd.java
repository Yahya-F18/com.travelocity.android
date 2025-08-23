package com.google.android.libraries.places.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbbd implements zzbge {
    private final Executor zzc;
    private final zzaya zzd;
    private Runnable zze;
    private Runnable zzf;
    private Runnable zzg;
    private zzbgd zzh;
    private final zzavg zza = zzavg.zza(zzbbd.class, null);
    private final Object zzb = new Object();
    private Collection zzi = new LinkedHashSet();
    private volatile zzbbc zzj = new zzbbc(null, null, null);

    public zzbbd(Executor executor, zzaya zzayaVar) {
        this.zzc = executor;
        this.zzd = zzayaVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbge
    public final Runnable zzap(zzbgd zzbgdVar) {
        this.zzh = zzbgdVar;
        this.zze = new zzbax(this, zzbgdVar);
        this.zzf = new zzbay(this, zzbgdVar);
        this.zzg = new zzbaz(this, zzbgdVar);
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0044, code lost:
    
        r3 = new com.google.android.libraries.places.internal.zzbbb(r2, r0, r6, null);
        r2.zzi.add(r3);
        r5 = r2.zzb;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0051, code lost:
    
        monitor-enter(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0052, code lost:
    
        r0 = r2.zzi.size();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0058, code lost:
    
        monitor-exit(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005a, code lost:
    
        if (r0 != 1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005c, code lost:
    
        r2.zzd.zzb(r2.zze);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0066, code lost:
    
        r5 = r6.length;
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0068, code lost:
    
        if (r0 >= r5) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006a, code lost:
    
        r1 = r6[r0];
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0070, code lost:
    
        r2.zzd.zza();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0075, code lost:
    
        return r3;
     */
    @Override // com.google.android.libraries.places.internal.zzazr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.libraries.places.internal.zzazo zzb(com.google.android.libraries.places.internal.zzawu r3, com.google.android.libraries.places.internal.zzawq r4, com.google.android.libraries.places.internal.zzatg r5, com.google.android.libraries.places.internal.zzats[] r6) {
        /*
            r2 = this;
            com.google.android.libraries.places.internal.zzbhi r0 = new com.google.android.libraries.places.internal.zzbhi     // Catch: java.lang.Throwable -> L18
            com.google.android.libraries.places.internal.zzbgp r1 = new com.google.android.libraries.places.internal.zzbgp     // Catch: java.lang.Throwable -> L18
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L18
            r0.<init>(r3, r4, r5, r1)     // Catch: java.lang.Throwable -> L18
            com.google.android.libraries.places.internal.zzbbc r3 = r2.zzj     // Catch: java.lang.Throwable -> L18
        Lc:
            com.google.android.libraries.places.internal.zzaxs r4 = r3.zzb     // Catch: java.lang.Throwable -> L18
            if (r4 == 0) goto L1a
            com.google.android.libraries.places.internal.zzbck r3 = new com.google.android.libraries.places.internal.zzbck     // Catch: java.lang.Throwable -> L18
            com.google.android.libraries.places.internal.zzazp r5 = com.google.android.libraries.places.internal.zzazp.PROCESSED     // Catch: java.lang.Throwable -> L18
            r3.<init>(r4, r5, r6)     // Catch: java.lang.Throwable -> L18
            goto L70
        L18:
            r3 = move-exception
            goto L7e
        L1a:
            com.google.android.libraries.places.internal.zzavz r4 = r3.zza     // Catch: java.lang.Throwable -> L18
            if (r4 == 0) goto L3d
            com.google.android.libraries.places.internal.zzavu r4 = r4.zza(r0)     // Catch: java.lang.Throwable -> L18
            boolean r1 = r5.zzk()     // Catch: java.lang.Throwable -> L18
            com.google.android.libraries.places.internal.zzazr r4 = com.google.android.libraries.places.internal.zzbda.zze(r4, r1)     // Catch: java.lang.Throwable -> L18
            if (r4 == 0) goto L3d
            com.google.android.libraries.places.internal.zzawu r3 = r0.zzc()     // Catch: java.lang.Throwable -> L18
            com.google.android.libraries.places.internal.zzawq r5 = r0.zzb()     // Catch: java.lang.Throwable -> L18
            com.google.android.libraries.places.internal.zzatg r0 = r0.zza()     // Catch: java.lang.Throwable -> L18
            com.google.android.libraries.places.internal.zzazo r3 = r4.zzb(r3, r5, r0, r6)     // Catch: java.lang.Throwable -> L18
            goto L70
        L3d:
            java.lang.Object r4 = r2.zzb     // Catch: java.lang.Throwable -> L18
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L18
            com.google.android.libraries.places.internal.zzbbc r1 = r2.zzj     // Catch: java.lang.Throwable -> L64
            if (r3 != r1) goto L79
            com.google.android.libraries.places.internal.zzbbb r3 = new com.google.android.libraries.places.internal.zzbbb     // Catch: java.lang.Throwable -> L64
            r5 = 0
            r3.<init>(r2, r0, r6, r5)     // Catch: java.lang.Throwable -> L64
            java.util.Collection r5 = r2.zzi     // Catch: java.lang.Throwable -> L64
            r5.add(r3)     // Catch: java.lang.Throwable -> L64
            java.lang.Object r5 = r2.zzb     // Catch: java.lang.Throwable -> L64
            monitor-enter(r5)     // Catch: java.lang.Throwable -> L64
            java.util.Collection r0 = r2.zzi     // Catch: java.lang.Throwable -> L76
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L76
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L76
            r5 = 1
            if (r0 != r5) goto L66
            com.google.android.libraries.places.internal.zzaya r5 = r2.zzd     // Catch: java.lang.Throwable -> L64
            java.lang.Runnable r0 = r2.zze     // Catch: java.lang.Throwable -> L64
            r5.zzb(r0)     // Catch: java.lang.Throwable -> L64
            goto L66
        L64:
            r3 = move-exception
            goto L7c
        L66:
            int r5 = r6.length     // Catch: java.lang.Throwable -> L64
            r0 = 0
        L68:
            if (r0 >= r5) goto L6f
            r1 = r6[r0]     // Catch: java.lang.Throwable -> L64
            int r0 = r0 + 1
            goto L68
        L6f:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L64
        L70:
            com.google.android.libraries.places.internal.zzaya r2 = r2.zzd
            r2.zza()
            return r3
        L76:
            r3 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L76
            throw r3     // Catch: java.lang.Throwable -> L64
        L79:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L64
            r3 = r1
            goto Lc
        L7c:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L64
            throw r3     // Catch: java.lang.Throwable -> L18
        L7e:
            com.google.android.libraries.places.internal.zzaya r2 = r2.zzd
            r2.zza()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.places.internal.zzbbd.zzb(com.google.android.libraries.places.internal.zzawu, com.google.android.libraries.places.internal.zzawq, com.google.android.libraries.places.internal.zzatg, com.google.android.libraries.places.internal.zzats[]):com.google.android.libraries.places.internal.zzazo");
    }

    @Override // com.google.android.libraries.places.internal.zzavl
    public final zzavg zzc() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzbge
    public final void zzd(zzaxs zzaxsVar) {
        Runnable runnable;
        synchronized (this.zzb) {
            try {
                if (this.zzj.zzb != null) {
                    return;
                }
                this.zzj = this.zzj.zzb(zzaxsVar);
                this.zzd.zzb(new zzbba(this, zzaxsVar));
                if (!zzf() && (runnable = this.zzg) != null) {
                    this.zzd.zzb(runnable);
                    this.zzg = null;
                }
                this.zzd.zza();
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbge
    public final void zze(zzaxs zzaxsVar) {
        Collection<zzbbb> collection;
        Runnable runnable;
        zzd(zzaxsVar);
        synchronized (this.zzb) {
            try {
                collection = this.zzi;
                runnable = this.zzg;
                this.zzg = null;
                if (!collection.isEmpty()) {
                    this.zzi = Collections.EMPTY_LIST;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        if (runnable != null) {
            for (zzbbb zzbbbVar : collection) {
                Runnable runnableZzj = zzbbbVar.zzj(new zzbck(zzaxsVar, zzazp.REFUSED, zzbbbVar.zzi()));
                if (runnableZzj != null) {
                    ((zzbbl) runnableZzj).zza.zzo();
                }
            }
            zzaya zzayaVar = this.zzd;
            zzayaVar.zzb(runnable);
            zzayaVar.zza();
        }
    }

    public final boolean zzf() {
        boolean z14;
        synchronized (this.zzb) {
            z14 = !this.zzi.isEmpty();
        }
        return z14;
    }

    public final void zzg(zzavz zzavzVar) {
        Runnable runnable;
        synchronized (this.zzb) {
            this.zzj = this.zzj.zza(zzavzVar);
            if (zzavzVar != null && zzf()) {
                ArrayList arrayList = new ArrayList(this.zzi);
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                for (int i14 = 0; i14 < size; i14++) {
                    zzbbb zzbbbVar = (zzbbb) arrayList.get(i14);
                    zzavu zzavuVarZza = zzavzVar.zza(zzbbbVar.zzh());
                    zzatg zzatgVarZza = zzbbbVar.zzh().zza();
                    zzazr zzazrVarZze = zzbda.zze(zzavuVarZza, zzatgVarZza.zzk());
                    if (zzazrVarZze != null) {
                        Executor executorZzj = this.zzc;
                        if (zzatgVarZza.zzj() != null) {
                            executorZzj = zzatgVarZza.zzj();
                        }
                        Runnable runnableZzg = zzbbbVar.zzg(zzazrVarZze);
                        if (runnableZzg != null) {
                            executorZzj.execute(runnableZzg);
                        }
                        arrayList2.add(zzbbbVar);
                    }
                }
                synchronized (this.zzb) {
                    try {
                        if (zzf()) {
                            this.zzi.removeAll(arrayList2);
                            if (this.zzi.isEmpty()) {
                                this.zzi = new LinkedHashSet();
                            }
                            if (!zzf()) {
                                this.zzd.zzb(this.zzf);
                                if (this.zzj.zzb != null && (runnable = this.zzg) != null) {
                                    this.zzd.zzb(runnable);
                                    this.zzg = null;
                                }
                            }
                            this.zzd.zza();
                        }
                    } finally {
                    }
                }
            }
        }
    }

    public final /* synthetic */ Object zzh() {
        return this.zzb;
    }

    public final /* synthetic */ zzaya zzi() {
        return this.zzd;
    }

    public final /* synthetic */ Runnable zzj() {
        return this.zzf;
    }

    public final /* synthetic */ Runnable zzk() {
        return this.zzg;
    }

    public final /* synthetic */ void zzl(Runnable runnable) {
        this.zzg = null;
    }

    public final /* synthetic */ zzbgd zzm() {
        return this.zzh;
    }

    public final /* synthetic */ Collection zzn() {
        return this.zzi;
    }

    public final /* synthetic */ zzbbc zzo() {
        return this.zzj;
    }
}
