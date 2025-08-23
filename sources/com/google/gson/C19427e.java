package com.google.gson;

import com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import op3.C58186c;
import op3.C58187d;
import op3.C58190g;
import op3.C58194k;
import op3.C58196m;
import pp3.AbstractC60796l;
import pp3.C60785a;
import pp3.C60786b;
import pp3.C60787c;
import pp3.C60789e;
import pp3.C60790f;
import pp3.C60791g;
import pp3.C60792h;
import pp3.C60793i;
import pp3.C60794j;
import pp3.C60795k;
import pp3.C60799o;
import sp3.C69547d;
import tp3.C73923a;
import up3.C76131a;
import up3.C76133c;
import up3.EnumC76132b;

/* compiled from: Gson.java */
/* renamed from: com.google.gson.e */
/* loaded from: classes10.dex */
public final class C19427e {

    /* renamed from: A */
    public static final InterfaceC19426d f64236A = EnumC19425c.f64228d;

    /* renamed from: B */
    public static final InterfaceC19443u f64237B = EnumC19442t.f64302d;

    /* renamed from: C */
    public static final InterfaceC19443u f64238C = EnumC19442t.f64303e;

    /* renamed from: z */
    public static final String f64239z = null;

    /* renamed from: a */
    public final ThreadLocal<Map<C73923a<?>, AbstractC19444v<?>>> f64240a;

    /* renamed from: b */
    public final ConcurrentMap<C73923a<?>, AbstractC19444v<?>> f64241b;

    /* renamed from: c */
    public final C58186c f64242c;

    /* renamed from: d */
    public final C60789e f64243d;

    /* renamed from: e */
    public final List<InterfaceC19445w> f64244e;

    /* renamed from: f */
    public final C58187d f64245f;

    /* renamed from: g */
    public final InterfaceC19426d f64246g;

    /* renamed from: h */
    public final Map<Type, InterfaceC19429g<?>> f64247h;

    /* renamed from: i */
    public final boolean f64248i;

    /* renamed from: j */
    public final boolean f64249j;

    /* renamed from: k */
    public final boolean f64250k;

    /* renamed from: l */
    public final boolean f64251l;

    /* renamed from: m */
    public final boolean f64252m;

    /* renamed from: n */
    public final boolean f64253n;

    /* renamed from: o */
    public final boolean f64254o;

    /* renamed from: p */
    public final boolean f64255p;

    /* renamed from: q */
    public final String f64256q;

    /* renamed from: r */
    public final int f64257r;

    /* renamed from: s */
    public final int f64258s;

    /* renamed from: t */
    public final EnumC19440r f64259t;

    /* renamed from: u */
    public final List<InterfaceC19445w> f64260u;

    /* renamed from: v */
    public final List<InterfaceC19445w> f64261v;

    /* renamed from: w */
    public final InterfaceC19443u f64262w;

    /* renamed from: x */
    public final InterfaceC19443u f64263x;

    /* renamed from: y */
    public final List<InterfaceC19441s> f64264y;

    /* compiled from: Gson.java */
    /* renamed from: com.google.gson.e$a */
    public class a extends AbstractC19444v<Number> {
        public a() {
        }

        @Override // com.google.gson.AbstractC19444v
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Double read(C76131a c76131a) throws IOException {
            if (c76131a.mo189855I() != EnumC76132b.NULL) {
                return Double.valueOf(c76131a.nextDouble());
            }
            c76131a.mo189867y();
            return null;
        }

        @Override // com.google.gson.AbstractC19444v
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(C76133c c76133c, Number number) throws IOException {
            if (number == null) {
                c76133c.mo189884x();
                return;
            }
            double dDoubleValue = number.doubleValue();
            C19427e.m53892d(dDoubleValue);
            c76133c.mo189871c0(dDoubleValue);
        }
    }

    /* compiled from: Gson.java */
    /* renamed from: com.google.gson.e$b */
    public class b extends AbstractC19444v<Number> {
        public b() {
        }

        @Override // com.google.gson.AbstractC19444v
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float read(C76131a c76131a) throws IOException {
            if (c76131a.mo189855I() != EnumC76132b.NULL) {
                return Float.valueOf((float) c76131a.nextDouble());
            }
            c76131a.mo189867y();
            return null;
        }

        @Override // com.google.gson.AbstractC19444v
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(C76133c c76133c, Number number) throws IOException {
            if (number == null) {
                c76133c.mo189884x();
                return;
            }
            float fFloatValue = number.floatValue();
            C19427e.m53892d(fFloatValue);
            if (!(number instanceof Float)) {
                number = Float.valueOf(fFloatValue);
            }
            c76133c.mo189877l0(number);
        }
    }

    /* compiled from: Gson.java */
    /* renamed from: com.google.gson.e$c */
    public class c extends AbstractC19444v<Number> {
        @Override // com.google.gson.AbstractC19444v
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Number read(C76131a c76131a) throws IOException {
            if (c76131a.mo189855I() != EnumC76132b.NULL) {
                return Long.valueOf(c76131a.nextLong());
            }
            c76131a.mo189867y();
            return null;
        }

        @Override // com.google.gson.AbstractC19444v
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(C76133c c76133c, Number number) throws IOException {
            if (number == null) {
                c76133c.mo189884x();
            } else {
                c76133c.mo189878m0(number.toString());
            }
        }
    }

    /* compiled from: Gson.java */
    /* renamed from: com.google.gson.e$d */
    public class d extends AbstractC19444v<AtomicLong> {

        /* renamed from: a */
        public final /* synthetic */ AbstractC19444v f64267a;

        public d(AbstractC19444v abstractC19444v) {
            this.f64267a = abstractC19444v;
        }

        @Override // com.google.gson.AbstractC19444v
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AtomicLong read(C76131a c76131a) throws IOException {
            return new AtomicLong(((Number) this.f64267a.read(c76131a)).longValue());
        }

        @Override // com.google.gson.AbstractC19444v
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(C76133c c76133c, AtomicLong atomicLong) throws IOException {
            this.f64267a.write(c76133c, Long.valueOf(atomicLong.get()));
        }
    }

    /* compiled from: Gson.java */
    /* renamed from: com.google.gson.e$e */
    public class e extends AbstractC19444v<AtomicLongArray> {

        /* renamed from: a */
        public final /* synthetic */ AbstractC19444v f64268a;

        public e(AbstractC19444v abstractC19444v) {
            this.f64268a = abstractC19444v;
        }

        @Override // com.google.gson.AbstractC19444v
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AtomicLongArray read(C76131a c76131a) throws IOException {
            ArrayList arrayList = new ArrayList();
            c76131a.mo189856a();
            while (c76131a.hasNext()) {
                arrayList.add(Long.valueOf(((Number) this.f64268a.read(c76131a)).longValue()));
            }
            c76131a.mo189858f();
            int size = arrayList.size();
            AtomicLongArray atomicLongArray = new AtomicLongArray(size);
            for (int i14 = 0; i14 < size; i14++) {
                atomicLongArray.set(i14, ((Long) arrayList.get(i14)).longValue());
            }
            return atomicLongArray;
        }

        @Override // com.google.gson.AbstractC19444v
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(C76133c c76133c, AtomicLongArray atomicLongArray) throws IOException {
            c76133c.mo189870c();
            int length = atomicLongArray.length();
            for (int i14 = 0; i14 < length; i14++) {
                this.f64268a.write(c76133c, Long.valueOf(atomicLongArray.get(i14)));
            }
            c76133c.mo189873f();
        }
    }

    /* compiled from: Gson.java */
    /* renamed from: com.google.gson.e$f */
    public static class f<T> extends AbstractC60796l<T> {

        /* renamed from: a */
        public AbstractC19444v<T> f64269a = null;

        /* renamed from: b */
        private AbstractC19444v<T> m53930b() {
            AbstractC19444v<T> abstractC19444v = this.f64269a;
            if (abstractC19444v != null) {
                return abstractC19444v;
            }
            throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        }

        @Override // pp3.AbstractC60796l
        /* renamed from: a */
        public AbstractC19444v<T> mo53931a() {
            return m53930b();
        }

        /* renamed from: c */
        public void m53932c(AbstractC19444v<T> abstractC19444v) {
            if (this.f64269a != null) {
                throw new AssertionError("Delegate is already set");
            }
            this.f64269a = abstractC19444v;
        }

        @Override // com.google.gson.AbstractC19444v
        public T read(C76131a c76131a) throws IOException {
            return m53930b().read(c76131a);
        }

        @Override // com.google.gson.AbstractC19444v
        public void write(C76133c c76133c, T t14) throws IOException {
            m53930b().write(c76133c, t14);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C19427e() {
        C58187d c58187d = C58187d.f231454j;
        InterfaceC19426d interfaceC19426d = f64236A;
        Map map = Collections.EMPTY_MAP;
        EnumC19440r enumC19440r = EnumC19440r.f64294d;
        String str = f64239z;
        List list = Collections.EMPTY_LIST;
        this(c58187d, interfaceC19426d, map, false, false, false, true, false, false, false, true, enumC19440r, str, 2, 2, list, list, list, f64237B, f64238C, list);
    }

    /* renamed from: a */
    public static void m53889a(Object obj, C76131a c76131a) {
        if (obj != null) {
            try {
                if (c76131a.mo189855I() == EnumC76132b.END_DOCUMENT) {
                } else {
                    throw new JsonSyntaxException("JSON document was not fully consumed.");
                }
            } catch (MalformedJsonException e14) {
                throw new JsonSyntaxException(e14);
            } catch (IOException e15) {
                throw new JsonIOException(e15);
            }
        }
    }

    /* renamed from: b */
    public static AbstractC19444v<AtomicLong> m53890b(AbstractC19444v<Number> abstractC19444v) {
        return new d(abstractC19444v).nullSafe();
    }

    /* renamed from: c */
    public static AbstractC19444v<AtomicLongArray> m53891c(AbstractC19444v<Number> abstractC19444v) {
        return new e(abstractC19444v).nullSafe();
    }

    /* renamed from: d */
    public static void m53892d(double d14) {
        if (Double.isNaN(d14) || Double.isInfinite(d14)) {
            throw new IllegalArgumentException(d14 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    /* renamed from: t */
    public static AbstractC19444v<Number> m53893t(EnumC19440r enumC19440r) {
        return enumC19440r == EnumC19440r.f64294d ? C60799o.f242005t : new c();
    }

    /* renamed from: A */
    public void m53894A(AbstractC19433k abstractC19433k, C76133c c76133c) throws JsonIOException {
        boolean zM238434m = c76133c.m238434m();
        c76133c.m238426Q(true);
        boolean zM238433l = c76133c.m238433l();
        c76133c.m238424J(this.f64251l);
        boolean zM238432h = c76133c.m238432h();
        c76133c.m238427Y(this.f64248i);
        try {
            try {
                C58196m.m182077b(abstractC19433k, c76133c);
            } catch (IOException e14) {
                throw new JsonIOException(e14);
            } catch (AssertionError e15) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e15.getMessage(), e15);
            }
        } finally {
            c76133c.m238426Q(zM238434m);
            c76133c.m238424J(zM238433l);
            c76133c.m238427Y(zM238432h);
        }
    }

    /* renamed from: B */
    public void m53895B(Object obj, Type type, Appendable appendable) throws JsonIOException {
        try {
            m53896C(obj, type, m53915v(C58196m.m182078c(appendable)));
        } catch (IOException e14) {
            throw new JsonIOException(e14);
        }
    }

    /* renamed from: C */
    public void m53896C(Object obj, Type type, C76133c c76133c) throws JsonIOException {
        AbstractC19444v abstractC19444vM53912r = m53912r(C73923a.get(type));
        boolean zM238434m = c76133c.m238434m();
        c76133c.m238426Q(true);
        boolean zM238433l = c76133c.m238433l();
        c76133c.m238424J(this.f64251l);
        boolean zM238432h = c76133c.m238432h();
        c76133c.m238427Y(this.f64248i);
        try {
            try {
                abstractC19444vM53912r.write(c76133c, obj);
            } catch (IOException e14) {
                throw new JsonIOException(e14);
            } catch (AssertionError e15) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e15.getMessage(), e15);
            }
        } finally {
            c76133c.m238426Q(zM238434m);
            c76133c.m238424J(zM238433l);
            c76133c.m238427Y(zM238432h);
        }
    }

    /* renamed from: D */
    public AbstractC19433k m53897D(Object obj) {
        return obj == null ? C19434l.f64291d : m53898E(obj, obj.getClass());
    }

    /* renamed from: E */
    public AbstractC19433k m53898E(Object obj, Type type) throws JsonIOException {
        C60791g c60791g = new C60791g();
        m53896C(obj, type, c60791g);
        return c60791g.m189880q0();
    }

    /* renamed from: e */
    public final AbstractC19444v<Number> m53899e(boolean z14) {
        return z14 ? C60799o.f242007v : new a();
    }

    /* renamed from: f */
    public final AbstractC19444v<Number> m53900f(boolean z14) {
        return z14 ? C60799o.f242006u : new b();
    }

    /* renamed from: g */
    public <T> T m53901g(AbstractC19433k abstractC19433k, Class<T> cls) throws JsonSyntaxException {
        return (T) C58194k.m182072b(cls).cast(m53903i(abstractC19433k, C73923a.get((Class) cls)));
    }

    /* renamed from: h */
    public <T> T m53902h(AbstractC19433k abstractC19433k, Type type) throws JsonSyntaxException {
        return (T) m53903i(abstractC19433k, C73923a.get(type));
    }

    /* renamed from: i */
    public <T> T m53903i(AbstractC19433k abstractC19433k, C73923a<T> c73923a) throws JsonSyntaxException {
        if (abstractC19433k == null) {
            return null;
        }
        return (T) m53910p(new C60790f(abstractC19433k), c73923a);
    }

    /* renamed from: j */
    public <T> T m53904j(Reader reader, Class<T> cls) throws JsonSyntaxException, JsonIOException {
        return (T) C58194k.m182072b(cls).cast(m53905k(reader, C73923a.get((Class) cls)));
    }

    /* renamed from: k */
    public <T> T m53905k(Reader reader, C73923a<T> c73923a) throws JsonSyntaxException, JsonIOException {
        C76131a c76131aM53914u = m53914u(reader);
        T t14 = (T) m53910p(c76131aM53914u, c73923a);
        m53889a(t14, c76131aM53914u);
        return t14;
    }

    /* renamed from: l */
    public <T> T m53906l(String str, Class<T> cls) throws JsonSyntaxException {
        return (T) C58194k.m182072b(cls).cast(m53908n(str, C73923a.get((Class) cls)));
    }

    /* renamed from: m */
    public <T> T m53907m(String str, Type type) throws JsonSyntaxException {
        return (T) m53908n(str, C73923a.get(type));
    }

    /* renamed from: n */
    public <T> T m53908n(String str, C73923a<T> c73923a) throws JsonSyntaxException {
        if (str == null) {
            return null;
        }
        return (T) m53905k(new StringReader(str), c73923a);
    }

    /* renamed from: o */
    public <T> T m53909o(C76131a c76131a, Type type) throws JsonSyntaxException, JsonIOException {
        return (T) m53910p(c76131a, C73923a.get(type));
    }

    /* renamed from: p */
    public <T> T m53910p(C76131a c76131a, C73923a<T> c73923a) throws JsonSyntaxException, JsonIOException {
        boolean zM238416r = c76131a.m238416r();
        boolean z14 = true;
        c76131a.m238406Z(true);
        try {
            try {
                try {
                    c76131a.mo189855I();
                    z14 = false;
                    return m53912r(c73923a).read(c76131a);
                } catch (AssertionError e14) {
                    throw new AssertionError("AssertionError (GSON 2.10.1): " + e14.getMessage(), e14);
                } catch (IllegalStateException e15) {
                    throw new JsonSyntaxException(e15);
                }
            } catch (EOFException e16) {
                if (!z14) {
                    throw new JsonSyntaxException(e16);
                }
                c76131a.m238406Z(zM238416r);
                return null;
            } catch (IOException e17) {
                throw new JsonSyntaxException(e17);
            }
        } finally {
            c76131a.m238406Z(zM238416r);
        }
    }

    /* renamed from: q */
    public <T> AbstractC19444v<T> m53911q(Class<T> cls) {
        return m53912r(C73923a.get((Class) cls));
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0051, code lost:
    
        r2.m53932c(r4);
        r0.put(r7, r4);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> com.google.gson.AbstractC19444v<T> m53912r(tp3.C73923a<T> r7) {
        /*
            r6 = this;
            java.lang.String r0 = "type must not be null"
            java.util.Objects.requireNonNull(r7, r0)
            java.util.concurrent.ConcurrentMap<tp3.a<?>, com.google.gson.v<?>> r0 = r6.f64241b
            java.lang.Object r0 = r0.get(r7)
            com.google.gson.v r0 = (com.google.gson.AbstractC19444v) r0
            if (r0 == 0) goto L10
            return r0
        L10:
            java.lang.ThreadLocal<java.util.Map<tp3.a<?>, com.google.gson.v<?>>> r0 = r6.f64240a
            java.lang.Object r0 = r0.get()
            java.util.Map r0 = (java.util.Map) r0
            if (r0 != 0) goto L26
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.ThreadLocal<java.util.Map<tp3.a<?>, com.google.gson.v<?>>> r1 = r6.f64240a
            r1.set(r0)
            r1 = 1
            goto L30
        L26:
            java.lang.Object r1 = r0.get(r7)
            com.google.gson.v r1 = (com.google.gson.AbstractC19444v) r1
            if (r1 == 0) goto L2f
            return r1
        L2f:
            r1 = 0
        L30:
            com.google.gson.e$f r2 = new com.google.gson.e$f     // Catch: java.lang.Throwable -> L58
            r2.<init>()     // Catch: java.lang.Throwable -> L58
            r0.put(r7, r2)     // Catch: java.lang.Throwable -> L58
            java.util.List<com.google.gson.w> r3 = r6.f64244e     // Catch: java.lang.Throwable -> L58
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L58
            r4 = 0
        L3f:
            boolean r5 = r3.hasNext()     // Catch: java.lang.Throwable -> L58
            if (r5 == 0) goto L5a
            java.lang.Object r4 = r3.next()     // Catch: java.lang.Throwable -> L58
            com.google.gson.w r4 = (com.google.gson.InterfaceC19445w) r4     // Catch: java.lang.Throwable -> L58
            com.google.gson.v r4 = r4.create(r6, r7)     // Catch: java.lang.Throwable -> L58
            if (r4 == 0) goto L3f
            r2.m53932c(r4)     // Catch: java.lang.Throwable -> L58
            r0.put(r7, r4)     // Catch: java.lang.Throwable -> L58
            goto L5a
        L58:
            r7 = move-exception
            goto L82
        L5a:
            if (r1 == 0) goto L61
            java.lang.ThreadLocal<java.util.Map<tp3.a<?>, com.google.gson.v<?>>> r2 = r6.f64240a
            r2.remove()
        L61:
            if (r4 == 0) goto L6b
            if (r1 == 0) goto L6a
            java.util.concurrent.ConcurrentMap<tp3.a<?>, com.google.gson.v<?>> r6 = r6.f64241b
            r6.putAll(r0)
        L6a:
            return r4
        L6b:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "GSON (2.10.1) cannot handle "
            r0.append(r1)
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            r6.<init>(r7)
            throw r6
        L82:
            if (r1 == 0) goto L89
            java.lang.ThreadLocal<java.util.Map<tp3.a<?>, com.google.gson.v<?>>> r6 = r6.f64240a
            r6.remove()
        L89:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.C19427e.m53912r(tp3.a):com.google.gson.v");
    }

    /* renamed from: s */
    public <T> AbstractC19444v<T> m53913s(InterfaceC19445w interfaceC19445w, C73923a<T> c73923a) {
        if (!this.f64244e.contains(interfaceC19445w)) {
            interfaceC19445w = this.f64243d;
        }
        boolean z14 = false;
        for (InterfaceC19445w interfaceC19445w2 : this.f64244e) {
            if (z14) {
                AbstractC19444v<T> abstractC19444vCreate = interfaceC19445w2.create(this, c73923a);
                if (abstractC19444vCreate != null) {
                    return abstractC19444vCreate;
                }
            } else if (interfaceC19445w2 == interfaceC19445w) {
                z14 = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + c73923a);
    }

    public String toString() {
        return "{serializeNulls:" + this.f64248i + ",factories:" + this.f64244e + ",instanceCreators:" + this.f64242c + "}";
    }

    /* renamed from: u */
    public C76131a m53914u(Reader reader) {
        C76131a c76131a = new C76131a(reader);
        c76131a.m238406Z(this.f64253n);
        return c76131a;
    }

    /* renamed from: v */
    public C76133c m53915v(Writer writer) throws IOException {
        if (this.f64250k) {
            writer.write(")]}'\n");
        }
        C76133c c76133c = new C76133c(writer);
        if (this.f64252m) {
            c76133c.m238425O("  ");
        }
        c76133c.m238424J(this.f64251l);
        c76133c.m238426Q(this.f64253n);
        c76133c.m238427Y(this.f64248i);
        return c76133c;
    }

    /* renamed from: w */
    public String m53916w(AbstractC19433k abstractC19433k) throws JsonIOException {
        StringWriter stringWriter = new StringWriter();
        m53919z(abstractC19433k, stringWriter);
        return stringWriter.toString();
    }

    /* renamed from: x */
    public String m53917x(Object obj) {
        return obj == null ? m53916w(C19434l.f64291d) : m53918y(obj, obj.getClass());
    }

    /* renamed from: y */
    public String m53918y(Object obj, Type type) throws JsonIOException {
        StringWriter stringWriter = new StringWriter();
        m53895B(obj, type, stringWriter);
        return stringWriter.toString();
    }

    /* renamed from: z */
    public void m53919z(AbstractC19433k abstractC19433k, Appendable appendable) throws JsonIOException {
        try {
            m53894A(abstractC19433k, m53915v(C58196m.m182078c(appendable)));
        } catch (IOException e14) {
            throw new JsonIOException(e14);
        }
    }

    public C19427e(C58187d c58187d, InterfaceC19426d interfaceC19426d, Map<Type, InterfaceC19429g<?>> map, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z24, boolean z25, EnumC19440r enumC19440r, String str, int i14, int i15, List<InterfaceC19445w> list, List<InterfaceC19445w> list2, List<InterfaceC19445w> list3, InterfaceC19443u interfaceC19443u, InterfaceC19443u interfaceC19443u2, List<InterfaceC19441s> list4) {
        this.f64240a = new ThreadLocal<>();
        this.f64241b = new ConcurrentHashMap();
        this.f64245f = c58187d;
        this.f64246g = interfaceC19426d;
        this.f64247h = map;
        C58186c c58186c = new C58186c(map, z25, list4);
        this.f64242c = c58186c;
        this.f64248i = z14;
        this.f64249j = z15;
        this.f64250k = z16;
        this.f64251l = z17;
        this.f64252m = z18;
        this.f64253n = z19;
        this.f64254o = z24;
        this.f64255p = z25;
        this.f64259t = enumC19440r;
        this.f64256q = str;
        this.f64257r = i14;
        this.f64258s = i15;
        this.f64260u = list;
        this.f64261v = list2;
        this.f64262w = interfaceC19443u;
        this.f64263x = interfaceC19443u2;
        this.f64264y = list4;
        ArrayList arrayList = new ArrayList();
        arrayList.add(C60799o.f241984W);
        arrayList.add(C60794j.m189893a(interfaceC19443u));
        arrayList.add(c58187d);
        arrayList.addAll(list3);
        arrayList.add(C60799o.f241964C);
        arrayList.add(C60799o.f241998m);
        arrayList.add(C60799o.f241992g);
        arrayList.add(C60799o.f241994i);
        arrayList.add(C60799o.f241996k);
        AbstractC19444v<Number> abstractC19444vM53893t = m53893t(enumC19440r);
        arrayList.add(C60799o.m189918b(Long.TYPE, Long.class, abstractC19444vM53893t));
        arrayList.add(C60799o.m189918b(Double.TYPE, Double.class, m53899e(z24)));
        arrayList.add(C60799o.m189918b(Float.TYPE, Float.class, m53900f(z24)));
        arrayList.add(C60793i.m189889a(interfaceC19443u2));
        arrayList.add(C60799o.f242000o);
        arrayList.add(C60799o.f242002q);
        arrayList.add(C60799o.m189917a(AtomicLong.class, m53890b(abstractC19444vM53893t)));
        arrayList.add(C60799o.m189917a(AtomicLongArray.class, m53891c(abstractC19444vM53893t)));
        arrayList.add(C60799o.f242004s);
        arrayList.add(C60799o.f242009x);
        arrayList.add(C60799o.f241966E);
        arrayList.add(C60799o.f241968G);
        arrayList.add(C60799o.m189917a(BigDecimal.class, C60799o.f242011z));
        arrayList.add(C60799o.m189917a(BigInteger.class, C60799o.f241962A));
        arrayList.add(C60799o.m189917a(C58190g.class, C60799o.f241963B));
        arrayList.add(C60799o.f241970I);
        arrayList.add(C60799o.f241972K);
        arrayList.add(C60799o.f241976O);
        arrayList.add(C60799o.f241978Q);
        arrayList.add(C60799o.f241982U);
        arrayList.add(C60799o.f241974M);
        arrayList.add(C60799o.f241989d);
        arrayList.add(C60787c.f241886b);
        arrayList.add(C60799o.f241980S);
        if (C69547d.f278728a) {
            arrayList.add(C69547d.f278732e);
            arrayList.add(C69547d.f278731d);
            arrayList.add(C69547d.f278733f);
        }
        arrayList.add(C60785a.f241880c);
        arrayList.add(C60799o.f241987b);
        arrayList.add(new C60786b(c58186c));
        arrayList.add(new C60792h(c58186c, z15));
        C60789e c60789e = new C60789e(c58186c);
        this.f64243d = c60789e;
        arrayList.add(c60789e);
        arrayList.add(C60799o.f241985X);
        arrayList.add(new C60795k(c58186c, interfaceC19426d, c58187d, c60789e, list4));
        this.f64244e = Collections.unmodifiableList(arrayList);
    }
}
