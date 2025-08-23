package ej0;

import androidx.annotation.NonNull;
import ei0.InterfaceC24816a;
import gj0.C30190b;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kj0.C40553b;
import kj0.InterfaceC40552a;

/* compiled from: Config.java */
/* renamed from: ej0.d */
/* loaded from: classes17.dex */
public class C24933d {

    /* renamed from: D2 */
    public static final InterfaceC40552a f89453D2 = C40553b.m121811a(C24933d.class);

    /* renamed from: E2 */
    public static final Pattern f89454E2 = Pattern.compile(":");

    /* renamed from: F2 */
    public static final C24933d f89455F2 = new C24933d(C30190b.m90091j(), C24945p.m74069a());

    /* renamed from: A */
    public final Map<String, String> f89456A;

    /* renamed from: A0 */
    public final int f89457A0;

    /* renamed from: A1 */
    public final boolean f89458A1;

    /* renamed from: A2 */
    public final boolean f89459A2;

    /* renamed from: B */
    public final Map<String, String> f89460B;

    /* renamed from: B0 */
    public final int f89461B0;

    /* renamed from: B1 */
    public final Set<String> f89462B1;

    /* renamed from: B2 */
    public final float f89463B2;

    /* renamed from: C */
    public final Map<String, String> f89464C;

    /* renamed from: C0 */
    public final boolean f89465C0;

    /* renamed from: C1 */
    public final Set<String> f89466C1;

    /* renamed from: C2 */
    public final boolean f89467C2;

    /* renamed from: D */
    public final Map<String, String> f89468D;

    /* renamed from: D0 */
    public final boolean f89469D0;

    /* renamed from: D1 */
    public final int f89470D1;

    /* renamed from: E */
    public final Map<String, String> f89471E;

    /* renamed from: E0 */
    public final String f89472E0;

    /* renamed from: E1 */
    public final boolean f89473E1;

    /* renamed from: F */
    public final Map<String, String> f89474F;

    /* renamed from: F0 */
    public final boolean f89475F0;

    /* renamed from: F1 */
    public final Set<String> f89476F1;

    /* renamed from: G */
    public final Map<String, String> f89477G;

    /* renamed from: G0 */
    public final boolean f89478G0;

    /* renamed from: G1 */
    public final Set<String> f89479G1;

    /* renamed from: H */
    public final boolean f89480H;

    /* renamed from: H0 */
    public final Map<String, String> f89481H0;

    /* renamed from: H1 */
    public final boolean f89482H1;

    /* renamed from: I */
    public final BitSet f89483I;

    /* renamed from: I0 */
    public final Map<String, String> f89484I0;

    /* renamed from: I1 */
    public final boolean f89485I1;

    /* renamed from: J */
    public final BitSet f89486J;

    /* renamed from: J0 */
    public final String f89487J0;

    /* renamed from: J1 */
    public final boolean f89488J1;

    /* renamed from: K */
    public final boolean f89489K;

    /* renamed from: K0 */
    public final Double f89490K0;

    /* renamed from: K1 */
    public final boolean f89491K1;

    /* renamed from: L */
    public final boolean f89492L;

    /* renamed from: L0 */
    public final int f89493L0;

    /* renamed from: L1 */
    public final boolean f89494L1;

    /* renamed from: M */
    public final boolean f89495M;

    /* renamed from: M0 */
    public final String f89496M0;

    /* renamed from: M1 */
    public final String f89497M1;

    /* renamed from: N */
    public final boolean f89498N;

    /* renamed from: N0 */
    public final String f89499N0;

    /* renamed from: N1 */
    public final boolean f89500N1;

    /* renamed from: O */
    public final boolean f89501O;

    /* renamed from: O0 */
    public final boolean f89502O0;

    /* renamed from: O1 */
    public final boolean f89503O1;

    /* renamed from: P */
    public final Map<String, String> f89504P;

    /* renamed from: P0 */
    public final boolean f89505P0;

    /* renamed from: P1 */
    public final boolean f89506P1;

    /* renamed from: Q */
    public final Map<String, String> f89507Q;

    /* renamed from: Q0 */
    public final boolean f89508Q0;

    /* renamed from: Q1 */
    public final boolean f89509Q1;

    /* renamed from: R */
    public final boolean f89510R;

    /* renamed from: R0 */
    @Deprecated
    public final String f89511R0;

    /* renamed from: R1 */
    public final int f89512R1;

    /* renamed from: S */
    public final boolean f89513S;

    /* renamed from: S0 */
    public final Map<String, String> f89514S0;

    /* renamed from: S1 */
    public final boolean f89515S1;

    /* renamed from: T */
    public final boolean f89516T;

    /* renamed from: T0 */
    public final int f89517T0;

    /* renamed from: T1 */
    public final boolean f89518T1;

    /* renamed from: U */
    public final boolean f89519U;

    /* renamed from: U0 */
    public final boolean f89520U0;

    /* renamed from: U1 */
    public final boolean f89521U1;

    /* renamed from: V */
    public final boolean f89522V;

    /* renamed from: V0 */
    public final int f89523V0;

    /* renamed from: V1 */
    public final boolean f89524V1;

    /* renamed from: W */
    public final boolean f89525W;

    /* renamed from: W0 */
    public final String f89526W0;

    /* renamed from: W1 */
    public final String f89527W1;

    /* renamed from: X */
    public final boolean f89528X;

    /* renamed from: X0 */
    public final int f89529X0;

    /* renamed from: X1 */
    public final AbstractC24942m f89530X1;

    /* renamed from: Y */
    public final Set<String> f89531Y;

    /* renamed from: Y0 */
    public final String f89532Y0;

    /* renamed from: Y1 */
    public final boolean f89533Y1;

    /* renamed from: Z */
    public final int f89534Z;

    /* renamed from: Z0 */
    public final String f89535Z0;

    /* renamed from: Z1 */
    public final boolean f89536Z1;

    /* renamed from: a */
    public final C24945p f89537a;

    /* renamed from: a0 */
    public final boolean f89538a0;

    /* renamed from: a1 */
    public final int f89539a1;

    /* renamed from: a2 */
    public final Set<String> f89540a2;

    /* renamed from: b */
    public final long f89541b;

    /* renamed from: b0 */
    public final boolean f89542b0;

    /* renamed from: b1 */
    public final String f89543b1;

    /* renamed from: b2 */
    public final Set<String> f89544b2;

    /* renamed from: c */
    public final boolean f89545c;

    /* renamed from: c0 */
    public final int f89546c0;

    /* renamed from: c1 */
    public final String f89547c1;

    /* renamed from: c2 */
    public final boolean f89548c2;

    /* renamed from: d */
    public final boolean f89549d;

    /* renamed from: d0 */
    public final int f89550d0;

    /* renamed from: d1 */
    public final int f89551d1;

    /* renamed from: d2 */
    public final BitSet f89552d2;

    /* renamed from: e */
    public final String f89553e;

    /* renamed from: e0 */
    public final boolean f89554e0;

    /* renamed from: e1 */
    public final int f89555e1;

    /* renamed from: e2 */
    public final BitSet f89556e2;

    /* renamed from: f */
    public final String f89557f;

    /* renamed from: f0 */
    public final boolean f89558f0;

    /* renamed from: f1 */
    public final int f89559f1;

    /* renamed from: f2 */
    public final boolean f89560f2;

    /* renamed from: g */
    public final String f89561g;

    /* renamed from: g0 */
    public final Set<EnumC24948s> f89562g0;

    /* renamed from: g1 */
    public final int f89563g1;

    /* renamed from: g2 */
    public final float f89564g2;

    /* renamed from: h */
    public final boolean f89565h;

    /* renamed from: h0 */
    public final Set<EnumC24948s> f89566h0;

    /* renamed from: h1 */
    public final boolean f89567h1;

    /* renamed from: h2 */
    public final float f89568h2;

    /* renamed from: i */
    public final String f89569i;

    /* renamed from: i0 */
    public final boolean f89570i0;

    /* renamed from: i1 */
    public final boolean f89571i1;

    /* renamed from: i2 */
    public final long f89572i2;

    /* renamed from: j */
    public final boolean f89573j;

    /* renamed from: j0 */
    public final Set<EnumC24951v> f89574j0;

    /* renamed from: j1 */
    public final boolean f89575j1;

    /* renamed from: j2 */
    public final float f89576j2;

    /* renamed from: k */
    public final String f89577k;

    /* renamed from: k0 */
    public final Set<EnumC24951v> f89578k0;

    /* renamed from: k1 */
    public final boolean f89579k1;

    /* renamed from: k2 */
    public final boolean f89580k2;

    /* renamed from: l */
    public final boolean f89581l;

    /* renamed from: l0 */
    public final boolean f89582l0;

    /* renamed from: l1 */
    public final Map<String, String> f89583l1;

    /* renamed from: l2 */
    public final boolean f89584l2;

    /* renamed from: m */
    public final boolean f89585m;

    /* renamed from: m0 */
    public final int f89586m0;

    /* renamed from: m1 */
    public final boolean f89587m1;

    /* renamed from: m2 */
    public final boolean f89588m2;

    /* renamed from: n */
    public final String f89589n;

    /* renamed from: n0 */
    public final boolean f89590n0;

    /* renamed from: n1 */
    public final boolean f89591n1;

    /* renamed from: n2 */
    public final boolean f89592n2;

    /* renamed from: o */
    public final String f89593o;

    /* renamed from: o0 */
    public final String f89594o0;

    /* renamed from: o1 */
    public final boolean f89595o1;

    /* renamed from: o2 */
    public final String f89596o2;

    /* renamed from: p */
    public final int f89597p;

    /* renamed from: p0 */
    public final int f89598p0;

    /* renamed from: p1 */
    public final String f89599p1;

    /* renamed from: p2 */
    public final List<String> f89600p2;

    /* renamed from: q */
    public final String f89601q;

    /* renamed from: q0 */
    public final Integer f89602q0;

    /* renamed from: q1 */
    public final float f89603q1;

    /* renamed from: q2 */
    public final String f89604q2;

    /* renamed from: r */
    public final int f89605r;

    /* renamed from: r0 */
    public final Integer f89606r0;

    /* renamed from: r1 */
    public final long f89607r1;

    /* renamed from: r2 */
    public final List<String> f89608r2;

    /* renamed from: s */
    public final Set<String> f89609s;

    /* renamed from: s0 */
    public final Integer f89610s0;

    /* renamed from: s1 */
    public final String f89611s1;

    /* renamed from: s2 */
    public final String f89612s2;

    /* renamed from: t */
    public final boolean f89613t;

    /* renamed from: t0 */
    public final boolean f89614t0;

    /* renamed from: t1 */
    public final String f89615t1;

    /* renamed from: t2 */
    public final C30190b f89616t2;

    /* renamed from: u */
    public final String f89617u;

    /* renamed from: u0 */
    public final boolean f89618u0;

    /* renamed from: u1 */
    public final String f89619u1;

    /* renamed from: u2 */
    public final boolean f89620u2;

    /* renamed from: v */
    public final boolean f89621v;

    /* renamed from: v0 */
    public final String f89622v0;

    /* renamed from: v1 */
    public final boolean f89623v1;

    /* renamed from: v2 */
    public final long f89624v2;

    /* renamed from: w */
    public final int f89625w;

    /* renamed from: w0 */
    public final Integer f89626w0;

    /* renamed from: w1 */
    public final boolean f89627w1;

    /* renamed from: w2 */
    public final boolean f89628w2;

    /* renamed from: x */
    public final boolean f89629x;

    /* renamed from: x0 */
    public final boolean f89630x0;

    /* renamed from: x1 */
    public final boolean f89631x1;

    /* renamed from: x2 */
    public final boolean f89632x2;

    /* renamed from: y */
    public final Map<String, String> f89633y;

    /* renamed from: y0 */
    public final boolean f89634y0;

    /* renamed from: y1 */
    public final Set<String> f89635y1;

    /* renamed from: y2 */
    public final boolean f89636y2;

    /* renamed from: z */
    public final boolean f89637z;

    /* renamed from: z0 */
    public final boolean f89638z0;

    /* renamed from: z1 */
    public final boolean f89639z1;

    /* renamed from: z2 */
    public final boolean f89640z2;

    /* compiled from: Config.java */
    /* renamed from: ej0.d$a */
    public static class a {

        /* renamed from: a */
        public static final String f89641a = C24933d.m74033i();
    }

    /* compiled from: Config.java */
    /* renamed from: ej0.d$b */
    public static class b {

        /* renamed from: a */
        public static final String f89642a = UUID.randomUUID().toString();
    }

    public C24933d() {
        this(C30190b.m90090b());
    }

    /* renamed from: b */
    public static <T> Set<T> m74030b(String str, Set<String> set, InterfaceC24816a<String, T> interfaceC24816a) {
        if (set.isEmpty()) {
            return Collections.EMPTY_SET;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str2 : set) {
            try {
                linkedHashSet.add(interfaceC24816a.apply(str2));
            } catch (IllegalArgumentException unused) {
                f89453D2.mo121807c("Cannot recognize config string value {} for setting {}", str2, m74038u(str));
            }
        }
        return Collections.unmodifiableSet(linkedHashSet);
    }

    /* renamed from: c */
    public static C24933d m74031c() {
        return f89455F2;
    }

    /* renamed from: d */
    public static String m74032d(String str) {
        String str2 = System.getenv(str);
        if (str2 != null) {
            C24934e.m74052a().m74053b(str, str2, EnumC24936g.ENV);
        }
        return str2;
    }

    /* renamed from: i */
    public static String m74033i() {
        BufferedReader bufferedReader;
        String strM74032d = m74032d("HOSTNAME");
        if (strM74032d != null && !strM74032d.isEmpty()) {
            f89453D2.debug("Determined hostname from environment variable");
            return strM74032d.trim();
        }
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("hostname").getInputStream()));
        } catch (Throwable unused) {
        }
        try {
            strM74032d = bufferedReader.readLine();
            bufferedReader.close();
            if (strM74032d == null || strM74032d.isEmpty()) {
                try {
                    return InetAddress.getLocalHost().getHostName();
                } catch (UnknownHostException unused2) {
                    return null;
                }
            }
            f89453D2.debug("Determined hostname from hostname command");
            return strM74032d.trim();
        } finally {
        }
    }

    /* renamed from: j */
    public static boolean m74034j() {
        return C24947r.m74079c(18) || C24947r.m74079c(16) || C24947r.m74079c(15) || C24947r.m74079c(14) || C24947r.m74079c(13) || C24947r.m74079c(12) || C24947r.m74079c(10) || C24947r.m74079c(9);
    }

    /* renamed from: k */
    public static boolean m74035k() {
        boolean z14 = false;
        if (!C24947r.m74078b() && C24947r.m74079c(8)) {
            String property = System.getProperty("os.arch");
            if ("aarch64".equalsIgnoreCase(property) || "arm64".equalsIgnoreCase(property)) {
                return false;
            }
        }
        if (C24947r.m74077a()) {
            return false;
        }
        boolean z15 = C24947r.m74078b() || !C24947r.m74079c(18) || C24947r.m74080d(17, 0, 5) || (C24947r.m74079c(11) && C24947r.m74080d(11, 0, 17)) || (C24947r.m74079c(8) && C24947r.m74080d(8, 0, 352));
        if (!z15 || !C24947r.m74078b()) {
            return z15;
        }
        if ((!C24947r.m74079c(11) || !C24947r.m74080d(11, 0, 18)) && (!C24947r.m74079c(17) || !C24947r.m74080d(17, 0, 6))) {
            z14 = true;
        }
        return z15 & z14;
    }

    @NonNull
    /* renamed from: s */
    public static Set<String> m74036s(String str) {
        return m74037t(str, true);
    }

    @NonNull
    /* renamed from: t */
    public static Set<String> m74037t(String str, boolean z14) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i14 = 0;
        int i15 = 0;
        while (i14 < str.length()) {
            char cCharAt = str.charAt(i14);
            if (cCharAt == ',' || (z14 && Character.isWhitespace(cCharAt))) {
                if ((i14 - i15) - 1 > 0) {
                    linkedHashSet.add(str.substring(i15, i14));
                }
                i15 = i14 + 1;
            }
            i14++;
        }
        if ((i14 - i15) - 1 > 0) {
            linkedHashSet.add(str.substring(i15));
        }
        return Collections.unmodifiableSet(linkedHashSet);
    }

    @NonNull
    /* renamed from: u */
    public static String m74038u(String str) {
        return "dd." + str;
    }

    /* renamed from: a */
    public final <F, T> Set<T> m74039a(Set<F> set, InterfaceC24816a<F, Iterable<T>> interfaceC24816a) {
        if (set.isEmpty()) {
            return Collections.EMPTY_SET;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(set.size());
        Iterator<F> it = set.iterator();
        while (it.hasNext()) {
            Iterator<T> it4 = interfaceC24816a.apply(it.next()).iterator();
            while (it4.hasNext()) {
                linkedHashSet.add(it4.next());
            }
        }
        return Collections.unmodifiableSet(linkedHashSet);
    }

    /* renamed from: e */
    public String m74040e() {
        return a.f89641a;
    }

    @NonNull
    /* renamed from: f */
    public final Map<String, String> m74041f(@NonNull Map<String, String> map, @NonNull String... strArr) {
        HashMap map2 = new HashMap(map);
        for (String str : strArr) {
            String strM90110u = this.f89616t2.m90110u(str);
            if (strM90110u != null) {
                map2.put(str, strM90110u);
            }
        }
        return Collections.unmodifiableMap(map2);
    }

    /* renamed from: g */
    public String m74042g() {
        return this.f89549d ? b.f89642a : "";
    }

    /* renamed from: h */
    public final <T> Set<T> m74043h(String str, InterfaceC24816a<String, T> interfaceC24816a, boolean z14) {
        return m74030b(str, m74037t(this.f89616t2.m90111v(str, "", new String[0]), z14), interfaceC24816a);
    }

    /* renamed from: l */
    public boolean m74044l(boolean z14, String str, String str2) {
        return this.f89616t2.m90112w(Collections.singletonList(str), "", str2, z14);
    }

    /* renamed from: m */
    public boolean m74045m(boolean z14, String... strArr) {
        return this.f89616t2.m90112w(Arrays.asList(strArr), "", ".e2e.duration.enabled", z14);
    }

    /* renamed from: n */
    public boolean m74046n(boolean z14, String... strArr) {
        return this.f89616t2.m90112w(Arrays.asList(strArr), "", ".propagation.enabled", z14);
    }

    /* renamed from: o */
    public final void m74047o(String str, Object obj, String str2, Object obj2) {
        f89453D2.mo121806b("Setting {} is deprecated and the value {} has been converted to {} for setting {}.", m74038u(str), obj, obj2, m74038u(str2));
    }

    /* renamed from: p */
    public final void m74048p(String str, String str2, String str3) {
        f89453D2.mo121806b("Setting {} ignored since {}{} is enabled.", m74038u(str), m74038u(str2), str3);
    }

    /* renamed from: q */
    public final void m74049q(String str, String str2, Object obj) {
        f89453D2.mo121806b("Setting {} is deprecated and overridden by setting {} with value {}.", m74038u(str), m74038u(str2), obj);
    }

    /* renamed from: r */
    public final void m74050r(String str, String str2, Object obj) {
        f89453D2.mo121806b("Setting {} is overridden by setting {} with value {}.", m74038u(str), m74038u(str2), obj);
    }

    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("Config{instrumenterConfig=");
        sb4.append(this.f89537a);
        sb4.append(", runtimeId='");
        sb4.append(m74042g());
        sb4.append('\'');
        sb4.append(", runtimeVersion='");
        sb4.append(this.f89553e);
        sb4.append(", site='");
        sb4.append(this.f89557f);
        sb4.append('\'');
        sb4.append(", hostName='");
        sb4.append(m74040e());
        sb4.append('\'');
        sb4.append(", serviceName='");
        sb4.append(this.f89561g);
        sb4.append('\'');
        sb4.append(", serviceNameSetByUser=");
        sb4.append(this.f89565h);
        sb4.append(", rootContextServiceName=");
        sb4.append(this.f89569i);
        sb4.append(", integrationSynapseLegacyOperationName=");
        sb4.append(this.f89573j);
        sb4.append(", writerType='");
        sb4.append(this.f89577k);
        sb4.append('\'');
        sb4.append(", agentConfiguredUsingDefault=");
        sb4.append(this.f89585m);
        sb4.append(", agentUrl='");
        sb4.append(this.f89589n);
        sb4.append('\'');
        sb4.append(", agentHost='");
        sb4.append(this.f89593o);
        sb4.append('\'');
        sb4.append(", agentPort=");
        sb4.append(this.f89597p);
        sb4.append('\'');
        sb4.append(", agentTimeout=");
        sb4.append(this.f89605r);
        sb4.append(", noProxyHosts=");
        sb4.append(this.f89609s);
        sb4.append(", prioritySamplingEnabled=");
        sb4.append(this.f89613t);
        sb4.append(", prioritySamplingForce='");
        sb4.append(this.f89617u);
        sb4.append('\'');
        sb4.append(", traceResolverEnabled=");
        sb4.append(this.f89621v);
        sb4.append(", serviceMapping=");
        sb4.append(this.f89460B);
        sb4.append(", tags=");
        sb4.append(this.f89464C);
        sb4.append(", spanTags=");
        sb4.append(this.f89468D);
        sb4.append(", requestHeaderTags=");
        sb4.append(this.f89471E);
        sb4.append(", responseHeaderTags=");
        sb4.append(this.f89474F);
        sb4.append(", baggageMapping=");
        sb4.append(this.f89477G);
        sb4.append(", httpServerErrorStatuses=");
        sb4.append(this.f89483I);
        sb4.append(", httpClientErrorStatuses=");
        sb4.append(this.f89486J);
        sb4.append(", httpServerTagQueryString=");
        sb4.append(this.f89489K);
        sb4.append(", httpServerRawQueryString=");
        sb4.append(this.f89492L);
        sb4.append(", httpServerRawResource=");
        sb4.append(this.f89495M);
        sb4.append(", httpServerRouteBasedNaming=");
        sb4.append(this.f89501O);
        sb4.append(", httpServerPathResourceNameMapping=");
        sb4.append(this.f89504P);
        sb4.append(", httpClientPathResourceNameMapping=");
        sb4.append(this.f89507Q);
        sb4.append(", httpClientTagQueryString=");
        sb4.append(this.f89513S);
        sb4.append(", httpClientSplitByDomain=");
        sb4.append(this.f89519U);
        sb4.append(", httpResourceRemoveTrailingSlash");
        sb4.append(this.f89510R);
        sb4.append(", dbClientSplitByInstance=");
        sb4.append(this.f89522V);
        sb4.append(", dbClientSplitByInstanceTypeSuffix=");
        sb4.append(this.f89525W);
        sb4.append(", dbClientSplitByHost=");
        sb4.append(this.f89528X);
        sb4.append(", DBMPropagationMode=");
        sb4.append(this.f89619u1);
        sb4.append(", splitByTags=");
        sb4.append(this.f89531Y);
        sb4.append(", scopeDepthLimit=");
        sb4.append(this.f89534Z);
        sb4.append(", scopeStrictMode=");
        sb4.append(this.f89538a0);
        sb4.append(", scopeInheritAsyncPropagation=");
        sb4.append(this.f89542b0);
        sb4.append(", scopeIterationKeepAlive=");
        sb4.append(this.f89546c0);
        sb4.append(", partialFlushMinSpans=");
        sb4.append(this.f89550d0);
        sb4.append(", traceStrictWritesEnabled=");
        sb4.append(this.f89554e0);
        sb4.append(", tracePropagationStylesToExtract=");
        sb4.append(this.f89574j0);
        sb4.append(", tracePropagationStylesToInject=");
        sb4.append(this.f89578k0);
        sb4.append(", tracePropagationExtractFirst=");
        sb4.append(this.f89582l0);
        sb4.append(", clockSyncPeriod=");
        sb4.append(this.f89586m0);
        sb4.append(", healthMetricsEnabled=");
        sb4.append(this.f89618u0);
        sb4.append(", healthMetricsStatsdHost='");
        sb4.append(this.f89622v0);
        sb4.append('\'');
        sb4.append(", healthMetricsStatsdPort=");
        sb4.append(this.f89626w0);
        sb4.append(", perfMetricsEnabled=");
        sb4.append(this.f89630x0);
        sb4.append(", tracerMetricsEnabled=");
        sb4.append(this.f89634y0);
        sb4.append(", tracerMetricsBufferingEnabled=");
        sb4.append(this.f89638z0);
        sb4.append(", tracerMetricsMaxAggregates=");
        sb4.append(this.f89457A0);
        sb4.append(", tracerMetricsMaxPending=");
        sb4.append(this.f89461B0);
        sb4.append(", reportHostName=");
        sb4.append(this.f89465C0);
        sb4.append(", traceAnalyticsEnabled=");
        sb4.append(this.f89469D0);
        sb4.append(", traceSamplingServiceRules=");
        sb4.append(this.f89481H0);
        sb4.append(", traceSamplingOperationRules=");
        sb4.append(this.f89484I0);
        sb4.append(", traceSamplingJsonRules=");
        sb4.append(this.f89487J0);
        sb4.append(", traceSampleRate=");
        sb4.append(this.f89490K0);
        sb4.append(", traceRateLimit=");
        sb4.append(this.f89493L0);
        sb4.append(", spanSamplingRules=");
        sb4.append(this.f89496M0);
        sb4.append(", spanSamplingRulesFile=");
        sb4.append(this.f89499N0);
        sb4.append(", profilingAgentless=");
        sb4.append(this.f89505P0);
        sb4.append(", profilingUrl='");
        sb4.append(this.f89511R0);
        sb4.append('\'');
        sb4.append(", profilingTags=");
        sb4.append(this.f89514S0);
        sb4.append(", profilingStartDelay=");
        sb4.append(this.f89517T0);
        sb4.append(", profilingStartForceFirst=");
        sb4.append(this.f89520U0);
        sb4.append(", profilingUploadPeriod=");
        sb4.append(this.f89523V0);
        sb4.append(", profilingTemplateOverrideFile='");
        sb4.append(this.f89526W0);
        sb4.append('\'');
        sb4.append(", profilingUploadTimeout=");
        sb4.append(this.f89529X0);
        sb4.append(", profilingUploadCompression='");
        sb4.append(this.f89532Y0);
        sb4.append('\'');
        sb4.append(", profilingProxyHost='");
        sb4.append(this.f89535Z0);
        sb4.append('\'');
        sb4.append(", profilingProxyPort=");
        sb4.append(this.f89539a1);
        sb4.append(", profilingProxyUsername='");
        sb4.append(this.f89543b1);
        sb4.append('\'');
        sb4.append(", profilingProxyPassword=");
        sb4.append(this.f89547c1 == null ? "null" : "****");
        sb4.append(", profilingExceptionSampleLimit=");
        sb4.append(this.f89551d1);
        sb4.append(", profilingExceptionHistogramTopItems=");
        sb4.append(this.f89559f1);
        sb4.append(", profilingExceptionHistogramMaxCollectionSize=");
        sb4.append(this.f89563g1);
        sb4.append(", profilingExcludeAgentThreads=");
        sb4.append(this.f89567h1);
        sb4.append(", crashTrackingTags=");
        sb4.append(this.f89583l1);
        sb4.append(", crashTrackingAgentless=");
        sb4.append(this.f89579k1);
        sb4.append(", remoteConfigEnabled=");
        sb4.append(this.f89591n1);
        sb4.append(", remoteConfigUrl=");
        sb4.append(this.f89599p1);
        sb4.append(", remoteConfigPollIntervalSeconds=");
        sb4.append(this.f89603q1);
        sb4.append(", remoteConfigMaxPayloadSize=");
        sb4.append(this.f89607r1);
        sb4.append(", remoteConfigIntegrityCheckEnabled=");
        sb4.append(this.f89595o1);
        sb4.append(", awsPropagationEnabled=");
        sb4.append(this.f89623v1);
        sb4.append(", sqsPropagationEnabled=");
        sb4.append(this.f89627w1);
        sb4.append(", kafkaClientPropagationEnabled=");
        sb4.append(this.f89631x1);
        sb4.append(", kafkaClientPropagationDisabledTopics=");
        sb4.append(this.f89635y1);
        sb4.append(", kafkaClientBase64DecodingEnabled=");
        sb4.append(this.f89639z1);
        sb4.append(", jmsPropagationEnabled=");
        sb4.append(this.f89458A1);
        sb4.append(", jmsPropagationDisabledTopics=");
        sb4.append(this.f89462B1);
        sb4.append(", jmsPropagationDisabledQueues=");
        sb4.append(this.f89466C1);
        sb4.append(", rabbitPropagationEnabled=");
        sb4.append(this.f89473E1);
        sb4.append(", rabbitPropagationDisabledQueues=");
        sb4.append(this.f89476F1);
        sb4.append(", rabbitPropagationDisabledExchanges=");
        sb4.append(this.f89479G1);
        sb4.append(", messageBrokerSplitByDestination=");
        sb4.append(this.f89485I1);
        sb4.append(", hystrixTagsEnabled=");
        sb4.append(this.f89488J1);
        sb4.append(", hystrixMeasuredEnabled=");
        sb4.append(this.f89491K1);
        sb4.append(", igniteCacheIncludeKeys=");
        sb4.append(this.f89494L1);
        sb4.append(", servletPrincipalEnabled=");
        sb4.append(this.f89503O1);
        sb4.append(", servletAsyncTimeoutError=");
        sb4.append(this.f89506P1);
        sb4.append(", datadogTagsLimit=");
        sb4.append(this.f89512R1);
        sb4.append(", traceAgentV05Enabled=");
        sb4.append(this.f89515S1);
        sb4.append(", debugEnabled=");
        sb4.append(this.f89518T1);
        sb4.append(", triageEnabled=");
        sb4.append(this.f89521U1);
        sb4.append(", startLogsEnabled=");
        sb4.append(this.f89524V1);
        sb4.append(", configFile='");
        sb4.append(this.f89527W1);
        sb4.append('\'');
        sb4.append(", idGenerationStrategy=");
        sb4.append(this.f89530X1);
        sb4.append(", trace128bitTraceIdGenerationEnabled=");
        sb4.append(this.f89536Z1);
        sb4.append(", grpcIgnoredInboundMethods=");
        sb4.append(this.f89540a2);
        sb4.append(", grpcIgnoredOutboundMethods=");
        sb4.append(this.f89544b2);
        sb4.append(", grpcServerErrorStatuses=");
        sb4.append(this.f89552d2);
        sb4.append(", grpcClientErrorStatuses=");
        sb4.append(this.f89556e2);
        sb4.append(", clientIpEnabled=");
        sb4.append(this.f89587m1);
        sb4.append(", longRunningTraceEnabled=");
        sb4.append(this.f89620u2);
        sb4.append(", longRunningTraceFlushInterval=");
        sb4.append(this.f89624v2);
        sb4.append(", elasticsearchBodyEnabled=");
        sb4.append(this.f89628w2);
        sb4.append(", elasticsearchParamsEnabled=");
        sb4.append(this.f89632x2);
        sb4.append(", elasticsearchBodyAndParamsEnabled=");
        sb4.append(this.f89636y2);
        sb4.append(", traceFlushInterval=");
        sb4.append(this.f89463B2);
        sb4.append(", injectBaggageAsTagsEnabled=");
        sb4.append(this.f89581l);
        sb4.append(", logsInjectionEnabled=");
        sb4.append(this.f89590n0);
        sb4.append(", sparkTaskHistogramEnabled=");
        sb4.append(this.f89640z2);
        sb4.append(", jaxRsExceptionAsErrorsEnabled=");
        sb4.append(this.f89459A2);
        sb4.append(", peerServiceDefaultsEnabled=");
        sb4.append(this.f89629x);
        sb4.append(", peerServiceComponentOverrides=");
        sb4.append(this.f89633y);
        sb4.append(", removeIntegrationServiceNamesEnabled=");
        sb4.append(this.f89637z);
        sb4.append(", spanAttributeSchemaVersion=");
        sb4.append(this.f89625w);
        sb4.append(", telemetryDebugRequestsEnabled=");
        sb4.append(this.f89467C2);
        sb4.append(", telemetryMetricsEnabled=");
        sb4.append(this.f89584l2);
        sb4.append('}');
        return sb4.toString();
    }

    /* renamed from: v */
    public final int m74051v() {
        String strM90111v = this.f89616t2.m90111v("trace.span.attribute.schema", "v0", new String[0]);
        Matcher matcher = Pattern.compile("^v?(0|[1-9]\\d*)$").matcher(strM90111v);
        int i14 = matcher.matches() ? Integer.parseInt(matcher.group(1)) : -1;
        if (i14 >= 0 && i14 <= 1) {
            return i14;
        }
        f89453D2.mo121806b("Invalid attribute schema version {} invalid or out of range [v{}, v{}]. Defaulting to v{}", strM90111v, 0, 1, 0);
        return 0;
    }

    public C24933d(C30190b c30190b) {
        this(c30190b, new C24945p(c30190b));
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x050f  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x05ea  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x05fa  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x06e4  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x06ea  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0718  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x071e  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x087d  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x096b  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0970  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x098f  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0994  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x09b9  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x09d5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0184 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0462  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C24933d(gj0.C30190b r19, ej0.C24945p r20) {
        /*
            Method dump skipped, instructions count: 2583
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ej0.C24933d.<init>(gj0.b, ej0.p):void");
    }
}
