package tj3;

import ij3.AbstractC34816e;
import ij3.AbstractC34821j;
import ij3.EnumC34827p;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import kj3.AbstractC40607m;
import sj3.C68906b;

/* compiled from: TypeNameIdResolver.java */
/* renamed from: tj3.s */
/* loaded from: classes10.dex */
public class C72738s extends AbstractC72737r {

    /* renamed from: c */
    public final AbstractC40607m<?> f293655c;

    /* renamed from: d */
    public final ConcurrentHashMap<String, String> f293656d;

    /* renamed from: e */
    public final Map<String, AbstractC34821j> f293657e;

    /* renamed from: f */
    public final boolean f293658f;

    public C72738s(AbstractC40607m<?> abstractC40607m, AbstractC34821j abstractC34821j, ConcurrentHashMap<String, String> concurrentHashMap, HashMap<String, AbstractC34821j> map) {
        super(abstractC34821j, abstractC40607m.m121984A());
        this.f293655c = abstractC40607m;
        this.f293656d = concurrentHashMap;
        this.f293657e = map;
        this.f293658f = abstractC40607m.m121989F(EnumC34827p.ACCEPT_CASE_INSENSITIVE_VALUES);
    }

    /* renamed from: g */
    public static String m229117g(Class<?> cls) {
        String name = cls.getName();
        int iLastIndexOf = name.lastIndexOf(46);
        return iLastIndexOf < 0 ? name : name.substring(iLastIndexOf + 1);
    }

    /* renamed from: i */
    public static C72738s m229118i(AbstractC40607m<?> abstractC40607m, AbstractC34821j abstractC34821j, Collection<C68906b> collection, boolean z14, boolean z15) {
        HashMap map;
        ConcurrentHashMap concurrentHashMap;
        if (z14 == z15) {
            throw new IllegalArgumentException();
        }
        if (z14) {
            concurrentHashMap = new ConcurrentHashMap();
            map = null;
        } else {
            map = new HashMap();
            concurrentHashMap = new ConcurrentHashMap(4);
        }
        boolean zM121989F = abstractC40607m.m121989F(EnumC34827p.ACCEPT_CASE_INSENSITIVE_VALUES);
        if (collection != null) {
            for (C68906b c68906b : collection) {
                Class<?> clsM215284b = c68906b.m215284b();
                String strM215283a = c68906b.m215285c() ? c68906b.m215283a() : m229117g(clsM215284b);
                if (z14) {
                    concurrentHashMap.put(clsM215284b.getName(), strM215283a);
                }
                if (z15) {
                    if (zM121989F) {
                        strM215283a = strM215283a.toLowerCase();
                    }
                    AbstractC34821j abstractC34821j2 = (AbstractC34821j) map.get(strM215283a);
                    if (abstractC34821j2 == null || !clsM215284b.isAssignableFrom(abstractC34821j2.m104054r())) {
                        map.put(strM215283a, abstractC40607m.m121995e(clsM215284b));
                    }
                }
            }
        }
        return new C72738s(abstractC40607m, abstractC34821j, concurrentHashMap, map);
    }

    @Override // sj3.InterfaceC68910f
    /* renamed from: a */
    public String mo215304a(Object obj) {
        return m229120j(obj.getClass());
    }

    @Override // sj3.InterfaceC68910f
    /* renamed from: b */
    public String mo215305b() {
        TreeSet treeSet = new TreeSet();
        for (Map.Entry<String, AbstractC34821j> entry : this.f293657e.entrySet()) {
            if (entry.getValue().mo104021D()) {
                treeSet.add(entry.getKey());
            }
        }
        return treeSet.toString();
    }

    @Override // sj3.InterfaceC68910f
    /* renamed from: c */
    public AbstractC34821j mo215306c(AbstractC34816e abstractC34816e, String str) {
        return m229119h(str);
    }

    @Override // sj3.InterfaceC68910f
    /* renamed from: e */
    public String mo215308e(Object obj, Class<?> cls) {
        return obj == null ? m229120j(cls) : mo215304a(obj);
    }

    /* renamed from: h */
    public AbstractC34821j m229119h(String str) {
        if (this.f293658f) {
            str = str.toLowerCase();
        }
        return this.f293657e.get(str);
    }

    /* renamed from: j */
    public String m229120j(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        String name = cls.getName();
        String strM229117g = this.f293656d.get(name);
        if (strM229117g == null) {
            Class<?> clsM104054r = this.f293653a.m276593J(cls).m104054r();
            if (this.f293655c.m121988E()) {
                strM229117g = this.f293655c.m121997g().mo103816c0(this.f293655c.m121987D(clsM104054r).mo103885s());
            }
            if (strM229117g == null) {
                strM229117g = m229117g(clsM104054r);
            }
            this.f293656d.put(name, strM229117g);
        }
        return strM229117g;
    }

    public String toString() {
        return String.format("[%s; id-to-type=%s]", getClass().getName(), this.f293657e);
    }
}
