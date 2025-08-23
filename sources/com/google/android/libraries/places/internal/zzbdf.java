package com.google.android.libraries.places.internal;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public abstract class zzbdf {
    private final Set zza = Collections.newSetFromMap(new IdentityHashMap());

    public final void zza(Object obj, boolean z14) {
        int size = this.zza.size();
        if (z14) {
            this.zza.add(obj);
            if (size == 0) {
                zzd();
                return;
            }
            return;
        }
        if (this.zza.remove(obj) && size == 1) {
            zze();
        }
    }

    public final boolean zzb() {
        return !this.zza.isEmpty();
    }

    public final boolean zzc(Object... objArr) {
        for (int i14 = 0; i14 < 2; i14++) {
            if (this.zza.contains(objArr[i14])) {
                return true;
            }
        }
        return false;
    }

    public abstract void zzd();

    public abstract void zze();
}
