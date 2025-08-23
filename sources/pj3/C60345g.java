package pj3;

import ak3.C1263h;
import ij3.AbstractC34813b;
import ij3.AbstractC34821j;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import pj3.C60339d;
import zj3.C87928o;

/* compiled from: AnnotatedCreatorCollector.java */
/* renamed from: pj3.g */
/* loaded from: classes10.dex */
public final class C60345g extends C60364v {

    /* renamed from: d */
    public final InterfaceC60348h0 f239993d;

    /* renamed from: e */
    public final boolean f239994e;

    /* renamed from: f */
    public C60343f f239995f;

    public C60345g(AbstractC34813b abstractC34813b, InterfaceC60348h0 interfaceC60348h0, boolean z14) {
        super(abstractC34813b);
        this.f239993d = interfaceC60348h0;
        this.f239994e = z14;
    }

    /* renamed from: k */
    public static boolean m188453k(Method method) {
        return Modifier.isStatic(method.getModifiers()) && !method.isSynthetic();
    }

    /* renamed from: p */
    public static C60339d.a m188454p(AbstractC34813b abstractC34813b, C87928o c87928o, InterfaceC60348h0 interfaceC60348h0, AbstractC34821j abstractC34821j, Class<?> cls, boolean z14) {
        return new C60345g(abstractC34813b, interfaceC60348h0, z14 | (cls != null)).m188458l(c87928o, abstractC34821j, cls);
    }

    /* renamed from: t */
    public static boolean m188455t(Constructor<?> constructor) {
        return !constructor.isSynthetic();
    }

    /* renamed from: i */
    public final List<C60343f> m188456i(AbstractC34821j abstractC34821j, Class<?> cls) throws SecurityException {
        C1263h.a aVar;
        ArrayList arrayList;
        int i14;
        List<C60343f> list;
        if (abstractC34821j.m104024G()) {
            aVar = null;
            arrayList = null;
        } else {
            aVar = null;
            arrayList = null;
            for (C1263h.a aVar2 : C1263h.m3854A(abstractC34821j.m104054r())) {
                if (m188455t(aVar2.m3921a())) {
                    if (aVar2.m3924d() == 0) {
                        aVar = aVar2;
                    } else {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(aVar2);
                    }
                }
            }
        }
        if (arrayList == null) {
            list = Collections.EMPTY_LIST;
            if (aVar == null) {
                return list;
            }
            i14 = 0;
        } else {
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList(size);
            for (int i15 = 0; i15 < size; i15++) {
                arrayList2.add(null);
            }
            i14 = size;
            list = arrayList2;
        }
        if (cls != null) {
            C60368z[] c60368zArr = null;
            for (C1263h.a aVar3 : C1263h.m3854A(cls)) {
                if (aVar3.m3924d() == 0) {
                    if (aVar != null) {
                        this.f239995f = m188462q(aVar, aVar3);
                        aVar = null;
                    }
                } else if (arrayList != null) {
                    if (c60368zArr == null) {
                        c60368zArr = new C60368z[i14];
                        for (int i16 = 0; i16 < i14; i16++) {
                            c60368zArr[i16] = new C60368z(((C1263h.a) arrayList.get(i16)).m3921a());
                        }
                    }
                    C60368z c60368z = new C60368z(aVar3.m3921a());
                    int i17 = 0;
                    while (true) {
                        if (i17 >= i14) {
                            break;
                        }
                        if (c60368z.equals(c60368zArr[i17])) {
                            list.set(i17, m188464s((C1263h.a) arrayList.get(i17), aVar3));
                            break;
                        }
                        i17++;
                    }
                }
            }
        }
        if (aVar != null) {
            this.f239995f = m188462q(aVar, null);
        }
        for (int i18 = 0; i18 < i14; i18++) {
            if (list.get(i18) == null) {
                list.set(i18, m188464s((C1263h.a) arrayList.get(i18), null));
            }
        }
        return list;
    }

    /* renamed from: j */
    public final List<C60353k> m188457j(C87928o c87928o, AbstractC34821j abstractC34821j, Class<?> cls) throws SecurityException {
        ArrayList arrayList = null;
        for (Method method : C1263h.m3920z(abstractC34821j.m104054r())) {
            if (m188453k(method)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(method);
            }
        }
        if (arrayList == null) {
            return Collections.EMPTY_LIST;
        }
        InterfaceC60348h0 interfaceC60348h0 = this.f239993d;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i14 = 0; i14 < size; i14++) {
            arrayList2.add(null);
        }
        if (cls != null) {
            C60368z[] c60368zArr = null;
            for (Method method2 : cls.getDeclaredMethods()) {
                if (m188453k(method2)) {
                    if (c60368zArr == null) {
                        c60368zArr = new C60368z[size];
                        for (int i15 = 0; i15 < size; i15++) {
                            c60368zArr[i15] = new C60368z((Method) arrayList.get(i15));
                        }
                    }
                    C60368z c60368z = new C60368z(method2);
                    int i16 = 0;
                    while (true) {
                        if (i16 >= size) {
                            break;
                        }
                        if (c60368z.equals(c60368zArr[i16])) {
                            arrayList2.set(i16, m188463r((Method) arrayList.get(i16), interfaceC60348h0, method2));
                            break;
                        }
                        i16++;
                    }
                }
            }
        }
        for (int i17 = 0; i17 < size; i17++) {
            if (((C60353k) arrayList2.get(i17)) == null) {
                Method method3 = (Method) arrayList.get(i17);
                arrayList2.set(i17, m188463r(method3, C60334a0.m188290e(method3, abstractC34821j, c87928o, interfaceC60348h0), null));
            }
        }
        return arrayList2;
    }

    /* renamed from: l */
    public C60339d.a m188458l(C87928o c87928o, AbstractC34821j abstractC34821j, Class<?> cls) throws SecurityException {
        List<C60343f> listM188456i = m188456i(abstractC34821j, cls);
        List<C60353k> listM188457j = m188457j(c87928o, abstractC34821j, cls);
        if (this.f239994e) {
            C60343f c60343f = this.f239995f;
            if (c60343f != null && this.f240071a.mo103841p0(c60343f)) {
                this.f239995f = null;
            }
            int size = listM188456i.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                if (this.f240071a.mo103841p0(listM188456i.get(size))) {
                    listM188456i.remove(size);
                }
            }
            int size2 = listM188457j.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    break;
                }
                if (this.f240071a.mo103841p0(listM188457j.get(size2))) {
                    listM188457j.remove(size2);
                }
            }
        }
        return new C60339d.a(this.f239995f, listM188456i, listM188457j);
    }

    /* renamed from: m */
    public final C60359q m188459m(C1263h.a aVar, C1263h.a aVar2) {
        if (!this.f239994e) {
            return C60364v.m188570a();
        }
        AbstractC60358p abstractC60358pM188574e = m188574e(aVar.m3922b());
        if (aVar2 != null) {
            abstractC60358pM188574e = m188573d(abstractC60358pM188574e, aVar2.m3922b());
        }
        return abstractC60358pM188574e.mo188531b();
    }

    /* renamed from: n */
    public final C60359q m188460n(AnnotatedElement annotatedElement, AnnotatedElement annotatedElement2) {
        AbstractC60358p abstractC60358pM188574e = m188574e(annotatedElement.getDeclaredAnnotations());
        if (annotatedElement2 != null) {
            abstractC60358pM188574e = m188573d(abstractC60358pM188574e, annotatedElement2.getDeclaredAnnotations());
        }
        return abstractC60358pM188574e.mo188531b();
    }

    /* renamed from: o */
    public final C60359q[] m188461o(Annotation[][] annotationArr, Annotation[][] annotationArr2) {
        if (!this.f239994e) {
            return C60364v.f240069b;
        }
        int length = annotationArr.length;
        C60359q[] c60359qArr = new C60359q[length];
        for (int i14 = 0; i14 < length; i14++) {
            AbstractC60358p abstractC60358pM188573d = m188573d(AbstractC60358p.m188529e(), annotationArr[i14]);
            if (annotationArr2 != null) {
                abstractC60358pM188573d = m188573d(abstractC60358pM188573d, annotationArr2[i14]);
            }
            c60359qArr[i14] = abstractC60358pM188573d.mo188531b();
        }
        return c60359qArr;
    }

    /* renamed from: q */
    public C60343f m188462q(C1263h.a aVar, C1263h.a aVar2) {
        return new C60343f(this.f239993d, aVar.m3921a(), m188459m(aVar, aVar2), C60364v.f240069b);
    }

    /* renamed from: r */
    public C60353k m188463r(Method method, InterfaceC60348h0 interfaceC60348h0, Method method2) {
        int parameterCount = method.getParameterCount();
        if (this.f240071a == null) {
            return new C60353k(interfaceC60348h0, method, C60364v.m188570a(), C60364v.m188571b(parameterCount));
        }
        if (parameterCount == 0) {
            return new C60353k(interfaceC60348h0, method, m188460n(method, method2), C60364v.f240069b);
        }
        return new C60353k(interfaceC60348h0, method, m188460n(method, method2), m188461o(method.getParameterAnnotations(), method2 == null ? null : method2.getParameterAnnotations()));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0075  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public pj3.C60343f m188464s(ak3.C1263h.a r8, ak3.C1263h.a r9) {
        /*
            r7 = this;
            int r0 = r8.m3924d()
            ij3.b r1 = r7.f240071a
            if (r1 != 0) goto L1c
            pj3.f r9 = new pj3.f
            pj3.h0 r7 = r7.f239993d
            java.lang.reflect.Constructor r8 = r8.m3921a()
            pj3.q r1 = pj3.C60364v.m188570a()
            pj3.q[] r0 = pj3.C60364v.m188571b(r0)
            r9.<init>(r7, r8, r1, r0)
            return r9
        L1c:
            if (r0 != 0) goto L30
            pj3.f r0 = new pj3.f
            pj3.h0 r1 = r7.f239993d
            java.lang.reflect.Constructor r2 = r8.m3921a()
            pj3.q r7 = r7.m188459m(r8, r9)
            pj3.q[] r8 = pj3.C60364v.f240069b
            r0.<init>(r1, r2, r7, r8)
            return r0
        L30:
            java.lang.annotation.Annotation[][] r1 = r8.m3925e()
            int r2 = r1.length
            r3 = 0
            if (r0 == r2) goto L96
            java.lang.Class r2 = r8.m3923c()
            boolean r4 = ak3.C1263h.m3865L(r2)
            r5 = 0
            if (r4 == 0) goto L56
            int r4 = r1.length
            r6 = 2
            int r4 = r4 + r6
            if (r0 != r4) goto L56
            int r2 = r1.length
            int r2 = r2 + r6
            java.lang.annotation.Annotation[][] r2 = new java.lang.annotation.Annotation[r2][]
            int r4 = r1.length
            java.lang.System.arraycopy(r1, r5, r2, r6, r4)
            pj3.q[] r3 = r7.m188461o(r2, r3)
        L54:
            r1 = r2
            goto L72
        L56:
            boolean r2 = r2.isMemberClass()
            if (r2 == 0) goto L72
            int r2 = r1.length
            r4 = 1
            int r2 = r2 + r4
            if (r0 != r2) goto L72
            int r2 = r1.length
            int r2 = r2 + r4
            java.lang.annotation.Annotation[][] r2 = new java.lang.annotation.Annotation[r2][]
            int r6 = r1.length
            java.lang.System.arraycopy(r1, r5, r2, r4, r6)
            java.lang.annotation.Annotation[] r1 = pj3.C60364v.f240070c
            r2[r5] = r1
            pj3.q[] r3 = r7.m188461o(r2, r3)
            goto L54
        L72:
            if (r3 == 0) goto L75
            goto La1
        L75:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.Class r8 = r8.m3923c()
            java.lang.String r8 = r8.getName()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
            int r0 = r1.length
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r8 = new java.lang.Object[]{r8, r9, r0}
            java.lang.String r9 = "Internal error: constructor for %s has mismatch: %d parameters; %d sets of annotations"
            java.lang.String r8 = java.lang.String.format(r9, r8)
            r7.<init>(r8)
            throw r7
        L96:
            if (r9 != 0) goto L99
            goto L9d
        L99:
            java.lang.annotation.Annotation[][] r3 = r9.m3925e()
        L9d:
            pj3.q[] r3 = r7.m188461o(r1, r3)
        La1:
            pj3.f r0 = new pj3.f
            pj3.h0 r1 = r7.f239993d
            java.lang.reflect.Constructor r2 = r8.m3921a()
            pj3.q r7 = r7.m188459m(r8, r9)
            r0.<init>(r1, r2, r7, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: pj3.C60345g.m188464s(ak3.h$a, ak3.h$a):pj3.f");
    }
}
