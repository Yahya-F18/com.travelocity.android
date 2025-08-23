package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbio implements Runnable {
    final /* synthetic */ zzbjb zza;
    final /* synthetic */ zzbip zzb;

    public zzbio(zzbip zzbipVar, zzbjb zzbjbVar) {
        this.zza = zzbjbVar;
        this.zzb = zzbipVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005b A[Catch: all -> 0x0047, TryCatch #0 {all -> 0x0047, blocks: (B:4:0x0009, B:19:0x0072, B:7:0x0014, B:9:0x0032, B:11:0x003c, B:16:0x0049, B:18:0x005b), top: B:29:0x0009 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r6 = this;
            com.google.android.libraries.places.internal.zzbip r0 = r6.zzb
            com.google.android.libraries.places.internal.zzbjd r0 = r0.zzb
            java.lang.Object r0 = r0.zzJ()
            monitor-enter(r0)
            com.google.android.libraries.places.internal.zzbip r1 = r6.zzb     // Catch: java.lang.Throwable -> L47
            com.google.android.libraries.places.internal.zzbin r2 = r1.zza     // Catch: java.lang.Throwable -> L47
            boolean r2 = r2.zzc     // Catch: java.lang.Throwable -> L47
            r3 = 0
            if (r2 == 0) goto L14
            r1 = 1
            goto L72
        L14:
            com.google.android.libraries.places.internal.zzbjd r1 = r1.zzb     // Catch: java.lang.Throwable -> L47
            com.google.android.libraries.places.internal.zzbis r2 = r1.zzP()     // Catch: java.lang.Throwable -> L47
            com.google.android.libraries.places.internal.zzbjb r4 = r6.zza     // Catch: java.lang.Throwable -> L47
            com.google.android.libraries.places.internal.zzbis r2 = r2.zzc(r4)     // Catch: java.lang.Throwable -> L47
            r1.zzQ(r2)     // Catch: java.lang.Throwable -> L47
            com.google.android.libraries.places.internal.zzbip r1 = r6.zzb     // Catch: java.lang.Throwable -> L47
            com.google.android.libraries.places.internal.zzbjd r1 = r1.zzb     // Catch: java.lang.Throwable -> L47
            com.google.android.libraries.places.internal.zzbis r2 = r1.zzP()     // Catch: java.lang.Throwable -> L47
            boolean r1 = r1.zzy(r2)     // Catch: java.lang.Throwable -> L47
            r2 = 0
            if (r1 == 0) goto L5b
            com.google.android.libraries.places.internal.zzbip r1 = r6.zzb     // Catch: java.lang.Throwable -> L47
            com.google.android.libraries.places.internal.zzbjd r1 = r1.zzb     // Catch: java.lang.Throwable -> L47
            com.google.android.libraries.places.internal.zzbjc r4 = r1.zzN()     // Catch: java.lang.Throwable -> L47
            if (r4 == 0) goto L49
            com.google.android.libraries.places.internal.zzbjc r1 = r1.zzN()     // Catch: java.lang.Throwable -> L47
            boolean r1 = r1.zza()     // Catch: java.lang.Throwable -> L47
            if (r1 == 0) goto L5b
            goto L49
        L47:
            r6 = move-exception
            goto Lbd
        L49:
            com.google.android.libraries.places.internal.zzbip r1 = r6.zzb     // Catch: java.lang.Throwable -> L47
            com.google.android.libraries.places.internal.zzbjd r1 = r1.zzb     // Catch: java.lang.Throwable -> L47
            com.google.android.libraries.places.internal.zzbin r3 = new com.google.android.libraries.places.internal.zzbin     // Catch: java.lang.Throwable -> L47
            java.lang.Object r4 = r1.zzJ()     // Catch: java.lang.Throwable -> L47
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L47
            r1.zzZ(r3)     // Catch: java.lang.Throwable -> L47
        L59:
            r1 = r2
            goto L72
        L5b:
            com.google.android.libraries.places.internal.zzbip r1 = r6.zzb     // Catch: java.lang.Throwable -> L47
            com.google.android.libraries.places.internal.zzbjd r1 = r1.zzb     // Catch: java.lang.Throwable -> L47
            com.google.android.libraries.places.internal.zzbis r4 = r1.zzP()     // Catch: java.lang.Throwable -> L47
            com.google.android.libraries.places.internal.zzbis r4 = r4.zzb()     // Catch: java.lang.Throwable -> L47
            r1.zzQ(r4)     // Catch: java.lang.Throwable -> L47
            com.google.android.libraries.places.internal.zzbip r1 = r6.zzb     // Catch: java.lang.Throwable -> L47
            com.google.android.libraries.places.internal.zzbjd r1 = r1.zzb     // Catch: java.lang.Throwable -> L47
            r1.zzZ(r3)     // Catch: java.lang.Throwable -> L47
            goto L59
        L72:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L47
            if (r1 == 0) goto L95
            com.google.android.libraries.places.internal.zzbjb r0 = r6.zza
            com.google.android.libraries.places.internal.zzbip r1 = r6.zzb
            com.google.android.libraries.places.internal.zzazo r2 = r0.zza
            com.google.android.libraries.places.internal.zzbja r3 = new com.google.android.libraries.places.internal.zzbja
            com.google.android.libraries.places.internal.zzbjd r1 = r1.zzb
            r3.<init>(r1, r0)
            r2.zzf(r3)
            com.google.android.libraries.places.internal.zzbjb r6 = r6.zza
            com.google.android.libraries.places.internal.zzazo r6 = r6.zza
            com.google.android.libraries.places.internal.zzaxs r0 = com.google.android.libraries.places.internal.zzaxs.zzb
            java.lang.String r1 = "Unneeded hedging"
            com.google.android.libraries.places.internal.zzaxs r0 = r0.zze(r1)
            r6.zzl(r0)
            return
        L95:
            if (r3 == 0) goto Lb3
            com.google.android.libraries.places.internal.zzbip r0 = r6.zzb
            com.google.android.libraries.places.internal.zzbip r1 = new com.google.android.libraries.places.internal.zzbip
            com.google.android.libraries.places.internal.zzbjd r0 = r0.zzb
            r1.<init>(r0, r3)
            java.util.concurrent.ScheduledExecutorService r2 = r0.zzF()
            com.google.android.libraries.places.internal.zzbdb r0 = r0.zzH()
            long r4 = r0.zzb
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.NANOSECONDS
            java.util.concurrent.ScheduledFuture r0 = r2.schedule(r1, r4, r0)
            r3.zza(r0)
        Lb3:
            com.google.android.libraries.places.internal.zzbip r0 = r6.zzb
            com.google.android.libraries.places.internal.zzbjb r6 = r6.zza
            com.google.android.libraries.places.internal.zzbjd r0 = r0.zzb
            r0.zzq(r6)
            return
        Lbd:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L47
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.places.internal.zzbio.run():void");
    }
}
