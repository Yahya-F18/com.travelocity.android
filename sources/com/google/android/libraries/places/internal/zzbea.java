package com.google.android.libraries.places.internal;

import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import mm3.C52603k;
import mm3.C52609q;
import mm3.C52614v;
import mm3.InterfaceC52616x;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbea implements zzavf, zzbkf {
    private final zzavg zza;
    private final String zzb;
    private final String zzc;
    private final zzbdt zzd;
    private final zzazt zze;
    private final ScheduledExecutorService zzf;
    private final zzauz zzg;
    private final zzaze zzh;
    private final zzatj zzi;
    private final boolean zzj;
    private final List zzk;
    private final zzaya zzl;
    private final zzbdu zzm;
    private volatile List zzn;
    private final C52614v zzo;
    private zzaxz zzp;
    private zzaxz zzq;
    private zzbge zzr;
    private zzbac zzu;
    private volatile zzbge zzv;
    private zzaxs zzx;
    private volatile zzatc zzy;
    private zzbcj zzz;
    private final Collection zzs = new ArrayList();
    private final zzbdf zzt = new zzbdh(this);
    private volatile zzauc zzw = zzauc.zza(zzaub.IDLE);

    public zzbea(zzavp zzavpVar, String str, String str2, zzbci zzbciVar, zzazt zzaztVar, ScheduledExecutorService scheduledExecutorService, InterfaceC52616x interfaceC52616x, zzaya zzayaVar, zzbdt zzbdtVar, zzauz zzauzVar, zzaze zzazeVar, zzazg zzazgVar, zzavg zzavgVar, zzatj zzatjVar, List list) {
        List listZza = zzavpVar.zza();
        C52609q.m165297r(listZza, "addressGroups");
        C52609q.m165284e(!listZza.isEmpty(), "addressGroups is empty");
        zzL(listZza, "addressGroups contains null entry");
        List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(listZza));
        this.zzn = listUnmodifiableList;
        this.zzm = new zzbdu(listUnmodifiableList);
        this.zzb = str;
        this.zzc = str2;
        this.zze = zzaztVar;
        this.zzf = scheduledExecutorService;
        this.zzo = (C52614v) interfaceC52616x.get();
        this.zzl = zzayaVar;
        this.zzd = zzbdtVar;
        this.zzg = zzauzVar;
        this.zzh = zzazeVar;
        this.zza = (zzavg) C52609q.m165297r(zzavgVar, "logId");
        this.zzi = (zzatj) C52609q.m165297r(zzatjVar, "channelLogger");
        this.zzk = list;
        this.zzj = ((Boolean) zzavpVar.zzc(zzawb.zzc)).booleanValue();
    }

    private final void zzK(zzauc zzaucVar) {
        this.zzl.zzc();
        if (this.zzw.zzc() != zzaucVar.zzc()) {
            C52609q.m165303x(this.zzw.zzc() != zzaub.SHUTDOWN, "Cannot transition out of SHUTDOWN to ".concat(zzaucVar.toString()));
            if (this.zzj && zzaucVar.zzc() == zzaub.TRANSIENT_FAILURE) {
                this.zzw = zzauc.zza(zzaub.IDLE);
            } else {
                this.zzw = zzaucVar;
            }
            zzbdt zzbdtVar = this.zzd;
            C52609q.m165303x(true, "listener is null");
            ((zzbfo) zzbdtVar).zza.zza(zzaucVar);
        }
    }

    private static void zzL(List list, String str) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C52609q.m165297r(it.next(), str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String zzM(zzaxs zzaxsVar) {
        StringBuilder sb4 = new StringBuilder();
        sb4.append(zzaxsVar.zzg());
        if (zzaxsVar.zzh() != null) {
            sb4.append("(");
            sb4.append(zzaxsVar.zzh());
            sb4.append(")");
        }
        if (zzaxsVar.zzi() != null) {
            sb4.append("[");
            sb4.append(zzaxsVar.zzi());
            sb4.append("]");
        }
        return sb4.toString();
    }

    public final String toString() {
        return C52603k.m165256c(this).m165260c("logId", this.zza.zzc()).m165261d("addressGroups", this.zzn).toString();
    }

    public final /* synthetic */ zzbac zzA() {
        return this.zzu;
    }

    public final /* synthetic */ void zzB(zzbac zzbacVar) {
        this.zzu = null;
    }

    public final /* synthetic */ zzbge zzC() {
        return this.zzv;
    }

    public final /* synthetic */ void zzD(zzbge zzbgeVar) {
        this.zzv = zzbgeVar;
    }

    public final /* synthetic */ zzauc zzE() {
        return this.zzw;
    }

    public final /* synthetic */ zzaxs zzF() {
        return this.zzx;
    }

    public final /* synthetic */ void zzG(zzaxs zzaxsVar) {
        this.zzx = zzaxsVar;
    }

    public final /* synthetic */ void zzH(zzatc zzatcVar) {
        this.zzy = zzatcVar;
    }

    public final /* synthetic */ void zzI(zzbcj zzbcjVar) {
        this.zzz = null;
    }

    @Override // com.google.android.libraries.places.internal.zzbkf
    public final zzazr zza() {
        zzbge zzbgeVar = this.zzv;
        if (zzbgeVar != null) {
            return zzbgeVar;
        }
        zzaya zzayaVar = this.zzl;
        zzayaVar.zzb(new zzbdj(this));
        zzayaVar.zza();
        return null;
    }

    public final void zzb(List list) {
        C52609q.m165297r(list, "newAddressGroups");
        zzL(list, "newAddressGroups contains null entry");
        C52609q.m165284e(!list.isEmpty(), "newAddressGroups is empty");
        zzbdl zzbdlVar = new zzbdl(this, Collections.unmodifiableList(new ArrayList(list)));
        zzaya zzayaVar = this.zzl;
        zzayaVar.zzb(zzbdlVar);
        zzayaVar.zza();
    }

    @Override // com.google.android.libraries.places.internal.zzavl
    public final zzavg zzc() {
        return this.zza;
    }

    public final void zzd(zzaxs zzaxsVar) {
        zzbdm zzbdmVar = new zzbdm(this, zzaxsVar);
        zzaya zzayaVar = this.zzl;
        zzayaVar.zzb(zzbdmVar);
        zzayaVar.zza();
    }

    public final void zze(zzaxs zzaxsVar) {
        zzd(zzaxsVar);
        zzbdp zzbdpVar = new zzbdp(this, zzaxsVar);
        zzaya zzayaVar = this.zzl;
        zzayaVar.zzb(zzbdpVar);
        zzayaVar.zza();
    }

    public final /* synthetic */ void zzf() {
        zzauu zzauuVar;
        this.zzl.zzc();
        C52609q.m165303x(this.zzp == null, "Should have no reconnectTask scheduled");
        if (this.zzm.zzb()) {
            this.zzo.m165331f().m165332g();
        }
        SocketAddress socketAddressZze = this.zzm.zze();
        byte[] bArr = null;
        if (socketAddressZze instanceof zzauu) {
            zzauu zzauuVar2 = (zzauu) socketAddressZze;
            zzauuVar = zzauuVar2;
            socketAddressZze = zzauuVar2.zzd();
        } else {
            zzauuVar = null;
        }
        zzatc zzatcVarZzf = this.zzm.zzf();
        String str = (String) zzatcVarZzf.zza(zzauo.zza);
        zzazs zzazsVar = new zzazs();
        if (str == null) {
            str = this.zzb;
        }
        zzazsVar.zzb(str);
        zzazsVar.zzd(zzatcVarZzf);
        zzazsVar.zzf(this.zzc);
        zzazsVar.zzh(zzauuVar);
        zzbdz zzbdzVar = new zzbdz();
        zzbdzVar.zza = this.zza;
        zzbds zzbdsVar = new zzbds(this.zze.zza(socketAddressZze, zzazsVar, zzbdzVar), this.zzh, bArr);
        zzbdzVar.zza = zzbdsVar.zzc();
        this.zzg.zzd(zzbdsVar);
        this.zzu = zzbdsVar;
        this.zzs.add(zzbdsVar);
        zzbdsVar.zzap(new zzbdy(this, zzbdsVar));
        this.zzi.zzb(2, "Started transport {0}", zzbdzVar.zza);
    }

    public final /* synthetic */ void zzg(zzaxs zzaxsVar) {
        this.zzl.zzc();
        zzK(zzauc.zzb(zzaxsVar));
        if (this.zzj) {
            return;
        }
        if (this.zzz == null) {
            this.zzz = new zzbcj();
        }
        long jZza = this.zzz.zza();
        C52614v c52614v = this.zzo;
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        long jM165329d = jZza - c52614v.m165329d(timeUnit);
        this.zzi.zzb(2, "TRANSIENT_FAILURE ({0}). Will reconnect after {1} ns", zzM(zzaxsVar), Long.valueOf(jM165329d));
        C52609q.m165303x(this.zzp == null, "previous reconnectTask is not done");
        this.zzp = this.zzl.zzd(new zzbdi(this), jM165329d, timeUnit, this.zzf);
    }

    public final /* synthetic */ void zzh(zzaub zzaubVar) {
        this.zzl.zzc();
        zzK(zzauc.zza(zzaubVar));
    }

    public final /* synthetic */ void zzi() {
        zzbdn zzbdnVar = new zzbdn(this);
        zzaya zzayaVar = this.zzl;
        zzayaVar.zzb(zzbdnVar);
        zzayaVar.zza();
    }

    public final /* synthetic */ void zzj(zzbac zzbacVar, boolean z14) {
        zzbdo zzbdoVar = new zzbdo(this, zzbacVar, z14);
        zzaya zzayaVar = this.zzl;
        zzayaVar.zzb(zzbdoVar);
        zzayaVar.zza();
    }

    public final /* synthetic */ void zzk() {
        this.zzl.zzc();
        zzaxz zzaxzVar = this.zzp;
        if (zzaxzVar != null) {
            zzaxzVar.zza();
            this.zzp = null;
            this.zzz = null;
        }
    }

    public final /* synthetic */ zzbdt zzl() {
        return this.zzd;
    }

    public final /* synthetic */ ScheduledExecutorService zzm() {
        return this.zzf;
    }

    public final /* synthetic */ zzauz zzn() {
        return this.zzg;
    }

    public final /* synthetic */ zzatj zzo() {
        return this.zzi;
    }

    public final /* synthetic */ List zzp() {
        return this.zzk;
    }

    public final /* synthetic */ zzaya zzq() {
        return this.zzl;
    }

    public final /* synthetic */ zzbdu zzr() {
        return this.zzm;
    }

    public final /* synthetic */ void zzs(List list) {
        this.zzn = list;
    }

    public final /* synthetic */ void zzt(zzaxz zzaxzVar) {
        this.zzp = null;
    }

    public final /* synthetic */ zzaxz zzu() {
        return this.zzq;
    }

    public final /* synthetic */ void zzv(zzaxz zzaxzVar) {
        this.zzq = zzaxzVar;
    }

    public final /* synthetic */ zzbge zzw() {
        return this.zzr;
    }

    public final /* synthetic */ void zzx(zzbge zzbgeVar) {
        this.zzr = zzbgeVar;
    }

    public final /* synthetic */ Collection zzy() {
        return this.zzs;
    }

    public final /* synthetic */ zzbdf zzz() {
        return this.zzt;
    }
}
