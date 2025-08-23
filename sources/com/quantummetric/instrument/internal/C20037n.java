package com.quantummetric.instrument.internal;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import com.quantummetric.instrument.QuantumMetric;
import com.quantummetric.instrument.SessionCookieOnChangeListener;
import com.quantummetric.instrument.internal.C20033l;
import io.flutter.embedding.android.FlutterView;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodChannel;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* renamed from: com.quantummetric.instrument.internal.n */
/* loaded from: classes11.dex */
public final class C20037n {

    /* renamed from: a */
    public static String f67950a = "";

    /* renamed from: b */
    public static boolean f67951b = false;

    /* renamed from: c */
    private final WeakHashMap<FlutterView, a> f67952c = new WeakHashMap<>();

    /* renamed from: d */
    private final HashMap<Integer, Integer> f67953d = new HashMap<>();

    /* renamed from: e */
    private final C19985cy f67954e;

    /* renamed from: f */
    private final C19931b f67955f;

    /* renamed from: g */
    private AnonymousClass2 f67956g;

    /* renamed from: com.quantummetric.instrument.internal.n$a */
    public static class a {

        /* renamed from: a */
        boolean f67959a;

        /* renamed from: b */
        private final WeakReference<FlutterPlugin> f67960b;

        /* renamed from: c */
        private boolean f67961c;

        /* renamed from: d */
        private Method f67962d;

        /* renamed from: e */
        private Method f67963e;

        /* renamed from: f */
        private boolean f67964f;

        /* renamed from: g */
        private final C19985cy f67965g;

        public a(C19985cy c19985cy, @NonNull FlutterPlugin flutterPlugin) {
            this.f67960b = new WeakReference<>(flutterPlugin);
            this.f67965g = c19985cy;
            try {
                Class<?> cls = flutterPlugin.getClass();
                this.f67962d = cls.getDeclaredMethod("triggerDartFunction", String.class, Object.class, MethodChannel.Result.class);
                this.f67963e = cls.getDeclaredMethod("isInitialized", null);
            } catch (Throwable unused) {
            }
        }

        /* renamed from: a */
        public static /* synthetic */ void m57380a(a aVar, String str, String str2) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            arrayList.add(str2);
            aVar.m57381a("provideSessionCookies", arrayList, (AnonymousClass1) null);
        }

        /* renamed from: d */
        public static /* synthetic */ boolean m57385d(a aVar) {
            aVar.f67961c = false;
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v7, types: [com.quantummetric.instrument.internal.n$a$1] */
        /* renamed from: a */
        public final void m57386a(final FlutterView flutterView) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            boolean z14 = false;
            this.f67964f = false;
            FlutterPlugin flutterPlugin = this.f67960b.get();
            if (flutterPlugin != null && !this.f67959a) {
                Object objInvoke = this.f67963e.invoke(flutterPlugin, null);
                if ((objInvoke instanceof Boolean) && ((Boolean) objInvoke).booleanValue()) {
                    z14 = true;
                }
                this.f67959a = z14;
            }
            if (!this.f67959a || this.f67960b.get() == null || this.f67962d == null || this.f67963e == null) {
                return;
            }
            try {
                if (!this.f67961c) {
                    this.f67961c = true;
                    if (this.f67965g.m56817c()) {
                        m57381a("provideConfiguration", this.f67965g.m56820f().toString(), (AnonymousClass1) null);
                    }
                    JSONObject jSONObjectM56797b = C19984cx.m56770d().m56797b();
                    if (jSONObjectM56797b != null && jSONObjectM56797b.length() > 0) {
                        m57381a("provideImageCache", jSONObjectM56797b.toString(), (AnonymousClass1) null);
                    }
                    JSONObject jSONObjectM56799c = C19984cx.m56770d().m56799c();
                    if (jSONObjectM56799c != null && jSONObjectM56799c.length() > 0) {
                        m57381a("provideFontCache", jSONObjectM56799c.toString(), (AnonymousClass1) null);
                    }
                }
                m57381a("getHtmlForPage", (Object) null, (AnonymousClass1) new MethodChannel.Result() { // from class: com.quantummetric.instrument.internal.n.a.1
                    public final void success(Object obj) {
                        if (!(obj instanceof String) || ((String) obj).isEmpty()) {
                            return;
                        }
                        flutterView.getChildAt(0);
                    }

                    public final void notImplemented() {
                    }

                    public final void error(@NonNull String str, String str2, Object obj) {
                    }
                });
            } catch (Throwable unused) {
            }
        }

        /* renamed from: a */
        private void m57381a(String str, Object obj, AnonymousClass1 anonymousClass1) {
            try {
                this.f67962d.invoke(this.f67960b.get(), str, obj, anonymousClass1);
            } catch (Throwable unused) {
            }
        }

        /* renamed from: a */
        public static /* synthetic */ boolean m57382a(a aVar) {
            aVar.f67964f = true;
            return true;
        }
    }

    public C20037n(C19985cy c19985cy, C20033l c20033l, C19931b c19931b) {
        this.f67954e = c19985cy;
        this.f67955f = c19931b;
        c20033l.m57367a(new InterfaceC19990db<C20033l.a>() { // from class: com.quantummetric.instrument.internal.n.1
            @Override // com.quantummetric.instrument.internal.InterfaceC19990db
            /* renamed from: a */
            public final /* bridge */ /* synthetic */ void mo56149a(C20033l.a aVar) {
                C20033l.a aVar2 = aVar;
                if (aVar2 == C20033l.a.ON_VIEW_STATES_CREATED) {
                    C20037n.this.m57376a();
                } else if (aVar2 == C20033l.a.SDK_STOP) {
                    C20037n.m57374a(C20037n.this);
                }
            }
        });
    }

    /* renamed from: a */
    public static /* synthetic */ SessionCookieOnChangeListener m57374a(C20037n c20037n) {
        c20037n.f67956g = null;
        return null;
    }

    /* renamed from: b */
    private void m57375b() {
        Iterator<Map.Entry<FlutterView, a>> it = this.f67952c.entrySet().iterator();
        while (it.hasNext()) {
            a value = it.next().getValue();
            if (value != null) {
                a.m57385d(value);
            }
        }
        QuantumMetric.sendPage();
        if (C20020ed.m57220a(C19998dj.f67551a, C19998dj.f67552b)) {
            return;
        }
        m57379a(C19998dj.f67551a, C19998dj.f67552b);
    }

    /* renamed from: a */
    public final void m57376a() {
        try {
            for (Map.Entry<FlutterView, a> entry : this.f67952c.entrySet()) {
                a value = entry.getValue();
                if (value.f67964f) {
                    value.m57386a(entry.getKey());
                }
            }
        } catch (Throwable unused) {
        }
    }

    @SuppressLint({"VisibleForTests"})
    /* renamed from: a */
    public final void m57377a(FlutterView flutterView) {
        FlutterPlugin flutterPlugin;
        try {
            FlutterEngine attachedFlutterEngine = flutterView.getAttachedFlutterEngine();
            a aVar = this.f67952c.get(flutterView);
            if (attachedFlutterEngine != null && aVar == null && (flutterPlugin = attachedFlutterEngine.getPlugins().get(Class.forName("com.quantummetric.instrument.flutter.QuantumMetricPlugin"))) != null) {
                aVar = new a(this.f67954e, flutterPlugin);
                this.f67952c.put(flutterView, aVar);
            }
            if (aVar != null) {
                a.m57382a(aVar);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:210:0x03a5, code lost:
    
        r3.m57386a(r2.getKey());
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0052  */
    /* JADX WARN: Type inference failed for: r1v6, types: [com.quantummetric.instrument.SessionCookieOnChangeListener, com.quantummetric.instrument.internal.n$2] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m57378a(java.lang.Object r26, java.lang.Object r27, java.lang.Object r28, android.app.Activity r29) {
        /*
            Method dump skipped, instructions count: 961
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.quantummetric.instrument.internal.C20037n.m57378a(java.lang.Object, java.lang.Object, java.lang.Object, android.app.Activity):void");
    }

    /* renamed from: a */
    public final void m57379a(String str, String str2) {
        Iterator<a> it = this.f67952c.values().iterator();
        while (it.hasNext()) {
            a.m57380a(it.next(), str, str2);
        }
    }
}
