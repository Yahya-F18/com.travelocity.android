package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.C19305b;
import com.google.firebase.FirebaseApp;
import com.google.firebase.messaging.C19382s0;
import com.google.firebase.messaging.C19390w0;
import com.google.firebase.messaging.FirebaseMessaging;
import do3.C22837a;
import do3.InterfaceC22838b;
import do3.InterfaceC22840d;
import dp3.InterfaceC22896i;
import en3.InterfaceC25292a;
import eo3.InterfaceC25366j;
import fo3.InterfaceC27701a;
import go3.InterfaceC30523b;
import ho3.InterfaceC32558g;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import mk3.InterfaceC52417j;

/* loaded from: classes10.dex */
public class FirebaseMessaging {

    /* renamed from: n */
    public static C19390w0 f63874n;

    /* renamed from: p */
    public static ScheduledExecutorService f63876p;

    /* renamed from: a */
    public final FirebaseApp f63877a;

    /* renamed from: b */
    public final InterfaceC27701a f63878b;

    /* renamed from: c */
    public final Context f63879c;

    /* renamed from: d */
    public final C19351e0 f63880d;

    /* renamed from: e */
    public final C19382s0 f63881e;

    /* renamed from: f */
    public final C19336a f63882f;

    /* renamed from: g */
    public final Executor f63883g;

    /* renamed from: h */
    public final Executor f63884h;

    /* renamed from: i */
    public final Task<C19340a1> f63885i;

    /* renamed from: j */
    public final C19365j0 f63886j;

    /* renamed from: k */
    public boolean f63887k;

    /* renamed from: l */
    public final Application.ActivityLifecycleCallbacks f63888l;

    /* renamed from: m */
    public static final long f63873m = TimeUnit.HOURS.toSeconds(8);

    /* renamed from: o */
    public static InterfaceC30523b<InterfaceC52417j> f63875o = new InterfaceC30523b() { // from class: com.google.firebase.messaging.p
        @Override // go3.InterfaceC30523b
        public final Object get() {
            return FirebaseMessaging.m53360e();
        }
    };

    /* renamed from: com.google.firebase.messaging.FirebaseMessaging$a */
    public class C19336a {

        /* renamed from: a */
        public final InterfaceC22840d f63889a;

        /* renamed from: b */
        public boolean f63890b;

        /* renamed from: c */
        public InterfaceC22838b<C19305b> f63891c;

        /* renamed from: d */
        public Boolean f63892d;

        public C19336a(InterfaceC22840d interfaceC22840d) {
            this.f63889a = interfaceC22840d;
        }

        /* renamed from: a */
        public static /* synthetic */ void m53389a(C19336a c19336a, C22837a c22837a) {
            if (c19336a.m53391c()) {
                FirebaseMessaging.this.m53375E();
            }
        }

        /* renamed from: b */
        public synchronized void m53390b() {
            try {
                if (this.f63890b) {
                    return;
                }
                Boolean boolM53392d = m53392d();
                this.f63892d = boolM53392d;
                if (boolM53392d == null) {
                    InterfaceC22838b<C19305b> interfaceC22838b = new InterfaceC22838b() { // from class: com.google.firebase.messaging.b0
                        @Override // do3.InterfaceC22838b
                        /* renamed from: a */
                        public final void mo53435a(C22837a c22837a) {
                            FirebaseMessaging.C19336a.m53389a(this.f63944a, c22837a);
                        }
                    };
                    this.f63891c = interfaceC22838b;
                    this.f63889a.mo66905b(C19305b.class, interfaceC22838b);
                }
                this.f63890b = true;
            } catch (Throwable th4) {
                throw th4;
            }
        }

        /* renamed from: c */
        public synchronized boolean m53391c() {
            Boolean bool;
            try {
                m53390b();
                bool = this.f63892d;
            } catch (Throwable th4) {
                throw th4;
            }
            return bool != null ? bool.booleanValue() : FirebaseMessaging.this.f63877a.m53261u();
        }

        /* renamed from: d */
        public final Boolean m53392d() {
            ApplicationInfo applicationInfo;
            Bundle bundle;
            Context contextM53256k = FirebaseMessaging.this.f63877a.m53256k();
            SharedPreferences sharedPreferences = contextM53256k.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("auto_init")) {
                return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
            }
            try {
                PackageManager packageManager = contextM53256k.getPackageManager();
                if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(contextM53256k.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                    return null;
                }
                return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }
    }

    public FirebaseMessaging(FirebaseApp firebaseApp, InterfaceC27701a interfaceC27701a, InterfaceC30523b<InterfaceC22896i> interfaceC30523b, InterfaceC30523b<InterfaceC25366j> interfaceC30523b2, InterfaceC32558g interfaceC32558g, InterfaceC30523b<InterfaceC52417j> interfaceC30523b3, InterfaceC22840d interfaceC22840d) {
        this(firebaseApp, interfaceC27701a, interfaceC30523b, interfaceC30523b2, interfaceC32558g, interfaceC30523b3, interfaceC22840d, new C19365j0(firebaseApp.m53256k()));
    }

    /* renamed from: a */
    public static /* synthetic */ Task m53356a(FirebaseMessaging firebaseMessaging, String str, C19390w0.a aVar, String str2) {
        m53369r(firebaseMessaging.f63879c).m53624g(firebaseMessaging.m53382s(), str, str2, firebaseMessaging.f63886j.m53533a());
        if (aVar == null || !str2.equals(aVar.f64039a)) {
            firebaseMessaging.m53387y(str2);
        }
        return Tasks.forResult(str2);
    }

    /* renamed from: b */
    public static /* synthetic */ void m53357b(FirebaseMessaging firebaseMessaging) {
        if (firebaseMessaging.m53388z()) {
            firebaseMessaging.m53375E();
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m53358c(FirebaseMessaging firebaseMessaging, TaskCompletionSource taskCompletionSource) {
        firebaseMessaging.getClass();
        try {
            taskCompletionSource.setResult(firebaseMessaging.m53378m());
        } catch (Exception e14) {
            taskCompletionSource.setException(e14);
        }
    }

    /* renamed from: d */
    public static /* synthetic */ void m53359d(FirebaseMessaging firebaseMessaging, TaskCompletionSource taskCompletionSource) {
        firebaseMessaging.getClass();
        try {
            firebaseMessaging.f63878b.m82548a(C19365j0.m53532c(firebaseMessaging.f63877a), "FCM");
            taskCompletionSource.setResult(null);
        } catch (Exception e14) {
            taskCompletionSource.setException(e14);
        }
    }

    /* renamed from: e */
    public static /* synthetic */ InterfaceC52417j m53360e() {
        return null;
    }

    /* renamed from: g */
    public static /* synthetic */ void m53362g(FirebaseMessaging firebaseMessaging, CloudMessage cloudMessage) {
        firebaseMessaging.getClass();
        if (cloudMessage != null) {
            C19363i0.m53530y(cloudMessage.getIntent());
            firebaseMessaging.m53385w();
        }
    }

    @NonNull
    @Keep
    public static synchronized FirebaseMessaging getInstance(@NonNull FirebaseApp firebaseApp) {
        FirebaseMessaging firebaseMessaging;
        firebaseMessaging = (FirebaseMessaging) firebaseApp.m53255j(FirebaseMessaging.class);
        Preconditions.checkNotNull(firebaseMessaging, "Firebase Messaging component is not present");
        return firebaseMessaging;
    }

    /* renamed from: i */
    public static /* synthetic */ void m53364i(FirebaseMessaging firebaseMessaging, C19340a1 c19340a1) {
        if (firebaseMessaging.m53388z()) {
            c19340a1.m53427n();
        }
    }

    /* renamed from: j */
    public static /* synthetic */ void m53365j(FirebaseMessaging firebaseMessaging, TaskCompletionSource taskCompletionSource) {
        firebaseMessaging.getClass();
        try {
            Tasks.await(firebaseMessaging.f63880d.m53469c());
            m53369r(firebaseMessaging.f63879c).m53621d(firebaseMessaging.m53382s(), C19365j0.m53532c(firebaseMessaging.f63877a));
            taskCompletionSource.setResult(null);
        } catch (Exception e14) {
            taskCompletionSource.setException(e14);
        }
    }

    @NonNull
    /* renamed from: q */
    public static synchronized FirebaseMessaging m53368q() {
        return getInstance(FirebaseApp.m53247m());
    }

    @NonNull
    /* renamed from: r */
    public static synchronized C19390w0 m53369r(Context context) {
        try {
            if (f63874n == null) {
                f63874n = new C19390w0(context);
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return f63874n;
    }

    /* renamed from: v */
    public static InterfaceC52417j m53370v() {
        return f63875o.get();
    }

    /* renamed from: A */
    public boolean m53371A() {
        return this.f63886j.m53538g();
    }

    /* renamed from: B */
    public synchronized void m53372B(boolean z14) {
        this.f63887k = z14;
    }

    /* renamed from: C */
    public final boolean m53373C() {
        C19373n0.m53585c(this.f63879c);
        if (!C19373n0.m53586d(this.f63879c)) {
            return false;
        }
        if (this.f63877a.m53255j(InterfaceC25292a.class) != null) {
            return true;
        }
        return C19363i0.m53506a() && f63875o != null;
    }

    /* renamed from: D */
    public final synchronized void m53374D() {
        if (!this.f63887k) {
            m53376F(0L);
        }
    }

    /* renamed from: E */
    public final void m53375E() {
        InterfaceC27701a interfaceC27701a = this.f63878b;
        if (interfaceC27701a != null) {
            interfaceC27701a.getToken();
        } else if (m53377G(m53384u())) {
            m53374D();
        }
    }

    /* renamed from: F */
    public synchronized void m53376F(long j14) {
        m53380o(new SyncTask(this, Math.min(Math.max(30L, 2 * j14), f63873m)), j14);
        this.f63887k = true;
    }

    /* renamed from: G */
    public boolean m53377G(C19390w0.a aVar) {
        return aVar == null || aVar.m53627b(this.f63886j.m53533a());
    }

    /* renamed from: m */
    public String m53378m() throws IOException {
        InterfaceC27701a interfaceC27701a = this.f63878b;
        if (interfaceC27701a != null) {
            try {
                return (String) Tasks.await(interfaceC27701a.m82550c());
            } catch (InterruptedException | ExecutionException e14) {
                throw new IOException(e14);
            }
        }
        final C19390w0.a aVarM53384u = m53384u();
        if (!m53377G(aVarM53384u)) {
            return aVarM53384u.f64039a;
        }
        final String strM53532c = C19365j0.m53532c(this.f63877a);
        try {
            return (String) Tasks.await(this.f63881e.m53601b(strM53532c, new C19382s0.a() { // from class: com.google.firebase.messaging.a0
                @Override // com.google.firebase.messaging.C19382s0.a
                public final Task start() {
                    FirebaseMessaging firebaseMessaging = this.f63930a;
                    return firebaseMessaging.f63880d.m53473g().onSuccessTask(firebaseMessaging.f63884h, new SuccessContinuation() { // from class: com.google.firebase.messaging.q
                        @Override // com.google.android.gms.tasks.SuccessContinuation
                        public final Task then(Object obj) {
                            return FirebaseMessaging.m53356a(firebaseMessaging, str, aVar, (String) obj);
                        }
                    });
                }
            }));
        } catch (InterruptedException | ExecutionException e15) {
            throw new IOException(e15);
        }
    }

    @NonNull
    /* renamed from: n */
    public Task<Void> m53379n() {
        if (this.f63878b != null) {
            final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            this.f63883g.execute(new Runnable() { // from class: com.google.firebase.messaging.t
                @Override // java.lang.Runnable
                public final void run() {
                    FirebaseMessaging.m53359d(this.f64019d, taskCompletionSource);
                }
            });
            return taskCompletionSource.getTask();
        }
        if (m53384u() == null) {
            return Tasks.forResult(null);
        }
        final TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
        C19372n.m53580e().execute(new Runnable() { // from class: com.google.firebase.messaging.u
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.m53365j(this.f64026d, taskCompletionSource2);
            }
        });
        return taskCompletionSource2.getTask();
    }

    @SuppressLint({"ThreadPoolCreation"})
    /* renamed from: o */
    public void m53380o(Runnable runnable, long j14) {
        synchronized (FirebaseMessaging.class) {
            try {
                if (f63876p == null) {
                    f63876p = new ScheduledThreadPoolExecutor(1, new NamedThreadFactory("TAG"));
                }
                f63876p.schedule(runnable, j14, TimeUnit.SECONDS);
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: p */
    public Context m53381p() {
        return this.f63879c;
    }

    /* renamed from: s */
    public final String m53382s() {
        return "[DEFAULT]".equals(this.f63877a.m53257n()) ? "" : this.f63877a.m53259p();
    }

    @NonNull
    /* renamed from: t */
    public Task<String> m53383t() {
        InterfaceC27701a interfaceC27701a = this.f63878b;
        if (interfaceC27701a != null) {
            return interfaceC27701a.m82550c();
        }
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f63883g.execute(new Runnable() { // from class: com.google.firebase.messaging.s
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.m53358c(this.f64015d, taskCompletionSource);
            }
        });
        return taskCompletionSource.getTask();
    }

    /* renamed from: u */
    public C19390w0.a m53384u() {
        return m53369r(this.f63879c).m53622e(m53382s(), C19365j0.m53532c(this.f63877a));
    }

    /* renamed from: w */
    public final void m53385w() {
        this.f63880d.m53472f().addOnSuccessListener(this.f63883g, new OnSuccessListener() { // from class: com.google.firebase.messaging.z
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                FirebaseMessaging.m53362g(this.f64052a, (CloudMessage) obj);
            }
        });
    }

    /* renamed from: x */
    public final void m53386x() {
        C19373n0.m53585c(this.f63879c);
        C19377p0.m53595f(this.f63879c, this.f63880d, m53373C());
        if (m53373C()) {
            m53385w();
        }
    }

    /* renamed from: y */
    public final void m53387y(String str) {
        if ("[DEFAULT]".equals(this.f63877a.m53257n())) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Invoking onNewToken for app: " + this.f63877a.m53257n());
            }
            Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
            intent.putExtra("token", str);
            new C19370m(this.f63879c).m53574g(intent);
        }
    }

    /* renamed from: z */
    public boolean m53388z() {
        return this.f63882f.m53391c();
    }

    public FirebaseMessaging(FirebaseApp firebaseApp, InterfaceC27701a interfaceC27701a, InterfaceC30523b<InterfaceC22896i> interfaceC30523b, InterfaceC30523b<InterfaceC25366j> interfaceC30523b2, InterfaceC32558g interfaceC32558g, InterfaceC30523b<InterfaceC52417j> interfaceC30523b3, InterfaceC22840d interfaceC22840d, C19365j0 c19365j0) {
        this(firebaseApp, interfaceC27701a, interfaceC30523b3, interfaceC22840d, c19365j0, new C19351e0(firebaseApp, c19365j0, interfaceC30523b, interfaceC30523b2, interfaceC32558g), C19372n.m53581f(), C19372n.m53578c(), C19372n.m53577b());
    }

    public FirebaseMessaging(FirebaseApp firebaseApp, InterfaceC27701a interfaceC27701a, InterfaceC30523b<InterfaceC52417j> interfaceC30523b, InterfaceC22840d interfaceC22840d, C19365j0 c19365j0, C19351e0 c19351e0, Executor executor, Executor executor2, Executor executor3) {
        this.f63887k = false;
        f63875o = interfaceC30523b;
        this.f63877a = firebaseApp;
        this.f63878b = interfaceC27701a;
        this.f63882f = new C19336a(interfaceC22840d);
        Context contextM53256k = firebaseApp.m53256k();
        this.f63879c = contextM53256k;
        C19374o c19374o = new C19374o();
        this.f63888l = c19374o;
        this.f63886j = c19365j0;
        this.f63880d = c19351e0;
        this.f63881e = new C19382s0(executor);
        this.f63883g = executor2;
        this.f63884h = executor3;
        Context contextM53256k2 = firebaseApp.m53256k();
        if (contextM53256k2 instanceof Application) {
            ((Application) contextM53256k2).registerActivityLifecycleCallbacks(c19374o);
        } else {
            Log.w("FirebaseMessaging", "Context " + contextM53256k2 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (interfaceC27701a != null) {
            interfaceC27701a.m82549b(new InterfaceC27701a.a() { // from class: com.google.firebase.messaging.v
            });
        }
        executor2.execute(new Runnable() { // from class: com.google.firebase.messaging.w
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.m53357b(this.f64036d);
            }
        });
        Task<C19340a1> taskM53416e = C19340a1.m53416e(this, c19365j0, c19351e0, contextM53256k, C19372n.m53582g());
        this.f63885i = taskM53416e;
        taskM53416e.addOnSuccessListener(executor2, new OnSuccessListener() { // from class: com.google.firebase.messaging.x
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                FirebaseMessaging.m53364i(this.f64042a, (C19340a1) obj);
            }
        });
        executor2.execute(new Runnable() { // from class: com.google.firebase.messaging.y
            @Override // java.lang.Runnable
            public final void run() {
                this.f64047d.m53386x();
            }
        });
    }
}
