package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.C3890i0;
import java.util.Map;

/* compiled from: MapFieldSchemaLite.java */
/* renamed from: androidx.datastore.preferences.protobuf.l0 */
/* loaded from: classes.dex */
public class C3899l0 implements InterfaceC3896k0 {
    /* renamed from: i */
    public static <K, V> int m17539i(int i14, Object obj, Object obj2) {
        C3893j0 c3893j0 = (C3893j0) obj;
        C3890i0 c3890i0 = (C3890i0) obj2;
        int iM17423a = 0;
        if (c3893j0.isEmpty()) {
            return 0;
        }
        for (Map.Entry<K, V> entry : c3893j0.entrySet()) {
            iM17423a += c3890i0.m17423a(i14, entry.getKey(), entry.getValue());
        }
        return iM17423a;
    }

    /* renamed from: j */
    public static <K, V> C3893j0<K, V> m17540j(Object obj, Object obj2) {
        C3893j0<K, V> c3893j0M17446p = (C3893j0) obj;
        C3893j0<K, V> c3893j0 = (C3893j0) obj2;
        if (!c3893j0.isEmpty()) {
            if (!c3893j0M17446p.m17443j()) {
                c3893j0M17446p = c3893j0M17446p.m17446p();
            }
            c3893j0M17446p.m17445o(c3893j0);
        }
        return c3893j0M17446p;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3896k0
    /* renamed from: a */
    public Object mo17499a(Object obj, Object obj2) {
        return m17540j(obj, obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3896k0
    /* renamed from: b */
    public C3890i0.a<?, ?> mo17500b(Object obj) {
        return ((C3890i0) obj).m17424c();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3896k0
    /* renamed from: c */
    public Object mo17501c(Object obj) {
        ((C3893j0) obj).m17444n();
        return obj;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3896k0
    /* renamed from: d */
    public int mo17502d(int i14, Object obj, Object obj2) {
        return m17539i(i14, obj, obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3896k0
    /* renamed from: e */
    public Map<?, ?> mo17503e(Object obj) {
        return (C3893j0) obj;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3896k0
    /* renamed from: f */
    public Object mo17504f(Object obj) {
        return C3893j0.m17439e().m17446p();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3896k0
    /* renamed from: g */
    public Map<?, ?> mo17505g(Object obj) {
        return (C3893j0) obj;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3896k0
    /* renamed from: h */
    public boolean mo17506h(Object obj) {
        return !((C3893j0) obj).m17443j();
    }
}
