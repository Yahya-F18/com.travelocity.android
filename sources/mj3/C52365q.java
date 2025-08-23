package mj3;

import ak3.EnumC1254a;
import ij3.AbstractC34818g;
import java.io.Serializable;
import lj3.InterfaceC44145r;

/* compiled from: NullsConstantProvider.java */
/* renamed from: mj3.q */
/* loaded from: classes10.dex */
public class C52365q implements InterfaceC44145r, Serializable {

    /* renamed from: f */
    public static final C52365q f209708f = new C52365q(null);

    /* renamed from: g */
    public static final C52365q f209709g = new C52365q(null);
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public final Object f209710d;

    /* renamed from: e */
    public final EnumC1254a f209711e;

    public C52365q(Object obj) {
        this.f209710d = obj;
        this.f209711e = obj == null ? EnumC1254a.ALWAYS_NULL : EnumC1254a.CONSTANT;
    }

    /* renamed from: a */
    public static C52365q m164703a(Object obj) {
        return obj == null ? f209709g : new C52365q(obj);
    }

    /* renamed from: b */
    public static boolean m164704b(InterfaceC44145r interfaceC44145r) {
        return interfaceC44145r == f209708f;
    }

    /* renamed from: c */
    public static C52365q m164705c() {
        return f209709g;
    }

    /* renamed from: d */
    public static C52365q m164706d() {
        return f209708f;
    }

    @Override // lj3.InterfaceC44145r
    public Object getNullValue(AbstractC34818g abstractC34818g) {
        return this.f209710d;
    }
}
