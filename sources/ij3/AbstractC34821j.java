package ij3;

import ak3.C1263h;
import com.fasterxml.jackson.core.type.AbstractC18754a;
import java.io.Serializable;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.List;
import zj3.C87927n;
import zj3.C87928o;

/* compiled from: JavaType.java */
/* renamed from: ij3.j */
/* loaded from: classes10.dex */
public abstract class AbstractC34821j extends AbstractC18754a implements Serializable, Type {
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public final Class<?> f132415d;

    /* renamed from: e */
    public final int f132416e;

    /* renamed from: f */
    public final Object f132417f;

    /* renamed from: g */
    public final Object f132418g;

    /* renamed from: h */
    public final boolean f132419h;

    public AbstractC34821j(Class<?> cls, int i14, Object obj, Object obj2, boolean z14) {
        this.f132415d = cls;
        this.f132416e = cls.getName().hashCode() + i14;
        this.f132417f = obj;
        this.f132418g = obj2;
        this.f132419h = z14;
    }

    /* renamed from: A */
    public boolean mo104018A() {
        return Modifier.isAbstract(this.f132415d.getModifiers());
    }

    /* renamed from: B */
    public boolean mo104019B() {
        return false;
    }

    /* renamed from: C */
    public boolean mo104020C() {
        return false;
    }

    /* renamed from: D */
    public boolean mo104021D() {
        if ((this.f132415d.getModifiers() & 1536) == 0) {
            return true;
        }
        return this.f132415d.isPrimitive();
    }

    /* renamed from: E */
    public abstract boolean mo104022E();

    /* renamed from: F */
    public final boolean m104023F() {
        return C1263h.m3865L(this.f132415d) && this.f132415d != Enum.class;
    }

    /* renamed from: G */
    public final boolean m104024G() {
        return C1263h.m3865L(this.f132415d);
    }

    /* renamed from: H */
    public final boolean m104025H() {
        return Modifier.isFinal(this.f132415d.getModifiers());
    }

    /* renamed from: I */
    public final boolean m104026I() {
        return this.f132415d.isInterface();
    }

    /* renamed from: J */
    public final boolean m104027J() {
        return this.f132415d == Object.class;
    }

    /* renamed from: K */
    public boolean mo104028K() {
        return false;
    }

    /* renamed from: L */
    public final boolean m104029L() {
        return this.f132415d.isPrimitive();
    }

    /* renamed from: M */
    public final boolean m104030M() {
        return C1263h.m3873T(this.f132415d);
    }

    /* renamed from: N */
    public boolean m104031N() {
        return Throwable.class.isAssignableFrom(this.f132415d);
    }

    /* renamed from: O */
    public final boolean m104032O(Class<?> cls) {
        Class<?> cls2 = this.f132415d;
        return cls2 == cls || cls.isAssignableFrom(cls2);
    }

    /* renamed from: P */
    public final boolean m104033P(Class<?> cls) {
        Class<?> cls2 = this.f132415d;
        return cls2 == cls || cls2.isAssignableFrom(cls);
    }

    /* renamed from: Q */
    public abstract AbstractC34821j mo104034Q(Class<?> cls, C87927n c87927n, AbstractC34821j abstractC34821j, AbstractC34821j[] abstractC34821jArr);

    /* renamed from: R */
    public final boolean m104035R() {
        return this.f132419h;
    }

    /* renamed from: S */
    public abstract AbstractC34821j mo104036S(AbstractC34821j abstractC34821j);

    /* renamed from: T */
    public abstract AbstractC34821j mo104037T(Object obj);

    /* renamed from: U */
    public abstract AbstractC34821j mo104038U(Object obj);

    /* renamed from: V */
    public AbstractC34821j mo104039V(AbstractC34821j abstractC34821j) {
        Object objM104057u = abstractC34821j.m104057u();
        AbstractC34821j abstractC34821jMo104041X = objM104057u != this.f132418g ? mo104041X(objM104057u) : this;
        Object objM104058v = abstractC34821j.m104058v();
        return objM104058v != this.f132417f ? abstractC34821jMo104041X.mo104042Y(objM104058v) : abstractC34821jMo104041X;
    }

    /* renamed from: W */
    public abstract AbstractC34821j mo104040W();

    /* renamed from: X */
    public abstract AbstractC34821j mo104041X(Object obj);

    /* renamed from: Y */
    public abstract AbstractC34821j mo104042Y(Object obj);

    /* renamed from: d */
    public abstract AbstractC34821j mo104043d(int i14);

    /* renamed from: e */
    public abstract int mo104044e();

    public abstract boolean equals(Object obj);

    /* renamed from: f */
    public AbstractC34821j m104045f(int i14) {
        AbstractC34821j abstractC34821jMo104043d = mo104043d(i14);
        return abstractC34821jMo104043d == null ? C87928o.m276583Q() : abstractC34821jMo104043d;
    }

    /* renamed from: g */
    public abstract AbstractC34821j mo104046g(Class<?> cls);

    /* renamed from: h */
    public abstract C87927n mo104047h();

    public final int hashCode() {
        return this.f132416e;
    }

    /* renamed from: i */
    public AbstractC34821j mo104048i() {
        return null;
    }

    /* renamed from: m */
    public abstract StringBuilder mo104049m(StringBuilder sb4);

    /* renamed from: n */
    public String m104050n() {
        StringBuilder sb4 = new StringBuilder(40);
        mo104051o(sb4);
        return sb4.toString();
    }

    /* renamed from: o */
    public abstract StringBuilder mo104051o(StringBuilder sb4);

    /* renamed from: p */
    public abstract List<AbstractC34821j> mo104052p();

    /* renamed from: q */
    public AbstractC34821j mo104053q() {
        return null;
    }

    /* renamed from: r */
    public final Class<?> m104054r() {
        return this.f132415d;
    }

    @Override // com.fasterxml.jackson.core.type.AbstractC18754a
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public AbstractC34821j mo49468a() {
        return null;
    }

    /* renamed from: t */
    public abstract AbstractC34821j mo104056t();

    public abstract String toString();

    /* renamed from: u */
    public <T> T m104057u() {
        return (T) this.f132418g;
    }

    /* renamed from: v */
    public <T> T m104058v() {
        return (T) this.f132417f;
    }

    /* renamed from: w */
    public boolean mo104059w() {
        return true;
    }

    /* renamed from: x */
    public boolean mo104060x() {
        return mo104044e() > 0;
    }

    /* renamed from: y */
    public boolean mo104061y() {
        return (this.f132418g == null && this.f132417f == null) ? false : true;
    }

    /* renamed from: z */
    public final boolean m104062z(Class<?> cls) {
        return this.f132415d == cls;
    }
}
