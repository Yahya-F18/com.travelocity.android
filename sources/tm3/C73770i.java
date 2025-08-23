package tm3;

import an3.C1448w;
import com.google.crypto.tink.shaded.protobuf.AbstractC19241i;
import com.google.crypto.tink.shaded.protobuf.C19262p;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;
import sm3.AbstractC69392h;
import sm3.C69398n;
import sm3.C69402r;
import sm3.InterfaceC69385a;
import zm3.C88020e0;
import zm3.C88022f0;
import zm3.C88047y;

/* compiled from: KmsAeadKeyManager.java */
/* renamed from: tm3.i */
/* loaded from: classes10.dex */
public class C73770i extends AbstractC69392h<C88020e0> {

    /* compiled from: KmsAeadKeyManager.java */
    /* renamed from: tm3.i$a */
    public class a extends AbstractC69392h.b<InterfaceC69385a, C88020e0> {
        public a(Class cls) {
            super(cls);
        }

        @Override // sm3.AbstractC69392h.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC69385a mo216701a(C88020e0 c88020e0) throws GeneralSecurityException {
            String strM276927E = c88020e0.m276903F().m276927E();
            return C69398n.m216729a(strM276927E).mo216728b(strM276927E);
        }
    }

    public C73770i() {
        super(C88020e0.class, new a(InterfaceC69385a.class));
    }

    /* renamed from: l */
    public static void m232564l(boolean z14) throws GeneralSecurityException {
        C69402r.m216761q(new C73770i(), z14);
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: c */
    public String mo216690c() {
        return "type.googleapis.com/google.crypto.tink.KmsAeadKey";
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: e */
    public AbstractC69392h.a<C88022f0, C88020e0> mo216692e() {
        return new b(C88022f0.class);
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: f */
    public C88047y.c mo216693f() {
        return C88047y.c.REMOTE;
    }

    /* renamed from: j */
    public int m232565j() {
        return 0;
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public C88020e0 mo216694g(AbstractC19241i abstractC19241i) throws InvalidProtocolBufferException {
        return C88020e0.m276901I(abstractC19241i, C19262p.m52943b());
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public void mo216696i(C88020e0 c88020e0) throws GeneralSecurityException {
        C1448w.m4593c(c88020e0.m276904G(), m232565j());
    }

    /* compiled from: KmsAeadKeyManager.java */
    /* renamed from: tm3.i$b */
    public class b extends AbstractC69392h.a<C88022f0, C88020e0> {
        public b(Class cls) {
            super(cls);
        }

        @Override // sm3.AbstractC69392h.a
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public C88020e0 mo216697a(C88022f0 c88022f0) throws GeneralSecurityException {
            return C88020e0.m276900H().m276906o(c88022f0).m276907p(C73770i.this.m232565j()).build();
        }

        @Override // sm3.AbstractC69392h.a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public C88022f0 mo216699c(AbstractC19241i abstractC19241i) throws InvalidProtocolBufferException {
            return C88022f0.m276926F(abstractC19241i, C19262p.m52943b());
        }

        @Override // sm3.AbstractC69392h.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public void mo216700d(C88022f0 c88022f0) throws GeneralSecurityException {
        }
    }
}
