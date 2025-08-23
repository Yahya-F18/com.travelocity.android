package fe0;

import fe0.InterfaceC27049l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: GroupedLinkedMap.java */
/* renamed from: fe0.g */
/* loaded from: classes17.dex */
public class C27044g<K extends InterfaceC27049l, V> {

    /* renamed from: a */
    public final a<K, V> f99140a = new a<>();

    /* renamed from: b */
    public final Map<K, a<K, V>> f99141b = new HashMap();

    /* compiled from: GroupedLinkedMap.java */
    /* renamed from: fe0.g$a */
    public static class a<K, V> {

        /* renamed from: a */
        public final K f99142a;

        /* renamed from: b */
        public List<V> f99143b;

        /* renamed from: c */
        public a<K, V> f99144c;

        /* renamed from: d */
        public a<K, V> f99145d;

        public a() {
            this(null);
        }

        /* renamed from: a */
        public void m80255a(V v14) {
            if (this.f99143b == null) {
                this.f99143b = new ArrayList();
            }
            this.f99143b.add(v14);
        }

        /* renamed from: b */
        public V m80256b() {
            int iM80257c = m80257c();
            if (iM80257c > 0) {
                return this.f99143b.remove(iM80257c - 1);
            }
            return null;
        }

        /* renamed from: c */
        public int m80257c() {
            List<V> list = this.f99143b;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        public a(K k14) {
            this.f99145d = this;
            this.f99144c = this;
            this.f99142a = k14;
        }
    }

    /* renamed from: e */
    public static <K, V> void m80248e(a<K, V> aVar) {
        a<K, V> aVar2 = aVar.f99145d;
        aVar2.f99144c = aVar.f99144c;
        aVar.f99144c.f99145d = aVar2;
    }

    /* renamed from: g */
    public static <K, V> void m80249g(a<K, V> aVar) {
        aVar.f99144c.f99145d = aVar;
        aVar.f99145d.f99144c = aVar;
    }

    /* renamed from: a */
    public V m80250a(K k14) {
        a<K, V> aVar = this.f99141b.get(k14);
        if (aVar == null) {
            aVar = new a<>(k14);
            this.f99141b.put(k14, aVar);
        } else {
            k14.mo80271a();
        }
        m80251b(aVar);
        return aVar.m80256b();
    }

    /* renamed from: b */
    public final void m80251b(a<K, V> aVar) {
        m80248e(aVar);
        a<K, V> aVar2 = this.f99140a;
        aVar.f99145d = aVar2;
        aVar.f99144c = aVar2.f99144c;
        m80249g(aVar);
    }

    /* renamed from: c */
    public final void m80252c(a<K, V> aVar) {
        m80248e(aVar);
        a<K, V> aVar2 = this.f99140a;
        aVar.f99145d = aVar2.f99145d;
        aVar.f99144c = aVar2;
        m80249g(aVar);
    }

    /* renamed from: d */
    public void m80253d(K k14, V v14) {
        a<K, V> aVar = this.f99141b.get(k14);
        if (aVar == null) {
            aVar = new a<>(k14);
            m80252c(aVar);
            this.f99141b.put(k14, aVar);
        } else {
            k14.mo80271a();
        }
        aVar.m80255a(v14);
    }

    /* renamed from: f */
    public V m80254f() {
        for (a aVar = this.f99140a.f99145d; !aVar.equals(this.f99140a); aVar = aVar.f99145d) {
            V v14 = (V) aVar.m80256b();
            if (v14 != null) {
                return v14;
            }
            m80248e(aVar);
            this.f99141b.remove(aVar.f99142a);
            ((InterfaceC27049l) aVar.f99142a).mo80271a();
        }
        return null;
    }

    public String toString() {
        StringBuilder sb4 = new StringBuilder("GroupedLinkedMap( ");
        a aVar = this.f99140a.f99144c;
        boolean z14 = false;
        while (!aVar.equals(this.f99140a)) {
            sb4.append('{');
            sb4.append(aVar.f99142a);
            sb4.append(':');
            sb4.append(aVar.m80257c());
            sb4.append("}, ");
            aVar = aVar.f99144c;
            z14 = true;
        }
        if (z14) {
            sb4.delete(sb4.length() - 2, sb4.length());
        }
        sb4.append(" )");
        return sb4.toString();
    }
}
