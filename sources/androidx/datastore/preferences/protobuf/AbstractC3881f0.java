package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.C3933z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: ListFieldSchema.java */
/* renamed from: androidx.datastore.preferences.protobuf.f0 */
/* loaded from: classes.dex */
public abstract class AbstractC3881f0 {

    /* renamed from: a */
    public static final AbstractC3881f0 f21521a;

    /* renamed from: b */
    public static final AbstractC3881f0 f21522b;

    /* compiled from: ListFieldSchema.java */
    /* renamed from: androidx.datastore.preferences.protobuf.f0$b */
    public static final class b extends AbstractC3881f0 {

        /* renamed from: c */
        public static final Class<?> f21523c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

        public b() {
            super();
        }

        /* renamed from: f */
        public static <E> List<E> m17217f(Object obj, long j14) {
            return (List) C3909o1.m17590A(obj, j14);
        }

        /* renamed from: g */
        public static <L> List<L> m17218g(Object obj, long j14, int i14) {
            List<L> listM17217f = m17217f(obj, j14);
            if (listM17217f.isEmpty()) {
                List<L> c3875d0 = listM17217f instanceof InterfaceC3878e0 ? new C3875d0(i14) : ((listM17217f instanceof InterfaceC3932y0) && (listM17217f instanceof C3933z.i)) ? ((C3933z.i) listM17217f).mo17098a(i14) : new ArrayList<>(i14);
                C3909o1.m17604O(obj, j14, c3875d0);
                return c3875d0;
            }
            if (f21523c.isAssignableFrom(listM17217f.getClass())) {
                ArrayList arrayList = new ArrayList(listM17217f.size() + i14);
                arrayList.addAll(listM17217f);
                C3909o1.m17604O(obj, j14, arrayList);
                return arrayList;
            }
            if (listM17217f instanceof C3906n1) {
                C3875d0 c3875d02 = new C3875d0(listM17217f.size() + i14);
                c3875d02.addAll((C3906n1) listM17217f);
                C3909o1.m17604O(obj, j14, c3875d02);
                return c3875d02;
            }
            if ((listM17217f instanceof InterfaceC3932y0) && (listM17217f instanceof C3933z.i)) {
                C3933z.i iVar = (C3933z.i) listM17217f;
                if (!iVar.mo17102g()) {
                    C3933z.i iVarMo17098a = iVar.mo17098a(listM17217f.size() + i14);
                    C3909o1.m17604O(obj, j14, iVarMo17098a);
                    return iVarMo17098a;
                }
            }
            return listM17217f;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3881f0
        /* renamed from: c */
        public void mo17214c(Object obj, long j14) {
            Object objUnmodifiableList;
            List list = (List) C3909o1.m17590A(obj, j14);
            if (list instanceof InterfaceC3878e0) {
                objUnmodifiableList = ((InterfaceC3878e0) list).mo17117d();
            } else {
                if (f21523c.isAssignableFrom(list.getClass())) {
                    return;
                }
                if ((list instanceof InterfaceC3932y0) && (list instanceof C3933z.i)) {
                    C3933z.i iVar = (C3933z.i) list;
                    if (iVar.mo17102g()) {
                        iVar.mo17101f();
                        return;
                    }
                    return;
                }
                objUnmodifiableList = Collections.unmodifiableList(list);
            }
            C3909o1.m17604O(obj, j14, objUnmodifiableList);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3881f0
        /* renamed from: d */
        public <E> void mo17215d(Object obj, Object obj2, long j14) {
            List listM17217f = m17217f(obj2, j14);
            List listM17218g = m17218g(obj, j14, listM17217f.size());
            int size = listM17218g.size();
            int size2 = listM17217f.size();
            if (size > 0 && size2 > 0) {
                listM17218g.addAll(listM17217f);
            }
            if (size > 0) {
                listM17217f = listM17218g;
            }
            C3909o1.m17604O(obj, j14, listM17217f);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3881f0
        /* renamed from: e */
        public <L> List<L> mo17216e(Object obj, long j14) {
            return m17218g(obj, j14, 10);
        }
    }

    /* compiled from: ListFieldSchema.java */
    /* renamed from: androidx.datastore.preferences.protobuf.f0$c */
    public static final class c extends AbstractC3881f0 {
        public c() {
            super();
        }

        /* renamed from: f */
        public static <E> C3933z.i<E> m17219f(Object obj, long j14) {
            return (C3933z.i) C3909o1.m17590A(obj, j14);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3881f0
        /* renamed from: c */
        public void mo17214c(Object obj, long j14) {
            m17219f(obj, j14).mo17101f();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3881f0
        /* renamed from: d */
        public <E> void mo17215d(Object obj, Object obj2, long j14) {
            C3933z.i iVarM17219f = m17219f(obj, j14);
            C3933z.i iVarM17219f2 = m17219f(obj2, j14);
            int size = iVarM17219f.size();
            int size2 = iVarM17219f2.size();
            if (size > 0 && size2 > 0) {
                if (!iVarM17219f.mo17102g()) {
                    iVarM17219f = iVarM17219f.mo17098a(size2 + size);
                }
                iVarM17219f.addAll(iVarM17219f2);
            }
            if (size > 0) {
                iVarM17219f2 = iVarM17219f;
            }
            C3909o1.m17604O(obj, j14, iVarM17219f2);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3881f0
        /* renamed from: e */
        public <L> List<L> mo17216e(Object obj, long j14) {
            C3933z.i iVarM17219f = m17219f(obj, j14);
            if (iVarM17219f.mo17102g()) {
                return iVarM17219f;
            }
            int size = iVarM17219f.size();
            C3933z.i iVarMo17098a = iVarM17219f.mo17098a(size == 0 ? 10 : size * 2);
            C3909o1.m17604O(obj, j14, iVarMo17098a);
            return iVarMo17098a;
        }
    }

    static {
        f21521a = new b();
        f21522b = new c();
    }

    /* renamed from: a */
    public static AbstractC3881f0 m17212a() {
        return f21521a;
    }

    /* renamed from: b */
    public static AbstractC3881f0 m17213b() {
        return f21522b;
    }

    /* renamed from: c */
    public abstract void mo17214c(Object obj, long j14);

    /* renamed from: d */
    public abstract <L> void mo17215d(Object obj, Object obj2, long j14);

    /* renamed from: e */
    public abstract <L> List<L> mo17216e(Object obj, long j14);

    public AbstractC3881f0() {
    }
}
