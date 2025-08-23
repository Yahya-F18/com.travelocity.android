package tm3;

import an3.C1432g;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.logging.Logger;
import sm3.C69400p;
import sm3.C69402r;
import sm3.InterfaceC69385a;
import sm3.InterfaceC69401q;

/* compiled from: AeadWrapper.java */
/* renamed from: tm3.b */
/* loaded from: classes10.dex */
public class C73763b implements InterfaceC69401q<InterfaceC69385a, InterfaceC69385a> {

    /* renamed from: a */
    public static final Logger f298053a = Logger.getLogger(C73763b.class.getName());

    /* compiled from: AeadWrapper.java */
    /* renamed from: tm3.b$b */
    public static class b implements InterfaceC69385a {

        /* renamed from: a */
        public final C69400p<InterfaceC69385a> f298054a;

        @Override // sm3.InterfaceC69385a
        /* renamed from: a */
        public byte[] mo4514a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            return C1432g.m4537a(this.f298054a.m216732b().m216737a(), this.f298054a.m216732b().m216739c().mo4514a(bArr, bArr2));
        }

        @Override // sm3.InterfaceC69385a
        /* renamed from: b */
        public byte[] mo4515b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            if (bArr.length > 5) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, 5);
                byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, 5, bArr.length);
                Iterator<C69400p.b<InterfaceC69385a>> it = this.f298054a.m216733c(bArrCopyOfRange).iterator();
                while (it.hasNext()) {
                    try {
                        return it.next().m216739c().mo4515b(bArrCopyOfRange2, bArr2);
                    } catch (GeneralSecurityException e14) {
                        C73763b.f298053a.info("ciphertext prefix matches a key, but cannot decrypt: " + e14.toString());
                    }
                }
            }
            Iterator<C69400p.b<InterfaceC69385a>> it4 = this.f298054a.m216735e().iterator();
            while (it4.hasNext()) {
                try {
                    return it4.next().m216739c().mo4515b(bArr, bArr2);
                } catch (GeneralSecurityException unused) {
                }
            }
            throw new GeneralSecurityException("decryption failed");
        }

        public b(C69400p<InterfaceC69385a> c69400p) {
            this.f298054a = c69400p;
        }
    }

    /* renamed from: e */
    public static void m232510e() throws GeneralSecurityException {
        C69402r.m216762r(new C73763b());
    }

    @Override // sm3.InterfaceC69401q
    /* renamed from: a */
    public Class<InterfaceC69385a> mo216742a() {
        return InterfaceC69385a.class;
    }

    @Override // sm3.InterfaceC69401q
    /* renamed from: b */
    public Class<InterfaceC69385a> mo216743b() {
        return InterfaceC69385a.class;
    }

    @Override // sm3.InterfaceC69401q
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public InterfaceC69385a mo216744c(C69400p<InterfaceC69385a> c69400p) throws GeneralSecurityException {
        return new b(c69400p);
    }
}
