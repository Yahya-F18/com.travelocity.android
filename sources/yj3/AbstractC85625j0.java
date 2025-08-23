package yj3;

import aj3.InterfaceC1146k;
import aj3.InterfaceC1160r;
import ak3.C1263h;
import ak3.InterfaceC1265j;
import bj3.AbstractC6655f;
import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34812a0;
import ij3.AbstractC34813b;
import ij3.AbstractC34821j;
import ij3.AbstractC34825n;
import ij3.EnumC34837z;
import ij3.InterfaceC34815d;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Map;
import pj3.AbstractC60351j;
import wj3.InterfaceC79585m;

/* compiled from: StdSerializer.java */
/* renamed from: yj3.j0 */
/* loaded from: classes10.dex */
public abstract class AbstractC85625j0<T> extends AbstractC34825n<T> implements Serializable {

    /* renamed from: e */
    public static final Object f353205e = new Object();
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public final Class<T> f353206d;

    public AbstractC85625j0(Class<T> cls) {
        this.f353206d = cls;
    }

    /* renamed from: j */
    public static final boolean m268984j(Object obj, Object obj2) {
        return (obj == null || obj2 == null) ? false : true;
    }

    /* renamed from: l */
    public static final boolean m268985l(Collection<?> collection) {
        return (collection == null || collection.isEmpty()) ? false : true;
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: c */
    public Class<T> mo104078c() {
        return this.f353206d;
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: f */
    public abstract void mo74322f(T t14, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException;

    /* renamed from: m */
    public AbstractC34825n<?> m268986m(AbstractC34812a0 abstractC34812a0, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        Object objMo103823g;
        if (interfaceC34815d == null) {
            return null;
        }
        AbstractC60351j abstractC60351jMo103893a = interfaceC34815d.mo103893a();
        AbstractC34813b abstractC34813bM103748Y = abstractC34812a0.m103748Y();
        if (abstractC60351jMo103893a == null || (objMo103823g = abstractC34813bM103748Y.mo103823g(abstractC60351jMo103893a)) == null) {
            return null;
        }
        return abstractC34812a0.mo103778v0(abstractC60351jMo103893a, objMo103823g);
    }

    /* renamed from: n */
    public AbstractC34825n<?> m268987n(AbstractC34812a0 abstractC34812a0, InterfaceC34815d interfaceC34815d, AbstractC34825n<?> abstractC34825n) throws JsonMappingException {
        Object obj = f353205e;
        Map identityHashMap = (Map) abstractC34812a0.m103749Z(obj);
        if (identityHashMap == null) {
            identityHashMap = new IdentityHashMap();
            abstractC34812a0.m103780w0(obj, identityHashMap);
        } else if (identityHashMap.get(interfaceC34815d) != null) {
            return abstractC34825n;
        }
        identityHashMap.put(interfaceC34815d, Boolean.TRUE);
        try {
            AbstractC34825n<?> abstractC34825nM268988o = m268988o(abstractC34812a0, interfaceC34815d, abstractC34825n);
            return abstractC34825nM268988o != null ? abstractC34812a0.m103760k0(abstractC34825nM268988o, interfaceC34815d) : abstractC34825n;
        } finally {
            identityHashMap.remove(interfaceC34815d);
        }
    }

    @Deprecated
    /* renamed from: o */
    public AbstractC34825n<?> m268988o(AbstractC34812a0 abstractC34812a0, InterfaceC34815d interfaceC34815d, AbstractC34825n<?> abstractC34825n) throws JsonMappingException {
        AbstractC60351j abstractC60351jMo103893a;
        Object objMo103805U;
        AbstractC34813b abstractC34813bM103748Y = abstractC34812a0.m103748Y();
        if (!m268984j(abstractC34813bM103748Y, interfaceC34815d) || (abstractC60351jMo103893a = interfaceC34815d.mo103893a()) == null || (objMo103805U = abstractC34813bM103748Y.mo103805U(abstractC60351jMo103893a)) == null) {
            return abstractC34825n;
        }
        InterfaceC1265j<Object, Object> interfaceC1265jM103907j = abstractC34812a0.m103907j(interfaceC34815d.mo103893a(), objMo103805U);
        AbstractC34821j abstractC34821jMo3936a = interfaceC1265jM103907j.mo3936a(abstractC34812a0.mo103763m());
        if (abstractC34825n == null && !abstractC34821jMo3936a.m104027J()) {
            abstractC34825n = abstractC34812a0.m103743T(abstractC34821jMo3936a);
        }
        return new C85615e0(interfaceC1265jM103907j, abstractC34821jMo3936a, abstractC34825n);
    }

    /* renamed from: p */
    public Boolean m268989p(AbstractC34812a0 abstractC34812a0, InterfaceC34815d interfaceC34815d, Class<?> cls, InterfaceC1146k.a aVar) {
        InterfaceC1146k.d dVarM268990q = m268990q(abstractC34812a0, interfaceC34815d, cls);
        if (dVarM268990q != null) {
            return dVarM268990q.m3657e(aVar);
        }
        return null;
    }

    /* renamed from: q */
    public InterfaceC1146k.d m268990q(AbstractC34812a0 abstractC34812a0, InterfaceC34815d interfaceC34815d, Class<?> cls) {
        return interfaceC34815d != null ? interfaceC34815d.mo103895i(abstractC34812a0.mo103761l(), cls) : abstractC34812a0.m103752c0(cls);
    }

    /* renamed from: r */
    public InterfaceC1160r.b m268991r(AbstractC34812a0 abstractC34812a0, InterfaceC34815d interfaceC34815d, Class<?> cls) {
        return interfaceC34815d != null ? interfaceC34815d.mo103894b(abstractC34812a0.mo103761l(), cls) : abstractC34812a0.m103753d0(cls);
    }

    /* renamed from: s */
    public InterfaceC79585m m268992s(AbstractC34812a0 abstractC34812a0, Object obj, Object obj2) throws JsonMappingException {
        abstractC34812a0.m103754e0();
        return (InterfaceC79585m) abstractC34812a0.m103910r(mo104078c(), "Cannot resolve PropertyFilter with id '" + obj + "'; no FilterProvider configured");
    }

    /* renamed from: t */
    public boolean m268993t(AbstractC34825n<?> abstractC34825n) {
        return C1263h.m3868O(abstractC34825n);
    }

    /* renamed from: u */
    public void m268994u(AbstractC34812a0 abstractC34812a0, Throwable th4, Object obj, int i14) throws IOException {
        while ((th4 instanceof InvocationTargetException) && th4.getCause() != null) {
            th4 = th4.getCause();
        }
        C1263h.m3895h0(th4);
        boolean z14 = abstractC34812a0 == null || abstractC34812a0.m103767o0(EnumC34837z.WRAP_EXCEPTIONS);
        if (th4 instanceof IOException) {
            if (!z14 || !(th4 instanceof JacksonException)) {
                throw ((IOException) th4);
            }
        } else if (!z14) {
            C1263h.m3899j0(th4);
        }
        throw JsonMappingException.m49480s(th4, obj, i14);
    }

    /* renamed from: v */
    public void m268995v(AbstractC34812a0 abstractC34812a0, Throwable th4, Object obj, String str) throws IOException {
        while ((th4 instanceof InvocationTargetException) && th4.getCause() != null) {
            th4 = th4.getCause();
        }
        C1263h.m3895h0(th4);
        boolean z14 = abstractC34812a0 == null || abstractC34812a0.m103767o0(EnumC34837z.WRAP_EXCEPTIONS);
        if (th4 instanceof IOException) {
            if (!z14 || !(th4 instanceof JacksonException)) {
                throw ((IOException) th4);
            }
        } else if (!z14) {
            C1263h.m3899j0(th4);
        }
        throw JsonMappingException.m49481t(th4, obj, str);
    }

    public AbstractC85625j0(AbstractC34821j abstractC34821j) {
        this.f353206d = (Class<T>) abstractC34821j.m104054r();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC85625j0(Class<?> cls, boolean z14) {
        this.f353206d = cls;
    }

    public AbstractC85625j0(AbstractC85625j0<?> abstractC85625j0) {
        this.f353206d = (Class<T>) abstractC85625j0.f353206d;
    }
}
