package zi0;

import aj0.AbstractC1047a;
import aj0.C1048b;
import android.os.StrictMode;
import bf0.InterfaceC6448a;
import bj0.C6619a;
import bj0.InterfaceC6620b;
import cj0.C8281e;
import cj0.C8284h;
import cj0.C8285i;
import dj0.C22113a;
import ej0.AbstractC24942m;
import fs3.InterfaceC27986a;
import fs3.InterfaceC27987b;
import fs3.InterfaceC27988c;
import fs3.InterfaceC27989d;
import hs3.InterfaceC32968a;
import hs3.InterfaceC32969b;
import hs3.InterfaceC32971d;
import java.io.Closeable;
import java.lang.ref.WeakReference;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.SortedSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;
import ti0.C72590a;
import ui0.InterfaceC75701a;
import ui0.InterfaceC75702b;
import vi0.InterfaceC77822d;
import vi0.InterfaceC77825g;
import xi0.C83017a;
import xi0.InterfaceC83018b;
import yi0.InterfaceC85491a;

/* compiled from: DDTracer.java */
/* renamed from: zi0.f */
/* loaded from: classes17.dex */
public class C87436f implements InterfaceC27989d, Closeable {

    /* renamed from: s */
    public static final BigInteger f362038s;

    /* renamed from: t */
    public static final BigInteger f362039t;

    /* renamed from: u */
    public static final BigInteger f362040u;

    /* renamed from: d */
    public final String f362041d;

    /* renamed from: e */
    public final InterfaceC83018b f362042e;

    /* renamed from: f */
    public final InterfaceC77825g f362043f;

    /* renamed from: g */
    public final InterfaceC27986a f362044g;

    /* renamed from: h */
    public final Map<String, String> f362045h;

    /* renamed from: i */
    public final Map<String, String> f362046i;

    /* renamed from: j */
    public final Map<String, String> f362047j;

    /* renamed from: k */
    public final int f362048k;

    /* renamed from: l */
    public final Thread f362049l;

    /* renamed from: m */
    public final Map<String, List<AbstractC1047a>> f362050m;

    /* renamed from: n */
    public final SortedSet<InterfaceC75702b> f362051n;

    /* renamed from: o */
    public final C8284h.d f362052o;

    /* renamed from: p */
    public final C8284h.c f362053p;

    /* renamed from: q */
    public final AbstractC24942m f362054q;

    /* renamed from: r */
    public final Random f362055r;

    /* compiled from: DDTracer.java */
    /* renamed from: zi0.f$a */
    public class a implements Comparator<InterfaceC75702b> {
        public a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(InterfaceC75702b interfaceC75702b, InterfaceC75702b interfaceC75702b2) {
            return Integer.compare(interfaceC75702b.m237191a(), interfaceC75702b2.m237191a());
        }
    }

    /* compiled from: DDTracer.java */
    /* renamed from: zi0.f$b */
    public class b implements InterfaceC27989d.a {

        /* renamed from: b */
        public final InterfaceC27986a f362057b;

        /* renamed from: c */
        public final String f362058c;

        /* renamed from: d */
        public final Map<String, Object> f362059d;

        /* renamed from: e */
        public long f362060e;

        /* renamed from: f */
        public InterfaceC27988c f362061f;

        /* renamed from: g */
        public String f362062g;

        /* renamed from: h */
        public String f362063h;

        /* renamed from: i */
        public String f362064i;

        /* renamed from: j */
        public boolean f362065j;

        /* renamed from: k */
        public String f362066k;

        /* renamed from: l */
        public boolean f362067l = false;

        /* renamed from: m */
        public InterfaceC87439i f362068m = new C87438h();

        /* renamed from: n */
        public InterfaceC6448a f362069n = InterfaceC6448a.INSTANCE.m28024a();

        public b(String str, InterfaceC27986a interfaceC27986a) {
            this.f362059d = new LinkedHashMap(C87436f.this.f362046i);
            this.f362058c = str;
            this.f362057b = interfaceC27986a;
        }

        @Override // fs3.InterfaceC27989d.a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public b mo83376b(InterfaceC27987b interfaceC27987b) {
            return mo83375a(interfaceC27987b == null ? null : interfaceC27987b.mo83370e());
        }

        @Override // fs3.InterfaceC27989d.a
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public b mo83375a(InterfaceC27988c interfaceC27988c) {
            this.f362061f = interfaceC27988c;
            return this;
        }

        /* renamed from: f */
        public final C87435e m274712f() {
            BigInteger bigIntegerM274714h;
            BigInteger bigIntegerM33963g;
            Map<String, String> mapM33961e;
            String strM33974c;
            C87451u c87451u;
            String str;
            InterfaceC27987b interfaceC27987bMo64777a;
            BigInteger bigIntegerM274713g = m274713g();
            InterfaceC27988c interfaceC27988cMo83370e = this.f362061f;
            if (interfaceC27988cMo83370e == null && !this.f362067l && (interfaceC27987bMo64777a = this.f362057b.mo64777a()) != null) {
                interfaceC27988cMo83370e = interfaceC27987bMo64777a.mo83370e();
            }
            int i14 = Integer.MIN_VALUE;
            if (interfaceC27988cMo83370e instanceof C87435e) {
                C87435e c87435e = (C87435e) interfaceC27988cMo83370e;
                bigIntegerM274714h = c87435e.m274684r();
                bigIntegerM33963g = c87435e.m274681o();
                mapM33961e = c87435e.m274672f();
                c87451u = c87435e.m274683q();
                if (this.f362062g == null) {
                    this.f362062g = c87435e.m274680n();
                }
                str = null;
            } else {
                if (interfaceC27988cMo83370e instanceof C8281e) {
                    C8281e c8281e = (C8281e) interfaceC27988cMo83370e;
                    BigInteger bigIntegerM33964h = c8281e.m33964h();
                    bigIntegerM33963g = c8281e.m33963g();
                    int iM33962f = c8281e.m33962f();
                    mapM33961e = c8281e.m33961e();
                    bigIntegerM274714h = bigIntegerM33964h;
                    i14 = iM33962f;
                } else {
                    bigIntegerM274714h = m274714h();
                    bigIntegerM33963g = BigInteger.ZERO;
                    mapM33961e = null;
                }
                if (interfaceC27988cMo83370e instanceof C8285i) {
                    C8285i c8285i = (C8285i) interfaceC27988cMo83370e;
                    this.f362059d.putAll(c8285i.m33975d());
                    strM33974c = c8285i.m33974c();
                } else {
                    strM33974c = this.f362064i;
                }
                this.f362059d.putAll(C87436f.this.f362045h);
                c87451u = new C87451u(C87436f.this, bigIntegerM274714h, this.f362069n);
                str = strM33974c;
            }
            Map<String, String> map = mapM33961e;
            C87451u c87451u2 = c87451u;
            int i15 = i14;
            BigInteger bigInteger = bigIntegerM33963g;
            if (this.f362062g == null) {
                this.f362062g = C87436f.this.f362041d;
            }
            String str2 = this.f362058c;
            if (str2 == null) {
                str2 = this.f362063h;
            }
            String str3 = str2;
            String str4 = this.f362062g;
            String str5 = this.f362063h;
            boolean z14 = this.f362065j;
            String str6 = this.f362066k;
            Map<String, Object> map2 = this.f362059d;
            C87436f c87436f = C87436f.this;
            C87435e c87435e2 = new C87435e(bigIntegerM274714h, bigIntegerM274713g, bigInteger, str4, str3, str5, i15, str, map, z14, str6, map2, c87451u2, c87436f, c87436f.f362047j, this.f362069n);
            for (Map.Entry<String, Object> entry : this.f362059d.entrySet()) {
                if (entry.getValue() == null) {
                    c87435e2.m274692z(entry.getKey(), null);
                } else {
                    List<AbstractC1047a> listM274704r = C87436f.this.m274704r(entry.getKey());
                    boolean zMo3414f = true;
                    if (listM274704r != null) {
                        Iterator<AbstractC1047a> it = listM274704r.iterator();
                        while (it.hasNext()) {
                            try {
                                zMo3414f &= it.next().mo3414f(c87435e2, entry.getKey(), entry.getValue());
                            } catch (Throwable unused) {
                            }
                        }
                    }
                    if (!zMo3414f) {
                        c87435e2.m274692z(entry.getKey(), null);
                    }
                }
            }
            return c87435e2;
        }

        /* renamed from: g */
        public final BigInteger m274713g() {
            C87452v c87452v;
            do {
                synchronized (C87436f.this.f362055r) {
                    c87452v = new C87452v(63, C87436f.this.f362055r);
                }
            } while (c87452v.signum() == 0);
            return c87452v;
        }

        /* renamed from: h */
        public final BigInteger m274714h() {
            BigInteger bigInteger;
            do {
                synchronized (C87436f.this.f362054q) {
                    bigInteger = new BigInteger(C87436f.this.f362054q.mo74066c().mo74057b(), 16);
                }
            } while (bigInteger.signum() == 0);
            return bigInteger;
        }

        /* renamed from: i */
        public final InterfaceC27987b m274715i() {
            return new C87432b(this.f362060e, m274712f(), this.f362068m, this.f362069n);
        }

        /* renamed from: j */
        public b m274716j(InterfaceC6448a interfaceC6448a) {
            if (interfaceC6448a != null) {
                this.f362069n = interfaceC6448a;
            }
            return this;
        }

        /* renamed from: k */
        public b m274717k(InterfaceC87439i interfaceC87439i) {
            if (interfaceC87439i != null) {
                this.f362068m = interfaceC87439i;
            }
            return this;
        }

        /* renamed from: l */
        public b m274718l(String str) {
            this.f362064i = str;
            return this;
        }

        @Override // fs3.InterfaceC27989d.a
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public b mo83377c(long j14) {
            this.f362060e = j14;
            return this;
        }

        /* renamed from: n */
        public final b m274720n(String str, Object obj) {
            if (obj == null || ((obj instanceof String) && ((String) obj).isEmpty())) {
                this.f362059d.remove(str);
                return this;
            }
            this.f362059d.put(str, obj);
            return this;
        }

        /* renamed from: o */
        public b m274721o(String str, String str2) {
            return m274720n(str, str2);
        }

        @Override // fs3.InterfaceC27989d.a
        public InterfaceC27987b start() {
            return m274715i();
        }
    }

    /* compiled from: DDTracer.java */
    /* renamed from: zi0.f$c */
    public static class c extends Thread {

        /* renamed from: d */
        public final WeakReference<C87436f> f362071d;

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            C87436f c87436f = this.f362071d.get();
            if (c87436f != null) {
                c87436f.close();
            }
        }

        public c(C87436f c87436f) {
            super("dd-tracer-shutdown-hook");
            this.f362071d = new WeakReference<>(c87436f);
        }
    }

    static {
        BigInteger bigIntegerPow = BigInteger.valueOf(2L).pow(128);
        BigInteger bigInteger = BigInteger.ONE;
        f362038s = bigIntegerPow.subtract(bigInteger);
        f362039t = BigInteger.valueOf(2L).pow(64).subtract(bigInteger);
        f362040u = BigInteger.ZERO;
    }

    public C87436f(C72590a c72590a, InterfaceC83018b interfaceC83018b, Random random) {
        this(c72590a.m228740D(), interfaceC83018b, InterfaceC77825g.a.m244705a(c72590a), C8284h.m33967b(c72590a), C8284h.m33966a(c72590a, c72590a.m228746g()), new C22113a(C72590a.m228719b().m228738B().intValue(), m274698l()), random, c72590a.m228747l(), c72590a.m228748o(), c72590a.m228739C(), c72590a.m228746g(), c72590a.m228749p().intValue());
    }

    /* renamed from: l */
    public static InterfaceC6620b m274698l() {
        try {
            return (InterfaceC6620b) Class.forName("com.datadog.opentracing.jfr.openjdk.ScopeEventFactory").newInstance();
        } catch (ClassFormatError | NoClassDefFoundError | ReflectiveOperationException unused) {
            return new C6619a();
        }
    }

    /* renamed from: F0 */
    public void m274699F0() {
        this.f362042e.mo81211F0();
    }

    @Override // fs3.InterfaceC27989d
    /* renamed from: N */
    public <T> InterfaceC27988c mo83373N(InterfaceC32968a<T> interfaceC32968a, T t14) {
        if (t14 instanceof InterfaceC32969b) {
            return this.f362053p.mo33952a((InterfaceC32969b) t14);
        }
        return null;
    }

    @Override // fs3.InterfaceC27989d
    /* renamed from: O0 */
    public <T> void mo83374O0(InterfaceC27988c interfaceC27988c, InterfaceC32968a<T> interfaceC32968a, T t14) {
        if (t14 instanceof InterfaceC32971d) {
            C87435e c87435e = (C87435e) interfaceC27988c;
            m274707x(c87435e.m274683q().m274740G());
            this.f362052o.mo33954a(c87435e, (InterfaceC32971d) t14);
        }
    }

    @Override // fs3.InterfaceC27989d, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        C87451u.close();
        this.f362042e.close();
    }

    /* renamed from: f */
    public void m274700f(AbstractC1047a abstractC1047a) {
        List<AbstractC1047a> arrayList = this.f362050m.get(abstractC1047a.m3409a());
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        arrayList.add(abstractC1047a);
        this.f362050m.put(abstractC1047a.m3409a(), arrayList);
    }

    public void finalize() {
        try {
            Runtime.getRuntime().removeShutdownHook(this.f362049l);
            this.f362049l.run();
        } catch (Exception unused) {
        }
    }

    /* renamed from: g */
    public void m274701g(InterfaceC85491a interfaceC85491a) {
        InterfaceC27986a interfaceC27986a = this.f362044g;
        if (interfaceC27986a instanceof C22113a) {
            ((C22113a) interfaceC27986a).m64778c(interfaceC85491a);
        }
    }

    /* renamed from: h */
    public boolean m274702h(InterfaceC75702b interfaceC75702b) {
        return this.f362051n.add(interfaceC75702b);
    }

    @Override // fs3.InterfaceC27989d
    /* renamed from: k */
    public InterfaceC27989d.a mo28643k(String str) {
        return new b(str, this.f362044g);
    }

    /* renamed from: m */
    public int m274703m() {
        return this.f362048k;
    }

    /* renamed from: r */
    public List<AbstractC1047a> m274704r(String str) {
        return this.f362050m.get(str);
    }

    /* renamed from: s */
    public void m274705s(ClassLoader classLoader) {
        try {
            StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
            Iterator it = ServiceLoader.load(InterfaceC75702b.class, classLoader).iterator();
            while (it.hasNext()) {
                m274702h((InterfaceC75702b) it.next());
            }
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        } catch (ServiceConfigurationError unused) {
        }
    }

    public String toString() {
        return "DDTracer-" + Integer.toHexString(hashCode()) + "{ serviceName=" + this.f362041d + ", writer=" + this.f362042e + ", sampler=" + this.f362043f + ", defaultSpanTags=" + this.f362046i + '}';
    }

    /* renamed from: v */
    public InterfaceC27986a m274706v() {
        return this.f362044g;
    }

    /* renamed from: x */
    public void m274707x(C87432b c87432b) {
        if ((this.f362043f instanceof InterfaceC77822d) && c87432b != null && c87432b.mo83370e().m274679m() == Integer.MIN_VALUE) {
            ((InterfaceC77822d) this.f362043f).mo244702b(c87432b);
        }
    }

    /* renamed from: y */
    public void m274708y(Collection<C87432b> collection) {
        ArrayList arrayList;
        if (collection.isEmpty()) {
            return;
        }
        if (this.f362051n.isEmpty()) {
            arrayList = new ArrayList(collection);
        } else {
            Collection<? extends InterfaceC75701a> arrayList2 = new ArrayList<>(collection);
            Iterator<InterfaceC75702b> it = this.f362051n.iterator();
            while (it.hasNext()) {
                arrayList2 = it.next().m237192b(arrayList2);
            }
            ArrayList arrayList3 = new ArrayList(arrayList2.size());
            for (InterfaceC75701a interfaceC75701a : arrayList2) {
                if (interfaceC75701a instanceof C87432b) {
                    arrayList3.add((C87432b) interfaceC75701a);
                }
            }
            arrayList = arrayList3;
        }
        m274699F0();
        if (arrayList.isEmpty()) {
            return;
        }
        C87432b c87432b = (C87432b) ((C87432b) arrayList.get(0)).m274656n();
        m274707x(c87432b);
        if (c87432b == null) {
            c87432b = (C87432b) arrayList.get(0);
        }
        if (this.f362043f.mo244700c(c87432b)) {
            this.f362042e.mo81212u(arrayList);
        }
    }

    public C87436f(String str, InterfaceC83018b interfaceC83018b, InterfaceC77825g interfaceC77825g, C8284h.d dVar, C8284h.c cVar, InterfaceC27986a interfaceC27986a, Random random, Map<String, String> map, Map<String, String> map2, Map<String, String> map3, Map<String, String> map4, int i14) {
        this.f362050m = new ConcurrentHashMap();
        this.f362051n = new ConcurrentSkipListSet(new a());
        this.f362054q = AbstractC24942m.m74064a("SECURE_RANDOM", true);
        this.f362055r = random;
        this.f362041d = str;
        if (interfaceC83018b == null) {
            this.f362042e = new C83017a();
        } else {
            this.f362042e = interfaceC83018b;
        }
        this.f362043f = interfaceC77825g;
        this.f362052o = dVar;
        this.f362053p = cVar;
        this.f362044g = interfaceC27986a;
        this.f362045h = map;
        this.f362046i = map2;
        this.f362047j = map3;
        this.f362048k = i14;
        this.f362042e.start();
        c cVar2 = new c();
        this.f362049l = cVar2;
        try {
            Runtime.getRuntime().addShutdownHook(cVar2);
        } catch (IllegalStateException unused) {
        }
        Iterator<AbstractC1047a> it = C1048b.m3415a().iterator();
        while (it.hasNext()) {
            m274700f(it.next());
        }
        m274705s(ClassLoader.getSystemClassLoader());
        C87451u.m274722H();
    }
}
