package lj3;

import aj3.EnumC1145j0;
import aj3.InterfaceC1128b;
import aj3.InterfaceC1129b0;
import aj3.InterfaceC1140h;
import ak3.C1263h;
import ak3.C1266k;
import ak3.C1278w;
import ak3.C1280y;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.exc.InvalidDefinitionException;
import ij3.AbstractC34811a;
import ij3.AbstractC34813b;
import ij3.AbstractC34814c;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import ij3.AbstractC34822k;
import ij3.AbstractC34823l;
import ij3.AbstractC34826o;
import ij3.C34817f;
import ij3.C34833v;
import ij3.C34834w;
import ij3.EnumC34827p;
import ij3.InterfaceC34815d;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.AbstractList;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.atomic.AtomicReference;
import kj3.C40603i;
import kj3.C40605k;
import mj3.AbstractC52359k;
import mj3.C52350d;
import mj3.C52352e;
import nj3.AbstractC55349x;
import nj3.C55320e;
import nj3.C55321e0;
import nj3.C55327h0;
import nj3.C55330j;
import nj3.C55331j0;
import nj3.C55332k;
import nj3.C55335l0;
import nj3.C55339n0;
import nj3.C55341p;
import nj3.C55343r;
import nj3.C55345t;
import nj3.C55347v;
import nj3.C55348w;
import oj3.C57825g;
import pj3.AbstractC60335b;
import pj3.AbstractC60351j;
import pj3.AbstractC60357o;
import pj3.AbstractC60362t;
import pj3.C60339d;
import pj3.C60343f;
import pj3.C60344f0;
import pj3.C60353k;
import pj3.C60356n;
import pj3.C60360r;
import pj3.InterfaceC60352j0;
import qj3.C62506a;
import sj3.AbstractC68909e;
import sj3.C68906b;
import sj3.InterfaceC68911g;
import zj3.C87914a;
import zj3.C87917d;
import zj3.C87918e;
import zj3.C87920g;
import zj3.C87921h;
import zj3.C87923j;
import zj3.C87928o;

/* compiled from: BasicDeserializerFactory.java */
/* renamed from: lj3.b */
/* loaded from: classes10.dex */
public abstract class AbstractC44129b extends AbstractC44142o implements Serializable {

    /* renamed from: f */
    public static final Class<?> f176930f = Object.class;

    /* renamed from: g */
    public static final Class<?> f176931g = String.class;

    /* renamed from: h */
    public static final Class<?> f176932h = CharSequence.class;

    /* renamed from: i */
    public static final Class<?> f176933i = Iterable.class;

    /* renamed from: j */
    public static final Class<?> f176934j = Map.Entry.class;

    /* renamed from: k */
    public static final Class<?> f176935k = Serializable.class;

    /* renamed from: l */
    public static final C34834w f176936l = new C34834w("@JsonUnwrapped");

    /* renamed from: e */
    public final C40605k f176937e;

    /* compiled from: BasicDeserializerFactory.java */
    /* renamed from: lj3.b$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f176938a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f176939b;

        static {
            int[] iArr = new int[C40603i.a.values().length];
            f176939b = iArr;
            try {
                iArr[C40603i.a.DELEGATING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f176939b[C40603i.a.PROPERTIES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f176939b[C40603i.a.REQUIRE_MODE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f176939b[C40603i.a.HEURISTIC.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[InterfaceC1140h.a.values().length];
            f176938a = iArr2;
            try {
                iArr2[InterfaceC1140h.a.DELEGATING.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f176938a[InterfaceC1140h.a.PROPERTIES.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f176938a[InterfaceC1140h.a.DEFAULT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: BasicDeserializerFactory.java */
    /* renamed from: lj3.b$b */
    public static class b {

        /* renamed from: a */
        public static final HashMap<String, Class<? extends Collection>> f176940a;

        /* renamed from: b */
        public static final HashMap<String, Class<? extends Map>> f176941b;

        static {
            HashMap<String, Class<? extends Collection>> map = new HashMap<>();
            map.put(Collection.class.getName(), ArrayList.class);
            map.put(List.class.getName(), ArrayList.class);
            map.put(Set.class.getName(), HashSet.class);
            map.put(SortedSet.class.getName(), TreeSet.class);
            map.put(Queue.class.getName(), LinkedList.class);
            map.put(AbstractList.class.getName(), ArrayList.class);
            map.put(AbstractSet.class.getName(), HashSet.class);
            map.put(Deque.class.getName(), LinkedList.class);
            map.put(NavigableSet.class.getName(), TreeSet.class);
            f176940a = map;
            HashMap<String, Class<? extends Map>> map2 = new HashMap<>();
            map2.put(Map.class.getName(), LinkedHashMap.class);
            map2.put(AbstractMap.class.getName(), LinkedHashMap.class);
            map2.put(ConcurrentMap.class.getName(), ConcurrentHashMap.class);
            map2.put(SortedMap.class.getName(), TreeMap.class);
            map2.put(NavigableMap.class.getName(), TreeMap.class);
            map2.put(ConcurrentNavigableMap.class.getName(), ConcurrentSkipListMap.class);
            f176941b = map2;
        }

        /* renamed from: a */
        public static Class<?> m138725a(AbstractC34821j abstractC34821j) {
            return f176940a.get(abstractC34821j.m104054r().getName());
        }

        /* renamed from: b */
        public static Class<?> m138726b(AbstractC34821j abstractC34821j) {
            return f176941b.get(abstractC34821j.m104054r().getName());
        }
    }

    /* compiled from: BasicDeserializerFactory.java */
    /* renamed from: lj3.b$c */
    public static class c {

        /* renamed from: a */
        public final AbstractC34818g f176942a;

        /* renamed from: b */
        public final AbstractC34814c f176943b;

        /* renamed from: c */
        public final InterfaceC60352j0<?> f176944c;

        /* renamed from: d */
        public final C52352e f176945d;

        /* renamed from: e */
        public final Map<AbstractC60357o, AbstractC60362t[]> f176946e;

        /* renamed from: f */
        public List<C52350d> f176947f;

        /* renamed from: g */
        public int f176948g;

        /* renamed from: h */
        public List<C52350d> f176949h;

        /* renamed from: i */
        public int f176950i;

        public c(AbstractC34818g abstractC34818g, AbstractC34814c abstractC34814c, InterfaceC60352j0<?> interfaceC60352j0, C52352e c52352e, Map<AbstractC60357o, AbstractC60362t[]> map) {
            this.f176942a = abstractC34818g;
            this.f176943b = abstractC34814c;
            this.f176944c = interfaceC60352j0;
            this.f176945d = c52352e;
            this.f176946e = map;
        }

        /* renamed from: a */
        public void m138727a(C52350d c52350d) {
            if (this.f176949h == null) {
                this.f176949h = new LinkedList();
            }
            this.f176949h.add(c52350d);
        }

        /* renamed from: b */
        public void m138728b(C52350d c52350d) {
            if (this.f176947f == null) {
                this.f176947f = new LinkedList();
            }
            this.f176947f.add(c52350d);
        }

        /* renamed from: c */
        public AbstractC34813b m138729c() {
            return this.f176942a.m103964P();
        }

        /* renamed from: d */
        public boolean m138730d() {
            return this.f176950i > 0;
        }

        /* renamed from: e */
        public boolean m138731e() {
            return this.f176948g > 0;
        }

        /* renamed from: f */
        public boolean m138732f() {
            return this.f176949h != null;
        }

        /* renamed from: g */
        public boolean m138733g() {
            return this.f176947f != null;
        }

        /* renamed from: h */
        public List<C52350d> m138734h() {
            return this.f176949h;
        }

        /* renamed from: i */
        public List<C52350d> m138735i() {
            return this.f176947f;
        }

        /* renamed from: j */
        public void m138736j() {
            this.f176950i++;
        }

        /* renamed from: k */
        public void m138737k() {
            this.f176948g++;
        }
    }

    public AbstractC44129b(C40605k c40605k) {
        this.f176937e = c40605k;
    }

    /* renamed from: A */
    public final boolean m138665A(AbstractC34813b abstractC34813b, AbstractC60357o abstractC60357o, AbstractC60362t abstractC60362t) {
        String name;
        if ((abstractC60362t == null || !abstractC60362t.mo4011L()) && abstractC34813b.mo103848t(abstractC60357o.m188525u(0)) == null) {
            return (abstractC60362t == null || (name = abstractC60362t.getName()) == null || name.isEmpty() || !abstractC60362t.mo188422m()) ? false : true;
        }
        return true;
    }

    /* renamed from: B */
    public final void m138666B(AbstractC34818g abstractC34818g, AbstractC34814c abstractC34814c, InterfaceC60352j0<?> interfaceC60352j0, AbstractC34813b abstractC34813b, C52352e c52352e, List<AbstractC60357o> list) throws JsonMappingException {
        int i14;
        Iterator<AbstractC60357o> it = list.iterator();
        AbstractC60357o abstractC60357o = null;
        AbstractC60357o abstractC60357o2 = null;
        AbstractC44148u[] abstractC44148uArr = null;
        while (true) {
            if (!it.hasNext()) {
                abstractC60357o = abstractC60357o2;
                break;
            }
            AbstractC60357o next = it.next();
            if (interfaceC60352j0.mo188488h(next)) {
                int iMo188385w = next.mo188385w();
                AbstractC44148u[] abstractC44148uArr2 = new AbstractC44148u[iMo188385w];
                int i15 = 0;
                while (true) {
                    if (i15 < iMo188385w) {
                        C60356n c60356nM188525u = next.m188525u(i15);
                        C34834w c34834wM138679O = m138679O(c60356nM188525u, abstractC34813b);
                        if (c34834wM138679O == null || c34834wM138679O.m104193h()) {
                            break;
                        }
                        abstractC44148uArr2[i15] = m138690Z(abstractC34818g, abstractC34814c, c34834wM138679O, c60356nM188525u.m188522r(), c60356nM188525u, null);
                        i15++;
                    } else {
                        if (abstractC60357o2 != null) {
                            break;
                        }
                        abstractC60357o2 = next;
                        abstractC44148uArr = abstractC44148uArr2;
                    }
                }
            }
        }
        if (abstractC60357o != null) {
            c52352e.m164662l(abstractC60357o, false, abstractC44148uArr);
            C60360r c60360r = (C60360r) abstractC34814c;
            for (AbstractC44148u abstractC44148u : abstractC44148uArr) {
                C34834w c34834wMo103896l = abstractC44148u.mo103896l();
                if (!c60360r.m188546L(c34834wMo103896l)) {
                    c60360r.m188543F(C1278w.m3998N(abstractC34818g.mo103761l(), abstractC44148u.mo103893a(), c34834wMo103896l));
                }
            }
        }
    }

    /* renamed from: C */
    public AbstractC44150w m138667C(AbstractC34818g abstractC34818g, AbstractC34814c abstractC34814c) throws JsonMappingException {
        ArrayList arrayList;
        C60343f c60343fM194669a;
        C34817f c34817fMo103761l = abstractC34818g.mo103761l();
        InterfaceC60352j0<?> interfaceC60352j0Mo122010u = c34817fMo103761l.mo122010u(abstractC34814c.m103883q(), abstractC34814c.mo103885s());
        C40603i c40603iM103920i0 = c34817fMo103761l.m103920i0();
        c cVar = new c(abstractC34818g, abstractC34814c, interfaceC60352j0Mo122010u, new C52352e(abstractC34814c, c34817fMo103761l), m138669E(abstractC34818g, abstractC34814c));
        m138720v(abstractC34818g, cVar, !c40603iM103920i0.m121958a());
        if (abstractC34814c.m103892z().mo104021D()) {
            if (abstractC34814c.m103892z().m104030M() && (c60343fM194669a = C62506a.m194669a(abstractC34818g, abstractC34814c, (arrayList = new ArrayList()))) != null) {
                m138724z(abstractC34818g, cVar, c60343fM194669a, arrayList);
                return cVar.f176945d.m164664n(abstractC34818g);
            }
            if (!abstractC34814c.m103866C()) {
                m138718t(abstractC34818g, cVar, c40603iM103920i0.m121959b(abstractC34814c.m103883q()));
                if (cVar.m138732f() && !cVar.m138730d()) {
                    m138722x(abstractC34818g, cVar, cVar.m138734h());
                }
            }
        }
        if (cVar.m138733g() && !cVar.m138731e() && !cVar.m138730d()) {
            m138723y(abstractC34818g, cVar, cVar.m138735i());
        }
        return cVar.f176945d.m164664n(abstractC34818g);
    }

    /* renamed from: D */
    public final AbstractC34826o m138668D(AbstractC34818g abstractC34818g, AbstractC34821j abstractC34821j) throws SecurityException, JsonMappingException {
        C34817f c34817fMo103761l = abstractC34818g.mo103761l();
        Class<?> clsM104054r = abstractC34821j.m104054r();
        AbstractC34814c abstractC34814cM103926o0 = c34817fMo103761l.m103926o0(abstractC34821j);
        AbstractC34826o abstractC34826oM138698e0 = m138698e0(abstractC34818g, abstractC34814cM103926o0.mo103885s());
        if (abstractC34826oM138698e0 != null) {
            return abstractC34826oM138698e0;
        }
        AbstractC34822k<?> abstractC34822kM138674J = m138674J(clsM104054r, c34817fMo103761l, abstractC34814cM103926o0);
        if (abstractC34822kM138674J != null) {
            return C55321e0.m172205f(c34817fMo103761l, abstractC34821j, abstractC34822kM138674J);
        }
        AbstractC34822k<Object> abstractC34822kM138696d0 = m138696d0(abstractC34818g, abstractC34814cM103926o0.mo103885s());
        if (abstractC34822kM138696d0 != null) {
            return C55321e0.m172205f(c34817fMo103761l, abstractC34821j, abstractC34822kM138696d0);
        }
        C1266k c1266kM138692a0 = m138692a0(clsM104054r, c34817fMo103761l, abstractC34814cM103926o0.mo103876j());
        for (C60353k c60353k : abstractC34814cM103926o0.mo103888v()) {
            if (m138683S(abstractC34818g, c60353k)) {
                if (c60353k.mo188385w() != 1 || !c60353k.m188513E().isAssignableFrom(clsM104054r)) {
                    throw new IllegalArgumentException("Unsuitable method (" + c60353k + ") decorated with @JsonCreator (for Enum type " + clsM104054r.getName() + ")");
                }
                if (c60353k.mo188387y(0) == String.class) {
                    if (c34817fMo103761l.m121993b()) {
                        C1263h.m3892g(c60353k.mo188378n(), abstractC34818g.m104004u0(EnumC34827p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
                    }
                    return C55321e0.m172207h(c1266kM138692a0, c60353k);
                }
            }
        }
        return C55321e0.m172206g(c1266kM138692a0);
    }

    /* renamed from: E */
    public Map<AbstractC60357o, AbstractC60362t[]> m138669E(AbstractC34818g abstractC34818g, AbstractC34814c abstractC34814c) throws JsonMappingException {
        Map<AbstractC60357o, AbstractC60362t[]> linkedHashMap = Collections.EMPTY_MAP;
        for (AbstractC60362t abstractC60362t : abstractC34814c.mo103880n()) {
            Iterator<C60356n> itMo4015w = abstractC60362t.mo4015w();
            while (itMo4015w.hasNext()) {
                C60356n next = itMo4015w.next();
                AbstractC60357o abstractC60357oM188523s = next.m188523s();
                AbstractC60362t[] abstractC60362tArr = linkedHashMap.get(abstractC60357oM188523s);
                int iM188522r = next.m188522r();
                if (abstractC60362tArr == null) {
                    if (linkedHashMap.isEmpty()) {
                        linkedHashMap = new LinkedHashMap<>();
                    }
                    abstractC60362tArr = new AbstractC60362t[abstractC60357oM188523s.mo188385w()];
                    linkedHashMap.put(abstractC60357oM188523s, abstractC60362tArr);
                } else if (abstractC60362tArr[iM188522r] != null) {
                    abstractC34818g.m103941D0(abstractC34814c, "Conflict: parameter #%d of %s bound to more than one property; %s vs %s", Integer.valueOf(iM188522r), abstractC60357oM188523s, abstractC60362tArr[iM188522r], abstractC60362t);
                }
                abstractC60362tArr[iM188522r] = abstractC60362t;
            }
        }
        return linkedHashMap;
    }

    /* renamed from: F */
    public AbstractC34822k<?> m138670F(C87914a c87914a, C34817f c34817f, AbstractC34814c abstractC34814c, AbstractC68909e abstractC68909e, AbstractC34822k<?> abstractC34822k) throws JsonMappingException {
        Iterator<InterfaceC44143p> it = this.f176937e.m121972c().iterator();
        while (it.hasNext()) {
            C87914a c87914a2 = c87914a;
            C34817f c34817f2 = c34817f;
            AbstractC34814c abstractC34814c2 = abstractC34814c;
            AbstractC68909e abstractC68909e2 = abstractC68909e;
            AbstractC34822k<?> abstractC34822k2 = abstractC34822k;
            AbstractC34822k<?> abstractC34822kMo138916g = it.next().mo138916g(c87914a2, c34817f2, abstractC34814c2, abstractC68909e2, abstractC34822k2);
            if (abstractC34822kMo138916g != null) {
                return abstractC34822kMo138916g;
            }
            c87914a = c87914a2;
            c34817f = c34817f2;
            abstractC34814c = abstractC34814c2;
            abstractC68909e = abstractC68909e2;
            abstractC34822k = abstractC34822k2;
        }
        return null;
    }

    /* renamed from: G */
    public AbstractC34822k<Object> m138671G(AbstractC34821j abstractC34821j, C34817f c34817f, AbstractC34814c abstractC34814c) throws JsonMappingException {
        Iterator<InterfaceC44143p> it = this.f176937e.m121972c().iterator();
        while (it.hasNext()) {
            AbstractC34822k<?> abstractC34822kMo138917h = it.next().mo138917h(abstractC34821j, c34817f, abstractC34814c);
            if (abstractC34822kMo138917h != null) {
                return abstractC34822kMo138917h;
            }
        }
        return null;
    }

    /* renamed from: H */
    public AbstractC34822k<?> m138672H(C87918e c87918e, C34817f c34817f, AbstractC34814c abstractC34814c, AbstractC68909e abstractC68909e, AbstractC34822k<?> abstractC34822k) throws JsonMappingException {
        Iterator<InterfaceC44143p> it = this.f176937e.m121972c().iterator();
        while (it.hasNext()) {
            C87918e c87918e2 = c87918e;
            C34817f c34817f2 = c34817f;
            AbstractC34814c abstractC34814c2 = abstractC34814c;
            AbstractC68909e abstractC68909e2 = abstractC68909e;
            AbstractC34822k<?> abstractC34822k2 = abstractC34822k;
            AbstractC34822k<?> abstractC34822kMo138911b = it.next().mo138911b(c87918e2, c34817f2, abstractC34814c2, abstractC68909e2, abstractC34822k2);
            if (abstractC34822kMo138911b != null) {
                return abstractC34822kMo138911b;
            }
            c87918e = c87918e2;
            c34817f = c34817f2;
            abstractC34814c = abstractC34814c2;
            abstractC68909e = abstractC68909e2;
            abstractC34822k = abstractC34822k2;
        }
        return null;
    }

    /* renamed from: I */
    public AbstractC34822k<?> m138673I(C87917d c87917d, C34817f c34817f, AbstractC34814c abstractC34814c, AbstractC68909e abstractC68909e, AbstractC34822k<?> abstractC34822k) throws JsonMappingException {
        Iterator<InterfaceC44143p> it = this.f176937e.m121972c().iterator();
        while (it.hasNext()) {
            C87917d c87917d2 = c87917d;
            C34817f c34817f2 = c34817f;
            AbstractC34814c abstractC34814c2 = abstractC34814c;
            AbstractC68909e abstractC68909e2 = abstractC68909e;
            AbstractC34822k<?> abstractC34822k2 = abstractC34822k;
            AbstractC34822k<?> abstractC34822kMo138910a = it.next().mo138910a(c87917d2, c34817f2, abstractC34814c2, abstractC68909e2, abstractC34822k2);
            if (abstractC34822kMo138910a != null) {
                return abstractC34822kMo138910a;
            }
            c87917d = c87917d2;
            c34817f = c34817f2;
            abstractC34814c = abstractC34814c2;
            abstractC68909e = abstractC68909e2;
            abstractC34822k = abstractC34822k2;
        }
        return null;
    }

    /* renamed from: J */
    public AbstractC34822k<?> m138674J(Class<?> cls, C34817f c34817f, AbstractC34814c abstractC34814c) throws JsonMappingException {
        Iterator<InterfaceC44143p> it = this.f176937e.m121972c().iterator();
        while (it.hasNext()) {
            AbstractC34822k<?> abstractC34822kMo138915f = it.next().mo138915f(cls, c34817f, abstractC34814c);
            if (abstractC34822kMo138915f != null) {
                return abstractC34822kMo138915f;
            }
        }
        return null;
    }

    /* renamed from: K */
    public AbstractC34822k<?> m138675K(C87921h c87921h, C34817f c34817f, AbstractC34814c abstractC34814c, AbstractC34826o abstractC34826o, AbstractC68909e abstractC68909e, AbstractC34822k<?> abstractC34822k) throws JsonMappingException {
        Iterator<InterfaceC44143p> it = this.f176937e.m121972c().iterator();
        while (it.hasNext()) {
            C87921h c87921h2 = c87921h;
            C34817f c34817f2 = c34817f;
            AbstractC34814c abstractC34814c2 = abstractC34814c;
            AbstractC34826o abstractC34826o2 = abstractC34826o;
            AbstractC68909e abstractC68909e2 = abstractC68909e;
            AbstractC34822k<?> abstractC34822k2 = abstractC34822k;
            AbstractC34822k<?> abstractC34822kMo138914e = it.next().mo138914e(c87921h2, c34817f2, abstractC34814c2, abstractC34826o2, abstractC68909e2, abstractC34822k2);
            if (abstractC34822kMo138914e != null) {
                return abstractC34822kMo138914e;
            }
            c87921h = c87921h2;
            c34817f = c34817f2;
            abstractC34814c = abstractC34814c2;
            abstractC34826o = abstractC34826o2;
            abstractC68909e = abstractC68909e2;
            abstractC34822k = abstractC34822k2;
        }
        return null;
    }

    /* renamed from: L */
    public AbstractC34822k<?> m138676L(C87920g c87920g, C34817f c34817f, AbstractC34814c abstractC34814c, AbstractC34826o abstractC34826o, AbstractC68909e abstractC68909e, AbstractC34822k<?> abstractC34822k) throws JsonMappingException {
        Iterator<InterfaceC44143p> it = this.f176937e.m121972c().iterator();
        while (it.hasNext()) {
            C87920g c87920g2 = c87920g;
            C34817f c34817f2 = c34817f;
            AbstractC34814c abstractC34814c2 = abstractC34814c;
            AbstractC34826o abstractC34826o2 = abstractC34826o;
            AbstractC68909e abstractC68909e2 = abstractC68909e;
            AbstractC34822k<?> abstractC34822k2 = abstractC34822k;
            AbstractC34822k<?> abstractC34822kMo138918i = it.next().mo138918i(c87920g2, c34817f2, abstractC34814c2, abstractC34826o2, abstractC68909e2, abstractC34822k2);
            if (abstractC34822kMo138918i != null) {
                return abstractC34822kMo138918i;
            }
            c87920g = c87920g2;
            c34817f = c34817f2;
            abstractC34814c = abstractC34814c2;
            abstractC34826o = abstractC34826o2;
            abstractC68909e = abstractC68909e2;
            abstractC34822k = abstractC34822k2;
        }
        return null;
    }

    /* renamed from: M */
    public AbstractC34822k<?> m138677M(C87923j c87923j, C34817f c34817f, AbstractC34814c abstractC34814c, AbstractC68909e abstractC68909e, AbstractC34822k<?> abstractC34822k) throws JsonMappingException {
        Iterator<InterfaceC44143p> it = this.f176937e.m121972c().iterator();
        while (it.hasNext()) {
            C87923j c87923j2 = c87923j;
            C34817f c34817f2 = c34817f;
            AbstractC34814c abstractC34814c2 = abstractC34814c;
            AbstractC68909e abstractC68909e2 = abstractC68909e;
            AbstractC34822k<?> abstractC34822k2 = abstractC34822k;
            AbstractC34822k<?> abstractC34822kMo138913d = it.next().mo138913d(c87923j2, c34817f2, abstractC34814c2, abstractC68909e2, abstractC34822k2);
            if (abstractC34822kMo138913d != null) {
                return abstractC34822kMo138913d;
            }
            c87923j = c87923j2;
            c34817f = c34817f2;
            abstractC34814c = abstractC34814c2;
            abstractC68909e = abstractC68909e2;
            abstractC34822k = abstractC34822k2;
        }
        return null;
    }

    /* renamed from: N */
    public AbstractC34822k<?> m138678N(Class<? extends AbstractC34823l> cls, C34817f c34817f, AbstractC34814c abstractC34814c) throws JsonMappingException {
        Iterator<InterfaceC44143p> it = this.f176937e.m121972c().iterator();
        while (it.hasNext()) {
            AbstractC34822k<?> abstractC34822kMo138912c = it.next().mo138912c(cls, c34817f, abstractC34814c);
            if (abstractC34822kMo138912c != null) {
                return abstractC34822kMo138912c;
            }
        }
        return null;
    }

    /* renamed from: O */
    public final C34834w m138679O(C60356n c60356n, AbstractC34813b abstractC34813b) {
        if (abstractC34813b == null) {
            return null;
        }
        C34834w c34834wMo103857y = abstractC34813b.mo103857y(c60356n);
        if (c34834wMo103857y != null && !c34834wMo103857y.m104193h()) {
            return c34834wMo103857y;
        }
        String strMo103846s = abstractC34813b.mo103846s(c60356n);
        if (strMo103846s == null || strMo103846s.isEmpty()) {
            return null;
        }
        return C34834w.m104186a(strMo103846s);
    }

    /* renamed from: P */
    public AbstractC34821j m138680P(C34817f c34817f, Class<?> cls) throws JsonMappingException {
        AbstractC34821j abstractC34821jMo138712n = mo138712n(c34817f, c34817f.m121995e(cls));
        if (abstractC34821jMo138712n == null || abstractC34821jMo138712n.m104062z(cls)) {
            return null;
        }
        return abstractC34821jMo138712n;
    }

    /* renamed from: Q */
    public C34833v m138681Q(AbstractC34818g abstractC34818g, InterfaceC34815d interfaceC34815d, C34833v c34833v) {
        EnumC1145j0 enumC1145j0M3635f;
        InterfaceC1129b0.a aVarMo103812a0;
        AbstractC34813b abstractC34813bM103964P = abstractC34818g.m103964P();
        C34817f c34817fMo103761l = abstractC34818g.mo103761l();
        AbstractC60351j abstractC60351jMo103893a = interfaceC34815d.mo103893a();
        EnumC1145j0 enumC1145j0M3636g = null;
        if (abstractC60351jMo103893a != null) {
            if (abstractC34813bM103964P == null || (aVarMo103812a0 = abstractC34813bM103964P.mo103812a0(abstractC60351jMo103893a)) == null) {
                enumC1145j0M3635f = null;
            } else {
                enumC1145j0M3636g = aVarMo103812a0.m3636g();
                enumC1145j0M3635f = aVarMo103812a0.m3635f();
            }
            InterfaceC1129b0.a aVarM121950h = c34817fMo103761l.mo122000j(interfaceC34815d.getType().m104054r()).m121950h();
            if (aVarM121950h != null) {
                if (enumC1145j0M3636g == null) {
                    enumC1145j0M3636g = aVarM121950h.m3636g();
                }
                if (enumC1145j0M3635f == null) {
                    enumC1145j0M3635f = aVarM121950h.m3635f();
                }
            }
        } else {
            enumC1145j0M3635f = null;
        }
        InterfaceC1129b0.a aVarMo122008s = c34817fMo103761l.mo122008s();
        if (enumC1145j0M3636g == null) {
            enumC1145j0M3636g = aVarMo122008s.m3636g();
        }
        if (enumC1145j0M3635f == null) {
            enumC1145j0M3635f = aVarMo122008s.m3635f();
        }
        return (enumC1145j0M3636g == null && enumC1145j0M3635f == null) ? c34833v : c34833v.m104182j(enumC1145j0M3636g, enumC1145j0M3635f);
    }

    /* renamed from: R */
    public boolean m138682R(C52352e c52352e, AbstractC60357o abstractC60357o, boolean z14, boolean z15) {
        Class<?> clsMo188387y = abstractC60357o.mo188387y(0);
        if (clsMo188387y == String.class || clsMo188387y == f176932h) {
            if (z14 || z15) {
                c52352e.m164663m(abstractC60357o, z14);
            }
            return true;
        }
        if (clsMo188387y == Integer.TYPE || clsMo188387y == Integer.class) {
            if (z14 || z15) {
                c52352e.m164660j(abstractC60357o, z14);
            }
            return true;
        }
        if (clsMo188387y == Long.TYPE || clsMo188387y == Long.class) {
            if (z14 || z15) {
                c52352e.m164661k(abstractC60357o, z14);
            }
            return true;
        }
        if (clsMo188387y == Double.TYPE || clsMo188387y == Double.class) {
            if (z14 || z15) {
                c52352e.m164659i(abstractC60357o, z14);
            }
            return true;
        }
        if (clsMo188387y == Boolean.TYPE || clsMo188387y == Boolean.class) {
            if (z14 || z15) {
                c52352e.m164657g(abstractC60357o, z14);
            }
            return true;
        }
        if (clsMo188387y == BigInteger.class && (z14 || z15)) {
            c52352e.m164656f(abstractC60357o, z14);
        }
        if (clsMo188387y == BigDecimal.class && (z14 || z15)) {
            c52352e.m164655e(abstractC60357o, z14);
        }
        if (!z14) {
            return false;
        }
        c52352e.m164658h(abstractC60357o, z14, null, 0);
        return true;
    }

    /* renamed from: S */
    public boolean m138683S(AbstractC34818g abstractC34818g, AbstractC60335b abstractC60335b) {
        InterfaceC1140h.a aVarMo103825h;
        AbstractC34813b abstractC34813bM103964P = abstractC34818g.m103964P();
        return (abstractC34813bM103964P == null || (aVarMo103825h = abstractC34813bM103964P.mo103825h(abstractC34818g.mo103761l(), abstractC60335b)) == null || aVarMo103825h == InterfaceC1140h.a.DISABLED) ? false : true;
    }

    /* renamed from: T */
    public C87918e m138684T(AbstractC34821j abstractC34821j, C34817f c34817f) {
        Class<?> clsM138725a = b.m138725a(abstractC34821j);
        if (clsM138725a != null) {
            return (C87918e) c34817f.m121984A().m276591H(abstractC34821j, clsM138725a, true);
        }
        return null;
    }

    /* renamed from: U */
    public C87921h m138685U(AbstractC34821j abstractC34821j, C34817f c34817f) {
        Class<?> clsM138726b = b.m138726b(abstractC34821j);
        if (clsM138726b != null) {
            return (C87921h) c34817f.m121984A().m276591H(abstractC34821j, clsM138726b, true);
        }
        return null;
    }

    /* renamed from: V */
    public final AbstractC34821j m138686V(C34817f c34817f, AbstractC34821j abstractC34821j) throws JsonMappingException {
        Class<?> clsM104054r = abstractC34821j.m104054r();
        if (!this.f176937e.m121973d()) {
            return null;
        }
        Iterator<AbstractC34811a> it = this.f176937e.m121970a().iterator();
        while (it.hasNext()) {
            AbstractC34821j abstractC34821jM103722a = it.next().m103722a(c34817f, abstractC34821j);
            if (abstractC34821jM103722a != null && !abstractC34821jM103722a.m104062z(clsM104054r)) {
                return abstractC34821jM103722a;
            }
        }
        return null;
    }

    /* renamed from: W */
    public void m138687W(AbstractC34818g abstractC34818g, AbstractC34814c abstractC34814c, C60356n c60356n) throws JsonMappingException {
        abstractC34818g.m103941D0(abstractC34814c, "Cannot define Creator parameter %d as `@JsonUnwrapped`: combination not yet supported", Integer.valueOf(c60356n.m188522r()));
    }

    /* renamed from: X */
    public void m138688X(AbstractC34818g abstractC34818g, AbstractC34814c abstractC34814c, C52350d c52350d, int i14, C34834w c34834w, InterfaceC1128b.a aVar) throws JsonMappingException {
        if (c34834w == null && aVar == null) {
            abstractC34818g.m103941D0(abstractC34814c, "Argument #%d of constructor %s has no property name (and is not Injectable): can not use as property-based Creator", Integer.valueOf(i14), c52350d);
        }
    }

    /* renamed from: Y */
    public AbstractC44150w m138689Y(C34817f c34817f, AbstractC60335b abstractC60335b, Object obj) throws JsonMappingException {
        if (obj == null) {
            return null;
        }
        if (obj instanceof AbstractC44150w) {
            return (AbstractC44150w) obj;
        }
        if (!(obj instanceof Class)) {
            throw new IllegalStateException("AnnotationIntrospector returned key deserializer definition of type " + obj.getClass().getName() + "; expected type KeyDeserializer or Class<KeyDeserializer> instead");
        }
        Class cls = (Class) obj;
        if (C1263h.m3863J(cls)) {
            return null;
        }
        if (AbstractC44150w.class.isAssignableFrom(cls)) {
            c34817f.m122011v();
            return (AbstractC44150w) C1263h.m3902l(cls, c34817f.m121993b());
        }
        throw new IllegalStateException("AnnotationIntrospector returned Class " + cls.getName() + "; expected Class<ValueInstantiator>");
    }

    /* renamed from: Z */
    public AbstractC44148u m138690Z(AbstractC34818g abstractC34818g, AbstractC34814c abstractC34814c, C34834w c34834w, int i14, C60356n c60356n, InterfaceC1128b.a aVar) throws JsonMappingException {
        C34834w c34834wM103826h0;
        C34833v c34833v;
        C34817f c34817fMo103761l = abstractC34818g.mo103761l();
        AbstractC34813b abstractC34813bM103964P = abstractC34818g.m103964P();
        if (abstractC34813bM103964P == null) {
            c34833v = C34833v.f132496m;
            c34834wM103826h0 = null;
        } else {
            C34833v c34833vM104173a = C34833v.m104173a(abstractC34813bM103964P.mo103843q0(c60356n), abstractC34813bM103964P.mo103795K(c60356n), abstractC34813bM103964P.mo103800P(c60356n), abstractC34813bM103964P.mo103794J(c60356n));
            c34834wM103826h0 = abstractC34813bM103964P.m103826h0(c60356n);
            c34833v = c34833vM104173a;
        }
        AbstractC34821j abstractC34821jM138708j0 = m138708j0(abstractC34818g, c60356n, c60356n.mo188297f());
        InterfaceC34815d.b bVar = new InterfaceC34815d.b(c34834w, abstractC34821jM138708j0, c34834wM103826h0, c60356n, c34833v);
        AbstractC68909e abstractC68909eMo138711m = (AbstractC68909e) abstractC34821jM138708j0.m104057u();
        if (abstractC68909eMo138711m == null) {
            abstractC68909eMo138711m = mo138711m(c34817fMo103761l, abstractC34821jM138708j0);
        }
        C44138k c44138kM138858Q = C44138k.m138858Q(c34834w, abstractC34821jM138708j0, bVar.m103897c(), abstractC68909eMo138711m, abstractC34814c.mo103884r(), c60356n, i14, aVar, m138681Q(abstractC34818g, bVar, c34833v));
        AbstractC34822k<?> abstractC34822kM138696d0 = m138696d0(abstractC34818g, c60356n);
        if (abstractC34822kM138696d0 == null) {
            abstractC34822kM138696d0 = (AbstractC34822k) abstractC34821jM138708j0.m104058v();
        }
        return abstractC34822kM138696d0 != null ? c44138kM138858Q.mo138866N(abstractC34818g.m103986e0(abstractC34822kM138696d0, c44138kM138858Q, abstractC34821jM138708j0)) : c44138kM138858Q;
    }

    @Override // lj3.AbstractC44142o
    /* renamed from: a */
    public AbstractC34822k<?> mo138691a(AbstractC34818g abstractC34818g, C87914a c87914a, AbstractC34814c abstractC34814c) throws JsonMappingException {
        C34817f c34817fMo103761l = abstractC34818g.mo103761l();
        AbstractC34821j abstractC34821jMo104048i = c87914a.mo104048i();
        AbstractC34822k<?> abstractC34822k = (AbstractC34822k) abstractC34821jMo104048i.m104058v();
        AbstractC68909e abstractC68909eMo138711m = (AbstractC68909e) abstractC34821jMo104048i.m104057u();
        if (abstractC68909eMo138711m == null) {
            abstractC68909eMo138711m = mo138711m(c34817fMo103761l, abstractC34821jMo104048i);
        }
        AbstractC68909e abstractC68909e = abstractC68909eMo138711m;
        AbstractC34822k<?> abstractC34822kM138670F = m138670F(c87914a, c34817fMo103761l, abstractC34814c, abstractC68909e, abstractC34822k);
        if (abstractC34822kM138670F == null) {
            if (abstractC34822k == null) {
                Class<?> clsM104054r = abstractC34821jMo104048i.m104054r();
                if (abstractC34821jMo104048i.m104029L()) {
                    return AbstractC55349x.m172382v0(clsM104054r);
                }
                if (clsM104054r == String.class) {
                    return C55327h0.f219063m;
                }
            }
            abstractC34822kM138670F = new C55348w(c87914a, abstractC34822k, abstractC68909e);
        }
        if (this.f176937e.m121974e()) {
            Iterator<AbstractC44134g> it = this.f176937e.m121971b().iterator();
            while (it.hasNext()) {
                abstractC34822kM138670F = it.next().modifyArrayDeserializer(c34817fMo103761l, c87914a, abstractC34814c, abstractC34822kM138670F);
            }
        }
        return abstractC34822kM138670F;
    }

    /* renamed from: a0 */
    public C1266k m138692a0(Class<?> cls, C34817f c34817f, AbstractC60351j abstractC60351j) throws SecurityException {
        if (abstractC60351j == null) {
            return C1266k.m3945i(c34817f, cls);
        }
        if (c34817f.m121993b()) {
            C1263h.m3892g(abstractC60351j.mo188378n(), c34817f.m121989F(EnumC34827p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
        }
        return C1266k.m3946l(c34817f, cls, abstractC60351j);
    }

    /* renamed from: b0 */
    public AbstractC34822k<Object> m138693b0(AbstractC34818g abstractC34818g, AbstractC60335b abstractC60335b) throws JsonMappingException {
        Object objMo103821f;
        AbstractC34813b abstractC34813bM103964P = abstractC34818g.m103964P();
        if (abstractC34813bM103964P == null || (objMo103821f = abstractC34813bM103964P.mo103821f(abstractC60335b)) == null) {
            return null;
        }
        return abstractC34818g.mo103940D(abstractC60335b, objMo103821f);
    }

    /* renamed from: c0 */
    public AbstractC34822k<?> m138694c0(AbstractC34818g abstractC34818g, AbstractC34821j abstractC34821j, AbstractC34814c abstractC34814c) throws JsonMappingException {
        AbstractC34821j abstractC34821jM138680P;
        AbstractC34821j abstractC34821jM138680P2;
        Class<?> clsM104054r = abstractC34821j.m104054r();
        if (clsM104054r == f176930f || clsM104054r == f176935k) {
            C34817f c34817fMo103761l = abstractC34818g.mo103761l();
            if (this.f176937e.m121973d()) {
                abstractC34821jM138680P = m138680P(c34817fMo103761l, List.class);
                abstractC34821jM138680P2 = m138680P(c34817fMo103761l, Map.class);
            } else {
                abstractC34821jM138680P = null;
                abstractC34821jM138680P2 = null;
            }
            return new C55339n0(abstractC34821jM138680P, abstractC34821jM138680P2);
        }
        if (clsM104054r == f176931g || clsM104054r == f176932h) {
            return C55331j0.f219081h;
        }
        Class<?> cls = f176933i;
        if (clsM104054r == cls) {
            C87928o c87928oMo103763m = abstractC34818g.mo103763m();
            AbstractC34821j[] abstractC34821jArrM276595M = c87928oMo103763m.m276595M(abstractC34821j, cls);
            return mo138695d(abstractC34818g, c87928oMo103763m.m276623z(Collection.class, (abstractC34821jArrM276595M == null || abstractC34821jArrM276595M.length != 1) ? C87928o.m276583Q() : abstractC34821jArrM276595M[0]), abstractC34814c);
        }
        if (clsM104054r == f176934j) {
            AbstractC34821j abstractC34821jM104045f = abstractC34821j.m104045f(0);
            AbstractC34821j abstractC34821jM104045f2 = abstractC34821j.m104045f(1);
            AbstractC68909e abstractC68909eMo138711m = (AbstractC68909e) abstractC34821jM104045f2.m104057u();
            if (abstractC68909eMo138711m == null) {
                abstractC68909eMo138711m = mo138711m(abstractC34818g.mo103761l(), abstractC34821jM104045f2);
            }
            return new C55345t(abstractC34821j, (AbstractC34826o) abstractC34821jM104045f.m104058v(), (AbstractC34822k<Object>) abstractC34821jM104045f2.m104058v(), abstractC68909eMo138711m);
        }
        String name = clsM104054r.getName();
        if (clsM104054r.isPrimitive() || name.startsWith("java.")) {
            AbstractC34822k<?> abstractC34822kM172358a = C55347v.m172358a(clsM104054r, name);
            if (abstractC34822kM172358a == null) {
                abstractC34822kM172358a = C55330j.m172257a(clsM104054r, name);
            }
            if (abstractC34822kM172358a != null) {
                return abstractC34822kM172358a;
            }
        }
        if (clsM104054r == C1280y.class) {
            return new C55335l0();
        }
        AbstractC34822k<?> abstractC34822kM138700f0 = m138700f0(abstractC34818g, abstractC34821j, abstractC34814c);
        return abstractC34822kM138700f0 != null ? abstractC34822kM138700f0 : C55341p.m172326a(clsM104054r, name);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007a  */
    @Override // lj3.AbstractC44142o
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ij3.AbstractC34822k<?> mo138695d(ij3.AbstractC34818g r9, zj3.C87918e r10, ij3.AbstractC34814c r11) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r8 = this;
            ij3.j r0 = r10.mo104048i()
            java.lang.Object r1 = r0.m104058v()
            r7 = r1
            ij3.k r7 = (ij3.AbstractC34822k) r7
            ij3.f r4 = r9.mo103761l()
            java.lang.Object r1 = r0.m104057u()
            sj3.e r1 = (sj3.AbstractC68909e) r1
            if (r1 != 0) goto L1b
            sj3.e r1 = r8.mo138711m(r4, r0)
        L1b:
            r2 = r8
            r3 = r10
            r5 = r11
            r6 = r1
            ij3.k r8 = r2.m138672H(r3, r4, r5, r6, r7)
            r1 = r6
            if (r8 != 0) goto L3a
            java.lang.Class r10 = r3.m104054r()
            if (r7 != 0) goto L3a
            java.lang.Class<java.util.EnumSet> r11 = java.util.EnumSet.class
            boolean r10 = r11.isAssignableFrom(r10)
            if (r10 == 0) goto L3a
            nj3.m r8 = new nj3.m
            r10 = 0
            r8.<init>(r0, r10)
        L3a:
            if (r8 != 0) goto Lae
            boolean r10 = r3.m104026I()
            if (r10 != 0) goto L4c
            boolean r10 = r3.mo104018A()
            if (r10 == 0) goto L49
            goto L4c
        L49:
            r10 = r3
            r11 = r5
            goto L78
        L4c:
            zj3.e r10 = r2.m138684T(r3, r4)
            if (r10 != 0) goto L74
            java.lang.Object r8 = r3.m104057u()
            if (r8 == 0) goto L5d
            lj3.a r8 = lj3.C44128a.m138662e(r5)
            goto L49
        L5d:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "Cannot find a deserializer for non-concrete Collection type "
            r9.append(r10)
            r9.append(r3)
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
        L74:
            ij3.c r11 = r4.m103928q0(r10)
        L78:
            if (r8 != 0) goto Lb0
            lj3.w r8 = r2.m138706i0(r9, r11)
            boolean r3 = r8.mo138968j()
            if (r3 != 0) goto L99
            java.lang.Class<java.util.concurrent.ArrayBlockingQueue> r3 = java.util.concurrent.ArrayBlockingQueue.class
            boolean r3 = r10.m104062z(r3)
            if (r3 == 0) goto L92
            nj3.a r9 = new nj3.a
            r9.<init>(r10, r7, r1, r8)
            return r9
        L92:
            ij3.k r9 = mj3.AbstractC52360l.m164699h(r9, r10)
            if (r9 == 0) goto L99
            return r9
        L99:
            java.lang.Class<java.lang.String> r9 = java.lang.String.class
            boolean r9 = r0.m104062z(r9)
            if (r9 == 0) goto La8
            nj3.i0 r9 = new nj3.i0
            r9.<init>(r10, r7, r8)
        La6:
            r8 = r9
            goto Lb0
        La8:
            nj3.h r9 = new nj3.h
            r9.<init>(r10, r7, r1, r8)
            goto La6
        Lae:
            r10 = r3
            r11 = r5
        Lb0:
            kj3.k r9 = r2.f176937e
            boolean r9 = r9.m121974e()
            if (r9 == 0) goto Ld3
            kj3.k r9 = r2.f176937e
            java.lang.Iterable r9 = r9.m121971b()
            java.util.Iterator r9 = r9.iterator()
        Lc2:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto Ld3
            java.lang.Object r0 = r9.next()
            lj3.g r0 = (lj3.AbstractC44134g) r0
            ij3.k r8 = r0.modifyCollectionDeserializer(r4, r10, r11, r8)
            goto Lc2
        Ld3:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: lj3.AbstractC44129b.mo138695d(ij3.g, zj3.e, ij3.c):ij3.k");
    }

    /* renamed from: d0 */
    public AbstractC34822k<Object> m138696d0(AbstractC34818g abstractC34818g, AbstractC60335b abstractC60335b) throws JsonMappingException {
        Object objMo103836n;
        AbstractC34813b abstractC34813bM103964P = abstractC34818g.m103964P();
        if (abstractC34813bM103964P == null || (objMo103836n = abstractC34813bM103964P.mo103836n(abstractC60335b)) == null) {
            return null;
        }
        return abstractC34818g.mo103940D(abstractC60335b, objMo103836n);
    }

    @Override // lj3.AbstractC44142o
    /* renamed from: e */
    public AbstractC34822k<?> mo138697e(AbstractC34818g abstractC34818g, C87917d c87917d, AbstractC34814c abstractC34814c) throws JsonMappingException {
        AbstractC34821j abstractC34821jMo104048i = c87917d.mo104048i();
        AbstractC34822k<?> abstractC34822k = (AbstractC34822k) abstractC34821jMo104048i.m104058v();
        C34817f c34817fMo103761l = abstractC34818g.mo103761l();
        AbstractC68909e abstractC68909eMo138711m = (AbstractC68909e) abstractC34821jMo104048i.m104057u();
        if (abstractC68909eMo138711m == null) {
            abstractC68909eMo138711m = mo138711m(c34817fMo103761l, abstractC34821jMo104048i);
        }
        AbstractC34822k<?> abstractC34822kM138673I = m138673I(c87917d, c34817fMo103761l, abstractC34814c, abstractC68909eMo138711m, abstractC34822k);
        if (abstractC34822kM138673I != null && this.f176937e.m121974e()) {
            Iterator<AbstractC44134g> it = this.f176937e.m121971b().iterator();
            while (it.hasNext()) {
                abstractC34822kM138673I = it.next().modifyCollectionLikeDeserializer(c34817fMo103761l, c87917d, abstractC34814c, abstractC34822kM138673I);
            }
        }
        return abstractC34822kM138673I;
    }

    /* renamed from: e0 */
    public AbstractC34826o m138698e0(AbstractC34818g abstractC34818g, AbstractC60335b abstractC60335b) throws JsonMappingException {
        Object objMo103851v;
        AbstractC34813b abstractC34813bM103964P = abstractC34818g.m103964P();
        if (abstractC34813bM103964P == null || (objMo103851v = abstractC34813bM103964P.mo103851v(abstractC60335b)) == null) {
            return null;
        }
        return abstractC34818g.mo104006v0(abstractC60335b, objMo103851v);
    }

    @Override // lj3.AbstractC44142o
    /* renamed from: f */
    public AbstractC34822k<?> mo138699f(AbstractC34818g abstractC34818g, AbstractC34821j abstractC34821j, AbstractC34814c abstractC34814c) throws SecurityException, JsonMappingException {
        C34817f c34817fMo103761l = abstractC34818g.mo103761l();
        Class<?> clsM104054r = abstractC34821j.m104054r();
        AbstractC34822k<?> abstractC34822kM138674J = m138674J(clsM104054r, c34817fMo103761l, abstractC34814c);
        if (abstractC34822kM138674J == null) {
            if (clsM104054r == Enum.class) {
                return C44128a.m138662e(abstractC34814c);
            }
            AbstractC44150w abstractC44150wM138667C = m138667C(abstractC34818g, abstractC34814c);
            AbstractC44148u[] abstractC44148uArrMo138957F = abstractC44150wM138667C == null ? null : abstractC44150wM138667C.mo138957F(abstractC34818g.mo103761l());
            Iterator<C60353k> it = abstractC34814c.mo103888v().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C60353k next = it.next();
                if (m138683S(abstractC34818g, next)) {
                    if (next.mo188385w() == 0) {
                        abstractC34822kM138674J = C55332k.m172265A0(c34817fMo103761l, clsM104054r, next);
                    } else {
                        if (!next.m188513E().isAssignableFrom(clsM104054r)) {
                            abstractC34818g.mo103769q(abstractC34821j, String.format("Invalid `@JsonCreator` annotated Enum factory method [%s]: needs to return compatible type", next.toString()));
                        }
                        abstractC34822kM138674J = C55332k.m172266z0(c34817fMo103761l, clsM104054r, next, abstractC44150wM138667C, abstractC44148uArrMo138957F);
                    }
                }
            }
            if (abstractC34822kM138674J == null) {
                abstractC34822kM138674J = new C55332k(m138692a0(clsM104054r, c34817fMo103761l, abstractC34814c.mo103876j()), Boolean.valueOf(c34817fMo103761l.m121989F(EnumC34827p.ACCEPT_CASE_INSENSITIVE_ENUMS)));
            }
        }
        if (this.f176937e.m121974e()) {
            Iterator<AbstractC44134g> it4 = this.f176937e.m121971b().iterator();
            while (it4.hasNext()) {
                abstractC34822kM138674J = it4.next().modifyEnumDeserializer(c34817fMo103761l, abstractC34821j, abstractC34814c, abstractC34822kM138674J);
            }
        }
        return abstractC34822kM138674J;
    }

    /* renamed from: f0 */
    public AbstractC34822k<?> m138700f0(AbstractC34818g abstractC34818g, AbstractC34821j abstractC34821j, AbstractC34814c abstractC34814c) throws JsonMappingException {
        return C57825g.f229962i.m180908b(abstractC34821j, abstractC34818g.mo103761l(), abstractC34814c);
    }

    @Override // lj3.AbstractC44142o
    /* renamed from: g */
    public AbstractC34826o mo138701g(AbstractC34818g abstractC34818g, AbstractC34821j abstractC34821j) throws JsonMappingException {
        AbstractC34814c abstractC34814cM121987D;
        C34817f c34817fMo103761l = abstractC34818g.mo103761l();
        AbstractC34826o abstractC34826oModifyKeyDeserializer = null;
        if (this.f176937e.m121975f()) {
            abstractC34814cM121987D = c34817fMo103761l.m121986C(abstractC34821j);
            Iterator<InterfaceC44144q> it = this.f176937e.m121977h().iterator();
            while (it.hasNext() && (abstractC34826oModifyKeyDeserializer = it.next().mo138919a(abstractC34821j, c34817fMo103761l, abstractC34814cM121987D)) == null) {
            }
        } else {
            abstractC34814cM121987D = null;
        }
        if (abstractC34826oModifyKeyDeserializer == null) {
            if (abstractC34814cM121987D == null) {
                abstractC34814cM121987D = c34817fMo103761l.m121987D(abstractC34821j.m104054r());
            }
            abstractC34826oModifyKeyDeserializer = m138698e0(abstractC34818g, abstractC34814cM121987D.mo103885s());
            if (abstractC34826oModifyKeyDeserializer == null) {
                abstractC34826oModifyKeyDeserializer = abstractC34821j.m104024G() ? m138668D(abstractC34818g, abstractC34821j) : C55321e0.m172208i(c34817fMo103761l, abstractC34821j);
            }
        }
        if (abstractC34826oModifyKeyDeserializer != null && this.f176937e.m121974e()) {
            Iterator<AbstractC44134g> it4 = this.f176937e.m121971b().iterator();
            while (it4.hasNext()) {
                abstractC34826oModifyKeyDeserializer = it4.next().modifyKeyDeserializer(c34817fMo103761l, abstractC34821j, abstractC34826oModifyKeyDeserializer);
            }
        }
        return abstractC34826oModifyKeyDeserializer;
    }

    /* renamed from: g0 */
    public AbstractC68909e m138702g0(C34817f c34817f, AbstractC34821j abstractC34821j, AbstractC60351j abstractC60351j) throws JsonMappingException {
        InterfaceC68911g<?> interfaceC68911gMo103793I = c34817f.m121997g().mo103793I(c34817f, abstractC60351j, abstractC34821j);
        AbstractC34821j abstractC34821jMo104048i = abstractC34821j.mo104048i();
        return interfaceC68911gMo103793I == null ? mo138711m(c34817f, abstractC34821jMo104048i) : interfaceC68911gMo103793I.mo215317h(c34817f, abstractC34821jMo104048i, c34817f.m122027W().mo215290d(c34817f, abstractC60351j, abstractC34821jMo104048i));
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x010e  */
    @Override // lj3.AbstractC44142o
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ij3.AbstractC34822k<?> mo138703h(ij3.AbstractC34818g r18, zj3.C87921h r19, ij3.AbstractC34814c r20) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lj3.AbstractC44129b.mo138703h(ij3.g, zj3.h, ij3.c):ij3.k");
    }

    /* renamed from: h0 */
    public AbstractC68909e m138704h0(C34817f c34817f, AbstractC34821j abstractC34821j, AbstractC60351j abstractC60351j) throws JsonMappingException {
        InterfaceC68911g<?> interfaceC68911gMo103801Q = c34817f.m121997g().mo103801Q(c34817f, abstractC60351j, abstractC34821j);
        if (interfaceC68911gMo103801Q == null) {
            return mo138711m(c34817f, abstractC34821j);
        }
        try {
            return interfaceC68911gMo103801Q.mo215317h(c34817f, abstractC34821j, c34817f.m122027W().mo215290d(c34817f, abstractC60351j, abstractC34821j));
        } catch (IllegalArgumentException | IllegalStateException e14) {
            throw InvalidDefinitionException.m49495x(null, C1263h.m3908o(e14), abstractC34821j).m49486q(e14);
        }
    }

    @Override // lj3.AbstractC44142o
    /* renamed from: i */
    public AbstractC34822k<?> mo138705i(AbstractC34818g abstractC34818g, C87920g c87920g, AbstractC34814c abstractC34814c) throws JsonMappingException {
        AbstractC34821j abstractC34821jMo104053q = c87920g.mo104053q();
        AbstractC34821j abstractC34821jMo104048i = c87920g.mo104048i();
        C34817f c34817fMo103761l = abstractC34818g.mo103761l();
        AbstractC34822k<?> abstractC34822k = (AbstractC34822k) abstractC34821jMo104048i.m104058v();
        AbstractC34826o abstractC34826o = (AbstractC34826o) abstractC34821jMo104053q.m104058v();
        AbstractC68909e abstractC68909eMo138711m = (AbstractC68909e) abstractC34821jMo104048i.m104057u();
        if (abstractC68909eMo138711m == null) {
            abstractC68909eMo138711m = mo138711m(c34817fMo103761l, abstractC34821jMo104048i);
        }
        AbstractC34822k<?> abstractC34822kM138676L = m138676L(c87920g, c34817fMo103761l, abstractC34814c, abstractC34826o, abstractC68909eMo138711m, abstractC34822k);
        if (abstractC34822kM138676L != null && this.f176937e.m121974e()) {
            Iterator<AbstractC44134g> it = this.f176937e.m121971b().iterator();
            while (it.hasNext()) {
                abstractC34822kM138676L = it.next().modifyMapLikeDeserializer(c34817fMo103761l, c87920g, abstractC34814c, abstractC34822kM138676L);
            }
        }
        return abstractC34822kM138676L;
    }

    /* renamed from: i0 */
    public AbstractC44150w m138706i0(AbstractC34818g abstractC34818g, AbstractC34814c abstractC34814c) throws JsonMappingException {
        C34817f c34817fMo103761l = abstractC34818g.mo103761l();
        C60339d c60339dMo103885s = abstractC34814c.mo103885s();
        Object objMo103822f0 = abstractC34818g.m103964P().mo103822f0(c60339dMo103885s);
        AbstractC44150w abstractC44150wM138689Y = objMo103822f0 != null ? m138689Y(c34817fMo103761l, c60339dMo103885s, objMo103822f0) : null;
        if (abstractC44150wM138689Y == null && (abstractC44150wM138689Y = AbstractC52359k.m164691a(c34817fMo103761l, abstractC34814c.m103883q())) == null) {
            abstractC44150wM138689Y = m138667C(abstractC34818g, abstractC34814c);
        }
        if (this.f176937e.m121976g()) {
            for (InterfaceC44151x interfaceC44151x : this.f176937e.m121978i()) {
                abstractC44150wM138689Y = interfaceC44151x.mo29010a(c34817fMo103761l, abstractC34814c, abstractC44150wM138689Y);
                if (abstractC44150wM138689Y == null) {
                    abstractC34818g.m103941D0(abstractC34814c, "Broken registered ValueInstantiators (of type %s): returned null ValueInstantiator", interfaceC44151x.getClass().getName());
                }
            }
        }
        return abstractC44150wM138689Y != null ? abstractC44150wM138689Y.m138971n(abstractC34818g, abstractC34814c) : abstractC44150wM138689Y;
    }

    @Override // lj3.AbstractC44142o
    /* renamed from: j */
    public AbstractC34822k<?> mo138707j(AbstractC34818g abstractC34818g, C87923j c87923j, AbstractC34814c abstractC34814c) throws JsonMappingException {
        AbstractC34821j abstractC34821jMo104048i = c87923j.mo104048i();
        AbstractC34822k<?> abstractC34822k = (AbstractC34822k) abstractC34821jMo104048i.m104058v();
        C34817f c34817fMo103761l = abstractC34818g.mo103761l();
        AbstractC68909e abstractC68909eMo138711m = (AbstractC68909e) abstractC34821jMo104048i.m104057u();
        if (abstractC68909eMo138711m == null) {
            abstractC68909eMo138711m = mo138711m(c34817fMo103761l, abstractC34821jMo104048i);
        }
        AbstractC68909e abstractC68909e = abstractC68909eMo138711m;
        AbstractC34822k<?> abstractC34822kM138677M = m138677M(c87923j, c34817fMo103761l, abstractC34814c, abstractC68909e, abstractC34822k);
        if (abstractC34822kM138677M == null && c87923j.m104032O(AtomicReference.class)) {
            return new C55320e(c87923j, c87923j.m104054r() == AtomicReference.class ? null : m138706i0(abstractC34818g, abstractC34814c), abstractC68909e, abstractC34822k);
        }
        if (abstractC34822kM138677M != null && this.f176937e.m121974e()) {
            Iterator<AbstractC44134g> it = this.f176937e.m121971b().iterator();
            while (it.hasNext()) {
                abstractC34822kM138677M = it.next().modifyReferenceDeserializer(c34817fMo103761l, c87923j, abstractC34814c, abstractC34822kM138677M);
            }
        }
        return abstractC34822kM138677M;
    }

    /* renamed from: j0 */
    public AbstractC34821j m138708j0(AbstractC34818g abstractC34818g, AbstractC60351j abstractC60351j, AbstractC34821j abstractC34821j) throws JsonMappingException {
        AbstractC34826o abstractC34826oMo104006v0;
        AbstractC34813b abstractC34813bM103964P = abstractC34818g.m103964P();
        if (abstractC34813bM103964P == null) {
            return abstractC34821j;
        }
        if (abstractC34821j.mo104028K() && abstractC34821j.mo104053q() != null && (abstractC34826oMo104006v0 = abstractC34818g.mo104006v0(abstractC60351j, abstractC34813bM103964P.mo103851v(abstractC60351j))) != null) {
            abstractC34821j = ((C87920g) abstractC34821j).mo276533f0(abstractC34826oMo104006v0);
            abstractC34821j.mo104053q();
        }
        if (abstractC34821j.mo104059w()) {
            AbstractC34822k<Object> abstractC34822kMo103940D = abstractC34818g.mo103940D(abstractC60351j, abstractC34813bM103964P.mo103821f(abstractC60351j));
            if (abstractC34822kMo103940D != null) {
                abstractC34821j = abstractC34821j.mo104038U(abstractC34822kMo103940D);
            }
            AbstractC68909e abstractC68909eM138702g0 = m138702g0(abstractC34818g.mo103761l(), abstractC34821j, abstractC60351j);
            if (abstractC68909eM138702g0 != null) {
                abstractC34821j = abstractC34821j.mo104037T(abstractC68909eM138702g0);
            }
        }
        AbstractC68909e abstractC68909eM138704h0 = m138704h0(abstractC34818g.mo103761l(), abstractC34821j, abstractC60351j);
        if (abstractC68909eM138704h0 != null) {
            abstractC34821j = abstractC34821j.mo104041X(abstractC68909eM138704h0);
        }
        return abstractC34813bM103964P.mo103852v0(abstractC34818g.mo103761l(), abstractC60351j, abstractC34821j);
    }

    /* renamed from: k0 */
    public abstract AbstractC44142o mo138709k0(C40605k c40605k);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // lj3.AbstractC44142o
    /* renamed from: l */
    public AbstractC34822k<?> mo138710l(C34817f c34817f, AbstractC34821j abstractC34821j, AbstractC34814c abstractC34814c) throws JsonMappingException {
        Class<?> clsM104054r = abstractC34821j.m104054r();
        AbstractC34822k<?> abstractC34822kM138678N = m138678N(clsM104054r, c34817f, abstractC34814c);
        return abstractC34822kM138678N != null ? abstractC34822kM138678N : C55343r.m172330E0(clsM104054r);
    }

    @Override // lj3.AbstractC44142o
    /* renamed from: m */
    public AbstractC68909e mo138711m(C34817f c34817f, AbstractC34821j abstractC34821j) throws JsonMappingException {
        Collection<C68906b> collectionMo215289c;
        AbstractC34821j abstractC34821jMo138712n;
        C60339d c60339dMo103885s = c34817f.m121987D(abstractC34821j.m104054r()).mo103885s();
        InterfaceC68911g<?> interfaceC68911gMo103818d0 = c34817f.m121997g().mo103818d0(c34817f, c60339dMo103885s, abstractC34821j);
        if (interfaceC68911gMo103818d0 == null) {
            interfaceC68911gMo103818d0 = c34817f.m122009t(abstractC34821j);
            if (interfaceC68911gMo103818d0 == null) {
                return null;
            }
            collectionMo215289c = null;
        } else {
            collectionMo215289c = c34817f.m122027W().mo215289c(c34817f, c60339dMo103885s);
        }
        if (interfaceC68911gMo103818d0.mo215318i() == null && abstractC34821j.mo104018A() && (abstractC34821jMo138712n = mo138712n(c34817f, abstractC34821j)) != null && !abstractC34821jMo138712n.m104062z(abstractC34821j.m104054r())) {
            interfaceC68911gMo103818d0 = interfaceC68911gMo103818d0.mo215313d(abstractC34821jMo138712n.m104054r());
        }
        try {
            return interfaceC68911gMo103818d0.mo215317h(c34817f, abstractC34821j, collectionMo215289c);
        } catch (IllegalArgumentException | IllegalStateException e14) {
            throw InvalidDefinitionException.m49495x(null, C1263h.m3908o(e14), abstractC34821j).m49486q(e14);
        }
    }

    @Override // lj3.AbstractC44142o
    /* renamed from: n */
    public AbstractC34821j mo138712n(C34817f c34817f, AbstractC34821j abstractC34821j) throws JsonMappingException {
        AbstractC34821j abstractC34821jM138686V;
        while (true) {
            abstractC34821jM138686V = m138686V(c34817f, abstractC34821j);
            if (abstractC34821jM138686V == null) {
                return abstractC34821j;
            }
            Class<?> clsM104054r = abstractC34821j.m104054r();
            Class<?> clsM104054r2 = abstractC34821jM138686V.m104054r();
            if (clsM104054r == clsM104054r2 || !clsM104054r.isAssignableFrom(clsM104054r2)) {
                break;
            }
            abstractC34821j = abstractC34821jM138686V;
        }
        throw new IllegalArgumentException("Invalid abstract type resolution from " + abstractC34821j + " to " + abstractC34821jM138686V + ": latter is not a subtype of former");
    }

    @Override // lj3.AbstractC44142o
    /* renamed from: o */
    public final AbstractC44142o mo138713o(InterfaceC44143p interfaceC44143p) {
        return mo138709k0(this.f176937e.m121979j(interfaceC44143p));
    }

    @Override // lj3.AbstractC44142o
    /* renamed from: p */
    public final AbstractC44142o mo138714p(InterfaceC44144q interfaceC44144q) {
        return mo138709k0(this.f176937e.m121980l(interfaceC44144q));
    }

    @Override // lj3.AbstractC44142o
    /* renamed from: q */
    public final AbstractC44142o mo138715q(AbstractC44134g abstractC44134g) {
        return mo138709k0(this.f176937e.m121981m(abstractC44134g));
    }

    @Override // lj3.AbstractC44142o
    /* renamed from: r */
    public final AbstractC44142o mo138716r(InterfaceC44151x interfaceC44151x) {
        return mo138709k0(this.f176937e.m121982n(interfaceC44151x));
    }

    /* renamed from: s */
    public void m138717s(AbstractC34818g abstractC34818g, AbstractC34814c abstractC34814c, C52352e c52352e, C52350d c52350d, C40603i c40603i) throws JsonMappingException {
        C34834w c34834w;
        boolean z14;
        int iM164642e;
        if (1 != c52350d.m164644g()) {
            if (c40603i.m121961d() || (iM164642e = c52350d.m164642e()) < 0 || !(c40603i.m121960c() || c52350d.m164645h(iM164642e) == null)) {
                m138721w(abstractC34818g, abstractC34814c, c52352e, c52350d);
                return;
            } else {
                m138719u(abstractC34818g, abstractC34814c, c52352e, c52350d);
                return;
            }
        }
        C60356n c60356nM164646i = c52350d.m164646i(0);
        InterfaceC1128b.a aVarM164643f = c52350d.m164643f(0);
        int i14 = a.f176939b[c40603i.m121962e().ordinal()];
        if (i14 == 1) {
            c34834w = null;
            z14 = false;
        } else if (i14 == 2) {
            C34834w c34834wM164645h = c52350d.m164645h(0);
            if (c34834wM164645h == null) {
                m138688X(abstractC34818g, abstractC34814c, c52350d, 0, c34834wM164645h, aVarM164643f);
            }
            c34834w = c34834wM164645h;
            z14 = true;
        } else {
            if (i14 == 3) {
                abstractC34818g.m103941D0(abstractC34814c, "Single-argument constructor (%s) is annotated but no 'mode' defined; `CreatorDetector`configured with `SingleArgConstructor.REQUIRE_MODE`", c52350d.m164639b());
                return;
            }
            AbstractC60362t abstractC60362tM164647j = c52350d.m164647j(0);
            C34834w c34834wM164640c = c52350d.m164640c(0);
            z14 = (c34834wM164640c == null && aVarM164643f == null) ? false : true;
            if (!z14 && abstractC60362tM164647j != null) {
                c34834wM164640c = c52350d.m164645h(0);
                z14 = c34834wM164640c != null && abstractC60362tM164647j.mo188422m();
            }
            c34834w = c34834wM164640c;
        }
        if (z14) {
            c52352e.m164662l(c52350d.m164639b(), true, new AbstractC44148u[]{m138690Z(abstractC34818g, abstractC34814c, c34834w, 0, c60356nM164646i, aVarM164643f)});
            return;
        }
        m138682R(c52352e, c52350d.m164639b(), true, true);
        AbstractC60362t abstractC60362tM164647j2 = c52350d.m164647j(0);
        if (abstractC60362tM164647j2 != null) {
            ((C60344f0) abstractC60362tM164647j2).m188389A0();
        }
    }

    /* renamed from: t */
    public void m138718t(AbstractC34818g abstractC34818g, c cVar, boolean z14) throws JsonMappingException {
        AbstractC34818g abstractC34818g2;
        AbstractC34814c abstractC34814c = cVar.f176943b;
        C52352e c52352e = cVar.f176945d;
        AbstractC34813b abstractC34813bM138729c = cVar.m138729c();
        InterfaceC60352j0<?> interfaceC60352j0 = cVar.f176944c;
        Map<AbstractC60357o, AbstractC60362t[]> map = cVar.f176946e;
        C60343f c60343fMo103870d = abstractC34814c.mo103870d();
        if (c60343fMo103870d != null && (!c52352e.m164665o() || m138683S(abstractC34818g, c60343fMo103870d))) {
            c52352e.m164668r(c60343fMo103870d);
        }
        for (C60343f c60343f : abstractC34814c.mo103886t()) {
            InterfaceC1140h.a aVarMo103825h = abstractC34813bM138729c.mo103825h(abstractC34818g.mo103761l(), c60343f);
            if (InterfaceC1140h.a.DISABLED != aVarMo103825h) {
                if (aVarMo103825h != null) {
                    int i14 = a.f176938a[aVarMo103825h.ordinal()];
                    if (i14 == 1) {
                        abstractC34818g2 = abstractC34818g;
                        m138719u(abstractC34818g2, abstractC34814c, c52352e, C52350d.m164638a(abstractC34813bM138729c, c60343f, null));
                    } else if (i14 != 2) {
                        abstractC34818g2 = abstractC34818g;
                        m138717s(abstractC34818g2, abstractC34814c, c52352e, C52350d.m164638a(abstractC34813bM138729c, c60343f, map.get(c60343f)), abstractC34818g.mo103761l().m103920i0());
                    } else {
                        abstractC34818g2 = abstractC34818g;
                        m138721w(abstractC34818g2, abstractC34814c, c52352e, C52350d.m164638a(abstractC34813bM138729c, c60343f, map.get(c60343f)));
                    }
                    cVar.m138736j();
                    abstractC34818g = abstractC34818g2;
                } else if (z14 && interfaceC60352j0.mo188488h(c60343f)) {
                    cVar.m138727a(C52350d.m164638a(abstractC34813bM138729c, c60343f, map.get(c60343f)));
                }
            }
        }
    }

    /* renamed from: u */
    public void m138719u(AbstractC34818g abstractC34818g, AbstractC34814c abstractC34814c, C52352e c52352e, C52350d c52350d) throws JsonMappingException {
        AbstractC44129b abstractC44129b;
        AbstractC34818g abstractC34818g2;
        AbstractC34814c abstractC34814c2;
        int iM164644g = c52350d.m164644g();
        AbstractC44148u[] abstractC44148uArr = new AbstractC44148u[iM164644g];
        int i14 = -1;
        int i15 = 0;
        while (i15 < iM164644g) {
            C60356n c60356nM164646i = c52350d.m164646i(i15);
            InterfaceC1128b.a aVarM164643f = c52350d.m164643f(i15);
            if (aVarM164643f != null) {
                abstractC44129b = this;
                abstractC34818g2 = abstractC34818g;
                abstractC34814c2 = abstractC34814c;
                abstractC44148uArr[i15] = abstractC44129b.m138690Z(abstractC34818g2, abstractC34814c2, null, i15, c60356nM164646i, aVarM164643f);
            } else {
                abstractC44129b = this;
                abstractC34818g2 = abstractC34818g;
                abstractC34814c2 = abstractC34814c;
                if (i14 < 0) {
                    i14 = i15;
                } else {
                    abstractC34818g2.m103941D0(abstractC34814c2, "More than one argument (#%d and #%d) left as delegating for Creator %s: only one allowed", Integer.valueOf(i14), Integer.valueOf(i15), c52350d);
                }
            }
            i15++;
            this = abstractC44129b;
            abstractC34818g = abstractC34818g2;
            abstractC34814c = abstractC34814c2;
        }
        AbstractC44129b abstractC44129b2 = this;
        AbstractC34818g abstractC34818g3 = abstractC34818g;
        AbstractC34814c abstractC34814c3 = abstractC34814c;
        if (i14 < 0) {
            abstractC34818g3.m103941D0(abstractC34814c3, "No argument left as delegating for Creator %s: exactly one required", c52350d);
        }
        if (iM164644g != 1) {
            c52352e.m164658h(c52350d.m164639b(), true, abstractC44148uArr, i14);
            return;
        }
        abstractC44129b2.m138682R(c52352e, c52350d.m164639b(), true, true);
        AbstractC60362t abstractC60362tM164647j = c52350d.m164647j(0);
        if (abstractC60362tM164647j != null) {
            ((C60344f0) abstractC60362tM164647j).m188389A0();
        }
    }

    /* renamed from: v */
    public void m138720v(AbstractC34818g abstractC34818g, c cVar, boolean z14) throws JsonMappingException {
        AbstractC34818g abstractC34818g2;
        AbstractC34814c abstractC34814c = cVar.f176943b;
        C52352e c52352e = cVar.f176945d;
        AbstractC34813b abstractC34813bM138729c = cVar.m138729c();
        InterfaceC60352j0<?> interfaceC60352j0 = cVar.f176944c;
        Map<AbstractC60357o, AbstractC60362t[]> map = cVar.f176946e;
        for (C60353k c60353k : abstractC34814c.mo103888v()) {
            InterfaceC1140h.a aVarMo103825h = abstractC34813bM138729c.mo103825h(abstractC34818g.mo103761l(), c60353k);
            int iMo188385w = c60353k.mo188385w();
            if (aVarMo103825h == null) {
                if (z14 && iMo188385w == 1 && interfaceC60352j0.mo188488h(c60353k)) {
                    cVar.m138728b(C52350d.m164638a(abstractC34813bM138729c, c60353k, null));
                }
            } else if (aVarMo103825h != InterfaceC1140h.a.DISABLED) {
                if (iMo188385w == 0) {
                    c52352e.m164668r(c60353k);
                } else {
                    int i14 = a.f176938a[aVarMo103825h.ordinal()];
                    if (i14 == 1) {
                        abstractC34818g2 = abstractC34818g;
                        m138719u(abstractC34818g2, abstractC34814c, c52352e, C52350d.m164638a(abstractC34813bM138729c, c60353k, null));
                    } else if (i14 != 2) {
                        abstractC34818g2 = abstractC34818g;
                        m138717s(abstractC34818g2, abstractC34814c, c52352e, C52350d.m164638a(abstractC34813bM138729c, c60353k, map.get(c60353k)), C40603i.f158059g);
                    } else {
                        abstractC34818g2 = abstractC34818g;
                        m138721w(abstractC34818g2, abstractC34814c, c52352e, C52350d.m164638a(abstractC34813bM138729c, c60353k, map.get(c60353k)));
                    }
                    cVar.m138737k();
                    abstractC34818g = abstractC34818g2;
                }
            }
        }
    }

    /* renamed from: w */
    public void m138721w(AbstractC34818g abstractC34818g, AbstractC34814c abstractC34814c, C52352e c52352e, C52350d c52350d) throws JsonMappingException {
        AbstractC34818g abstractC34818g2;
        C52350d c52350d2;
        AbstractC34814c abstractC34814c2;
        C34834w c34834w;
        AbstractC44129b abstractC44129b;
        int iM164644g = c52350d.m164644g();
        AbstractC44148u[] abstractC44148uArr = new AbstractC44148u[iM164644g];
        int i14 = 0;
        while (i14 < iM164644g) {
            InterfaceC1128b.a aVarM164643f = c52350d.m164643f(i14);
            C60356n c60356nM164646i = c52350d.m164646i(i14);
            C34834w c34834wM164645h = c52350d.m164645h(i14);
            if (c34834wM164645h == null) {
                if (abstractC34818g.m103964P().mo103820e0(c60356nM164646i) != null) {
                    this.m138687W(abstractC34818g, abstractC34814c, c60356nM164646i);
                }
                C34834w c34834wM164641d = c52350d.m164641d(i14);
                abstractC44129b = this;
                abstractC34818g2 = abstractC34818g;
                abstractC34814c2 = abstractC34814c;
                C52350d c52350d3 = c52350d;
                abstractC44129b.m138688X(abstractC34818g2, abstractC34814c2, c52350d3, i14, c34834wM164641d, aVarM164643f);
                c52350d2 = c52350d3;
                c34834w = c34834wM164641d;
            } else {
                abstractC34818g2 = abstractC34818g;
                c52350d2 = c52350d;
                abstractC34814c2 = abstractC34814c;
                c34834w = c34834wM164645h;
                abstractC44129b = this;
            }
            abstractC44148uArr[i14] = abstractC44129b.m138690Z(abstractC34818g2, abstractC34814c2, c34834w, i14, c60356nM164646i, aVarM164643f);
            i14++;
            c52350d = c52350d2;
            this = abstractC44129b;
            abstractC34818g = abstractC34818g2;
            abstractC34814c = abstractC34814c2;
        }
        c52352e.m164662l(c52350d.m164639b(), true, abstractC44148uArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0133 A[SYNTHETIC] */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m138722x(ij3.AbstractC34818g r22, lj3.AbstractC44129b.c r23, java.util.List<mj3.C52350d> r24) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            Method dump skipped, instructions count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lj3.AbstractC44129b.m138722x(ij3.g, lj3.b$c, java.util.List):void");
    }

    /* renamed from: y */
    public void m138723y(AbstractC34818g abstractC34818g, c cVar, List<C52350d> list) throws JsonMappingException {
        AbstractC44148u[] abstractC44148uArr;
        AbstractC44129b abstractC44129b = this;
        AbstractC34814c abstractC34814c = cVar.f176943b;
        C52352e c52352e = cVar.f176945d;
        AbstractC34813b abstractC34813bM138729c = cVar.m138729c();
        InterfaceC60352j0<?> interfaceC60352j0 = cVar.f176944c;
        Map<AbstractC60357o, AbstractC60362t[]> map = cVar.f176946e;
        for (C52350d c52350d : list) {
            int iM164644g = c52350d.m164644g();
            AbstractC60357o abstractC60357oM164639b = c52350d.m164639b();
            AbstractC60362t[] abstractC60362tArr = map.get(abstractC60357oM164639b);
            if (iM164644g == 1) {
                AbstractC60362t abstractC60362tM164647j = c52350d.m164647j(0);
                if (abstractC44129b.m138665A(abstractC34813bM138729c, abstractC60357oM164639b, abstractC60362tM164647j)) {
                    AbstractC44148u[] abstractC44148uArr2 = new AbstractC44148u[iM164644g];
                    int i14 = 0;
                    int i15 = 0;
                    int i16 = 0;
                    C60356n c60356n = null;
                    while (i14 < iM164644g) {
                        C60356n c60356nM188525u = abstractC60357oM164639b.m188525u(i14);
                        AbstractC60362t abstractC60362t = abstractC60362tArr == null ? null : abstractC60362tArr[i14];
                        InterfaceC1128b.a aVarMo103848t = abstractC34813bM138729c.mo103848t(c60356nM188525u);
                        C34834w c34834wMo4012l = abstractC60362t == null ? null : abstractC60362t.mo4012l();
                        if (abstractC60362t == null || !abstractC60362t.mo4011L()) {
                            abstractC44148uArr = abstractC44148uArr2;
                            C34834w c34834w = c34834wMo4012l;
                            if (aVarMo103848t != null) {
                                i16++;
                                abstractC44129b = this;
                                abstractC44148uArr[i14] = abstractC44129b.m138690Z(abstractC34818g, abstractC34814c, c34834w, i14, c60356nM188525u, aVarMo103848t);
                            } else {
                                abstractC44129b = this;
                                if (abstractC34813bM138729c.mo103820e0(c60356nM188525u) != null) {
                                    abstractC44129b.m138687W(abstractC34818g, abstractC34814c, c60356nM188525u);
                                } else if (c60356n == null) {
                                    c60356n = c60356nM188525u;
                                }
                            }
                        } else {
                            i15++;
                            abstractC44148uArr = abstractC44148uArr2;
                            abstractC44148uArr[i14] = abstractC44129b.m138690Z(abstractC34818g, abstractC34814c, c34834wMo4012l, i14, c60356nM188525u, aVarMo103848t);
                            abstractC44129b = this;
                        }
                        i14++;
                        abstractC44148uArr2 = abstractC44148uArr;
                    }
                    AbstractC44148u[] abstractC44148uArr3 = abstractC44148uArr2;
                    if (i15 > 0 || i16 > 0) {
                        if (i15 + i16 == iM164644g) {
                            c52352e.m164662l(abstractC60357oM164639b, false, abstractC44148uArr3);
                        } else if (i15 == 0 && i16 + 1 == iM164644g) {
                            c52352e.m164658h(abstractC60357oM164639b, false, abstractC44148uArr3, 0);
                        } else {
                            abstractC34818g.m103941D0(abstractC34814c, "Argument #%d of factory method %s has no property name annotation; must have name when multiple-parameter constructor annotated as Creator", Integer.valueOf(c60356n == null ? -1 : c60356n.m188522r()), abstractC60357oM164639b);
                        }
                    }
                } else {
                    abstractC44129b.m138682R(c52352e, abstractC60357oM164639b, false, interfaceC60352j0.mo188488h(abstractC60357oM164639b));
                    if (abstractC60362tM164647j != null) {
                        ((C60344f0) abstractC60362tM164647j).m188389A0();
                    }
                }
            }
        }
    }

    /* renamed from: z */
    public void m138724z(AbstractC34818g abstractC34818g, c cVar, C60343f c60343f, List<String> list) throws JsonMappingException {
        int iMo188385w = c60343f.mo188385w();
        AbstractC34813b abstractC34813bM103964P = abstractC34818g.m103964P();
        AbstractC44148u[] abstractC44148uArr = new AbstractC44148u[iMo188385w];
        int i14 = 0;
        while (i14 < iMo188385w) {
            C60356n c60356nM188525u = c60343f.m188525u(i14);
            InterfaceC1128b.a aVarMo103848t = abstractC34813bM103964P.mo103848t(c60356nM188525u);
            C34834w c34834wMo103857y = abstractC34813bM103964P.mo103857y(c60356nM188525u);
            if (c34834wMo103857y == null || c34834wMo103857y.m104193h()) {
                c34834wMo103857y = C34834w.m104186a(list.get(i14));
            }
            C34834w c34834w = c34834wMo103857y;
            AbstractC44129b abstractC44129b = this;
            abstractC44148uArr[i14] = abstractC44129b.m138690Z(abstractC34818g, cVar.f176943b, c34834w, i14, c60356nM188525u, aVarMo103848t);
            i14++;
            this = abstractC44129b;
        }
        cVar.f176945d.m164662l(c60343f, false, abstractC44148uArr);
    }
}
