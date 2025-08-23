package com.google.protobuf;

import java.io.IOException;

/* compiled from: UnknownFieldSetLiteSchema.java */
/* renamed from: com.google.protobuf.r1 */
/* loaded from: classes11.dex */
public class C19511r1 extends AbstractC19505p1<C19508q1, C19508q1> {
    @Override // com.google.protobuf.AbstractC19505p1
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public C19508q1 mo54711g(Object obj) {
        return ((AbstractC19527x) obj).unknownFields;
    }

    @Override // com.google.protobuf.AbstractC19505p1
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public int mo54712h(C19508q1 c19508q1) {
        return c19508q1.m54735d();
    }

    @Override // com.google.protobuf.AbstractC19505p1
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public int mo54713i(C19508q1 c19508q1) {
        return c19508q1.m54736e();
    }

    @Override // com.google.protobuf.AbstractC19505p1
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public C19508q1 mo54715k(C19508q1 c19508q1, C19508q1 c19508q12) {
        return C19508q1.m54725c().equals(c19508q12) ? c19508q1 : C19508q1.m54725c().equals(c19508q1) ? C19508q1.m54728n(c19508q1, c19508q12) : c19508q1.m54740k(c19508q12);
    }

    @Override // com.google.protobuf.AbstractC19505p1
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public C19508q1 mo54718n() {
        return C19508q1.m54729o();
    }

    @Override // com.google.protobuf.AbstractC19505p1
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public void mo54719o(Object obj, C19508q1 c19508q1) {
        mo54720p(obj, c19508q1);
    }

    @Override // com.google.protobuf.AbstractC19505p1
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public void mo54720p(Object obj, C19508q1 c19508q1) {
        ((AbstractC19527x) obj).unknownFields = c19508q1;
    }

    @Override // com.google.protobuf.AbstractC19505p1
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public C19508q1 mo54722r(C19508q1 c19508q1) {
        c19508q1.m54737h();
        return c19508q1;
    }

    @Override // com.google.protobuf.AbstractC19505p1
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public void mo54723s(C19508q1 c19508q1, InterfaceC19526w1 interfaceC19526w1) throws IOException {
        c19508q1.m54745t(interfaceC19526w1);
    }

    @Override // com.google.protobuf.AbstractC19505p1
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public void mo54724t(C19508q1 c19508q1, InterfaceC19526w1 interfaceC19526w1) throws IOException {
        c19508q1.m54746v(interfaceC19526w1);
    }

    @Override // com.google.protobuf.AbstractC19505p1
    /* renamed from: j */
    public void mo54714j(Object obj) {
        mo54711g(obj).m54737h();
    }

    @Override // com.google.protobuf.AbstractC19505p1
    /* renamed from: q */
    public boolean mo54721q(InterfaceC19481h1 interfaceC19481h1) {
        return false;
    }

    @Override // com.google.protobuf.AbstractC19505p1
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public void mo54705a(C19508q1 c19508q1, int i14, int i15) {
        c19508q1.m54744r(C19523v1.m55030c(i14, 5), Integer.valueOf(i15));
    }

    @Override // com.google.protobuf.AbstractC19505p1
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void mo54706b(C19508q1 c19508q1, int i14, long j14) {
        c19508q1.m54744r(C19523v1.m55030c(i14, 1), Long.valueOf(j14));
    }

    @Override // com.google.protobuf.AbstractC19505p1
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo54707c(C19508q1 c19508q1, int i14, C19508q1 c19508q12) {
        c19508q1.m54744r(C19523v1.m55030c(i14, 3), c19508q12);
    }

    @Override // com.google.protobuf.AbstractC19505p1
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo54708d(C19508q1 c19508q1, int i14, AbstractC19479h abstractC19479h) {
        c19508q1.m54744r(C19523v1.m55030c(i14, 2), abstractC19479h);
    }

    @Override // com.google.protobuf.AbstractC19505p1
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public void mo54709e(C19508q1 c19508q1, int i14, long j14) {
        c19508q1.m54744r(C19523v1.m55030c(i14, 0), Long.valueOf(j14));
    }

    @Override // com.google.protobuf.AbstractC19505p1
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public C19508q1 mo54710f(Object obj) {
        C19508q1 c19508q1Mo54711g = mo54711g(obj);
        if (c19508q1Mo54711g != C19508q1.m54725c()) {
            return c19508q1Mo54711g;
        }
        C19508q1 c19508q1M54729o = C19508q1.m54729o();
        mo54720p(obj, c19508q1M54729o);
        return c19508q1M54729o;
    }
}
