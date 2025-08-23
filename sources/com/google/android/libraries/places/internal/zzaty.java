package com.google.android.libraries.places.internal;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzaty {
    public static final /* synthetic */ int zza = 0;
    private static final zzaty zzb = new zzaty(new zzatu(), zzatv.zza);
    private final ConcurrentMap zzc = new ConcurrentHashMap();

    public zzaty(zzatx... zzatxVarArr) {
        for (int i14 = 0; i14 < 2; i14++) {
            zzatx zzatxVar = zzatxVarArr[i14];
            this.zzc.put(zzatxVar.zza(), zzatxVar);
        }
    }

    public static zzaty zza() {
        return zzb;
    }
}
