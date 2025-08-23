package xm3;

import an3.C1432g;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.logging.Logger;
import sm3.C69400p;
import sm3.C69402r;
import sm3.InterfaceC69399o;
import sm3.InterfaceC69401q;
import zm3.EnumC88028i0;

/* compiled from: MacWrapper.java */
/* renamed from: xm3.d */
/* loaded from: classes10.dex */
public class C83427d implements InterfaceC69401q<InterfaceC69399o, InterfaceC69399o> {

    /* renamed from: a */
    public static final Logger f343959a = Logger.getLogger(C83427d.class.getName());

    /* compiled from: MacWrapper.java */
    /* renamed from: xm3.d$b */
    public static class b implements InterfaceC69399o {

        /* renamed from: a */
        public final C69400p<InterfaceC69399o> f343960a;

        /* renamed from: b */
        public final byte[] f343961b;

        @Override // sm3.InterfaceC69399o
        /* renamed from: a */
        public void mo4583a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            if (bArr.length <= 5) {
                throw new GeneralSecurityException("tag too short");
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr, 5);
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 5, bArr.length);
            for (C69400p.b<InterfaceC69399o> bVar : this.f343960a.m216733c(bArrCopyOf)) {
                try {
                    if (bVar.m216738b().equals(EnumC88028i0.LEGACY)) {
                        bVar.m216739c().mo4583a(bArrCopyOfRange, C1432g.m4537a(bArr2, this.f343961b));
                    } else {
                        bVar.m216739c().mo4583a(bArrCopyOfRange, bArr2);
                    }
                    return;
                } catch (GeneralSecurityException e14) {
                    C83427d.f343959a.info("tag prefix matches a key, but cannot verify: " + e14);
                }
            }
            Iterator<C69400p.b<InterfaceC69399o>> it = this.f343960a.m216735e().iterator();
            while (it.hasNext()) {
                try {
                    it.next().m216739c().mo4583a(bArr, bArr2);
                    return;
                } catch (GeneralSecurityException unused) {
                }
            }
            throw new GeneralSecurityException("invalid MAC");
        }

        @Override // sm3.InterfaceC69399o
        /* renamed from: b */
        public byte[] mo4584b(byte[] bArr) throws GeneralSecurityException {
            return this.f343960a.m216732b().m216738b().equals(EnumC88028i0.LEGACY) ? C1432g.m4537a(this.f343960a.m216732b().m216737a(), this.f343960a.m216732b().m216739c().mo4584b(C1432g.m4537a(bArr, this.f343961b))) : C1432g.m4537a(this.f343960a.m216732b().m216737a(), this.f343960a.m216732b().m216739c().mo4584b(bArr));
        }

        public b(C69400p<InterfaceC69399o> c69400p) {
            this.f343961b = new byte[]{0};
            this.f343960a = c69400p;
        }
    }

    /* renamed from: e */
    public static void m262979e() throws GeneralSecurityException {
        C69402r.m216762r(new C83427d());
    }

    @Override // sm3.InterfaceC69401q
    /* renamed from: a */
    public Class<InterfaceC69399o> mo216742a() {
        return InterfaceC69399o.class;
    }

    @Override // sm3.InterfaceC69401q
    /* renamed from: b */
    public Class<InterfaceC69399o> mo216743b() {
        return InterfaceC69399o.class;
    }

    @Override // sm3.InterfaceC69401q
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public InterfaceC69399o mo216744c(C69400p<InterfaceC69399o> c69400p) throws GeneralSecurityException {
        return new b(c69400p);
    }
}
