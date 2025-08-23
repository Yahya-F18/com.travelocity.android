package com.google.android.libraries.places.internal;

import java.util.NoSuchElementException;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzaoe extends zzaof {
    final /* synthetic */ zzaok zza;
    private int zzb = 0;
    private final int zzc;

    public zzaoe(zzaok zzaokVar) {
        this.zza = zzaokVar;
        this.zzc = zzaokVar.zzc();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb < this.zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzaoh
    public final byte zza() {
        int i14 = this.zzb;
        if (i14 >= this.zzc) {
            throw new NoSuchElementException();
        }
        this.zzb = i14 + 1;
        return this.zza.zzb(i14);
    }
}
