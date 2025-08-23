package com.google.android.gms.internal.fido;

import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-fido@@21.0.0 */
/* loaded from: classes10.dex */
final class zzgc extends zzge {
    final char[] zza;

    private zzgc(zzgb zzgbVar) {
        super(zzgbVar, null);
        this.zza = new char[512];
        zzbm.zzc(zzgbVar.zzf.length == 16);
        for (int i14 = 0; i14 < 256; i14++) {
            this.zza[i14] = zzgbVar.zza(i14 >>> 4);
            this.zza[i14 | 256] = zzgbVar.zza(i14 & 15);
        }
    }

    @Override // com.google.android.gms.internal.fido.zzge
    public final zzgf zza(zzgb zzgbVar, Character ch4) {
        return new zzgc(zzgbVar);
    }

    @Override // com.google.android.gms.internal.fido.zzge, com.google.android.gms.internal.fido.zzgf
    public final void zzb(Appendable appendable, byte[] bArr, int i14, int i15) throws IOException {
        zzbm.zze(0, i15, bArr.length);
        for (int i16 = 0; i16 < i15; i16++) {
            int i17 = bArr[i16] & 255;
            appendable.append(this.zza[i17]);
            appendable.append(this.zza[i17 | 256]);
        }
    }

    public zzgc(String str, String str2) {
        this(new zzgb("base16()", "0123456789ABCDEF".toCharArray()));
    }
}
