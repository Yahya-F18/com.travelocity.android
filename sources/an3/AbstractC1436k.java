package an3;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import javax.crypto.AEADBadTagException;
import sm3.InterfaceC69385a;

/* compiled from: ChaCha20Poly1305Base.java */
/* renamed from: an3.k */
/* loaded from: classes10.dex */
public abstract class AbstractC1436k implements InterfaceC69385a {

    /* renamed from: a */
    public final AbstractC1434i f7103a;

    /* renamed from: b */
    public final AbstractC1434i f7104b;

    public AbstractC1436k(byte[] bArr) throws InvalidKeyException {
        this.f7103a = mo4554g(bArr, 1);
        this.f7104b = mo4554g(bArr, 0);
    }

    /* renamed from: f */
    public static byte[] m4555f(byte[] bArr, ByteBuffer byteBuffer) {
        int length = bArr.length % 16 == 0 ? bArr.length : (bArr.length + 16) - (bArr.length % 16);
        int iRemaining = byteBuffer.remaining();
        int i14 = iRemaining % 16;
        int i15 = (i14 == 0 ? iRemaining : (iRemaining + 16) - i14) + length;
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(i15 + 16).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.put(bArr);
        byteBufferOrder.position(length);
        byteBufferOrder.put(byteBuffer);
        byteBufferOrder.position(i15);
        byteBufferOrder.putLong(bArr.length);
        byteBufferOrder.putLong(iRemaining);
        return byteBufferOrder.array();
    }

    @Override // sm3.InterfaceC69385a
    /* renamed from: a */
    public byte[] mo4514a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length > 2147483631 - this.f7103a.mo4544e()) {
            throw new GeneralSecurityException("plaintext too long");
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length + this.f7103a.mo4544e() + 16);
        m4557d(byteBufferAllocate, bArr, bArr2);
        return byteBufferAllocate.array();
    }

    @Override // sm3.InterfaceC69385a
    /* renamed from: b */
    public byte[] mo4515b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        return m4556c(ByteBuffer.wrap(bArr), bArr2);
    }

    /* renamed from: c */
    public final byte[] m4556c(ByteBuffer byteBuffer, byte[] bArr) throws GeneralSecurityException {
        if (byteBuffer.remaining() < this.f7103a.mo4544e() + 16) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        int iPosition = byteBuffer.position();
        byte[] bArr2 = new byte[16];
        byteBuffer.position(byteBuffer.limit() - 16);
        byteBuffer.get(bArr2);
        byteBuffer.position(iPosition);
        byteBuffer.limit(byteBuffer.limit() - 16);
        byte[] bArr3 = new byte[this.f7103a.mo4544e()];
        byteBuffer.get(bArr3);
        if (bArr == null) {
            bArr = new byte[0];
        }
        try {
            C1442q.m4576f(m4558e(bArr3), m4555f(bArr, byteBuffer), bArr2);
            byteBuffer.position(iPosition);
            return this.f7103a.m4551c(byteBuffer);
        } catch (GeneralSecurityException e14) {
            throw new AEADBadTagException(e14.toString());
        }
    }

    /* renamed from: d */
    public final void m4557d(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (byteBuffer.remaining() < bArr.length + this.f7103a.mo4544e() + 16) {
            throw new IllegalArgumentException("Given ByteBuffer output is too small");
        }
        int iPosition = byteBuffer.position();
        this.f7103a.m4552d(byteBuffer, bArr);
        byteBuffer.position(iPosition);
        byte[] bArr3 = new byte[this.f7103a.mo4544e()];
        byteBuffer.get(bArr3);
        byteBuffer.limit(byteBuffer.limit() - 16);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        byte[] bArrM4571a = C1442q.m4571a(m4558e(bArr3), m4555f(bArr2, byteBuffer));
        byteBuffer.limit(byteBuffer.limit() + 16);
        byteBuffer.put(bArrM4571a);
    }

    /* renamed from: e */
    public final byte[] m4558e(byte[] bArr) throws GeneralSecurityException {
        ByteBuffer byteBufferM4550a = this.f7104b.m4550a(bArr, 0);
        byte[] bArr2 = new byte[32];
        byteBufferM4550a.get(bArr2);
        return bArr2;
    }

    /* renamed from: g */
    public abstract AbstractC1434i mo4554g(byte[] bArr, int i14) throws InvalidKeyException;
}
