package com.google.android.libraries.places.internal;

import java.util.ArrayList;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbae {
    private ArrayList zza = new ArrayList();
    private volatile zzaub zzb = zzaub.IDLE;

    public final void zza(zzaub zzaubVar) {
        C52609q.m165297r(zzaubVar, "newState");
        if (this.zzb == zzaubVar || this.zzb == zzaub.SHUTDOWN) {
            return;
        }
        this.zzb = zzaubVar;
        if (this.zza.isEmpty()) {
            return;
        }
        ArrayList arrayList = this.zza;
        this.zza = new ArrayList();
        if (arrayList.size() <= 0) {
            return;
        }
        throw null;
    }
}
