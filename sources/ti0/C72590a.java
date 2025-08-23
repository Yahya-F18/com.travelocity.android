package ti0;

import com.expedia.bookings.utils.Constants;
import com.expedia.flights.shared.FlightsConstants;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Pattern;

/* compiled from: Config.java */
/* renamed from: ti0.a */
/* loaded from: classes17.dex */
public class C72590a {

    /* renamed from: p0 */
    public static final Pattern f293128p0 = Pattern.compile("[^a-zA-Z0-9_]");

    /* renamed from: q0 */
    public static final String f293129q0 = null;

    /* renamed from: r0 */
    public static final Set<Integer> f293130r0 = m228711N("500-599", "default");

    /* renamed from: s0 */
    public static final Set<Integer> f293131s0 = m228711N("400-499", "default");

    /* renamed from: t0 */
    public static final String f293132t0;

    /* renamed from: u0 */
    public static final String f293133u0;

    /* renamed from: v0 */
    public static final String f293134v0;

    /* renamed from: w0 */
    public static final String f293135w0;

    /* renamed from: x0 */
    public static Properties f293136x0;

    /* renamed from: y0 */
    public static final C72590a f293137y0;

    /* renamed from: A */
    public final boolean f293138A;

    /* renamed from: B */
    public final Set<a> f293139B;

    /* renamed from: C */
    public final Set<a> f293140C;

    /* renamed from: D */
    public final boolean f293141D;

    /* renamed from: E */
    public final String f293142E;

    /* renamed from: F */
    public final List<String> f293143F;

    /* renamed from: G */
    @Deprecated
    public final List<String> f293144G;

    /* renamed from: H */
    public final Integer f293145H;

    /* renamed from: I */
    public final Integer f293146I;

    /* renamed from: J */
    public final String f293147J;

    /* renamed from: K */
    public final Integer f293148K;

    /* renamed from: L */
    public final boolean f293149L;

    /* renamed from: M */
    public final String f293150M;

    /* renamed from: N */
    public final Integer f293151N;

    /* renamed from: O */
    public final boolean f293152O;

    /* renamed from: P */
    public final boolean f293153P;

    /* renamed from: Q */
    public final String f293154Q;

    /* renamed from: R */
    public final String f293155R;

    /* renamed from: S */
    public final boolean f293156S;

    /* renamed from: T */
    public final List<String> f293157T;

    /* renamed from: U */
    public final boolean f293158U;

    /* renamed from: V */
    public final Map<String, String> f293159V;

    /* renamed from: W */
    public final Map<String, String> f293160W;

    /* renamed from: X */
    public final Double f293161X;

    /* renamed from: Y */
    public final Double f293162Y;

    /* renamed from: Z */
    public final boolean f293163Z;

    /* renamed from: a */
    public final String f293164a;

    /* renamed from: a0 */
    @Deprecated
    public final String f293165a0;

    /* renamed from: b */
    public final String f293166b;

    /* renamed from: b0 */
    public final Map<String, String> f293167b0;

    /* renamed from: c */
    public final String f293168c;

    /* renamed from: c0 */
    public final int f293169c0;

    /* renamed from: d */
    public final boolean f293170d;

    /* renamed from: d0 */
    public final boolean f293171d0;

    /* renamed from: e */
    public final boolean f293172e;

    /* renamed from: e0 */
    public final int f293173e0;

    /* renamed from: f */
    public final String f293174f;

    /* renamed from: f0 */
    public final String f293175f0;

    /* renamed from: g */
    public final String f293176g;

    /* renamed from: g0 */
    public final int f293177g0;

    /* renamed from: h */
    public final int f293178h;

    /* renamed from: h0 */
    public final String f293179h0;

    /* renamed from: i */
    public final String f293180i;

    /* renamed from: i0 */
    public final String f293181i0;

    /* renamed from: j */
    public final boolean f293182j;

    /* renamed from: j0 */
    public final int f293183j0;

    /* renamed from: k */
    public final boolean f293184k;

    /* renamed from: k0 */
    public final String f293185k0;

    /* renamed from: l */
    public final Map<String, String> f293186l;

    /* renamed from: l0 */
    public final String f293187l0;

    /* renamed from: m */
    public final Map<String, String> f293188m;

    /* renamed from: m0 */
    public final int f293189m0;

    /* renamed from: n */
    public final Map<String, String> f293190n;

    /* renamed from: n0 */
    public final int f293191n0;

    /* renamed from: o */
    public final Map<String, String> f293192o;

    /* renamed from: o0 */
    public final int f293193o0;

    /* renamed from: p */
    public final List<String> f293194p;

    /* renamed from: q */
    public final Map<String, String> f293195q;

    /* renamed from: r */
    public final Set<Integer> f293196r;

    /* renamed from: s */
    public final Set<Integer> f293197s;

    /* renamed from: t */
    public final boolean f293198t;

    /* renamed from: u */
    public final boolean f293199u;

    /* renamed from: v */
    public final boolean f293200v;

    /* renamed from: w */
    public final boolean f293201w;

    /* renamed from: x */
    public final Set<String> f293202x;

    /* renamed from: y */
    public final Integer f293203y;

    /* renamed from: z */
    public final Integer f293204z;

    /* compiled from: Config.java */
    /* renamed from: ti0.a$a */
    public enum a {
        DATADOG,
        B3,
        B3MULTI,
        TRACECONTEXT,
        HAYSTACK
    }

    static {
        a aVar = a.DATADOG;
        f293132t0 = aVar.name();
        f293133u0 = aVar.name();
        f293134v0 = null;
        f293135w0 = null;
        f293137y0 = new C72590a();
    }

    public C72590a() {
        f293136x0 = m228708K();
        this.f293164a = UUID.randomUUID().toString();
        this.f293166b = m228706E("site", "datadoghq.com");
        this.f293168c = m228706E("service", m228706E("service.name", "unnamed-java-app"));
        Boolean bool = Boolean.TRUE;
        this.f293170d = m228721d("trace.enabled", bool).booleanValue();
        this.f293172e = m228721d("integrations.enabled", bool).booleanValue();
        this.f293174f = m228706E("writer.type", "DDAgentWriter");
        this.f293176g = m228706E("agent.host", "localhost");
        this.f293178h = m228725j("trace.agent.port", m228725j("agent.port", 8126)).intValue();
        this.f293180i = m228706E("trace.agent.unix.domain.socket", f293129q0);
        this.f293182j = m228721d("priority.sampling", bool).booleanValue();
        this.f293184k = m228721d("trace.resolver.enabled", bool).booleanValue();
        this.f293186l = m228727m("service.mapping", null);
        HashMap map = new HashMap(m228727m("trace.global.tags", null));
        map.putAll(m228727m(C20314k.a.f69535g, null));
        this.f293188m = m228728n(map, "env", "version");
        this.f293190n = m228727m("trace.span.tags", null);
        this.f293192o = m228727m("trace.jmx.tags", null);
        this.f293194p = m228726k("trace.classes.exclude", null);
        this.f293195q = m228727m("trace.header.tags", null);
        this.f293196r = m228724i("http.server.error.statuses", f293130r0);
        this.f293197s = m228724i("http.client.error.statuses", f293131s0);
        Boolean bool2 = Boolean.FALSE;
        this.f293198t = m228721d("http.server.tag.query-string", bool2).booleanValue();
        this.f293199u = m228721d("http.client.tag.query-string", bool2).booleanValue();
        this.f293200v = m228721d("trace.http.client.split-by-domain", bool2).booleanValue();
        this.f293201w = m228721d("trace.db.client.split-by-instance", bool2).booleanValue();
        this.f293202x = Collections.unmodifiableSet(new LinkedHashSet(m228726k("trace.split-by-tags", "")));
        this.f293203y = m228725j("trace.scope.depth.limit", 100);
        this.f293204z = m228725j("trace.partial.flush.min.spans", 1000);
        this.f293138A = m228721d("trace.runtime.context.field.injection", bool).booleanValue();
        this.f293139B = m228730r("propagation.style.extract", f293132t0);
        this.f293140C = m228730r("propagation.style.inject", f293133u0);
        this.f293141D = m228721d("jmxfetch.enabled", bool).booleanValue();
        this.f293142E = m228706E("jmxfetch.config.dir", null);
        this.f293143F = m228726k("jmxfetch.config", null);
        this.f293144G = m228726k("jmxfetch.metrics-configs", null);
        this.f293145H = m228725j("jmxfetch.check-period", null);
        this.f293146I = m228725j("jmxfetch.refresh-beans-period", null);
        this.f293147J = m228706E("jmxfetch.statsd.host", null);
        this.f293148K = m228725j("jmxfetch.statsd.port", 8125);
        this.f293149L = m228721d("trace.health.metrics.enabled", bool2).booleanValue();
        this.f293150M = m228706E("trace.health.metrics.statsd.host", null);
        this.f293151N = m228725j("trace.health.metrics.statsd.port", null);
        this.f293152O = m228721d("logs.injection", bool2).booleanValue();
        this.f293153P = m228721d("trace.report-hostname", bool2).booleanValue();
        this.f293154Q = m228706E("trace.annotations", f293134v0);
        this.f293155R = m228706E("trace.methods", f293135w0);
        this.f293156S = m228721d("trace.executors.all", bool2).booleanValue();
        this.f293157T = m228726k("trace.executors", "");
        this.f293158U = m228721d("trace.analytics.enabled", bool2).booleanValue();
        this.f293159V = m228727m("trace.sampling.service.rules", null);
        this.f293160W = m228727m("trace.sampling.operation.rules", null);
        this.f293161X = m228722e("trace.sample.rate", null);
        this.f293162Y = m228722e("trace.rate.limit", Double.valueOf(100.0d));
        this.f293163Z = m228721d("profiling.enabled", bool2).booleanValue();
        this.f293165a0 = m228706E("profiling.url", null);
        this.f293167b0 = m228727m("profiling.tags", null);
        this.f293169c0 = m228725j("profiling.start-delay", 10).intValue();
        this.f293171d0 = m228721d("profiling.experimental.start-force-first", bool2).booleanValue();
        this.f293173e0 = m228725j("profiling.upload.period", 60).intValue();
        this.f293175f0 = m228706E("profiling.jfr-template-override-file", null);
        this.f293177g0 = m228725j("profiling.upload.timeout", 30).intValue();
        this.f293179h0 = m228706E("profiling.upload.compression", "on");
        this.f293181i0 = m228706E("profiling.proxy.host", null);
        this.f293183j0 = m228725j("profiling.proxy.port", 8080).intValue();
        this.f293185k0 = m228706E("profiling.proxy.username", null);
        this.f293187l0 = m228706E("profiling.proxy.password", null);
        Integer numValueOf = Integer.valueOf(Constants.LX_LAST_PAGE_INDEX);
        this.f293189m0 = m228725j("profiling.exception.sample.limit", numValueOf).intValue();
        this.f293191n0 = m228725j("profiling.exception.histogram.top-items", 50).intValue();
        this.f293193o0 = m228725j("profiling.exception.histogram.max-collection-size", numValueOf).intValue();
    }

    @Deprecated
    /* renamed from: E */
    public static String m228706E(String str, String str2) {
        String property = System.getProperties().getProperty(m228716S(str));
        return property != null ? property : str2;
    }

    /* renamed from: F */
    public static <T> T m228707F(String str, Class<T> cls, T t14) {
        try {
            return (T) m228717T(m228706E(str, null), cls, t14);
        } catch (NumberFormatException unused) {
            return t14;
        }
    }

    /* renamed from: K */
    public static Properties m228708K() throws IOException {
        Properties properties = new Properties();
        String property = System.getProperty(m228716S("trace.config"));
        if (property == null) {
            property = System.getenv(m228715R("trace.config"));
        }
        if (property != null) {
            File file = new File(property.replaceFirst("^~", System.getProperty("user.home")));
            if (file.exists()) {
                try {
                    FileReader fileReader = new FileReader(file);
                    try {
                        properties.load(fileReader);
                        fileReader.close();
                        return properties;
                    } catch (Throwable th4) {
                        try {
                            fileReader.close();
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                        }
                        throw th4;
                    }
                } catch (FileNotFoundException | IOException unused) {
                }
            }
        }
        return properties;
    }

    /* renamed from: L */
    public static Map<String, String> m228709L(int i14) {
        return new HashMap(i14 + 1, 1.0f);
    }

    /* renamed from: M */
    public static Map<String, String> m228710M(Map<String, String> map, Properties properties, String... strArr) {
        HashMap map2 = new HashMap(map);
        for (String str : strArr) {
            String property = properties.getProperty(str, null);
            if (property != null) {
                map2.put(str, property);
            }
        }
        return Collections.unmodifiableMap(map2);
    }

    /* renamed from: N */
    public static Set<Integer> m228711N(String str, String str2) throws NumberFormatException {
        String strReplaceAll = str.replaceAll("\\s", "");
        if (!strReplaceAll.matches("\\d{3}(?:-\\d{3})?(?:,\\d{3}(?:-\\d{3})?)*")) {
            throw new NumberFormatException();
        }
        String[] strArrSplit = strReplaceAll.split(",", -1);
        HashSet hashSet = new HashSet();
        for (String str3 : strArrSplit) {
            String[] strArrSplit2 = str3.split(FlightsConstants.MINUS_OPERATOR, -1);
            if (strArrSplit2.length == 1) {
                hashSet.add(Integer.valueOf(Integer.parseInt(strArrSplit2[0])));
            } else if (strArrSplit2.length == 2) {
                int i14 = Integer.parseInt(strArrSplit2[0]);
                int i15 = Integer.parseInt(strArrSplit2[1]);
                int iMax = Math.max(i14, i15);
                for (int iMin = Math.min(i14, i15); iMin <= iMax; iMin++) {
                    hashSet.add(Integer.valueOf(iMin));
                }
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    /* renamed from: O */
    public static List<String> m228712O(String str) {
        if (str == null || str.trim().isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        String[] strArrSplit = str.split(",", -1);
        for (int i14 = 0; i14 < strArrSplit.length; i14++) {
            strArrSplit[i14] = strArrSplit[i14].trim();
        }
        return Collections.unmodifiableList(Arrays.asList(strArrSplit));
    }

    /* renamed from: P */
    public static Map<String, String> m228713P(String str, String str2) {
        if (str == null || str.trim().isEmpty()) {
            return Collections.EMPTY_MAP;
        }
        if (!str.matches("(([^,:]+:[^,:]*,)*([^,:]+:[^,:]*),?)?")) {
            return Collections.EMPTY_MAP;
        }
        String[] strArrSplit = str.split(",", -1);
        Map<String, String> mapM228709L = m228709L(strArrSplit.length);
        for (String str3 : strArrSplit) {
            String[] strArrSplit2 = str3.split(":", -1);
            if (strArrSplit2.length == 2) {
                String strTrim = strArrSplit2[0].trim();
                String strTrim2 = strArrSplit2[1].trim();
                if (strTrim2.length() > 0) {
                    mapM228709L.put(strTrim, strTrim2);
                }
            }
        }
        return Collections.unmodifiableMap(mapM228709L);
    }

    /* renamed from: Q */
    public static Set<String> m228714Q(String str) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str2 : str.split("[,\\s]+")) {
            if (!str2.isEmpty()) {
                linkedHashSet.add(str2);
            }
        }
        return Collections.unmodifiableSet(linkedHashSet);
    }

    /* renamed from: R */
    public static String m228715R(String str) {
        return f293128p0.matcher(m228716S(str).toUpperCase(Locale.US)).replaceAll("_");
    }

    /* renamed from: S */
    public static String m228716S(String str) {
        return "dd." + str;
    }

    /* renamed from: T */
    public static <T> T m228717T(String str, Class<T> cls, T t14) {
        if (str == null || str.trim().isEmpty()) {
            return t14;
        }
        try {
            return (T) cls.getMethod("valueOf", String.class).invoke(null, str);
        } catch (IllegalAccessException | NoSuchMethodException e14) {
            throw new NumberFormatException(e14.toString());
        } catch (NumberFormatException e15) {
            throw e15;
        } catch (Throwable th4) {
            throw new NumberFormatException(th4.toString());
        }
    }

    /* renamed from: a */
    public static Set<a> m228718a(Set<String> set) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            try {
                linkedHashSet.add(a.valueOf(it.next().toUpperCase(Locale.US)));
            } catch (IllegalArgumentException unused) {
            }
        }
        return Collections.unmodifiableSet(linkedHashSet);
    }

    /* renamed from: b */
    public static C72590a m228719b() {
        return f293137y0;
    }

    /* renamed from: c */
    public static C72590a m228720c(Properties properties) {
        return (properties == null || properties.isEmpty()) ? f293137y0 : new C72590a(properties, f293137y0);
    }

    @Deprecated
    /* renamed from: d */
    public static Boolean m228721d(String str, Boolean bool) {
        return (Boolean) m228707F(str, Boolean.class, bool);
    }

    @Deprecated
    /* renamed from: e */
    public static Double m228722e(String str, Double d14) {
        return (Double) m228707F(str, Double.class, d14);
    }

    /* renamed from: h */
    public static String m228723h() throws IOException {
        String line = System.getProperty("os.name").startsWith("Windows") ? System.getenv("COMPUTERNAME") : System.getenv("HOSTNAME");
        if (line != null && !line.isEmpty()) {
            return line.trim();
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("hostname").getInputStream()));
            try {
                line = bufferedReader.readLine();
                bufferedReader.close();
            } finally {
            }
        } catch (Exception unused) {
        }
        if (line != null && !line.isEmpty()) {
            return line.trim();
        }
        try {
            return InetAddress.getLocalHost().getHostName();
        } catch (UnknownHostException unused2) {
            return null;
        }
    }

    /* renamed from: i */
    public static Set<Integer> m228724i(String str, Set<Integer> set) {
        String strM228706E = m228706E(str, null);
        if (strM228706E == null) {
            return set;
        }
        try {
            return m228711N(strM228706E, str);
        } catch (NumberFormatException unused) {
            return set;
        }
    }

    /* renamed from: j */
    public static Integer m228725j(String str, Integer num) {
        return (Integer) m228707F(str, Integer.class, num);
    }

    @Deprecated
    /* renamed from: k */
    public static List<String> m228726k(String str, String str2) {
        return m228712O(m228706E(str, str2));
    }

    @Deprecated
    /* renamed from: m */
    public static Map<String, String> m228727m(String str, String str2) {
        return m228713P(m228706E(str, str2), m228716S(str));
    }

    /* renamed from: n */
    public static Map<String, String> m228728n(Map<String, String> map, String... strArr) {
        HashMap map2 = new HashMap(map);
        for (String str : strArr) {
            String strM228706E = m228706E(str, null);
            if (strM228706E != null) {
                map2.put(str, strM228706E);
            }
        }
        return Collections.unmodifiableMap(map2);
    }

    /* renamed from: q */
    public static Set<a> m228729q(Properties properties, String str) {
        String property = properties.getProperty(str);
        if (property == null) {
            return null;
        }
        Set<a> setM228718a = m228718a(m228714Q(property));
        if (setM228718a.isEmpty()) {
            return null;
        }
        return setM228718a;
    }

    /* renamed from: r */
    public static Set<a> m228730r(String str, String str2) {
        Set<a> setM228718a = m228718a(m228714Q(m228706E(str, str2)));
        return setM228718a.isEmpty() ? m228718a(m228714Q(str2)) : setM228718a;
    }

    /* renamed from: u */
    public static Boolean m228731u(Properties properties, String str, Boolean bool) {
        return (Boolean) m228717T(properties.getProperty(str), Boolean.class, bool);
    }

    /* renamed from: v */
    public static Double m228732v(Properties properties, String str, Double d14) {
        return (Double) m228717T(properties.getProperty(str), Double.class, d14);
    }

    /* renamed from: w */
    public static Set<Integer> m228733w(Properties properties, String str, Set<Integer> set) {
        String property = properties.getProperty(str);
        if (property == null) {
            return set;
        }
        try {
            return m228711N(property, str);
        } catch (NumberFormatException unused) {
            return set;
        }
    }

    /* renamed from: x */
    public static Integer m228734x(Properties properties, String str, Integer num) {
        return (Integer) m228717T(properties.getProperty(str), Integer.class, num);
    }

    /* renamed from: y */
    public static List<String> m228735y(Properties properties, String str, List<String> list) {
        String property = properties.getProperty(str);
        return (property == null || property.trim().isEmpty()) ? list : m228712O(property);
    }

    /* renamed from: z */
    public static Map<String, String> m228736z(Properties properties, String str, Map<String, String> map) {
        String property = properties.getProperty(str);
        return (property == null || property.trim().isEmpty()) ? map : m228713P(property, str);
    }

    /* renamed from: A */
    public final Map<String, String> m228737A() {
        Map<String, String> mapM228709L = m228709L(2);
        mapM228709L.put("runtime-id", this.f293164a);
        return Collections.unmodifiableMap(mapM228709L);
    }

    /* renamed from: B */
    public Integer m228738B() {
        return this.f293203y;
    }

    /* renamed from: C */
    public Map<String, String> m228739C() {
        return this.f293186l;
    }

    /* renamed from: D */
    public String m228740D() {
        return this.f293168c;
    }

    /* renamed from: G */
    public Set<String> m228741G() {
        return this.f293202x;
    }

    /* renamed from: H */
    public Double m228742H() {
        return this.f293161X;
    }

    /* renamed from: I */
    public boolean m228743I() {
        return this.f293182j;
    }

    /* renamed from: J */
    public boolean m228744J(String str) {
        String str2 = "trace." + str + ".enabled";
        Boolean bool = Boolean.TRUE;
        if (!m228721d(str2, bool).booleanValue()) {
            return false;
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append("trace.");
        sb4.append(str.toLowerCase(Locale.US));
        sb4.append(".enabled");
        return m228721d(sb4.toString(), bool).booleanValue();
    }

    /* renamed from: f */
    public final Map<String, String> m228745f() {
        return this.f293188m;
    }

    /* renamed from: g */
    public Map<String, String> m228746g() {
        return this.f293195q;
    }

    /* renamed from: l */
    public Map<String, String> m228747l() {
        String strM228723h;
        HashMap map = new HashMap(m228737A());
        map.put("language", "jvm");
        if (this.f293153P && (strM228723h = m228723h()) != null && !strM228723h.isEmpty()) {
            map.put("_dd.hostname", strM228723h);
        }
        return Collections.unmodifiableMap(map);
    }

    /* renamed from: o */
    public Map<String, String> m228748o() {
        Map<String, String> mapM228709L = m228709L(m228745f().size() + this.f293190n.size());
        mapM228709L.putAll(m228745f());
        mapM228709L.putAll(this.f293190n);
        return Collections.unmodifiableMap(mapM228709L);
    }

    /* renamed from: p */
    public Integer m228749p() {
        return this.f293204z;
    }

    /* renamed from: s */
    public Set<a> m228750s() {
        return this.f293139B;
    }

    /* renamed from: t */
    public Set<a> m228751t() {
        return this.f293140C;
    }

    public String toString() {
        return "Config{runtimeId='" + this.f293164a + "', site='" + this.f293166b + "', serviceName='" + this.f293168c + "', traceEnabled=" + this.f293170d + ", integrationsEnabled=" + this.f293172e + ", writerType='" + this.f293174f + "', agentHost='" + this.f293176g + "', agentPort=" + this.f293178h + ", agentUnixDomainSocket='" + this.f293180i + "', prioritySamplingEnabled=" + this.f293182j + ", traceResolverEnabled=" + this.f293184k + ", serviceMapping=" + this.f293186l + ", tags=" + this.f293188m + ", spanTags=" + this.f293190n + ", jmxTags=" + this.f293192o + ", excludedClasses=" + this.f293194p + ", headerTags=" + this.f293195q + ", httpServerErrorStatuses=" + this.f293196r + ", httpClientErrorStatuses=" + this.f293197s + ", httpServerTagQueryString=" + this.f293198t + ", httpClientTagQueryString=" + this.f293199u + ", httpClientSplitByDomain=" + this.f293200v + ", dbClientSplitByInstance=" + this.f293201w + ", splitByTags=" + this.f293202x + ", scopeDepthLimit=" + this.f293203y + ", partialFlushMinSpans=" + this.f293204z + ", runtimeContextFieldInjection=" + this.f293138A + ", propagationStylesToExtract=" + this.f293139B + ", propagationStylesToInject=" + this.f293140C + ", jmxFetchEnabled=" + this.f293141D + ", jmxFetchConfigDir='" + this.f293142E + "', jmxFetchConfigs=" + this.f293143F + ", jmxFetchMetricsConfigs=" + this.f293144G + ", jmxFetchCheckPeriod=" + this.f293145H + ", jmxFetchRefreshBeansPeriod=" + this.f293146I + ", jmxFetchStatsdHost='" + this.f293147J + "', jmxFetchStatsdPort=" + this.f293148K + ", healthMetricsEnabled=" + this.f293149L + ", healthMetricsStatsdHost='" + this.f293150M + "', healthMetricsStatsdPort=" + this.f293151N + ", logsInjectionEnabled=" + this.f293152O + ", reportHostName=" + this.f293153P + ", traceAnnotations='" + this.f293154Q + "', traceMethods='" + this.f293155R + "', traceExecutorsAll=" + this.f293156S + ", traceExecutors=" + this.f293157T + ", traceAnalyticsEnabled=" + this.f293158U + ", traceSamplingServiceRules=" + this.f293159V + ", traceSamplingOperationRules=" + this.f293160W + ", traceSampleRate=" + this.f293161X + ", traceRateLimit=" + this.f293162Y + ", profilingEnabled=" + this.f293163Z + ", profilingUrl='" + this.f293165a0 + "', profilingTags=" + this.f293167b0 + ", profilingStartDelay=" + this.f293169c0 + ", profilingStartForceFirst=" + this.f293171d0 + ", profilingUploadPeriod=" + this.f293173e0 + ", profilingTemplateOverrideFile='" + this.f293175f0 + "', profilingUploadTimeout=" + this.f293177g0 + ", profilingUploadCompression='" + this.f293179h0 + "', profilingProxyHost='" + this.f293181i0 + "', profilingProxyPort=" + this.f293183j0 + ", profilingProxyUsername='" + this.f293185k0 + "', profilingProxyPassword='" + this.f293187l0 + "', profilingExceptionSampleLimit=" + this.f293189m0 + ", profilingExceptionHistogramTopItems=" + this.f293191n0 + ", profilingExceptionHistogramMaxCollectionSize=" + this.f293193o0 + '}';
    }

    public C72590a(Properties properties, C72590a c72590a) {
        this.f293164a = c72590a.f293164a;
        this.f293166b = properties.getProperty("site", c72590a.f293166b);
        this.f293168c = properties.getProperty("service", properties.getProperty("service.name", c72590a.f293168c));
        this.f293170d = m228731u(properties, "trace.enabled", Boolean.valueOf(c72590a.f293170d)).booleanValue();
        this.f293172e = m228731u(properties, "integrations.enabled", Boolean.valueOf(c72590a.f293172e)).booleanValue();
        this.f293174f = properties.getProperty("writer.type", c72590a.f293174f);
        this.f293176g = properties.getProperty("agent.host", c72590a.f293176g);
        this.f293178h = m228734x(properties, "trace.agent.port", m228734x(properties, "agent.port", Integer.valueOf(c72590a.f293178h))).intValue();
        this.f293180i = properties.getProperty("trace.agent.unix.domain.socket", c72590a.f293180i);
        this.f293182j = m228731u(properties, "priority.sampling", Boolean.valueOf(c72590a.f293182j)).booleanValue();
        this.f293184k = m228731u(properties, "trace.resolver.enabled", Boolean.valueOf(c72590a.f293184k)).booleanValue();
        this.f293186l = m228736z(properties, "service.mapping", c72590a.f293186l);
        HashMap map = new HashMap(m228736z(properties, "trace.global.tags", Collections.EMPTY_MAP));
        map.putAll(m228736z(properties, C20314k.a.f69535g, c72590a.f293188m));
        this.f293188m = m228710M(map, properties, "env", "version");
        this.f293190n = m228736z(properties, "trace.span.tags", c72590a.f293190n);
        this.f293192o = m228736z(properties, "trace.jmx.tags", c72590a.f293192o);
        this.f293194p = m228735y(properties, "trace.classes.exclude", c72590a.f293194p);
        this.f293195q = m228736z(properties, "trace.header.tags", c72590a.f293195q);
        this.f293196r = m228733w(properties, "http.server.error.statuses", c72590a.f293196r);
        this.f293197s = m228733w(properties, "http.client.error.statuses", c72590a.f293197s);
        this.f293198t = m228731u(properties, "http.server.tag.query-string", Boolean.valueOf(c72590a.f293198t)).booleanValue();
        this.f293199u = m228731u(properties, "http.client.tag.query-string", Boolean.valueOf(c72590a.f293199u)).booleanValue();
        this.f293200v = m228731u(properties, "trace.http.client.split-by-domain", Boolean.valueOf(c72590a.f293200v)).booleanValue();
        this.f293201w = m228731u(properties, "trace.db.client.split-by-instance", Boolean.valueOf(c72590a.f293201w)).booleanValue();
        this.f293202x = Collections.unmodifiableSet(new LinkedHashSet(m228735y(properties, "trace.split-by-tags", new ArrayList(c72590a.f293202x))));
        this.f293203y = m228734x(properties, "trace.scope.depth.limit", c72590a.f293203y);
        this.f293204z = m228734x(properties, "trace.partial.flush.min.spans", c72590a.f293204z);
        this.f293138A = m228731u(properties, "trace.runtime.context.field.injection", Boolean.valueOf(c72590a.f293138A)).booleanValue();
        Set<a> setM228729q = m228729q(properties, "propagation.style.extract");
        this.f293139B = setM228729q == null ? c72590a.f293139B : setM228729q;
        Set<a> setM228729q2 = m228729q(properties, "propagation.style.inject");
        this.f293140C = setM228729q2 == null ? c72590a.f293140C : setM228729q2;
        this.f293141D = m228731u(properties, "jmxfetch.enabled", Boolean.valueOf(c72590a.f293141D)).booleanValue();
        this.f293142E = properties.getProperty("jmxfetch.config.dir", c72590a.f293142E);
        this.f293143F = m228735y(properties, "jmxfetch.config", c72590a.f293143F);
        this.f293144G = m228735y(properties, "jmxfetch.metrics-configs", c72590a.f293144G);
        this.f293145H = m228734x(properties, "jmxfetch.check-period", c72590a.f293145H);
        this.f293146I = m228734x(properties, "jmxfetch.refresh-beans-period", c72590a.f293146I);
        this.f293147J = properties.getProperty("jmxfetch.statsd.host", c72590a.f293147J);
        this.f293148K = m228734x(properties, "jmxfetch.statsd.port", c72590a.f293148K);
        Boolean bool = Boolean.FALSE;
        this.f293149L = m228731u(properties, "trace.health.metrics.enabled", bool).booleanValue();
        this.f293150M = properties.getProperty("trace.health.metrics.statsd.host", c72590a.f293150M);
        this.f293151N = m228734x(properties, "trace.health.metrics.statsd.port", c72590a.f293151N);
        this.f293152O = m228721d("logs.injection", bool).booleanValue();
        this.f293153P = m228731u(properties, "trace.report-hostname", Boolean.valueOf(c72590a.f293153P)).booleanValue();
        this.f293154Q = properties.getProperty("trace.annotations", c72590a.f293154Q);
        this.f293155R = properties.getProperty("trace.methods", c72590a.f293155R);
        this.f293156S = m228731u(properties, "trace.executors.all", Boolean.valueOf(c72590a.f293156S)).booleanValue();
        this.f293157T = m228735y(properties, "trace.executors", c72590a.f293157T);
        this.f293158U = m228731u(properties, "trace.analytics.enabled", Boolean.valueOf(c72590a.f293158U)).booleanValue();
        this.f293159V = m228736z(properties, "trace.sampling.service.rules", c72590a.f293159V);
        this.f293160W = m228736z(properties, "trace.sampling.operation.rules", c72590a.f293160W);
        this.f293161X = m228732v(properties, "trace.sample.rate", c72590a.f293161X);
        this.f293162Y = m228732v(properties, "trace.rate.limit", c72590a.f293162Y);
        this.f293163Z = m228731u(properties, "profiling.enabled", Boolean.valueOf(c72590a.f293163Z)).booleanValue();
        this.f293165a0 = properties.getProperty("profiling.url", c72590a.f293165a0);
        this.f293167b0 = m228736z(properties, "profiling.tags", c72590a.f293167b0);
        this.f293169c0 = m228734x(properties, "profiling.start-delay", Integer.valueOf(c72590a.f293169c0)).intValue();
        this.f293171d0 = m228731u(properties, "profiling.experimental.start-force-first", Boolean.valueOf(c72590a.f293171d0)).booleanValue();
        this.f293173e0 = m228734x(properties, "profiling.upload.period", Integer.valueOf(c72590a.f293173e0)).intValue();
        this.f293175f0 = properties.getProperty("profiling.jfr-template-override-file", c72590a.f293175f0);
        this.f293177g0 = m228734x(properties, "profiling.upload.timeout", Integer.valueOf(c72590a.f293177g0)).intValue();
        this.f293179h0 = properties.getProperty("profiling.upload.compression", c72590a.f293179h0);
        this.f293181i0 = properties.getProperty("profiling.proxy.host", c72590a.f293181i0);
        this.f293183j0 = m228734x(properties, "profiling.proxy.port", Integer.valueOf(c72590a.f293183j0)).intValue();
        this.f293185k0 = properties.getProperty("profiling.proxy.username", c72590a.f293185k0);
        this.f293187l0 = properties.getProperty("profiling.proxy.password", c72590a.f293187l0);
        this.f293189m0 = m228734x(properties, "profiling.exception.sample.limit", Integer.valueOf(c72590a.f293189m0)).intValue();
        this.f293191n0 = m228734x(properties, "profiling.exception.histogram.top-items", Integer.valueOf(c72590a.f293191n0)).intValue();
        this.f293193o0 = m228734x(properties, "profiling.exception.histogram.max-collection-size", Integer.valueOf(c72590a.f293193o0)).intValue();
    }
}
