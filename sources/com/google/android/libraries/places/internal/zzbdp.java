package com.google.android.libraries.places.internal;

import java.util.ArrayList;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbdp implements Runnable {
    final /* synthetic */ zzaxs zza;
    final /* synthetic */ zzbea zzb;

    public zzbdp(zzbea zzbeaVar, zzaxs zzaxsVar) {
        this.zza = zzaxsVar;
        this.zzb = zzbeaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = new ArrayList(this.zzb.zzy());
        int size = arrayList.size();
        for (int i14 = 0; i14 < size; i14++) {
            ((zzbge) arrayList.get(i14)).zze(this.zza);
        }
    }
}
