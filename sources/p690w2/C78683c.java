package p690w2;

import java.util.ArrayList;
import java.util.Iterator;
import p660v2.C77130d;
import p660v2.C77131e;
import p660v2.C77132f;

/* compiled from: ChainRun.java */
/* renamed from: w2.c */
/* loaded from: classes.dex */
public class C78683c extends AbstractC78696p {

    /* renamed from: k */
    public ArrayList<AbstractC78696p> f322622k;

    /* renamed from: l */
    public int f322623l;

    public C78683c(C77131e c77131e, int i14) {
        super(c77131e);
        this.f322622k = new ArrayList<>();
        this.f322691f = i14;
        m247047q();
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0160  */
    @Override // p690w2.AbstractC78696p, p690w2.InterfaceC78684d
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo247041a(p690w2.InterfaceC78684d r27) {
        /*
            Method dump skipped, instructions count: 1054
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p690w2.C78683c.mo247041a(w2.d):void");
    }

    @Override // p690w2.AbstractC78696p
    /* renamed from: d */
    public void mo247042d() {
        Iterator<AbstractC78696p> it = this.f322622k.iterator();
        while (it.hasNext()) {
            it.next().mo247042d();
        }
        int size = this.f322622k.size();
        if (size < 1) {
            return;
        }
        C77131e c77131e = this.f322622k.get(0).f322687b;
        C77131e c77131e2 = this.f322622k.get(size - 1).f322687b;
        if (this.f322691f == 0) {
            C77130d c77130d = c77131e.f313309O;
            C77130d c77130d2 = c77131e2.f313311Q;
            C78686f c78686fM247103i = m247103i(c77130d, 0);
            int iM241927f = c77130d.m241927f();
            C77131e c77131eM247048r = m247048r();
            if (c77131eM247048r != null) {
                iM241927f = c77131eM247048r.f313309O.m241927f();
            }
            if (c78686fM247103i != null) {
                m247099b(this.f322693h, c78686fM247103i, iM241927f);
            }
            C78686f c78686fM247103i2 = m247103i(c77130d2, 0);
            int iM241927f2 = c77130d2.m241927f();
            C77131e c77131eM247049s = m247049s();
            if (c77131eM247049s != null) {
                iM241927f2 = c77131eM247049s.f313311Q.m241927f();
            }
            if (c78686fM247103i2 != null) {
                m247099b(this.f322694i, c78686fM247103i2, -iM241927f2);
            }
        } else {
            C77130d c77130d3 = c77131e.f313310P;
            C77130d c77130d4 = c77131e2.f313312R;
            C78686f c78686fM247103i3 = m247103i(c77130d3, 1);
            int iM241927f3 = c77130d3.m241927f();
            C77131e c77131eM247048r2 = m247048r();
            if (c77131eM247048r2 != null) {
                iM241927f3 = c77131eM247048r2.f313310P.m241927f();
            }
            if (c78686fM247103i3 != null) {
                m247099b(this.f322693h, c78686fM247103i3, iM241927f3);
            }
            C78686f c78686fM247103i4 = m247103i(c77130d4, 1);
            int iM241927f4 = c77130d4.m241927f();
            C77131e c77131eM247049s2 = m247049s();
            if (c77131eM247049s2 != null) {
                iM241927f4 = c77131eM247049s2.f313312R.m241927f();
            }
            if (c78686fM247103i4 != null) {
                m247099b(this.f322694i, c78686fM247103i4, -iM241927f4);
            }
        }
        this.f322693h.f322633a = this;
        this.f322694i.f322633a = this;
    }

    @Override // p690w2.AbstractC78696p
    /* renamed from: e */
    public void mo247043e() {
        for (int i14 = 0; i14 < this.f322622k.size(); i14++) {
            this.f322622k.get(i14).mo247043e();
        }
    }

    @Override // p690w2.AbstractC78696p
    /* renamed from: f */
    public void mo247044f() {
        this.f322688c = null;
        Iterator<AbstractC78696p> it = this.f322622k.iterator();
        while (it.hasNext()) {
            it.next().mo247044f();
        }
    }

    @Override // p690w2.AbstractC78696p
    /* renamed from: j */
    public long mo247045j() {
        int size = this.f322622k.size();
        long jMo247045j = 0;
        for (int i14 = 0; i14 < size; i14++) {
            jMo247045j = jMo247045j + r4.f322693h.f322638f + this.f322622k.get(i14).mo247045j() + r4.f322694i.f322638f;
        }
        return jMo247045j;
    }

    @Override // p690w2.AbstractC78696p
    /* renamed from: m */
    public boolean mo247046m() {
        int size = this.f322622k.size();
        for (int i14 = 0; i14 < size; i14++) {
            if (!this.f322622k.get(i14).mo247046m()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: q */
    public final void m247047q() {
        C77131e c77131e;
        C77131e c77131e2 = this.f322687b;
        C77131e c77131eM241967M = c77131e2.m241967M(this.f322691f);
        while (true) {
            C77131e c77131e3 = c77131eM241967M;
            c77131e = c77131e2;
            c77131e2 = c77131e3;
            if (c77131e2 == null) {
                break;
            } else {
                c77131eM241967M = c77131e2.m241967M(this.f322691f);
            }
        }
        this.f322687b = c77131e;
        this.f322622k.add(c77131e.m241971O(this.f322691f));
        C77131e c77131eM241963K = c77131e.m241963K(this.f322691f);
        while (c77131eM241963K != null) {
            this.f322622k.add(c77131eM241963K.m241971O(this.f322691f));
            c77131eM241963K = c77131eM241963K.m241963K(this.f322691f);
        }
        Iterator<AbstractC78696p> it = this.f322622k.iterator();
        while (it.hasNext()) {
            AbstractC78696p next = it.next();
            int i14 = this.f322691f;
            if (i14 == 0) {
                next.f322687b.f313325c = this;
            } else if (i14 == 1) {
                next.f322687b.f313327d = this;
            }
        }
        if (this.f322691f == 0 && ((C77132f) this.f322687b.m241965L()).m242078S1() && this.f322622k.size() > 1) {
            ArrayList<AbstractC78696p> arrayList = this.f322622k;
            this.f322687b = arrayList.get(arrayList.size() - 1).f322687b;
        }
        this.f322623l = this.f322691f == 0 ? this.f322687b.m242057z() : this.f322687b.m241983U();
    }

    /* renamed from: r */
    public final C77131e m247048r() {
        for (int i14 = 0; i14 < this.f322622k.size(); i14++) {
            AbstractC78696p abstractC78696p = this.f322622k.get(i14);
            if (abstractC78696p.f322687b.m241989X() != 8) {
                return abstractC78696p.f322687b;
            }
        }
        return null;
    }

    /* renamed from: s */
    public final C77131e m247049s() {
        for (int size = this.f322622k.size() - 1; size >= 0; size--) {
            AbstractC78696p abstractC78696p = this.f322622k.get(size);
            if (abstractC78696p.f322687b.m241989X() != 8) {
                return abstractC78696p.f322687b;
            }
        }
        return null;
    }

    public String toString() {
        StringBuilder sb4 = new StringBuilder("ChainRun ");
        sb4.append(this.f322691f == 0 ? "horizontal : " : "vertical : ");
        Iterator<AbstractC78696p> it = this.f322622k.iterator();
        while (it.hasNext()) {
            AbstractC78696p next = it.next();
            sb4.append("<");
            sb4.append(next);
            sb4.append("> ");
        }
        return sb4.toString();
    }
}
