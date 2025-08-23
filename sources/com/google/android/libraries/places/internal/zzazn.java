package com.google.android.libraries.places.internal;

import com.expedia.p125lx.common.MapConstants;
import com.google.common.util.concurrent.C19208p;
import java.nio.charset.Charset;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import mm3.C52603k;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzazn extends zzatl {
    private static final Logger zza = Logger.getLogger(zzazn.class.getName());
    private static final double zzb;
    private final zzawu zzc;
    private final Executor zzd;
    private final boolean zze;
    private final zzaze zzf;
    private final zzaug zzg;
    private zzazh zzh;
    private final boolean zzi;
    private zzatg zzj;
    private zzazo zzk;
    private boolean zzl;
    private boolean zzm;
    private final ScheduledExecutorService zzn;
    private zzaum zzo = zzaum.zza();
    private final zzber zzp;

    static {
        "gzip".getBytes(Charset.forName("US-ASCII"));
        zzb = TimeUnit.SECONDS.toNanos(1L);
    }

    public zzazn(zzawu zzawuVar, Executor executor, zzatg zzatgVar, zzber zzberVar, ScheduledExecutorService scheduledExecutorService, zzaze zzazeVar, zzavc zzavcVar) {
        int i14 = zzaty.zza;
        this.zzc = zzawuVar;
        zzawuVar.zzb();
        System.identityHashCode(this);
        int i15 = zzbom.zza;
        if (executor == C19208p.m52277a()) {
            this.zzd = new zzbjk();
            this.zze = true;
        } else {
            this.zzd = new zzbjo(executor);
            this.zze = false;
        }
        this.zzf = zzazeVar;
        this.zzg = zzaug.zza();
        this.zzi = zzawuVar.zza() == zzawt.UNARY || zzawuVar.zza() == zzawt.SERVER_STREAMING;
        this.zzj = zzatgVar;
        this.zzp = zzberVar;
        this.zzn = scheduledExecutorService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzq, reason: merged with bridge method [inline-methods] */
    public final zzauj zzg() {
        zzauj zzaujVarZzb = this.zzj.zzb();
        if (zzaujVarZzb == null) {
            return null;
        }
        return zzaujVarZzb;
    }

    private final void zzr(Object obj) {
        C52609q.m165303x(this.zzk != null, "Not started");
        C52609q.m165303x(!this.zzl, "call was cancelled");
        C52609q.m165303x(!this.zzm, "call was half-closed");
        try {
            zzazo zzazoVar = this.zzk;
            if (zzazoVar instanceof zzbjd) {
                ((zzbjd) zzazoVar).zzi(obj);
            } else {
                zzazoVar.zzt(this.zzc.zze(obj));
            }
            if (this.zzi) {
                return;
            }
            this.zzk.zzu();
        } catch (Error e14) {
            this.zzk.zzl(zzaxs.zzb.zze("Client sendMessage() failed with Error"));
            throw e14;
        } catch (RuntimeException e15) {
            this.zzk.zzl(zzaxs.zzb.zzd(e15).zze("Failed to stream message"));
        }
    }

    public final String toString() {
        return C52603k.m165256c(this).m165261d("method", this.zzc).toString();
    }

    @Override // com.google.android.libraries.places.internal.zzatl
    public final void zza(zzatk zzatkVar, zzawq zzawqVar) {
        zzazo zzbeqVar;
        int i14 = zzbom.zza;
        C52609q.m165303x(this.zzk == null, "Already started");
        C52609q.m165303x(!this.zzl, "call was cancelled");
        C52609q.m165297r(zzatkVar, "observer");
        C52609q.m165297r(zzawqVar, "headers");
        zzatg zzatgVar = this.zzj;
        zzatf zzatfVar = zzbga.zza;
        zzbga zzbgaVar = (zzbga) zzatgVar.zzi(zzatfVar);
        if (zzbgaVar != null) {
            Long l14 = zzbgaVar.zzb;
            if (l14 != null) {
                zzauj zzaujVarZza = zzauj.zza(l14.longValue(), TimeUnit.NANOSECONDS);
                zzauj zzaujVarZzb = this.zzj.zzb();
                if (zzaujVarZzb == null || zzaujVarZza.compareTo(zzaujVarZzb) < 0) {
                    this.zzj = this.zzj.zza(zzaujVarZza);
                }
            }
            Boolean bool = zzbgaVar.zzc;
            if (bool != null) {
                this.zzj = bool.booleanValue() ? this.zzj.zzc() : this.zzj.zzd();
            }
            if (zzbgaVar.zzd != null) {
                Integer numZzn = this.zzj.zzn();
                if (numZzn != null) {
                    this.zzj = this.zzj.zzl(Math.min(numZzn.intValue(), zzbgaVar.zzd.intValue()));
                } else {
                    this.zzj = this.zzj.zzl(zzbgaVar.zzd.intValue());
                }
            }
            if (zzbgaVar.zze != null) {
                Integer numZzo = this.zzj.zzo();
                if (numZzo != null) {
                    this.zzj = this.zzj.zzm(Math.min(numZzo.intValue(), zzbgaVar.zze.intValue()));
                } else {
                    this.zzj = this.zzj.zzm(zzbgaVar.zze.intValue());
                }
            }
        }
        zzatw zzatwVar = zzatv.zza;
        zzaum zzaumVar = this.zzo;
        zzawqVar.zzd(zzbda.zzf);
        zzawqVar.zzd(zzbda.zzb);
        zzawm zzawmVar = zzbda.zzc;
        zzawqVar.zzd(zzawmVar);
        byte[] bArrZza = zzave.zza(zzaumVar);
        if (bArrZza.length != 0) {
            zzawqVar.zzc(zzawmVar, bArrZza);
        }
        zzawqVar.zzd(zzbda.zzd);
        zzawqVar.zzd(zzbda.zze);
        zzauj zzaujVarZzg = zzg();
        boolean z14 = zzaujVarZzg != null && zzaujVarZzg.equals(null);
        zzazh zzazhVar = new zzazh(this, zzaujVarZzg, z14);
        this.zzh = zzazhVar;
        if (zzaujVarZzg == null || zzazhVar.zzd() > 0) {
            zzber zzberVar = this.zzp;
            zzawu zzawuVar = this.zzc;
            zzatg zzatgVar2 = this.zzj;
            zzaug zzaugVar = this.zzg;
            if (zzberVar.zzb.zzag()) {
                zzbga zzbgaVar2 = (zzbga) zzatgVar2.zzi(zzatfVar);
                zzbeqVar = new zzbeq(zzberVar, zzawuVar, zzawqVar, zzatgVar2, zzbgaVar2 == null ? null : zzbgaVar2.zzf, zzbgaVar2 != null ? zzbgaVar2.zzg : null, zzaugVar);
            } else {
                zzats[] zzatsVarArrZzf = zzbda.zzf(zzatgVar2, zzawqVar, 0, false);
                zzaug zzaugVarZzb = zzaugVar.zzb();
                try {
                    zzbeqVar = zzberVar.zzb.zzK().zzb(zzawuVar, zzawqVar, zzatgVar2, zzatsVarArrZzf);
                } finally {
                    zzaugVar.zzc(zzaugVarZzb);
                }
            }
            this.zzk = zzbeqVar;
        } else {
            zzats[] zzatsVarArrZzf2 = zzbda.zzf(this.zzj, zzawqVar, 0, false);
            String str = true != z14 ? "CallOptions" : "Context";
            Long l15 = (Long) this.zzj.zzi(zzats.zza);
            double dZzd = this.zzh.zzd();
            double d14 = zzb;
            this.zzk = new zzbck(zzaxs.zzd.zze(String.format("ClientCall started after %s deadline was exceeded %.9f seconds ago. Name resolution delay %.9f seconds.", str, Double.valueOf(dZzd / d14), Double.valueOf(l15 == null ? MapConstants.DEFAULT_COORDINATE : l15.longValue() / d14))), zzazp.PROCESSED, zzatsVarArrZzf2);
        }
        if (this.zze) {
            this.zzk.zzr();
        }
        if (this.zzj.zzn() != null) {
            this.zzk.zzc(this.zzj.zzn().intValue());
        }
        if (this.zzj.zzo() != null) {
            this.zzk.zzb(this.zzj.zzo().intValue());
        }
        if (zzaujVarZzg != null) {
            this.zzk.zza(zzaujVarZzg);
        }
        this.zzk.zzv(zzatwVar);
        this.zzk.zzd(this.zzo);
        this.zzf.zza();
        this.zzk.zzf(new zzazm(this, zzatkVar));
        this.zzh.zza();
    }

    @Override // com.google.android.libraries.places.internal.zzatl
    public final void zzb(int i14) {
        int i15 = zzbom.zza;
        C52609q.m165303x(this.zzk != null, "Not started");
        C52609q.m165284e(true, "Number requested must be non-negative");
        this.zzk.zzs(2);
    }

    @Override // com.google.android.libraries.places.internal.zzatl
    public final void zzc(String str, Throwable th4) {
        int i14 = zzbom.zza;
        if (str == null && th4 == null) {
            CancellationException cancellationException = new CancellationException("Cancelled without a message or cause");
            zza.logp(Level.WARNING, "io.grpc.internal.ClientCallImpl", "cancelInternal", "Cancelling without a message or cause is suboptimal", (Throwable) cancellationException);
            th4 = cancellationException;
        }
        if (this.zzl) {
            return;
        }
        this.zzl = true;
        try {
            if (this.zzk != null) {
                zzaxs zzaxsVar = zzaxs.zzb;
                zzaxs zzaxsVarZze = str != null ? zzaxsVar.zze(str) : zzaxsVar.zze("Call cancelled without message");
                if (th4 != null) {
                    zzaxsVarZze = zzaxsVarZze.zzd(th4);
                }
                this.zzk.zzl(zzaxsVarZze);
            }
            zzazh zzazhVar = this.zzh;
            if (zzazhVar != null) {
                zzazhVar.zzb();
            }
        } finally {
        }
    }

    @Override // com.google.android.libraries.places.internal.zzatl
    public final void zzd() {
        int i14 = zzbom.zza;
        C52609q.m165303x(this.zzk != null, "Not started");
        C52609q.m165303x(!this.zzl, "call was cancelled");
        C52609q.m165303x(!this.zzm, "call already half-closed");
        this.zzm = true;
        this.zzk.zzk();
    }

    @Override // com.google.android.libraries.places.internal.zzatl
    public final void zze(Object obj) {
        int i14 = zzbom.zza;
        zzr(obj);
    }

    public final zzazn zzf(zzaum zzaumVar) {
        this.zzo = zzaumVar;
        return this;
    }

    public final /* synthetic */ zzawu zzi() {
        return this.zzc;
    }

    public final /* synthetic */ Executor zzj() {
        return this.zzd;
    }

    public final /* synthetic */ zzaze zzk() {
        return this.zzf;
    }

    public final /* synthetic */ zzaug zzl() {
        return this.zzg;
    }

    public final /* synthetic */ zzazh zzm() {
        return this.zzh;
    }

    public final /* synthetic */ zzatg zzn() {
        return this.zzj;
    }

    public final /* synthetic */ zzazo zzo() {
        return this.zzk;
    }

    public final /* synthetic */ ScheduledExecutorService zzp() {
        return this.zzn;
    }
}
