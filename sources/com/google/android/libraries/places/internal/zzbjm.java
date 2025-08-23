package com.google.android.libraries.places.internal;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbjm extends zzbjl {
    private final AtomicIntegerFieldUpdater zza;

    public /* synthetic */ zzbjm(AtomicIntegerFieldUpdater atomicIntegerFieldUpdater, byte[] bArr) {
        super(null);
        this.zza = atomicIntegerFieldUpdater;
    }

    @Override // com.google.android.libraries.places.internal.zzbjl
    public final boolean zza(zzbjo zzbjoVar, int i14, int i15) {
        return this.zza.compareAndSet(zzbjoVar, 0, -1);
    }

    @Override // com.google.android.libraries.places.internal.zzbjl
    public final void zzb(zzbjo zzbjoVar, int i14) {
        this.zza.set(zzbjoVar, 0);
    }
}
