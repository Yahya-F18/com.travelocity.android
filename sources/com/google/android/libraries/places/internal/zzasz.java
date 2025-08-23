package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzasz implements zzasy {
    private static final Object zza = new Object();
    private volatile zzasy zzb;
    private volatile Object zzc = zza;

    private zzasz(zzasy zzasyVar) {
        this.zzb = zzasyVar;
    }

    public static zzasy zza(zzasy zzasyVar) {
        return new zzasz(zzasyVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbop, com.google.android.libraries.places.internal.zzboo
    public final Object zzb() {
        Object obj = this.zzc;
        if (obj != zza) {
            return obj;
        }
        zzasy zzasyVar = this.zzb;
        if (zzasyVar == null) {
            return this.zzc;
        }
        Object objZzb = zzasyVar.zzb();
        this.zzc = objZzb;
        this.zzb = null;
        return objZzb;
    }
}
