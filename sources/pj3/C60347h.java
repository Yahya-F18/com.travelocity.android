package pj3;

import ak3.C1263h;
import ij3.AbstractC34821j;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;

/* compiled from: AnnotatedField.java */
/* renamed from: pj3.h */
/* loaded from: classes10.dex */
public final class C60347h extends AbstractC60351j implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: f */
    public final transient Field f239998f;

    /* renamed from: g */
    public a f239999g;

    /* compiled from: AnnotatedField.java */
    /* renamed from: pj3.h$a */
    public static final class a implements Serializable {
        private static final long serialVersionUID = 1;

        /* renamed from: d */
        public Class<?> f240000d;

        /* renamed from: e */
        public String f240001e;

        public a(Field field) {
            this.f240000d = field.getDeclaringClass();
            this.f240001e = field.getName();
        }
    }

    public C60347h(InterfaceC60348h0 interfaceC60348h0, Field field, C60359q c60359q) {
        super(interfaceC60348h0, c60359q);
        this.f239998f = field;
    }

    @Override // pj3.AbstractC60335b
    /* renamed from: d */
    public String mo188295d() {
        return this.f239998f.getName();
    }

    @Override // pj3.AbstractC60335b
    /* renamed from: e */
    public Class<?> mo188296e() {
        return this.f239998f.getType();
    }

    @Override // pj3.AbstractC60335b
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!C1263h.m3861H(obj, C60347h.class)) {
            return false;
        }
        Field field = ((C60347h) obj).f239998f;
        return field == null ? this.f239998f == null : field.equals(this.f239998f);
    }

    @Override // pj3.AbstractC60335b
    /* renamed from: f */
    public AbstractC34821j mo188297f() {
        return this.f240013d.mo188308a(this.f239998f.getGenericType());
    }

    @Override // pj3.AbstractC60335b
    public int hashCode() {
        return this.f239998f.getName().hashCode();
    }

    @Override // pj3.AbstractC60351j
    /* renamed from: l */
    public Class<?> mo188377l() {
        return this.f239998f.getDeclaringClass();
    }

    @Override // pj3.AbstractC60351j
    /* renamed from: n */
    public Member mo188378n() {
        return this.f239998f;
    }

    @Override // pj3.AbstractC60351j
    /* renamed from: o */
    public Object mo188379o(Object obj) throws IllegalArgumentException {
        try {
            return this.f239998f.get(obj);
        } catch (IllegalAccessException e14) {
            throw new IllegalArgumentException("Failed to getValue() for field " + this.mo188480m() + ": " + e14.getMessage(), e14);
        }
    }

    @Override // pj3.AbstractC60351j
    /* renamed from: p */
    public void mo188380p(Object obj, Object obj2) throws IllegalAccessException, IllegalArgumentException {
        try {
            this.f239998f.set(obj, obj2);
        } catch (IllegalAccessException e14) {
            throw new IllegalArgumentException("Failed to setValue() for field " + mo188480m() + ": " + e14.getMessage(), e14);
        }
    }

    @Override // pj3.AbstractC60335b
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public Field mo188293b() {
        return this.f239998f;
    }

    public Object readResolve() throws NoSuchFieldException {
        a aVar = this.f239999g;
        Class<?> cls = aVar.f240000d;
        try {
            Field declaredField = cls.getDeclaredField(aVar.f240001e);
            if (!declaredField.isAccessible()) {
                C1263h.m3892g(declaredField, false);
            }
            return new C60347h(null, declaredField, null);
        } catch (Exception unused) {
            throw new IllegalArgumentException("Could not find method '" + this.f239999g.f240001e + "' from Class '" + cls.getName());
        }
    }

    /* renamed from: s */
    public int m188468s() {
        return this.f239998f.getModifiers();
    }

    /* renamed from: t */
    public boolean m188469t() {
        return Modifier.isTransient(m188468s());
    }

    @Override // pj3.AbstractC60335b
    public String toString() {
        return "[field " + mo188480m() + "]";
    }

    @Override // pj3.AbstractC60351j
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public C60347h mo188381q(C60359q c60359q) {
        return new C60347h(this.f240013d, this.f239998f, c60359q);
    }

    public Object writeReplace() {
        return new C60347h(new a(this.f239998f));
    }

    public C60347h(a aVar) {
        super(null, null);
        this.f239998f = null;
        this.f239999g = aVar;
    }
}
