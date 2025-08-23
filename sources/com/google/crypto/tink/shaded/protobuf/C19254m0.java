package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.C19245j0;
import java.util.Map;

/* compiled from: MapFieldSchemaLite.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.m0 */
/* loaded from: classes10.dex */
public class C19254m0 implements InterfaceC19251l0 {
    /* renamed from: i */
    public static <K, V> int m52895i(int i14, Object obj, Object obj2) {
        C19248k0 c19248k0 = (C19248k0) obj;
        C19245j0 c19245j0 = (C19245j0) obj2;
        int iM52784a = 0;
        if (c19248k0.isEmpty()) {
            return 0;
        }
        for (Map.Entry<K, V> entry : c19248k0.entrySet()) {
            iM52784a += c19245j0.m52784a(i14, entry.getKey(), entry.getValue());
        }
        return iM52784a;
    }

    /* renamed from: j */
    public static <K, V> C19248k0<K, V> m52896j(Object obj, Object obj2) {
        C19248k0<K, V> c19248k0M52806p = (C19248k0) obj;
        C19248k0<K, V> c19248k0 = (C19248k0) obj2;
        if (!c19248k0.isEmpty()) {
            if (!c19248k0M52806p.m52803j()) {
                c19248k0M52806p = c19248k0M52806p.m52806p();
            }
            c19248k0M52806p.m52805o(c19248k0);
        }
        return c19248k0M52806p;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19251l0
    /* renamed from: a */
    public Object mo52855a(Object obj, Object obj2) {
        return m52896j(obj, obj2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19251l0
    /* renamed from: b */
    public C19245j0.a<?, ?> mo52856b(Object obj) {
        ((C19245j0) obj).m52785c();
        return null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19251l0
    /* renamed from: c */
    public Object mo52857c(Object obj) {
        ((C19248k0) obj).m52804n();
        return obj;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19251l0
    /* renamed from: d */
    public int mo52858d(int i14, Object obj, Object obj2) {
        return m52895i(i14, obj, obj2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19251l0
    /* renamed from: e */
    public Map<?, ?> mo52859e(Object obj) {
        return (C19248k0) obj;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19251l0
    /* renamed from: f */
    public Object mo52860f(Object obj) {
        return C19248k0.m52799e().m52806p();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19251l0
    /* renamed from: g */
    public Map<?, ?> mo52861g(Object obj) {
        return (C19248k0) obj;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19251l0
    /* renamed from: h */
    public boolean mo52862h(Object obj) {
        return !((C19248k0) obj).m52803j();
    }
}
