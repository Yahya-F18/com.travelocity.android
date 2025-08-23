package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public abstract class zzayk implements zzbhm {
    @Override // com.google.android.libraries.places.internal.zzbhm
    public boolean zza() {
        return false;
    }

    @Override // com.google.android.libraries.places.internal.zzbhm
    public void zzc() {
        throw new UnsupportedOperationException();
    }

    public final void zzd(int i14) {
        if (zzf() < i14) {
            throw new IndexOutOfBoundsException();
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbhm, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // com.google.android.libraries.places.internal.zzbhm
    public void zzb() {
    }
}
