package com.google.android.libraries.places.internal;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbgh extends FilterInputStream {
    private final int zza;
    private final zzbjy zzb;
    private long zzc;
    private long zzd;
    private long zze;

    public zzbgh(InputStream inputStream, int i14, zzbjy zzbjyVar) {
        super(inputStream);
        this.zze = -1L;
        this.zza = i14;
        this.zzb = zzbjyVar;
    }

    private final void zza() {
        long j14 = this.zzd;
        long j15 = this.zzc;
        if (j14 > j15) {
            this.zzb.zzl(j14 - j15);
            this.zzc = this.zzd;
        }
    }

    private final void zzb() {
        long j14 = this.zzd;
        int i14 = this.zza;
        if (j14 <= i14) {
            return;
        }
        zzaxs zzaxsVar = zzaxs.zzf;
        StringBuilder sb4 = new StringBuilder(String.valueOf(i14).length() + 47);
        sb4.append("Decompressed gRPC message exceeds maximum size ");
        sb4.append(i14);
        throw new zzaxv(zzaxsVar.zze(sb4.toString()), null);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i14) {
        ((FilterInputStream) this).in.mark(i14);
        this.zze = this.zzd;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i14 = ((FilterInputStream) this).in.read();
        if (i14 != -1) {
            this.zzd++;
        }
        zzb();
        zza();
        return i14;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() throws IOException {
        if (!((FilterInputStream) this).in.markSupported()) {
            throw new IOException("Mark not supported");
        }
        if (this.zze == -1) {
            throw new IOException("Mark not set");
        }
        ((FilterInputStream) this).in.reset();
        this.zzd = this.zze;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j14) throws IOException {
        long jSkip = ((FilterInputStream) this).in.skip(j14);
        this.zzd += jSkip;
        zzb();
        zza();
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i14, int i15) throws IOException {
        int i16 = ((FilterInputStream) this).in.read(bArr, i14, i15);
        if (i16 != -1) {
            this.zzd += i16;
        }
        zzb();
        zza();
        return i16;
    }
}
