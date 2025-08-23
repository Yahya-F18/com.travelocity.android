package com.google.android.libraries.places.internal;

import java.util.Map;
import mm3.C52603k;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public abstract class zzawd extends zzavq {
    static {
        zzawy.zza(new zzawc());
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final String toString() {
        return C52603k.m165256c(this).m165261d("policy", zzd()).m165259b("priority", 5).m165262e("available", true).toString();
    }

    public abstract boolean zzb();

    public abstract int zzc();

    public abstract String zzd();

    public zzawy zze(Map map) {
        throw null;
    }
}
