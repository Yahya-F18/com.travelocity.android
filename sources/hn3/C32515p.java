package hn3;

import com.google.firebase.components.DependencyCycleException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: CycleDetector.java */
/* renamed from: hn3.p */
/* loaded from: classes10.dex */
public class C32515p {

    /* compiled from: CycleDetector.java */
    /* renamed from: hn3.p$b */
    public static class b {

        /* renamed from: a */
        public final C32502c<?> f122231a;

        /* renamed from: b */
        public final Set<b> f122232b = new HashSet();

        /* renamed from: c */
        public final Set<b> f122233c = new HashSet();

        public b(C32502c<?> c32502c) {
            this.f122231a = c32502c;
        }

        /* renamed from: a */
        public void m96263a(b bVar) {
            this.f122232b.add(bVar);
        }

        /* renamed from: b */
        public void m96264b(b bVar) {
            this.f122233c.add(bVar);
        }

        /* renamed from: c */
        public C32502c<?> m96265c() {
            return this.f122231a;
        }

        /* renamed from: d */
        public Set<b> m96266d() {
            return this.f122232b;
        }

        /* renamed from: e */
        public boolean m96267e() {
            return this.f122232b.isEmpty();
        }

        /* renamed from: f */
        public boolean m96268f() {
            return this.f122233c.isEmpty();
        }

        /* renamed from: g */
        public void m96269g(b bVar) {
            this.f122233c.remove(bVar);
        }
    }

    /* compiled from: CycleDetector.java */
    /* renamed from: hn3.p$c */
    public static class c {

        /* renamed from: a */
        public final C32499a0<?> f122234a;

        /* renamed from: b */
        public final boolean f122235b;

        public boolean equals(Object obj) {
            if (obj instanceof c) {
                c cVar = (c) obj;
                if (cVar.f122234a.equals(this.f122234a) && cVar.f122235b == this.f122235b) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Boolean.valueOf(this.f122235b).hashCode() ^ ((this.f122234a.hashCode() ^ 1000003) * 1000003);
        }

        public c(C32499a0<?> c32499a0, boolean z14) {
            this.f122234a = c32499a0;
            this.f122235b = z14;
        }
    }

    /* renamed from: a */
    public static void m96260a(List<C32502c<?>> list) {
        Set<b> setM96262c = m96262c(list);
        Set<b> setM96261b = m96261b(setM96262c);
        int i14 = 0;
        while (!setM96261b.isEmpty()) {
            b next = setM96261b.iterator().next();
            setM96261b.remove(next);
            i14++;
            for (b bVar : next.m96266d()) {
                bVar.m96269g(next);
                if (bVar.m96268f()) {
                    setM96261b.add(bVar);
                }
            }
        }
        if (i14 == list.size()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (b bVar2 : setM96262c) {
            if (!bVar2.m96268f() && !bVar2.m96267e()) {
                arrayList.add(bVar2.m96265c());
            }
        }
        throw new DependencyCycleException(arrayList);
    }

    /* renamed from: b */
    public static Set<b> m96261b(Set<b> set) {
        HashSet hashSet = new HashSet();
        for (b bVar : set) {
            if (bVar.m96268f()) {
                hashSet.add(bVar);
            }
        }
        return hashSet;
    }

    /* renamed from: c */
    public static Set<b> m96262c(List<C32502c<?>> list) {
        Set<b> set;
        HashMap map = new HashMap(list.size());
        Iterator<C32502c<?>> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                Iterator it4 = map.values().iterator();
                while (it4.hasNext()) {
                    for (b bVar : (Set) it4.next()) {
                        for (C32516q c32516q : bVar.m96265c().m96214g()) {
                            if (c32516q.m96283e() && (set = (Set) map.get(new c(c32516q.m96281c(), c32516q.m96285g()))) != null) {
                                for (b bVar2 : set) {
                                    bVar.m96263a(bVar2);
                                    bVar2.m96264b(bVar);
                                }
                            }
                        }
                    }
                }
                HashSet hashSet = new HashSet();
                Iterator it5 = map.values().iterator();
                while (it5.hasNext()) {
                    hashSet.addAll((Set) it5.next());
                }
                return hashSet;
            }
            C32502c<?> next = it.next();
            b bVar3 = new b(next);
            for (C32499a0<? super Object> c32499a0 : next.m96217j()) {
                c cVar = new c(c32499a0, !next.m96221p());
                if (!map.containsKey(cVar)) {
                    map.put(cVar, new HashSet());
                }
                Set set2 = (Set) map.get(cVar);
                if (!set2.isEmpty() && !cVar.f122235b) {
                    throw new IllegalArgumentException(String.format("Multiple components provide %s.", c32499a0));
                }
                set2.add(bVar3);
            }
        }
    }
}
