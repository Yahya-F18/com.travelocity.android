package pj3;

import ak3.C1263h;
import ij3.AbstractC34814c;
import ij3.AbstractC34821j;
import ij3.AbstractC34823l;
import ij3.C34817f;
import ij3.C34836y;
import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import kj3.AbstractC40607m;
import pj3.AbstractC60363u;
import zj3.C87925l;

/* compiled from: BasicClassIntrospector.java */
/* renamed from: pj3.s */
/* loaded from: classes10.dex */
public class C60361s extends AbstractC60363u implements Serializable {

    /* renamed from: d */
    public static final Class<?> f240060d = Object.class;

    /* renamed from: e */
    public static final Class<?> f240061e = String.class;

    /* renamed from: f */
    public static final Class<?> f240062f = AbstractC34823l.class;

    /* renamed from: g */
    public static final C60360r f240063g = C60360r.m188539J(null, C87925l.m276560c0(String.class), C60341e.m188364h(String.class));

    /* renamed from: h */
    public static final C60360r f240064h;

    /* renamed from: i */
    public static final C60360r f240065i;

    /* renamed from: j */
    public static final C60360r f240066j;

    /* renamed from: k */
    public static final C60360r f240067k;
    private static final long serialVersionUID = 2;

    static {
        Class cls = Boolean.TYPE;
        f240064h = C60360r.m188539J(null, C87925l.m276560c0(cls), C60341e.m188364h(cls));
        Class cls2 = Integer.TYPE;
        f240065i = C60360r.m188539J(null, C87925l.m276560c0(cls2), C60341e.m188364h(cls2));
        Class cls3 = Long.TYPE;
        f240066j = C60360r.m188539J(null, C87925l.m276560c0(cls3), C60341e.m188364h(cls3));
        f240067k = C60360r.m188539J(null, C87925l.m276560c0(Object.class), C60341e.m188364h(Object.class));
    }

    /* renamed from: f */
    public C60360r m188554f(AbstractC40607m<?> abstractC40607m, AbstractC34821j abstractC34821j) {
        if (m188556h(abstractC34821j)) {
            return C60360r.m188539J(abstractC40607m, abstractC34821j, m188557i(abstractC40607m, abstractC34821j, abstractC40607m));
        }
        return null;
    }

    /* renamed from: g */
    public C60360r m188555g(AbstractC40607m<?> abstractC40607m, AbstractC34821j abstractC34821j) {
        Class<?> clsM104054r = abstractC34821j.m104054r();
        if (clsM104054r.isPrimitive()) {
            if (clsM104054r == Integer.TYPE) {
                return f240065i;
            }
            if (clsM104054r == Long.TYPE) {
                return f240066j;
            }
            if (clsM104054r == Boolean.TYPE) {
                return f240064h;
            }
            return null;
        }
        if (!C1263h.m3866M(clsM104054r)) {
            if (f240062f.isAssignableFrom(clsM104054r)) {
                return C60360r.m188539J(abstractC40607m, abstractC34821j, C60341e.m188364h(clsM104054r));
            }
            return null;
        }
        if (clsM104054r == f240060d) {
            return f240067k;
        }
        if (clsM104054r == f240061e) {
            return f240063g;
        }
        if (clsM104054r == Integer.class) {
            return f240065i;
        }
        if (clsM104054r == Long.class) {
            return f240066j;
        }
        if (clsM104054r == Boolean.class) {
            return f240064h;
        }
        return null;
    }

    /* renamed from: h */
    public boolean m188556h(AbstractC34821j abstractC34821j) {
        if (abstractC34821j.mo104022E() && !abstractC34821j.mo104019B()) {
            Class<?> clsM104054r = abstractC34821j.m104054r();
            if (C1263h.m3866M(clsM104054r) && (Collection.class.isAssignableFrom(clsM104054r) || Map.class.isAssignableFrom(clsM104054r))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: i */
    public C60339d m188557i(AbstractC40607m<?> abstractC40607m, AbstractC34821j abstractC34821j, AbstractC60363u.a aVar) {
        return C60341e.m188365i(abstractC40607m, abstractC34821j, aVar);
    }

    /* renamed from: j */
    public C60340d0 m188558j(AbstractC40607m<?> abstractC40607m, AbstractC34821j abstractC34821j, AbstractC60363u.a aVar, boolean z14) {
        C60339d c60339dM188557i = m188557i(abstractC40607m, abstractC34821j, aVar);
        return m188560m(abstractC40607m, c60339dM188557i, abstractC34821j, z14, abstractC34821j.m104030M() ? abstractC40607m.m121996f().mo188285c(abstractC40607m, c60339dM188557i) : abstractC40607m.m121996f().mo188284b(abstractC40607m, c60339dM188557i));
    }

    /* renamed from: l */
    public C60340d0 m188559l(AbstractC40607m<?> abstractC40607m, AbstractC34821j abstractC34821j, AbstractC60363u.a aVar, AbstractC34814c abstractC34814c, boolean z14) {
        C60339d c60339dM188557i = m188557i(abstractC40607m, abstractC34821j, aVar);
        return m188560m(abstractC40607m, c60339dM188557i, abstractC34821j, z14, abstractC40607m.m121996f().mo188283a(abstractC40607m, c60339dM188557i, abstractC34814c));
    }

    /* renamed from: m */
    public C60340d0 m188560m(AbstractC40607m<?> abstractC40607m, C60339d c60339d, AbstractC34821j abstractC34821j, boolean z14, AbstractC60333a abstractC60333a) {
        return new C60340d0(abstractC40607m, z14, abstractC34821j, c60339d, abstractC60333a);
    }

    @Override // pj3.AbstractC60363u
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public C60360r mo188549a(AbstractC40607m<?> abstractC40607m, AbstractC34821j abstractC34821j, AbstractC60363u.a aVar) {
        C60360r c60360rM188555g = m188555g(abstractC40607m, abstractC34821j);
        return c60360rM188555g == null ? C60360r.m188539J(abstractC40607m, abstractC34821j, m188557i(abstractC40607m, abstractC34821j, aVar)) : c60360rM188555g;
    }

    @Override // pj3.AbstractC60363u
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public C60360r mo188550b(C34817f c34817f, AbstractC34821j abstractC34821j, AbstractC60363u.a aVar) {
        C60360r c60360rM188555g = m188555g(c34817f, abstractC34821j);
        return (c60360rM188555g == null && (c60360rM188555g = m188554f(c34817f, abstractC34821j)) == null) ? C60360r.m188538I(m188558j(c34817f, abstractC34821j, aVar, false)) : c60360rM188555g;
    }

    @Override // pj3.AbstractC60363u
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public C60360r mo188551c(C34817f c34817f, AbstractC34821j abstractC34821j, AbstractC60363u.a aVar) {
        C60360r c60360rM188555g = m188555g(c34817f, abstractC34821j);
        return (c60360rM188555g == null && (c60360rM188555g = m188554f(c34817f, abstractC34821j)) == null) ? C60360r.m188538I(m188558j(c34817f, abstractC34821j, aVar, false)) : c60360rM188555g;
    }

    @Override // pj3.AbstractC60363u
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public C60360r mo188552d(C34817f c34817f, AbstractC34821j abstractC34821j, AbstractC60363u.a aVar, AbstractC34814c abstractC34814c) {
        return C60360r.m188538I(m188559l(c34817f, abstractC34821j, aVar, abstractC34814c, false));
    }

    @Override // pj3.AbstractC60363u
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public C60360r mo188553e(C34836y c34836y, AbstractC34821j abstractC34821j, AbstractC60363u.a aVar) {
        C60360r c60360rM188555g = m188555g(c34836y, abstractC34821j);
        return (c60360rM188555g == null && (c60360rM188555g = m188554f(c34836y, abstractC34821j)) == null) ? C60360r.m188540K(m188558j(c34836y, abstractC34821j, aVar, true)) : c60360rM188555g;
    }
}
