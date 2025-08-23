package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzasw implements zzasy {
    private static final Object zza = new Object();
    private volatile zzasy zzb;
    private volatile Object zzc = zza;

    private zzasw(zzasy zzasyVar) {
        this.zzb = zzasyVar;
    }

    public static zzasy zza(zzasy zzasyVar) {
        return zzasyVar instanceof zzasw ? zzasyVar : new zzasw(zzasyVar);
    }

    private final synchronized Object zzc() {
        try {
            Object obj = this.zzc;
            Object obj2 = zza;
            if (obj != obj2) {
                return obj;
            }
            Object objZzb = this.zzb.zzb();
            Object obj3 = this.zzc;
            if (obj3 != obj2 && obj3 != objZzb) {
                throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + objZzb + ". This is likely due to a circular dependency.");
            }
            this.zzc = objZzb;
            this.zzb = null;
            return objZzb;
        } catch (Throwable th4) {
            throw th4;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbop, com.google.android.libraries.places.internal.zzboo
    public final Object zzb() {
        Object obj = this.zzc;
        return obj == zza ? zzc() : obj;
    }
}
