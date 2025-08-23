package ep3;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import bn3.C6755b;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.internal.BackgroundDetector;
import com.google.android.gms.common.util.BiConsumer;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.remoteconfig.internal.C19410b;
import com.google.firebase.remoteconfig.internal.C19411c;
import com.google.firebase.remoteconfig.internal.C19413e;
import com.google.firebase.remoteconfig.internal.ConfigFetchHttpClient;
import en3.InterfaceC25292a;
import fp3.C27816e;
import fp3.C27823l;
import fp3.C27824m;
import fp3.C27827p;
import fp3.C27829r;
import gn3.InterfaceC30412b;
import go3.InterfaceC30523b;
import gp3.C30548a;
import gp3.C30552e;
import ho3.InterfaceC32558g;
import hp3.InterfaceC32710a;
import ip3.InterfaceC35307f;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C76896e1;

/* compiled from: RemoteConfigComponent.java */
@KeepForSdk
/* renamed from: ep3.o */
/* loaded from: classes10.dex */
public class C25413o implements InterfaceC32710a {

    /* renamed from: j */
    public static final Clock f91599j = DefaultClock.getInstance();

    /* renamed from: k */
    public static final Random f91600k = new Random();

    /* renamed from: l */
    public static final Map<String, C25406h> f91601l = new HashMap();

    /* renamed from: a */
    public final Map<String, C25406h> f91602a;

    /* renamed from: b */
    public final Context f91603b;

    /* renamed from: c */
    public final ScheduledExecutorService f91604c;

    /* renamed from: d */
    public final FirebaseApp f91605d;

    /* renamed from: e */
    public final InterfaceC32558g f91606e;

    /* renamed from: f */
    public final C6755b f91607f;

    /* renamed from: g */
    public final InterfaceC30523b<InterfaceC25292a> f91608g;

    /* renamed from: h */
    public final String f91609h;

    /* renamed from: i */
    public Map<String, String> f91610i;

    /* compiled from: RemoteConfigComponent.java */
    /* renamed from: ep3.o$a */
    public static class a implements BackgroundDetector.BackgroundStateChangeListener {

        /* renamed from: a */
        public static final AtomicReference<a> f91611a = new AtomicReference<>();

        /* renamed from: b */
        public static void m75371b(Context context) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference<a> atomicReference = f91611a;
            if (atomicReference.get() == null) {
                a aVar = new a();
                if (C76896e1.m240924a(atomicReference, null, aVar)) {
                    BackgroundDetector.initialize(application);
                    BackgroundDetector.getInstance().addListener(aVar);
                }
            }
        }

        @Override // com.google.android.gms.common.api.internal.BackgroundDetector.BackgroundStateChangeListener
        public void onBackgroundStateChanged(boolean z14) {
            C25413o.m75359q(z14);
        }
    }

    public C25413o(Context context, @InterfaceC30412b ScheduledExecutorService scheduledExecutorService, FirebaseApp firebaseApp, InterfaceC32558g interfaceC32558g, C6755b c6755b, InterfaceC30523b<InterfaceC25292a> interfaceC30523b) {
        this(context, scheduledExecutorService, firebaseApp, interfaceC32558g, c6755b, interfaceC30523b, true);
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC25292a m75353b() {
        return null;
    }

    /* renamed from: k */
    public static C27829r m75355k(FirebaseApp firebaseApp, String str, InterfaceC30523b<InterfaceC25292a> interfaceC30523b) {
        if (m75358p(firebaseApp) && str.equals("firebase")) {
            return new C27829r(interfaceC30523b);
        }
        return null;
    }

    /* renamed from: n */
    public static C19413e m75356n(Context context, String str, String str2) {
        return new C19413e(context.getSharedPreferences(String.format("%s_%s_%s_%s", "frc", str, str2, "settings"), 0));
    }

    /* renamed from: o */
    public static boolean m75357o(FirebaseApp firebaseApp, String str) {
        return str.equals("firebase") && m75358p(firebaseApp);
    }

    /* renamed from: p */
    public static boolean m75358p(FirebaseApp firebaseApp) {
        return firebaseApp.m53257n().equals("[DEFAULT]");
    }

    /* renamed from: q */
    public static synchronized void m75359q(boolean z14) {
        Iterator<C25406h> it = f91601l.values().iterator();
        while (it.hasNext()) {
            it.next().m75340m(z14);
        }
    }

    @Override // hp3.InterfaceC32710a
    /* renamed from: a */
    public void mo75360a(@NonNull String str, @NonNull InterfaceC35307f interfaceC35307f) {
        m75362e(str).m75338j().m91186e(interfaceC35307f);
    }

    /* renamed from: d */
    public synchronized C25406h m75361d(FirebaseApp firebaseApp, String str, InterfaceC32558g interfaceC32558g, C6755b c6755b, Executor executor, C27816e c27816e, C27816e c27816e2, C27816e c27816e3, C19411c c19411c, C27823l c27823l, C19413e c19413e, C30552e c30552e) throws Throwable {
        C25413o c25413o;
        String str2;
        try {
            try {
                if (this.f91602a.containsKey(str)) {
                    c25413o = this;
                    str2 = str;
                } else {
                    c25413o = this;
                    str2 = str;
                    C25406h c25406h = new C25406h(this.f91603b, firebaseApp, interfaceC32558g, m75357o(firebaseApp, str) ? c6755b : null, executor, c27816e, c27816e2, c27816e3, c19411c, c27823l, c19413e, m75368l(firebaseApp, interfaceC32558g, c19411c, c27816e2, this.f91603b, str, c19413e), c30552e);
                    c25406h.m75341n();
                    c25413o.f91602a.put(str2, c25406h);
                    f91601l.put(str2, c25406h);
                }
                return c25413o.f91602a.get(str2);
            } catch (Throwable th4) {
                th = th4;
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            throw th;
        }
    }

    @KeepForSdk
    /* renamed from: e */
    public synchronized C25406h m75362e(String str) throws Throwable {
        Throwable th4;
        C25413o c25413o;
        C27816e c27816eM75363f;
        C27816e c27816eM75363f2;
        C27816e c27816eM75363f3;
        C19413e c19413eM75356n;
        C27823l c27823lM75367j;
        try {
            try {
                c27816eM75363f = m75363f(str, "fetch");
                c27816eM75363f2 = m75363f(str, "activate");
                c27816eM75363f3 = m75363f(str, "defaults");
                c19413eM75356n = m75356n(this.f91603b, this.f91609h, str);
                c27823lM75367j = m75367j(c27816eM75363f2, c27816eM75363f3);
                final C27829r c27829rM75355k = m75355k(this.f91605d, str, this.f91608g);
                if (c27829rM75355k != null) {
                    try {
                        c27823lM75367j.m82928b(new BiConsumer() { // from class: ep3.l
                            @Override // com.google.android.gms.common.util.BiConsumer
                            public final void accept(Object obj, Object obj2) {
                                c27829rM75355k.m82941a((String) obj, (C19410b) obj2);
                            }
                        });
                    } catch (Throwable th5) {
                        th4 = th5;
                        c25413o = this;
                        throw th4;
                    }
                }
            } catch (Throwable th6) {
                th = th6;
                c25413o = this;
                th4 = th;
                throw th4;
            }
        } catch (Throwable th7) {
            th = th7;
        }
        return m75361d(this.f91605d, str, this.f91606e, this.f91607f, this.f91604c, c27816eM75363f, c27816eM75363f2, c27816eM75363f3, m75365h(str, c27816eM75363f, c19413eM75356n), c27823lM75367j, c19413eM75356n, m75369m(c27816eM75363f2, c27816eM75363f3));
    }

    /* renamed from: f */
    public final C27816e m75363f(String str, String str2) {
        return C27816e.m82914h(this.f91604c, C27827p.m82934c(this.f91603b, String.format("%s_%s_%s_%s.json", "frc", this.f91609h, str, str2)));
    }

    /* renamed from: g */
    public C25406h m75364g() {
        return m75362e("firebase");
    }

    /* renamed from: h */
    public synchronized C19411c m75365h(String str, C27816e c27816e, C19413e c19413e) {
        try {
        } catch (Throwable th4) {
            throw th4;
        }
        return new C19411c(this.f91606e, m75358p(this.f91605d) ? this.f91608g : new InterfaceC30523b() { // from class: ep3.n
            @Override // go3.InterfaceC30523b
            public final Object get() {
                return C25413o.m75353b();
            }
        }, this.f91604c, f91599j, f91600k, c27816e, m75366i(this.f91605d.m53258o().m53350b(), str, c19413e), c19413e, this.f91610i);
    }

    /* renamed from: i */
    public ConfigFetchHttpClient m75366i(String str, String str2, C19413e c19413e) {
        return new ConfigFetchHttpClient(this.f91603b, this.f91605d.m53258o().m53351c(), str, str2, c19413e.m53833c(), c19413e.m53833c());
    }

    /* renamed from: j */
    public final C27823l m75367j(C27816e c27816e, C27816e c27816e2) {
        return new C27823l(this.f91604c, c27816e, c27816e2);
    }

    /* renamed from: l */
    public synchronized C27824m m75368l(FirebaseApp firebaseApp, InterfaceC32558g interfaceC32558g, C19411c c19411c, C27816e c27816e, Context context, String str, C19413e c19413e) {
        return new C27824m(firebaseApp, interfaceC32558g, c19411c, c27816e, context, str, c19413e, this.f91604c);
    }

    /* renamed from: m */
    public final C30552e m75369m(C27816e c27816e, C27816e c27816e2) {
        return new C30552e(c27816e, C30548a.m91178a(c27816e, c27816e2), this.f91604c);
    }

    public C25413o(Context context, ScheduledExecutorService scheduledExecutorService, FirebaseApp firebaseApp, InterfaceC32558g interfaceC32558g, C6755b c6755b, InterfaceC30523b<InterfaceC25292a> interfaceC30523b, boolean z14) {
        this.f91602a = new HashMap();
        this.f91610i = new HashMap();
        this.f91603b = context;
        this.f91604c = scheduledExecutorService;
        this.f91605d = firebaseApp;
        this.f91606e = interfaceC32558g;
        this.f91607f = c6755b;
        this.f91608g = interfaceC30523b;
        this.f91609h = firebaseApp.m53258o().m53351c();
        a.m75371b(context);
        if (z14) {
            Tasks.call(scheduledExecutorService, new Callable() { // from class: ep3.m
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f91598d.m75364g();
                }
            });
        }
    }
}
