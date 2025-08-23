package com.google.android.libraries.places.internal;

import java.util.Arrays;
import mm3.C52602j;
import mm3.C52609q;
import nm3.C55537v0;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzdt {
    private final String zza;

    private zzdt(String str) {
        this.zza = str;
    }

    public static zzdt zza(String str) {
        return new zzdt((String) C52609q.m165296q(str));
    }

    public static zzdt zzb(zzdt zzdtVar, zzdt... zzdtVarArr) {
        String strM165244e = C52602j.m165240h("").m165244e(C55537v0.m173082l(Arrays.asList(zzdtVarArr), zzdu.zza));
        String str = zzdtVar.zza;
        return new zzdt(String.valueOf(str).concat(String.valueOf(strM165244e)));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzdt) {
            return this.zza.equals(((zzdt) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return this.zza;
    }
}
