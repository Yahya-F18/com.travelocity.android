package ak3;

import java.io.Serializable;

/* compiled from: ViewMatcher.java */
/* renamed from: ak3.b0 */
/* loaded from: classes10.dex */
public class C1257b0 implements Serializable {

    /* renamed from: d */
    public static final C1257b0 f6393d = new C1257b0();
    private static final long serialVersionUID = 1;

    /* compiled from: ViewMatcher.java */
    /* renamed from: ak3.b0$a */
    public static final class a extends C1257b0 implements Serializable {
        private static final long serialVersionUID = 1;

        /* renamed from: e */
        public final Class<?>[] f6394e;

        public a(Class<?>[] clsArr) {
            this.f6394e = clsArr;
        }

        @Override // ak3.C1257b0
        /* renamed from: b */
        public boolean mo3832b(Class<?> cls) {
            int length = this.f6394e.length;
            for (int i14 = 0; i14 < length; i14++) {
                Class<?> cls2 = this.f6394e[i14];
                if (cls == cls2 || cls2.isAssignableFrom(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* compiled from: ViewMatcher.java */
    /* renamed from: ak3.b0$b */
    public static final class b extends C1257b0 {
        private static final long serialVersionUID = 1;

        /* renamed from: e */
        public final Class<?> f6395e;

        public b(Class<?> cls) {
            this.f6395e = cls;
        }

        @Override // ak3.C1257b0
        /* renamed from: b */
        public boolean mo3832b(Class<?> cls) {
            Class<?> cls2 = this.f6395e;
            return cls == cls2 || cls2.isAssignableFrom(cls);
        }
    }

    /* renamed from: a */
    public static C1257b0 m3831a(Class<?>[] clsArr) {
        if (clsArr == null) {
            return f6393d;
        }
        int length = clsArr.length;
        return length != 0 ? length != 1 ? new a(clsArr) : new b(clsArr[0]) : f6393d;
    }

    /* renamed from: b */
    public boolean mo3832b(Class<?> cls) {
        return false;
    }
}
