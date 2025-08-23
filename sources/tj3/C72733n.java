package tj3;

import ij3.AbstractC34813b;
import ij3.AbstractC34821j;
import java.io.Serializable;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kj3.AbstractC40607m;
import pj3.AbstractC60351j;
import pj3.C60339d;
import pj3.C60341e;
import sj3.AbstractC68908d;
import sj3.C68906b;

/* compiled from: StdSubtypeResolver.java */
/* renamed from: tj3.n */
/* loaded from: classes10.dex */
public class C72733n extends AbstractC68908d implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public LinkedHashSet<C68906b> f293633d;

    @Override // sj3.AbstractC68908d
    /* renamed from: a */
    public Collection<C68906b> mo215287a(AbstractC40607m<?> abstractC40607m, C60339d c60339d) {
        C72733n c72733n;
        AbstractC40607m<?> abstractC40607m2;
        AbstractC34813b abstractC34813bM121997g = abstractC40607m.m121997g();
        HashMap<C68906b, C68906b> map = new HashMap<>();
        if (this.f293633d != null) {
            Class<?> clsMo188296e = c60339d.mo188296e();
            Iterator<C68906b> it = this.f293633d.iterator();
            while (it.hasNext()) {
                C68906b next = it.next();
                if (clsMo188296e.isAssignableFrom(next.m215284b())) {
                    c72733n = this;
                    abstractC40607m2 = abstractC40607m;
                    c72733n.m229092f(C60341e.m188366m(abstractC40607m, next.m215284b()), next, abstractC40607m2, abstractC34813bM121997g, map);
                } else {
                    c72733n = this;
                    abstractC40607m2 = abstractC40607m;
                }
                this = c72733n;
                abstractC40607m = abstractC40607m2;
            }
        }
        this.m229092f(c60339d, new C68906b(c60339d.mo188296e(), null), abstractC40607m, abstractC34813bM121997g, map);
        return new ArrayList(map.values());
    }

    @Override // sj3.AbstractC68908d
    /* renamed from: b */
    public Collection<C68906b> mo215288b(AbstractC40607m<?> abstractC40607m, AbstractC60351j abstractC60351j, AbstractC34821j abstractC34821j) {
        Class<?> clsMo188296e;
        List<C68906b> listMo103814b0;
        C72733n c72733n;
        AbstractC40607m<?> abstractC40607m2;
        AbstractC34813b abstractC34813bM121997g = abstractC40607m.m121997g();
        if (abstractC34821j != null) {
            clsMo188296e = abstractC34821j.m104054r();
        } else {
            if (abstractC60351j == null) {
                throw new IllegalArgumentException("Both property and base type are nulls");
            }
            clsMo188296e = abstractC60351j.mo188296e();
        }
        HashMap<C68906b, C68906b> map = new HashMap<>();
        LinkedHashSet<C68906b> linkedHashSet = this.f293633d;
        if (linkedHashSet != null) {
            Iterator<C68906b> it = linkedHashSet.iterator();
            while (it.hasNext()) {
                C68906b next = it.next();
                if (clsMo188296e.isAssignableFrom(next.m215284b())) {
                    c72733n = this;
                    abstractC40607m2 = abstractC40607m;
                    c72733n.m229092f(C60341e.m188366m(abstractC40607m, next.m215284b()), next, abstractC40607m2, abstractC34813bM121997g, map);
                } else {
                    c72733n = this;
                    abstractC40607m2 = abstractC40607m;
                }
                this = c72733n;
                abstractC40607m = abstractC40607m2;
            }
        }
        C72733n c72733n2 = this;
        AbstractC40607m<?> abstractC40607m3 = abstractC40607m;
        if (abstractC60351j != null && (listMo103814b0 = abstractC34813bM121997g.mo103814b0(abstractC60351j)) != null) {
            for (C68906b c68906b : listMo103814b0) {
                c72733n2.m229092f(C60341e.m188366m(abstractC40607m3, c68906b.m215284b()), c68906b, abstractC40607m3, abstractC34813bM121997g, map);
            }
        }
        c72733n2.m229092f(C60341e.m188366m(abstractC40607m3, clsMo188296e), new C68906b(clsMo188296e, null), abstractC40607m3, abstractC34813bM121997g, map);
        return new ArrayList(map.values());
    }

    @Override // sj3.AbstractC68908d
    /* renamed from: c */
    public Collection<C68906b> mo215289c(AbstractC40607m<?> abstractC40607m, C60339d c60339d) {
        Class<?> clsMo188296e = c60339d.mo188296e();
        HashSet hashSet = new HashSet();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        m229093g(c60339d, new C68906b(clsMo188296e, null), abstractC40607m, hashSet, linkedHashMap);
        LinkedHashSet<C68906b> linkedHashSet = this.f293633d;
        if (linkedHashSet != null) {
            Iterator<C68906b> it = linkedHashSet.iterator();
            while (it.hasNext()) {
                C68906b next = it.next();
                if (clsMo188296e.isAssignableFrom(next.m215284b())) {
                    m229093g(C60341e.m188366m(abstractC40607m, next.m215284b()), next, abstractC40607m, hashSet, linkedHashMap);
                }
            }
        }
        return m229094h(clsMo188296e, hashSet, linkedHashMap);
    }

    @Override // sj3.AbstractC68908d
    /* renamed from: d */
    public Collection<C68906b> mo215290d(AbstractC40607m<?> abstractC40607m, AbstractC60351j abstractC60351j, AbstractC34821j abstractC34821j) {
        List<C68906b> listMo103814b0;
        AbstractC34813b abstractC34813bM121997g = abstractC40607m.m121997g();
        Class<?> clsM104054r = abstractC34821j.m104054r();
        HashSet hashSet = new HashSet();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        m229093g(C60341e.m188366m(abstractC40607m, clsM104054r), new C68906b(clsM104054r, null), abstractC40607m, hashSet, linkedHashMap);
        if (abstractC60351j != null && (listMo103814b0 = abstractC34813bM121997g.mo103814b0(abstractC60351j)) != null) {
            for (C68906b c68906b : listMo103814b0) {
                m229093g(C60341e.m188366m(abstractC40607m, c68906b.m215284b()), c68906b, abstractC40607m, hashSet, linkedHashMap);
            }
        }
        LinkedHashSet<C68906b> linkedHashSet = this.f293633d;
        if (linkedHashSet != null) {
            Iterator<C68906b> it = linkedHashSet.iterator();
            while (it.hasNext()) {
                C68906b next = it.next();
                if (clsM104054r.isAssignableFrom(next.m215284b())) {
                    m229093g(C60341e.m188366m(abstractC40607m, next.m215284b()), next, abstractC40607m, hashSet, linkedHashMap);
                }
            }
        }
        return m229094h(clsM104054r, hashSet, linkedHashMap);
    }

    @Override // sj3.AbstractC68908d
    /* renamed from: e */
    public void mo215291e(C68906b... c68906bArr) {
        if (this.f293633d == null) {
            this.f293633d = new LinkedHashSet<>();
        }
        for (C68906b c68906b : c68906bArr) {
            this.f293633d.add(c68906b);
        }
    }

    /* renamed from: f */
    public void m229092f(C60339d c60339d, C68906b c68906b, AbstractC40607m<?> abstractC40607m, AbstractC34813b abstractC34813b, HashMap<C68906b, C68906b> map) {
        String strMo103816c0;
        if (!c68906b.m215285c() && (strMo103816c0 = abstractC34813b.mo103816c0(c60339d)) != null) {
            c68906b = new C68906b(c68906b.m215284b(), strMo103816c0);
        }
        C68906b c68906b2 = new C68906b(c68906b.m215284b());
        if (map.containsKey(c68906b2)) {
            if (!c68906b.m215285c() || map.get(c68906b2).m215285c()) {
                return;
            }
            map.put(c68906b2, c68906b);
            return;
        }
        map.put(c68906b2, c68906b);
        List<C68906b> listMo103814b0 = abstractC34813b.mo103814b0(c60339d);
        if (listMo103814b0 == null || listMo103814b0.isEmpty()) {
            return;
        }
        for (C68906b c68906b3 : listMo103814b0) {
            m229092f(C60341e.m188366m(abstractC40607m, c68906b3.m215284b()), c68906b3, abstractC40607m, abstractC34813b, map);
        }
    }

    /* renamed from: g */
    public void m229093g(C60339d c60339d, C68906b c68906b, AbstractC40607m<?> abstractC40607m, Set<Class<?>> set, Map<String, C68906b> map) {
        List<C68906b> listMo103814b0;
        String strMo103816c0;
        AbstractC34813b abstractC34813bM121997g = abstractC40607m.m121997g();
        if (!c68906b.m215285c() && (strMo103816c0 = abstractC34813bM121997g.mo103816c0(c60339d)) != null) {
            c68906b = new C68906b(c68906b.m215284b(), strMo103816c0);
        }
        if (c68906b.m215285c()) {
            map.put(c68906b.m215283a(), c68906b);
        }
        if (!set.add(c68906b.m215284b()) || (listMo103814b0 = abstractC34813bM121997g.mo103814b0(c60339d)) == null || listMo103814b0.isEmpty()) {
            return;
        }
        for (C68906b c68906b2 : listMo103814b0) {
            m229093g(C60341e.m188366m(abstractC40607m, c68906b2.m215284b()), c68906b2, abstractC40607m, set, map);
        }
    }

    /* renamed from: h */
    public Collection<C68906b> m229094h(Class<?> cls, Set<Class<?>> set, Map<String, C68906b> map) {
        ArrayList arrayList = new ArrayList(map.values());
        Iterator<C68906b> it = map.values().iterator();
        while (it.hasNext()) {
            set.remove(it.next().m215284b());
        }
        for (Class<?> cls2 : set) {
            if (cls2 != cls || !Modifier.isAbstract(cls2.getModifiers())) {
                arrayList.add(new C68906b(cls2));
            }
        }
        return arrayList;
    }
}
