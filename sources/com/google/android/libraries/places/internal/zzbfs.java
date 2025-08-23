package com.google.android.libraries.places.internal;

import io.ably.lib.transport.Defaults;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;
import mm3.C52603k;
import mm3.C52609q;
import mm3.C52614v;
import mm3.InterfaceC52616x;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbfs extends zzawg implements zzavf {
    static final Logger zza = Logger.getLogger(zzbfs.class.getName());
    private static final zzatl zzai;
    static final zzaxs zzb;
    static final zzaxs zzc;
    static final zzaxs zzd;
    private static final zzbgc zzg;
    private static final zzavc zzh;
    private static final zzavt zzi;
    private final List zzA;
    private final String zzB;
    private zzaxe zzC;
    private boolean zzD;
    private zzbfa zzE;
    private volatile zzavz zzF;
    private boolean zzG;
    private final Set zzH;
    private Collection zzI;
    private final Object zzJ;
    private final Set zzK;
    private final zzbbd zzL;
    private final zzbfr zzM;
    private final AtomicBoolean zzN;
    private boolean zzO;
    private boolean zzP;
    private volatile boolean zzQ;
    private final CountDownLatch zzR;
    private final zzazd zzS;
    private final zzaze zzT;
    private final zzazg zzU;
    private final zzatj zzV;
    private final zzauz zzW;
    private final zzbfm zzX;
    private zzbgc zzY;
    private boolean zzZ;
    private final boolean zzaa;
    private final zzbim zzab;
    private final long zzac;
    private final long zzad;
    private final boolean zzae;
    private final zzbgd zzaf;
    private final zzber zzag;
    private final zzbht zzah;
    private int zzaj;
    private final zzbjx zzak;
    private final zzbci zzal;
    final zzaya zze;
    final zzbdf zzf;
    private final zzavg zzj;
    private final String zzk;
    private final URI zzl;
    private final zzaxf zzm;
    private final zzawx zzn;
    private final zzayy zzo;
    private final zzazt zzp;
    private final zzbfn zzq;
    private final Executor zzr;
    private final zzbev zzs;
    private final zzbev zzt;
    private final zzbkd zzu;
    private final zzaum zzv;
    private final InterfaceC52616x zzw;
    private final long zzx;
    private final zzbae zzy;
    private final zzath zzz;

    static {
        zzaxs zzaxsVar = zzaxs.zzi;
        zzb = zzaxsVar.zze("Channel shutdownNow invoked");
        zzc = zzaxsVar.zze("Channel shutdown invoked");
        zzd = zzaxsVar.zze("Subchannel shutdown invoked");
        zzg = new zzbgc(null, new HashMap(), new HashMap(), null, null, null);
        zzh = new zzbei();
        zzi = new zzben();
        zzai = new zzbep();
    }

    public zzbfs(zzbfx zzbfxVar, zzazt zzaztVar, URI uri, zzaxf zzaxfVar, zzbci zzbciVar, zzbjx zzbjxVar, InterfaceC52616x interfaceC52616x, List list, zzbkd zzbkdVar) {
        zzaya zzayaVar = new zzaya(new zzbeo(this));
        this.zze = zzayaVar;
        this.zzy = new zzbae();
        this.zzH = new HashSet(16, 0.75f);
        this.zzJ = new Object();
        this.zzK = new HashSet(1, 0.75f);
        byte[] bArr = null;
        this.zzM = new zzbfr(this, bArr);
        this.zzN = new AtomicBoolean(false);
        this.zzR = new CountDownLatch(1);
        this.zzaj = 1;
        this.zzY = zzg;
        this.zzZ = false;
        this.zzab = new zzbim();
        int i14 = zzauj.zza;
        zzbeu zzbeuVar = new zzbeu(this, bArr);
        this.zzaf = zzbeuVar;
        this.zzf = new zzbew(this, null);
        this.zzag = new zzber(this, null);
        String str = (String) C52609q.m165297r(zzbfxVar.zzf, "target");
        this.zzk = str;
        zzavg zzavgVarZzb = zzavg.zzb("Channel", str);
        this.zzj = zzavgVarZzb;
        this.zzu = (zzbkd) C52609q.m165297r(zzbkdVar, "timeProvider");
        zzbjx zzbjxVar2 = (zzbjx) C52609q.m165297r(zzbfxVar.zzm, "executorPool");
        this.zzak = zzbjxVar2;
        Executor executor = (Executor) C52609q.m165297r((Executor) zzbjxVar2.zzb(), "executor");
        this.zzr = executor;
        zzbev zzbevVar = new zzbev((zzbjx) C52609q.m165297r(zzbfxVar.zzn, "offloadExecutorPool"));
        this.zzt = zzbevVar;
        zzazc zzazcVar = new zzazc(zzaztVar, null, zzbevVar);
        this.zzp = zzazcVar;
        new zzazc(zzaztVar, null, zzbevVar);
        zzbfn zzbfnVar = new zzbfn(zzazcVar.zzb(), null);
        this.zzq = zzbfnVar;
        long jZza = zzbkdVar.zza();
        StringBuilder sb4 = new StringBuilder(String.valueOf(str).length() + 14);
        sb4.append("Channel for '");
        sb4.append(str);
        sb4.append("'");
        zzazg zzazgVar = new zzazg(zzavgVarZzb, 0, jZza, sb4.toString());
        this.zzU = zzazgVar;
        zzazf zzazfVar = new zzazf(zzazgVar, zzbkdVar);
        this.zzV = zzazfVar;
        zzaxk zzaxkVar = zzbda.zzk;
        this.zzae = true;
        zzayy zzayyVar = new zzayy(zzawf.zza(), zzbfxVar.zzh);
        this.zzo = zzayyVar;
        this.zzl = (URI) C52609q.m165297r(uri, "targetUri");
        this.zzm = (zzaxf) C52609q.m165297r(zzaxfVar, "nameResolverProvider");
        zzbjj zzbjjVar = new zzbjj(true, 5, 5, zzayyVar);
        zzaww zzawwVarZzg = zzawx.zzg();
        zzbfxVar.zzb();
        zzawwVarZzg.zza(Defaults.TLS_PORT);
        zzawwVarZzg.zzb(zzaxkVar);
        zzawwVarZzg.zzc(zzayaVar);
        zzawwVarZzg.zzd(zzbfnVar);
        zzawwVarZzg.zze(zzbjjVar);
        zzawwVarZzg.zzf(zzazfVar);
        zzawwVarZzg.zzg(zzbevVar);
        zzawx zzawxVarZzh = zzawwVarZzg.zzh();
        this.zzn = zzawxVarZzh;
        this.zzC = zzf(uri, null, zzaxfVar, zzawxVarZzh);
        this.zzs = new zzbev(zzbjxVar);
        zzbbd zzbbdVar = new zzbbd(executor, zzayaVar);
        this.zzL = zzbbdVar;
        zzbbdVar.zzap(zzbeuVar);
        this.zzal = zzbciVar;
        this.zzaa = true;
        zzbfm zzbfmVar = new zzbfm(this, this.zzC.zza(), null);
        this.zzX = zzbfmVar;
        this.zzz = zzato.zza(zzbfmVar, list);
        this.zzA = new ArrayList(zzbfxVar.zze);
        this.zzw = (InterfaceC52616x) C52609q.m165297r(interfaceC52616x, "stopwatchSupplier");
        long j14 = zzbfxVar.zzk;
        if (j14 == -1) {
            this.zzx = -1L;
        } else {
            C52609q.m165290k(j14 >= zzbfx.zzb, "invalid idleTimeoutMillis %s", j14);
            this.zzx = zzbfxVar.zzk;
        }
        this.zzah = new zzbht(new zzbex(this, null), zzayaVar, zzazcVar.zzb(), C52614v.m165328c());
        this.zzv = (zzaum) C52609q.m165297r(zzbfxVar.zzi, "decompressorRegistry");
        this.zzB = zzbfxVar.zzg;
        this.zzad = 16777216L;
        this.zzac = 1048576L;
        zzbek zzbekVar = new zzbek(this, zzbkdVar);
        this.zzS = zzbekVar;
        this.zzT = zzbekVar.zza();
        zzauz zzauzVar = (zzauz) C52609q.m165296q(zzbfxVar.zzl);
        this.zzW = zzauzVar;
        zzauzVar.zzc(this);
        zzawv.zza();
    }

    private final void zzam(boolean z14) {
        this.zze.zzc();
        if (z14) {
            C52609q.m165303x(this.zzD, "nameResolver is not started");
            C52609q.m165303x(this.zzE != null, "lbHelper is null");
        }
        zzaxe zzaxeVar = this.zzC;
        if (zzaxeVar != null) {
            zzaxeVar.zzc();
            this.zzD = false;
            if (z14) {
                this.zzC = zzf(this.zzl, null, this.zzm, this.zzn);
            } else {
                this.zzC = null;
            }
        }
        zzbfa zzbfaVar = this.zzE;
        if (zzbfaVar != null) {
            zzbfaVar.zza.zzb();
            this.zzE = null;
        }
        this.zzF = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzan, reason: merged with bridge method [inline-methods] */
    public final void zzm() {
        long j14 = this.zzx;
        if (j14 == -1) {
            return;
        }
        this.zzah.zza(j14, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzao, reason: merged with bridge method [inline-methods] */
    public final void zzo(zzavz zzavzVar) {
        this.zzF = zzavzVar;
        this.zzL.zzg(zzavzVar);
    }

    public static zzaxe zzf(URI uri, String str, zzaxf zzaxfVar, zzawx zzawxVar) {
        zzaxe zzaxeVarZza = zzaxfVar.zza(uri, zzawxVar);
        if (zzaxeVarZza != null) {
            return new zzbji(zzaxeVarZza, new zzayz(new zzbci(), zzawxVar.zzd(), zzawxVar.zzc()), zzawxVar.zzc());
        }
        throw new IllegalArgumentException("cannot create a NameResolver for ".concat(String.valueOf(uri)));
    }

    public final String toString() {
        return C52603k.m165256c(this).m165260c("logId", this.zzj.zzc()).m165261d("target", this.zzk).toString();
    }

    public final /* synthetic */ zzbae zzA() {
        return this.zzy;
    }

    public final /* synthetic */ List zzB() {
        return this.zzA;
    }

    public final /* synthetic */ String zzC() {
        return this.zzB;
    }

    public final /* synthetic */ zzaxe zzD() {
        return this.zzC;
    }

    public final /* synthetic */ zzbfa zzE() {
        return this.zzE;
    }

    public final /* synthetic */ boolean zzF() {
        return this.zzG;
    }

    public final /* synthetic */ Set zzG() {
        return this.zzH;
    }

    public final /* synthetic */ Collection zzH() {
        return this.zzI;
    }

    public final /* synthetic */ void zzI(Collection collection) {
        this.zzI = collection;
    }

    public final /* synthetic */ Object zzJ() {
        return this.zzJ;
    }

    public final /* synthetic */ zzbbd zzK() {
        return this.zzL;
    }

    public final /* synthetic */ zzbfr zzL() {
        return this.zzM;
    }

    public final /* synthetic */ AtomicBoolean zzM() {
        return this.zzN;
    }

    public final /* synthetic */ boolean zzN() {
        return this.zzO;
    }

    public final /* synthetic */ void zzO(boolean z14) {
        this.zzO = true;
    }

    public final /* synthetic */ boolean zzP() {
        return this.zzP;
    }

    public final /* synthetic */ void zzQ(boolean z14) {
        this.zzP = true;
    }

    public final /* synthetic */ boolean zzR() {
        return this.zzQ;
    }

    public final /* synthetic */ zzazd zzS() {
        return this.zzS;
    }

    public final /* synthetic */ zzaze zzT() {
        return this.zzT;
    }

    public final /* synthetic */ zzazg zzU() {
        return this.zzU;
    }

    public final /* synthetic */ zzatj zzV() {
        return this.zzV;
    }

    public final /* synthetic */ zzauz zzW() {
        return this.zzW;
    }

    public final /* synthetic */ zzbfm zzX() {
        return this.zzX;
    }

    public final /* synthetic */ zzbgc zzY() {
        return this.zzY;
    }

    public final /* synthetic */ void zzZ(zzbgc zzbgcVar) {
        this.zzY = zzbgcVar;
    }

    @Override // com.google.android.libraries.places.internal.zzath
    public final zzatl zza(zzawu zzawuVar, zzatg zzatgVar) {
        return this.zzz.zza(zzawuVar, zzatgVar);
    }

    public final /* synthetic */ boolean zzaa() {
        return this.zzZ;
    }

    public final /* synthetic */ void zzab(boolean z14) {
        this.zzZ = true;
    }

    public final /* synthetic */ boolean zzac() {
        return this.zzaa;
    }

    public final /* synthetic */ zzbim zzad() {
        return this.zzab;
    }

    public final /* synthetic */ long zzae() {
        return this.zzac;
    }

    public final /* synthetic */ long zzaf() {
        return this.zzad;
    }

    public final /* synthetic */ boolean zzag() {
        return this.zzae;
    }

    public final /* synthetic */ zzber zzah() {
        return this.zzag;
    }

    public final /* synthetic */ int zzaj() {
        return this.zzaj;
    }

    public final /* synthetic */ void zzak(int i14) {
        this.zzaj = i14;
    }

    public final /* synthetic */ zzbci zzal() {
        return this.zzal;
    }

    @Override // com.google.android.libraries.places.internal.zzath
    public final String zzb() {
        return this.zzz.zzb();
    }

    @Override // com.google.android.libraries.places.internal.zzavl
    public final zzavg zzc() {
        return this.zzj;
    }

    @Override // com.google.android.libraries.places.internal.zzawg
    public final /* bridge */ /* synthetic */ zzawg zzd() {
        zzg();
        return this;
    }

    public final void zze() {
        this.zze.zzc();
        if (this.zzN.get() || this.zzG) {
            return;
        }
        if (this.zzf.zzb()) {
            this.zzah.zzb(false);
        } else {
            zzm();
        }
        if (this.zzE == null) {
            this.zzV.zza(2, "Exiting idle mode");
            zzbfa zzbfaVar = new zzbfa(this, null);
            zzbfaVar.zza = new zzayt(this.zzo, zzbfaVar);
            this.zzE = zzbfaVar;
            this.zzy.zza(zzaub.CONNECTING);
            this.zzC.zzb(new zzbfc(this, zzbfaVar, this.zzC));
            this.zzD = true;
        }
    }

    public final zzbfs zzg() {
        this.zzV.zza(1, "shutdownNow() called");
        this.zzV.zza(1, "shutdown() called");
        if (this.zzN.compareAndSet(false, true)) {
            zzaya zzayaVar = this.zze;
            zzayaVar.zzb(new zzbel(this));
            zzayaVar.zza();
            zzbfm zzbfmVar = this.zzX;
            zzaya zzayaVar2 = zzbfmVar.zza.zze;
            zzayaVar2.zzb(new zzbfe(zzbfmVar));
            zzayaVar2.zza();
            zzaya zzayaVar3 = this.zze;
            zzayaVar3.zzb(new zzbej(this));
            zzayaVar3.zza();
        }
        zzbfm zzbfmVar2 = this.zzX;
        zzaya zzayaVar4 = zzbfmVar2.zza.zze;
        zzayaVar4.zzb(new zzbff(zzbfmVar2));
        zzayaVar4.zza();
        zzaya zzayaVar5 = this.zze;
        zzayaVar5.zzb(new zzbem(this));
        zzayaVar5.zza();
        return this;
    }

    public final void zzh(Throwable th4) {
        if (this.zzG) {
            return;
        }
        this.zzG = true;
        try {
            this.zzah.zzb(true);
            zzam(false);
        } finally {
            zzo(new zzavr(zzavu.zzc(zzaxs.zzh.zze("Panic! This is a bug!").zzd(th4))));
            this.zzX.zzc(null);
            this.zzV.zza(4, "PANIC! Entering TRANSIENT_FAILURE");
            this.zzy.zza(zzaub.TRANSIENT_FAILURE);
        }
    }

    public final /* synthetic */ void zzi() {
        if (this.zzO) {
            Iterator it = this.zzH.iterator();
            while (it.hasNext()) {
                ((zzbea) it.next()).zze(zzb);
            }
            Iterator it4 = this.zzK.iterator();
            if (it4.hasNext()) {
                throw null;
            }
        }
    }

    public final /* synthetic */ void zzj(boolean z14) {
        zzam(false);
    }

    public final /* synthetic */ void zzk() {
        zzam(true);
        this.zzL.zzg(null);
        this.zzV.zza(2, "Entering IDLE state");
        this.zzy.zza(zzaub.IDLE);
        if (this.zzf.zzc(this.zzJ, this.zzL)) {
            zze();
        }
    }

    public final /* synthetic */ void zzl(boolean z14) {
        this.zzah.zzb(true);
    }

    public final /* synthetic */ void zzn() {
        this.zze.zzc();
        if (this.zzD) {
            this.zzC.zzd();
        }
    }

    public final /* synthetic */ Executor zzp(zzatg zzatgVar) {
        Executor executorZzj = zzatgVar.zzj();
        return executorZzj == null ? this.zzr : executorZzj;
    }

    public final /* synthetic */ void zzq() {
        if (!this.zzQ && this.zzN.get() && this.zzH.isEmpty() && this.zzK.isEmpty()) {
            this.zzV.zza(2, "Terminated");
            this.zzW.zzf(this);
            this.zzak.zzc(this.zzr);
            this.zzs.zzb();
            this.zzt.zzb();
            this.zzp.close();
            this.zzQ = true;
            this.zzR.countDown();
        }
    }

    public final /* synthetic */ zzazt zzu() {
        return this.zzp;
    }

    public final /* synthetic */ zzbfn zzv() {
        return this.zzq;
    }

    public final /* synthetic */ Executor zzw() {
        return this.zzr;
    }

    public final /* synthetic */ zzbkd zzx() {
        return this.zzu;
    }

    public final /* synthetic */ zzaum zzy() {
        return this.zzv;
    }

    public final /* synthetic */ InterfaceC52616x zzz() {
        return this.zzw;
    }
}
