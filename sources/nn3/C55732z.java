package nn3;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kn3.C40948g;
import kn3.C40953l;
import kn3.InterfaceC40942a;
import ln3.InterfaceC44429a;
import mn3.InterfaceC52639a;
import mn3.InterfaceC52640b;
import on3.C57977f;
import pn3.C60635f;
import pn3.C60645p;
import tn3.C73795g;
import vn3.InterfaceC78121j;
import wn3.C80093a;
import wn3.C80095c;

/* compiled from: CrashlyticsCore.java */
/* renamed from: nn3.z */
/* loaded from: classes10.dex */
public class C55732z {

    /* renamed from: a */
    public final Context f220873a;

    /* renamed from: b */
    public final FirebaseApp f220874b;

    /* renamed from: c */
    public final C55693f0 f220875c;

    /* renamed from: f */
    public C55680a0 f220878f;

    /* renamed from: g */
    public C55680a0 f220879g;

    /* renamed from: h */
    public boolean f220880h;

    /* renamed from: i */
    public C55712p f220881i;

    /* renamed from: j */
    public final C55703k0 f220882j;

    /* renamed from: k */
    public final C73795g f220883k;

    /* renamed from: l */
    public final InterfaceC52640b f220884l;

    /* renamed from: m */
    public final InterfaceC44429a f220885m;

    /* renamed from: n */
    public final C55706m f220886n;

    /* renamed from: o */
    public final InterfaceC40942a f220887o;

    /* renamed from: p */
    public final C40953l f220888p;

    /* renamed from: q */
    public final C57977f f220889q;

    /* renamed from: e */
    public final long f220877e = System.currentTimeMillis();

    /* renamed from: d */
    public final C55713p0 f220876d = new C55713p0();

    public C55732z(FirebaseApp firebaseApp, C55703k0 c55703k0, InterfaceC40942a interfaceC40942a, C55693f0 c55693f0, InterfaceC52640b interfaceC52640b, InterfaceC44429a interfaceC44429a, C73795g c73795g, C55706m c55706m, C40953l c40953l, C57977f c57977f) {
        this.f220874b = firebaseApp;
        this.f220875c = c55693f0;
        this.f220873a = firebaseApp.m53256k();
        this.f220882j = c55703k0;
        this.f220887o = interfaceC40942a;
        this.f220884l = interfaceC52640b;
        this.f220885m = interfaceC44429a;
        this.f220883k = c73795g;
        this.f220886n = c55706m;
        this.f220888p = c40953l;
        this.f220889q = c57977f;
    }

    /* renamed from: n */
    public static String m173866n() {
        return "19.4.0";
    }

    /* renamed from: o */
    public static boolean m173867o(String str, boolean z14) {
        if (!z14) {
            C40948g.m122788f().m122796i("Configured not to require a build ID.");
            return true;
        }
        if (!TextUtils.isEmpty(str)) {
            return true;
        }
        Log.e("FirebaseCrashlytics", TypeaheadConstants.DOT_VALUE);
        Log.e("FirebaseCrashlytics", ".     |  | ");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".   \\ |  | /");
        Log.e("FirebaseCrashlytics", ".    \\    /");
        Log.e("FirebaseCrashlytics", ".     \\  /");
        Log.e("FirebaseCrashlytics", ".      \\/");
        Log.e("FirebaseCrashlytics", TypeaheadConstants.DOT_VALUE);
        Log.e("FirebaseCrashlytics", "The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
        Log.e("FirebaseCrashlytics", TypeaheadConstants.DOT_VALUE);
        Log.e("FirebaseCrashlytics", ".      /\\");
        Log.e("FirebaseCrashlytics", ".     /  \\");
        Log.e("FirebaseCrashlytics", ".    /    \\");
        Log.e("FirebaseCrashlytics", ".   / |  | \\");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", TypeaheadConstants.DOT_VALUE);
        return false;
    }

    /* renamed from: i */
    public final void m173868i() {
        try {
            this.f220880h = Boolean.TRUE.equals((Boolean) this.f220889q.common.m181324c().submit(new Callable() { // from class: nn3.u
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return Boolean.valueOf(this.f220858d.f220881i.m173835r());
                }
            }).get(3L, TimeUnit.SECONDS));
        } catch (Exception unused) {
            this.f220880h = false;
        }
    }

    /* renamed from: j */
    public boolean m173869j() {
        return this.f220878f.m173649c();
    }

    /* renamed from: k */
    public final void m173870k(InterfaceC78121j interfaceC78121j) {
        C57977f.m181329c();
        m173876s();
        try {
            try {
                this.f220884l.mo111577a(new InterfaceC52639a() { // from class: nn3.x
                    @Override // mn3.InterfaceC52639a
                    /* renamed from: a */
                    public final void mo165381a(String str) {
                        this.f220868a.m173873p(str);
                    }
                });
                this.f220881i.m173826Q();
                if (!interfaceC78121j.mo245428a().f320006b.f320013a) {
                    C40948g.m122788f().m122790b("Collection of crash reports disabled in Crashlytics settings.");
                    throw new RuntimeException("Collection of crash reports disabled in Crashlytics settings.");
                }
                if (!this.f220881i.m173842y(interfaceC78121j)) {
                    C40948g.m122788f().m122798k("Previous sessions could not be finalized.");
                }
                this.f220881i.m173830U(interfaceC78121j.mo245429b());
                m173875r();
            } catch (Exception e14) {
                C40948g.m122788f().m122793e("Crashlytics encountered a problem during asynchronous initialization.", e14);
                m173875r();
            }
        } catch (Throwable th4) {
            m173875r();
            throw th4;
        }
    }

    /* renamed from: l */
    public Task<Void> m173871l(final InterfaceC78121j interfaceC78121j) {
        return this.f220889q.common.m181325d(new Runnable() { // from class: nn3.q
            @Override // java.lang.Runnable
            public final void run() {
                this.f220848d.m173870k(interfaceC78121j);
            }
        });
    }

    /* renamed from: m */
    public final void m173872m(final InterfaceC78121j interfaceC78121j) throws ExecutionException, InterruptedException, TimeoutException {
        Future<?> futureSubmit = this.f220889q.common.m181324c().submit(new Runnable() { // from class: nn3.w
            @Override // java.lang.Runnable
            public final void run() {
                this.f220862d.m173870k(interfaceC78121j);
            }
        });
        C40948g.m122788f().m122790b("Crashlytics detected incomplete initialization on previous app launch. Will initialize synchronously.");
        try {
            futureSubmit.get(3L, TimeUnit.SECONDS);
        } catch (InterruptedException e14) {
            C40948g.m122788f().m122793e("Crashlytics was interrupted during initialization.", e14);
            Thread.currentThread().interrupt();
        } catch (ExecutionException e15) {
            C40948g.m122788f().m122793e("Crashlytics encountered a problem during initialization.", e15);
        } catch (TimeoutException e16) {
            C40948g.m122788f().m122793e("Crashlytics timed out during initialization.", e16);
        }
    }

    /* renamed from: p */
    public void m173873p(final String str) {
        final long jCurrentTimeMillis = System.currentTimeMillis() - this.f220877e;
        this.f220889q.common.m181325d(new Runnable() { // from class: nn3.v
            @Override // java.lang.Runnable
            public final void run() {
                C55732z c55732z = this.f220859d;
                c55732z.f220889q.diskWrite.m181325d(new Runnable() { // from class: nn3.y
                    @Override // java.lang.Runnable
                    public final void run() {
                        c55732z.f220881i.m173834Y(j, str);
                    }
                });
            }
        });
    }

    /* renamed from: q */
    public void m173874q(@NonNull final Throwable th4, @NonNull final Map<String, String> map) {
        this.f220889q.common.m181325d(new Runnable() { // from class: nn3.t
            @Override // java.lang.Runnable
            public final void run() {
                this.f220855d.f220881i.m173833X(Thread.currentThread(), th4, map);
            }
        });
    }

    /* renamed from: r */
    public void m173875r() {
        C57977f.m181329c();
        try {
            if (this.f220878f.m173650d()) {
                return;
            }
            C40948g.m122788f().m122798k("Initialization marker file was not properly removed.");
        } catch (Exception e14) {
            C40948g.m122788f().m122793e("Problem encountered deleting Crashlytics initialization marker.", e14);
        }
    }

    /* renamed from: s */
    public void m173876s() {
        C57977f.m181329c();
        this.f220878f.m173647a();
        C40948g.m122788f().m122796i("Initialization marker file was created.");
    }

    /* renamed from: t */
    public boolean m173877t(C55679a c55679a, InterfaceC78121j interfaceC78121j) {
        if (!m173867o(c55679a.f220712b, C55698i.m173740i(this.f220873a, "com.crashlytics.RequireBuildId", true))) {
            throw new IllegalStateException("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
        }
        String strM173722c = new C55696h().m173722c();
        try {
            this.f220879g = new C55680a0("crash_marker", this.f220883k);
            this.f220878f = new C55680a0("initialization_marker", this.f220883k);
            C60645p c60645p = new C60645p(strM173722c, this.f220883k, this.f220889q);
            C60635f c60635f = new C60635f(this.f220883k);
            C80093a c80093a = new C80093a(1024, new C80095c(10));
            this.f220888p.m122808b(c60645p);
            this.f220881i = new C55712p(this.f220873a, this.f220882j, this.f220875c, this.f220883k, this.f220879g, c55679a, c60645p, c60635f, C55733z0.m173886j(this.f220873a, this.f220882j, this.f220883k, c55679a, c60635f, c60645p, c80093a, interfaceC78121j, this.f220876d, this.f220886n, this.f220889q), this.f220887o, this.f220885m, this.f220886n, this.f220889q);
            boolean zM173869j = m173869j();
            m173868i();
            this.f220881i.m173840w(strM173722c, Thread.getDefaultUncaughtExceptionHandler(), interfaceC78121j);
            if (!zM173869j || !C55698i.m173735d(this.f220873a)) {
                C40948g.m122788f().m122790b("Successfully configured exception handler.");
                return true;
            }
            C40948g.m122788f().m122790b("Crashlytics did not finish previous background initialization. Initializing synchronously.");
            m173872m(interfaceC78121j);
            return false;
        } catch (Exception e14) {
            C40948g.m122788f().m122793e("Crashlytics was not started due to an exception during initialization", e14);
            this.f220881i = null;
            return false;
        }
    }

    /* renamed from: u */
    public void m173878u(Boolean bool) {
        this.f220875c.m173709h(bool);
    }

    /* renamed from: v */
    public void m173879v(final String str, final String str2) {
        this.f220889q.common.m181325d(new Runnable() { // from class: nn3.s
            @Override // java.lang.Runnable
            public final void run() {
                this.f220852d.f220881i.m173827R(str, str2);
            }
        });
    }

    /* renamed from: w */
    public void m173880w(final String str) {
        this.f220889q.common.m181325d(new Runnable() { // from class: nn3.r
            @Override // java.lang.Runnable
            public final void run() {
                this.f220850d.f220881i.m173829T(str);
            }
        });
    }
}
