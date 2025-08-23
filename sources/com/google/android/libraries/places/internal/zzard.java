package com.google.android.libraries.places.internal;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzard {
    public static final /* synthetic */ int zza = 0;
    private static final zzard zzb = new zzard();
    private final ConcurrentMap zzd = new ConcurrentHashMap();
    private final zzari zzc = new zzaqm();

    private zzard() {
    }

    public static zzard zza() {
        return zzb;
    }

    public final zzarh zzb(Class cls) {
        zzapy.zza(cls, "messageType");
        zzarh zzarhVar = (zzarh) this.zzd.get(cls);
        if (zzarhVar != null) {
            return zzarhVar;
        }
        zzarh zzarhVarZza = this.zzc.zza(cls);
        zzapy.zza(cls, "messageType");
        zzarh zzarhVar2 = (zzarh) this.zzd.putIfAbsent(cls, zzarhVarZza);
        return zzarhVar2 == null ? zzarhVarZza : zzarhVar2;
    }
}
