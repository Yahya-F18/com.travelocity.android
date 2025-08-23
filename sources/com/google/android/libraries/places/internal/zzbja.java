package com.google.android.libraries.places.internal;

import java.io.IOException;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbja implements zzazq {
    final zzbjb zza;
    final /* synthetic */ zzbjd zzb;

    public zzbja(zzbjd zzbjdVar, zzbjb zzbjbVar) {
        this.zzb = zzbjdVar;
        this.zza = zzbjbVar;
    }

    private static final Integer zze(zzawq zzawqVar) {
        String str = (String) zzawqVar.zzb(zzbjd.zzf);
        if (str == null) {
            return null;
        }
        try {
            return Integer.valueOf(str);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzazq
    public final void zza(zzawq zzawqVar) {
        int i14;
        int i15;
        if (this.zza.zzd > 0) {
            zzawm zzawmVar = zzbjd.zze;
            zzawqVar.zzd(zzawmVar);
            zzawqVar.zzc(zzawmVar, String.valueOf(this.zza.zzd));
        }
        this.zzb.zzo(this.zza);
        if (this.zzb.zzP().zzf == this.zza) {
            zzbjd zzbjdVar = this.zzb;
            if (zzbjdVar.zzN() != null) {
                zzbjc zzbjcVarZzN = zzbjdVar.zzN();
                do {
                    i14 = zzbjcVarZzN.zzd.get();
                    i15 = zzbjcVarZzN.zza;
                    if (i14 == i15) {
                        break;
                    }
                } while (!zzbjcVarZzN.zzd.compareAndSet(i14, Math.min(zzbjcVarZzN.zzc + i14, i15)));
            }
            zzbjd zzbjdVar2 = this.zzb;
            zzbit zzbitVar = new zzbit(this, zzawqVar);
            zzaya zzayaVar = (zzaya) zzbjdVar2.zzE();
            zzayaVar.zzb(zzbitVar);
            zzayaVar.zza();
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbkb
    public final void zzb(zzbka zzbkaVar) throws IOException {
        zzbis zzbisVarZzP = this.zzb.zzP();
        C52609q.m165303x(zzbisVarZzP.zzf != null, "Headers should be received prior to messages.");
        if (zzbisVarZzP.zzf != this.zza) {
            zzbda.zzg(zzbkaVar);
            return;
        }
        zzbjd zzbjdVar = this.zzb;
        zzbiy zzbiyVar = new zzbiy(this, zzbkaVar);
        zzaya zzayaVar = (zzaya) zzbjdVar.zzE();
        zzayaVar.zzb(zzbiyVar);
        zzayaVar.zza();
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01de  */
    @Override // com.google.android.libraries.places.internal.zzazq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzc(com.google.android.libraries.places.internal.zzaxs r21, com.google.android.libraries.places.internal.zzazp r22, com.google.android.libraries.places.internal.zzawq r23) {
        /*
            Method dump skipped, instructions count: 808
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.places.internal.zzbja.zzc(com.google.android.libraries.places.internal.zzaxs, com.google.android.libraries.places.internal.zzazp, com.google.android.libraries.places.internal.zzawq):void");
    }

    @Override // com.google.android.libraries.places.internal.zzbkb
    public final void zzd() {
        if (this.zzb.zzm()) {
            zzbjd zzbjdVar = this.zzb;
            zzbiz zzbizVar = new zzbiz(this);
            zzaya zzayaVar = (zzaya) zzbjdVar.zzE();
            zzayaVar.zzb(zzbizVar);
            zzayaVar.zza();
        }
    }
}
