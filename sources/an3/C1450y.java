package an3;

import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;

/* compiled from: XChaCha20Poly1305.java */
/* renamed from: an3.y */
/* loaded from: classes10.dex */
public final class C1450y extends AbstractC1436k {
    public C1450y(byte[] bArr) throws InvalidKeyException {
        super(bArr);
    }

    @Override // an3.AbstractC1436k, sm3.InterfaceC69385a
    /* renamed from: a */
    public /* bridge */ /* synthetic */ byte[] mo4514a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        return super.mo4514a(bArr, bArr2);
    }

    @Override // an3.AbstractC1436k, sm3.InterfaceC69385a
    /* renamed from: b */
    public /* bridge */ /* synthetic */ byte[] mo4515b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        return super.mo4515b(bArr, bArr2);
    }

    @Override // an3.AbstractC1436k
    /* renamed from: g */
    public AbstractC1434i mo4554g(byte[] bArr, int i14) throws InvalidKeyException {
        return new C1449x(bArr, i14);
    }
}
