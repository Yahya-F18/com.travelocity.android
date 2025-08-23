package com.google.android.libraries.places.internal;

import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbma {
    static {
        Logger.getLogger(zzbma.class.getName());
    }

    private zzbma() {
    }

    public static zzawq zza(List list) {
        return zzavi.zzb(zzc(list));
    }

    public static zzawq zzb(List list) {
        return zzavi.zzb(zzc(list));
    }

    private static byte[][] zzc(List list) {
        int size = list.size();
        byte[][] bArr = new byte[size + size][];
        Iterator it = list.iterator();
        int i14 = 0;
        while (it.hasNext()) {
            zzbmv zzbmvVar = (zzbmv) it.next();
            bArr[i14] = zzbmvVar.zzf.zzk();
            bArr[i14 + 1] = zzbmvVar.zzg.zzk();
            i14 += 2;
        }
        return zzbke.zzb(bArr);
    }
}
