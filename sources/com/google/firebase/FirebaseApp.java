package com.google.firebase;

import android.annotation.TargetApi;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.collection.C1737a;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.flights.shared.FlightsConstants;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.internal.BackgroundDetector;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.util.ProcessUtils;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.provider.FirebaseInitProvider;
import do3.InterfaceC22839c;
import eo3.C25362f;
import go3.InterfaceC30523b;
import hn3.C32502c;
import hn3.C32505f;
import hn3.C32513n;
import hn3.C32519t;
import in3.EnumC35036a0;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C76896e1;
import mo3.C52682a;
import mp3.C52913b;
import mp3.C52914c;
import p308i3.C33559q;

/* loaded from: classes10.dex */
public class FirebaseApp {

    /* renamed from: k */
    public static final Object f63787k = new Object();

    /* renamed from: l */
    public static final Map<String, FirebaseApp> f63788l = new C1737a();

    /* renamed from: a */
    public final Context f63789a;

    /* renamed from: b */
    public final String f63790b;

    /* renamed from: c */
    public final C19332l f63791c;

    /* renamed from: d */
    public final C32513n f63792d;

    /* renamed from: g */
    public final C32519t<C52682a> f63795g;

    /* renamed from: h */
    public final InterfaceC30523b<C25362f> f63796h;

    /* renamed from: e */
    public final AtomicBoolean f63793e = new AtomicBoolean(false);

    /* renamed from: f */
    public final AtomicBoolean f63794f = new AtomicBoolean();

    /* renamed from: i */
    public final List<InterfaceC19288a> f63797i = new CopyOnWriteArrayList();

    /* renamed from: j */
    public final List<InterfaceC19315f> f63798j = new CopyOnWriteArrayList();

    @TargetApi(24)
    public static class UserUnlockReceiver extends BroadcastReceiver {
        private static AtomicReference<UserUnlockReceiver> INSTANCE = new AtomicReference<>();
        private final Context applicationContext;

        public UserUnlockReceiver(Context context) {
            this.applicationContext = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void ensureReceiverRegistered(Context context) {
            if (INSTANCE.get() == null) {
                UserUnlockReceiver userUnlockReceiver = new UserUnlockReceiver(context);
                if (C76896e1.m240924a(INSTANCE, null, userUnlockReceiver)) {
                    context.registerReceiver(userUnlockReceiver, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                }
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            synchronized (FirebaseApp.f63787k) {
                try {
                    Iterator<FirebaseApp> it = FirebaseApp.f63788l.values().iterator();
                    while (it.hasNext()) {
                        it.next().m53260q();
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            unregister();
        }

        public void unregister() {
            this.applicationContext.unregisterReceiver(this);
        }
    }

    @KeepForSdk
    /* renamed from: com.google.firebase.FirebaseApp$a */
    public interface InterfaceC19288a {
        @KeepForSdk
        void onBackgroundStateChanged(boolean z14);
    }

    @TargetApi(14)
    /* renamed from: com.google.firebase.FirebaseApp$b */
    public static class C19289b implements BackgroundDetector.BackgroundStateChangeListener {

        /* renamed from: a */
        public static AtomicReference<C19289b> f63799a = new AtomicReference<>();

        /* renamed from: b */
        public static void m53265b(Context context) {
            if (PlatformVersion.isAtLeastIceCreamSandwich() && (context.getApplicationContext() instanceof Application)) {
                Application application = (Application) context.getApplicationContext();
                if (f63799a.get() == null) {
                    C19289b c19289b = new C19289b();
                    if (C76896e1.m240924a(f63799a, null, c19289b)) {
                        BackgroundDetector.initialize(application);
                        BackgroundDetector.getInstance().addListener(c19289b);
                    }
                }
            }
        }

        @Override // com.google.android.gms.common.api.internal.BackgroundDetector.BackgroundStateChangeListener
        public void onBackgroundStateChanged(boolean z14) {
            synchronized (FirebaseApp.f63787k) {
                try {
                    Iterator it = new ArrayList(FirebaseApp.f63788l.values()).iterator();
                    while (it.hasNext()) {
                        FirebaseApp firebaseApp = (FirebaseApp) it.next();
                        if (firebaseApp.f63793e.get()) {
                            firebaseApp.m53263x(z14);
                        }
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    public FirebaseApp(final Context context, String str, C19332l c19332l) {
        this.f63789a = (Context) Preconditions.checkNotNull(context);
        this.f63790b = Preconditions.checkNotEmpty(str);
        this.f63791c = (C19332l) Preconditions.checkNotNull(c19332l);
        AbstractC19333m startupTime = FirebaseInitProvider.getStartupTime();
        C52914c.m166399b("Firebase");
        C52914c.m166399b("ComponentDiscovery");
        List<InterfaceC30523b<ComponentRegistrar>> listM96237b = C32505f.m96235c(context, ComponentDiscoveryService.class).m96237b();
        C52914c.m166398a();
        C52914c.m166399b("Runtime");
        C32513n.b bVarM96259f = C32513n.m96245m(EnumC35036a0.INSTANCE).m96257d(listM96237b).m96256c(new FirebaseCommonRegistrar()).m96256c(new ExecutorsRegistrar()).m96255b(C32502c.m96213q(context, Context.class, new Class[0])).m96255b(C32502c.m96213q(this, FirebaseApp.class, new Class[0])).m96255b(C32502c.m96213q(c19332l, C19332l.class, new Class[0])).m96259f(new C52913b());
        if (C33559q.m99684a(context) && FirebaseInitProvider.isCurrentlyInitializing()) {
            bVarM96259f.m96255b(C32502c.m96213q(startupTime, AbstractC19333m.class, new Class[0]));
        }
        C32513n c32513nM96258e = bVarM96259f.m96258e();
        this.f63792d = c32513nM96258e;
        C52914c.m166398a();
        this.f63795g = new C32519t<>(new InterfaceC30523b() { // from class: com.google.firebase.d
            @Override // go3.InterfaceC30523b
            public final Object get() {
                return FirebaseApp.m53241b(this.f63837a, context);
            }
        });
        this.f63796h = c32513nM96258e.mo96200e(C25362f.class);
        m53252g(new InterfaceC19288a() { // from class: com.google.firebase.e
            @Override // com.google.firebase.FirebaseApp.InterfaceC19288a
            public final void onBackgroundStateChanged(boolean z14) {
                FirebaseApp.m53240a(this.f63839a, z14);
            }
        });
        C52914c.m166398a();
    }

    /* renamed from: a */
    public static /* synthetic */ void m53240a(FirebaseApp firebaseApp, boolean z14) {
        if (z14) {
            firebaseApp.getClass();
        } else {
            firebaseApp.f63796h.get().m75242h();
        }
    }

    /* renamed from: b */
    public static /* synthetic */ C52682a m53241b(FirebaseApp firebaseApp, Context context) {
        return new C52682a(context, firebaseApp.m53259p(), (InterfaceC22839c) firebaseApp.f63792d.mo96197a(InterfaceC22839c.class));
    }

    @NonNull
    /* renamed from: l */
    public static List<FirebaseApp> m53246l(@NonNull Context context) {
        ArrayList arrayList;
        synchronized (f63787k) {
            arrayList = new ArrayList(f63788l.values());
        }
        return arrayList;
    }

    @NonNull
    /* renamed from: m */
    public static FirebaseApp m53247m() {
        FirebaseApp firebaseApp;
        synchronized (f63787k) {
            try {
                firebaseApp = f63788l.get("[DEFAULT]");
                if (firebaseApp == null) {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + ProcessUtils.getMyProcessName() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
                firebaseApp.f63796h.get().m75242h();
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return firebaseApp;
    }

    /* renamed from: r */
    public static FirebaseApp m53248r(@NonNull Context context) {
        synchronized (f63787k) {
            try {
                if (f63788l.containsKey("[DEFAULT]")) {
                    return m53247m();
                }
                C19332l c19332lM53349a = C19332l.m53349a(context);
                if (c19332lM53349a == null) {
                    Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                    return null;
                }
                return m53249s(context, c19332lM53349a);
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @NonNull
    /* renamed from: s */
    public static FirebaseApp m53249s(@NonNull Context context, @NonNull C19332l c19332l) {
        return m53250t(context, c19332l, "[DEFAULT]");
    }

    @NonNull
    /* renamed from: t */
    public static FirebaseApp m53250t(@NonNull Context context, @NonNull C19332l c19332l, @NonNull String str) {
        FirebaseApp firebaseApp;
        C19289b.m53265b(context);
        String strM53251w = m53251w(str);
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (f63787k) {
            Map<String, FirebaseApp> map = f63788l;
            Preconditions.checkState(!map.containsKey(strM53251w), "FirebaseApp name " + strM53251w + " already exists!");
            Preconditions.checkNotNull(context, "Application context cannot be null.");
            firebaseApp = new FirebaseApp(context, strM53251w, c19332l);
            map.put(strM53251w, firebaseApp);
        }
        firebaseApp.m53260q();
        return firebaseApp;
    }

    /* renamed from: w */
    public static String m53251w(@NonNull String str) {
        return str.trim();
    }

    public boolean equals(Object obj) {
        if (obj instanceof FirebaseApp) {
            return this.f63790b.equals(((FirebaseApp) obj).m53257n());
        }
        return false;
    }

    @KeepForSdk
    /* renamed from: g */
    public void m53252g(InterfaceC19288a interfaceC19288a) {
        m53254i();
        if (this.f63793e.get() && BackgroundDetector.getInstance().isInBackground()) {
            interfaceC19288a.onBackgroundStateChanged(true);
        }
        this.f63797i.add(interfaceC19288a);
    }

    @KeepForSdk
    /* renamed from: h */
    public void m53253h(@NonNull InterfaceC19315f interfaceC19315f) {
        m53254i();
        Preconditions.checkNotNull(interfaceC19315f);
        this.f63798j.add(interfaceC19315f);
    }

    public int hashCode() {
        return this.f63790b.hashCode();
    }

    /* renamed from: i */
    public final void m53254i() {
        Preconditions.checkState(!this.f63794f.get(), "FirebaseApp was deleted");
    }

    @KeepForSdk
    /* renamed from: j */
    public <T> T m53255j(Class<T> cls) {
        m53254i();
        return (T) this.f63792d.mo96197a(cls);
    }

    @NonNull
    /* renamed from: k */
    public Context m53256k() {
        m53254i();
        return this.f63789a;
    }

    @NonNull
    /* renamed from: n */
    public String m53257n() {
        m53254i();
        return this.f63790b;
    }

    @NonNull
    /* renamed from: o */
    public C19332l m53258o() {
        m53254i();
        return this.f63791c;
    }

    @KeepForSdk
    /* renamed from: p */
    public String m53259p() {
        return Base64Utils.encodeUrlSafeNoPadding(m53257n().getBytes(Charset.defaultCharset())) + FlightsConstants.PLUS_OPERATOR + Base64Utils.encodeUrlSafeNoPadding(m53258o().m53351c().getBytes(Charset.defaultCharset()));
    }

    /* renamed from: q */
    public final void m53260q() {
        if (!C33559q.m99684a(this.f63789a)) {
            Log.i("FirebaseApp", "Device in Direct Boot Mode: postponing initialization of Firebase APIs for app " + m53257n());
            UserUnlockReceiver.ensureReceiverRegistered(this.f63789a);
            return;
        }
        Log.i("FirebaseApp", "Device unlocked: initializing all Firebase APIs for app " + m53257n());
        this.f63792d.m96249p(m53262v());
        this.f63796h.get().m75242h();
    }

    public String toString() {
        return Objects.toStringHelper(this).add("name", this.f63790b).add(UrlParamsAndKeys.optionsParam, this.f63791c).toString();
    }

    @KeepForSdk
    /* renamed from: u */
    public boolean m53261u() {
        m53254i();
        return this.f63795g.get().m165529b();
    }

    @KeepForSdk
    /* renamed from: v */
    public boolean m53262v() {
        return "[DEFAULT]".equals(m53257n());
    }

    /* renamed from: x */
    public final void m53263x(boolean z14) {
        Log.d("FirebaseApp", "Notifying background state change listeners.");
        Iterator<InterfaceC19288a> it = this.f63797i.iterator();
        while (it.hasNext()) {
            it.next().onBackgroundStateChanged(z14);
        }
    }
}
