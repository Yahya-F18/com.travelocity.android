package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;

/* compiled from: UnknownFieldSetLiteSchema.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.n1 */
/* loaded from: classes10.dex */
public class C19258n1 extends AbstractC19252l1<C19255m1, C19255m1> {
    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19252l1
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public C19255m1 mo52869g(Object obj) {
        return ((AbstractC19284y) obj).unknownFields;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19252l1
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public int mo52870h(C19255m1 c19255m1) {
        return c19255m1.m52907f();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19252l1
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public int mo52871i(C19255m1 c19255m1) {
        return c19255m1.m52908g();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19252l1
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public C19255m1 mo52873k(C19255m1 c19255m1, C19255m1 c19255m12) {
        return c19255m12.equals(C19255m1.m52899e()) ? c19255m1 : C19255m1.m52902k(c19255m1, c19255m12);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19252l1
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public C19255m1 mo52876n() {
        return C19255m1.m52903l();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19252l1
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public void mo52877o(Object obj, C19255m1 c19255m1) {
        mo52878p(obj, c19255m1);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19252l1
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public void mo52878p(Object obj, C19255m1 c19255m1) {
        ((AbstractC19284y) obj).unknownFields = c19255m1;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19252l1
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public C19255m1 mo52880r(C19255m1 c19255m1) {
        c19255m1.m52909j();
        return c19255m1;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19252l1
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public void mo52881s(C19255m1 c19255m1, InterfaceC19273s1 interfaceC19273s1) throws IOException {
        c19255m1.m52912o(interfaceC19273s1);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19252l1
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public void mo52882t(C19255m1 c19255m1, InterfaceC19273s1 interfaceC19273s1) throws IOException {
        c19255m1.m52913q(interfaceC19273s1);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19252l1
    /* renamed from: j */
    public void mo52872j(Object obj) {
        mo52869g(obj).m52909j();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19252l1
    /* renamed from: q */
    public boolean mo52879q(InterfaceC19231e1 interfaceC19231e1) {
        return false;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19252l1
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public void mo52863a(C19255m1 c19255m1, int i14, int i15) {
        c19255m1.m52911n(C19270r1.m53061c(i14, 5), Integer.valueOf(i15));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19252l1
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void mo52864b(C19255m1 c19255m1, int i14, long j14) {
        c19255m1.m52911n(C19270r1.m53061c(i14, 1), Long.valueOf(j14));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19252l1
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo52865c(C19255m1 c19255m1, int i14, C19255m1 c19255m12) {
        c19255m1.m52911n(C19270r1.m53061c(i14, 3), c19255m12);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19252l1
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo52866d(C19255m1 c19255m1, int i14, AbstractC19241i abstractC19241i) {
        c19255m1.m52911n(C19270r1.m53061c(i14, 2), abstractC19241i);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19252l1
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public void mo52867e(C19255m1 c19255m1, int i14, long j14) {
        c19255m1.m52911n(C19270r1.m53061c(i14, 0), Long.valueOf(j14));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19252l1
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public C19255m1 mo52868f(Object obj) {
        C19255m1 c19255m1Mo52869g = mo52869g(obj);
        if (c19255m1Mo52869g != C19255m1.m52899e()) {
            return c19255m1Mo52869g;
        }
        C19255m1 c19255m1M52903l = C19255m1.m52903l();
        mo52878p(obj, c19255m1M52903l);
        return c19255m1M52903l;
    }
}
