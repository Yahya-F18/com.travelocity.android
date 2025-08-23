package p690w2;

import java.util.ArrayList;
import p660v2.C77132f;

/* compiled from: RunGroup.java */
/* renamed from: w2.m */
/* loaded from: classes.dex */
public class C78693m {

    /* renamed from: h */
    public static int f322660h;

    /* renamed from: c */
    public AbstractC78696p f322663c;

    /* renamed from: d */
    public AbstractC78696p f322664d;

    /* renamed from: f */
    public int f322666f;

    /* renamed from: g */
    public int f322667g;

    /* renamed from: a */
    public int f322661a = 0;

    /* renamed from: b */
    public boolean f322662b = false;

    /* renamed from: e */
    public ArrayList<AbstractC78696p> f322665e = new ArrayList<>();

    public C78693m(AbstractC78696p abstractC78696p, int i14) {
        this.f322663c = null;
        this.f322664d = null;
        int i15 = f322660h;
        this.f322666f = i15;
        f322660h = i15 + 1;
        this.f322663c = abstractC78696p;
        this.f322664d = abstractC78696p;
        this.f322667g = i14;
    }

    /* renamed from: a */
    public void m247084a(AbstractC78696p abstractC78696p) {
        this.f322665e.add(abstractC78696p);
        this.f322664d = abstractC78696p;
    }

    /* renamed from: b */
    public long m247085b(C77132f c77132f, int i14) {
        AbstractC78696p abstractC78696p = this.f322663c;
        if (abstractC78696p instanceof C78683c) {
            if (((C78683c) abstractC78696p).f322691f != i14) {
                return 0L;
            }
        } else if (i14 == 0) {
            if (!(abstractC78696p instanceof C78692l)) {
                return 0L;
            }
        } else if (!(abstractC78696p instanceof C78694n)) {
            return 0L;
        }
        C78686f c78686f = (i14 == 0 ? c77132f.f313329e : c77132f.f313331f).f322693h;
        C78686f c78686f2 = (i14 == 0 ? c77132f.f313329e : c77132f.f313331f).f322694i;
        boolean zContains = abstractC78696p.f322693h.f322644l.contains(c78686f);
        boolean zContains2 = this.f322663c.f322694i.f322644l.contains(c78686f2);
        long jMo247045j = this.f322663c.mo247045j();
        if (!zContains || !zContains2) {
            if (zContains) {
                return Math.max(m247087d(this.f322663c.f322693h, r12.f322638f), this.f322663c.f322693h.f322638f + jMo247045j);
            }
            if (!zContains2) {
                return (r12.f322693h.f322638f + this.f322663c.mo247045j()) - this.f322663c.f322694i.f322638f;
            }
            return Math.max(-m247086c(this.f322663c.f322694i, r12.f322638f), (-this.f322663c.f322694i.f322638f) + jMo247045j);
        }
        long jM247087d = m247087d(this.f322663c.f322693h, 0L);
        long jM247086c = m247086c(this.f322663c.f322694i, 0L);
        long j14 = jM247087d - jMo247045j;
        AbstractC78696p abstractC78696p2 = this.f322663c;
        int i15 = abstractC78696p2.f322694i.f322638f;
        if (j14 >= (-i15)) {
            j14 += i15;
        }
        int i16 = abstractC78696p2.f322693h.f322638f;
        long j15 = ((-jM247086c) - jMo247045j) - i16;
        if (j15 >= i16) {
            j15 -= i16;
        }
        float fM242037q = abstractC78696p2.f322687b.m242037q(i14);
        float f14 = fM242037q > 0.0f ? (long) ((j15 / fM242037q) + (j14 / (1.0f - fM242037q))) : 0L;
        long j16 = ((long) ((f14 * fM242037q) + 0.5f)) + jMo247045j + ((long) ((f14 * (1.0f - fM242037q)) + 0.5f));
        AbstractC78696p abstractC78696p3 = this.f322663c;
        return (abstractC78696p3.f322693h.f322638f + j16) - abstractC78696p3.f322694i.f322638f;
    }

    /* renamed from: c */
    public final long m247086c(C78686f c78686f, long j14) {
        AbstractC78696p abstractC78696p = c78686f.f322636d;
        if (abstractC78696p instanceof C78691k) {
            return j14;
        }
        int size = c78686f.f322643k.size();
        long jMin = j14;
        for (int i14 = 0; i14 < size; i14++) {
            InterfaceC78684d interfaceC78684d = c78686f.f322643k.get(i14);
            if (interfaceC78684d instanceof C78686f) {
                C78686f c78686f2 = (C78686f) interfaceC78684d;
                if (c78686f2.f322636d != abstractC78696p) {
                    jMin = Math.min(jMin, m247086c(c78686f2, c78686f2.f322638f + j14));
                }
            }
        }
        if (c78686f != abstractC78696p.f322694i) {
            return jMin;
        }
        long jMo247045j = j14 - abstractC78696p.mo247045j();
        return Math.min(Math.min(jMin, m247086c(abstractC78696p.f322693h, jMo247045j)), jMo247045j - abstractC78696p.f322693h.f322638f);
    }

    /* renamed from: d */
    public final long m247087d(C78686f c78686f, long j14) {
        AbstractC78696p abstractC78696p = c78686f.f322636d;
        if (abstractC78696p instanceof C78691k) {
            return j14;
        }
        int size = c78686f.f322643k.size();
        long jMax = j14;
        for (int i14 = 0; i14 < size; i14++) {
            InterfaceC78684d interfaceC78684d = c78686f.f322643k.get(i14);
            if (interfaceC78684d instanceof C78686f) {
                C78686f c78686f2 = (C78686f) interfaceC78684d;
                if (c78686f2.f322636d != abstractC78696p) {
                    jMax = Math.max(jMax, m247087d(c78686f2, c78686f2.f322638f + j14));
                }
            }
        }
        if (c78686f != abstractC78696p.f322693h) {
            return jMax;
        }
        long jMo247045j = j14 + abstractC78696p.mo247045j();
        return Math.max(Math.max(jMax, m247087d(abstractC78696p.f322694i, jMo247045j)), jMo247045j - abstractC78696p.f322694i.f322638f);
    }
}
