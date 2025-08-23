package mm3;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;

/* compiled from: Predicates.java */
/* renamed from: mm3.s */
/* loaded from: classes10.dex */
public final class C52611s {

    /* compiled from: Predicates.java */
    /* renamed from: mm3.s$b */
    public static class b<T> implements InterfaceC52610r<T>, Serializable {
        private static final long serialVersionUID = 0;

        /* renamed from: d */
        public final List<? extends InterfaceC52610r<? super T>> f210609d;

        @Override // mm3.InterfaceC52610r
        public boolean apply(T t14) {
            for (int i14 = 0; i14 < this.f210609d.size(); i14++) {
                if (!this.f210609d.get(i14).apply(t14)) {
                    return false;
                }
            }
            return true;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f210609d.equals(((b) obj).f210609d);
            }
            return false;
        }

        public int hashCode() {
            return this.f210609d.hashCode() + 306654252;
        }

        public String toString() {
            return C52611s.m165309d("and", this.f210609d);
        }

        public b(List<? extends InterfaceC52610r<? super T>> list) {
            this.f210609d = list;
        }
    }

    /* renamed from: b */
    public static <T> InterfaceC52610r<T> m165307b(InterfaceC52610r<? super T> interfaceC52610r, InterfaceC52610r<? super T> interfaceC52610r2) {
        return new b(m165308c((InterfaceC52610r) C52609q.m165296q(interfaceC52610r), (InterfaceC52610r) C52609q.m165296q(interfaceC52610r2)));
    }

    /* renamed from: c */
    public static <T> List<InterfaceC52610r<? super T>> m165308c(InterfaceC52610r<? super T> interfaceC52610r, InterfaceC52610r<? super T> interfaceC52610r2) {
        return Arrays.asList(interfaceC52610r, interfaceC52610r2);
    }

    /* renamed from: d */
    public static String m165309d(String str, Iterable<?> iterable) {
        StringBuilder sb4 = new StringBuilder("Predicates.");
        sb4.append(str);
        sb4.append('(');
        boolean z14 = true;
        for (Object obj : iterable) {
            if (!z14) {
                sb4.append(',');
            }
            sb4.append(obj);
            z14 = false;
        }
        sb4.append(')');
        return sb4.toString();
    }
}
