package pj3;

import ak3.InterfaceC1256b;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: AnnotationCollector.java */
/* renamed from: pj3.p */
/* loaded from: classes10.dex */
public abstract class AbstractC60358p {

    /* renamed from: b */
    public static final InterfaceC1256b f240038b = new c();

    /* renamed from: a */
    public final Object f240039a;

    /* compiled from: AnnotationCollector.java */
    /* renamed from: pj3.p$a */
    public static class a extends AbstractC60358p {

        /* renamed from: c */
        public static final a f240040c = new a(null);

        public a(Object obj) {
            super(obj);
        }

        @Override // pj3.AbstractC60358p
        /* renamed from: a */
        public AbstractC60358p mo188530a(Annotation annotation) {
            return new e(this.f240039a, annotation.annotationType(), annotation);
        }

        @Override // pj3.AbstractC60358p
        /* renamed from: b */
        public C60359q mo188531b() {
            return new C60359q();
        }

        @Override // pj3.AbstractC60358p
        /* renamed from: c */
        public InterfaceC1256b mo188532c() {
            return AbstractC60358p.f240038b;
        }

        @Override // pj3.AbstractC60358p
        /* renamed from: f */
        public boolean mo188533f(Annotation annotation) {
            return false;
        }
    }

    /* compiled from: AnnotationCollector.java */
    /* renamed from: pj3.p$b */
    public static class b extends AbstractC60358p {

        /* renamed from: c */
        public final HashMap<Class<?>, Annotation> f240041c;

        public b(Object obj, Class<?> cls, Annotation annotation, Class<?> cls2, Annotation annotation2) {
            super(obj);
            HashMap<Class<?>, Annotation> map = new HashMap<>();
            this.f240041c = map;
            map.put(cls, annotation);
            map.put(cls2, annotation2);
        }

        @Override // pj3.AbstractC60358p
        /* renamed from: a */
        public AbstractC60358p mo188530a(Annotation annotation) {
            this.f240041c.put(annotation.annotationType(), annotation);
            return this;
        }

        @Override // pj3.AbstractC60358p
        /* renamed from: b */
        public C60359q mo188531b() {
            C60359q c60359q = new C60359q();
            Iterator<Annotation> it = this.f240041c.values().iterator();
            while (it.hasNext()) {
                c60359q.m188537e(it.next());
            }
            return c60359q;
        }

        @Override // pj3.AbstractC60358p
        /* renamed from: c */
        public InterfaceC1256b mo188532c() {
            if (this.f240041c.size() != 2) {
                return new C60359q(this.f240041c);
            }
            Iterator<Map.Entry<Class<?>, Annotation>> it = this.f240041c.entrySet().iterator();
            Map.Entry<Class<?>, Annotation> next = it.next();
            Map.Entry<Class<?>, Annotation> next2 = it.next();
            return new f(next.getKey(), next.getValue(), next2.getKey(), next2.getValue());
        }

        @Override // pj3.AbstractC60358p
        /* renamed from: f */
        public boolean mo188533f(Annotation annotation) {
            return this.f240041c.containsKey(annotation.annotationType());
        }
    }

    /* compiled from: AnnotationCollector.java */
    /* renamed from: pj3.p$c */
    public static class c implements InterfaceC1256b, Serializable {
        private static final long serialVersionUID = 1;

        @Override // ak3.InterfaceC1256b
        /* renamed from: a */
        public <A extends Annotation> A mo3828a(Class<A> cls) {
            return null;
        }

        @Override // ak3.InterfaceC1256b
        /* renamed from: b */
        public boolean mo3829b(Class<? extends Annotation>[] clsArr) {
            return false;
        }

        @Override // ak3.InterfaceC1256b
        /* renamed from: c */
        public boolean mo3830c(Class<?> cls) {
            return false;
        }

        @Override // ak3.InterfaceC1256b
        public int size() {
            return 0;
        }
    }

    /* compiled from: AnnotationCollector.java */
    /* renamed from: pj3.p$d */
    public static class d implements InterfaceC1256b, Serializable {
        private static final long serialVersionUID = 1;

        /* renamed from: d */
        public final Class<?> f240042d;

        /* renamed from: e */
        public final Annotation f240043e;

        public d(Class<?> cls, Annotation annotation) {
            this.f240042d = cls;
            this.f240043e = annotation;
        }

        @Override // ak3.InterfaceC1256b
        /* renamed from: a */
        public <A extends Annotation> A mo3828a(Class<A> cls) {
            if (this.f240042d == cls) {
                return (A) this.f240043e;
            }
            return null;
        }

        @Override // ak3.InterfaceC1256b
        /* renamed from: b */
        public boolean mo3829b(Class<? extends Annotation>[] clsArr) {
            for (Class<? extends Annotation> cls : clsArr) {
                if (cls == this.f240042d) {
                    return true;
                }
            }
            return false;
        }

        @Override // ak3.InterfaceC1256b
        /* renamed from: c */
        public boolean mo3830c(Class<?> cls) {
            return this.f240042d == cls;
        }

        @Override // ak3.InterfaceC1256b
        public int size() {
            return 1;
        }
    }

    /* compiled from: AnnotationCollector.java */
    /* renamed from: pj3.p$e */
    public static class e extends AbstractC60358p {

        /* renamed from: c */
        public Class<?> f240044c;

        /* renamed from: d */
        public Annotation f240045d;

        public e(Object obj, Class<?> cls, Annotation annotation) {
            super(obj);
            this.f240044c = cls;
            this.f240045d = annotation;
        }

        @Override // pj3.AbstractC60358p
        /* renamed from: a */
        public AbstractC60358p mo188530a(Annotation annotation) {
            Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
            Class<?> cls = this.f240044c;
            if (cls != clsAnnotationType) {
                return new b(this.f240039a, cls, this.f240045d, clsAnnotationType, annotation);
            }
            this.f240045d = annotation;
            return this;
        }

        @Override // pj3.AbstractC60358p
        /* renamed from: b */
        public C60359q mo188531b() {
            return C60359q.m188535g(this.f240044c, this.f240045d);
        }

        @Override // pj3.AbstractC60358p
        /* renamed from: c */
        public InterfaceC1256b mo188532c() {
            return new d(this.f240044c, this.f240045d);
        }

        @Override // pj3.AbstractC60358p
        /* renamed from: f */
        public boolean mo188533f(Annotation annotation) {
            return annotation.annotationType() == this.f240044c;
        }
    }

    /* compiled from: AnnotationCollector.java */
    /* renamed from: pj3.p$f */
    public static class f implements InterfaceC1256b, Serializable {
        private static final long serialVersionUID = 1;

        /* renamed from: d */
        public final Class<?> f240046d;

        /* renamed from: e */
        public final Class<?> f240047e;

        /* renamed from: f */
        public final Annotation f240048f;

        /* renamed from: g */
        public final Annotation f240049g;

        public f(Class<?> cls, Annotation annotation, Class<?> cls2, Annotation annotation2) {
            this.f240046d = cls;
            this.f240048f = annotation;
            this.f240047e = cls2;
            this.f240049g = annotation2;
        }

        @Override // ak3.InterfaceC1256b
        /* renamed from: a */
        public <A extends Annotation> A mo3828a(Class<A> cls) {
            if (this.f240046d == cls) {
                return (A) this.f240048f;
            }
            if (this.f240047e == cls) {
                return (A) this.f240049g;
            }
            return null;
        }

        @Override // ak3.InterfaceC1256b
        /* renamed from: b */
        public boolean mo3829b(Class<? extends Annotation>[] clsArr) {
            for (Class<? extends Annotation> cls : clsArr) {
                if (cls == this.f240046d || cls == this.f240047e) {
                    return true;
                }
            }
            return false;
        }

        @Override // ak3.InterfaceC1256b
        /* renamed from: c */
        public boolean mo3830c(Class<?> cls) {
            return this.f240046d == cls || this.f240047e == cls;
        }

        @Override // ak3.InterfaceC1256b
        public int size() {
            return 2;
        }
    }

    public AbstractC60358p(Object obj) {
        this.f240039a = obj;
    }

    /* renamed from: d */
    public static InterfaceC1256b m188528d() {
        return f240038b;
    }

    /* renamed from: e */
    public static AbstractC60358p m188529e() {
        return a.f240040c;
    }

    /* renamed from: a */
    public abstract AbstractC60358p mo188530a(Annotation annotation);

    /* renamed from: b */
    public abstract C60359q mo188531b();

    /* renamed from: c */
    public abstract InterfaceC1256b mo188532c();

    /* renamed from: f */
    public abstract boolean mo188533f(Annotation annotation);
}
