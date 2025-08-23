package com.google.android.libraries.places.internal;

import com.expedia.bookings.data.SuggestionResultType;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import okhttp3.internal.http2.Http2;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbnc implements zzbmu {
    private final zzbow zza;
    private final zzbov zzb;
    private final zzbmx zzc;
    private int zzd;
    private boolean zze;

    public zzbnc(zzbow zzbowVar, boolean z14) {
        this.zza = zzbowVar;
        zzbov zzbovVar = new zzbov();
        this.zzb = zzbovVar;
        this.zzc = new zzbmx(4096, false, zzbovVar);
        this.zzd = Http2.INITIAL_MAX_FRAME_SIZE;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws IOException {
        this.zze = true;
        this.zza.close();
    }

    @Override // com.google.android.libraries.places.internal.zzbmu
    public final synchronized void zza(zzbng zzbngVar) throws IOException {
        if (this.zze) {
            throw new IOException("closed");
        }
        this.zzd = zzbngVar.zzf(this.zzd);
        zzl(0, 0, (byte) 4, (byte) 1);
        this.zza.flush();
    }

    @Override // com.google.android.libraries.places.internal.zzbmu
    public final synchronized void zzb(int i14, zzbmr zzbmrVar) throws IOException {
        if (this.zze) {
            throw new IOException("closed");
        }
        if (zzbmrVar.zzs == -1) {
            throw new IllegalArgumentException();
        }
        zzl(i14, 4, (byte) 3, (byte) 0);
        this.zza.zzL(zzbmrVar.zzs);
        this.zza.flush();
    }

    @Override // com.google.android.libraries.places.internal.zzbmu
    public final synchronized void zzc(boolean z14, int i14, int i15) throws IOException {
        if (this.zze) {
            throw new IOException("closed");
        }
        zzl(0, 8, (byte) 6, z14 ? (byte) 1 : (byte) 0);
        this.zza.zzL(i14);
        this.zza.zzL(i15);
        this.zza.flush();
    }

    @Override // com.google.android.libraries.places.internal.zzbmu
    public final synchronized void zzd() throws IOException {
        try {
            if (this.zze) {
                throw new IOException("closed");
            }
            Logger logger = zzbnd.zza;
            Level level = Level.FINE;
            if (logger.isLoggable(level)) {
                zzbnd.zza.logp(level, "io.grpc.okhttp.internal.framed.Http2$Writer", "connectionPreface", String.format(">> CONNECTION %s", zzbnd.zzb.zzg()));
            }
            this.zza.zzI(zzbnd.zzb.zzk());
            this.zza.flush();
        } catch (Throwable th4) {
            throw th4;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbmu
    public final synchronized void zze() throws IOException {
        if (this.zze) {
            throw new IOException("closed");
        }
        this.zza.flush();
    }

    @Override // com.google.android.libraries.places.internal.zzbmu
    public final synchronized void zzf(boolean z14, boolean z15, int i14, int i15, List list) throws IOException {
        if (this.zze) {
            throw new IOException("closed");
        }
        this.zzc.zza(list);
        long zzb = this.zzb.getZzb();
        int iMin = (int) Math.min(this.zzd, zzb);
        long j14 = iMin;
        zzl(i14, iMin, (byte) 1, zzb == j14 ? (byte) 4 : (byte) 0);
        this.zza.zzc(this.zzb, j14);
        if (zzb > j14) {
            long j15 = zzb - j14;
            while (j15 > 0) {
                int iMin2 = (int) Math.min(this.zzd, j15);
                long j16 = iMin2;
                j15 -= j16;
                zzl(i14, iMin2, (byte) 9, j15 == 0 ? (byte) 4 : (byte) 0);
                this.zza.zzc(this.zzb, j16);
            }
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbmu
    public final int zzg() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.internal.zzbmu
    public final synchronized void zzh(boolean z14, int i14, zzbov zzbovVar, int i15) throws IOException {
        if (this.zze) {
            throw new IOException("closed");
        }
        zzl(i14, i15, (byte) 0, z14 ? (byte) 1 : (byte) 0);
        if (i15 > 0) {
            this.zza.zzc(zzbovVar, i15);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbmu
    public final synchronized void zzi(zzbng zzbngVar) throws IOException {
        int i14;
        try {
            if (this.zze) {
                throw new IOException("closed");
            }
            int i15 = 0;
            zzl(0, zzbngVar.zzd() * 6, (byte) 4, (byte) 0);
            while (i15 < 10) {
                if (zzbngVar.zzb(i15)) {
                    if (i15 == 4) {
                        int i16 = i15;
                        i15 = 3;
                        i14 = i16;
                    } else {
                        i14 = 7;
                        if (i15 == 7) {
                            i15 = 4;
                        } else {
                            i14 = i15;
                        }
                    }
                    this.zza.zzK(i15);
                    this.zza.zzL(zzbngVar.zzc(i14));
                    i15 = i14;
                }
                i15++;
            }
            this.zza.flush();
        } catch (Throwable th4) {
            throw th4;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbmu
    public final synchronized void zzj(int i14, zzbmr zzbmrVar, byte[] bArr) throws IOException {
        if (this.zze) {
            throw new IOException("closed");
        }
        if (zzbmrVar.zzs == -1) {
            throw zzbnd.zzc("errorCode.httpCode == -1", new Object[0]);
        }
        zzl(0, 8, (byte) 7, (byte) 0);
        this.zza.zzL(0);
        this.zza.zzL(zzbmrVar.zzs);
        this.zza.flush();
    }

    @Override // com.google.android.libraries.places.internal.zzbmu
    public final synchronized void zzk(int i14, long j14) throws IOException {
        if (this.zze) {
            throw new IOException("closed");
        }
        if (j14 == 0) {
            throw zzbnd.zzc("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", new Object[]{0L});
        }
        zzl(i14, 4, (byte) 8, (byte) 0);
        this.zza.zzL((int) j14);
        this.zza.flush();
    }

    public final void zzl(int i14, int i15, byte b14, byte b15) throws IOException {
        Logger logger = zzbnd.zza;
        Level level = Level.FINE;
        if (logger.isLoggable(level)) {
            zzbnd.zza.logp(level, "io.grpc.okhttp.internal.framed.Http2$Writer", "frameHeader", zzbna.zza(false, i14, i15, b14, b15));
        }
        int i16 = this.zzd;
        if (i15 > i16) {
            throw zzbnd.zzc("FRAME_SIZE_ERROR length > %d: %d", new Object[]{Integer.valueOf(i16), Integer.valueOf(i15)});
        }
        if ((Integer.MIN_VALUE & i14) != 0) {
            throw zzbnd.zzc("reserved bit set: %s", new Object[]{Integer.valueOf(i14)});
        }
        zzbow zzbowVar = this.zza;
        zzbowVar.zzJ((i15 >>> 16) & SuggestionResultType.REGION);
        zzbowVar.zzJ((i15 >>> 8) & SuggestionResultType.REGION);
        zzbowVar.zzJ(i15 & SuggestionResultType.REGION);
        this.zza.zzJ(b14);
        this.zza.zzJ(b15);
        this.zza.zzL(i14 & Integer.MAX_VALUE);
    }
}
