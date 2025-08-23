package mm3;

import java.io.Serializable;

/* compiled from: Equivalence.java */
/* renamed from: mm3.f */
/* loaded from: classes10.dex */
public abstract class AbstractC52598f<T> {

    /* compiled from: Equivalence.java */
    /* renamed from: mm3.f$a */
    public static final class a extends AbstractC52598f<Object> implements Serializable {

        /* renamed from: d */
        public static final a f210594d = new a();
        private static final long serialVersionUID = 1;

        private Object readResolve() {
            return f210594d;
        }

        @Override // mm3.AbstractC52598f
        /* renamed from: a */
        public boolean mo165234a(Object obj, Object obj2) {
            return obj.equals(obj2);
        }

        @Override // mm3.AbstractC52598f
        /* renamed from: b */
        public int mo165235b(Object obj) {
            return obj.hashCode();
        }
    }

    /* compiled from: Equivalence.java */
    /* renamed from: mm3.f$b */
    public static final class b extends AbstractC52598f<Object> implements Serializable {

        /* renamed from: d */
        public static final b f210595d = new b();
        private static final long serialVersionUID = 1;

        private Object readResolve() {
            return f210595d;
        }

        @Override // mm3.AbstractC52598f
        /* renamed from: a */
        public boolean mo165234a(Object obj, Object obj2) {
            return false;
        }

        @Override // mm3.AbstractC52598f
        /* renamed from: b */
        public int mo165235b(Object obj) {
            return System.identityHashCode(obj);
        }
    }

    /* renamed from: c */
    public static AbstractC52598f<Object> m165232c() {
        return a.f210594d;
    }

    /* renamed from: f */
    public static AbstractC52598f<Object> m165233f() {
        return b.f210595d;
    }

    /* renamed from: a */
    public abstract boolean mo165234a(T t14, T t15);

    /* renamed from: b */
    public abstract int mo165235b(T t14);

    /* renamed from: d */
    public final boolean m165236d(T t14, T t15) {
        if (t14 == t15) {
            return true;
        }
        if (t14 == null || t15 == null) {
            return false;
        }
        return mo165234a(t14, t15);
    }

    /* renamed from: e */
    public final int m165237e(T t14) {
        if (t14 == null) {
            return 0;
        }
        return mo165235b(t14);
    }
}
