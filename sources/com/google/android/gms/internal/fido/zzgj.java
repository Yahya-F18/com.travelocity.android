package com.google.android.gms.internal.fido;

/* compiled from: com.google.android.gms:play-services-fido@@21.0.0 */
/* loaded from: classes10.dex */
public final class zzgj {
    public static byte[] zza(byte[]... bArr) {
        int i14 = 0;
        int length = 0;
        while (true) {
            if (i14 >= bArr.length) {
                break;
            }
            length += bArr[i14].length;
            i14++;
        }
        byte[] bArr2 = new byte[length];
        int i15 = 0;
        for (byte[] bArr3 : bArr) {
            int length2 = bArr3.length;
            System.arraycopy(bArr3, 0, bArr2, i15, length2);
            i15 += length2;
        }
        return bArr2;
    }
}
