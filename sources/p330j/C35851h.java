package p330j;

import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;
import p423m3.C46063m1;
import p423m3.C46071o1;
import p423m3.InterfaceC46067n1;

/* compiled from: ViewPropertyAnimatorCompatSet.java */
/* renamed from: j.h */
/* loaded from: classes.dex */
public class C35851h {

    /* renamed from: c */
    public Interpolator f137261c;

    /* renamed from: d */
    public InterfaceC46067n1 f137262d;

    /* renamed from: e */
    public boolean f137263e;

    /* renamed from: b */
    public long f137260b = -1;

    /* renamed from: f */
    public final C46071o1 f137264f = new a();

    /* renamed from: a */
    public final ArrayList<C46063m1> f137259a = new ArrayList<>();

    /* compiled from: ViewPropertyAnimatorCompatSet.java */
    /* renamed from: j.h$a */
    public class a extends C46071o1 {

        /* renamed from: a */
        public boolean f137265a = false;

        /* renamed from: b */
        public int f137266b = 0;

        public a() {
        }

        @Override // p423m3.InterfaceC46067n1
        /* renamed from: b */
        public void mo4978b(View view) {
            int i14 = this.f137266b + 1;
            this.f137266b = i14;
            if (i14 == C35851h.this.f137259a.size()) {
                InterfaceC46067n1 interfaceC46067n1 = C35851h.this.f137262d;
                if (interfaceC46067n1 != null) {
                    interfaceC46067n1.mo4978b(null);
                }
                m107207d();
            }
        }

        @Override // p423m3.C46071o1, p423m3.InterfaceC46067n1
        /* renamed from: c */
        public void mo4979c(View view) {
            if (this.f137265a) {
                return;
            }
            this.f137265a = true;
            InterfaceC46067n1 interfaceC46067n1 = C35851h.this.f137262d;
            if (interfaceC46067n1 != null) {
                interfaceC46067n1.mo4979c(null);
            }
        }

        /* renamed from: d */
        public void m107207d() {
            this.f137266b = 0;
            this.f137265a = false;
            C35851h.this.m107200b();
        }
    }

    /* renamed from: a */
    public void m107199a() {
        if (this.f137263e) {
            Iterator<C46063m1> it = this.f137259a.iterator();
            while (it.hasNext()) {
                it.next().m145332c();
            }
            this.f137263e = false;
        }
    }

    /* renamed from: b */
    public void m107200b() {
        this.f137263e = false;
    }

    /* renamed from: c */
    public C35851h m107201c(C46063m1 c46063m1) {
        if (!this.f137263e) {
            this.f137259a.add(c46063m1);
        }
        return this;
    }

    /* renamed from: d */
    public C35851h m107202d(C46063m1 c46063m1, C46063m1 c46063m12) {
        this.f137259a.add(c46063m1);
        c46063m12.m145338i(c46063m1.m145333d());
        this.f137259a.add(c46063m12);
        return this;
    }

    /* renamed from: e */
    public C35851h m107203e(long j14) {
        if (!this.f137263e) {
            this.f137260b = j14;
        }
        return this;
    }

    /* renamed from: f */
    public C35851h m107204f(Interpolator interpolator) {
        if (!this.f137263e) {
            this.f137261c = interpolator;
        }
        return this;
    }

    /* renamed from: g */
    public C35851h m107205g(InterfaceC46067n1 interfaceC46067n1) {
        if (!this.f137263e) {
            this.f137262d = interfaceC46067n1;
        }
        return this;
    }

    /* renamed from: h */
    public void m107206h() {
        if (this.f137263e) {
            return;
        }
        Iterator<C46063m1> it = this.f137259a.iterator();
        while (it.hasNext()) {
            C46063m1 next = it.next();
            long j14 = this.f137260b;
            if (j14 >= 0) {
                next.m145334e(j14);
            }
            Interpolator interpolator = this.f137261c;
            if (interpolator != null) {
                next.m145335f(interpolator);
            }
            if (this.f137262d != null) {
                next.m145336g(this.f137264f);
            }
            next.m145340k();
        }
        this.f137263e = true;
    }
}
