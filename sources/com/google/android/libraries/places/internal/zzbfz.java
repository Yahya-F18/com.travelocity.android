package com.google.android.libraries.places.internal;

import java.lang.ref.ReferenceQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Logger;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbfz extends zzbcp {
    private static final ReferenceQueue zza = new ReferenceQueue();
    private static final ConcurrentMap zzb = new ConcurrentHashMap();
    private static final Logger zzc = Logger.getLogger(zzbfz.class.getName());
    private final zzbfy zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbfz(zzawg zzawgVar) {
        super(zzawgVar);
        ReferenceQueue referenceQueue = zza;
        ConcurrentMap concurrentMap = zzb;
        this.zzd = new zzbfy(this, zzawgVar, referenceQueue, concurrentMap);
    }

    @Override // com.google.android.libraries.places.internal.zzbcp, com.google.android.libraries.places.internal.zzawg
    public final zzawg zzd() {
        this.zzd.zzb();
        return super.zzd();
    }
}
