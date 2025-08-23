package pj3;

import ak3.C1263h;
import ak3.InterfaceC1256b;
import ij3.AbstractC34813b;
import ij3.AbstractC34821j;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.List;
import pj3.AbstractC60363u;
import zj3.C87927n;
import zj3.C87928o;

/* compiled from: AnnotatedClass.java */
/* renamed from: pj3.d */
/* loaded from: classes10.dex */
public final class C60339d extends AbstractC60335b implements InterfaceC60348h0 {

    /* renamed from: r */
    public static final a f239911r;

    /* renamed from: d */
    public final AbstractC34821j f239912d;

    /* renamed from: e */
    public final Class<?> f239913e;

    /* renamed from: f */
    public final C87927n f239914f;

    /* renamed from: g */
    public final List<AbstractC34821j> f239915g;

    /* renamed from: h */
    public final AbstractC34813b f239916h;

    /* renamed from: i */
    public final C87928o f239917i;

    /* renamed from: j */
    public final AbstractC60363u.a f239918j;

    /* renamed from: k */
    public final Class<?> f239919k;

    /* renamed from: l */
    public final boolean f239920l;

    /* renamed from: m */
    public final InterfaceC1256b f239921m;

    /* renamed from: n */
    public a f239922n;

    /* renamed from: o */
    public C60355m f239923o;

    /* renamed from: p */
    public List<C60347h> f239924p;

    /* renamed from: q */
    public transient Boolean f239925q;

    /* compiled from: AnnotatedClass.java */
    /* renamed from: pj3.d$a */
    public static final class a {

        /* renamed from: a */
        public final C60343f f239926a;

        /* renamed from: b */
        public final List<C60343f> f239927b;

        /* renamed from: c */
        public final List<C60353k> f239928c;

        public a(C60343f c60343f, List<C60343f> list, List<C60353k> list2) {
            this.f239926a = c60343f;
            this.f239927b = list;
            this.f239928c = list2;
        }
    }

    static {
        List list = Collections.EMPTY_LIST;
        f239911r = new a(null, list, list);
    }

    public C60339d(AbstractC34821j abstractC34821j, Class<?> cls, List<AbstractC34821j> list, Class<?> cls2, InterfaceC1256b interfaceC1256b, C87927n c87927n, AbstractC34813b abstractC34813b, AbstractC60363u.a aVar, C87928o c87928o, boolean z14) {
        this.f239912d = abstractC34821j;
        this.f239913e = cls;
        this.f239915g = list;
        this.f239919k = cls2;
        this.f239921m = interfaceC1256b;
        this.f239914f = c87927n;
        this.f239916h = abstractC34813b;
        this.f239918j = aVar;
        this.f239917i = c87928o;
        this.f239920l = z14;
    }

    @Override // pj3.InterfaceC60348h0
    /* renamed from: a */
    public AbstractC34821j mo188308a(Type type) {
        return this.f239917i.m276597O(type, this.f239914f);
    }

    @Override // pj3.AbstractC60335b
    /* renamed from: c */
    public <A extends Annotation> A mo188294c(Class<A> cls) {
        return (A) this.f239921m.mo3828a(cls);
    }

    @Override // pj3.AbstractC60335b
    /* renamed from: d */
    public String mo188295d() {
        return this.f239913e.getName();
    }

    @Override // pj3.AbstractC60335b
    /* renamed from: e */
    public Class<?> mo188296e() {
        return this.f239913e;
    }

    @Override // pj3.AbstractC60335b
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return C1263h.m3861H(obj, C60339d.class) && ((C60339d) obj).f239913e == this.f239913e;
    }

    @Override // pj3.AbstractC60335b
    /* renamed from: f */
    public AbstractC34821j mo188297f() {
        return this.f239912d;
    }

    @Override // pj3.AbstractC60335b
    /* renamed from: g */
    public boolean mo188298g(Class<?> cls) {
        return this.f239921m.mo3830c(cls);
    }

    @Override // pj3.AbstractC60335b
    /* renamed from: h */
    public boolean mo188299h(Class<? extends Annotation>[] clsArr) {
        return this.f239921m.mo3829b(clsArr);
    }

    @Override // pj3.AbstractC60335b
    public int hashCode() {
        return this.f239913e.getName().hashCode();
    }

    /* renamed from: i */
    public final a m188309i() {
        C60339d c60339d;
        a aVarM188454p = this.f239922n;
        if (aVarM188454p == null) {
            AbstractC34821j abstractC34821j = this.f239912d;
            if (abstractC34821j == null) {
                aVarM188454p = f239911r;
                c60339d = this;
            } else {
                c60339d = this;
                aVarM188454p = C60345g.m188454p(this.f239916h, this.f239917i, c60339d, abstractC34821j, this.f239919k, this.f239920l);
            }
            c60339d.f239922n = aVarM188454p;
        }
        return aVarM188454p;
    }

    /* renamed from: j */
    public final List<C60347h> m188310j() {
        C60339d c60339d;
        List<C60347h> listM188471m = this.f239924p;
        if (listM188471m == null) {
            AbstractC34821j abstractC34821j = this.f239912d;
            if (abstractC34821j == null) {
                listM188471m = Collections.EMPTY_LIST;
                c60339d = this;
            } else {
                c60339d = this;
                listM188471m = C60349i.m188471m(this.f239916h, c60339d, this.f239918j, this.f239917i, abstractC34821j, this.f239920l);
            }
            c60339d.f239924p = listM188471m;
        }
        return listM188471m;
    }

    /* renamed from: l */
    public final C60355m m188311l() {
        C60339d c60339d;
        C60355m c60355mM188516m = this.f239923o;
        if (c60355mM188516m == null) {
            AbstractC34821j abstractC34821j = this.f239912d;
            if (abstractC34821j == null) {
                c60355mM188516m = new C60355m();
                c60339d = this;
            } else {
                c60339d = this;
                c60355mM188516m = C60354l.m188516m(this.f239916h, c60339d, this.f239918j, this.f239917i, abstractC34821j, this.f239915g, this.f239919k, this.f239920l);
            }
            c60339d.f239923o = c60355mM188516m;
        }
        return c60355mM188516m;
    }

    /* renamed from: m */
    public Iterable<C60347h> m188312m() {
        return m188310j();
    }

    /* renamed from: n */
    public C60353k m188313n(String str, Class<?>[] clsArr) {
        return m188311l().m188521b(str, clsArr);
    }

    /* renamed from: o */
    public Class<?> m188314o() {
        return this.f239913e;
    }

    /* renamed from: p */
    public InterfaceC1256b m188315p() {
        return this.f239921m;
    }

    /* renamed from: q */
    public List<C60343f> m188316q() {
        return m188309i().f239927b;
    }

    /* renamed from: r */
    public C60343f m188317r() {
        return m188309i().f239926a;
    }

    /* renamed from: s */
    public List<C60353k> m188318s() {
        return m188309i().f239928c;
    }

    /* renamed from: t */
    public boolean m188319t() {
        return this.f239921m.size() > 0;
    }

    @Override // pj3.AbstractC60335b
    public String toString() {
        return "[AnnotedClass " + this.f239913e.getName() + "]";
    }

    /* renamed from: u */
    public boolean m188320u() {
        Boolean boolValueOf = this.f239925q;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(C1263h.m3870Q(this.f239913e));
            this.f239925q = boolValueOf;
        }
        return boolValueOf.booleanValue();
    }

    /* renamed from: v */
    public Iterable<C60353k> m188321v() {
        return m188311l();
    }

    public C60339d(Class<?> cls) {
        this.f239912d = null;
        this.f239913e = cls;
        this.f239915g = Collections.EMPTY_LIST;
        this.f239919k = null;
        this.f239921m = AbstractC60358p.m188528d();
        this.f239914f = C87927n.m276570i();
        this.f239916h = null;
        this.f239918j = null;
        this.f239917i = null;
        this.f239920l = false;
    }
}
