package an3;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import sm3.InterfaceC69399o;
import ym3.InterfaceC85763a;

/* compiled from: PrfMac.java */
/* renamed from: an3.t */
/* loaded from: classes10.dex */
public class C1445t implements InterfaceC69399o {

    /* renamed from: a */
    public final InterfaceC85763a f7128a;

    /* renamed from: b */
    public final int f7129b;

    public C1445t(InterfaceC85763a interfaceC85763a, int i14) throws GeneralSecurityException {
        this.f7128a = interfaceC85763a;
        this.f7129b = i14;
        if (i14 < 10) {
            throw new InvalidAlgorithmParameterException("tag size too small, need at least 10 bytes");
        }
        interfaceC85763a.mo4578a(new byte[0], i14);
    }

    @Override // sm3.InterfaceC69399o
    /* renamed from: a */
    public void mo4583a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (!C1432g.m4538b(mo4584b(bArr2), bArr)) {
            throw new GeneralSecurityException("invalid MAC");
        }
    }

    @Override // sm3.InterfaceC69399o
    /* renamed from: b */
    public byte[] mo4584b(byte[] bArr) throws GeneralSecurityException {
        return this.f7128a.mo4578a(bArr, this.f7129b);
    }
}
