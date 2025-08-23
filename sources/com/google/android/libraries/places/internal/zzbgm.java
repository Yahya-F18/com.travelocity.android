package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Locale;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzbgm implements zzbcr {
    private final zzbgl zza;
    private zzbkj zzc;
    private final zzbkk zzg;
    private final zzbjy zzh;
    private boolean zzi;
    private int zzj;
    private long zzl;
    private int zzb = -1;
    private zzatx zzd = zzatv.zza;
    private final zzbgk zze = new zzbgk(this, null);
    private final ByteBuffer zzf = ByteBuffer.allocate(5);
    private int zzk = -1;

    public zzbgm(zzbgl zzbglVar, zzbkk zzbkkVar, zzbjy zzbjyVar) {
        this.zza = (zzbgl) C52609q.m165297r(zzbglVar, "sink");
        this.zzg = (zzbkk) C52609q.m165297r(zzbkkVar, "bufferAllocator");
        this.zzh = (zzbjy) C52609q.m165297r(zzbjyVar, "statsTraceCtx");
    }

    private final void zzi(zzbgj zzbgjVar, boolean z14) {
        int iZza = zzbgjVar.zza();
        int i14 = this.zzb;
        if (i14 >= 0 && iZza > i14) {
            throw new zzaxv(zzaxs.zzf.zze(String.format(Locale.US, "message too large %d > %d", Integer.valueOf(iZza), Integer.valueOf(this.zzb))), null);
        }
        this.zzf.clear();
        this.zzf.put(z14 ? (byte) 1 : (byte) 0).putInt(iZza);
        zzbkk zzbkkVar = this.zzg;
        ByteBuffer byteBuffer = this.zzf;
        zzbkj zzbkjVarZza = zzbkkVar.zza(5);
        zzbkjVarZza.zza(byteBuffer.array(), 0, byteBuffer.position());
        if (iZza == 0) {
            this.zzc = zzbkjVarZza;
            return;
        }
        this.zza.zzj(zzbkjVarZza, false, false, this.zzj - 1);
        this.zzj = 1;
        List listZzb = zzbgjVar.zzb();
        for (int i15 = 0; i15 < listZzb.size() - 1; i15++) {
            this.zza.zzj((zzbkj) listZzb.get(i15), false, false, 0);
        }
        this.zzc = (zzbkj) listZzb.get(listZzb.size() - 1);
        this.zzl = iZza;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static int zzj(InputStream inputStream, OutputStream outputStream) throws IOException {
        return ((zzaun) inputStream).zza(outputStream);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzk, reason: merged with bridge method [inline-methods] */
    public final void zzg(byte[] bArr, int i14, int i15) {
        while (i15 > 0) {
            zzbkj zzbkjVar = this.zzc;
            if (zzbkjVar != null && zzbkjVar.zzc() == 0) {
                zzl(false, false);
            }
            if (this.zzc == null) {
                this.zzc = this.zzg.zza(i15);
            }
            int iMin = Math.min(i15, this.zzc.zzc());
            this.zzc.zza(bArr, i14, iMin);
            i14 += iMin;
            i15 -= iMin;
        }
    }

    private final void zzl(boolean z14, boolean z15) {
        zzbkj zzbkjVar = this.zzc;
        this.zzc = null;
        this.zza.zzj(zzbkjVar, z14, z15, this.zzj);
        this.zzj = 0;
    }

    @Override // com.google.android.libraries.places.internal.zzbcr
    public final void zza(InputStream inputStream) throws IOException {
        int iZzj;
        if (this.zzi) {
            throw new IllegalStateException("Framer already closed");
        }
        this.zzj++;
        int i14 = this.zzk + 1;
        this.zzk = i14;
        this.zzl = 0L;
        this.zzh.zzf(i14);
        zzatx zzatxVar = this.zzd;
        zzatw zzatwVar = zzatv.zza;
        try {
            int iAvailable = inputStream.available();
            if (iAvailable != 0 && zzatxVar != zzatwVar) {
                zzbgj zzbgjVar = new zzbgj(this, null);
                OutputStream outputStreamZzb = this.zzd.zzb(zzbgjVar);
                try {
                    iZzj = zzj(inputStream, outputStreamZzb);
                    outputStreamZzb.close();
                    int i15 = this.zzb;
                    if (i15 >= 0 && iZzj > i15) {
                        throw new zzaxv(zzaxs.zzf.zze(String.format(Locale.US, "message too large %d > %d", Integer.valueOf(iZzj), Integer.valueOf(this.zzb))), null);
                    }
                    zzi(zzbgjVar, true);
                } catch (Throwable th4) {
                    outputStreamZzb.close();
                    throw th4;
                }
            } else if (iAvailable != -1) {
                this.zzl = iAvailable;
                int i16 = this.zzb;
                if (i16 >= 0 && iAvailable > i16) {
                    throw new zzaxv(zzaxs.zzf.zze(String.format(Locale.US, "message too large %d > %d", Integer.valueOf(iAvailable), Integer.valueOf(this.zzb))), null);
                }
                this.zzf.clear();
                this.zzf.put((byte) 0).putInt(iAvailable);
                if (this.zzc == null) {
                    this.zzc = this.zzg.zza(this.zzf.position() + iAvailable);
                }
                zzg(this.zzf.array(), 0, this.zzf.position());
                iZzj = zzj(inputStream, this.zze);
            } else {
                zzbgj zzbgjVar2 = new zzbgj(this, null);
                iZzj = zzj(inputStream, zzbgjVar2);
                zzi(zzbgjVar2, false);
            }
            if (iAvailable != -1 && iZzj != iAvailable) {
                throw new zzaxv(zzaxs.zzh.zze(String.format("Message length inaccurate %s != %s", Integer.valueOf(iZzj), Integer.valueOf(iAvailable))), null);
            }
            long j14 = iZzj;
            this.zzh.zzj(j14);
            this.zzh.zzk(this.zzl);
            this.zzh.zzh(this.zzk, this.zzl, j14);
        } catch (zzaxv e14) {
            throw e14;
        } catch (IOException e15) {
            throw new zzaxv(zzaxs.zzh.zze("Failed to frame message").zzd(e15), null);
        } catch (RuntimeException e16) {
            throw new zzaxv(zzaxs.zzh.zze("Failed to frame message").zzd(e16), null);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbcr
    public final void zzb() {
        zzbkj zzbkjVar = this.zzc;
        if (zzbkjVar == null || zzbkjVar.zzd() <= 0) {
            return;
        }
        zzl(false, true);
    }

    @Override // com.google.android.libraries.places.internal.zzbcr
    public final boolean zzc() {
        return this.zzi;
    }

    @Override // com.google.android.libraries.places.internal.zzbcr
    public final void zzd() {
        if (this.zzi) {
            return;
        }
        this.zzi = true;
        zzbkj zzbkjVar = this.zzc;
        if (zzbkjVar != null && zzbkjVar.zzd() == 0) {
            this.zzc = null;
        }
        zzl(true, true);
    }

    @Override // com.google.android.libraries.places.internal.zzbcr
    public final /* bridge */ /* synthetic */ zzbcr zze(zzatx zzatxVar) {
        this.zzd = (zzatx) C52609q.m165297r(zzatxVar, "Can't pass an empty compressor");
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzbcr
    public final void zzf(int i14) {
        C52609q.m165303x(this.zzb == -1, "max size already set");
        this.zzb = i14;
    }

    public final /* synthetic */ zzbkk zzh() {
        return this.zzg;
    }
}
