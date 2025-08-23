package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbnb implements zzbmt {
    final zzbmw zza;
    private final zzbox zzb;
    private final zzbmz zzc;

    public zzbnb(zzbox zzboxVar, int i14, boolean z14) {
        this.zzb = zzboxVar;
        zzbmz zzbmzVar = new zzbmz(zzboxVar);
        this.zzc = zzbmzVar;
        this.zza = new zzbmw(4096, 4096, zzbmzVar);
    }

    private final List zzb(int i14, short s14, byte b14, int i15) throws IOException {
        zzbmz zzbmzVar = this.zzc;
        zzbmzVar.zzd = i14;
        zzbmzVar.zza = i14;
        zzbmzVar.zze = s14;
        zzbmzVar.zzb = b14;
        zzbmzVar.zzc = i15;
        this.zza.zzb();
        return this.zza.zzc();
    }

    private final void zzc(zzbms zzbmsVar, int i14) throws IOException {
        this.zzb.zzm();
        this.zzb.zzj();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.zzb.close();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.places.internal.zzbmt
    public final boolean zza(zzbms zzbmsVar) throws IOException {
        try {
            this.zzb.zzg(9L);
            int iZzf = zzbnd.zzf(this.zzb);
            if (iZzf > 16384) {
                throw zzbnd.zzi("FRAME_SIZE_ERROR: %s", Integer.valueOf(iZzf));
            }
            byte bZzj = (byte) (this.zzb.zzj() & 255);
            byte bZzj2 = (byte) (this.zzb.zzj() & 255);
            int iZzm = this.zzb.zzm() & Integer.MAX_VALUE;
            Logger logger = zzbnd.zza;
            Level level = Level.FINE;
            if (logger.isLoggable(level)) {
                zzbnd.zza.logp(level, "io.grpc.okhttp.internal.framed.Http2$Reader", "nextFrame", zzbna.zza(true, iZzm, iZzf, bZzj, bZzj2));
            }
            switch (bZzj) {
                case 0:
                    boolean z14 = bZzj2 & 1;
                    if ((bZzj2 & 32) != 0) {
                        throw zzbnd.zzi("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
                    }
                    int iZzj = (bZzj2 & 8) != 0 ? this.zzb.zzj() & 255 : 0;
                    zzbmsVar.zza(1 == z14, iZzm, this.zzb, zzbnd.zze(iZzf, bZzj2, (short) iZzj), iZzf);
                    this.zzb.zzt(iZzj);
                    return true;
                case 1:
                    if (iZzm == 0) {
                        throw zzbnd.zzi("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
                    }
                    boolean z15 = bZzj2 & 32;
                    boolean z16 = bZzj2 & 1;
                    int iZzj2 = (bZzj2 & 8) != 0 ? this.zzb.zzj() & 255 : 0;
                    if (z15 != 0) {
                        zzc(zzbmsVar, iZzm);
                        iZzf -= 5;
                    }
                    short s14 = (short) iZzj2;
                    zzbmsVar.zzh(false, 1 == z16, iZzm, -1, zzb(zzbnd.zze(iZzf, bZzj2, s14), s14, bZzj2, iZzm), 4);
                    return true;
                case 2:
                    if (iZzf != 5) {
                        throw zzbnd.zzi("TYPE_PRIORITY length: %d != 5", Integer.valueOf(iZzf));
                    }
                    if (iZzm == 0) {
                        throw zzbnd.zzi("TYPE_PRIORITY streamId == 0", new Object[0]);
                    }
                    zzc(zzbmsVar, iZzm);
                    return true;
                case 3:
                    if (iZzf != 4) {
                        throw zzbnd.zzi("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(iZzf));
                    }
                    if (iZzm == 0) {
                        throw zzbnd.zzi("TYPE_RST_STREAM streamId == 0", new Object[0]);
                    }
                    int iZzm2 = this.zzb.zzm();
                    zzbmr zzbmrVarZza = zzbmr.zza(iZzm2);
                    if (zzbmrVarZza == null) {
                        throw zzbnd.zzi("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(iZzm2));
                    }
                    zzbmsVar.zzb(iZzm, zzbmrVarZza);
                    return true;
                case 4:
                    if (iZzm != 0) {
                        throw zzbnd.zzi("TYPE_SETTINGS streamId != 0", new Object[0]);
                    }
                    if ((bZzj2 & 1) == 0) {
                        if (iZzf % 6 != 0) {
                            throw zzbnd.zzi("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(iZzf));
                        }
                        zzbng zzbngVar = new zzbng();
                        for (int i14 = 0; i14 < iZzf; i14 += 6) {
                            zzbox zzboxVar = this.zzb;
                            short sZzl = zzboxVar.zzl();
                            int iZzm3 = zzboxVar.zzm();
                            switch (sZzl) {
                                case 1:
                                case 6:
                                    zzbngVar.zza(sZzl, 0, iZzm3);
                                case 2:
                                    if (iZzm3 != 0 && iZzm3 != 1) {
                                        throw zzbnd.zzi("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                                    }
                                    zzbngVar.zza(sZzl, 0, iZzm3);
                                case 3:
                                    sZzl = 4;
                                    zzbngVar.zza(sZzl, 0, iZzm3);
                                case 4:
                                    if (iZzm3 < 0) {
                                        throw zzbnd.zzi("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                                    }
                                    sZzl = 7;
                                    zzbngVar.zza(sZzl, 0, iZzm3);
                                case 5:
                                    if (iZzm3 < 16384 || iZzm3 > 16777215) {
                                        throw zzbnd.zzi("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(iZzm3));
                                    }
                                    zzbngVar.zza(sZzl, 0, iZzm3);
                                    break;
                                default:
                            }
                        }
                        zzbmsVar.zzc(false, zzbngVar);
                        if (zzbngVar.zze() >= 0) {
                            this.zza.zza(zzbngVar.zze());
                        }
                    } else if (iZzf != 0) {
                        throw zzbnd.zzi("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
                    }
                    return true;
                case 5:
                    if (iZzm == 0) {
                        throw zzbnd.zzi("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
                    }
                    short sZzj = (short) ((bZzj2 & 8) != 0 ? this.zzb.zzj() & 255 : 0);
                    zzbmsVar.zzf(iZzm, this.zzb.zzm() & Integer.MAX_VALUE, zzb(zzbnd.zze(iZzf - 4, bZzj2, sZzj), sZzj, bZzj2, iZzm));
                    return true;
                case 6:
                    if (iZzf != 8) {
                        throw zzbnd.zzi("TYPE_PING length != 8: %s", Integer.valueOf(iZzf));
                    }
                    if (iZzm != 0) {
                        throw zzbnd.zzi("TYPE_PING streamId != 0", new Object[0]);
                    }
                    boolean z17 = 1 == (bZzj2 & 1);
                    zzbox zzboxVar2 = this.zzb;
                    zzbmsVar.zzd(z17, zzboxVar2.zzm(), zzboxVar2.zzm());
                    return true;
                case 7:
                    if (iZzf < 8) {
                        throw zzbnd.zzi("TYPE_GOAWAY length < 8: %s", Integer.valueOf(iZzf));
                    }
                    if (iZzm != 0) {
                        throw zzbnd.zzi("TYPE_GOAWAY streamId != 0", new Object[0]);
                    }
                    zzbox zzboxVar3 = this.zzb;
                    int i15 = iZzf - 8;
                    int iZzm4 = zzboxVar3.zzm();
                    int iZzm5 = zzboxVar3.zzm();
                    zzbmr zzbmrVarZza2 = zzbmr.zza(iZzm5);
                    if (zzbmrVarZza2 == null) {
                        throw zzbnd.zzi("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(iZzm5));
                    }
                    zzboz zzbozVarZzn = zzboz.zza;
                    if (i15 > 0) {
                        zzbozVarZzn = this.zzb.zzn(i15);
                    }
                    zzbmsVar.zze(iZzm4, zzbmrVarZza2, zzbozVarZzn);
                    return true;
                case 8:
                    if (iZzf != 4) {
                        throw zzbnd.zzi("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(iZzf));
                    }
                    long jZzm = this.zzb.zzm() & 2147483647L;
                    if (jZzm == 0) {
                        throw zzbnd.zzi("windowSizeIncrement was 0", new Object[0]);
                    }
                    zzbmsVar.zzg(iZzm, jZzm);
                    return true;
                default:
                    this.zzb.zzt(iZzf);
                    return true;
            }
        } catch (IOException unused) {
            return false;
        }
    }
}
