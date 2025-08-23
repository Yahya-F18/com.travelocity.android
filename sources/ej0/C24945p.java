package ej0;

import gj0.C30190b;
import java.util.List;
import java.util.Map;
import java.util.Set;
import lj0.C44053a;

/* compiled from: InstrumenterConfig.java */
/* renamed from: ej0.p */
/* loaded from: classes17.dex */
public class C24945p {

    /* renamed from: F */
    public static final C24945p f89681F = new C24945p(C30190b.m90091j());

    /* renamed from: A */
    public final String f89682A;

    /* renamed from: B */
    public final boolean f89683B;

    /* renamed from: C */
    public final Map<String, Set<String>> f89684C;

    /* renamed from: D */
    public final Map<String, Set<String>> f89685D;

    /* renamed from: E */
    public final boolean f89686E;

    /* renamed from: a */
    public final C30190b f89687a;

    /* renamed from: b */
    public final boolean f89688b;

    /* renamed from: c */
    public final boolean f89689c;

    /* renamed from: d */
    public final boolean f89690d;

    /* renamed from: e */
    public final boolean f89691e;

    /* renamed from: f */
    public final boolean f89692f;

    /* renamed from: g */
    public final boolean f89693g;

    /* renamed from: h */
    public final boolean f89694h;

    /* renamed from: i */
    public final List<String> f89695i;

    /* renamed from: j */
    public final Set<String> f89696j;

    /* renamed from: k */
    public final String f89697k;

    /* renamed from: l */
    public final String f89698l;

    /* renamed from: m */
    public final String f89699m;

    /* renamed from: n */
    public final boolean f89700n;

    /* renamed from: o */
    public final List<String> f89701o;

    /* renamed from: p */
    public final String f89702p;

    /* renamed from: q */
    public final Set<String> f89703q;

    /* renamed from: r */
    public final List<String> f89704r;

    /* renamed from: s */
    public final EnumC24949t f89705s;

    /* renamed from: t */
    public final String f89706t;

    /* renamed from: u */
    public final boolean f89707u;

    /* renamed from: v */
    public final boolean f89708v;

    /* renamed from: w */
    public final Boolean f89709w;

    /* renamed from: x */
    public final int f89710x;

    /* renamed from: y */
    public final boolean f89711y;

    /* renamed from: z */
    public final boolean f89712z;

    public C24945p(C30190b c30190b) {
        this.f89687a = c30190b;
        this.f89688b = c30190b.m90095e("integrations.enabled", true, new String[0]);
        this.f89689c = c30190b.m90095e("trace.enabled", true, new String[0]);
        this.f89690d = c30190b.m90095e("trace.otel.enabled", false, new String[0]);
        this.f89691e = c30190b.m90095e("trace.128.bit.traceid.logging.enabled", false, new String[0]);
        this.f89692f = c30190b.m90095e("profiling.enabled", false, new String[0]);
        this.f89693g = c30190b.m90095e("instrumentation.telemetry.enabled", true, new String[0]);
        this.f89694h = c30190b.m90095e("trace.executors.all", false, new String[0]);
        this.f89695i = C44053a.m138477a(c30190b.m90103n("trace.executors"));
        this.f89696j = C44053a.m138478b(c30190b.m90103n("trace.thread-pool-executors.exclude"));
        this.f89697k = c30190b.m90111v("trace.jdbc.prepared.statement.class.name", "", new String[0]);
        this.f89698l = c30190b.m90111v("trace.jdbc.connection.class.name", "", new String[0]);
        this.f89699m = c30190b.m90111v("trace.http.url.connection.class.name", "", new String[0]);
        this.f89700n = c30190b.m90095e("profiling.directallocation.enabled", false, new String[0]);
        this.f89701o = C44053a.m138477a(c30190b.m90103n("trace.classes.exclude"));
        this.f89702p = c30190b.m90110u("trace.classes.exclude.file");
        this.f89703q = C44053a.m138478b(c30190b.m90103n("trace.classloaders.exclude"));
        this.f89704r = C44053a.m138477a(c30190b.m90103n("trace.codesources.exclude"));
        this.f89705s = (EnumC24949t) c30190b.m90098h("resolver.cache.config", EnumC24949t.class, EnumC24949t.f89731e);
        this.f89706t = c30190b.m90110u("resolver.cache.dir");
        this.f89707u = c30190b.m90095e("resolver.names.are.unique", false, new String[0]);
        this.f89708v = c30190b.m90095e("resolver.use.loadclass", true, new String[0]);
        this.f89709w = c30190b.m90094d("resolver.use.url.caches");
        this.f89710x = c30190b.m90100k("resolver.reset.interval", 300, new String[0]);
        this.f89711y = c30190b.m90095e("trace.runtime.context.field.injection", true, new String[0]);
        this.f89712z = c30190b.m90095e("trace.serialversionuid.field.injection", true, new String[0]);
        this.f89682A = c30190b.m90111v("trace.annotations", C24935f.f89655j, new String[0]);
        this.f89683B = c30190b.m90095e("trace.annotation.async", false, new String[0]);
        this.f89684C = C24946q.m74076e(c30190b.m90111v("trace.methods", C24935f.f89656k, new String[0]));
        this.f89685D = C24946q.m74076e(c30190b.m90111v("measure.methods", "", new String[0]));
        this.f89686E = c30190b.m90095e("trace.internal.exit.on.failure", false, new String[0]);
    }

    /* renamed from: a */
    public static C24945p m74069a() {
        return f89681F;
    }

    /* renamed from: b */
    public boolean m74070b(Iterable<String> iterable, boolean z14) {
        return this.f89687a.m90112w(iterable, "integration.", ".enabled", z14);
    }

    /* renamed from: c */
    public boolean m74071c() {
        return this.f89692f;
    }

    public String toString() {
        return "InstrumenterConfig{integrationsEnabled=" + this.f89688b + ", traceEnabled=" + this.f89689c + ", traceOtelEnabled=" + this.f89690d + ", logs128bTraceIdEnabled=" + this.f89691e + ", profilingEnabled=" + this.f89692f + ", telemetryEnabled=" + this.f89693g + ", traceExecutorsAll=" + this.f89694h + ", traceExecutors=" + this.f89695i + ", jdbcPreparedStatementClassName='" + this.f89697k + "', jdbcConnectionClassName='" + this.f89698l + "', httpURLConnectionClassName='" + this.f89699m + "', excludedClasses=" + this.f89701o + ", excludedClassesFile=" + this.f89702p + ", excludedClassLoaders=" + this.f89703q + ", excludedCodeSources=" + this.f89704r + ", resolverCacheConfig=" + this.f89705s + ", resolverCacheDir=" + this.f89706t + ", resolverNamesAreUnique=" + this.f89707u + ", resolverUseLoadClass=" + this.f89708v + ", resolverUseUrlCaches=" + this.f89709w + ", resolverResetInterval=" + this.f89710x + ", runtimeContextFieldInjection=" + this.f89711y + ", serialVersionUIDFieldInjection=" + this.f89712z + ", traceAnnotations='" + this.f89682A + "', traceAnnotationAsync=" + this.f89683B + ", traceMethods='" + this.f89684C + "', measureMethods= '" + this.f89685D + "', internalExitOnFailure=" + this.f89686E + '}';
    }
}
