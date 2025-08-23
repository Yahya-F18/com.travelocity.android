package an3;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* compiled from: Bytes.java */
/* renamed from: an3.g */
/* loaded from: classes10.dex */
public final class C1432g {
    /* renamed from: a */
    public static byte[] m4537a(byte[]... bArr) throws GeneralSecurityException {
        int length = 0;
        for (byte[] bArr2 : bArr) {
            if (length > Integer.MAX_VALUE - bArr2.length) {
                throw new GeneralSecurityException("exceeded size limit");
            }
            length += bArr2.length;
        }
        byte[] bArr3 = new byte[length];
        int length2 = 0;
        for (byte[] bArr4 : bArr) {
            System.arraycopy(bArr4, 0, bArr3, length2, bArr4.length);
            length2 += bArr4.length;
        }
        return bArr3;
    }

    /* renamed from: b */
    public static final boolean m4538b(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null || bArr.length != bArr2.length) {
            return false;
        }
        int i14 = 0;
        for (int i15 = 0; i15 < bArr.length; i15++) {
            i14 |= bArr[i15] ^ bArr2[i15];
        }
        return i14 == 0;
    }

    /* renamed from: c */
    public static final void m4539c(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i14) {
        if (i14 < 0 || byteBuffer2.remaining() < i14 || byteBuffer3.remaining() < i14 || byteBuffer.remaining() < i14) {
            throw new IllegalArgumentException("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
        }
        for (int i15 = 0; i15 < i14; i15++) {
            byteBuffer.put((byte) (byteBuffer2.get() ^ byteBuffer3.get()));
        }
    }

    /* renamed from: d */
    public static final byte[] m4540d(byte[] bArr, int i14, byte[] bArr2, int i15, int i16) {
        if (i16 < 0 || bArr.length - i16 < i14 || bArr2.length - i16 < i15) {
            throw new IllegalArgumentException("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
        }
        byte[] bArr3 = new byte[i16];
        for (int i17 = 0; i17 < i16; i17++) {
            bArr3[i17] = (byte) (bArr[i17 + i14] ^ bArr2[i17 + i15]);
        }
        return bArr3;
    }

    /* renamed from: e */
    public static final byte[] m4541e(byte[] bArr, byte[] bArr2) {
        if (bArr.length == bArr2.length) {
            return m4540d(bArr, 0, bArr2, 0, bArr.length);
        }
        throw new IllegalArgumentException("The lengths of x and y should match.");
    }

    /* renamed from: f */
    public static final byte[] m4542f(byte[] bArr, byte[] bArr2) {
        if (bArr.length < bArr2.length) {
            throw new IllegalArgumentException("xorEnd requires a.length >= b.length");
        }
        int length = bArr.length - bArr2.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        for (int i14 = 0; i14 < bArr2.length; i14++) {
            int i15 = length + i14;
            bArrCopyOf[i15] = (byte) (bArrCopyOf[i15] ^ bArr2[i14]);
        }
        return bArrCopyOf;
    }
}
