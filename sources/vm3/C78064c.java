package vm3;

import an3.C1432g;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.logging.Logger;
import sm3.C69400p;
import sm3.C69402r;
import sm3.InterfaceC69388d;
import sm3.InterfaceC69401q;

/* compiled from: DeterministicAeadWrapper.java */
/* renamed from: vm3.c */
/* loaded from: classes10.dex */
public class C78064c implements InterfaceC69401q<InterfaceC69388d, InterfaceC69388d> {

    /* renamed from: a */
    public static final Logger f319804a = Logger.getLogger(C78064c.class.getName());

    /* compiled from: DeterministicAeadWrapper.java */
    /* renamed from: vm3.c$a */
    public static class a implements InterfaceC69388d {

        /* renamed from: a */
        public C69400p<InterfaceC69388d> f319805a;

        public a(C69400p<InterfaceC69388d> c69400p) {
            this.f319805a = c69400p;
        }

        @Override // sm3.InterfaceC69388d
        /* renamed from: a */
        public byte[] mo4523a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            if (bArr.length > 5) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, 5);
                byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, 5, bArr.length);
                Iterator<C69400p.b<InterfaceC69388d>> it = this.f319805a.m216733c(bArrCopyOfRange).iterator();
                while (it.hasNext()) {
                    try {
                        return it.next().m216739c().mo4523a(bArrCopyOfRange2, bArr2);
                    } catch (GeneralSecurityException e14) {
                        C78064c.f319804a.info("ciphertext prefix matches a key, but cannot decrypt: " + e14.toString());
                    }
                }
            }
            Iterator<C69400p.b<InterfaceC69388d>> it4 = this.f319805a.m216735e().iterator();
            while (it4.hasNext()) {
                try {
                    return it4.next().m216739c().mo4523a(bArr, bArr2);
                } catch (GeneralSecurityException unused) {
                }
            }
            throw new GeneralSecurityException("decryption failed");
        }

        @Override // sm3.InterfaceC69388d
        /* renamed from: b */
        public byte[] mo4524b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            return C1432g.m4537a(this.f319805a.m216732b().m216737a(), this.f319805a.m216732b().m216739c().mo4524b(bArr, bArr2));
        }
    }

    /* renamed from: e */
    public static void m245288e() throws GeneralSecurityException {
        C69402r.m216762r(new C78064c());
    }

    @Override // sm3.InterfaceC69401q
    /* renamed from: a */
    public Class<InterfaceC69388d> mo216742a() {
        return InterfaceC69388d.class;
    }

    @Override // sm3.InterfaceC69401q
    /* renamed from: b */
    public Class<InterfaceC69388d> mo216743b() {
        return InterfaceC69388d.class;
    }

    @Override // sm3.InterfaceC69401q
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public InterfaceC69388d mo216744c(C69400p<InterfaceC69388d> c69400p) {
        return new a(c69400p);
    }
}
