package com.google.protobuf;

import com.google.protobuf.C19492l0;
import java.util.Map;

/* compiled from: MapFieldSchemaLite.java */
/* renamed from: com.google.protobuf.o0 */
/* loaded from: classes11.dex */
public class C19501o0 implements InterfaceC19498n0 {
    /* renamed from: i */
    public static <K, V> int m54686i(int i14, Object obj, Object obj2) {
        C19495m0 c19495m0 = (C19495m0) obj;
        C19492l0 c19492l0 = (C19492l0) obj2;
        int iM54572a = 0;
        if (c19495m0.isEmpty()) {
            return 0;
        }
        for (Map.Entry<K, V> entry : c19495m0.entrySet()) {
            iM54572a += c19492l0.m54572a(i14, entry.getKey(), entry.getValue());
        }
        return iM54572a;
    }

    /* renamed from: j */
    public static <K, V> C19495m0<K, V> m54687j(Object obj, Object obj2) {
        C19495m0<K, V> c19495m0M54641p = (C19495m0) obj;
        C19495m0<K, V> c19495m0 = (C19495m0) obj2;
        if (!c19495m0.isEmpty()) {
            if (!c19495m0M54641p.m54638j()) {
                c19495m0M54641p = c19495m0M54641p.m54641p();
            }
            c19495m0M54641p.m54640o(c19495m0);
        }
        return c19495m0M54641p;
    }

    @Override // com.google.protobuf.InterfaceC19498n0
    /* renamed from: a */
    public Object mo54674a(Object obj, Object obj2) {
        return m54687j(obj, obj2);
    }

    @Override // com.google.protobuf.InterfaceC19498n0
    /* renamed from: b */
    public C19492l0.a<?, ?> mo54675b(Object obj) {
        return ((C19492l0) obj).m54573c();
    }

    @Override // com.google.protobuf.InterfaceC19498n0
    /* renamed from: c */
    public Object mo54676c(Object obj) {
        ((C19495m0) obj).m54639n();
        return obj;
    }

    @Override // com.google.protobuf.InterfaceC19498n0
    /* renamed from: d */
    public int mo54677d(int i14, Object obj, Object obj2) {
        return m54686i(i14, obj, obj2);
    }

    @Override // com.google.protobuf.InterfaceC19498n0
    /* renamed from: e */
    public Map<?, ?> mo54678e(Object obj) {
        return (C19495m0) obj;
    }

    @Override // com.google.protobuf.InterfaceC19498n0
    /* renamed from: f */
    public Object mo54679f(Object obj) {
        return C19495m0.m54634e().m54641p();
    }

    @Override // com.google.protobuf.InterfaceC19498n0
    /* renamed from: g */
    public Map<?, ?> mo54680g(Object obj) {
        return (C19495m0) obj;
    }

    @Override // com.google.protobuf.InterfaceC19498n0
    /* renamed from: h */
    public boolean mo54681h(Object obj) {
        return !((C19495m0) obj).m54638j();
    }
}
