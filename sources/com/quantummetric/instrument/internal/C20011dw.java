package com.quantummetric.instrument.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import com.expedia.android.foundation.remotelogger.model.ConfigurationKt;
import com.expedia.bookings.utils.Constants;
import com.expedia.flights.shared.FlightsConstants;
import com.quantummetric.instrument.EventType;
import com.quantummetric.instrument.QMMaskingMap;
import com.quantummetric.instrument.QuantumMetric;
import com.quantummetric.instrument.SessionCookieOnChangeListener;
import com.quantummetric.instrument.internal.C19931b;
import com.quantummetric.instrument.internal.C20033l;
import com.quantummetric.instrument.internal.RunnableC19976cp;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.quantummetric.instrument.internal.dw */
/* loaded from: classes11.dex */
public final class C20011dw {

    /* renamed from: a */
    public final C20031k f67712a;

    /* renamed from: b */
    private final WeakReference<Application> f67713b;

    /* renamed from: c */
    private final String f67714c;

    /* renamed from: d */
    private final String f67715d;

    /* renamed from: e */
    private final String f67716e;

    /* renamed from: f */
    private final boolean f67717f;

    /* renamed from: g */
    private final boolean f67718g;

    /* renamed from: h */
    private final C19998dj f67719h;

    /* renamed from: i */
    private final C20004dp f67720i;

    /* renamed from: j */
    private final C20047w f67721j;

    /* renamed from: k */
    private final C20025h f67722k;

    /* renamed from: l */
    private final C20008dt f67723l;

    /* renamed from: m */
    private final C19931b f67724m;

    /* renamed from: n */
    private ComponentCallbacks2C20048x f67725n;

    /* renamed from: o */
    private boolean f67726o;

    /* renamed from: p */
    private volatile boolean f67727p = false;

    /* renamed from: com.quantummetric.instrument.internal.dw$1, reason: invalid class name */
    public class AnonymousClass1 implements InterfaceC19993de {

        /* renamed from: a */
        final /* synthetic */ QuantumMetric.Builder f67728a;

        /* renamed from: b */
        final /* synthetic */ C20025h f67729b;

        public AnonymousClass1(QuantumMetric.Builder builder, C20025h c20025h) {
            this.f67728a = builder;
            this.f67729b = c20025h;
        }

        @Override // com.quantummetric.instrument.internal.InterfaceC19993de
        /* renamed from: a */
        public final void mo56883a() {
            int iM56661g;
            if (C20011dw.this.m57155k() != null) {
                C20029j.m57325a();
                final C19985cy c19985cyM56806a = C19985cy.m56806a();
                if (c19985cyM56806a.m56817c()) {
                    C19973cm c19973cmM56820f = c19985cyM56806a.m56820f();
                    iM56661g = c19973cmM56820f.m56661g();
                    C19971ck.m56641a(C20011dw.this.f67714c, C20011dw.this.f67715d);
                    if (c19973cmM56820f.optJSONObject("cookies") != null) {
                        C20044t.m57440b(c19973cmM56820f.optJSONObject("cookies"));
                    }
                } else {
                    iM56661g = 0;
                }
                C19911ag.m56198b(new Runnable() { // from class: com.quantummetric.instrument.internal.dw.1.1
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r2v0, types: [com.quantummetric.instrument.internal.dw$1$1$1] */
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (!C20011dw.this.f67718g) {
                            c19985cyM56806a.m56828n().m57372b();
                        }
                        C20011dw.this.f67724m.m56447a(AnonymousClass1.this.f67728a.activity, (C19931b.a) new C19931b.a() { // from class: com.quantummetric.instrument.internal.dw.1.1.1
                            @Override // com.quantummetric.instrument.internal.C19931b.a
                            /* renamed from: a */
                            public final void mo56471a() {
                                C20011dw.this.f67719h.m56990d();
                            }

                            @Override // com.quantummetric.instrument.internal.C19931b.a
                            /* renamed from: b */
                            public final void mo56472b() {
                                C20011dw.this.f67719h.m56991e();
                            }
                        });
                        AnonymousClass1.this.f67729b.m57311a();
                        c19985cyM56806a.m56832r().m57368a(C20033l.a.SDK_START);
                    }
                }, iM56661g);
            }
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.dw$a */
    public static class a {
        protected WeakReference<Activity> activity;
        protected WeakReference<Application> application;
        protected String browserName;
        protected String customConfigURL;
        protected boolean disableCrashReporting;
        protected boolean enablePinning;
        protected String encryptionKey;
        protected String instrumentationURL;
        protected Set<String> keys;
        protected String subscriptionName;
        protected boolean testMode;
        protected String uid;
    }

    public C20011dw(QuantumMetric.Builder builder, C20004dp c20004dp, C20047w c20047w, C20025h c20025h, C20031k c20031k, C20008dt c20008dt, C19931b c19931b) {
        WeakReference<Application> weakReference = builder.application;
        this.f67713b = weakReference;
        String str = builder.subscriptionName;
        this.f67714c = str;
        this.f67715d = builder.browserName;
        this.f67716e = builder.encryptionKey;
        boolean z14 = builder.testMode;
        this.f67717f = z14;
        this.f67720i = c20004dp;
        this.f67721j = c20047w;
        this.f67722k = c20025h;
        this.f67712a = c20031k;
        this.f67723l = c20008dt;
        this.f67724m = c19931b;
        C19994df.f67415w = z14;
        this.f67718g = builder.disableCrashReporting;
        C19994df.f67395c = builder.enablePinning;
        RunnableC19976cp.m56680a(builder.keys);
        C19994df.f67399g = builder.customConfigURL;
        C20044t.f68039a = builder.instrumentationURL;
        (weakReference != null ? weakReference.get() : null).registerActivityLifecycleCallbacks(c19931b);
        this.f67719h = new C19998dj(str, new AnonymousClass1(builder, c20025h));
    }

    /* renamed from: a */
    public final int m57131a() {
        C19931b c19931b = this.f67724m;
        if (c19931b != null) {
            return c19931b.m56453c();
        }
        return 0;
    }

    /* renamed from: b */
    public final String m57144b() {
        C19931b c19931b = this.f67724m;
        return c19931b != null ? c19931b.m56455d() : "";
    }

    /* renamed from: c */
    public final String m57147c() {
        C19931b c19931b = this.f67724m;
        return c19931b != null ? c19931b.m56457e() : "";
    }

    /* renamed from: f */
    public final String m57150f() {
        return this.f67716e;
    }

    /* renamed from: g */
    public final String m57151g() {
        return C19994df.m56885a(this.f67714c, this.f67717f);
    }

    /* renamed from: h */
    public final C20004dp m57152h() {
        return this.f67720i;
    }

    /* renamed from: i */
    public final C20047w m57153i() {
        return this.f67721j;
    }

    /* renamed from: j */
    public final void m57154j() {
        final String strM56885a = C19994df.m56885a(this.f67714c, this.f67717f);
        new RunnableC19976cp(strM56885a, new InterfaceC20018eb<RunnableC19976cp.a>() { // from class: com.quantummetric.instrument.internal.dw.2
            @Override // com.quantummetric.instrument.internal.InterfaceC20018eb
            /* renamed from: a */
            public final /* synthetic */ void mo56291a(RunnableC19976cp.a aVar) {
                RunnableC19976cp.a aVar2 = aVar;
                try {
                    if (C20011dw.this.f67727p) {
                        return;
                    }
                    if (!C20020ed.m57232b(aVar2.f67181b)) {
                        C20011dw.m57122a(C20011dw.this, aVar2.f67181b, false);
                        return;
                    }
                    File fileStreamPath = ((Application) C20011dw.this.f67713b.get()).getFileStreamPath(C19994df.m56890f(C20011dw.this.f67714c));
                    String strM57197a = C20020ed.m57197a(fileStreamPath);
                    if (!C20020ed.m57232b(strM57197a)) {
                        C20011dw.m57122a(C20011dw.this, strM57197a, true);
                        C19994df.f67412t = C19985cy.m56806a().m56809C().m56711a(fileStreamPath);
                    } else {
                        final C20011dw c20011dw = C20011dw.this;
                        final String str = strM56885a;
                        final Timer timer = new Timer();
                        timer.schedule(new TimerTask() { // from class: com.quantummetric.instrument.internal.dw.3

                            /* renamed from: a */
                            private int f67736a = 0;

                            @Override // java.util.TimerTask, java.lang.Runnable
                            public final void run() {
                                try {
                                    if (C19985cy.m56806a().m56817c()) {
                                        timer.cancel();
                                        return;
                                    }
                                    int i14 = this.f67736a;
                                    this.f67736a = i14 + 1;
                                    if (i14 < 3 && C20011dw.this.f67713b.get() != null) {
                                        final C20011dw c20011dw2 = C20011dw.this;
                                        new RunnableC19976cp(str, new InterfaceC20018eb<RunnableC19976cp.a>() { // from class: com.quantummetric.instrument.internal.dw.4
                                            @Override // com.quantummetric.instrument.internal.InterfaceC20018eb
                                            /* renamed from: a */
                                            public final /* synthetic */ void mo56291a(RunnableC19976cp.a aVar3) {
                                                RunnableC19976cp.a aVar4 = aVar3;
                                                try {
                                                    if (C20020ed.m57232b(aVar4.f67181b)) {
                                                        return;
                                                    }
                                                    C20011dw.m57122a(C20011dw.this, aVar4.f67181b, false);
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }).m56682a().m56687b();
                                        return;
                                    }
                                    timer.cancel();
                                    C20012dx.m57163a("Error downloading configuration. Stopping Quantum Metric SDK");
                                } catch (Throwable unused) {
                                }
                            }
                        }, ConfigurationKt.DEFAULT_LOG_DISPATCH_DELAY, ConfigurationKt.DEFAULT_LOG_DISPATCH_DELAY);
                    }
                } catch (Throwable unused) {
                    C20012dx.m57163a("Error downloading configuration. Stopping Quantum Metric SDK");
                }
            }
        }).m56682a().m56687b();
    }

    /* renamed from: k */
    public final Application m57155k() {
        WeakReference<Application> weakReference = this.f67713b;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* renamed from: l */
    public final String m57156l() {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        if (C20020ed.m57232b(C19998dj.f67551a)) {
            return "";
        }
        return Constants.HTTPS_PREFIX + this.f67714c + ".quantummetric.com/#/replay/cookie:" + C19998dj.f67551a + "?ts=" + (jCurrentTimeMillis - 43200) + FlightsConstants.MINUS_OPERATOR + (jCurrentTimeMillis + 43200);
    }

    /* renamed from: m */
    public final void m57157m() {
        this.f67727p = true;
        try {
            if (this.f67724m != null) {
                WeakReference<Application> weakReference = this.f67713b;
                Application application = weakReference != null ? weakReference.get() : null;
                if (application != null) {
                    application.unregisterActivityLifecycleCallbacks(this.f67724m);
                    ComponentCallbacks2C20048x componentCallbacks2C20048x = this.f67725n;
                    if (componentCallbacks2C20048x != null) {
                        application.unregisterComponentCallbacks(componentCallbacks2C20048x);
                    }
                }
                this.f67724m.m56463i();
                this.f67722k.m57313c();
            }
            final C19998dj c19998dj = this.f67719h;
            final boolean z14 = this.f67726o;
            C19911ag.m56199b(new Runnable() { // from class: com.quantummetric.instrument.internal.dj.5

                /* renamed from: a */
                private /* synthetic */ boolean f67586a;

                public AnonymousClass5(final boolean z142) {
                    z = z142;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    C19998dj.m56958a(C19998dj.this, z);
                }
            });
            if (!this.f67726o) {
                C20044t.m57427a();
            }
            if (C19984cx.m56776e()) {
                C19984cx.m56770d().m56802g();
                C19984cx.m56770d().m56791a();
                C19985cy c19985cyM56806a = C19985cy.m56806a();
                c19985cyM56806a.m56831q().m56925b();
                c19985cyM56806a.m56834t().m57057a();
                c19985cyM56806a.m56835u().m57264a();
                c19985cyM56806a.m56807A().m57490a();
                C19966cf.m56613a();
                C19989da.m56852a();
                WindowCallbackC19917am.m56301a();
                this.f67712a.m57365b();
                c19985cyM56806a.m56839y().m56559a();
            }
            C19985cy.m56806a().m56832r().m57368a(C20033l.a.SDK_STOP);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: n */
    public final void m57158n() {
        C19931b c19931b;
        boolean zM57168a = C20014dz.m57168a();
        boolean zM56816b = C19985cy.m56806a().m56816b();
        C20014dz.m57167a(false);
        if (zM57168a && zM56816b && (c19931b = this.f67724m) != null) {
            c19931b.m56456d((String) null);
            C19985cy.m56806a().m56836v().m57404b();
        }
    }

    /* renamed from: o */
    public final void m57159o() {
        this.f67726o = true;
        QuantumMetric.stop();
    }

    /* renamed from: a */
    public static Context m57120a(QuantumMetric.Builder builder) {
        return builder.application.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m57125c(boolean z14) {
        try {
            C20044t.m57427a();
            this.f67719h.m56981a();
            C19998dj.m56966b();
            if (z14) {
                C19998dj.m56969c();
            }
            WindowCallbackC19917am.m56301a();
            C19931b c19931b = this.f67724m;
            if (c19931b != null) {
                c19931b.m56456d((String) null);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: d */
    public final String m57148d() {
        return this.f67714c;
    }

    /* renamed from: e */
    public final boolean m57149e() {
        return this.f67717f;
    }

    /* renamed from: b */
    public final void m57145b(final boolean z14) {
        if (C19911ag.m56197a()) {
            C19911ag.m56199b(new Runnable() { // from class: com.quantummetric.instrument.internal.dw.5
                @Override // java.lang.Runnable
                public final void run() {
                    C20011dw.this.m57125c(z14);
                }
            });
        } else {
            m57125c(z14);
        }
    }

    /* renamed from: a */
    public final void m57132a(final int i14, final String str, final JSONObject jSONObject, C19991dc... c19991dcArr) {
        if (c19991dcArr == null) {
            c19991dcArr = new EventType[0];
        }
        final C19991dc[] c19991dcArr2 = c19991dcArr;
        if (C19911ag.m56197a()) {
            C19911ag.m56199b(new Runnable() { // from class: com.quantummetric.instrument.internal.dw.6
                @Override // java.lang.Runnable
                public final void run() {
                    C20011dw.this.f67719h.m56982a(i14, str, jSONObject, c19991dcArr2);
                }
            });
        } else {
            this.f67719h.m56982a(i14, str, jSONObject, c19991dcArr2);
        }
    }

    /* renamed from: b */
    public final boolean m57146b(SessionCookieOnChangeListener sessionCookieOnChangeListener) {
        return this.f67719h.m56989b(sessionCookieOnChangeListener);
    }

    /* renamed from: a */
    public final void m57133a(QMMaskingMap qMMaskingMap) {
        this.f67720i.m57046a(qMMaskingMap);
    }

    /* renamed from: a */
    public final void m57134a(SessionCookieOnChangeListener sessionCookieOnChangeListener) {
        this.f67719h.m56983a(sessionCookieOnChangeListener);
    }

    /* renamed from: a */
    public final void m57135a(C19985cy c19985cy) {
        WeakReference<Application> weakReference = this.f67713b;
        Application application = weakReference != null ? weakReference.get() : null;
        if (application != null) {
            ComponentCallbacks2C20048x componentCallbacks2C20048x = this.f67725n;
            if (componentCallbacks2C20048x != null) {
                application.unregisterComponentCallbacks(componentCallbacks2C20048x);
            }
            ComponentCallbacks2C20048x componentCallbacks2C20048x2 = new ComponentCallbacks2C20048x(c19985cy);
            this.f67725n = componentCallbacks2C20048x2;
            application.registerComponentCallbacks(componentCallbacks2C20048x2);
        }
    }

    /* renamed from: a */
    public final void m57136a(final C20006dr c20006dr) {
        if (C19911ag.m56197a()) {
            C19911ag.m56199b(new Runnable() { // from class: com.quantummetric.instrument.internal.dw.8
                @Override // java.lang.Runnable
                public final void run() {
                    C20011dw.this.f67719h.m56985a(c20006dr);
                }
            });
        } else {
            this.f67719h.m56985a(c20006dr);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m57122a(C20011dw c20011dw, String str, boolean z14) throws JSONException, IOException {
        C19985cy c19985cyM56806a = C19985cy.m56806a();
        c19985cyM56806a.m56815a(str);
        c20011dw.f67719h.m56984a(c19985cyM56806a.m56820f());
        if (z14 || !c19985cyM56806a.m56809C().m56714c()) {
            return;
        }
        C20020ed.m57244d(C19994df.m56890f(c20011dw.f67714c), str);
    }

    /* renamed from: a */
    public final void m57137a(String str) {
        C19931b c19931b;
        if (!C19985cy.m56806a().m56816b() || (c19931b = this.f67724m) == null) {
            return;
        }
        c19931b.m56454c(str);
    }

    /* renamed from: a */
    public final void m57138a(String str, C20006dr c20006dr) {
        this.f67719h.m56986a(str, c20006dr);
    }

    /* renamed from: a */
    public final void m57139a(final String str, final Object obj) {
        if (C19911ag.m56197a()) {
            C19911ag.m56199b(new Runnable() { // from class: com.quantummetric.instrument.internal.dw.7
                @Override // java.lang.Runnable
                public final void run() {
                    C20011dw.this.f67719h.m56987a(str, obj);
                }
            });
        } else {
            this.f67719h.m56987a(str, obj);
        }
    }

    /* renamed from: a */
    public final void m57140a(String str, String str2) {
        this.f67719h.m56982a(-44, str, null, new C19991dc[0]);
        this.f67719h.m56982a(-18, str2, null, new C19991dc[0]);
        this.f67719h.m56981a();
    }

    /* renamed from: a */
    public final void m57141a(String str, String str2, long j14, long j15, int i14, String str3, String str4, Map<String, ?> map, Map<String, ?> map2) {
        if (this.f67723l.m57102a(str, true)) {
            C20008dt.m57083a(C20008dt.m57080a(str, str2, j14, j15, i14, str3, str4, null, map, map2));
        }
    }

    /* renamed from: a */
    public final void m57142a(String str, String str2, String str3) {
        this.f67719h.m56988a(str, str2, str3);
    }

    /* renamed from: a */
    public final void m57143a(boolean z14) {
        String str = C19998dj.f67551a;
        String str2 = C19998dj.f67552b;
        Application application = this.f67713b.get();
        C20012dx.m57160a();
        if (z14) {
            C19998dj.f67551a = str;
        }
        C19998dj.f67552b = str2;
        QuantumMetric.Builder builderInitialize = QuantumMetric.initialize(this.f67714c, "id", application);
        if (this.f67717f) {
            builderInitialize.enableTestMode();
        }
        builderInitialize.start();
    }
}
