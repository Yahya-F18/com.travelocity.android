package sm3;

import com.google.crypto.tink.shaded.protobuf.AbstractC19241i;
import com.google.crypto.tink.shaded.protobuf.InterfaceC19266q0;
import java.security.GeneralSecurityException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Logger;
import sm3.C69400p;
import zm3.C88012a0;
import zm3.C88016c0;
import zm3.C88047y;
import zm3.EnumC88048z;

/* compiled from: Registry.java */
/* renamed from: sm3.r */
/* loaded from: classes10.dex */
public final class C69402r {

    /* renamed from: a */
    public static final Logger f278133a = Logger.getLogger(C69402r.class.getName());

    /* renamed from: b */
    public static final ConcurrentMap<String, d> f278134b = new ConcurrentHashMap();

    /* renamed from: c */
    public static final ConcurrentMap<String, c> f278135c = new ConcurrentHashMap();

    /* renamed from: d */
    public static final ConcurrentMap<String, Boolean> f278136d = new ConcurrentHashMap();

    /* renamed from: e */
    public static final ConcurrentMap<String, Object> f278137e = new ConcurrentHashMap();

    /* renamed from: f */
    public static final ConcurrentMap<Class<?>, InterfaceC69401q<?, ?>> f278138f = new ConcurrentHashMap();

    /* compiled from: Registry.java */
    /* renamed from: sm3.r$a */
    public class a implements d {

        /* renamed from: a */
        public final /* synthetic */ AbstractC69392h f278139a;

        public a(AbstractC69392h abstractC69392h) {
            this.f278139a = abstractC69392h;
        }

        @Override // sm3.C69402r.d
        /* renamed from: a */
        public Class<?> mo216765a() {
            return this.f278139a.getClass();
        }

        @Override // sm3.C69402r.d
        /* renamed from: b */
        public <Q> InterfaceC69389e<Q> mo216766b(Class<Q> cls) throws GeneralSecurityException {
            try {
                return new C69390f(this.f278139a, cls);
            } catch (IllegalArgumentException e14) {
                throw new GeneralSecurityException("Primitive type not supported", e14);
            }
        }

        @Override // sm3.C69402r.d
        /* renamed from: c */
        public Set<Class<?>> mo216767c() {
            return this.f278139a.m216695h();
        }

        @Override // sm3.C69402r.d
        /* renamed from: d */
        public InterfaceC69389e<?> mo216768d() {
            AbstractC69392h abstractC69392h = this.f278139a;
            return new C69390f(abstractC69392h, abstractC69392h.m216688a());
        }
    }

    /* compiled from: Registry.java */
    /* renamed from: sm3.r$b */
    public class b implements c {

        /* renamed from: a */
        public final /* synthetic */ AbstractC69392h f278140a;

        public b(AbstractC69392h abstractC69392h) {
            this.f278140a = abstractC69392h;
        }
    }

    /* compiled from: Registry.java */
    /* renamed from: sm3.r$c */
    public interface c {
    }

    /* compiled from: Registry.java */
    /* renamed from: sm3.r$d */
    public interface d {
        /* renamed from: a */
        Class<?> mo216765a();

        /* renamed from: b */
        <P> InterfaceC69389e<P> mo216766b(Class<P> cls) throws GeneralSecurityException;

        /* renamed from: c */
        Set<Class<?>> mo216767c();

        /* renamed from: d */
        InterfaceC69389e<?> mo216768d();
    }

    /* renamed from: a */
    public static <T> T m216745a(T t14) {
        t14.getClass();
        return t14;
    }

    /* renamed from: b */
    public static <KeyProtoT extends InterfaceC19266q0> d m216746b(AbstractC69392h<KeyProtoT> abstractC69392h) {
        return new a(abstractC69392h);
    }

    /* renamed from: c */
    public static <KeyProtoT extends InterfaceC19266q0> c m216747c(AbstractC69392h<KeyProtoT> abstractC69392h) {
        return new b(abstractC69392h);
    }

    /* renamed from: d */
    public static synchronized void m216748d(String str, Class<?> cls, boolean z14) throws GeneralSecurityException {
        ConcurrentMap<String, d> concurrentMap = f278134b;
        if (concurrentMap.containsKey(str)) {
            d dVar = concurrentMap.get(str);
            if (!dVar.mo216765a().equals(cls)) {
                f278133a.warning("Attempted overwrite of a registered key manager for key type " + str);
                throw new GeneralSecurityException(String.format("typeUrl (%s) is already registered with %s, cannot be re-registered with %s", str, dVar.mo216765a().getName(), cls.getName()));
            }
            if (z14 && !f278136d.get(str).booleanValue()) {
                throw new GeneralSecurityException("New keys are already disallowed for key type " + str);
            }
        }
    }

    /* renamed from: e */
    public static Class<?> m216749e(Class<?> cls) {
        InterfaceC69401q<?, ?> interfaceC69401q = f278138f.get(cls);
        if (interfaceC69401q == null) {
            return null;
        }
        return interfaceC69401q.mo216742a();
    }

    /* renamed from: f */
    public static synchronized d m216750f(String str) throws GeneralSecurityException {
        ConcurrentMap<String, d> concurrentMap;
        concurrentMap = f278134b;
        if (!concurrentMap.containsKey(str)) {
            throw new GeneralSecurityException("No key manager found for key type " + str);
        }
        return concurrentMap.get(str);
    }

    /* renamed from: g */
    public static <P> InterfaceC69389e<P> m216751g(String str, Class<P> cls) throws GeneralSecurityException {
        d dVarM216750f = m216750f(str);
        if (cls == null) {
            return (InterfaceC69389e<P>) dVarM216750f.mo216768d();
        }
        if (dVarM216750f.mo216767c().contains(cls)) {
            return dVarM216750f.mo216766b(cls);
        }
        throw new GeneralSecurityException("Primitive type " + cls.getName() + " not supported by key manager of type " + dVarM216750f.mo216765a() + ", supported primitives: " + m216763s(dVarM216750f.mo216767c()));
    }

    /* renamed from: h */
    public static <P> P m216752h(String str, AbstractC19241i abstractC19241i, Class<P> cls) throws GeneralSecurityException {
        return (P) m216754j(str, abstractC19241i, (Class) m216745a(cls));
    }

    /* renamed from: i */
    public static <P> P m216753i(String str, byte[] bArr, Class<P> cls) throws GeneralSecurityException {
        return (P) m216752h(str, AbstractC19241i.m52678m(bArr), cls);
    }

    /* renamed from: j */
    public static <P> P m216754j(String str, AbstractC19241i abstractC19241i, Class<P> cls) throws GeneralSecurityException {
        return (P) m216751g(str, cls).mo216678c(abstractC19241i);
    }

    /* renamed from: k */
    public static <P> C69400p<P> m216755k(C69393i c69393i, Class<P> cls) throws GeneralSecurityException {
        return m216756l(c69393i, null, cls);
    }

    /* renamed from: l */
    public static <P> C69400p<P> m216756l(C69393i c69393i, InterfaceC69389e<P> interfaceC69389e, Class<P> cls) throws GeneralSecurityException {
        return m216757m(c69393i, interfaceC69389e, (Class) m216745a(cls));
    }

    /* renamed from: m */
    public static <P> C69400p<P> m216757m(C69393i c69393i, InterfaceC69389e<P> interfaceC69389e, Class<P> cls) throws GeneralSecurityException {
        C69403s.m216772d(c69393i.m216709f());
        C69400p<P> c69400pM216730f = C69400p.m216730f(cls);
        for (C88016c0.c cVar : c69393i.m216709f().m276826J()) {
            if (cVar.m276844K() == EnumC88048z.ENABLED) {
                C69400p.b<P> bVarM216731a = c69400pM216730f.m216731a((interfaceC69389e == null || !interfaceC69389e.mo216676a(cVar.m276841H().m277098I())) ? (P) m216754j(cVar.m276841H().m277098I(), cVar.m276841H().m277099J(), cls) : interfaceC69389e.mo216678c(cVar.m276841H().m277099J()), cVar);
                if (cVar.m276842I() == c69393i.m216709f().m276827K()) {
                    c69400pM216730f.m216736g(bVarM216731a);
                }
            }
        }
        return c69400pM216730f;
    }

    /* renamed from: n */
    public static InterfaceC69389e<?> m216758n(String str) throws GeneralSecurityException {
        return m216750f(str).mo216768d();
    }

    /* renamed from: o */
    public static synchronized InterfaceC19266q0 m216759o(C88012a0 c88012a0) throws GeneralSecurityException {
        InterfaceC69389e<?> interfaceC69389eM216758n;
        interfaceC69389eM216758n = m216758n(c88012a0.m276803I());
        if (!f278136d.get(c88012a0.m276803I()).booleanValue()) {
            throw new GeneralSecurityException("newKey-operation not permitted for key type " + c88012a0.m276803I());
        }
        return interfaceC69389eM216758n.mo216679d(c88012a0.m276804J());
    }

    /* renamed from: p */
    public static synchronized C88047y m216760p(C88012a0 c88012a0) throws GeneralSecurityException {
        InterfaceC69389e<?> interfaceC69389eM216758n;
        interfaceC69389eM216758n = m216758n(c88012a0.m276803I());
        if (!f278136d.get(c88012a0.m276803I()).booleanValue()) {
            throw new GeneralSecurityException("newKey-operation not permitted for key type " + c88012a0.m276803I());
        }
        return interfaceC69389eM216758n.mo216677b(c88012a0.m276804J());
    }

    /* renamed from: q */
    public static synchronized <KeyProtoT extends InterfaceC19266q0> void m216761q(AbstractC69392h<KeyProtoT> abstractC69392h, boolean z14) throws GeneralSecurityException {
        try {
            if (abstractC69392h == null) {
                throw new IllegalArgumentException("key manager must be non-null.");
            }
            String strMo216690c = abstractC69392h.mo216690c();
            m216748d(strMo216690c, abstractC69392h.getClass(), z14);
            ConcurrentMap<String, d> concurrentMap = f278134b;
            if (!concurrentMap.containsKey(strMo216690c)) {
                concurrentMap.put(strMo216690c, m216746b(abstractC69392h));
                f278135c.put(strMo216690c, m216747c(abstractC69392h));
            }
            f278136d.put(strMo216690c, Boolean.valueOf(z14));
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* renamed from: r */
    public static synchronized <B, P> void m216762r(InterfaceC69401q<B, P> interfaceC69401q) throws GeneralSecurityException {
        try {
            if (interfaceC69401q == null) {
                throw new IllegalArgumentException("wrapper must be non-null");
            }
            Class<P> clsMo216743b = interfaceC69401q.mo216743b();
            ConcurrentMap<Class<?>, InterfaceC69401q<?, ?>> concurrentMap = f278138f;
            if (concurrentMap.containsKey(clsMo216743b)) {
                InterfaceC69401q<?, ?> interfaceC69401q2 = concurrentMap.get(clsMo216743b);
                if (!interfaceC69401q.getClass().equals(interfaceC69401q2.getClass())) {
                    f278133a.warning("Attempted overwrite of a registered SetWrapper for type " + clsMo216743b);
                    throw new GeneralSecurityException(String.format("SetWrapper for primitive (%s) is already registered to be %s, cannot be re-registered with %s", clsMo216743b.getName(), interfaceC69401q2.getClass().getName(), interfaceC69401q.getClass().getName()));
                }
            }
            concurrentMap.put(clsMo216743b, interfaceC69401q);
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* renamed from: s */
    public static String m216763s(Set<Class<?>> set) {
        StringBuilder sb4 = new StringBuilder();
        boolean z14 = true;
        for (Class<?> cls : set) {
            if (!z14) {
                sb4.append(", ");
            }
            sb4.append(cls.getCanonicalName());
            z14 = false;
        }
        return sb4.toString();
    }

    /* renamed from: t */
    public static <B, P> P m216764t(C69400p<B> c69400p, Class<P> cls) throws GeneralSecurityException {
        InterfaceC69401q<?, ?> interfaceC69401q = f278138f.get(cls);
        if (interfaceC69401q == null) {
            throw new GeneralSecurityException("No wrapper found for " + c69400p.m216734d().getName());
        }
        if (interfaceC69401q.mo216742a().equals(c69400p.m216734d())) {
            return (P) interfaceC69401q.mo216744c(c69400p);
        }
        throw new GeneralSecurityException("Wrong input primitive class, expected " + interfaceC69401q.mo216742a() + ", got " + c69400p.m216734d());
    }
}
