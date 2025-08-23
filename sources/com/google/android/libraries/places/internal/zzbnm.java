package com.google.android.libraries.places.internal;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import mm3.C52609q;
import okio.Segment;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbnm extends InputStream implements zzaun, zzavm {
    private zzaqu zza;
    private final zzarb zzb;
    private ByteArrayInputStream zzc;

    public zzbnm(zzaqu zzaquVar, zzarb zzarbVar) {
        this.zza = zzaquVar;
        this.zzb = zzarbVar;
    }

    @Override // java.io.InputStream
    public final int available() {
        zzaqu zzaquVar = this.zza;
        if (zzaquVar != null) {
            return zzaquVar.zzbi();
        }
        ByteArrayInputStream byteArrayInputStream = this.zzc;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.available();
        }
        return 0;
    }

    @Override // java.io.InputStream
    public final int read() {
        zzaqu zzaquVar = this.zza;
        if (zzaquVar != null) {
            this.zzc = new ByteArrayInputStream(zzaquVar.zzaW());
            this.zza = null;
        }
        ByteArrayInputStream byteArrayInputStream = this.zzc;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read();
        }
        return -1;
    }

    @Override // com.google.android.libraries.places.internal.zzaun
    public final int zza(OutputStream outputStream) throws IOException {
        zzaqu zzaquVar = this.zza;
        if (zzaquVar != null) {
            int iZzbi = zzaquVar.zzbi();
            this.zza.zzaX(outputStream);
            this.zza = null;
            return iZzbi;
        }
        ByteArrayInputStream byteArrayInputStream = this.zzc;
        if (byteArrayInputStream == null) {
            return 0;
        }
        int i14 = zzbno.zzb;
        C52609q.m165297r(byteArrayInputStream, "inputStream cannot be null!");
        C52609q.m165297r(outputStream, "outputStream cannot be null!");
        byte[] bArr = new byte[Segment.SIZE];
        long j14 = 0;
        while (true) {
            int i15 = byteArrayInputStream.read(bArr);
            if (i15 == -1) {
                int i16 = (int) j14;
                this.zzc = null;
                return i16;
            }
            outputStream.write(bArr, 0, i15);
            j14 += i15;
        }
    }

    public final zzaqu zzb() {
        zzaqu zzaquVar = this.zza;
        if (zzaquVar != null) {
            return zzaquVar;
        }
        throw new IllegalStateException("message not available");
    }

    public final zzarb zzc() {
        return this.zzb;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i14, int i15) throws IOException {
        zzaqu zzaquVar = this.zza;
        if (zzaquVar != null) {
            int iZzbi = zzaquVar.zzbi();
            if (iZzbi == 0) {
                this.zza = null;
                this.zzc = null;
                return -1;
            }
            if (i15 >= iZzbi) {
                zzaot zzaotVarZzy = zzaot.zzy(bArr, i14, iZzbi);
                this.zza.zzbt(zzaotVarZzy);
                zzaotVarZzy.zzD();
                this.zza = null;
                this.zzc = null;
                return iZzbi;
            }
            this.zzc = new ByteArrayInputStream(this.zza.zzaW());
            this.zza = null;
        }
        ByteArrayInputStream byteArrayInputStream = this.zzc;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read(bArr, i14, i15);
        }
        return -1;
    }
}
