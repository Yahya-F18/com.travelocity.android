package tm3;

import an3.C1437l;
import an3.C1448w;
import an3.InterfaceC1441p;
import com.google.crypto.tink.shaded.protobuf.AbstractC19241i;
import com.google.crypto.tink.shaded.protobuf.C19262p;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;
import sm3.AbstractC69392h;
import sm3.C69402r;
import sm3.InterfaceC69385a;
import sm3.InterfaceC69399o;
import xm3.C83425b;
import zm3.C88017d;
import zm3.C88019e;
import zm3.C88021f;
import zm3.C88047y;

/* compiled from: AesCtrHmacAeadKeyManager.java */
/* renamed from: tm3.c */
/* loaded from: classes10.dex */
public final class C73764c extends AbstractC69392h<C88017d> {

    /* compiled from: AesCtrHmacAeadKeyManager.java */
    /* renamed from: tm3.c$a */
    public class a extends AbstractC69392h.b<InterfaceC69385a, C88017d> {
        public a(Class cls) {
            super(cls);
        }

        @Override // sm3.AbstractC69392h.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC69385a mo216701a(C88017d c88017d) throws GeneralSecurityException {
            return new C1437l((InterfaceC1441p) new C73765d().m216691d(c88017d.m276860G(), InterfaceC1441p.class), (InterfaceC69399o) new C83425b().m216691d(c88017d.m276861H(), InterfaceC69399o.class), c88017d.m276861H().m277076I().m277090F());
        }
    }

    /* compiled from: AesCtrHmacAeadKeyManager.java */
    /* renamed from: tm3.c$b */
    public class b extends AbstractC69392h.a<C88019e, C88017d> {
        public b(Class cls) {
            super(cls);
        }

        @Override // sm3.AbstractC69392h.a
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public C88017d mo216697a(C88019e c88019e) throws GeneralSecurityException {
            C88021f c88021fMo216697a = new C73765d().mo216692e().mo216697a(c88019e.m276895D());
            return C88017d.m276857J().m276865o(c88021fMo216697a).m276866p(new C83425b().mo216692e().mo216697a(c88019e.m276896E())).m276867q(C73764c.this.m232513j()).build();
        }

        @Override // sm3.AbstractC69392h.a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public C88019e mo216699c(AbstractC19241i abstractC19241i) throws InvalidProtocolBufferException {
            return C88019e.m276894F(abstractC19241i, C19262p.m52943b());
        }

        @Override // sm3.AbstractC69392h.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public void mo216700d(C88019e c88019e) throws GeneralSecurityException {
            new C73765d().mo216692e().mo216700d(c88019e.m276895D());
            new C83425b().mo216692e().mo216700d(c88019e.m276896E());
            C1448w.m4591a(c88019e.m276895D().m276931E());
        }
    }

    public C73764c() {
        super(C88017d.class, new a(InterfaceC69385a.class));
    }

    /* renamed from: l */
    public static void m232512l(boolean z14) throws GeneralSecurityException {
        C69402r.m216761q(new C73764c(), z14);
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: c */
    public String mo216690c() {
        return "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey";
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: e */
    public AbstractC69392h.a<C88019e, C88017d> mo216692e() {
        return new b(C88019e.class);
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: f */
    public C88047y.c mo216693f() {
        return C88047y.c.SYMMETRIC;
    }

    /* renamed from: j */
    public int m232513j() {
        return 0;
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public C88017d mo216694g(AbstractC19241i abstractC19241i) throws InvalidProtocolBufferException {
        return C88017d.m276858K(abstractC19241i, C19262p.m52943b());
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public void mo216696i(C88017d c88017d) throws GeneralSecurityException {
        C1448w.m4593c(c88017d.m276862I(), m232513j());
        new C73765d().mo216696i(c88017d.m276860G());
        new C83425b().mo216696i(c88017d.m276861H());
    }
}
