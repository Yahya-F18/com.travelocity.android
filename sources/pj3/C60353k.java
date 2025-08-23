package pj3;

import ak3.C1263h;
import ij3.AbstractC34821j;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* compiled from: AnnotatedMethod.java */
/* renamed from: pj3.k */
/* loaded from: classes10.dex */
public final class C60353k extends AbstractC60357o implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: g */
    public final transient Method f240022g;

    /* renamed from: h */
    public Class<?>[] f240023h;

    /* renamed from: i */
    public a f240024i;

    /* compiled from: AnnotatedMethod.java */
    /* renamed from: pj3.k$a */
    public static final class a implements Serializable {
        private static final long serialVersionUID = 1;

        /* renamed from: d */
        public Class<?> f240025d;

        /* renamed from: e */
        public String f240026e;

        /* renamed from: f */
        public Class<?>[] f240027f;

        public a(Method method) {
            this.f240025d = method.getDeclaringClass();
            this.f240026e = method.getName();
            this.f240027f = method.getParameterTypes();
        }
    }

    public C60353k(InterfaceC60348h0 interfaceC60348h0, Method method, C60359q c60359q, C60359q[] c60359qArr) {
        super(interfaceC60348h0, c60359q, c60359qArr);
        if (method == null) {
            throw new IllegalArgumentException("Cannot construct AnnotatedMethod with null Method");
        }
        this.f240022g = method;
    }

    /* renamed from: A */
    public final Object m188509A(Object obj, Object... objArr) throws Exception {
        return this.f240022g.invoke(obj, objArr);
    }

    @Override // pj3.AbstractC60335b
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public Method mo188293b() {
        return this.f240022g;
    }

    @Override // pj3.AbstractC60351j
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public Method mo188378n() {
        return this.f240022g;
    }

    /* renamed from: D */
    public Class<?>[] m188512D() {
        if (this.f240023h == null) {
            this.f240023h = this.f240022g.getParameterTypes();
        }
        return this.f240023h;
    }

    /* renamed from: E */
    public Class<?> m188513E() {
        return this.f240022g.getReturnType();
    }

    @Override // pj3.AbstractC60351j
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public C60353k mo188381q(C60359q c60359q) {
        return new C60353k(this.f240013d, this.f240022g, c60359q, this.f240037f);
    }

    @Override // pj3.AbstractC60335b
    /* renamed from: d */
    public String mo188295d() {
        return this.f240022g.getName();
    }

    @Override // pj3.AbstractC60335b
    /* renamed from: e */
    public Class<?> mo188296e() {
        return this.f240022g.getReturnType();
    }

    @Override // pj3.AbstractC60335b
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!C1263h.m3861H(obj, C60353k.class)) {
            return false;
        }
        Method method = ((C60353k) obj).f240022g;
        return method == null ? this.f240022g == null : method.equals(this.f240022g);
    }

    @Override // pj3.AbstractC60335b
    /* renamed from: f */
    public AbstractC34821j mo188297f() {
        return this.f240013d.mo188308a(this.f240022g.getGenericReturnType());
    }

    @Override // pj3.AbstractC60335b
    public int hashCode() {
        return this.f240022g.getName().hashCode();
    }

    @Override // pj3.AbstractC60351j
    /* renamed from: l */
    public Class<?> mo188377l() {
        return this.f240022g.getDeclaringClass();
    }

    @Override // pj3.AbstractC60351j
    /* renamed from: m */
    public String mo188480m() {
        String strMo188480m = super.mo188480m();
        int iMo188385w = mo188385w();
        if (iMo188385w == 0) {
            return strMo188480m + "()";
        }
        if (iMo188385w != 1) {
            return String.format("%s(%d params)", super.mo188480m(), Integer.valueOf(mo188385w()));
        }
        return strMo188480m + "(" + mo188387y(0).getName() + ")";
    }

    @Override // pj3.AbstractC60351j
    /* renamed from: o */
    public Object mo188379o(Object obj) throws IllegalArgumentException {
        try {
            return this.f240022g.invoke(obj, null);
        } catch (IllegalAccessException | InvocationTargetException e14) {
            throw new IllegalArgumentException("Failed to getValue() with method " + this.mo188480m() + ": " + C1263h.m3908o(e14), e14);
        }
    }

    @Override // pj3.AbstractC60351j
    /* renamed from: p */
    public void mo188380p(Object obj, Object obj2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            this.f240022g.invoke(obj, obj2);
        } catch (IllegalAccessException | InvocationTargetException e14) {
            throw new IllegalArgumentException("Failed to setValue() with method " + mo188480m() + ": " + C1263h.m3908o(e14), e14);
        }
    }

    @Override // pj3.AbstractC60357o
    /* renamed from: r */
    public final Object mo188382r() throws Exception {
        return this.f240022g.invoke(null, null);
    }

    public Object readResolve() throws NoSuchMethodException, SecurityException {
        a aVar = this.f240024i;
        Class<?> cls = aVar.f240025d;
        try {
            Method declaredMethod = cls.getDeclaredMethod(aVar.f240026e, aVar.f240027f);
            if (!declaredMethod.isAccessible()) {
                C1263h.m3892g(declaredMethod, false);
            }
            return new C60353k(null, declaredMethod, null, null);
        } catch (Exception unused) {
            throw new IllegalArgumentException("Could not find method '" + this.f240024i.f240026e + "' from Class '" + cls.getName());
        }
    }

    @Override // pj3.AbstractC60357o
    /* renamed from: s */
    public final Object mo188383s(Object[] objArr) throws Exception {
        return this.f240022g.invoke(null, objArr);
    }

    @Override // pj3.AbstractC60357o
    /* renamed from: t */
    public final Object mo188384t(Object obj) throws Exception {
        return this.f240022g.invoke(null, obj);
    }

    @Override // pj3.AbstractC60335b
    public String toString() {
        return "[method " + mo188480m() + "]";
    }

    @Override // pj3.AbstractC60357o
    /* renamed from: w */
    public int mo188385w() {
        return m188512D().length;
    }

    public Object writeReplace() {
        return new C60353k(new a(this.f240022g));
    }

    @Override // pj3.AbstractC60357o
    /* renamed from: x */
    public AbstractC34821j mo188386x(int i14) {
        Type[] genericParameterTypes = this.f240022g.getGenericParameterTypes();
        if (i14 >= genericParameterTypes.length) {
            return null;
        }
        return this.f240013d.mo188308a(genericParameterTypes[i14]);
    }

    @Override // pj3.AbstractC60357o
    /* renamed from: y */
    public Class<?> mo188387y(int i14) {
        Class<?>[] clsArrM188512D = m188512D();
        if (i14 >= clsArrM188512D.length) {
            return null;
        }
        return clsArrM188512D[i14];
    }

    public C60353k(a aVar) {
        super(null, null, null);
        this.f240022g = null;
        this.f240024i = aVar;
    }
}
