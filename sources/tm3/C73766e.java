package tm3;

import an3.C1427b;
import an3.C1446u;
import an3.C1448w;
import com.google.crypto.tink.shaded.protobuf.AbstractC19241i;
import com.google.crypto.tink.shaded.protobuf.C19262p;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;
import sm3.AbstractC69392h;
import sm3.C69402r;
import sm3.InterfaceC69385a;
import zm3.C88027i;
import zm3.C88029j;
import zm3.C88047y;

/* compiled from: AesEaxKeyManager.java */
/* renamed from: tm3.e */
/* loaded from: classes10.dex */
public final class C73766e extends AbstractC69392h<C88027i> {

    /* compiled from: AesEaxKeyManager.java */
    /* renamed from: tm3.e$a */
    public class a extends AbstractC69392h.b<InterfaceC69385a, C88027i> {
        public a(Class cls) {
            super(cls);
        }

        @Override // sm3.AbstractC69392h.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC69385a mo216701a(C88027i c88027i) throws GeneralSecurityException {
            return new C1427b(c88027i.m276960G().m52683B(), c88027i.m276961H().m276977E());
        }
    }

    /* compiled from: AesEaxKeyManager.java */
    /* renamed from: tm3.e$b */
    public class b extends AbstractC69392h.a<C88029j, C88027i> {
        public b(Class cls) {
            super(cls);
        }

        @Override // sm3.AbstractC69392h.a
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public C88027i mo216697a(C88029j c88029j) throws GeneralSecurityException {
            return C88027i.m276956J().m276964o(AbstractC19241i.m52678m(C1446u.m4587c(c88029j.m276971D()))).m276965p(c88029j.m276972E()).m276966q(C73766e.this.m232530j()).build();
        }

        @Override // sm3.AbstractC69392h.a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public C88029j mo216699c(AbstractC19241i abstractC19241i) throws InvalidProtocolBufferException {
            return C88029j.m276970F(abstractC19241i, C19262p.m52943b());
        }

        @Override // sm3.AbstractC69392h.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public void mo216700d(C88029j c88029j) throws GeneralSecurityException {
            C1448w.m4591a(c88029j.m276971D());
            if (c88029j.m276972E().m276977E() != 12 && c88029j.m276972E().m276977E() != 16) {
                throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
            }
        }
    }

    public C73766e() {
        super(C88027i.class, new a(InterfaceC69385a.class));
    }

    /* renamed from: l */
    public static void m232529l(boolean z14) throws GeneralSecurityException {
        C69402r.m216761q(new C73766e(), z14);
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: c */
    public String mo216690c() {
        return "type.googleapis.com/google.crypto.tink.AesEaxKey";
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: e */
    public AbstractC69392h.a<C88029j, C88027i> mo216692e() {
        return new b(C88029j.class);
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: f */
    public C88047y.c mo216693f() {
        return C88047y.c.SYMMETRIC;
    }

    /* renamed from: j */
    public int m232530j() {
        return 0;
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public C88027i mo216694g(AbstractC19241i abstractC19241i) throws InvalidProtocolBufferException {
        return C88027i.m276957K(abstractC19241i, C19262p.m52943b());
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public void mo216696i(C88027i c88027i) throws GeneralSecurityException {
        C1448w.m4593c(c88027i.m276962I(), m232530j());
        C1448w.m4591a(c88027i.m276960G().size());
        if (c88027i.m276961H().m276977E() != 12 && c88027i.m276961H().m276977E() != 16) {
            throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
        }
    }
}
