package com.google.protobuf;

import com.google.protobuf.C19531z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: ListFieldSchema.java */
/* renamed from: com.google.protobuf.i0 */
/* loaded from: classes11.dex */
public abstract class AbstractC19483i0 {

    /* renamed from: a */
    public static final AbstractC19483i0 f64470a;

    /* renamed from: b */
    public static final AbstractC19483i0 f64471b;

    /* compiled from: ListFieldSchema.java */
    /* renamed from: com.google.protobuf.i0$b */
    public static final class b extends AbstractC19483i0 {

        /* renamed from: c */
        public static final Class<?> f64472c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

        public b() {
            super();
        }

        /* renamed from: f */
        public static <E> List<E> m54450f(Object obj, long j14) {
            return (List) C19517t1.m54812G(obj, j14);
        }

        /* renamed from: g */
        public static <L> List<L> m54451g(Object obj, long j14, int i14) {
            List<L> listM54450f = m54450f(obj, j14);
            if (listM54450f.isEmpty()) {
                List<L> c19477g0 = listM54450f instanceof InterfaceC19480h0 ? new C19477g0(i14) : ((listM54450f instanceof InterfaceC19466c1) && (listM54450f instanceof C19531z.i)) ? ((C19531z.i) listM54450f).mo54234a(i14) : new ArrayList<>(i14);
                C19517t1.m54827V(obj, j14, c19477g0);
                return c19477g0;
            }
            if (f64472c.isAssignableFrom(listM54450f.getClass())) {
                ArrayList arrayList = new ArrayList(listM54450f.size() + i14);
                arrayList.addAll(listM54450f);
                C19517t1.m54827V(obj, j14, arrayList);
                return arrayList;
            }
            if (listM54450f instanceof C19514s1) {
                C19477g0 c19477g02 = new C19477g0(listM54450f.size() + i14);
                c19477g02.addAll((C19514s1) listM54450f);
                C19517t1.m54827V(obj, j14, c19477g02);
                return c19477g02;
            }
            if ((listM54450f instanceof InterfaceC19466c1) && (listM54450f instanceof C19531z.i)) {
                C19531z.i iVar = (C19531z.i) listM54450f;
                if (!iVar.mo54176g()) {
                    C19531z.i iVarMo54234a = iVar.mo54234a(listM54450f.size() + i14);
                    C19517t1.m54827V(obj, j14, iVarMo54234a);
                    return iVarMo54234a;
                }
            }
            return listM54450f;
        }

        @Override // com.google.protobuf.AbstractC19483i0
        /* renamed from: c */
        public void mo54447c(Object obj, long j14) {
            Object objUnmodifiableList;
            List list = (List) C19517t1.m54812G(obj, j14);
            if (list instanceof InterfaceC19480h0) {
                objUnmodifiableList = ((InterfaceC19480h0) list).mo54257d();
            } else {
                if (f64472c.isAssignableFrom(list.getClass())) {
                    return;
                }
                if ((list instanceof InterfaceC19466c1) && (list instanceof C19531z.i)) {
                    C19531z.i iVar = (C19531z.i) list;
                    if (iVar.mo54176g()) {
                        iVar.mo54175f();
                        return;
                    }
                    return;
                }
                objUnmodifiableList = Collections.unmodifiableList(list);
            }
            C19517t1.m54827V(obj, j14, objUnmodifiableList);
        }

        @Override // com.google.protobuf.AbstractC19483i0
        /* renamed from: d */
        public <E> void mo54448d(Object obj, Object obj2, long j14) {
            List listM54450f = m54450f(obj2, j14);
            List listM54451g = m54451g(obj, j14, listM54450f.size());
            int size = listM54451g.size();
            int size2 = listM54450f.size();
            if (size > 0 && size2 > 0) {
                listM54451g.addAll(listM54450f);
            }
            if (size > 0) {
                listM54450f = listM54451g;
            }
            C19517t1.m54827V(obj, j14, listM54450f);
        }

        @Override // com.google.protobuf.AbstractC19483i0
        /* renamed from: e */
        public <L> List<L> mo54449e(Object obj, long j14) {
            return m54451g(obj, j14, 10);
        }
    }

    /* compiled from: ListFieldSchema.java */
    /* renamed from: com.google.protobuf.i0$c */
    public static final class c extends AbstractC19483i0 {
        public c() {
            super();
        }

        /* renamed from: f */
        public static <E> C19531z.i<E> m54452f(Object obj, long j14) {
            return (C19531z.i) C19517t1.m54812G(obj, j14);
        }

        @Override // com.google.protobuf.AbstractC19483i0
        /* renamed from: c */
        public void mo54447c(Object obj, long j14) {
            m54452f(obj, j14).mo54175f();
        }

        @Override // com.google.protobuf.AbstractC19483i0
        /* renamed from: d */
        public <E> void mo54448d(Object obj, Object obj2, long j14) {
            C19531z.i iVarM54452f = m54452f(obj, j14);
            C19531z.i iVarM54452f2 = m54452f(obj2, j14);
            int size = iVarM54452f.size();
            int size2 = iVarM54452f2.size();
            if (size > 0 && size2 > 0) {
                if (!iVarM54452f.mo54176g()) {
                    iVarM54452f = iVarM54452f.mo54234a(size2 + size);
                }
                iVarM54452f.addAll(iVarM54452f2);
            }
            if (size > 0) {
                iVarM54452f2 = iVarM54452f;
            }
            C19517t1.m54827V(obj, j14, iVarM54452f2);
        }

        @Override // com.google.protobuf.AbstractC19483i0
        /* renamed from: e */
        public <L> List<L> mo54449e(Object obj, long j14) {
            C19531z.i iVarM54452f = m54452f(obj, j14);
            if (iVarM54452f.mo54176g()) {
                return iVarM54452f;
            }
            int size = iVarM54452f.size();
            C19531z.i iVarMo54234a = iVarM54452f.mo54234a(size == 0 ? 10 : size * 2);
            C19517t1.m54827V(obj, j14, iVarMo54234a);
            return iVarMo54234a;
        }
    }

    static {
        f64470a = new b();
        f64471b = new c();
    }

    /* renamed from: a */
    public static AbstractC19483i0 m54445a() {
        return f64470a;
    }

    /* renamed from: b */
    public static AbstractC19483i0 m54446b() {
        return f64471b;
    }

    /* renamed from: c */
    public abstract void mo54447c(Object obj, long j14);

    /* renamed from: d */
    public abstract <L> void mo54448d(Object obj, Object obj2, long j14);

    /* renamed from: e */
    public abstract <L> List<L> mo54449e(Object obj, long j14);

    public AbstractC19483i0() {
    }
}
