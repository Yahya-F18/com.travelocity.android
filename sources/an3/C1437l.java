package an3;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import sm3.InterfaceC69385a;
import sm3.InterfaceC69399o;

/* compiled from: EncryptThenAuthenticate.java */
/* renamed from: an3.l */
/* loaded from: classes10.dex */
public final class C1437l implements InterfaceC69385a {

    /* renamed from: a */
    public final InterfaceC1441p f7105a;

    /* renamed from: b */
    public final InterfaceC69399o f7106b;

    /* renamed from: c */
    public final int f7107c;

    public C1437l(InterfaceC1441p interfaceC1441p, InterfaceC69399o interfaceC69399o, int i14) {
        this.f7105a = interfaceC1441p;
        this.f7106b = interfaceC69399o;
        this.f7107c = i14;
    }

    @Override // sm3.InterfaceC69385a
    /* renamed from: a */
    public byte[] mo4514a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArrEncrypt = this.f7105a.encrypt(bArr);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        return C1432g.m4537a(bArrEncrypt, this.f7106b.mo4584b(C1432g.m4537a(bArr2, bArrEncrypt, Arrays.copyOf(ByteBuffer.allocate(8).putLong(bArr2.length * 8).array(), 8))));
    }

    @Override // sm3.InterfaceC69385a
    /* renamed from: b */
    public byte[] mo4515b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        int i14 = this.f7107c;
        if (length < i14) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, bArr.length - i14);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, bArr.length - this.f7107c, bArr.length);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        this.f7106b.mo4583a(bArrCopyOfRange2, C1432g.m4537a(bArr2, bArrCopyOfRange, Arrays.copyOf(ByteBuffer.allocate(8).putLong(bArr2.length * 8).array(), 8)));
        return this.f7105a.decrypt(bArrCopyOfRange);
    }
}
