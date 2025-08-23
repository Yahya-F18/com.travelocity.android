package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbks implements zzbmu {
    private static final Logger zza = Logger.getLogger(zzbll.class.getName());
    private final zzbkr zzb;
    private final zzbmu zzc;
    private final zzblo zzd = new zzblo(Level.FINE, zzbll.class);

    public zzbks(zzbkr zzbkrVar, zzbmu zzbmuVar) {
        this.zzb = (zzbkr) C52609q.m165297r(zzbkrVar, "transportExceptionHandler");
        this.zzc = (zzbmu) C52609q.m165297r(zzbmuVar, "frameWriter");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            this.zzc.close();
        } catch (IOException e14) {
            zza.logp(e14.getClass().equals(IOException.class) ? Level.FINE : Level.INFO, "io.grpc.okhttp.ExceptionHandlingFrameWriter", "close", "Failed closing connection", (Throwable) e14);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbmu
    public final void zza(zzbng zzbngVar) {
        this.zzd.zzd(2);
        try {
            this.zzc.zza(zzbngVar);
        } catch (IOException e14) {
            this.zzb.zzg(e14);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbmu
    public final void zzb(int i14, zzbmr zzbmrVar) {
        this.zzd.zzc(2, i14, zzbmrVar);
        try {
            this.zzc.zzb(i14, zzbmrVar);
        } catch (IOException e14) {
            this.zzb.zzg(e14);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbmu
    public final void zzc(boolean z14, int i14, int i15) {
        long j14 = (i14 << 32) | (i15 & 4294967295L);
        if (z14) {
            this.zzd.zzg(2, j14);
        } else {
            this.zzd.zzf(2, j14);
        }
        try {
            this.zzc.zzc(z14, i14, i15);
        } catch (IOException e14) {
            this.zzb.zzg(e14);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbmu
    public final void zzd() {
        try {
            this.zzc.zzd();
        } catch (IOException e14) {
            this.zzb.zzg(e14);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbmu
    public final void zze() {
        try {
            this.zzc.zze();
        } catch (IOException e14) {
            this.zzb.zzg(e14);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbmu
    public final void zzf(boolean z14, boolean z15, int i14, int i15, List list) {
        try {
            this.zzc.zzf(false, false, i14, 0, list);
        } catch (IOException e14) {
            this.zzb.zzg(e14);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbmu
    public final int zzg() {
        return this.zzc.zzg();
    }

    @Override // com.google.android.libraries.places.internal.zzbmu
    public final void zzh(boolean z14, int i14, zzbov zzbovVar, int i15) {
        this.zzd.zza(2, i14, zzbovVar, i15, z14);
        try {
            this.zzc.zzh(z14, i14, zzbovVar, i15);
        } catch (IOException e14) {
            this.zzb.zzg(e14);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbmu
    public final void zzi(zzbng zzbngVar) {
        this.zzd.zze(2, zzbngVar);
        try {
            this.zzc.zzi(zzbngVar);
        } catch (IOException e14) {
            this.zzb.zzg(e14);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbmu
    public final void zzj(int i14, zzbmr zzbmrVar, byte[] bArr) {
        zzboz zzbozVar = zzboz.zza;
        this.zzd.zzi(2, 0, zzbmrVar, zzboy.zzb(bArr));
        try {
            this.zzc.zzj(0, zzbmrVar, bArr);
            this.zzc.zze();
        } catch (IOException e14) {
            this.zzb.zzg(e14);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbmu
    public final void zzk(int i14, long j14) {
        this.zzd.zzj(2, i14, j14);
        try {
            this.zzc.zzk(i14, j14);
        } catch (IOException e14) {
            this.zzb.zzg(e14);
        }
    }
}
