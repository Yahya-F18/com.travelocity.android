package com.google.android.libraries.places.internal;

import com.expedia.bookings.utils.Constants;
import java.io.IOException;
import java.net.Socket;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbkq implements zzbpj {
    private final zzbjo zzc;
    private final zzbkr zzd;
    private zzbpj zzh;
    private Socket zzi;
    private boolean zzj;
    private int zzk;
    private int zzl;
    private final Object zza = new Object();
    private final zzbov zzb = new zzbov();
    private boolean zze = false;
    private boolean zzf = false;
    private boolean zzg = false;

    private zzbkq(zzbjo zzbjoVar, zzbkr zzbkrVar, int i14) {
        this.zzc = (zzbjo) C52609q.m165297r(zzbjoVar, "executor");
        this.zzd = (zzbkr) C52609q.m165297r(zzbkrVar, "exceptionHandler");
    }

    public static zzbkq zza(zzbjo zzbjoVar, zzbkr zzbkrVar, int i14) {
        return new zzbkq(zzbjoVar, zzbkrVar, Constants.LX_LAST_PAGE_INDEX);
    }

    @Override // com.google.android.libraries.places.internal.zzbpj, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.zzg) {
            return;
        }
        this.zzg = true;
        this.zzc.execute(new zzbkn(this));
    }

    @Override // com.google.android.libraries.places.internal.zzbpj, java.io.Flushable
    public final void flush() throws IOException {
        if (this.zzg) {
            throw new IOException("closed");
        }
        int i14 = zzbom.zza;
        synchronized (this.zza) {
            try {
                if (this.zzf) {
                    return;
                }
                this.zzf = true;
                this.zzc.execute(new zzbkm(this));
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public final void zzb(zzbpj zzbpjVar, Socket socket) {
        C52609q.m165303x(this.zzh == null, "AsyncSink's becomeConnected should only be called once.");
        this.zzh = (zzbpj) C52609q.m165297r(zzbpjVar, "sink");
        this.zzi = (Socket) C52609q.m165297r(socket, "socket");
    }

    @Override // com.google.android.libraries.places.internal.zzbpj
    public final void zzc(zzbov zzbovVar, long j14) throws IOException {
        C52609q.m165297r(zzbovVar, "source");
        if (this.zzg) {
            throw new IOException("closed");
        }
        int i14 = zzbom.zza;
        synchronized (this.zza) {
            try {
                this.zzb.zzc(zzbovVar, j14);
                int i15 = this.zzl + this.zzk;
                this.zzl = i15;
                boolean z14 = false;
                this.zzk = 0;
                if (this.zzj || i15 <= 10000) {
                    if (!this.zze && !this.zzf && this.zzb.zzi() > 0) {
                        this.zze = true;
                    }
                    return;
                }
                this.zzj = true;
                z14 = true;
                if (!z14) {
                    this.zzc.execute(new zzbkl(this));
                    return;
                }
                try {
                    this.zzi.close();
                } catch (IOException e14) {
                    this.zzd.zzg(e14);
                }
            } finally {
            }
        }
    }

    public final /* synthetic */ Object zzd() {
        return this.zza;
    }

    public final /* synthetic */ zzbov zze() {
        return this.zzb;
    }

    public final /* synthetic */ zzbkr zzf() {
        return this.zzd;
    }

    public final /* synthetic */ void zzg(boolean z14) {
        this.zze = false;
    }

    public final /* synthetic */ void zzh(boolean z14) {
        this.zzf = false;
    }

    public final /* synthetic */ zzbpj zzi() {
        return this.zzh;
    }

    public final /* synthetic */ Socket zzj() {
        return this.zzi;
    }

    public final /* synthetic */ int zzk() {
        return this.zzk;
    }

    public final /* synthetic */ void zzl(int i14) {
        this.zzk = i14;
    }

    public final /* synthetic */ int zzm() {
        return this.zzl;
    }

    public final /* synthetic */ void zzn(int i14) {
        this.zzl = i14;
    }
}
