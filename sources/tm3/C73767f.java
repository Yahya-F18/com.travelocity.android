package tm3;

import an3.C1428c;
import an3.C1446u;
import an3.C1448w;
import com.google.crypto.tink.shaded.protobuf.AbstractC19241i;
import com.google.crypto.tink.shaded.protobuf.C19262p;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;
import sm3.AbstractC69392h;
import sm3.C69391g;
import sm3.C69402r;
import sm3.InterfaceC69385a;
import zm3.C88033l;
import zm3.C88035m;
import zm3.C88047y;

/* compiled from: AesGcmKeyManager.java */
/* renamed from: tm3.f */
/* loaded from: classes10.dex */
public final class C73767f extends AbstractC69392h<C88033l> {

    /* compiled from: AesGcmKeyManager.java */
    /* renamed from: tm3.f$a */
    public class a extends AbstractC69392h.b<InterfaceC69385a, C88033l> {
        public a(Class cls) {
            super(cls);
        }

        @Override // sm3.AbstractC69392h.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC69385a mo216701a(C88033l c88033l) throws GeneralSecurityException {
            return new C1428c(c88033l.m276996F().m52683B());
        }
    }

    /* compiled from: AesGcmKeyManager.java */
    /* renamed from: tm3.f$b */
    public class b extends AbstractC69392h.a<C88035m, C88033l> {
        public b(Class cls) {
            super(cls);
        }

        @Override // sm3.AbstractC69392h.a
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public C88033l mo216697a(C88035m c88035m) throws GeneralSecurityException {
            return C88033l.m276992H().m276998o(AbstractC19241i.m52678m(C1446u.m4587c(c88035m.m277006E()))).m276999p(C73767f.this.m232540l()).build();
        }

        @Override // sm3.AbstractC69392h.a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public C88035m mo216699c(AbstractC19241i abstractC19241i) throws InvalidProtocolBufferException {
            return C88035m.m277005G(abstractC19241i, C19262p.m52943b());
        }

        @Override // sm3.AbstractC69392h.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public void mo216700d(C88035m c88035m) throws GeneralSecurityException {
            C1448w.m4591a(c88035m.m277006E());
        }
    }

    public C73767f() {
        super(C88033l.class, new a(InterfaceC69385a.class));
    }

    /* renamed from: j */
    public static final C69391g m232537j() {
        return m232538k(32, C69391g.b.TINK);
    }

    /* renamed from: k */
    public static C69391g m232538k(int i14, C69391g.b bVar) {
        return C69391g.m216685a(new C73767f().mo216690c(), C88035m.m277004F().m277008o(i14).build().toByteArray(), bVar);
    }

    /* renamed from: n */
    public static void m232539n(boolean z14) throws GeneralSecurityException {
        C69402r.m216761q(new C73767f(), z14);
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: c */
    public String mo216690c() {
        return "type.googleapis.com/google.crypto.tink.AesGcmKey";
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: e */
    public AbstractC69392h.a<C88035m, C88033l> mo216692e() {
        return new b(C88035m.class);
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: f */
    public C88047y.c mo216693f() {
        return C88047y.c.SYMMETRIC;
    }

    /* renamed from: l */
    public int m232540l() {
        return 0;
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public C88033l mo216694g(AbstractC19241i abstractC19241i) throws InvalidProtocolBufferException {
        return C88033l.m276993I(abstractC19241i, C19262p.m52943b());
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public void mo216696i(C88033l c88033l) throws GeneralSecurityException {
        C1448w.m4593c(c88033l.m276997G(), m232540l());
        C1448w.m4591a(c88033l.m276996F().size());
    }
}
