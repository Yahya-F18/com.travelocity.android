package hn3;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.InvalidRegistrarException;
import com.google.firebase.components.MissingDependencyException;
import do3.InterfaceC22839c;
import do3.InterfaceC22840d;
import go3.InterfaceC30522a;
import go3.InterfaceC30523b;
import hn3.C32513n;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C76896e1;
import yn3.InterfaceC85789a;

/* compiled from: ComponentRuntime.java */
/* renamed from: hn3.n */
/* loaded from: classes10.dex */
public class C32513n implements InterfaceC32503d, InterfaceC85789a {

    /* renamed from: i */
    public static final InterfaceC30523b<Set<Object>> f122217i = new InterfaceC30523b() { // from class: hn3.j
        @Override // go3.InterfaceC30523b
        public final Object get() {
            return Collections.EMPTY_SET;
        }
    };

    /* renamed from: a */
    public final Map<C32502c<?>, InterfaceC30523b<?>> f122218a;

    /* renamed from: b */
    public final Map<C32499a0<?>, InterfaceC30523b<?>> f122219b;

    /* renamed from: c */
    public final Map<C32499a0<?>, C32520u<?>> f122220c;

    /* renamed from: d */
    public final List<InterfaceC30523b<ComponentRegistrar>> f122221d;

    /* renamed from: e */
    public Set<String> f122222e;

    /* renamed from: f */
    public final C32518s f122223f;

    /* renamed from: g */
    public final AtomicReference<Boolean> f122224g;

    /* renamed from: h */
    public final InterfaceC32508i f122225h;

    /* renamed from: j */
    public static /* synthetic */ Object m96242j(C32513n c32513n, C32502c c32502c) {
        c32513n.getClass();
        return c32502c.m96215h().mo34350a(new C32501b0(c32502c, c32513n));
    }

    /* renamed from: m */
    public static b m96245m(Executor executor) {
        return new b(executor);
    }

    /* renamed from: q */
    public static <T> List<T> m96246q(Iterable<T> iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    @Override // hn3.InterfaceC32503d
    /* renamed from: b */
    public <T> InterfaceC30522a<T> mo96198b(C32499a0<T> c32499a0) {
        InterfaceC30523b<T> interfaceC30523bMo96202g = mo96202g(c32499a0);
        return interfaceC30523bMo96202g == null ? C32524y.m96297e() : interfaceC30523bMo96202g instanceof C32524y ? (C32524y) interfaceC30523bMo96202g : C32524y.m96298f(interfaceC30523bMo96202g);
    }

    @Override // hn3.InterfaceC32503d
    /* renamed from: f */
    public synchronized <T> InterfaceC30523b<Set<T>> mo96201f(C32499a0<T> c32499a0) {
        C32520u<?> c32520u = this.f122220c.get(c32499a0);
        if (c32520u != null) {
            return c32520u;
        }
        return (InterfaceC30523b<Set<T>>) f122217i;
    }

    @Override // hn3.InterfaceC32503d
    /* renamed from: g */
    public synchronized <T> InterfaceC30523b<T> mo96202g(C32499a0<T> c32499a0) {
        C32525z.m96302c(c32499a0, "Null interface requested.");
        return (InterfaceC30523b) this.f122219b.get(c32499a0);
    }

    /* renamed from: n */
    public final void m96247n(List<C32502c<?>> list) {
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator<InterfaceC30523b<ComponentRegistrar>> it = this.f122221d.iterator();
            while (it.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = it.next().get();
                    if (componentRegistrar != null) {
                        list.addAll(this.f122225h.mo96241a(componentRegistrar));
                        it.remove();
                    }
                } catch (InvalidRegistrarException e14) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e14);
                }
            }
            Iterator<C32502c<?>> it4 = list.iterator();
            while (it4.hasNext()) {
                Object[] array = it4.next().m96217j().toArray();
                int length = array.length;
                int i14 = 0;
                while (true) {
                    if (i14 < length) {
                        Object obj = array[i14];
                        if (obj.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                            if (this.f122222e.contains(obj.toString())) {
                                it4.remove();
                                break;
                            }
                            this.f122222e.add(obj.toString());
                        }
                        i14++;
                    }
                }
            }
            if (this.f122218a.isEmpty()) {
                C32515p.m96260a(list);
            } else {
                ArrayList arrayList2 = new ArrayList(this.f122218a.keySet());
                arrayList2.addAll(list);
                C32515p.m96260a(arrayList2);
            }
            for (final C32502c<?> c32502c : list) {
                this.f122218a.put(c32502c, new C32519t(new InterfaceC30523b() { // from class: hn3.k
                    @Override // go3.InterfaceC30523b
                    public final Object get() {
                        return C32513n.m96242j(this.f122211a, c32502c);
                    }
                }));
            }
            arrayList.addAll(m96252t(list));
            arrayList.addAll(m96253u());
            m96251s();
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            ((Runnable) it5.next()).run();
        }
        m96250r();
    }

    /* renamed from: o */
    public final void m96248o(Map<C32502c<?>, InterfaceC30523b<?>> map, boolean z14) {
        for (Map.Entry<C32502c<?>, InterfaceC30523b<?>> entry : map.entrySet()) {
            C32502c<?> key = entry.getKey();
            InterfaceC30523b<?> value = entry.getValue();
            if (key.m96219n() || (key.m96220o() && z14)) {
                value.get();
            }
        }
        this.f122223f.m96287d();
    }

    /* renamed from: p */
    public void m96249p(boolean z14) {
        HashMap map;
        if (C76896e1.m240924a(this.f122224g, null, Boolean.valueOf(z14))) {
            synchronized (this) {
                map = new HashMap(this.f122218a);
            }
            m96248o(map, z14);
        }
    }

    /* renamed from: r */
    public final void m96250r() {
        Boolean bool = this.f122224g.get();
        if (bool != null) {
            m96248o(this.f122218a, bool.booleanValue());
        }
    }

    /* renamed from: s */
    public final void m96251s() {
        for (C32502c<?> c32502c : this.f122218a.keySet()) {
            for (C32516q c32516q : c32502c.m96214g()) {
                if (c32516q.m96285g() && !this.f122220c.containsKey(c32516q.m96281c())) {
                    this.f122220c.put(c32516q.m96281c(), C32520u.m96290b(Collections.EMPTY_SET));
                } else if (this.f122219b.containsKey(c32516q.m96281c())) {
                    continue;
                } else {
                    if (c32516q.m96284f()) {
                        throw new MissingDependencyException(String.format("Unsatisfied dependency for component %s: %s", c32502c, c32516q.m96281c()));
                    }
                    if (!c32516q.m96285g()) {
                        this.f122219b.put(c32516q.m96281c(), C32524y.m96297e());
                    }
                }
            }
        }
    }

    /* renamed from: t */
    public final List<Runnable> m96252t(List<C32502c<?>> list) {
        ArrayList arrayList = new ArrayList();
        for (C32502c<?> c32502c : list) {
            if (c32502c.m96221p()) {
                final InterfaceC30523b<?> interfaceC30523b = this.f122218a.get(c32502c);
                for (C32499a0<? super Object> c32499a0 : c32502c.m96217j()) {
                    if (this.f122219b.containsKey(c32499a0)) {
                        final C32524y c32524y = (C32524y) this.f122219b.get(c32499a0);
                        arrayList.add(new Runnable() { // from class: hn3.l
                            @Override // java.lang.Runnable
                            public final void run() {
                                c32524y.m96299g(interfaceC30523b);
                            }
                        });
                    } else {
                        this.f122219b.put(c32499a0, interfaceC30523b);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: u */
    public final List<Runnable> m96253u() {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (Map.Entry<C32502c<?>, InterfaceC30523b<?>> entry : this.f122218a.entrySet()) {
            C32502c<?> key = entry.getKey();
            if (!key.m96221p()) {
                InterfaceC30523b<?> value = entry.getValue();
                for (C32499a0<? super Object> c32499a0 : key.m96217j()) {
                    if (!map.containsKey(c32499a0)) {
                        map.put(c32499a0, new HashSet());
                    }
                    ((Set) map.get(c32499a0)).add(value);
                }
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            if (this.f122220c.containsKey(entry2.getKey())) {
                final C32520u<?> c32520u = this.f122220c.get(entry2.getKey());
                for (final InterfaceC30523b interfaceC30523b : (Set) entry2.getValue()) {
                    arrayList.add(new Runnable() { // from class: hn3.m
                        @Override // java.lang.Runnable
                        public final void run() {
                            c32520u.m96291a(interfaceC30523b);
                        }
                    });
                }
            } else {
                this.f122220c.put((C32499a0) entry2.getKey(), C32520u.m96290b((Collection) entry2.getValue()));
            }
        }
        return arrayList;
    }

    public C32513n(Executor executor, Iterable<InterfaceC30523b<ComponentRegistrar>> iterable, Collection<C32502c<?>> collection, InterfaceC32508i interfaceC32508i) {
        this.f122218a = new HashMap();
        this.f122219b = new HashMap();
        this.f122220c = new HashMap();
        this.f122222e = new HashSet();
        this.f122224g = new AtomicReference<>();
        C32518s c32518s = new C32518s(executor);
        this.f122223f = c32518s;
        this.f122225h = interfaceC32508i;
        ArrayList arrayList = new ArrayList();
        arrayList.add(C32502c.m96213q(c32518s, C32518s.class, InterfaceC22840d.class, InterfaceC22839c.class));
        arrayList.add(C32502c.m96213q(this, InterfaceC85789a.class, new Class[0]));
        for (C32502c<?> c32502c : collection) {
            if (c32502c != null) {
                arrayList.add(c32502c);
            }
        }
        this.f122221d = m96246q(iterable);
        m96247n(arrayList);
    }

    /* compiled from: ComponentRuntime.java */
    /* renamed from: hn3.n$b */
    public static final class b {

        /* renamed from: a */
        public final Executor f122226a;

        /* renamed from: b */
        public final List<InterfaceC30523b<ComponentRegistrar>> f122227b = new ArrayList();

        /* renamed from: c */
        public final List<C32502c<?>> f122228c = new ArrayList();

        /* renamed from: d */
        public InterfaceC32508i f122229d = InterfaceC32508i.f122210a;

        public b(Executor executor) {
            this.f122226a = executor;
        }

        /* renamed from: b */
        public b m96255b(C32502c<?> c32502c) {
            this.f122228c.add(c32502c);
            return this;
        }

        /* renamed from: c */
        public b m96256c(final ComponentRegistrar componentRegistrar) {
            this.f122227b.add(new InterfaceC30523b() { // from class: hn3.o
                @Override // go3.InterfaceC30523b
                public final Object get() {
                    return C32513n.b.m96254a(componentRegistrar);
                }
            });
            return this;
        }

        /* renamed from: d */
        public b m96257d(Collection<InterfaceC30523b<ComponentRegistrar>> collection) {
            this.f122227b.addAll(collection);
            return this;
        }

        /* renamed from: e */
        public C32513n m96258e() {
            return new C32513n(this.f122226a, this.f122227b, this.f122228c, this.f122229d);
        }

        /* renamed from: f */
        public b m96259f(InterfaceC32508i interfaceC32508i) {
            this.f122229d = interfaceC32508i;
            return this;
        }

        /* renamed from: a */
        public static /* synthetic */ ComponentRegistrar m96254a(ComponentRegistrar componentRegistrar) {
            return componentRegistrar;
        }
    }
}
