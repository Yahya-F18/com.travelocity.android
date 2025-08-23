package zi0;

import aj0.AbstractC1047a;
import bf0.InterfaceC6448a;
import fs3.InterfaceC27988c;
import io.ably.lib.util.AgentHeaderCreator;
import java.math.BigInteger;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C76896e1;
import kotlin.jvm.functions.Function0;

/* compiled from: DDSpanContext.java */
/* renamed from: zi0.e */
/* loaded from: classes17.dex */
public class C87435e implements InterfaceC27988c {

    /* renamed from: t */
    public static final Map<String, Number> f362018t = Collections.EMPTY_MAP;

    /* renamed from: a */
    public final C87436f f362019a;

    /* renamed from: b */
    public final C87451u f362020b;

    /* renamed from: c */
    public final Map<String, String> f362021c;

    /* renamed from: d */
    public final BigInteger f362022d;

    /* renamed from: e */
    public final BigInteger f362023e;

    /* renamed from: f */
    public final BigInteger f362024f;

    /* renamed from: g */
    public final Map<String, Object> f362025g;

    /* renamed from: h */
    public volatile String f362026h;

    /* renamed from: i */
    public volatile String f362027i;

    /* renamed from: j */
    public volatile String f362028j;

    /* renamed from: k */
    public volatile String f362029k;

    /* renamed from: l */
    public volatile boolean f362030l;

    /* renamed from: m */
    public boolean f362031m;

    /* renamed from: n */
    public final String f362032n;

    /* renamed from: o */
    public final AtomicReference<Map<String, Number>> f362033o;

    /* renamed from: p */
    public final String f362034p;

    /* renamed from: q */
    public final long f362035q;

    /* renamed from: r */
    public final Map<String, String> f362036r;

    /* renamed from: s */
    public final InterfaceC6448a f362037s;

    public C87435e(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, String str, String str2, String str3, int i14, String str4, Map<String, String> map, boolean z14, String str5, Map<String, Object> map2, C87451u c87451u, C87436f c87436f, Map<String, String> map3, InterfaceC6448a interfaceC6448a) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.f362025g = concurrentHashMap;
        this.f362031m = false;
        this.f362033o = new AtomicReference<>();
        String name = Thread.currentThread().getName();
        this.f362034p = name;
        long id4 = Thread.currentThread().getId();
        this.f362035q = id4;
        this.f362019a = c87436f;
        this.f362020b = c87451u;
        this.f362022d = bigInteger;
        this.f362023e = bigInteger2;
        this.f362024f = bigInteger3;
        if (map == null) {
            this.f362021c = new ConcurrentHashMap(0);
        } else {
            this.f362021c = new ConcurrentHashMap(map);
        }
        if (map2 != null) {
            concurrentHashMap.putAll(map2);
        }
        this.f362036r = map3;
        m274691y(str);
        this.f362028j = str2;
        this.f362027i = str3;
        this.f362030l = z14;
        this.f362029k = str5;
        this.f362032n = str4;
        if (i14 != Integer.MIN_VALUE) {
            m274690x(i14);
        }
        if (str4 != null) {
            concurrentHashMap.put("_dd.origin", str4);
        }
        concurrentHashMap.put("thread.name", name);
        concurrentHashMap.put("thread.id", Long.valueOf(id4));
        this.f362037s = interfaceC6448a;
    }

    /* renamed from: c */
    public static /* synthetic */ String m274669c() {
        return "Sampling priority unset, can't lock it";
    }

    /* renamed from: d */
    public static /* synthetic */ String m274670d() {
        return "Can't set sampling priority to unset";
    }

    @Override // fs3.InterfaceC27988c
    /* renamed from: a */
    public String mo33972a() {
        return this.f362022d.toString();
    }

    @Override // fs3.InterfaceC27988c
    /* renamed from: b */
    public String mo33973b() {
        return this.f362023e.toString();
    }

    /* renamed from: e */
    public Iterable<Map.Entry<String, String>> m274671e() {
        return this.f362021c.entrySet();
    }

    /* renamed from: f */
    public Map<String, String> m274672f() {
        return this.f362021c;
    }

    /* renamed from: g */
    public boolean m274673g() {
        return this.f362030l;
    }

    /* renamed from: h */
    public Map<String, Number> m274674h() {
        Map<String, Number> map = this.f362033o.get();
        return map == null ? f362018t : map;
    }

    /* renamed from: i */
    public String m274675i() {
        return this.f362028j;
    }

    /* renamed from: j */
    public String m274676j() {
        C87432b c87432bM274740G = this.f362020b.m274740G();
        return c87432bM274740G != null ? c87432bM274740G.mo83370e().f362032n : this.f362032n;
    }

    /* renamed from: k */
    public BigInteger m274677k() {
        return this.f362024f;
    }

    /* renamed from: l */
    public String m274678l() {
        return m274685s() ? this.f362027i : this.f362028j;
    }

    /* renamed from: m */
    public int m274679m() {
        C87432b c87432bM274740G = this.f362020b.m274740G();
        if (c87432bM274740G != null && c87432bM274740G.mo83370e() != this) {
            return c87432bM274740G.mo83370e().m274679m();
        }
        Number number = m274674h().get("_sampling_priority_v1");
        if (number == null) {
            return Integer.MIN_VALUE;
        }
        return number.intValue();
    }

    /* renamed from: n */
    public String m274680n() {
        return this.f362026h;
    }

    /* renamed from: o */
    public BigInteger m274681o() {
        return this.f362023e;
    }

    /* renamed from: p */
    public synchronized Map<String, Object> m274682p() {
        return Collections.unmodifiableMap(this.f362025g);
    }

    /* renamed from: q */
    public C87451u m274683q() {
        return this.f362020b;
    }

    /* renamed from: r */
    public BigInteger m274684r() {
        return this.f362022d;
    }

    /* renamed from: s */
    public boolean m274685s() {
        return (this.f362027i == null || this.f362027i.isEmpty()) ? false : true;
    }

    /* renamed from: t */
    public boolean m274686t() {
        boolean z14;
        C87432b c87432bM274740G = this.f362020b.m274740G();
        if (c87432bM274740G != null && c87432bM274740G.mo83370e() != this) {
            return c87432bM274740G.mo83370e().m274686t();
        }
        synchronized (this) {
            try {
                if (m274674h().get("_sampling_priority_v1") == null) {
                    this.f362037s.mo28019a(InterfaceC6448a.c.INFO, InterfaceC6448a.d.USER, new Function0() { // from class: zi0.d
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C87435e.m274669c();
                        }
                    }, null, false, new HashMap());
                } else if (!this.f362031m) {
                    this.f362031m = true;
                }
                z14 = this.f362031m;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return z14;
    }

    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("DDSpan [ t_id=");
        sb4.append(this.f362022d);
        sb4.append(", s_id=");
        sb4.append(this.f362023e);
        sb4.append(", p_id=");
        sb4.append(this.f362024f);
        sb4.append("] trace=");
        sb4.append(m274680n());
        sb4.append(AgentHeaderCreator.AGENT_DIVIDER);
        sb4.append(m274675i());
        sb4.append(AgentHeaderCreator.AGENT_DIVIDER);
        sb4.append(m274678l());
        sb4.append(" metrics=");
        sb4.append(new TreeMap(m274674h()));
        if (this.f362030l) {
            sb4.append(" *errored*");
        }
        sb4.append(" tags=");
        sb4.append(new TreeMap(this.f362025g));
        return sb4.toString();
    }

    /* renamed from: u */
    public void m274687u(boolean z14) {
        this.f362030l = z14;
    }

    /* renamed from: v */
    public void m274688v(String str, Number number) {
        if (this.f362033o.get() == null) {
            C76896e1.m240924a(this.f362033o, null, new ConcurrentHashMap());
        }
        if (number instanceof Float) {
            this.f362033o.get().put(str, Double.valueOf(number.doubleValue()));
        } else {
            this.f362033o.get().put(str, number);
        }
    }

    /* renamed from: w */
    public void m274689w(String str) {
        this.f362027i = str;
    }

    /* renamed from: x */
    public boolean m274690x(int i14) {
        C87432b c87432bM274740G;
        if (i14 == Integer.MIN_VALUE) {
            this.f362037s.mo28019a(InterfaceC6448a.c.WARN, InterfaceC6448a.d.USER, new Function0() { // from class: zi0.c
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C87435e.m274670d();
                }
            }, null, false, new HashMap());
            return false;
        }
        C87451u c87451u = this.f362020b;
        if (c87451u != null && (c87432bM274740G = c87451u.m274740G()) != null && c87432bM274740G.mo83370e() != this) {
            return c87432bM274740G.mo83370e().m274690x(i14);
        }
        synchronized (this) {
            try {
                if (this.f362031m) {
                    return false;
                }
                m274688v("_sampling_priority_v1", Integer.valueOf(i14));
                return true;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: y */
    public void m274691y(String str) {
        if (this.f362036r.containsKey(str)) {
            this.f362026h = this.f362036r.get(str);
        } else {
            this.f362026h = str;
        }
    }

    /* renamed from: z */
    public synchronized void m274692z(String str, Object obj) {
        if (obj != null) {
            try {
                if (!(obj instanceof String) || !((String) obj).isEmpty()) {
                    List<AbstractC1047a> listM274704r = this.f362019a.m274704r(str);
                    boolean zMo3414f = true;
                    if (listM274704r != null) {
                        Iterator<AbstractC1047a> it = listM274704r.iterator();
                        while (it.hasNext()) {
                            try {
                                zMo3414f &= it.next().mo3414f(this, str, obj);
                            } catch (Throwable unused) {
                            }
                        }
                    }
                    if (zMo3414f) {
                        this.f362025g.put(str, obj);
                    }
                    return;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        this.f362025g.remove(str);
    }
}
