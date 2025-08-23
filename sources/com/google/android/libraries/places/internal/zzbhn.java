package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.io.InputStream;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbhn extends InputStream implements zzavm {
    private final zzbhm zza;

    public zzbhn(zzbhm zzbhmVar) {
        this.zza = (zzbhm) C52609q.m165297r(zzbhmVar, "buffer");
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        return this.zza.zzf();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.zza.close();
    }

    @Override // java.io.InputStream
    public final void mark(int i14) {
        this.zza.zzb();
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return this.zza.zza();
    }

    @Override // java.io.InputStream
    public final int read() {
        if (this.zza.zzf() == 0) {
            return -1;
        }
        return this.zza.zzg();
    }

    @Override // java.io.InputStream
    public final void reset() throws IOException {
        this.zza.zzc();
    }

    @Override // java.io.InputStream
    public final long skip(long j14) throws IOException {
        int iMin = (int) Math.min(this.zza.zzf(), j14);
        this.zza.zzh(iMin);
        return iMin;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i14, int i15) throws IOException {
        if (this.zza.zzf() == 0) {
            return -1;
        }
        int iMin = Math.min(this.zza.zzf(), i15);
        this.zza.zzi(bArr, i14, iMin);
        return iMin;
    }
}
