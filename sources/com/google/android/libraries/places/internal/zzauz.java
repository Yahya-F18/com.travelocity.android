package com.google.android.libraries.places.internal;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.logging.Logger;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzauz {
    public static final /* synthetic */ int zza = 0;
    private static final Logger zzb = Logger.getLogger(zzauz.class.getName());
    private static final zzauz zzc = new zzauz();
    private final ConcurrentNavigableMap zzd;
    private final ConcurrentMap zze;
    private final ConcurrentMap zzf;

    public zzauz() {
        new ConcurrentSkipListMap();
        this.zzd = new ConcurrentSkipListMap();
        this.zze = new ConcurrentHashMap();
        this.zzf = new ConcurrentHashMap();
        new ConcurrentHashMap();
    }

    public static zzauz zza() {
        return zzc;
    }

    private static void zzi(Map map, zzavf zzavfVar) {
    }

    private static void zzj(Map map, zzavf zzavfVar) {
    }

    public final void zzb(zzavf zzavfVar) {
        zzi(this.zze, zzavfVar);
    }

    public final void zzc(zzavf zzavfVar) {
        zzi(this.zzd, zzavfVar);
    }

    public final void zzd(zzavf zzavfVar) {
        zzi(this.zzf, zzavfVar);
    }

    public final void zze(zzavf zzavfVar) {
        zzj(this.zze, zzavfVar);
    }

    public final void zzf(zzavf zzavfVar) {
        zzj(this.zzd, zzavfVar);
    }

    public final void zzg(zzavf zzavfVar) {
        zzj(this.zzf, zzavfVar);
    }
}
