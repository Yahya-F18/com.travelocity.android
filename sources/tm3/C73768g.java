package tm3;

import an3.C1446u;
import an3.C1448w;
import com.google.crypto.tink.shaded.protobuf.AbstractC19241i;
import com.google.crypto.tink.shaded.protobuf.C19262p;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import sm3.AbstractC69392h;
import sm3.C69402r;
import sm3.InterfaceC69385a;
import um3.C76079a;
import zm3.C88036n;
import zm3.C88037o;
import zm3.C88047y;

/* compiled from: AesGcmSivKeyManager.java */
/* renamed from: tm3.g */
/* loaded from: classes10.dex */
public final class C73768g extends AbstractC69392h<C88036n> {

    /* compiled from: AesGcmSivKeyManager.java */
    /* renamed from: tm3.g$a */
    public class a extends AbstractC69392h.b<InterfaceC69385a, C88036n> {
        public a(Class cls) {
            super(cls);
        }

        @Override // sm3.AbstractC69392h.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC69385a mo216701a(C88036n c88036n) throws GeneralSecurityException {
            return new C76079a(c88036n.m277016F().m52683B());
        }
    }

    /* compiled from: AesGcmSivKeyManager.java */
    /* renamed from: tm3.g$b */
    public class b extends AbstractC69392h.a<C88037o, C88036n> {
        public b(Class cls) {
            super(cls);
        }

        @Override // sm3.AbstractC69392h.a
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public C88036n mo216697a(C88037o c88037o) {
            return C88036n.m277012H().m277018o(AbstractC19241i.m52678m(C1446u.m4587c(c88037o.m277022D()))).m277019p(C73768g.this.m232549k()).build();
        }

        @Override // sm3.AbstractC69392h.a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public C88037o mo216699c(AbstractC19241i abstractC19241i) throws InvalidProtocolBufferException {
            return C88037o.m277021E(abstractC19241i, C19262p.m52943b());
        }

        @Override // sm3.AbstractC69392h.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public void mo216700d(C88037o c88037o) throws GeneralSecurityException {
            C1448w.m4591a(c88037o.m277022D());
        }
    }

    public C73768g() {
        super(C88036n.class, new a(InterfaceC69385a.class));
    }

    /* renamed from: j */
    public static boolean m232547j() throws NoSuchPaddingException, NoSuchAlgorithmException {
        try {
            Cipher.getInstance("AES/GCM-SIV/NoPadding");
            return true;
        } catch (NoSuchAlgorithmException | NoSuchPaddingException unused) {
            return false;
        }
    }

    /* renamed from: m */
    public static void m232548m(boolean z14) throws GeneralSecurityException {
        if (m232547j()) {
            C69402r.m216761q(new C73768g(), z14);
        }
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: c */
    public String mo216690c() {
        return "type.googleapis.com/google.crypto.tink.AesGcmSivKey";
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: e */
    public AbstractC69392h.a<C88037o, C88036n> mo216692e() {
        return new b(C88037o.class);
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: f */
    public C88047y.c mo216693f() {
        return C88047y.c.SYMMETRIC;
    }

    /* renamed from: k */
    public int m232549k() {
        return 0;
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public C88036n mo216694g(AbstractC19241i abstractC19241i) throws InvalidProtocolBufferException {
        return C88036n.m277013I(abstractC19241i, C19262p.m52943b());
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public void mo216696i(C88036n c88036n) throws GeneralSecurityException {
        C1448w.m4593c(c88036n.m277017G(), m232549k());
        C1448w.m4591a(c88036n.m277016F().size());
    }
}
