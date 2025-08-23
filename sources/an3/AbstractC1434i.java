package an3;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;

/* compiled from: ChaCha20Base.java */
/* renamed from: an3.i */
/* loaded from: classes10.dex */
public abstract class AbstractC1434i implements InterfaceC1441p {

    /* renamed from: c */
    public static final int[] f7100c = m4549k(new byte[]{101, 120, 112, 97, 110, 100, 32, 51, 50, 45, 98, 121, 116, 101, 32, 107});

    /* renamed from: a */
    public int[] f7101a;

    /* renamed from: b */
    public final int f7102b;

    public AbstractC1434i(byte[] bArr, int i14) throws InvalidKeyException {
        if (bArr.length != 32) {
            throw new InvalidKeyException("The key length in bytes must be 32.");
        }
        this.f7101a = m4549k(bArr);
        this.f7102b = i14;
    }

    /* renamed from: g */
    public static void m4545g(int[] iArr, int i14, int i15, int i16, int i17) {
        int i18 = iArr[i14] + iArr[i15];
        iArr[i14] = i18;
        int iM4546h = m4546h(i18 ^ iArr[i17], 16);
        iArr[i17] = iM4546h;
        int i19 = iArr[i16] + iM4546h;
        iArr[i16] = i19;
        int iM4546h2 = m4546h(iArr[i15] ^ i19, 12);
        iArr[i15] = iM4546h2;
        int i24 = iArr[i14] + iM4546h2;
        iArr[i14] = i24;
        int iM4546h3 = m4546h(iArr[i17] ^ i24, 8);
        iArr[i17] = iM4546h3;
        int i25 = iArr[i16] + iM4546h3;
        iArr[i16] = i25;
        iArr[i15] = m4546h(iArr[i15] ^ i25, 7);
    }

    /* renamed from: h */
    public static int m4546h(int i14, int i15) {
        return (i14 >>> (-i15)) | (i14 << i15);
    }

    /* renamed from: i */
    public static void m4547i(int[] iArr, int[] iArr2) {
        int[] iArr3 = f7100c;
        System.arraycopy(iArr3, 0, iArr, 0, iArr3.length);
        System.arraycopy(iArr2, 0, iArr, iArr3.length, 8);
    }

    /* renamed from: j */
    public static void m4548j(int[] iArr) {
        for (int i14 = 0; i14 < 10; i14++) {
            m4545g(iArr, 0, 4, 8, 12);
            m4545g(iArr, 1, 5, 9, 13);
            m4545g(iArr, 2, 6, 10, 14);
            m4545g(iArr, 3, 7, 11, 15);
            m4545g(iArr, 0, 5, 10, 15);
            m4545g(iArr, 1, 6, 11, 12);
            m4545g(iArr, 2, 7, 8, 13);
            m4545g(iArr, 3, 4, 9, 14);
        }
    }

    /* renamed from: k */
    public static int[] m4549k(byte[] bArr) {
        IntBuffer intBufferAsIntBuffer = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer();
        int[] iArr = new int[intBufferAsIntBuffer.remaining()];
        intBufferAsIntBuffer.get(iArr);
        return iArr;
    }

    /* renamed from: a */
    public ByteBuffer m4550a(byte[] bArr, int i14) {
        int[] iArrMo4543b = mo4543b(m4549k(bArr), i14);
        int[] iArr = (int[]) iArrMo4543b.clone();
        m4548j(iArr);
        for (int i15 = 0; i15 < iArrMo4543b.length; i15++) {
            iArrMo4543b[i15] = iArrMo4543b[i15] + iArr[i15];
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(iArrMo4543b, 0, 16);
        return byteBufferOrder;
    }

    /* renamed from: b */
    public abstract int[] mo4543b(int[] iArr, int i14);

    /* renamed from: c */
    public byte[] m4551c(ByteBuffer byteBuffer) throws GeneralSecurityException {
        if (byteBuffer.remaining() < mo4544e()) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArr = new byte[mo4544e()];
        byteBuffer.get(bArr);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
        m4553f(bArr, byteBufferAllocate, byteBuffer);
        return byteBufferAllocate.array();
    }

    /* renamed from: d */
    public void m4552d(ByteBuffer byteBuffer, byte[] bArr) throws GeneralSecurityException {
        if (byteBuffer.remaining() - mo4544e() < bArr.length) {
            throw new IllegalArgumentException("Given ByteBuffer output is too small");
        }
        byte[] bArrM4587c = C1446u.m4587c(mo4544e());
        byteBuffer.put(bArrM4587c);
        m4553f(bArrM4587c, byteBuffer, ByteBuffer.wrap(bArr));
    }

    @Override // an3.InterfaceC1441p
    public byte[] decrypt(byte[] bArr) throws GeneralSecurityException {
        return m4551c(ByteBuffer.wrap(bArr));
    }

    /* renamed from: e */
    public abstract int mo4544e();

    @Override // an3.InterfaceC1441p
    public byte[] encrypt(byte[] bArr) throws GeneralSecurityException {
        if (bArr.length > Integer.MAX_VALUE - mo4544e()) {
            throw new GeneralSecurityException("plaintext too long");
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(mo4544e() + bArr.length);
        m4552d(byteBufferAllocate, bArr);
        return byteBufferAllocate.array();
    }

    /* renamed from: f */
    public final void m4553f(byte[] bArr, ByteBuffer byteBuffer, ByteBuffer byteBuffer2) throws GeneralSecurityException {
        int iRemaining = byteBuffer2.remaining();
        int i14 = iRemaining / 64;
        int i15 = i14 + 1;
        for (int i16 = 0; i16 < i15; i16++) {
            ByteBuffer byteBufferM4550a = m4550a(bArr, this.f7102b + i16);
            if (i16 == i14) {
                C1432g.m4539c(byteBuffer, byteBuffer2, byteBufferM4550a, iRemaining % 64);
            } else {
                C1432g.m4539c(byteBuffer, byteBuffer2, byteBufferM4550a, 64);
            }
        }
    }
}
