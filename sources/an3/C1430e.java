package an3;

import com.quantummetric.instrument.BuildConfig;
import java.util.Arrays;

/* compiled from: AesUtil.java */
/* renamed from: an3.e */
/* loaded from: classes10.dex */
public class C1430e {
    /* renamed from: a */
    public static byte[] m4526a(byte[] bArr) {
        if (bArr.length >= 16) {
            throw new IllegalArgumentException("x must be smaller than a block.");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, 16);
        bArrCopyOf[bArr.length] = Byte.MIN_VALUE;
        return bArrCopyOf;
    }

    /* renamed from: b */
    public static byte[] m4527b(byte[] bArr) {
        if (bArr.length != 16) {
            throw new IllegalArgumentException("value must be a block.");
        }
        byte[] bArr2 = new byte[16];
        for (int i14 = 0; i14 < 16; i14++) {
            byte b14 = (byte) ((bArr[i14] << 1) & 254);
            bArr2[i14] = b14;
            if (i14 < 15) {
                bArr2[i14] = (byte) (((byte) ((bArr[i14 + 1] >> 7) & 1)) | b14);
            }
        }
        bArr2[15] = (byte) (((byte) ((bArr[0] >> 7) & BuildConfig.VERSION_CODE)) ^ bArr2[15]);
        return bArr2;
    }
}
