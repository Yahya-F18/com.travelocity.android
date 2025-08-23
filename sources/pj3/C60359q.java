package pj3;

import ak3.InterfaceC1256b;
import java.lang.annotation.Annotation;
import java.util.HashMap;

/* compiled from: AnnotationMap.java */
/* renamed from: pj3.q */
/* loaded from: classes10.dex */
public final class C60359q implements InterfaceC1256b {

    /* renamed from: d */
    public HashMap<Class<?>, Annotation> f240050d;

    public C60359q() {
    }

    /* renamed from: f */
    public static C60359q m188534f(C60359q c60359q, C60359q c60359q2) {
        HashMap<Class<?>, Annotation> map;
        HashMap<Class<?>, Annotation> map2;
        if (c60359q == null || (map = c60359q.f240050d) == null || map.isEmpty()) {
            return c60359q2;
        }
        if (c60359q2 == null || (map2 = c60359q2.f240050d) == null || map2.isEmpty()) {
            return c60359q;
        }
        HashMap map3 = new HashMap();
        for (Annotation annotation : c60359q2.f240050d.values()) {
            map3.put(annotation.annotationType(), annotation);
        }
        for (Annotation annotation2 : c60359q.f240050d.values()) {
            map3.put(annotation2.annotationType(), annotation2);
        }
        return new C60359q(map3);
    }

    /* renamed from: g */
    public static C60359q m188535g(Class<?> cls, Annotation annotation) {
        HashMap map = new HashMap(4);
        map.put(cls, annotation);
        return new C60359q(map);
    }

    @Override // ak3.InterfaceC1256b
    /* renamed from: a */
    public <A extends Annotation> A mo3828a(Class<A> cls) {
        HashMap<Class<?>, Annotation> map = this.f240050d;
        if (map == null) {
            return null;
        }
        return (A) map.get(cls);
    }

    @Override // ak3.InterfaceC1256b
    /* renamed from: b */
    public boolean mo3829b(Class<? extends Annotation>[] clsArr) {
        if (this.f240050d != null) {
            for (Class<? extends Annotation> cls : clsArr) {
                if (this.f240050d.containsKey(cls)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ak3.InterfaceC1256b
    /* renamed from: c */
    public boolean mo3830c(Class<?> cls) {
        HashMap<Class<?>, Annotation> map = this.f240050d;
        if (map == null) {
            return false;
        }
        return map.containsKey(cls);
    }

    /* renamed from: d */
    public final boolean m188536d(Annotation annotation) {
        if (this.f240050d == null) {
            this.f240050d = new HashMap<>();
        }
        Annotation annotationPut = this.f240050d.put(annotation.annotationType(), annotation);
        return annotationPut == null || !annotationPut.equals(annotation);
    }

    /* renamed from: e */
    public boolean m188537e(Annotation annotation) {
        return m188536d(annotation);
    }

    @Override // ak3.InterfaceC1256b
    public int size() {
        HashMap<Class<?>, Annotation> map = this.f240050d;
        if (map == null) {
            return 0;
        }
        return map.size();
    }

    public String toString() {
        HashMap<Class<?>, Annotation> map = this.f240050d;
        return map == null ? "[null]" : map.toString();
    }

    public C60359q(HashMap<Class<?>, Annotation> map) {
        this.f240050d = map;
    }
}
