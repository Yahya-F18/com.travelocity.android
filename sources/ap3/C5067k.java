package ap3;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import androidx.annotation.NonNull;
import bp3.C6846i;
import bp3.EnumC6839b;
import com.google.firebase.FirebaseApp;
import com.google.firebase.perf.session.SessionManager;
import cp3.C20428a;
import cp3.C20430c;
import cp3.C20434g;
import cp3.C20435h;
import cp3.C20436i;
import cp3.C20440m;
import cp3.EnumC20431d;
import cp3.InterfaceC20437j;
import go3.InterfaceC30523b;
import ho3.InterfaceC32558g;
import java.lang.ref.WeakReference;
import java.text.DecimalFormat;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import mk3.InterfaceC52417j;
import po3.C60762a;
import po3.C60766e;
import qo3.C62835a;
import ro3.C65782a;
import uo3.C76121a;
import uo3.C76122b;
import wo3.AbstractC80125e;

/* compiled from: TransportManager.java */
/* renamed from: ap3.k */
/* loaded from: classes10.dex */
public class C5067k implements C62835a.b {

    /* renamed from: u */
    public static final C76121a f27505u = C76121a.m238306e();

    /* renamed from: v */
    public static final C5067k f27506v = new C5067k();

    /* renamed from: d */
    public final Map<String, Integer> f27507d;

    /* renamed from: g */
    public FirebaseApp f27510g;

    /* renamed from: h */
    public C60766e f27511h;

    /* renamed from: i */
    public InterfaceC32558g f27512i;

    /* renamed from: j */
    public InterfaceC30523b<InterfaceC52417j> f27513j;

    /* renamed from: k */
    public C5058b f27514k;

    /* renamed from: m */
    public Context f27516m;

    /* renamed from: n */
    public C65782a f27517n;

    /* renamed from: o */
    public C5060d f27518o;

    /* renamed from: p */
    public C62835a f27519p;

    /* renamed from: q */
    public C20430c.b f27520q;

    /* renamed from: r */
    public String f27521r;

    /* renamed from: s */
    public String f27522s;

    /* renamed from: e */
    public final ConcurrentLinkedQueue<C5059c> f27508e = new ConcurrentLinkedQueue<>();

    /* renamed from: f */
    public final AtomicBoolean f27509f = new AtomicBoolean(false);

    /* renamed from: t */
    public boolean f27523t = false;

    /* renamed from: l */
    public ExecutorService f27515l = new ThreadPoolExecutor(0, 1, 10, TimeUnit.SECONDS, new LinkedBlockingQueue());

    @SuppressLint({"ThreadPoolCreation"})
    public C5067k() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.f27507d = concurrentHashMap;
        concurrentHashMap.put("KEY_AVAILABLE_TRACES_FOR_CACHING", 50);
        concurrentHashMap.put("KEY_AVAILABLE_NETWORK_REQUESTS_FOR_CACHING", 50);
        concurrentHashMap.put("KEY_AVAILABLE_GAUGES_FOR_CACHING", 50);
    }

    /* renamed from: b */
    public static /* synthetic */ void m23963b(C5067k c5067k, C5059c c5059c) {
        c5067k.getClass();
        c5067k.m23974A(c5059c.f27472a, c5059c.f27473b);
    }

    /* renamed from: c */
    public static /* synthetic */ void m23964c(C5067k c5067k, C20440m c20440m, EnumC20431d enumC20431d) {
        c5067k.getClass();
        c5067k.m23974A(C20436i.m59576n().m59592k(c20440m), enumC20431d);
    }

    /* renamed from: d */
    public static /* synthetic */ void m23965d(C5067k c5067k, C20435h c20435h, EnumC20431d enumC20431d) {
        c5067k.getClass();
        c5067k.m23974A(C20436i.m59576n().m59591j(c20435h), enumC20431d);
    }

    /* renamed from: f */
    public static /* synthetic */ void m23967f(C5067k c5067k, C20434g c20434g, EnumC20431d enumC20431d) {
        c5067k.getClass();
        c5067k.m23974A(C20436i.m59576n().m59590i(c20434g), enumC20431d);
    }

    /* renamed from: k */
    public static C5067k m23968k() {
        return f27506v;
    }

    /* renamed from: l */
    public static String m23969l(C20434g c20434g) {
        return String.format(Locale.ENGLISH, "gauges (hasMetadata: %b, cpuGaugeCount: %d, memoryGaugeCount: %d)", Boolean.valueOf(c20434g.m59483t()), Integer.valueOf(c20434g.m59481q()), Integer.valueOf(c20434g.m59480p()));
    }

    /* renamed from: m */
    public static String m23970m(C20435h c20435h) {
        return String.format(Locale.ENGLISH, "network request trace: %s (responseCode: %s, responseTime: %sms)", c20435h.m59519K(), c20435h.m59522N() ? String.valueOf(c20435h.m59511B()) : "UNKNOWN", new DecimalFormat("#.####").format((c20435h.m59526R() ? c20435h.m59517I() : 0L) / 1000.0d));
    }

    /* renamed from: n */
    public static String m23971n(InterfaceC20437j interfaceC20437j) {
        return interfaceC20437j.mo59581f() ? m23972o(interfaceC20437j.mo59582g()) : interfaceC20437j.mo59580e() ? m23970m(interfaceC20437j.mo59577a()) : interfaceC20437j.mo59579d() ? m23969l(interfaceC20437j.mo59578c()) : "log";
    }

    /* renamed from: o */
    public static String m23972o(C20440m c20440m) {
        return String.format(Locale.ENGLISH, "trace metric: %s (duration: %sms)", c20440m.getName(), new DecimalFormat("#.####").format(c20440m.m59625B() / 1000.0d));
    }

    /* renamed from: p */
    public static String m23973p(Context context) {
        try {
            String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            return str == null ? "" : str;
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    /* renamed from: A */
    public final void m23974A(C20436i.b bVar, EnumC20431d enumC20431d) {
        if (!m23985u()) {
            if (m23983s(bVar)) {
                f27505u.m238308b("Transport is not initialized yet, %s will be queued for to be dispatched later", m23971n(bVar));
                this.f27508e.add(new C5059c(bVar, enumC20431d));
                return;
            }
            return;
        }
        C20436i c20436iM23989y = m23989y(bVar, enumC20431d);
        if (m23984t(c20436iM23989y)) {
            m23977g(c20436iM23989y);
            SessionManager.getInstance().stopGaugeCollectionIfSessionRunningTooLong();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0069  */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m23975B() {
        /*
            r4 = this;
            ro3.a r0 = r4.f27517n
            boolean r0 = r0.m206476K()
            if (r0 == 0) goto L70
            cp3.c$b r0 = r4.f27520q
            boolean r0 = r0.m59435h()
            if (r0 == 0) goto L15
            boolean r0 = r4.f27523t
            if (r0 != 0) goto L15
            goto L70
        L15:
            ho3.g r0 = r4.f27512i     // Catch: java.util.concurrent.TimeoutException -> L27 java.lang.InterruptedException -> L29 java.util.concurrent.ExecutionException -> L2b
            com.google.android.gms.tasks.Task r0 = r0.getId()     // Catch: java.util.concurrent.TimeoutException -> L27 java.lang.InterruptedException -> L29 java.util.concurrent.ExecutionException -> L2b
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.util.concurrent.TimeoutException -> L27 java.lang.InterruptedException -> L29 java.util.concurrent.ExecutionException -> L2b
            r2 = 60000(0xea60, double:2.9644E-319)
            java.lang.Object r0 = com.google.android.gms.tasks.Tasks.await(r0, r2, r1)     // Catch: java.util.concurrent.TimeoutException -> L27 java.lang.InterruptedException -> L29 java.util.concurrent.ExecutionException -> L2b
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.util.concurrent.TimeoutException -> L27 java.lang.InterruptedException -> L29 java.util.concurrent.ExecutionException -> L2b
            goto L5d
        L27:
            r0 = move-exception
            goto L2d
        L29:
            r0 = move-exception
            goto L3d
        L2b:
            r0 = move-exception
            goto L4d
        L2d:
            uo3.a r1 = ap3.C5067k.f27505u
            java.lang.String r0 = r0.getMessage()
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r2 = "Task to retrieve Installation Id is timed out: %s"
            r1.m238310d(r2, r0)
            goto L5c
        L3d:
            uo3.a r1 = ap3.C5067k.f27505u
            java.lang.String r0 = r0.getMessage()
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r2 = "Task to retrieve Installation Id is interrupted: %s"
            r1.m238310d(r2, r0)
            goto L5c
        L4d:
            uo3.a r1 = ap3.C5067k.f27505u
            java.lang.String r0 = r0.getMessage()
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r2 = "Unable to retrieve Installation Id: %s"
            r1.m238310d(r2, r0)
        L5c:
            r0 = 0
        L5d:
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L69
            cp3.c$b r4 = r4.f27520q
            r4.m59438k(r0)
            goto L70
        L69:
            uo3.a r4 = ap3.C5067k.f27505u
            java.lang.String r0 = "Firebase Installation Id is empty, contact Firebase Support for debugging."
            r4.m238315j(r0)
        L70:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ap3.C5067k.m23975B():void");
    }

    /* renamed from: C */
    public final void m23976C() {
        if (this.f27511h == null && m23985u()) {
            this.f27511h = C60766e.m189711c();
        }
    }

    /* renamed from: g */
    public final void m23977g(C20436i c20436i) {
        if (c20436i.mo59581f()) {
            f27505u.m238312g("Logging %s. In a minute, visit the Firebase console to view your data: %s", m23971n(c20436i), m23979i(c20436i.mo59582g()));
        } else {
            f27505u.m238312g("Logging %s", m23971n(c20436i));
        }
        this.f27514k.m23944b(c20436i);
    }

    /* renamed from: h */
    public final void m23978h() {
        this.f27519p.m195699k(new WeakReference<>(f27506v));
        C20430c.b bVarM59423u = C20430c.m59423u();
        this.f27520q = bVarM59423u;
        bVarM59423u.m59440m(this.f27510g.m53258o().m53351c()).m59437j(C20428a.m59399n().m59405h(this.f27521r).m59406i(C60762a.f241732b).m59407j(m23973p(this.f27516m)));
        this.f27509f.set(true);
        while (!this.f27508e.isEmpty()) {
            final C5059c c5059cPoll = this.f27508e.poll();
            if (c5059cPoll != null) {
                this.f27515l.execute(new Runnable() { // from class: ap3.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        C5067k.m23963b(this.f27503d, c5059cPoll);
                    }
                });
            }
        }
    }

    /* renamed from: i */
    public final String m23979i(C20440m c20440m) {
        String name = c20440m.getName();
        return name.startsWith("_st_") ? C76122b.m238319c(this.f27522s, this.f27521r, name) : C76122b.m238317a(this.f27522s, this.f27521r, name);
    }

    /* renamed from: j */
    public final Map<String, String> m23980j() {
        m23976C();
        C60766e c60766e = this.f27511h;
        return c60766e != null ? c60766e.m189713b() : Collections.EMPTY_MAP;
    }

    @Override // qo3.C62835a.b
    public void onUpdateAppState(EnumC20431d enumC20431d) {
        this.f27523t = enumC20431d == EnumC20431d.FOREGROUND;
        if (m23985u()) {
            this.f27515l.execute(new Runnable() { // from class: ap3.e
                @Override // java.lang.Runnable
                public final void run() {
                    C5067k c5067k = this.f27492d;
                    c5067k.f27518o.m23946a(c5067k.f27523t);
                }
            });
        }
    }

    /* renamed from: q */
    public final void m23981q(C20436i c20436i) {
        if (c20436i.mo59581f()) {
            this.f27519p.m195693d(EnumC6839b.TRACE_EVENT_RATE_LIMITED.toString(), 1L);
        } else if (c20436i.mo59580e()) {
            this.f27519p.m195693d(EnumC6839b.NETWORK_TRACE_EVENT_RATE_LIMITED.toString(), 1L);
        }
    }

    /* renamed from: r */
    public void m23982r(@NonNull FirebaseApp firebaseApp, @NonNull InterfaceC32558g interfaceC32558g, @NonNull InterfaceC30523b<InterfaceC52417j> interfaceC30523b) {
        this.f27510g = firebaseApp;
        this.f27522s = firebaseApp.m53258o().m53353e();
        this.f27512i = interfaceC32558g;
        this.f27513j = interfaceC30523b;
        this.f27515l.execute(new Runnable() { // from class: ap3.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f27502d.m23990z();
            }
        });
    }

    /* renamed from: s */
    public final boolean m23983s(InterfaceC20437j interfaceC20437j) {
        Integer num = this.f27507d.get("KEY_AVAILABLE_TRACES_FOR_CACHING");
        int iIntValue = num.intValue();
        Integer num2 = this.f27507d.get("KEY_AVAILABLE_NETWORK_REQUESTS_FOR_CACHING");
        int iIntValue2 = num2.intValue();
        Integer num3 = this.f27507d.get("KEY_AVAILABLE_GAUGES_FOR_CACHING");
        int iIntValue3 = num3.intValue();
        if (interfaceC20437j.mo59581f() && iIntValue > 0) {
            this.f27507d.put("KEY_AVAILABLE_TRACES_FOR_CACHING", Integer.valueOf(iIntValue - 1));
            return true;
        }
        if (interfaceC20437j.mo59580e() && iIntValue2 > 0) {
            this.f27507d.put("KEY_AVAILABLE_NETWORK_REQUESTS_FOR_CACHING", Integer.valueOf(iIntValue2 - 1));
            return true;
        }
        if (!interfaceC20437j.mo59579d() || iIntValue3 <= 0) {
            f27505u.m238308b("%s is not allowed to cache. Cache exhausted the limit (availableTracesForCaching: %d, availableNetworkRequestsForCaching: %d, availableGaugesForCaching: %d).", m23971n(interfaceC20437j), num, num2, num3);
            return false;
        }
        this.f27507d.put("KEY_AVAILABLE_GAUGES_FOR_CACHING", Integer.valueOf(iIntValue3 - 1));
        return true;
    }

    /* renamed from: t */
    public final boolean m23984t(C20436i c20436i) {
        if (!this.f27517n.m206476K()) {
            f27505u.m238312g("Performance collection is not enabled, dropping %s", m23971n(c20436i));
            return false;
        }
        if (!c20436i.m59583l().m59427q()) {
            f27505u.m238316k("App Instance ID is null or empty, dropping %s", m23971n(c20436i));
            return false;
        }
        if (!AbstractC80125e.m253136b(c20436i, this.f27516m)) {
            f27505u.m238316k("Unable to process the PerfMetric (%s) due to missing or invalid values. See earlier log statements for additional information on the specific missing/invalid values.", m23971n(c20436i));
            return false;
        }
        if (!this.f27518o.m23952h(c20436i)) {
            m23981q(c20436i);
            f27505u.m238312g("Event dropped due to device sampling - %s", m23971n(c20436i));
            return false;
        }
        if (!this.f27518o.m23951g(c20436i)) {
            return true;
        }
        m23981q(c20436i);
        f27505u.m238312g("Rate limited (per device) - %s", m23971n(c20436i));
        return false;
    }

    /* renamed from: u */
    public boolean m23985u() {
        return this.f27509f.get();
    }

    /* renamed from: v */
    public void m23986v(final C20434g c20434g, final EnumC20431d enumC20431d) {
        this.f27515l.execute(new Runnable() { // from class: ap3.f
            @Override // java.lang.Runnable
            public final void run() {
                C5067k.m23967f(this.f27493d, c20434g, enumC20431d);
            }
        });
    }

    /* renamed from: w */
    public void m23987w(final C20435h c20435h, final EnumC20431d enumC20431d) {
        this.f27515l.execute(new Runnable() { // from class: ap3.h
            @Override // java.lang.Runnable
            public final void run() {
                C5067k.m23965d(this.f27499d, c20435h, enumC20431d);
            }
        });
    }

    /* renamed from: x */
    public void m23988x(final C20440m c20440m, final EnumC20431d enumC20431d) {
        this.f27515l.execute(new Runnable() { // from class: ap3.g
            @Override // java.lang.Runnable
            public final void run() {
                C5067k.m23964c(this.f27496d, c20440m, enumC20431d);
            }
        });
    }

    /* renamed from: y */
    public final C20436i m23989y(C20436i.b bVar, EnumC20431d enumC20431d) {
        m23975B();
        C20430c.b bVarM59439l = this.f27520q.m59439l(enumC20431d);
        if (bVar.mo59581f() || bVar.mo59580e()) {
            bVarM59439l = bVarM59439l.mo280082clone().m59436i(m23980j());
        }
        return bVar.m59589h(bVarM59439l).build();
    }

    /* renamed from: z */
    public final void m23990z() {
        Context contextM53256k = this.f27510g.m53256k();
        this.f27516m = contextM53256k;
        this.f27521r = contextM53256k.getPackageName();
        this.f27517n = C65782a.m206465g();
        this.f27518o = new C5060d(this.f27516m, new C6846i(100L, 1L, TimeUnit.MINUTES), 500L);
        this.f27519p = C62835a.m195689b();
        this.f27514k = new C5058b(this.f27513j, this.f27517n.m206482a());
        m23978h();
    }
}
