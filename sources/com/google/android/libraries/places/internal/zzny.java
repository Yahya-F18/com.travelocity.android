package com.google.android.libraries.places.internal;

import java.util.Collections;
import java.util.Comparator;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzny {
    private static final Comparator zza = new zznr();
    private static final zzny zzb = new zzny(new zznw(Collections.EMPTY_LIST));
    private final zznw zzc;

    private zzny(zznw zznwVar) {
        this.zzc = zznwVar;
    }

    public static zzny zza() {
        return zzb;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zzny) && ((zzny) obj).zzc.equals(this.zzc);
    }

    public final int hashCode() {
        return ~this.zzc.hashCode();
    }

    public final String toString() {
        return this.zzc.toString();
    }
}
