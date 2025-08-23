package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.C19224c0;
import com.google.crypto.tink.shaded.protobuf.C19270r1;
import com.google.crypto.tink.shaded.protobuf.C19276u;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* compiled from: MessageSetSchema.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.u0 */
/* loaded from: classes10.dex */
public final class C19277u0<T> implements InterfaceC19234f1<T> {

    /* renamed from: a */
    public final InterfaceC19266q0 f63688a;

    /* renamed from: b */
    public final AbstractC19252l1<?, ?> f63689b;

    /* renamed from: c */
    public final boolean f63690c;

    /* renamed from: d */
    public final AbstractC19265q<?> f63691d;

    public C19277u0(AbstractC19252l1<?, ?> abstractC19252l1, AbstractC19265q<?> abstractC19265q, InterfaceC19266q0 interfaceC19266q0) {
        this.f63689b = abstractC19252l1;
        this.f63690c = abstractC19265q.mo53010e(interfaceC19266q0);
        this.f63691d = abstractC19265q;
        this.f63688a = interfaceC19266q0;
    }

    /* renamed from: k */
    private <UT, UB> int m53166k(AbstractC19252l1<UT, UB> abstractC19252l1, T t14) {
        return abstractC19252l1.mo52871i(abstractC19252l1.mo52869g(t14));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: l */
    private <UT, UB, ET extends C19276u.b<ET>> void m53167l(AbstractC19252l1<UT, UB> abstractC19252l1, AbstractC19265q<ET> abstractC19265q, T t14, InterfaceC19231e1 interfaceC19231e1, C19262p c19262p) throws Throwable {
        AbstractC19252l1<UT, UB> abstractC19252l12;
        UB ubMo52868f = abstractC19252l1.mo52868f(t14);
        Object objMo53009d = abstractC19265q.mo53009d(t14);
        while (interfaceC19231e1.mo52535m() != Integer.MAX_VALUE) {
            try {
                C19277u0 c19277u0 = this;
                abstractC19252l12 = abstractC19252l1;
                AbstractC19265q<ET> abstractC19265q2 = abstractC19265q;
                InterfaceC19231e1 interfaceC19231e12 = interfaceC19231e1;
                C19262p c19262p2 = c19262p;
                try {
                    if (!c19277u0.m53169n(interfaceC19231e12, c19262p2, abstractC19265q2, objMo53009d, abstractC19252l12, ubMo52868f)) {
                        abstractC19252l12.mo52877o(t14, ubMo52868f);
                        return;
                    }
                    this = c19277u0;
                    interfaceC19231e1 = interfaceC19231e12;
                    c19262p = c19262p2;
                    abstractC19265q = abstractC19265q2;
                    abstractC19252l1 = abstractC19252l12;
                } catch (Throwable th4) {
                    th = th4;
                    Throwable th5 = th;
                    abstractC19252l12.mo52877o(t14, ubMo52868f);
                    throw th5;
                }
            } catch (Throwable th6) {
                th = th6;
                abstractC19252l12 = abstractC19252l1;
            }
        }
        abstractC19252l1.mo52877o(t14, ubMo52868f);
    }

    /* renamed from: m */
    public static <T> C19277u0<T> m53168m(AbstractC19252l1<?, ?> abstractC19252l1, AbstractC19265q<?> abstractC19265q, InterfaceC19266q0 interfaceC19266q0) {
        return new C19277u0<>(abstractC19252l1, abstractC19265q, interfaceC19266q0);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19234f1
    /* renamed from: a */
    public void mo52572a(T t14, T t15) {
        C19240h1.m52621G(this.f63689b, t14, t15);
        if (this.f63690c) {
            C19240h1.m52619E(this.f63691d, t14, t15);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19234f1
    /* renamed from: b */
    public final boolean mo52573b(T t14) {
        return this.f63691d.mo53008c(t14).m53154o();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19234f1
    /* renamed from: c */
    public boolean mo52574c(T t14, T t15) {
        if (!this.f63689b.mo52869g(t14).equals(this.f63689b.mo52869g(t15))) {
            return false;
        }
        if (this.f63690c) {
            return this.f63691d.mo53008c(t14).equals(this.f63691d.mo53008c(t15));
        }
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19234f1
    /* renamed from: d */
    public void mo52575d(T t14) {
        this.f63689b.mo52872j(t14);
        this.f63691d.mo53011f(t14);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19234f1
    /* renamed from: e */
    public int mo52576e(T t14) {
        int iM53166k = m53166k(this.f63689b, t14);
        return this.f63690c ? iM53166k + this.f63691d.mo53008c(t14).m53149j() : iM53166k;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19234f1
    /* renamed from: f */
    public T mo52577f() {
        return (T) this.f63688a.newBuilderForType().buildPartial();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19234f1
    /* renamed from: g */
    public int mo52578g(T t14) {
        int iHashCode = this.f63689b.mo52869g(t14).hashCode();
        return this.f63690c ? (iHashCode * 53) + this.f63691d.mo53008c(t14).hashCode() : iHashCode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00cf A[EDGE_INSN: B:62:0x00cf->B:34:0x00cf BREAK  A[LOOP:1: B:17:0x006f->B:65:0x006f], SYNTHETIC] */
    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19234f1
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo52579h(T r11, byte[] r12, int r13, int r14, com.google.crypto.tink.shaded.protobuf.C19229e.b r15) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.C19277u0.mo52579h(java.lang.Object, byte[], int, int, com.google.crypto.tink.shaded.protobuf.e$b):void");
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19234f1
    /* renamed from: i */
    public void mo52580i(T t14, InterfaceC19231e1 interfaceC19231e1, C19262p c19262p) throws Throwable {
        m53167l(this.f63689b, this.f63691d, t14, interfaceC19231e1, c19262p);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19234f1
    /* renamed from: j */
    public void mo52581j(T t14, InterfaceC19273s1 interfaceC19273s1) throws IOException {
        Iterator itM53155r = this.f63691d.mo53008c(t14).m53155r();
        while (itM53155r.hasNext()) {
            Map.Entry entry = (Map.Entry) itM53155r.next();
            C19276u.b bVar = (C19276u.b) entry.getKey();
            if (bVar.mo53162e() != C19270r1.c.MESSAGE || bVar.mo53163f() || bVar.mo53164g()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof C19224c0.b) {
                interfaceC19273s1.mo52830b(bVar.getNumber(), ((C19224c0.b) entry).m52438a().m52452e());
            } else {
                interfaceC19273s1.mo52830b(bVar.getNumber(), entry.getValue());
            }
        }
        m53170o(this.f63689b, t14, interfaceC19273s1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: n */
    public final <UT, UB, ET extends C19276u.b<ET>> boolean m53169n(InterfaceC19231e1 interfaceC19231e1, C19262p c19262p, AbstractC19265q<ET> abstractC19265q, C19276u<ET> c19276u, AbstractC19252l1<UT, UB> abstractC19252l1, UB ub4) throws IOException {
        int tag = interfaceC19231e1.getTag();
        if (tag != C19270r1.f63622a) {
            if (C19270r1.m53060b(tag) != 2) {
                return interfaceC19231e1.mo52538p();
            }
            Object objMo53007b = abstractC19265q.mo53007b(c19262p, this.f63688a, C19270r1.m53059a(tag));
            if (objMo53007b == null) {
                return abstractC19252l1.m52875m(ub4, interfaceC19231e1);
            }
            abstractC19265q.mo53013h(interfaceC19231e1, objMo53007b, c19262p, c19276u);
            return true;
        }
        Object objMo53007b2 = null;
        int iMo52525c = 0;
        AbstractC19241i abstractC19241iMo52529g = null;
        while (interfaceC19231e1.mo52535m() != Integer.MAX_VALUE) {
            int tag2 = interfaceC19231e1.getTag();
            if (tag2 == C19270r1.f63624c) {
                iMo52525c = interfaceC19231e1.mo52525c();
                objMo53007b2 = abstractC19265q.mo53007b(c19262p, this.f63688a, iMo52525c);
            } else if (tag2 == C19270r1.f63625d) {
                if (objMo53007b2 != null) {
                    abstractC19265q.mo53013h(interfaceC19231e1, objMo53007b2, c19262p, c19276u);
                } else {
                    abstractC19241iMo52529g = interfaceC19231e1.mo52529g();
                }
            } else if (!interfaceC19231e1.mo52538p()) {
                break;
            }
        }
        if (interfaceC19231e1.getTag() != C19270r1.f63623b) {
            throw InvalidProtocolBufferException.m52392a();
        }
        if (abstractC19241iMo52529g != null) {
            if (objMo53007b2 != null) {
                abstractC19265q.mo53014i(abstractC19241iMo52529g, objMo53007b2, c19262p, c19276u);
            } else {
                abstractC19252l1.mo52866d(ub4, iMo52525c, abstractC19241iMo52529g);
            }
        }
        return true;
    }

    /* renamed from: o */
    public final <UT, UB> void m53170o(AbstractC19252l1<UT, UB> abstractC19252l1, T t14, InterfaceC19273s1 interfaceC19273s1) throws IOException {
        abstractC19252l1.mo52881s(abstractC19252l1.mo52869g(t14), interfaceC19273s1);
    }
}
