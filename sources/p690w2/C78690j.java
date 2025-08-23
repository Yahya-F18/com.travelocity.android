package p690w2;

import p660v2.C77131e;
import p660v2.C77134h;

/* compiled from: GuidelineReference.java */
/* renamed from: w2.j */
/* loaded from: classes.dex */
public class C78690j extends AbstractC78696p {
    public C78690j(C77131e c77131e) {
        super(c77131e);
        c77131e.f313329e.mo247044f();
        c77131e.f313331f.mo247044f();
        this.f322691f = ((C77134h) c77131e).m242154u1();
    }

    @Override // p690w2.AbstractC78696p, p690w2.InterfaceC78684d
    /* renamed from: a */
    public void mo247041a(InterfaceC78684d interfaceC78684d) {
        C78686f c78686f = this.f322693h;
        if (c78686f.f322635c && !c78686f.f322642j) {
            this.f322693h.mo247066d((int) ((c78686f.f322644l.get(0).f322639g * ((C77134h) this.f322687b).m242157x1()) + 0.5f));
        }
    }

    @Override // p690w2.AbstractC78696p
    /* renamed from: d */
    public void mo247042d() {
        C77134h c77134h = (C77134h) this.f322687b;
        int iM242155v1 = c77134h.m242155v1();
        int iM242156w1 = c77134h.m242156w1();
        c77134h.m242157x1();
        if (c77134h.m242154u1() == 1) {
            if (iM242155v1 != -1) {
                this.f322693h.f322644l.add(this.f322687b.f313322a0.f313329e.f322693h);
                this.f322687b.f313322a0.f313329e.f322693h.f322643k.add(this.f322693h);
                this.f322693h.f322638f = iM242155v1;
            } else if (iM242156w1 != -1) {
                this.f322693h.f322644l.add(this.f322687b.f313322a0.f313329e.f322694i);
                this.f322687b.f313322a0.f313329e.f322694i.f322643k.add(this.f322693h);
                this.f322693h.f322638f = -iM242156w1;
            } else {
                C78686f c78686f = this.f322693h;
                c78686f.f322634b = true;
                c78686f.f322644l.add(this.f322687b.f313322a0.f313329e.f322694i);
                this.f322687b.f313322a0.f313329e.f322694i.f322643k.add(this.f322693h);
            }
            m247080q(this.f322687b.f313329e.f322693h);
            m247080q(this.f322687b.f313329e.f322694i);
            return;
        }
        if (iM242155v1 != -1) {
            this.f322693h.f322644l.add(this.f322687b.f313322a0.f313331f.f322693h);
            this.f322687b.f313322a0.f313331f.f322693h.f322643k.add(this.f322693h);
            this.f322693h.f322638f = iM242155v1;
        } else if (iM242156w1 != -1) {
            this.f322693h.f322644l.add(this.f322687b.f313322a0.f313331f.f322694i);
            this.f322687b.f313322a0.f313331f.f322694i.f322643k.add(this.f322693h);
            this.f322693h.f322638f = -iM242156w1;
        } else {
            C78686f c78686f2 = this.f322693h;
            c78686f2.f322634b = true;
            c78686f2.f322644l.add(this.f322687b.f313322a0.f313331f.f322694i);
            this.f322687b.f313322a0.f313331f.f322694i.f322643k.add(this.f322693h);
        }
        m247080q(this.f322687b.f313331f.f322693h);
        m247080q(this.f322687b.f313331f.f322694i);
    }

    @Override // p690w2.AbstractC78696p
    /* renamed from: e */
    public void mo247043e() {
        if (((C77134h) this.f322687b).m242154u1() == 1) {
            this.f322687b.m242034o1(this.f322693h.f322639g);
        } else {
            this.f322687b.m242036p1(this.f322693h.f322639g);
        }
    }

    @Override // p690w2.AbstractC78696p
    /* renamed from: f */
    public void mo247044f() {
        this.f322693h.m247065c();
    }

    @Override // p690w2.AbstractC78696p
    /* renamed from: m */
    public boolean mo247046m() {
        return false;
    }

    /* renamed from: q */
    public final void m247080q(C78686f c78686f) {
        this.f322693h.f322643k.add(c78686f);
        c78686f.f322644l.add(this.f322693h);
    }
}
