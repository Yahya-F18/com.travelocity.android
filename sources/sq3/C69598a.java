package sq3;

import java.security.SecureRandom;
import org.msgpack.core.MessagePack;

/* renamed from: sq3.a */
/* loaded from: classes11.dex */
public class C69598a {

    /* renamed from: a */
    public static final byte[] f278974a = {-120, 38, -81, MessagePack.Code.BIN8, -106, -98, MessagePack.Code.BIN32, -67, 89, 18, Byte.MAX_VALUE, -75, MessagePack.Code.STR8, -79, MessagePack.Code.FIXEXT2, -15};

    /* renamed from: a */
    public static byte[] m217375a(byte[] bArr) throws Exception {
        int i14;
        byte[] bArr2 = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
        int length = bArr.length;
        if (length == 0) {
            throw new Exception("Invalid length");
        }
        int i15 = length / 3;
        byte[] bArr3 = new byte[((length % 3 != 0 ? 1 : 0) + i15) * 4];
        int i16 = 0;
        int i17 = 0;
        for (int i18 = 0; i18 < i15; i18++) {
            int i19 = i16 + 2;
            int i24 = ((bArr[i16 + 1] & 255) << 8) | ((bArr[i16] & 255) << 16);
            i16 += 3;
            int i25 = i24 | (bArr[i19] & 255);
            bArr3[i17] = bArr2[(i25 >> 18) & 63];
            bArr3[i17 + 1] = bArr2[(i25 >> 12) & 63];
            int i26 = i17 + 3;
            bArr3[i17 + 2] = bArr2[(i25 >> 6) & 63];
            i17 += 4;
            bArr3[i26] = bArr2[i25 & 63];
        }
        int i27 = i15 * 3;
        if (i27 < length) {
            int i28 = i16 + 1;
            int i29 = (bArr[i16] & 255) << 16;
            int i34 = i17 + 1;
            bArr3[i17] = bArr2[(i29 >> 18) & 63];
            if (i27 + 1 < length) {
                int i35 = ((bArr[i28] & 255) << 8) | i29;
                int i36 = i17 + 2;
                bArr3[i34] = bArr2[(i35 >> 12) & 63];
                i14 = i17 + 3;
                bArr3[i36] = bArr2[(i35 >> 6) & 63];
            } else {
                int i37 = i17 + 2;
                bArr3[i34] = bArr2[(i29 >> 12) & 63];
                i14 = i17 + 3;
                bArr3[i37] = 61;
            }
            bArr3[i14] = 61;
        }
        return bArr3;
    }

    /* renamed from: b */
    public static byte[] m217376b(byte[] bArr) {
        byte[] bArr2 = new byte[4];
        new SecureRandom().nextBytes(bArr2);
        byte[] bArr3 = new byte[bArr.length + 4];
        int length = bArr.length;
        int length2 = f278974a.length;
        byte[] bArr4 = new byte[length2];
        for (int i14 = 0; i14 < length2; i14++) {
            bArr4[i14] = (byte) (f278974a[i14] ^ bArr2[i14 % 4]);
        }
        for (int i15 = 0; i15 < length; i15++) {
            bArr3[i15] = (byte) (bArr[i15] ^ bArr4[i15 % length2]);
        }
        System.arraycopy(bArr2, 0, bArr3, bArr.length, 4);
        return bArr3;
    }
}
