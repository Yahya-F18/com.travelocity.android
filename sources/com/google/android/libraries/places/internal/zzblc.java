package com.google.android.libraries.places.internal;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.List;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzblc extends zzbdd implements zzblv {
    final /* synthetic */ zzbld zza;
    private final int zzb;
    private final Object zzc;
    private List zzd;
    private final zzbov zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private int zzi;
    private int zzj;
    private final zzbks zzk;
    private final zzblz zzl;
    private final zzbll zzm;
    private boolean zzn;
    private final zzbon zzo;
    private zzblw zzp;
    private int zzq;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzblc(zzbld zzbldVar, int i14, zzbjy zzbjyVar, Object obj, zzbks zzbksVar, zzblz zzblzVar, zzbll zzbllVar, int i15, String str, zzatg zzatgVar) {
        super(i14, zzbjyVar, zzbldVar.zzo(), zzatgVar);
        this.zza = zzbldVar;
        this.zze = new zzbov();
        this.zzf = false;
        this.zzg = false;
        this.zzh = false;
        this.zzn = true;
        this.zzq = -1;
        this.zzc = C52609q.m165297r(obj, "lock");
        this.zzk = zzbksVar;
        this.zzl = zzblzVar;
        this.zzm = zzbllVar;
        this.zzi = i15;
        this.zzj = i15;
        this.zzb = i15;
        this.zzo = zzbom.zza(str);
    }

    private final void zzP(zzaxs zzaxsVar, boolean z14, zzawq zzawqVar) throws EOFException {
        if (this.zzh) {
            return;
        }
        this.zzh = true;
        if (!this.zzn) {
            this.zzm.zzn(this.zzq, zzaxsVar, zzazp.PROCESSED, z14, zzbmr.CANCEL, zzawqVar);
            return;
        }
        this.zzm.zzj(this.zza);
        this.zzd = null;
        zzbov zzbovVar = this.zze;
        zzbovVar.zzt(zzbovVar.getZzb());
        this.zzn = false;
        if (zzawqVar == null) {
            zzawqVar = new zzawq();
        }
        zzg(zzaxsVar, zzazp.PROCESSED, true, zzawqVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbgf
    public final void zzD(int i14) {
        int i15 = this.zzj - i14;
        this.zzj = i15;
        int i16 = this.zzb;
        if (i15 <= i16 * 0.5f) {
            int i17 = i16 - i15;
            this.zzi += i17;
            this.zzj = i15 + i17;
            this.zzk.zzk(this.zzq, i17);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbgf
    public final void zzE(Throwable th4) throws EOFException {
        zzP(zzaxs.zzb(th4), true, new zzawq());
    }

    public final void zzF(int i14) {
        C52609q.m165304y(this.zzq == -1, "the stream has been started with id %s", i14);
        this.zzq = i14;
        this.zzp = this.zzl.zze(this, i14);
        zzblc zzblcVarZzI = this.zza.zzI();
        super.zzr();
        zzblcVarZzI.zzu().zza();
        if (this.zzn) {
            this.zzk.zzf(false, false, this.zzq, 0, this.zzd);
            this.zza.zzG().zzb();
            this.zzd = null;
            if (this.zze.getZzb() > 0) {
                this.zzl.zzc(this.zzf, this.zzp, this.zze, this.zzg);
            }
            this.zzn = false;
        }
    }

    public final void zzG(List list, boolean z14) {
        if (z14) {
            zzC(zzbma.zzb(list));
        } else {
            zzA(zzbma.zza(list));
        }
    }

    public final void zzH(zzbov zzbovVar, boolean z14, int i14) {
        int zzb = this.zzi - (((int) zzbovVar.getZzb()) + i14);
        this.zzi = zzb;
        this.zzj -= i14;
        if (zzb >= 0) {
            super.zzB(new zzblr(zzbovVar), z14);
        } else {
            this.zzk.zzb(this.zzq, zzbmr.FLOW_CONTROL_ERROR);
            this.zzm.zzn(this.zzq, zzaxs.zzh.zze("Received data size exceeded our receiving window size"), zzazp.PROCESSED, false, null, null);
        }
    }

    public final zzbon zzI() {
        return this.zzo;
    }

    public final int zzJ() {
        return this.zzq;
    }

    public final zzblw zzK() {
        zzblw zzblwVar;
        synchronized (this.zzc) {
            zzblwVar = this.zzp;
        }
        return zzblwVar;
    }

    public final /* synthetic */ void zzL(zzaxs zzaxsVar, boolean z14, zzawq zzawqVar) throws EOFException {
        zzP(zzaxsVar, true, null);
    }

    public final /* synthetic */ void zzM(zzbov zzbovVar, boolean z14, boolean z15) {
        if (this.zzh) {
            return;
        }
        if (!this.zzn) {
            C52609q.m165303x(this.zzq != -1, "streamId should be set");
            this.zzl.zzc(z14, this.zzp, zzbovVar, z15);
        } else {
            this.zze.zzc(zzbovVar, (int) zzbovVar.getZzb());
            this.zzf |= z14;
            this.zzg |= z15;
        }
    }

    public final /* synthetic */ void zzN(zzawq zzawqVar, String str) {
        boolean zZzh = this.zzm.zzh();
        zzbmv zzbmvVar = zzbku.zza;
        C52609q.m165297r(zzawqVar, "headers");
        C52609q.m165297r(str, "defaultPath");
        zzbld zzbldVar = this.zza;
        String strZzH = zzbldVar.zzH();
        C52609q.m165297r(strZzH, "authority");
        zzawqVar.zzd(zzbda.zzg);
        zzawqVar.zzd(zzbda.zzh);
        zzawm zzawmVar = zzbda.zzi;
        zzawqVar.zzd(zzawmVar);
        ArrayList arrayList = new ArrayList(zzavi.zzd(zzawqVar) + 7);
        if (zZzh) {
            arrayList.add(zzbku.zzb);
        } else {
            arrayList.add(zzbku.zza);
        }
        arrayList.add(zzbku.zzc);
        String strZzF = zzbldVar.zzF();
        zzboz zzbozVar = zzbmv.zze;
        zzboz zzbozVar2 = zzboz.zza;
        arrayList.add(new zzbmv(zzbozVar, zzboy.zza(strZzH)));
        arrayList.add(new zzbmv(zzbmv.zzc, zzboy.zza(str)));
        arrayList.add(new zzbmv(zzawmVar.zzd(), strZzF));
        arrayList.add(zzbku.zze);
        arrayList.add(zzbku.zzf);
        byte[][] bArrZza = zzbke.zza(zzawqVar);
        for (int i14 = 0; i14 < bArrZza.length; i14 += 2) {
            zzboz zzbozVarZzb = zzboy.zzb(bArrZza[i14]);
            if (zzbozVarZzb.getZzb().length != 0 && zzbozVarZzb.getZzb()[0] != 58) {
                arrayList.add(new zzbmv(zzbozVarZzb, zzboy.zzb(bArrZza[i14 + 1])));
            }
        }
        this.zzd = arrayList;
        this.zzm.zzi(this.zza);
    }

    public final /* synthetic */ Object zzO() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzayi, com.google.android.libraries.places.internal.zzbgf
    public final void zzb(boolean z14) {
        if (zzc()) {
            this.zzm.zzn(this.zzq, null, zzazp.PROCESSED, false, null, null);
        } else {
            this.zzm.zzn(this.zzq, null, zzazp.PROCESSED, false, zzbmr.CANCEL, null);
        }
        super.zzb(z14);
    }

    @Override // com.google.android.libraries.places.internal.zzayp
    public final void zzy(Runnable runnable) {
        synchronized (this.zzc) {
            runnable.run();
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbdd
    public final void zzz(zzaxs zzaxsVar, boolean z14, zzawq zzawqVar) throws EOFException {
        zzP(zzaxsVar, false, zzawqVar);
    }
}
