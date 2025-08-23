package com.google.android.libraries.places.internal;

import mm3.C52603k;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzatr {
    private final zzatg zza;
    private final int zzb;
    private final boolean zzc;

    public zzatr(zzatg zzatgVar, int i14, boolean z14) {
        this.zza = (zzatg) C52609q.m165297r(zzatgVar, "callOptions");
        this.zzb = i14;
        this.zzc = z14;
    }

    public static zzatq zza() {
        return new zzatq();
    }

    public final String toString() {
        return C52603k.m165256c(this).m165261d("callOptions", this.zza).m165259b("previousAttempts", this.zzb).m165262e("isTransparentRetry", this.zzc).toString();
    }
}
