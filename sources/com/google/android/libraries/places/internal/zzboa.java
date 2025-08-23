package com.google.android.libraries.places.internal;

import java.util.concurrent.ScheduledExecutorService;
import mm3.C52603k;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public abstract class zzboa extends zzavs {
    public final String toString() {
        return C52603k.m165256c(this).m165261d("delegate", zzf()).toString();
    }

    @Override // com.google.android.libraries.places.internal.zzavs
    public final zzavy zza(zzavp zzavpVar) {
        return zzf().zza(zzavpVar);
    }

    @Override // com.google.android.libraries.places.internal.zzavs
    public void zzb(zzaub zzaubVar, zzavz zzavzVar) {
        throw null;
    }

    @Override // com.google.android.libraries.places.internal.zzavs
    public final void zzc() {
        zzf().zzc();
    }

    @Override // com.google.android.libraries.places.internal.zzavs
    public final zzaya zzd() {
        return zzf().zzd();
    }

    @Override // com.google.android.libraries.places.internal.zzavs
    public final ScheduledExecutorService zze() {
        return zzf().zze();
    }

    public abstract zzavs zzf();
}
