package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbmz implements zzbpl {
    int zza;
    byte zzb;
    int zzc;
    int zzd;
    short zze;
    private final zzbox zzf;

    public zzbmz(zzbox zzboxVar) {
        this.zzf = zzboxVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbpl
    public final long zza(zzbov zzbovVar, long j14) throws IOException {
        int i14;
        int iZzm;
        do {
            int i15 = this.zzd;
            if (i15 == 0) {
                this.zzf.zzt(this.zze);
                this.zze = (short) 0;
                if ((this.zzb & 4) == 0) {
                    i14 = this.zzc;
                    int iZzf = zzbnd.zzf(this.zzf);
                    this.zzd = iZzf;
                    this.zza = iZzf;
                    int iZzj = this.zzf.zzj() & 255;
                    this.zzb = (byte) (this.zzf.zzj() & 255);
                    Logger logger = zzbnd.zza;
                    Level level = Level.FINE;
                    byte b14 = (byte) iZzj;
                    if (logger.isLoggable(level)) {
                        zzbnd.zza.logp(level, "io.grpc.okhttp.internal.framed.Http2$ContinuationSource", "readContinuationHeader", zzbna.zza(true, this.zzc, this.zza, b14, this.zzb));
                    }
                    iZzm = this.zzf.zzm() & Integer.MAX_VALUE;
                    this.zzc = iZzm;
                    if (b14 != 9) {
                        throw zzbnd.zzi("%s != TYPE_CONTINUATION", Byte.valueOf(b14));
                    }
                }
            } else {
                long jZza = this.zzf.zza(zzbovVar, Math.min(j14, i15));
                if (jZza != -1) {
                    this.zzd -= (int) jZza;
                    return jZza;
                }
            }
            return -1L;
        } while (iZzm == i14);
        throw zzbnd.zzi("TYPE_CONTINUATION streamId changed", new Object[0]);
    }

    @Override // com.google.android.libraries.places.internal.zzbpl, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
    }
}
