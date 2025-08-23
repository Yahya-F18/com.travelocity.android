package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* compiled from: UnknownFieldSetLiteSchema.java */
/* renamed from: androidx.datastore.preferences.protobuf.m1 */
/* loaded from: classes.dex */
public class C3903m1 extends AbstractC3897k1<C3900l1, C3900l1> {
    @Override // androidx.datastore.preferences.protobuf.AbstractC3897k1
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public C3900l1 mo17513g(Object obj) {
        return ((AbstractC3929x) obj).unknownFields;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3897k1
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public int mo17514h(C3900l1 c3900l1) {
        return c3900l1.m17551f();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3897k1
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public int mo17515i(C3900l1 c3900l1) {
        return c3900l1.m17552g();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3897k1
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public C3900l1 mo17517k(C3900l1 c3900l1, C3900l1 c3900l12) {
        return c3900l12.equals(C3900l1.m17543e()) ? c3900l1 : C3900l1.m17546k(c3900l1, c3900l12);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3897k1
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public C3900l1 mo17520n() {
        return C3900l1.m17547l();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3897k1
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public void mo17521o(Object obj, C3900l1 c3900l1) {
        mo17522p(obj, c3900l1);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3897k1
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public void mo17522p(Object obj, C3900l1 c3900l1) {
        ((AbstractC3929x) obj).unknownFields = c3900l1;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3897k1
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public C3900l1 mo17524r(C3900l1 c3900l1) {
        c3900l1.m17553j();
        return c3900l1;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3897k1
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public void mo17525s(C3900l1 c3900l1, InterfaceC3918r1 interfaceC3918r1) throws IOException {
        c3900l1.m17556o(interfaceC3918r1);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3897k1
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public void mo17526t(C3900l1 c3900l1, InterfaceC3918r1 interfaceC3918r1) throws IOException {
        c3900l1.m17557q(interfaceC3918r1);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3897k1
    /* renamed from: j */
    public void mo17516j(Object obj) {
        mo17513g(obj).m17553j();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3897k1
    /* renamed from: q */
    public boolean mo17523q(InterfaceC3876d1 interfaceC3876d1) {
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3897k1
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public void mo17507a(C3900l1 c3900l1, int i14, int i15) {
        c3900l1.m17555n(C3915q1.m17706c(i14, 5), Integer.valueOf(i15));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3897k1
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void mo17508b(C3900l1 c3900l1, int i14, long j14) {
        c3900l1.m17555n(C3915q1.m17706c(i14, 1), Long.valueOf(j14));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3897k1
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo17509c(C3900l1 c3900l1, int i14, C3900l1 c3900l12) {
        c3900l1.m17555n(C3915q1.m17706c(i14, 3), c3900l12);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3897k1
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo17510d(C3900l1 c3900l1, int i14, AbstractC3886h abstractC3886h) {
        c3900l1.m17555n(C3915q1.m17706c(i14, 2), abstractC3886h);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3897k1
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public void mo17511e(C3900l1 c3900l1, int i14, long j14) {
        c3900l1.m17555n(C3915q1.m17706c(i14, 0), Long.valueOf(j14));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3897k1
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public C3900l1 mo17512f(Object obj) {
        C3900l1 c3900l1Mo17513g = mo17513g(obj);
        if (c3900l1Mo17513g != C3900l1.m17543e()) {
            return c3900l1Mo17513g;
        }
        C3900l1 c3900l1M17547l = C3900l1.m17547l();
        mo17522p(obj, c3900l1M17547l);
        return c3900l1M17547l;
    }
}
