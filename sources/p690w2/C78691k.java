package p690w2;

import java.util.Iterator;
import p660v2.C77127a;
import p660v2.C77131e;
import p690w2.C78686f;

/* compiled from: HelperReferences.java */
/* renamed from: w2.k */
/* loaded from: classes.dex */
public class C78691k extends AbstractC78696p {
    public C78691k(C77131e c77131e) {
        super(c77131e);
    }

    /* renamed from: q */
    private void m247081q(C78686f c78686f) {
        this.f322693h.f322643k.add(c78686f);
        c78686f.f322644l.add(this.f322693h);
    }

    @Override // p690w2.AbstractC78696p, p690w2.InterfaceC78684d
    /* renamed from: a */
    public void mo247041a(InterfaceC78684d interfaceC78684d) {
        C77127a c77127a = (C77127a) this.f322687b;
        int iM241914x1 = c77127a.m241914x1();
        Iterator<C78686f> it = this.f322693h.f322644l.iterator();
        int i14 = 0;
        int i15 = -1;
        while (it.hasNext()) {
            int i16 = it.next().f322639g;
            if (i15 == -1 || i16 < i15) {
                i15 = i16;
            }
            if (i14 < i16) {
                i14 = i16;
            }
        }
        if (iM241914x1 == 0 || iM241914x1 == 2) {
            this.f322693h.mo247066d(i15 + c77127a.m241915y1());
        } else {
            this.f322693h.mo247066d(i14 + c77127a.m241915y1());
        }
    }

    @Override // p690w2.AbstractC78696p
    /* renamed from: d */
    public void mo247042d() {
        C77131e c77131e = this.f322687b;
        if (c77131e instanceof C77127a) {
            this.f322693h.f322634b = true;
            C77127a c77127a = (C77127a) c77131e;
            int iM241914x1 = c77127a.m241914x1();
            boolean zM241913w1 = c77127a.m241913w1();
            int i14 = 0;
            if (iM241914x1 == 0) {
                this.f322693h.f322637e = C78686f.a.LEFT;
                while (i14 < c77127a.f313463M0) {
                    C77131e c77131e2 = c77127a.f313462L0[i14];
                    if (zM241913w1 || c77131e2.m241989X() != 8) {
                        C78686f c78686f = c77131e2.f313329e.f322693h;
                        c78686f.f322643k.add(this.f322693h);
                        this.f322693h.f322644l.add(c78686f);
                    }
                    i14++;
                }
                m247081q(this.f322687b.f313329e.f322693h);
                m247081q(this.f322687b.f313329e.f322694i);
                return;
            }
            if (iM241914x1 == 1) {
                this.f322693h.f322637e = C78686f.a.RIGHT;
                while (i14 < c77127a.f313463M0) {
                    C77131e c77131e3 = c77127a.f313462L0[i14];
                    if (zM241913w1 || c77131e3.m241989X() != 8) {
                        C78686f c78686f2 = c77131e3.f313329e.f322694i;
                        c78686f2.f322643k.add(this.f322693h);
                        this.f322693h.f322644l.add(c78686f2);
                    }
                    i14++;
                }
                m247081q(this.f322687b.f313329e.f322693h);
                m247081q(this.f322687b.f313329e.f322694i);
                return;
            }
            if (iM241914x1 == 2) {
                this.f322693h.f322637e = C78686f.a.TOP;
                while (i14 < c77127a.f313463M0) {
                    C77131e c77131e4 = c77127a.f313462L0[i14];
                    if (zM241913w1 || c77131e4.m241989X() != 8) {
                        C78686f c78686f3 = c77131e4.f313331f.f322693h;
                        c78686f3.f322643k.add(this.f322693h);
                        this.f322693h.f322644l.add(c78686f3);
                    }
                    i14++;
                }
                m247081q(this.f322687b.f313331f.f322693h);
                m247081q(this.f322687b.f313331f.f322694i);
                return;
            }
            if (iM241914x1 != 3) {
                return;
            }
            this.f322693h.f322637e = C78686f.a.BOTTOM;
            while (i14 < c77127a.f313463M0) {
                C77131e c77131e5 = c77127a.f313462L0[i14];
                if (zM241913w1 || c77131e5.m241989X() != 8) {
                    C78686f c78686f4 = c77131e5.f313331f.f322694i;
                    c78686f4.f322643k.add(this.f322693h);
                    this.f322693h.f322644l.add(c78686f4);
                }
                i14++;
            }
            m247081q(this.f322687b.f313331f.f322693h);
            m247081q(this.f322687b.f313331f.f322694i);
        }
    }

    @Override // p690w2.AbstractC78696p
    /* renamed from: e */
    public void mo247043e() {
        C77131e c77131e = this.f322687b;
        if (c77131e instanceof C77127a) {
            int iM241914x1 = ((C77127a) c77131e).m241914x1();
            if (iM241914x1 == 0 || iM241914x1 == 1) {
                this.f322687b.m242034o1(this.f322693h.f322639g);
            } else {
                this.f322687b.m242036p1(this.f322693h.f322639g);
            }
        }
    }

    @Override // p690w2.AbstractC78696p
    /* renamed from: f */
    public void mo247044f() {
        this.f322688c = null;
        this.f322693h.m247065c();
    }

    @Override // p690w2.AbstractC78696p
    /* renamed from: m */
    public boolean mo247046m() {
        return false;
    }
}
