package pj3;

import ak3.C1263h;
import ij3.AbstractC34813b;
import java.lang.annotation.Annotation;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

/* compiled from: CollectorBase.java */
/* renamed from: pj3.v */
/* loaded from: classes10.dex */
public class C60364v {

    /* renamed from: b */
    public static final C60359q[] f240069b = new C60359q[0];

    /* renamed from: c */
    public static final Annotation[] f240070c = new Annotation[0];

    /* renamed from: a */
    public final AbstractC34813b f240071a;

    public C60364v(AbstractC34813b abstractC34813b) {
        this.f240071a = abstractC34813b;
    }

    /* renamed from: a */
    public static C60359q m188570a() {
        return new C60359q();
    }

    /* renamed from: b */
    public static C60359q[] m188571b(int i14) {
        if (i14 == 0) {
            return f240069b;
        }
        C60359q[] c60359qArr = new C60359q[i14];
        for (int i15 = 0; i15 < i14; i15++) {
            c60359qArr[i15] = m188570a();
        }
        return c60359qArr;
    }

    /* renamed from: c */
    public static final boolean m188572c(Annotation annotation) {
        return (annotation instanceof Target) || (annotation instanceof Retention);
    }

    /* renamed from: d */
    public final AbstractC60358p m188573d(AbstractC60358p abstractC60358p, Annotation[] annotationArr) {
        for (Annotation annotation : annotationArr) {
            abstractC60358p = abstractC60358p.mo188530a(annotation);
            if (this.f240071a.mo103845r0(annotation)) {
                abstractC60358p = m188577h(abstractC60358p, annotation);
            }
        }
        return abstractC60358p;
    }

    /* renamed from: e */
    public final AbstractC60358p m188574e(Annotation[] annotationArr) {
        AbstractC60358p abstractC60358pM188529e = AbstractC60358p.m188529e();
        for (Annotation annotation : annotationArr) {
            abstractC60358pM188529e = abstractC60358pM188529e.mo188530a(annotation);
            if (this.f240071a.mo103845r0(annotation)) {
                abstractC60358pM188529e = m188577h(abstractC60358pM188529e, annotation);
            }
        }
        return abstractC60358pM188529e;
    }

    /* renamed from: f */
    public final AbstractC60358p m188575f(AbstractC60358p abstractC60358p, Annotation[] annotationArr) {
        for (Annotation annotation : annotationArr) {
            if (!abstractC60358p.mo188533f(annotation)) {
                abstractC60358p = abstractC60358p.mo188530a(annotation);
                if (this.f240071a.mo103845r0(annotation)) {
                    abstractC60358p = m188576g(abstractC60358p, annotation);
                }
            }
        }
        return abstractC60358p;
    }

    /* renamed from: g */
    public final AbstractC60358p m188576g(AbstractC60358p abstractC60358p, Annotation annotation) {
        for (Annotation annotation2 : C1263h.m3910p(annotation.annotationType())) {
            if (!m188572c(annotation2) && !abstractC60358p.mo188533f(annotation2)) {
                abstractC60358p = abstractC60358p.mo188530a(annotation2);
                if (this.f240071a.mo103845r0(annotation2)) {
                    abstractC60358p = m188577h(abstractC60358p, annotation2);
                }
            }
        }
        return abstractC60358p;
    }

    /* renamed from: h */
    public final AbstractC60358p m188577h(AbstractC60358p abstractC60358p, Annotation annotation) {
        for (Annotation annotation2 : C1263h.m3910p(annotation.annotationType())) {
            if (!m188572c(annotation2)) {
                if (!this.f240071a.mo103845r0(annotation2)) {
                    abstractC60358p = abstractC60358p.mo188530a(annotation2);
                } else if (!abstractC60358p.mo188533f(annotation2)) {
                    abstractC60358p = m188577h(abstractC60358p.mo188530a(annotation2), annotation2);
                }
            }
        }
        return abstractC60358p;
    }
}
