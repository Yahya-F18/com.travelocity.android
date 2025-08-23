package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.C19218a0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: ListFieldSchema.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.g0 */
/* loaded from: classes10.dex */
public abstract class AbstractC19236g0 {

    /* renamed from: a */
    public static final AbstractC19236g0 f63497a;

    /* renamed from: b */
    public static final AbstractC19236g0 f63498b;

    /* compiled from: ListFieldSchema.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.g0$b */
    public static final class b extends AbstractC19236g0 {

        /* renamed from: c */
        public static final Class<?> f63499c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

        public b() {
            super();
        }

        /* renamed from: f */
        public static <E> List<E> m52599f(Object obj, long j14) {
            return (List) C19264p1.m52945A(obj, j14);
        }

        /* renamed from: g */
        public static <L> List<L> m52600g(Object obj, long j14, int i14) {
            List<L> listM52599f = m52599f(obj, j14);
            if (listM52599f.isEmpty()) {
                List<L> c19230e0 = listM52599f instanceof InterfaceC19233f0 ? new C19230e0(i14) : ((listM52599f instanceof InterfaceC19287z0) && (listM52599f instanceof C19218a0.i)) ? ((C19218a0.i) listM52599f).mo52422a(i14) : new ArrayList<>(i14);
                C19264p1.m52959O(obj, j14, c19230e0);
                return c19230e0;
            }
            if (f63499c.isAssignableFrom(listM52599f.getClass())) {
                ArrayList arrayList = new ArrayList(listM52599f.size() + i14);
                arrayList.addAll(listM52599f);
                C19264p1.m52959O(obj, j14, arrayList);
                return arrayList;
            }
            if (listM52599f instanceof C19261o1) {
                C19230e0 c19230e02 = new C19230e0(listM52599f.size() + i14);
                c19230e02.addAll((C19261o1) listM52599f);
                C19264p1.m52959O(obj, j14, c19230e02);
                return c19230e02;
            }
            if ((listM52599f instanceof InterfaceC19287z0) && (listM52599f instanceof C19218a0.i)) {
                C19218a0.i iVar = (C19218a0.i) listM52599f;
                if (!iVar.mo52424g()) {
                    C19218a0.i iVarMo52422a = iVar.mo52422a(listM52599f.size() + i14);
                    C19264p1.m52959O(obj, j14, iVarMo52422a);
                    return iVarMo52422a;
                }
            }
            return listM52599f;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19236g0
        /* renamed from: c */
        public void mo52596c(Object obj, long j14) {
            Object objUnmodifiableList;
            List list = (List) C19264p1.m52945A(obj, j14);
            if (list instanceof InterfaceC19233f0) {
                objUnmodifiableList = ((InterfaceC19233f0) list).mo52500d();
            } else {
                if (f63499c.isAssignableFrom(list.getClass())) {
                    return;
                }
                if ((list instanceof InterfaceC19287z0) && (list instanceof C19218a0.i)) {
                    C19218a0.i iVar = (C19218a0.i) list;
                    if (iVar.mo52424g()) {
                        iVar.mo52423f();
                        return;
                    }
                    return;
                }
                objUnmodifiableList = Collections.unmodifiableList(list);
            }
            C19264p1.m52959O(obj, j14, objUnmodifiableList);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19236g0
        /* renamed from: d */
        public <E> void mo52597d(Object obj, Object obj2, long j14) {
            List listM52599f = m52599f(obj2, j14);
            List listM52600g = m52600g(obj, j14, listM52599f.size());
            int size = listM52600g.size();
            int size2 = listM52599f.size();
            if (size > 0 && size2 > 0) {
                listM52600g.addAll(listM52599f);
            }
            if (size > 0) {
                listM52599f = listM52600g;
            }
            C19264p1.m52959O(obj, j14, listM52599f);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19236g0
        /* renamed from: e */
        public <L> List<L> mo52598e(Object obj, long j14) {
            return m52600g(obj, j14, 10);
        }
    }

    /* compiled from: ListFieldSchema.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.g0$c */
    public static final class c extends AbstractC19236g0 {
        public c() {
            super();
        }

        /* renamed from: f */
        public static <E> C19218a0.i<E> m52601f(Object obj, long j14) {
            return (C19218a0.i) C19264p1.m52945A(obj, j14);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19236g0
        /* renamed from: c */
        public void mo52596c(Object obj, long j14) {
            m52601f(obj, j14).mo52423f();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19236g0
        /* renamed from: d */
        public <E> void mo52597d(Object obj, Object obj2, long j14) {
            C19218a0.i iVarM52601f = m52601f(obj, j14);
            C19218a0.i iVarM52601f2 = m52601f(obj2, j14);
            int size = iVarM52601f.size();
            int size2 = iVarM52601f2.size();
            if (size > 0 && size2 > 0) {
                if (!iVarM52601f.mo52424g()) {
                    iVarM52601f = iVarM52601f.mo52422a(size2 + size);
                }
                iVarM52601f.addAll(iVarM52601f2);
            }
            if (size > 0) {
                iVarM52601f2 = iVarM52601f;
            }
            C19264p1.m52959O(obj, j14, iVarM52601f2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19236g0
        /* renamed from: e */
        public <L> List<L> mo52598e(Object obj, long j14) {
            C19218a0.i iVarM52601f = m52601f(obj, j14);
            if (iVarM52601f.mo52424g()) {
                return iVarM52601f;
            }
            int size = iVarM52601f.size();
            C19218a0.i iVarMo52422a = iVarM52601f.mo52422a(size == 0 ? 10 : size * 2);
            C19264p1.m52959O(obj, j14, iVarMo52422a);
            return iVarMo52422a;
        }
    }

    static {
        f63497a = new b();
        f63498b = new c();
    }

    /* renamed from: a */
    public static AbstractC19236g0 m52594a() {
        return f63497a;
    }

    /* renamed from: b */
    public static AbstractC19236g0 m52595b() {
        return f63498b;
    }

    /* renamed from: c */
    public abstract void mo52596c(Object obj, long j14);

    /* renamed from: d */
    public abstract <L> void mo52597d(Object obj, Object obj2, long j14);

    /* renamed from: e */
    public abstract <L> List<L> mo52598e(Object obj, long j14);

    public AbstractC19236g0() {
    }
}
