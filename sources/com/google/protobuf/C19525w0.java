package com.google.protobuf;

import com.google.protobuf.C19471e0;
import com.google.protobuf.C19515t;
import com.google.protobuf.C19523v1;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* compiled from: MessageSetSchema.java */
/* renamed from: com.google.protobuf.w0 */
/* loaded from: classes11.dex */
public final class C19525w0<T> implements InterfaceC19487j1<T> {

    /* renamed from: a */
    public final InterfaceC19513s0 f64725a;

    /* renamed from: b */
    public final AbstractC19505p1<?, ?> f64726b;

    /* renamed from: c */
    public final boolean f64727c;

    /* renamed from: d */
    public final AbstractC19503p<?> f64728d;

    public C19525w0(AbstractC19505p1<?, ?> abstractC19505p1, AbstractC19503p<?> abstractC19503p, InterfaceC19513s0 interfaceC19513s0) {
        this.f64726b = abstractC19505p1;
        this.f64727c = abstractC19503p.mo54696e(interfaceC19513s0);
        this.f64728d = abstractC19503p;
        this.f64725a = interfaceC19513s0;
    }

    /* renamed from: k */
    private <UT, UB> int m55034k(AbstractC19505p1<UT, UB> abstractC19505p1, T t14) {
        return abstractC19505p1.mo54713i(abstractC19505p1.mo54711g(t14));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: l */
    private <UT, UB, ET extends C19515t.b<ET>> void m55035l(AbstractC19505p1<UT, UB> abstractC19505p1, AbstractC19503p<ET> abstractC19503p, T t14, InterfaceC19481h1 interfaceC19481h1, C19500o c19500o) throws Throwable {
        AbstractC19505p1<UT, UB> abstractC19505p12;
        UB ubMo54710f = abstractC19505p1.mo54710f(t14);
        Object objMo54695d = abstractC19503p.mo54695d(t14);
        while (interfaceC19481h1.mo54331m() != Integer.MAX_VALUE) {
            try {
                C19525w0 c19525w0 = this;
                abstractC19505p12 = abstractC19505p1;
                AbstractC19503p<ET> abstractC19503p2 = abstractC19503p;
                InterfaceC19481h1 interfaceC19481h12 = interfaceC19481h1;
                C19500o c19500o2 = c19500o;
                try {
                    if (!c19525w0.m55037n(interfaceC19481h12, c19500o2, abstractC19503p2, objMo54695d, abstractC19505p12, ubMo54710f)) {
                        abstractC19505p12.mo54719o(t14, ubMo54710f);
                        return;
                    }
                    this = c19525w0;
                    interfaceC19481h1 = interfaceC19481h12;
                    c19500o = c19500o2;
                    abstractC19503p = abstractC19503p2;
                    abstractC19505p1 = abstractC19505p12;
                } catch (Throwable th4) {
                    th = th4;
                    Throwable th5 = th;
                    abstractC19505p12.mo54719o(t14, ubMo54710f);
                    throw th5;
                }
            } catch (Throwable th6) {
                th = th6;
                abstractC19505p12 = abstractC19505p1;
            }
        }
        abstractC19505p1.mo54719o(t14, ubMo54710f);
    }

    /* renamed from: m */
    public static <T> C19525w0<T> m55036m(AbstractC19505p1<?, ?> abstractC19505p1, AbstractC19503p<?> abstractC19503p, InterfaceC19513s0 interfaceC19513s0) {
        return new C19525w0<>(abstractC19505p1, abstractC19503p, interfaceC19513s0);
    }

    @Override // com.google.protobuf.InterfaceC19487j1
    /* renamed from: a */
    public void mo54492a(T t14, T t15) {
        C19493l1.m54580G(this.f64726b, t14, t15);
        if (this.f64727c) {
            C19493l1.m54578E(this.f64728d, t14, t15);
        }
    }

    @Override // com.google.protobuf.InterfaceC19487j1
    /* renamed from: b */
    public final boolean mo54493b(T t14) {
        return this.f64728d.mo54694c(t14).m54794p();
    }

    @Override // com.google.protobuf.InterfaceC19487j1
    /* renamed from: c */
    public boolean mo54494c(T t14, T t15) {
        if (!this.f64726b.mo54711g(t14).equals(this.f64726b.mo54711g(t15))) {
            return false;
        }
        if (this.f64727c) {
            return this.f64728d.mo54694c(t14).equals(this.f64728d.mo54694c(t15));
        }
        return true;
    }

    @Override // com.google.protobuf.InterfaceC19487j1
    /* renamed from: d */
    public void mo54495d(T t14) {
        this.f64726b.mo54714j(t14);
        this.f64728d.mo54697f(t14);
    }

    @Override // com.google.protobuf.InterfaceC19487j1
    /* renamed from: e */
    public int mo54496e(T t14) {
        int iM55034k = m55034k(this.f64726b, t14);
        return this.f64727c ? iM55034k + this.f64728d.mo54694c(t14).m54789j() : iM55034k;
    }

    @Override // com.google.protobuf.InterfaceC19487j1
    /* renamed from: f */
    public T mo54497f() {
        InterfaceC19513s0 interfaceC19513s0 = this.f64725a;
        return interfaceC19513s0 instanceof AbstractC19527x ? (T) ((AbstractC19527x) interfaceC19513s0).newMutableInstance() : (T) interfaceC19513s0.newBuilderForType().buildPartial();
    }

    @Override // com.google.protobuf.InterfaceC19487j1
    /* renamed from: g */
    public int mo54498g(T t14) {
        int iHashCode = this.f64726b.mo54711g(t14).hashCode();
        return this.f64727c ? (iHashCode * 53) + this.f64728d.mo54694c(t14).hashCode() : iHashCode;
    }

    @Override // com.google.protobuf.InterfaceC19487j1
    /* renamed from: h */
    public void mo54499h(T t14, InterfaceC19526w1 interfaceC19526w1) throws IOException {
        Iterator itM54795t = this.f64728d.mo54694c(t14).m54795t();
        while (itM54795t.hasNext()) {
            Map.Entry entry = (Map.Entry) itM54795t.next();
            C19515t.b bVar = (C19515t.b) entry.getKey();
            if (bVar.mo54803e() != C19523v1.c.MESSAGE || bVar.mo54804f() || bVar.mo54805g()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof C19471e0.b) {
                interfaceC19526w1.mo54525b(bVar.getNumber(), ((C19471e0.b) entry).m54227a().m54250e());
            } else {
                interfaceC19526w1.mo54525b(bVar.getNumber(), entry.getValue());
            }
        }
        m55038o(this.f64726b, t14, interfaceC19526w1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00cf A[EDGE_INSN: B:62:0x00cf->B:34:0x00cf BREAK  A[LOOP:1: B:17:0x006f->B:65:0x006f], SYNTHETIC] */
    @Override // com.google.protobuf.InterfaceC19487j1
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo54500i(T r11, byte[] r12, int r13, int r14, com.google.protobuf.C19470e.b r15) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C19525w0.mo54500i(java.lang.Object, byte[], int, int, com.google.protobuf.e$b):void");
    }

    @Override // com.google.protobuf.InterfaceC19487j1
    /* renamed from: j */
    public void mo54501j(T t14, InterfaceC19481h1 interfaceC19481h1, C19500o c19500o) throws Throwable {
        m55035l(this.f64726b, this.f64728d, t14, interfaceC19481h1, c19500o);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: n */
    public final <UT, UB, ET extends C19515t.b<ET>> boolean m55037n(InterfaceC19481h1 interfaceC19481h1, C19500o c19500o, AbstractC19503p<ET> abstractC19503p, C19515t<ET> c19515t, AbstractC19505p1<UT, UB> abstractC19505p1, UB ub4) throws IOException {
        int tag = interfaceC19481h1.getTag();
        int iMo54321c = 0;
        if (tag != C19523v1.f64688a) {
            if (C19523v1.m55029b(tag) != 2) {
                return interfaceC19481h1.mo54334p();
            }
            Object objMo54693b = abstractC19503p.mo54693b(c19500o, this.f64725a, C19523v1.m55028a(tag));
            if (objMo54693b == null) {
                return abstractC19505p1.m54717m(ub4, interfaceC19481h1, 0);
            }
            abstractC19503p.mo54699h(interfaceC19481h1, objMo54693b, c19500o, c19515t);
            return true;
        }
        Object objMo54693b2 = null;
        AbstractC19479h abstractC19479hMo54325g = null;
        while (interfaceC19481h1.mo54331m() != Integer.MAX_VALUE) {
            int tag2 = interfaceC19481h1.getTag();
            if (tag2 == C19523v1.f64690c) {
                iMo54321c = interfaceC19481h1.mo54321c();
                objMo54693b2 = abstractC19503p.mo54693b(c19500o, this.f64725a, iMo54321c);
            } else if (tag2 == C19523v1.f64691d) {
                if (objMo54693b2 != null) {
                    abstractC19503p.mo54699h(interfaceC19481h1, objMo54693b2, c19500o, c19515t);
                } else {
                    abstractC19479hMo54325g = interfaceC19481h1.mo54325g();
                }
            } else if (!interfaceC19481h1.mo54334p()) {
                break;
            }
        }
        if (interfaceC19481h1.getTag() != C19523v1.f64689b) {
            throw InvalidProtocolBufferException.m54134b();
        }
        if (abstractC19479hMo54325g != null) {
            if (objMo54693b2 != null) {
                abstractC19503p.mo54700i(abstractC19479hMo54325g, objMo54693b2, c19500o, c19515t);
            } else {
                abstractC19505p1.mo54708d(ub4, iMo54321c, abstractC19479hMo54325g);
            }
        }
        return true;
    }

    /* renamed from: o */
    public final <UT, UB> void m55038o(AbstractC19505p1<UT, UB> abstractC19505p1, T t14, InterfaceC19526w1 interfaceC19526w1) throws IOException {
        abstractC19505p1.mo54723s(abstractC19505p1.mo54711g(t14), interfaceC19526w1);
    }
}
