package com.google.android.libraries.places.internal;

import java.util.List;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzaqh {
    public static final List zza(Object obj, long j14) {
        zzapx zzapxVar = (zzapx) zzasb.zzn(obj, j14);
        if (zzapxVar.zza()) {
            return zzapxVar;
        }
        int size = zzapxVar.size();
        zzapx zzapxVarZzg = zzapxVar.zzg(size == 0 ? 10 : size + size);
        zzasb.zzo(obj, j14, zzapxVarZzg);
        return zzapxVarZzg;
    }
}
