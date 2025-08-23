package com.google.android.libraries.places.internal;

import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import mm3.C52609q;
import nm3.AbstractC55507l0;
import nm3.C55537v0;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbgz extends zzawb {
    private static final Logger zzf = Logger.getLogger(zzbgz.class.getName());
    private final zzavs zzg;
    private final Map zzh = new HashMap();
    private final zzbgt zzi = new zzbgt(AbstractC55507l0.m172888A());
    private int zzj = 0;
    private boolean zzk = true;
    private zzaxz zzl = null;
    private zzaub zzm;
    private zzaub zzn;
    private final boolean zzo;
    private boolean zzp;
    private zzaxz zzq;
    private final boolean zzr;
    private zzbcj zzs;

    public zzbgz(zzavs zzavsVar) {
        boolean z14 = false;
        zzaub zzaubVar = zzaub.IDLE;
        this.zzm = zzaubVar;
        this.zzn = zzaubVar;
        if (!zzf()) {
            int i14 = zzbhh.zza;
            if (zzbda.zzj("GRPC_PF_USE_HAPPY_EYEBALLS", false)) {
                z14 = true;
            }
        }
        this.zzo = z14;
        this.zzp = true;
        this.zzq = null;
        this.zzr = zzf();
        this.zzg = (zzavs) C52609q.m165297r(zzavsVar, "helper");
    }

    public static boolean zzf() {
        return zzbda.zzj("GRPC_SERIALIZE_RETRIES", false);
    }

    private final void zzp() {
        if (this.zzr && this.zzq == null) {
            if (this.zzs == null) {
                this.zzs = new zzbcj();
            }
            long jZza = this.zzs.zza();
            this.zzq = this.zzg.zzd().zzd(new zzbgq(this), jZza, TimeUnit.NANOSECONDS, this.zzg.zze());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzq, reason: merged with bridge method [inline-methods] */
    public final void zzh(zzbgy zzbgyVar) {
        zzaub zzaubVarZzg = zzbgyVar.zzg();
        zzaub zzaubVar = zzaub.READY;
        if (zzaubVarZzg != zzaubVar) {
            return;
        }
        if (this.zzp || zzbgyVar.zze() == zzaubVar) {
            zzr(zzaubVar, new zzavr(zzavu.zza(zzbgyVar.zzf(), null)));
            return;
        }
        zzaub zzaubVarZze = zzbgyVar.zze();
        zzaub zzaubVar2 = zzaub.TRANSIENT_FAILURE;
        if (zzaubVarZze == zzaubVar2) {
            zzr(zzaubVar2, new zzbgv(zzavu.zzb(zzbgyVar.zzh().zzd())));
        } else if (this.zzn != zzaubVar2) {
            zzr(zzbgyVar.zze(), new zzbgv(zzavu.zzd()));
        }
    }

    private final void zzr(zzaub zzaubVar, zzavz zzavzVar) {
        if (zzaubVar == this.zzn && (zzaubVar == zzaub.IDLE || zzaubVar == zzaub.CONNECTING)) {
            return;
        }
        this.zzn = zzaubVar;
        this.zzg.zzb(zzaubVar, zzavzVar);
    }

    private final void zzs() {
        if (this.zzo) {
            zzaxz zzaxzVar = this.zzl;
            if (zzaxzVar == null || !zzaxzVar.zzb()) {
                this.zzl = this.zzg.zzd().zzd(new zzbgr(this), 250L, TimeUnit.MILLISECONDS, this.zzg.zze());
            }
        }
    }

    private final void zzt() {
        zzaxz zzaxzVar = this.zzl;
        if (zzaxzVar != null) {
            zzaxzVar.zza();
            this.zzl = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final java.net.SocketAddress zzu(com.google.android.libraries.places.internal.zzavy r3) {
        /*
            com.google.android.libraries.places.internal.zzbfq r3 = (com.google.android.libraries.places.internal.zzbfq) r3
            com.google.android.libraries.places.internal.zzbfs r0 = r3.zzj
            com.google.android.libraries.places.internal.zzaya r0 = r0.zze
            r0.zzc()
            boolean r0 = r3.zzg
            java.lang.String r1 = "not started"
            mm3.C52609q.m165303x(r0, r1)
            java.util.List r3 = r3.zze
            r0 = 0
            if (r3 == 0) goto L1d
            int r1 = r3.size()
            r2 = 1
            if (r1 != r2) goto L1d
            goto L1e
        L1d:
            r2 = r0
        L1e:
            java.lang.String r1 = "%s does not have exactly one group"
            mm3.C52609q.m165305z(r2, r1, r3)
            java.lang.Object r3 = r3.get(r0)
            com.google.android.libraries.places.internal.zzauo r3 = (com.google.android.libraries.places.internal.zzauo) r3
            java.util.List r3 = r3.zza()
            java.lang.Object r3 = r3.get(r0)
            java.net.SocketAddress r3 = (java.net.SocketAddress) r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.places.internal.zzbgz.zzu(com.google.android.libraries.places.internal.zzavy):java.net.SocketAddress");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.places.internal.zzawb
    public final zzaxs zzb(zzavx zzavxVar) {
        Boolean bool;
        if (this.zzm == zzaub.SHUTDOWN) {
            return zzaxs.zzg.zze("Already shut down");
        }
        Boolean bool2 = (Boolean) zzavxVar.zzd().zza(zzawb.zze);
        this.zzp = bool2 == null || !bool2.booleanValue();
        List<zzauo> listZzc = zzavxVar.zzc();
        if (listZzc.isEmpty()) {
            zzaxs zzaxsVar = zzaxs.zzi;
            String strValueOf = String.valueOf(zzavxVar.zzc());
            String strValueOf2 = String.valueOf(zzavxVar.zzd());
            StringBuilder sb4 = new StringBuilder(strValueOf.length() + 55 + strValueOf2.length());
            sb4.append("NameResolver returned no usable address. addrs=");
            sb4.append(strValueOf);
            sb4.append(", attrs=");
            sb4.append(strValueOf2);
            zzaxs zzaxsVarZze = zzaxsVar.zze(sb4.toString());
            zzc(zzaxsVarZze);
            return zzaxsVarZze;
        }
        Iterator it = listZzc.iterator();
        while (it.hasNext()) {
            if (((zzauo) it.next()) == null) {
                zzaxs zzaxsVar2 = zzaxs.zzi;
                String strValueOf3 = String.valueOf(zzavxVar.zzc());
                String strValueOf4 = String.valueOf(zzavxVar.zzd());
                StringBuilder sb5 = new StringBuilder(strValueOf3.length() + 69 + strValueOf4.length());
                sb5.append("NameResolver returned address list with null endpoint. addrs=");
                sb5.append(strValueOf3);
                sb5.append(", attrs=");
                sb5.append(strValueOf4);
                zzaxs zzaxsVarZze2 = zzaxsVar2.zze(sb5.toString());
                zzc(zzaxsVarZze2);
                return zzaxsVarZze2;
            }
        }
        this.zzk = true;
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (zzauo zzauoVar : listZzc) {
            ArrayList arrayList2 = new ArrayList();
            for (SocketAddress socketAddress : zzauoVar.zza()) {
                if (hashSet.add(socketAddress)) {
                    arrayList2.add(socketAddress);
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList.add(new zzauo(arrayList2, zzauoVar.zzb()));
            }
        }
        if ((zzavxVar.zze() instanceof zzbgu) && (bool = ((zzbgu) zzavxVar.zze()).zza) != null && bool.booleanValue()) {
            Collections.shuffle(arrayList, new Random());
        }
        AbstractC55507l0 abstractC55507l0M172910k = AbstractC55507l0.m172898s().m172909j(arrayList).m172910k();
        if (this.zzm == zzaub.READY) {
            zzbgt zzbgtVar = this.zzi;
            SocketAddress socketAddressZzd = zzbgtVar.zzd();
            zzbgtVar.zzf(abstractC55507l0M172910k);
            if (this.zzi.zzg(socketAddressZzd)) {
                zzavy zzavyVarZza = ((zzbgy) this.zzh.get(socketAddressZzd)).zza();
                zzbgt zzbgtVar2 = this.zzi;
                zzavyVarZza.zzd(Collections.singletonList(new zzauo(Collections.singletonList(zzbgtVar2.zzd()), zzbgtVar2.zze())));
                return zzaxs.zza;
            }
        } else {
            this.zzi.zzf(abstractC55507l0M172910k);
        }
        HashSet<SocketAddress> hashSet2 = new HashSet(this.zzh.keySet());
        HashSet hashSet3 = new HashSet();
        int size = abstractC55507l0M172910k.size();
        for (int i14 = 0; i14 < size; i14++) {
            hashSet3.addAll(((zzauo) abstractC55507l0M172910k.get(i14)).zza());
        }
        for (SocketAddress socketAddress2 : hashSet2) {
            if (!hashSet3.contains(socketAddress2)) {
                ((zzbgy) this.zzh.remove(socketAddress2)).zza().zzb();
            }
        }
        if (hashSet2.size() == 0) {
            zzaub zzaubVar = zzaub.CONNECTING;
            this.zzm = zzaubVar;
            zzr(zzaubVar, new zzbgv(zzavu.zzd()));
        }
        zzaub zzaubVar2 = this.zzm;
        if (zzaubVar2 == zzaub.READY) {
            zzaub zzaubVar3 = zzaub.IDLE;
            this.zzm = zzaubVar3;
            zzr(zzaubVar3, new zzbgw(this, this));
        } else if (zzaubVar2 == zzaub.CONNECTING || zzaubVar2 == zzaub.TRANSIENT_FAILURE) {
            zzt();
            zze();
        }
        return zzaxs.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzawb
    public final void zzc(zzaxs zzaxsVar) {
        if (this.zzm == zzaub.SHUTDOWN) {
            return;
        }
        Iterator it = this.zzh.values().iterator();
        while (it.hasNext()) {
            ((zzbgy) it.next()).zza().zzb();
        }
        this.zzh.clear();
        this.zzi.zzf(AbstractC55507l0.m172888A());
        zzaub zzaubVar = zzaub.TRANSIENT_FAILURE;
        this.zzm = zzaubVar;
        zzr(zzaubVar, new zzbgv(zzavu.zzb(zzaxsVar)));
    }

    @Override // com.google.android.libraries.places.internal.zzawb
    public final void zzd() {
        zzf.logp(Level.FINE, "io.grpc.internal.PickFirstLeafLoadBalancer", "shutdown", "Shutting down, currently have {} subchannels created", Integer.valueOf(this.zzh.size()));
        zzaub zzaubVar = zzaub.SHUTDOWN;
        this.zzm = zzaubVar;
        this.zzn = zzaubVar;
        zzt();
        zzaxz zzaxzVar = this.zzq;
        if (zzaxzVar != null) {
            zzaxzVar.zza();
            this.zzq = null;
        }
        this.zzs = null;
        Iterator it = this.zzh.values().iterator();
        while (it.hasNext()) {
            ((zzbgy) it.next()).zza().zzb();
        }
        this.zzh.clear();
    }

    @Override // com.google.android.libraries.places.internal.zzawb
    public final void zze() {
        if (!this.zzi.zza() || this.zzm == zzaub.SHUTDOWN) {
            return;
        }
        zzbgt zzbgtVar = this.zzi;
        Map map = this.zzh;
        SocketAddress socketAddressZzd = zzbgtVar.zzd();
        zzbgy zzbgyVar = (zzbgy) map.get(socketAddressZzd);
        if (zzbgyVar == null) {
            zzatc zzatcVarZze = this.zzi.zze();
            zzbgs zzbgsVar = new zzbgs(this, null);
            zzavs zzavsVar = this.zzg;
            zzavn zzavnVarZzd = zzavp.zzd();
            zzavnVarZzd.zzb(C55537v0.m173080j(new zzauo(Collections.singletonList(socketAddressZzd), zzatcVarZze)));
            zzavnVarZzd.zza(zzawb.zzb, zzbgsVar);
            zzavnVarZzd.zza(zzawb.zzc, Boolean.valueOf(this.zzr));
            zzavy zzavyVarZza = zzavsVar.zza(zzavnVarZzd.zzc());
            final zzbgy zzbgyVar2 = new zzbgy(zzavyVarZza, zzaub.IDLE);
            zzbgsVar.zzb(zzbgyVar2);
            this.zzh.put(socketAddressZzd, zzbgyVar2);
            zzatc zzatcVarZzb = ((zzbfq) zzavyVarZza).zza.zzb();
            if (this.zzp || zzatcVarZzb.zza(zzawb.zzd) == null) {
                zzbgyVar2.zzi(zzauc.zza(zzaub.READY));
            }
            zzavyVarZza.zza(new zzawa() { // from class: com.google.android.libraries.places.internal.zzbha
                @Override // com.google.android.libraries.places.internal.zzawa
                public final /* synthetic */ void zza(zzauc zzaucVar) {
                    this.zza.zzg(zzbgyVar2, zzaucVar);
                }
            });
            zzbgyVar = zzbgyVar2;
        }
        int iOrdinal = zzbgyVar.zzb().ordinal();
        if (iOrdinal == 0) {
            zzs();
            return;
        }
        if (iOrdinal != 2) {
            if (iOrdinal != 3) {
                return;
            }
            zzbgyVar.zzf().zzc();
            zzbgyVar.zzd(zzaub.CONNECTING);
            zzs();
            return;
        }
        if (!this.zzr) {
            this.zzi.zzb();
            zze();
        } else if (!this.zzi.zza()) {
            zzp();
        } else {
            zzbgyVar.zzf().zzc();
            zzbgyVar.zzd(zzaub.CONNECTING);
        }
    }

    public final /* synthetic */ void zzg(zzbgy zzbgyVar, zzauc zzaucVar) {
        zzavy zzavyVarZzf = zzbgyVar.zzf();
        zzaub zzaubVarZzc = zzaucVar.zzc();
        if (zzbgyVar == this.zzh.get(zzu(zzavyVarZzf)) && zzaubVarZzc != zzaub.SHUTDOWN) {
            zzaub zzaubVar = zzaub.IDLE;
            if (zzaubVarZzc == zzaubVar && zzbgyVar.zzg() == zzaub.READY) {
                this.zzg.zzc();
            }
            zzbgyVar.zzd(zzaubVarZzc);
            zzaub zzaubVar2 = this.zzm;
            zzaub zzaubVar3 = zzaub.TRANSIENT_FAILURE;
            if (zzaubVar2 == zzaubVar3 || this.zzn == zzaubVar3) {
                if (zzaubVarZzc == zzaub.CONNECTING) {
                    return;
                }
                if (zzaubVarZzc == zzaubVar) {
                    zze();
                    return;
                }
            }
            int iOrdinal = zzaubVarZzc.ordinal();
            if (iOrdinal == 0) {
                zzaub zzaubVar4 = zzaub.CONNECTING;
                this.zzm = zzaubVar4;
                zzr(zzaubVar4, new zzbgv(zzavu.zzd()));
                return;
            }
            if (iOrdinal == 1) {
                zzaxz zzaxzVar = this.zzq;
                if (zzaxzVar != null) {
                    zzaxzVar.zza();
                    this.zzq = null;
                }
                this.zzs = null;
                zzt();
                for (zzbgy zzbgyVar2 : this.zzh.values()) {
                    if (!zzbgyVar2.zza().equals(zzbgyVar.zzf())) {
                        zzbgyVar2.zza().zzb();
                    }
                }
                this.zzh.clear();
                zzaub zzaubVar5 = zzaub.READY;
                zzbgyVar.zzd(zzaubVar5);
                this.zzh.put(zzu(zzbgyVar.zzf()), zzbgyVar);
                this.zzi.zzg(zzu(zzbgyVar.zzf()));
                this.zzm = zzaubVar5;
                zzh(zzbgyVar);
                return;
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new IllegalArgumentException("Unsupported state:".concat(String.valueOf(zzaubVarZzc)));
                }
                this.zzi.zzc();
                this.zzm = zzaubVar;
                zzr(zzaubVar, new zzbgw(this, this));
                return;
            }
            if (this.zzi.zza() && this.zzh.get(this.zzi.zzd()) == zzbgyVar) {
                if (this.zzi.zzb()) {
                    zzt();
                    zze();
                } else {
                    zzp();
                }
            }
            if (this.zzh.size() >= this.zzi.zzh()) {
                Iterator it = this.zzh.values().iterator();
                while (it.hasNext()) {
                    if (!((zzbgy) it.next()).zzc()) {
                        return;
                    }
                }
                zzaub zzaubVar6 = zzaub.TRANSIENT_FAILURE;
                this.zzm = zzaubVar6;
                zzr(zzaubVar6, new zzbgv(zzavu.zzb(zzaucVar.zzd())));
                int i14 = this.zzj + 1;
                this.zzj = i14;
                if (i14 >= this.zzi.zzh() || this.zzk) {
                    this.zzk = false;
                    this.zzj = 0;
                    this.zzg.zzc();
                }
            }
        }
    }

    public final /* synthetic */ zzavs zzj() {
        return this.zzg;
    }

    public final /* synthetic */ Map zzk() {
        return this.zzh;
    }

    public final /* synthetic */ zzbgt zzl() {
        return this.zzi;
    }

    public final /* synthetic */ void zzm(zzaxz zzaxzVar) {
        this.zzl = null;
    }

    public final /* synthetic */ boolean zzn() {
        return this.zzp;
    }

    public final /* synthetic */ void zzo(zzaxz zzaxzVar) {
        this.zzq = null;
    }
}
