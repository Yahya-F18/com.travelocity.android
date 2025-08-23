package com.google.android.gms.internal.fido;

import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-fido@@21.0.0 */
/* loaded from: classes10.dex */
public abstract class zzgf {
    private static final zzgf zza = new zzgd("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", '=');
    private static final zzgf zzb = new zzgd("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", '=');
    private static final zzgf zzc = new zzge("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", '=');
    private static final zzgf zzd = new zzge("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", '=');
    private static final zzgf zze = new zzgc("base16()", "0123456789ABCDEF");

    public static zzgf zzf() {
        return zze;
    }

    public abstract void zzb(Appendable appendable, byte[] bArr, int i14, int i15) throws IOException;

    public abstract int zzc(int i14);

    public abstract zzgf zzd();

    public final String zzg(byte[] bArr, int i14, int i15) {
        zzbm.zze(0, i15, bArr.length);
        StringBuilder sb4 = new StringBuilder(zzc(i15));
        try {
            zzb(sb4, bArr, 0, i15);
            return sb4.toString();
        } catch (IOException e14) {
            throw new AssertionError(e14);
        }
    }
}
