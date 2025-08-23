package com.google.android.libraries.places.internal;

import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzblr extends zzayk {
    private final zzbov zza;

    public zzblr(zzbov zzbovVar) {
        this.zza = zzbovVar;
    }

    @Override // com.google.android.libraries.places.internal.zzayk, com.google.android.libraries.places.internal.zzbhm, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws EOFException {
        zzbov zzbovVar = this.zza;
        zzbovVar.zzt(zzbovVar.getZzb());
    }

    @Override // com.google.android.libraries.places.internal.zzbhm
    public final int zzf() {
        return (int) this.zza.getZzb();
    }

    @Override // com.google.android.libraries.places.internal.zzbhm
    public final int zzg() {
        try {
            return this.zza.zzj() & 255;
        } catch (EOFException e14) {
            throw new IndexOutOfBoundsException(e14.getMessage());
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbhm
    public final void zzh(int i14) {
        try {
            this.zza.zzt(i14);
        } catch (EOFException e14) {
            throw new IndexOutOfBoundsException(e14.getMessage());
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbhm
    public final void zzi(byte[] bArr, int i14, int i15) {
        while (i15 > 0) {
            int iZzs = this.zza.zzs(bArr, i14, i15);
            if (iZzs == -1) {
                StringBuilder sb4 = new StringBuilder(String.valueOf(i15).length() + 25);
                sb4.append("EOF trying to read ");
                sb4.append(i15);
                sb4.append(" bytes");
                throw new IndexOutOfBoundsException(sb4.toString());
            }
            i15 -= iZzs;
            i14 += iZzs;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbhm
    public final void zzj(ByteBuffer byteBuffer) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.places.internal.zzbhm
    public final void zzk(OutputStream outputStream, int i14) throws IOException {
        this.zza.zzh(outputStream, i14);
    }

    @Override // com.google.android.libraries.places.internal.zzbhm
    public final zzbhm zzl(int i14) {
        zzbov zzbovVar = new zzbov();
        zzbovVar.zzc(this.zza, i14);
        return new zzblr(zzbovVar);
    }
}
