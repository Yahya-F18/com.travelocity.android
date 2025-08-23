package com.google.android.libraries.places.internal;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbfm extends zzath {
    final /* synthetic */ zzbfs zza;
    private final String zzc;
    private final AtomicReference zzb = new AtomicReference(zzbfs.zzh);
    private final zzath zzd = new zzbfd(this);

    public /* synthetic */ zzbfm(zzbfs zzbfsVar, String str, byte[] bArr) {
        this.zza = zzbfsVar;
        this.zzc = (String) C52609q.m165297r(str, "authority");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzh, reason: merged with bridge method [inline-methods] */
    public final zzatl zze(zzawu zzawuVar, zzatg zzatgVar) {
        zzavc zzavcVar = (zzavc) this.zzb.get();
        if (zzavcVar == null) {
            return this.zzd.zza(zzawuVar, zzatgVar);
        }
        if (!(zzavcVar instanceof zzbgb)) {
            return new zzbet(zzavcVar, this.zzd, this.zza.zzw(), zzawuVar, zzatgVar);
        }
        zzbga zzbgaVarZze = ((zzbgb) zzavcVar).zzb.zze(zzawuVar);
        if (zzbgaVarZze != null) {
            zzatgVar = zzatgVar.zzh(zzbga.zza, zzbgaVarZze);
        }
        return this.zzd.zza(zzawuVar, zzatgVar);
    }

    @Override // com.google.android.libraries.places.internal.zzath
    public final zzatl zza(zzawu zzawuVar, zzatg zzatgVar) {
        if (this.zzb.get() != zzbfs.zzh) {
            return zze(zzawuVar, zzatgVar);
        }
        zzbfs zzbfsVar = this.zza;
        zzbfg zzbfgVar = new zzbfg(this);
        zzaya zzayaVar = zzbfsVar.zze;
        zzayaVar.zzb(zzbfgVar);
        zzayaVar.zza();
        if (this.zzb.get() != zzbfs.zzh) {
            return zze(zzawuVar, zzatgVar);
        }
        if (this.zza.zzM().get()) {
            return new zzbfh(this);
        }
        zzbfl zzbflVar = new zzbfl(this, zzaug.zza(), zzawuVar, zzatgVar);
        zzbfs zzbfsVar2 = this.zza;
        zzbfi zzbfiVar = new zzbfi(this, zzbflVar);
        zzaya zzayaVar2 = zzbfsVar2.zze;
        zzayaVar2.zzb(zzbfiVar);
        zzayaVar2.zza();
        return zzbflVar;
    }

    @Override // com.google.android.libraries.places.internal.zzath
    public final String zzb() {
        return this.zzc;
    }

    public final void zzc(zzavc zzavcVar) {
        zzavc zzavcVar2 = (zzavc) this.zzb.get();
        this.zzb.set(zzavcVar);
        if (zzavcVar2 == zzbfs.zzh) {
            zzbfs zzbfsVar = this.zza;
            if (zzbfsVar.zzH() != null) {
                Iterator it = zzbfsVar.zzH().iterator();
                while (it.hasNext()) {
                    ((zzbfl) it.next()).zzl();
                }
            }
        }
    }

    public final void zzd() {
        if (this.zzb.get() == zzbfs.zzh) {
            zzc(null);
        }
    }

    public final /* synthetic */ AtomicReference zzf() {
        return this.zzb;
    }

    public final /* synthetic */ String zzg() {
        return this.zzc;
    }
}
