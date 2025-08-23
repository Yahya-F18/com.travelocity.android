package com.google.android.libraries.places.internal;

import java.util.Iterator;
import java.util.Map;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzarm implements Iterator {
    final /* synthetic */ zzaro zza;
    private int zzb = -1;
    private boolean zzc;
    private Iterator zzd;

    private final Iterator zza() {
        if (this.zzd == null) {
            this.zzd = this.zza.zzk().entrySet().iterator();
        }
        return this.zzd;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i14 = this.zzb + 1;
        zzaro zzaroVar = this.zza;
        if (i14 >= zzaroVar.zzj()) {
            return !zzaroVar.zzk().isEmpty() && zza().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.zzc = true;
        int i14 = this.zzb + 1;
        this.zzb = i14;
        zzaro zzaroVar = this.zza;
        return i14 < zzaroVar.zzj() ? (zzarl) zzaroVar.zzi()[i14] : (Map.Entry) zza().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.zzc) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.zzc = false;
        this.zza.zzh();
        int i14 = this.zzb;
        zzaro zzaroVar = this.zza;
        if (i14 >= zzaroVar.zzj()) {
            zza().remove();
        } else {
            this.zzb = i14 - 1;
            zzaroVar.zzg(i14);
        }
    }
}
