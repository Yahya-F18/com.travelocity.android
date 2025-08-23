package pj3;

import ak3.C1263h;
import ij3.AbstractC34821j;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Type;

/* compiled from: AnnotatedConstructor.java */
/* renamed from: pj3.f */
/* loaded from: classes10.dex */
public final class C60343f extends AbstractC60357o {
    private static final long serialVersionUID = 1;

    /* renamed from: g */
    public final Constructor<?> f239964g;

    /* renamed from: h */
    public a f239965h;

    /* compiled from: AnnotatedConstructor.java */
    /* renamed from: pj3.f$a */
    public static final class a implements Serializable {
        private static final long serialVersionUID = 1;

        /* renamed from: d */
        public Class<?> f239966d;

        /* renamed from: e */
        public Class<?>[] f239967e;

        public a(Constructor<?> constructor) {
            this.f239966d = constructor.getDeclaringClass();
            this.f239967e = constructor.getParameterTypes();
        }
    }

    public C60343f(InterfaceC60348h0 interfaceC60348h0, Constructor<?> constructor, C60359q c60359q, C60359q[] c60359qArr) {
        super(interfaceC60348h0, c60359q, c60359qArr);
        if (constructor == null) {
            throw new IllegalArgumentException("Null constructor not allowed");
        }
        this.f239964g = constructor;
    }

    @Override // pj3.AbstractC60335b
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public Constructor<?> mo188293b() {
        return this.f239964g;
    }

    @Override // pj3.AbstractC60351j
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public C60343f mo188381q(C60359q c60359q) {
        return new C60343f(this.f240013d, this.f239964g, c60359q, this.f240037f);
    }

    @Override // pj3.AbstractC60335b
    /* renamed from: d */
    public String mo188295d() {
        return this.f239964g.getName();
    }

    @Override // pj3.AbstractC60335b
    /* renamed from: e */
    public Class<?> mo188296e() {
        return this.f239964g.getDeclaringClass();
    }

    @Override // pj3.AbstractC60335b
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!C1263h.m3861H(obj, C60343f.class)) {
            return false;
        }
        Constructor<?> constructor = ((C60343f) obj).f239964g;
        return constructor == null ? this.f239964g == null : constructor.equals(this.f239964g);
    }

    @Override // pj3.AbstractC60335b
    /* renamed from: f */
    public AbstractC34821j mo188297f() {
        return this.f240013d.mo188308a(mo188296e());
    }

    @Override // pj3.AbstractC60335b
    public int hashCode() {
        return this.f239964g.getName().hashCode();
    }

    @Override // pj3.AbstractC60351j
    /* renamed from: l */
    public Class<?> mo188377l() {
        return this.f239964g.getDeclaringClass();
    }

    @Override // pj3.AbstractC60351j
    /* renamed from: n */
    public Member mo188378n() {
        return this.f239964g;
    }

    @Override // pj3.AbstractC60351j
    /* renamed from: o */
    public Object mo188379o(Object obj) throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Cannot call getValue() on constructor of " + mo188377l().getName());
    }

    @Override // pj3.AbstractC60351j
    /* renamed from: p */
    public void mo188380p(Object obj, Object obj2) throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Cannot call setValue() on constructor of " + mo188377l().getName());
    }

    @Override // pj3.AbstractC60357o
    /* renamed from: r */
    public final Object mo188382r() throws Exception {
        return this.f239964g.newInstance(null);
    }

    public Object readResolve() throws NoSuchMethodException, SecurityException {
        a aVar = this.f239965h;
        Class<?> cls = aVar.f239966d;
        try {
            Constructor<?> declaredConstructor = cls.getDeclaredConstructor(aVar.f239967e);
            if (!declaredConstructor.isAccessible()) {
                C1263h.m3892g(declaredConstructor, false);
            }
            return new C60343f(null, declaredConstructor, null, null);
        } catch (Exception unused) {
            throw new IllegalArgumentException("Could not find constructor with " + this.f239965h.f239967e.length + " args from Class '" + cls.getName());
        }
    }

    @Override // pj3.AbstractC60357o
    /* renamed from: s */
    public final Object mo188383s(Object[] objArr) throws Exception {
        return this.f239964g.newInstance(objArr);
    }

    @Override // pj3.AbstractC60357o
    /* renamed from: t */
    public final Object mo188384t(Object obj) throws Exception {
        return this.f239964g.newInstance(obj);
    }

    @Override // pj3.AbstractC60335b
    public String toString() {
        int parameterCount = this.f239964g.getParameterCount();
        return String.format("[constructor for %s (%d arg%s), annotations: %s", C1263h.m3877X(this.f239964g.getDeclaringClass()), Integer.valueOf(parameterCount), parameterCount == 1 ? "" : "s", this.f240014e);
    }

    @Override // pj3.AbstractC60357o
    /* renamed from: w */
    public int mo188385w() {
        return this.f239964g.getParameterTypes().length;
    }

    public Object writeReplace() {
        return new C60343f(new a(this.f239964g));
    }

    @Override // pj3.AbstractC60357o
    /* renamed from: x */
    public AbstractC34821j mo188386x(int i14) {
        Type[] genericParameterTypes = this.f239964g.getGenericParameterTypes();
        if (i14 >= genericParameterTypes.length) {
            return null;
        }
        return this.f240013d.mo188308a(genericParameterTypes[i14]);
    }

    @Override // pj3.AbstractC60357o
    /* renamed from: y */
    public Class<?> mo188387y(int i14) {
        Class<?>[] parameterTypes = this.f239964g.getParameterTypes();
        if (i14 >= parameterTypes.length) {
            return null;
        }
        return parameterTypes[i14];
    }

    public C60343f(a aVar) {
        super(null, null, null);
        this.f239964g = null;
        this.f239965h = aVar;
    }
}
