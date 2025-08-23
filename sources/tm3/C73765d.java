package tm3;

import an3.C1426a;
import an3.C1446u;
import an3.C1448w;
import an3.InterfaceC1441p;
import com.google.crypto.tink.shaded.protobuf.AbstractC19241i;
import com.google.crypto.tink.shaded.protobuf.C19262p;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;
import sm3.AbstractC69392h;
import zm3.C88021f;
import zm3.C88023g;
import zm3.C88025h;
import zm3.C88047y;

/* compiled from: AesCtrKeyManager.java */
/* renamed from: tm3.d */
/* loaded from: classes10.dex */
public class C73765d extends AbstractC69392h<C88021f> {

    /* compiled from: AesCtrKeyManager.java */
    /* renamed from: tm3.d$a */
    public class a extends AbstractC69392h.b<InterfaceC1441p, C88021f> {
        public a(Class cls) {
            super(cls);
        }

        @Override // sm3.AbstractC69392h.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC1441p mo216701a(C88021f c88021f) throws GeneralSecurityException {
            return new C1426a(c88021f.m276917H().m52683B(), c88021f.m276918I().m276946E());
        }
    }

    /* compiled from: AesCtrKeyManager.java */
    /* renamed from: tm3.d$b */
    public class b extends AbstractC69392h.a<C88023g, C88021f> {
        public b(Class cls) {
            super(cls);
        }

        @Override // sm3.AbstractC69392h.a
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public C88021f mo216697a(C88023g c88023g) throws GeneralSecurityException {
            return C88021f.m276913K().m276922p(c88023g.m276932F()).m276921o(AbstractC19241i.m52678m(C1446u.m4587c(c88023g.m276931E()))).m276923q(C73765d.this.m232521k()).build();
        }

        @Override // sm3.AbstractC69392h.a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public C88023g mo216699c(AbstractC19241i abstractC19241i) throws InvalidProtocolBufferException {
            return C88023g.m276930G(abstractC19241i, C19262p.m52943b());
        }

        @Override // sm3.AbstractC69392h.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public void mo216700d(C88023g c88023g) throws GeneralSecurityException {
            C1448w.m4591a(c88023g.m276931E());
            C73765d.this.m232524n(c88023g.m276932F());
        }
    }

    public C73765d() {
        super(C88021f.class, new a(InterfaceC1441p.class));
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: c */
    public String mo216690c() {
        return "type.googleapis.com/google.crypto.tink.AesCtrKey";
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: e */
    public AbstractC69392h.a<C88023g, C88021f> mo216692e() {
        return new b(C88023g.class);
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: f */
    public C88047y.c mo216693f() {
        return C88047y.c.SYMMETRIC;
    }

    /* renamed from: k */
    public int m232521k() {
        return 0;
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public C88021f mo216694g(AbstractC19241i abstractC19241i) throws InvalidProtocolBufferException {
        return C88021f.m276914L(abstractC19241i, C19262p.m52943b());
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public void mo216696i(C88021f c88021f) throws GeneralSecurityException {
        C1448w.m4593c(c88021f.m276919J(), m232521k());
        C1448w.m4591a(c88021f.m276917H().size());
        m232524n(c88021f.m276918I());
    }

    /* renamed from: n */
    public final void m232524n(C88025h c88025h) throws GeneralSecurityException {
        if (c88025h.m276946E() < 12 || c88025h.m276946E() > 16) {
            throw new GeneralSecurityException("invalid IV size");
        }
    }
}
