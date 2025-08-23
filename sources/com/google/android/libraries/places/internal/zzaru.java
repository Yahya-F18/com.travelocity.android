package com.google.android.libraries.places.internal;

import java.io.IOException;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
abstract class zzaru {
    private static volatile int zza = 100;

    public abstract void zza(Object obj, int i14, long j14);

    public abstract void zzb(Object obj, int i14, int i15);

    public abstract void zzc(Object obj, int i14, long j14);

    public abstract void zzd(Object obj, int i14, zzaok zzaokVar);

    public abstract void zze(Object obj, int i14, Object obj2);

    public abstract Object zzf();

    public abstract Object zzg(Object obj);

    public abstract Object zzh(Object obj);

    public abstract void zzi(Object obj, Object obj2);

    public abstract void zzj(Object obj);

    public final boolean zzk(Object obj, zzarg zzargVar, int i14) throws IOException {
        int iZzc = zzargVar.zzc();
        int i15 = iZzc >>> 3;
        int i16 = iZzc & 7;
        if (i16 == 0) {
            zza(obj, i15, zzargVar.zzg());
            return true;
        }
        if (i16 == 1) {
            zzc(obj, i15, zzargVar.zzi());
            return true;
        }
        if (i16 == 2) {
            zzd(obj, i15, zzargVar.zzp());
            return true;
        }
        if (i16 != 3) {
            if (i16 == 4) {
                return false;
            }
            if (i16 != 5) {
                throw new zzapz("Protocol message tag had invalid wire type.");
            }
            zzb(obj, i15, zzargVar.zzj());
            return true;
        }
        Object objZzf = zzf();
        int i17 = i15 << 3;
        int i18 = i14 + 1;
        if (i18 >= zza) {
            throw new zzaqa("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (zzargVar.zzb() != Integer.MAX_VALUE && zzk(objZzf, zzargVar, i18)) {
        }
        if ((i17 | 4) != zzargVar.zzc()) {
            throw new zzaqa("Protocol message end-group tag did not match expected tag.");
        }
        zze(obj, i15, zzg(objZzf));
        return true;
    }
}
