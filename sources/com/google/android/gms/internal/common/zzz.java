package com.google.android.gms.internal.common;

/* compiled from: com.google.android.gms:play-services-basement@@18.5.0 */
/* loaded from: classes10.dex */
abstract class zzz extends zzm {
    final CharSequence zzb;
    final zzr zzc;
    final boolean zzd;
    int zze = 0;
    int zzf = Integer.MAX_VALUE;

    public zzz(zzaa zzaaVar, CharSequence charSequence) {
        this.zzc = zzaaVar.zza;
        this.zzd = zzaaVar.zzb;
        this.zzb = charSequence;
    }

    @Override // com.google.android.gms.internal.common.zzm
    public final /* bridge */ /* synthetic */ Object zza() {
        int iZzd;
        int iZzc;
        int i14 = this.zze;
        while (true) {
            int i15 = this.zze;
            if (i15 == -1) {
                zzb();
                return null;
            }
            iZzd = zzd(i15);
            if (iZzd == -1) {
                iZzd = this.zzb.length();
                this.zze = -1;
                iZzc = -1;
            } else {
                iZzc = zzc(iZzd);
                this.zze = iZzc;
            }
            if (iZzc == i14) {
                int i16 = iZzc + 1;
                this.zze = i16;
                if (i16 > this.zzb.length()) {
                    this.zze = -1;
                }
            } else {
                if (i14 < iZzd) {
                    this.zzb.charAt(i14);
                }
                if (i14 < iZzd) {
                    this.zzb.charAt(iZzd - 1);
                }
                if (!this.zzd || i14 != iZzd) {
                    break;
                }
                i14 = this.zze;
            }
        }
        int i17 = this.zzf;
        if (i17 == 1) {
            iZzd = this.zzb.length();
            this.zze = -1;
            if (iZzd > i14) {
                this.zzb.charAt(iZzd - 1);
            }
        } else {
            this.zzf = i17 - 1;
        }
        return this.zzb.subSequence(i14, iZzd).toString();
    }

    public abstract int zzc(int i14);

    public abstract int zzd(int i14);
}
