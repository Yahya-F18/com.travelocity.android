package com.google.android.libraries.places.internal;

import mm3.C52603k;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public abstract class zzaup extends zzawi {
    public final String toString() {
        return C52603k.m165256c(this).m165261d("delegate", zza()).toString();
    }

    public abstract zzawi zza();

    public final zzawi zzb(String str) {
        ((zzbfx) zza()).zza(str);
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzawi
    public final zzawg zzc() {
        return zza().zzc();
    }
}
