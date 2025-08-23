package pj3;

import ak3.C1263h;
import ak3.InterfaceC1256b;
import ij3.AbstractC34813b;
import ij3.AbstractC34821j;
import java.lang.annotation.Annotation;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kj3.AbstractC40607m;
import pj3.AbstractC60363u;
import zj3.C87927n;

/* compiled from: AnnotatedClassResolver.java */
/* renamed from: pj3.e */
/* loaded from: classes10.dex */
public class C60341e {

    /* renamed from: i */
    public static final InterfaceC1256b f239951i = AbstractC60358p.m188528d();

    /* renamed from: j */
    public static final Class<?> f239952j = Object.class;

    /* renamed from: k */
    public static final Class<?> f239953k = Enum.class;

    /* renamed from: l */
    public static final Class<?> f239954l = List.class;

    /* renamed from: m */
    public static final Class<?> f239955m = Map.class;

    /* renamed from: a */
    public final AbstractC40607m<?> f239956a;

    /* renamed from: b */
    public final AbstractC34813b f239957b;

    /* renamed from: c */
    public final AbstractC60363u.a f239958c;

    /* renamed from: d */
    public final C87927n f239959d;

    /* renamed from: e */
    public final AbstractC34821j f239960e;

    /* renamed from: f */
    public final Class<?> f239961f;

    /* renamed from: g */
    public final Class<?> f239962g;

    /* renamed from: h */
    public final boolean f239963h;

    public C60341e(AbstractC40607m<?> abstractC40607m, AbstractC34821j abstractC34821j, AbstractC60363u.a aVar) {
        this.f239956a = abstractC40607m;
        this.f239960e = abstractC34821j;
        Class<?> clsM104054r = abstractC34821j.m104054r();
        this.f239961f = clsM104054r;
        this.f239958c = aVar;
        this.f239959d = abstractC34821j.mo104047h();
        AbstractC34813b abstractC34813bM121997g = abstractC40607m.m121988E() ? abstractC40607m.m121997g() : null;
        this.f239957b = abstractC34813bM121997g;
        this.f239962g = aVar != null ? aVar.mo122030a(clsM104054r) : null;
        this.f239963h = (abstractC34813bM121997g == null || (C1263h.m3866M(clsM104054r) && abstractC34821j.mo104022E())) ? false : true;
    }

    /* renamed from: d */
    public static void m188360d(AbstractC34821j abstractC34821j, List<AbstractC34821j> list, boolean z14) {
        Class<?> clsM104054r = abstractC34821j.m104054r();
        if (z14) {
            if (m188362f(list, clsM104054r)) {
                return;
            }
            list.add(abstractC34821j);
            if (clsM104054r == f239954l || clsM104054r == f239955m) {
                return;
            }
        }
        Iterator<AbstractC34821j> it = abstractC34821j.mo104052p().iterator();
        while (it.hasNext()) {
            m188360d(it.next(), list, true);
        }
    }

    /* renamed from: e */
    public static void m188361e(AbstractC34821j abstractC34821j, List<AbstractC34821j> list, boolean z14) {
        Class<?> clsM104054r = abstractC34821j.m104054r();
        if (clsM104054r == f239952j || clsM104054r == f239953k) {
            return;
        }
        if (z14) {
            if (m188362f(list, clsM104054r)) {
                return;
            } else {
                list.add(abstractC34821j);
            }
        }
        Iterator<AbstractC34821j> it = abstractC34821j.mo104052p().iterator();
        while (it.hasNext()) {
            m188360d(it.next(), list, true);
        }
        AbstractC34821j abstractC34821jMo104056t = abstractC34821j.mo104056t();
        if (abstractC34821jMo104056t != null) {
            m188361e(abstractC34821jMo104056t, list, true);
        }
    }

    /* renamed from: f */
    public static boolean m188362f(List<AbstractC34821j> list, Class<?> cls) {
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            if (list.get(i14).m104054r() == cls) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    public static C60339d m188363g(AbstractC40607m<?> abstractC40607m, Class<?> cls) {
        return new C60339d(cls);
    }

    /* renamed from: h */
    public static C60339d m188364h(Class<?> cls) {
        return new C60339d(cls);
    }

    /* renamed from: i */
    public static C60339d m188365i(AbstractC40607m<?> abstractC40607m, AbstractC34821j abstractC34821j, AbstractC60363u.a aVar) {
        return (abstractC34821j.mo104019B() && m188368o(abstractC40607m, abstractC34821j.m104054r())) ? m188363g(abstractC40607m, abstractC34821j.m104054r()) : new C60341e(abstractC40607m, abstractC34821j, aVar).m188373k();
    }

    /* renamed from: m */
    public static C60339d m188366m(AbstractC40607m<?> abstractC40607m, Class<?> cls) {
        return m188367n(abstractC40607m, cls, abstractC40607m);
    }

    /* renamed from: n */
    public static C60339d m188367n(AbstractC40607m<?> abstractC40607m, Class<?> cls, AbstractC60363u.a aVar) {
        return (cls.isArray() && m188368o(abstractC40607m, cls)) ? m188363g(abstractC40607m, cls) : new C60341e(abstractC40607m, cls, aVar).m188374l();
    }

    /* renamed from: o */
    public static boolean m188368o(AbstractC40607m<?> abstractC40607m, Class<?> cls) {
        return abstractC40607m == null || abstractC40607m.mo122030a(cls) == null;
    }

    /* renamed from: a */
    public final AbstractC60358p m188369a(AbstractC60358p abstractC60358p, Annotation[] annotationArr) {
        if (annotationArr != null) {
            for (Annotation annotation : annotationArr) {
                if (!abstractC60358p.mo188533f(annotation)) {
                    abstractC60358p = abstractC60358p.mo188530a(annotation);
                    if (this.f239957b.mo103845r0(annotation)) {
                        abstractC60358p = m188371c(abstractC60358p, annotation);
                    }
                }
            }
        }
        return abstractC60358p;
    }

    /* renamed from: b */
    public final AbstractC60358p m188370b(AbstractC60358p abstractC60358p, Class<?> cls, Class<?> cls2) {
        if (cls2 != null) {
            abstractC60358p = m188369a(abstractC60358p, C1263h.m3910p(cls2));
            Iterator<Class<?>> it = C1263h.m3918x(cls2, cls, false).iterator();
            while (it.hasNext()) {
                abstractC60358p = m188369a(abstractC60358p, C1263h.m3910p(it.next()));
            }
        }
        return abstractC60358p;
    }

    /* renamed from: c */
    public final AbstractC60358p m188371c(AbstractC60358p abstractC60358p, Annotation annotation) {
        for (Annotation annotation2 : C1263h.m3910p(annotation.annotationType())) {
            if (!(annotation2 instanceof Target) && !(annotation2 instanceof Retention) && !abstractC60358p.mo188533f(annotation2)) {
                abstractC60358p = abstractC60358p.mo188530a(annotation2);
                if (this.f239957b.mo103845r0(annotation2)) {
                    abstractC60358p = m188371c(abstractC60358p, annotation2);
                }
            }
        }
        return abstractC60358p;
    }

    /* renamed from: j */
    public final InterfaceC1256b m188372j(List<AbstractC34821j> list) {
        if (this.f239957b == null) {
            return f239951i;
        }
        AbstractC60363u.a aVar = this.f239958c;
        boolean z14 = aVar != null && (!(aVar instanceof C60346g0) || ((C60346g0) aVar).m188466c());
        if (!z14 && !this.f239963h) {
            return f239951i;
        }
        AbstractC60358p abstractC60358pM188529e = AbstractC60358p.m188529e();
        Class<?> cls = this.f239962g;
        if (cls != null) {
            abstractC60358pM188529e = m188370b(abstractC60358pM188529e, this.f239961f, cls);
        }
        if (this.f239963h) {
            abstractC60358pM188529e = m188369a(abstractC60358pM188529e, C1263h.m3910p(this.f239961f));
        }
        for (AbstractC34821j abstractC34821j : list) {
            if (z14) {
                Class<?> clsM104054r = abstractC34821j.m104054r();
                abstractC60358pM188529e = m188370b(abstractC60358pM188529e, clsM104054r, this.f239958c.mo122030a(clsM104054r));
            }
            if (this.f239963h) {
                abstractC60358pM188529e = m188369a(abstractC60358pM188529e, C1263h.m3910p(abstractC34821j.m104054r()));
            }
        }
        if (z14) {
            abstractC60358pM188529e = m188370b(abstractC60358pM188529e, Object.class, this.f239958c.mo122030a(Object.class));
        }
        return abstractC60358pM188529e.mo188532c();
    }

    /* renamed from: k */
    public C60339d m188373k() {
        ArrayList arrayList = new ArrayList(8);
        if (!this.f239960e.m104062z(Object.class)) {
            if (this.f239960e.m104026I()) {
                m188360d(this.f239960e, arrayList, false);
            } else {
                m188361e(this.f239960e, arrayList, false);
            }
        }
        return new C60339d(this.f239960e, this.f239961f, arrayList, this.f239962g, m188372j(arrayList), this.f239959d, this.f239957b, this.f239958c, this.f239956a.m121984A(), this.f239963h);
    }

    /* renamed from: l */
    public C60339d m188374l() {
        List<AbstractC34821j> list = Collections.EMPTY_LIST;
        return new C60339d(null, this.f239961f, list, this.f239962g, m188372j(list), this.f239959d, this.f239957b, this.f239958c, this.f239956a.m121984A(), this.f239963h);
    }

    public C60341e(AbstractC40607m<?> abstractC40607m, Class<?> cls, AbstractC60363u.a aVar) {
        this.f239956a = abstractC40607m;
        this.f239960e = null;
        this.f239961f = cls;
        this.f239958c = aVar;
        this.f239959d = C87927n.m276570i();
        if (abstractC40607m == null) {
            this.f239957b = null;
            this.f239962g = null;
        } else {
            this.f239957b = abstractC40607m.m121988E() ? abstractC40607m.m121997g() : null;
            this.f239962g = aVar != null ? aVar.mo122030a(cls) : null;
        }
        this.f239963h = this.f239957b != null;
    }
}
