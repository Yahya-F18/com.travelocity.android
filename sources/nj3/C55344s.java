package nj3;

import aj3.InterfaceC1156p;
import aj3.InterfaceC1162s;
import ak3.C1268m;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.UnresolvedForwardReference;
import ij3.AbstractC34813b;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import ij3.AbstractC34822k;
import ij3.AbstractC34826o;
import ij3.C34817f;
import ij3.EnumC34827p;
import ij3.InterfaceC34815d;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import jj3.InterfaceC37005a;
import lj3.AbstractC44148u;
import lj3.AbstractC44150w;
import lj3.InterfaceC44136i;
import lj3.InterfaceC44137j;
import lj3.InterfaceC44145r;
import lj3.InterfaceC44146s;
import mj3.C52370v;
import mj3.C52373y;
import mj3.C52374z;
import pj3.AbstractC60351j;
import sj3.AbstractC68909e;
import zj3.EnumC87919f;

/* compiled from: MapDeserializer.java */
@InterfaceC37005a
/* renamed from: nj3.s */
/* loaded from: classes10.dex */
public class C55344s extends AbstractC55328i<Map<Object, Object>> implements InterfaceC44136i, InterfaceC44146s {
    private static final long serialVersionUID = 1;

    /* renamed from: l */
    public final AbstractC34826o f219124l;

    /* renamed from: m */
    public boolean f219125m;

    /* renamed from: n */
    public final AbstractC34822k<Object> f219126n;

    /* renamed from: o */
    public final AbstractC68909e f219127o;

    /* renamed from: p */
    public final AbstractC44150w f219128p;

    /* renamed from: q */
    public AbstractC34822k<Object> f219129q;

    /* renamed from: r */
    public C52370v f219130r;

    /* renamed from: s */
    public final boolean f219131s;

    /* renamed from: t */
    public Set<String> f219132t;

    /* renamed from: u */
    public Set<String> f219133u;

    /* renamed from: v */
    public C1268m.a f219134v;

    /* compiled from: MapDeserializer.java */
    /* renamed from: nj3.s$a */
    public static class a extends C52374z.a {

        /* renamed from: c */
        public final b f219135c;

        /* renamed from: d */
        public final Map<Object, Object> f219136d;

        /* renamed from: e */
        public final Object f219137e;

        public a(b bVar, UnresolvedForwardReference unresolvedForwardReference, Class<?> cls, Object obj) {
            super(unresolvedForwardReference, cls);
            this.f219136d = new LinkedHashMap();
            this.f219135c = bVar;
            this.f219137e = obj;
        }

        @Override // mj3.C52374z.a
        /* renamed from: c */
        public void mo138762c(Object obj, Object obj2) throws IOException {
            this.f219135c.m172354c(obj, obj2);
        }
    }

    /* compiled from: MapDeserializer.java */
    /* renamed from: nj3.s$b */
    public static final class b {

        /* renamed from: a */
        public final Class<?> f219138a;

        /* renamed from: b */
        public Map<Object, Object> f219139b;

        /* renamed from: c */
        public List<a> f219140c = new ArrayList();

        public b(Class<?> cls, Map<Object, Object> map) {
            this.f219138a = cls;
            this.f219139b = map;
        }

        /* renamed from: a */
        public C52374z.a m172352a(UnresolvedForwardReference unresolvedForwardReference, Object obj) {
            a aVar = new a(this, unresolvedForwardReference, this.f219138a, obj);
            this.f219140c.add(aVar);
            return aVar;
        }

        /* renamed from: b */
        public void m172353b(Object obj, Object obj2) {
            if (this.f219140c.isEmpty()) {
                this.f219139b.put(obj, obj2);
            } else {
                this.f219140c.get(r1.size() - 1).f219136d.put(obj, obj2);
            }
        }

        /* renamed from: c */
        public void m172354c(Object obj, Object obj2) throws IOException {
            Iterator<a> it = this.f219140c.iterator();
            Map<Object, Object> map = this.f219139b;
            while (it.hasNext()) {
                a next = it.next();
                if (next.m164744d(obj)) {
                    it.remove();
                    map.put(next.f219137e, obj2);
                    map.putAll(next.f219136d);
                    return;
                }
                map = next.f219136d;
            }
            throw new IllegalArgumentException("Trying to resolve a forward reference with id [" + obj + "] that wasn't previously seen as unresolved.");
        }
    }

    public C55344s(AbstractC34821j abstractC34821j, AbstractC44150w abstractC44150w, AbstractC34826o abstractC34826o, AbstractC34822k<Object> abstractC34822k, AbstractC68909e abstractC68909e) {
        super(abstractC34821j, (InterfaceC44145r) null, (Boolean) null);
        this.f219124l = abstractC34826o;
        this.f219126n = abstractC34822k;
        this.f219127o = abstractC68909e;
        this.f219128p = abstractC44150w;
        this.f219131s = abstractC44150w.mo138968j();
        this.f219129q = null;
        this.f219130r = null;
        this.f219125m = m172348w0(abstractC34821j, abstractC34826o);
        this.f219134v = null;
    }

    /* renamed from: A0 */
    public final void m172339A0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Map<Object, Object> map) throws IOException {
        String strMo4122f;
        AbstractC34822k<Object> abstractC34822k = this.f219126n;
        AbstractC68909e abstractC68909e = this.f219127o;
        if (abstractC6657h.mo28930g1()) {
            strMo4122f = abstractC6657h.mo4125i1();
        } else {
            EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
            if (enumC6659jMo28929g == EnumC6659j.END_OBJECT) {
                return;
            }
            EnumC6659j enumC6659j = EnumC6659j.FIELD_NAME;
            if (enumC6659jMo28929g != enumC6659j) {
                abstractC34818g.m103961N0(this, enumC6659j, null, new Object[0]);
            }
            strMo4122f = abstractC6657h.mo4122f();
        }
        while (strMo4122f != null) {
            EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
            C1268m.a aVar = this.f219134v;
            if (aVar == null || !aVar.m3964b(strMo4122f)) {
                try {
                    if (enumC6659jMo4128l1 != EnumC6659j.VALUE_NULL) {
                        Object obj = map.get(strMo4122f);
                        Object objDeserialize = obj != null ? abstractC68909e == null ? abstractC34822k.deserialize(abstractC6657h, abstractC34818g, obj) : abstractC34822k.deserializeWithType(abstractC6657h, abstractC34818g, abstractC68909e, obj) : abstractC68909e == null ? abstractC34822k.deserialize(abstractC6657h, abstractC34818g) : abstractC34822k.deserializeWithType(abstractC6657h, abstractC34818g, abstractC68909e);
                        if (objDeserialize != obj) {
                            map.put(strMo4122f, objDeserialize);
                        }
                    } else if (!this.f219070j) {
                        map.put(strMo4122f, this.f219069i.getNullValue(abstractC34818g));
                    }
                } catch (Exception e14) {
                    m172251u0(abstractC34818g, e14, map, strMo4122f);
                }
            } else {
                abstractC6657h.mo28945u1();
            }
            strMo4122f = abstractC6657h.mo4125i1();
        }
    }

    @Override // ij3.AbstractC34822k
    /* renamed from: B0, reason: merged with bridge method [inline-methods] */
    public Map<Object, Object> deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        if (this.f219130r != null) {
            return m172347v0(abstractC6657h, abstractC34818g);
        }
        AbstractC34822k<Object> abstractC34822k = this.f219129q;
        if (abstractC34822k != null) {
            return (Map) this.f219128p.mo138983z(abstractC34818g, abstractC34822k.deserialize(abstractC6657h, abstractC34818g));
        }
        if (!this.f219131s) {
            return (Map) abstractC34818g.m103984c0(m172342D0(), mo138790m0(), abstractC6657h, "no default constructor found", new Object[0]);
        }
        int iMo28931h = abstractC6657h.mo28931h();
        if (iMo28931h != 1 && iMo28931h != 2) {
            if (iMo28931h == 3) {
                return mo138753o(abstractC6657h, abstractC34818g);
            }
            if (iMo28931h != 5) {
                return iMo28931h != 6 ? (Map) abstractC34818g.m103988g0(m172168o0(abstractC34818g), abstractC6657h) : m172171q(abstractC6657h, abstractC34818g);
            }
        }
        Map<Object, Object> map = (Map) this.f219128p.mo138982y(abstractC34818g);
        if (this.f219125m) {
            m172350y0(abstractC6657h, abstractC34818g, map);
            return map;
        }
        m172349x0(abstractC6657h, abstractC34818g, map);
        return map;
    }

    @Override // ij3.AbstractC34822k
    /* renamed from: C0, reason: merged with bridge method [inline-methods] */
    public Map<Object, Object> deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Map<Object, Object> map) throws IOException {
        abstractC6657h.mo28941r1(map);
        EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
        if (enumC6659jMo28929g != EnumC6659j.START_OBJECT && enumC6659jMo28929g != EnumC6659j.FIELD_NAME) {
            return (Map) abstractC34818g.m103990i0(m172342D0(), abstractC6657h);
        }
        if (this.f219125m) {
            m172339A0(abstractC6657h, abstractC34818g, map);
            return map;
        }
        m172351z0(abstractC6657h, abstractC34818g, map);
        return map;
    }

    /* renamed from: D0 */
    public final Class<?> m172342D0() {
        return this.f219068h.m104054r();
    }

    /* renamed from: E0 */
    public final void m172343E0(AbstractC34818g abstractC34818g, b bVar, Object obj, UnresolvedForwardReference unresolvedForwardReference) throws JsonMappingException {
        if (bVar == null) {
            abstractC34818g.m103947G0(this, "Unresolved forward reference but no identity info: " + unresolvedForwardReference, new Object[0]);
        }
        unresolvedForwardReference.m49489v().m164734a(bVar.m172352a(unresolvedForwardReference, obj));
    }

    /* renamed from: F0 */
    public void m172344F0(Set<String> set) {
        if (set == null || set.size() == 0) {
            set = null;
        }
        this.f219132t = set;
        this.f219134v = C1268m.m3960a(set, this.f219133u);
    }

    /* renamed from: G0 */
    public void m172345G0(Set<String> set) {
        this.f219133u = set;
        this.f219134v = C1268m.m3960a(this.f219132t, set);
    }

    /* renamed from: H0 */
    public C55344s m172346H0(AbstractC34826o abstractC34826o, AbstractC68909e abstractC68909e, AbstractC34822k<?> abstractC34822k, InterfaceC44145r interfaceC44145r, Set<String> set, Set<String> set2) {
        return (this.f219124l == abstractC34826o && this.f219126n == abstractC34822k && this.f219127o == abstractC68909e && this.f219069i == interfaceC44145r && this.f219132t == set && this.f219133u == set2) ? this : new C55344s(this, abstractC34826o, abstractC34822k, abstractC68909e, interfaceC44145r, set, set2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // lj3.InterfaceC44136i
    /* renamed from: a */
    public AbstractC34822k<?> mo34140a(AbstractC34818g abstractC34818g, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        AbstractC34826o abstractC34826oM138857a;
        AbstractC60351j abstractC60351jMo103893a;
        Set<String> setM3714e;
        AbstractC34826o abstractC34826o = this.f219124l;
        if (abstractC34826o == 0) {
            abstractC34826oM138857a = abstractC34818g.m103954K(this.f219068h.mo104053q(), interfaceC34815d);
        } else {
            boolean z14 = abstractC34826o instanceof InterfaceC44137j;
            abstractC34826oM138857a = abstractC34826o;
            if (z14) {
                abstractC34826oM138857a = ((InterfaceC44137j) abstractC34826o).m138857a(abstractC34818g, interfaceC34815d);
            }
        }
        AbstractC34826o abstractC34826o2 = abstractC34826oM138857a;
        AbstractC34822k<?> abstractC34822kM172158h0 = this.f219126n;
        if (interfaceC34815d != null) {
            abstractC34822kM172158h0 = m172158h0(abstractC34818g, interfaceC34815d, abstractC34822kM172158h0);
        }
        AbstractC34821j abstractC34821jMo104048i = this.f219068h.mo104048i();
        AbstractC34822k<?> abstractC34822kM103950I = abstractC34822kM172158h0 == null ? abstractC34818g.m103950I(abstractC34821jMo104048i, interfaceC34815d) : abstractC34818g.m103987f0(abstractC34822kM172158h0, interfaceC34815d, abstractC34821jMo104048i);
        AbstractC68909e abstractC68909eMo215298g = this.f219127o;
        if (abstractC68909eMo215298g != null) {
            abstractC68909eMo215298g = abstractC68909eMo215298g.mo215298g(interfaceC34815d);
        }
        AbstractC68909e abstractC68909e = abstractC68909eMo215298g;
        Set<String> hashSet = this.f219132t;
        Set<String> hashSet2 = this.f219133u;
        AbstractC34813b abstractC34813bM103964P = abstractC34818g.m103964P();
        if (AbstractC55315b0.m172118F(abstractC34813bM103964P, interfaceC34815d) && (abstractC60351jMo103893a = interfaceC34815d.mo103893a()) != null) {
            C34817f c34817fMo103761l = abstractC34818g.mo103761l();
            InterfaceC1156p.a aVarMo103796L = abstractC34813bM103964P.mo103796L(c34817fMo103761l, abstractC60351jMo103893a);
            if (aVarMo103796L != null) {
                Set<String> setM3690g = aVarMo103796L.m3690g();
                if (!setM3690g.isEmpty()) {
                    hashSet = hashSet == null ? new HashSet<>() : new HashSet(hashSet);
                    Iterator<String> it = setM3690g.iterator();
                    while (it.hasNext()) {
                        hashSet.add(it.next());
                    }
                }
            }
            InterfaceC1162s.a aVarMo103799O = abstractC34813bM103964P.mo103799O(c34817fMo103761l, abstractC60351jMo103893a);
            if (aVarMo103799O != null && (setM3714e = aVarMo103799O.m3714e()) != null) {
                HashSet hashSet3 = new HashSet();
                if (hashSet2 == null) {
                    hashSet2 = new HashSet<>(setM3714e);
                } else {
                    for (String str : setM3714e) {
                        if (hashSet2.contains(str)) {
                            hashSet3.add(str);
                        }
                    }
                    hashSet2 = hashSet3;
                }
            }
        }
        return m172346H0(abstractC34826o2, abstractC68909e, abstractC34822kM103950I, m172154f0(abstractC34818g, interfaceC34815d, abstractC34822kM103950I), hashSet, hashSet2);
    }

    @Override // lj3.InterfaceC44146s
    /* renamed from: b */
    public void mo138787b(AbstractC34818g abstractC34818g) throws JsonMappingException {
        if (this.f219128p.mo138969l()) {
            AbstractC34821j abstractC34821jMo138956E = this.f219128p.mo138956E(abstractC34818g.mo103761l());
            if (abstractC34821jMo138956E == null) {
                AbstractC34821j abstractC34821j = this.f219068h;
                abstractC34818g.mo103769q(abstractC34821j, String.format("Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingDelegate()', but null for 'getDelegateType()'", abstractC34821j, this.f219128p.getClass().getName()));
            }
            this.f219129q = m172160i0(abstractC34818g, abstractC34821jMo138956E, null);
        } else if (this.f219128p.mo138967i()) {
            AbstractC34821j abstractC34821jMo138953B = this.f219128p.mo138953B(abstractC34818g.mo103761l());
            if (abstractC34821jMo138953B == null) {
                AbstractC34821j abstractC34821j2 = this.f219068h;
                abstractC34818g.mo103769q(abstractC34821j2, String.format("Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingArrayDelegate()', but null for 'getArrayDelegateType()'", abstractC34821j2, this.f219128p.getClass().getName()));
            }
            this.f219129q = m172160i0(abstractC34818g, abstractC34821jMo138953B, null);
        }
        if (this.f219128p.mo138965g()) {
            this.f219130r = C52370v.m164717c(abstractC34818g, this.f219128p, this.f219128p.mo138957F(abstractC34818g.mo103761l()), abstractC34818g.m104004u0(EnumC34827p.ACCEPT_CASE_INSENSITIVE_PROPERTIES));
        }
        this.f219125m = m172348w0(this.f219068h, this.f219124l);
    }

    @Override // nj3.AbstractC55315b0, ij3.AbstractC34822k
    public Object deserializeWithType(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, AbstractC68909e abstractC68909e) throws IOException {
        return abstractC68909e.mo215296e(abstractC6657h, abstractC34818g);
    }

    @Override // ij3.AbstractC34822k
    public boolean isCachable() {
        return this.f219126n == null && this.f219124l == null && this.f219127o == null && this.f219132t == null && this.f219133u == null;
    }

    @Override // ij3.AbstractC34822k
    public EnumC87919f logicalType() {
        return EnumC87919f.Map;
    }

    @Override // nj3.AbstractC55315b0
    /* renamed from: m0 */
    public AbstractC44150w mo138790m0() {
        return this.f219128p;
    }

    @Override // nj3.AbstractC55328i, nj3.AbstractC55315b0
    /* renamed from: n0 */
    public AbstractC34821j mo138791n0() {
        return this.f219068h;
    }

    @Override // nj3.AbstractC55328i
    /* renamed from: t0 */
    public AbstractC34822k<Object> mo172240t0() {
        return this.f219126n;
    }

    /* renamed from: v0 */
    public Map<Object, Object> m172347v0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        Object objDeserialize;
        C52370v c52370v = this.f219130r;
        C52373y c52373yM164720e = c52370v.m164720e(abstractC6657h, abstractC34818g, null);
        AbstractC34822k<Object> abstractC34822k = this.f219126n;
        AbstractC68909e abstractC68909e = this.f219127o;
        String strMo4125i1 = abstractC6657h.mo28930g1() ? abstractC6657h.mo4125i1() : abstractC6657h.mo28923b1(EnumC6659j.FIELD_NAME) ? abstractC6657h.mo4122f() : null;
        while (strMo4125i1 != null) {
            EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
            C1268m.a aVar = this.f219134v;
            if (aVar == null || !aVar.m3964b(strMo4125i1)) {
                AbstractC44148u abstractC44148uM164719d = c52370v.m164719d(strMo4125i1);
                if (abstractC44148uM164719d == null) {
                    Object objMo65110a = this.f219124l.mo65110a(strMo4125i1, abstractC34818g);
                    try {
                        if (enumC6659jMo4128l1 != EnumC6659j.VALUE_NULL) {
                            objDeserialize = abstractC68909e == null ? abstractC34822k.deserialize(abstractC6657h, abstractC34818g) : abstractC34822k.deserializeWithType(abstractC6657h, abstractC34818g, abstractC68909e);
                        } else if (!this.f219070j) {
                            objDeserialize = this.f219069i.getNullValue(abstractC34818g);
                        }
                        c52373yM164720e.m164728d(objMo65110a, objDeserialize);
                    } catch (Exception e14) {
                        m172251u0(abstractC34818g, e14, this.f219068h.m104054r(), strMo4125i1);
                        return null;
                    }
                } else if (c52373yM164720e.m164726b(abstractC44148uM164719d, abstractC44148uM164719d.m138940j(abstractC6657h, abstractC34818g))) {
                    abstractC6657h.mo4128l1();
                    try {
                        Map<Object, Object> map = (Map) c52370v.m164718a(abstractC34818g, c52373yM164720e);
                        m172349x0(abstractC6657h, abstractC34818g, map);
                        return map;
                    } catch (Exception e15) {
                        return (Map) m172251u0(abstractC34818g, e15, this.f219068h.m104054r(), strMo4125i1);
                    }
                }
            } else {
                abstractC6657h.mo28945u1();
            }
            strMo4125i1 = abstractC6657h.mo4125i1();
        }
        try {
            return (Map) c52370v.m164718a(abstractC34818g, c52373yM164720e);
        } catch (Exception e16) {
            m172251u0(abstractC34818g, e16, this.f219068h.m104054r(), strMo4125i1);
            return null;
        }
    }

    /* renamed from: w0 */
    public final boolean m172348w0(AbstractC34821j abstractC34821j, AbstractC34826o abstractC34826o) {
        AbstractC34821j abstractC34821jMo104053q;
        if (abstractC34826o == null || (abstractC34821jMo104053q = abstractC34821j.mo104053q()) == null) {
            return true;
        }
        Class<?> clsM104054r = abstractC34821jMo104053q.m104054r();
        return (clsM104054r == String.class || clsM104054r == Object.class) && m172175s0(abstractC34826o);
    }

    /* renamed from: x0 */
    public final void m172349x0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Map<Object, Object> map) throws IOException {
        String strMo4122f;
        Object objDeserialize;
        AbstractC34826o abstractC34826o = this.f219124l;
        AbstractC34822k<Object> abstractC34822k = this.f219126n;
        AbstractC68909e abstractC68909e = this.f219127o;
        boolean z14 = abstractC34822k.getObjectIdReader() != null;
        b bVar = z14 ? new b(this.f219068h.mo104048i().m104054r(), map) : null;
        if (abstractC6657h.mo28930g1()) {
            strMo4122f = abstractC6657h.mo4125i1();
        } else {
            EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
            EnumC6659j enumC6659j = EnumC6659j.FIELD_NAME;
            if (enumC6659jMo28929g != enumC6659j) {
                if (enumC6659jMo28929g == EnumC6659j.END_OBJECT) {
                    return;
                } else {
                    abstractC34818g.m103961N0(this, enumC6659j, null, new Object[0]);
                }
            }
            strMo4122f = abstractC6657h.mo4122f();
        }
        while (strMo4122f != null) {
            Object objMo65110a = abstractC34826o.mo65110a(strMo4122f, abstractC34818g);
            EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
            C1268m.a aVar = this.f219134v;
            if (aVar == null || !aVar.m3964b(strMo4122f)) {
                try {
                    if (enumC6659jMo4128l1 != EnumC6659j.VALUE_NULL) {
                        objDeserialize = abstractC68909e == null ? abstractC34822k.deserialize(abstractC6657h, abstractC34818g) : abstractC34822k.deserializeWithType(abstractC6657h, abstractC34818g, abstractC68909e);
                    } else if (!this.f219070j) {
                        objDeserialize = this.f219069i.getNullValue(abstractC34818g);
                    }
                    if (z14) {
                        bVar.m172353b(objMo65110a, objDeserialize);
                    } else {
                        map.put(objMo65110a, objDeserialize);
                    }
                } catch (UnresolvedForwardReference e14) {
                    m172343E0(abstractC34818g, bVar, objMo65110a, e14);
                } catch (Exception e15) {
                    m172251u0(abstractC34818g, e15, map, strMo4122f);
                }
            } else {
                abstractC6657h.mo28945u1();
            }
            strMo4122f = abstractC6657h.mo4125i1();
        }
    }

    /* renamed from: y0 */
    public final void m172350y0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Map<Object, Object> map) throws IOException {
        String strMo4122f;
        Object objDeserialize;
        AbstractC34822k<Object> abstractC34822k = this.f219126n;
        AbstractC68909e abstractC68909e = this.f219127o;
        boolean z14 = abstractC34822k.getObjectIdReader() != null;
        b bVar = z14 ? new b(this.f219068h.mo104048i().m104054r(), map) : null;
        if (abstractC6657h.mo28930g1()) {
            strMo4122f = abstractC6657h.mo4125i1();
        } else {
            EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
            if (enumC6659jMo28929g == EnumC6659j.END_OBJECT) {
                return;
            }
            EnumC6659j enumC6659j = EnumC6659j.FIELD_NAME;
            if (enumC6659jMo28929g != enumC6659j) {
                abstractC34818g.m103961N0(this, enumC6659j, null, new Object[0]);
            }
            strMo4122f = abstractC6657h.mo4122f();
        }
        while (strMo4122f != null) {
            EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
            C1268m.a aVar = this.f219134v;
            if (aVar == null || !aVar.m3964b(strMo4122f)) {
                try {
                    if (enumC6659jMo4128l1 != EnumC6659j.VALUE_NULL) {
                        objDeserialize = abstractC68909e == null ? abstractC34822k.deserialize(abstractC6657h, abstractC34818g) : abstractC34822k.deserializeWithType(abstractC6657h, abstractC34818g, abstractC68909e);
                    } else if (!this.f219070j) {
                        objDeserialize = this.f219069i.getNullValue(abstractC34818g);
                    }
                    if (z14) {
                        bVar.m172353b(strMo4122f, objDeserialize);
                    } else {
                        map.put(strMo4122f, objDeserialize);
                    }
                } catch (UnresolvedForwardReference e14) {
                    m172343E0(abstractC34818g, bVar, strMo4122f, e14);
                } catch (Exception e15) {
                    m172251u0(abstractC34818g, e15, map, strMo4122f);
                }
            } else {
                abstractC6657h.mo28945u1();
            }
            strMo4122f = abstractC6657h.mo4125i1();
        }
    }

    /* renamed from: z0 */
    public final void m172351z0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Map<Object, Object> map) throws IOException {
        String strMo4122f;
        AbstractC34826o abstractC34826o = this.f219124l;
        AbstractC34822k<Object> abstractC34822k = this.f219126n;
        AbstractC68909e abstractC68909e = this.f219127o;
        if (abstractC6657h.mo28930g1()) {
            strMo4122f = abstractC6657h.mo4125i1();
        } else {
            EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
            if (enumC6659jMo28929g == EnumC6659j.END_OBJECT) {
                return;
            }
            EnumC6659j enumC6659j = EnumC6659j.FIELD_NAME;
            if (enumC6659jMo28929g != enumC6659j) {
                abstractC34818g.m103961N0(this, enumC6659j, null, new Object[0]);
            }
            strMo4122f = abstractC6657h.mo4122f();
        }
        while (strMo4122f != null) {
            Object objMo65110a = abstractC34826o.mo65110a(strMo4122f, abstractC34818g);
            EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
            C1268m.a aVar = this.f219134v;
            if (aVar == null || !aVar.m3964b(strMo4122f)) {
                try {
                    if (enumC6659jMo4128l1 != EnumC6659j.VALUE_NULL) {
                        Object obj = map.get(objMo65110a);
                        Object objDeserialize = obj != null ? abstractC68909e == null ? abstractC34822k.deserialize(abstractC6657h, abstractC34818g, obj) : abstractC34822k.deserializeWithType(abstractC6657h, abstractC34818g, abstractC68909e, obj) : abstractC68909e == null ? abstractC34822k.deserialize(abstractC6657h, abstractC34818g) : abstractC34822k.deserializeWithType(abstractC6657h, abstractC34818g, abstractC68909e);
                        if (objDeserialize != obj) {
                            map.put(objMo65110a, objDeserialize);
                        }
                    } else if (!this.f219070j) {
                        map.put(objMo65110a, this.f219069i.getNullValue(abstractC34818g));
                    }
                } catch (Exception e14) {
                    m172251u0(abstractC34818g, e14, map, strMo4122f);
                }
            } else {
                abstractC6657h.mo28945u1();
            }
            strMo4122f = abstractC6657h.mo4125i1();
        }
    }

    public C55344s(C55344s c55344s, AbstractC34826o abstractC34826o, AbstractC34822k<Object> abstractC34822k, AbstractC68909e abstractC68909e, InterfaceC44145r interfaceC44145r, Set<String> set, Set<String> set2) {
        super(c55344s, interfaceC44145r, c55344s.f219071k);
        this.f219124l = abstractC34826o;
        this.f219126n = abstractC34822k;
        this.f219127o = abstractC68909e;
        this.f219128p = c55344s.f219128p;
        this.f219130r = c55344s.f219130r;
        this.f219129q = c55344s.f219129q;
        this.f219131s = c55344s.f219131s;
        this.f219132t = set;
        this.f219133u = set2;
        this.f219134v = C1268m.m3960a(set, set2);
        this.f219125m = m172348w0(this.f219068h, abstractC34826o);
    }
}
