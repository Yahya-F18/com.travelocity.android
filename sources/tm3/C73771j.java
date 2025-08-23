package tm3;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import sm3.C69402r;
import sm3.InterfaceC69385a;
import zm3.C88012a0;

/* compiled from: KmsEnvelopeAead.java */
/* renamed from: tm3.j */
/* loaded from: classes10.dex */
public final class C73771j implements InterfaceC69385a {

    /* renamed from: c */
    public static final byte[] f298062c = new byte[0];

    /* renamed from: a */
    public final C88012a0 f298063a;

    /* renamed from: b */
    public final InterfaceC69385a f298064b;

    public C73771j(C88012a0 c88012a0, InterfaceC69385a interfaceC69385a) {
        this.f298063a = c88012a0;
        this.f298064b = interfaceC69385a;
    }

    @Override // sm3.InterfaceC69385a
    /* renamed from: a */
    public byte[] mo4514a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] byteArray = C69402r.m216759o(this.f298063a).toByteArray();
        return m232572c(this.f298064b.mo4514a(byteArray, f298062c), ((InterfaceC69385a) C69402r.m216753i(this.f298063a.m276803I(), byteArray, InterfaceC69385a.class)).mo4514a(bArr, bArr2));
    }

    @Override // sm3.InterfaceC69385a
    /* renamed from: b */
    public byte[] mo4515b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            int i14 = byteBufferWrap.getInt();
            if (i14 <= 0 || i14 > bArr.length - 4) {
                throw new GeneralSecurityException("invalid ciphertext");
            }
            byte[] bArr3 = new byte[i14];
            byteBufferWrap.get(bArr3, 0, i14);
            byte[] bArr4 = new byte[byteBufferWrap.remaining()];
            byteBufferWrap.get(bArr4, 0, byteBufferWrap.remaining());
            return ((InterfaceC69385a) C69402r.m216753i(this.f298063a.m276803I(), this.f298064b.mo4515b(bArr3, f298062c), InterfaceC69385a.class)).mo4515b(bArr4, bArr2);
        } catch (IndexOutOfBoundsException | NegativeArraySizeException | BufferUnderflowException e14) {
            throw new GeneralSecurityException("invalid ciphertext", e14);
        }
    }

    /* renamed from: c */
    public final byte[] m232572c(byte[] bArr, byte[] bArr2) {
        return ByteBuffer.allocate(bArr.length + 4 + bArr2.length).putInt(bArr.length).put(bArr).put(bArr2).array();
    }
}
