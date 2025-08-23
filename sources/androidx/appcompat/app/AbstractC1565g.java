package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.app.LocaleManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.util.Log;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AbstractC1565g;
import androidx.appcompat.widget.Toolbar;
import androidx.collection.C1740b;
import androidx.core.app.C3734d;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.Executor;
import p308i3.C33550h;
import p330j.AbstractC35845b;

/* compiled from: AppCompatDelegate.java */
/* renamed from: androidx.appcompat.app.g */
/* loaded from: classes.dex */
public abstract class AbstractC1565g {

    /* renamed from: d */
    public static c f7548d = new c(new d());

    /* renamed from: e */
    public static int f7549e = -100;

    /* renamed from: f */
    public static C33550h f7550f = null;

    /* renamed from: g */
    public static C33550h f7551g = null;

    /* renamed from: h */
    public static Boolean f7552h = null;

    /* renamed from: i */
    public static boolean f7553i = false;

    /* renamed from: j */
    public static final C1740b<WeakReference<AbstractC1565g>> f7554j = new C1740b<>();

    /* renamed from: k */
    public static final Object f7555k = new Object();

    /* renamed from: l */
    public static final Object f7556l = new Object();

    /* compiled from: AppCompatDelegate.java */
    /* renamed from: androidx.appcompat.app.g$a */
    public static class a {
        /* renamed from: a */
        public static LocaleList m5056a(String str) {
            return LocaleList.forLanguageTags(str);
        }
    }

    /* compiled from: AppCompatDelegate.java */
    /* renamed from: androidx.appcompat.app.g$b */
    public static class b {
        /* renamed from: a */
        public static LocaleList m5057a(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }

        /* renamed from: b */
        public static void m5058b(Object obj, LocaleList localeList) {
            ((LocaleManager) obj).setApplicationLocales(localeList);
        }
    }

    /* compiled from: AppCompatDelegate.java */
    /* renamed from: androidx.appcompat.app.g$c */
    public static class c implements Executor {

        /* renamed from: d */
        public final Object f7557d = new Object();

        /* renamed from: e */
        public final Queue<Runnable> f7558e = new ArrayDeque();

        /* renamed from: f */
        public final Executor f7559f;

        /* renamed from: g */
        public Runnable f7560g;

        public c(Executor executor) {
            this.f7559f = executor;
        }

        /* renamed from: a */
        public static /* synthetic */ void m5059a(c cVar, Runnable runnable) {
            cVar.getClass();
            try {
                runnable.run();
            } finally {
                cVar.m5060b();
            }
        }

        /* renamed from: b */
        public void m5060b() {
            synchronized (this.f7557d) {
                try {
                    Runnable runnablePoll = this.f7558e.poll();
                    this.f7560g = runnablePoll;
                    if (runnablePoll != null) {
                        this.f7559f.execute(runnablePoll);
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }

        @Override // java.util.concurrent.Executor
        public void execute(final Runnable runnable) {
            synchronized (this.f7557d) {
                try {
                    this.f7558e.add(new Runnable() { // from class: androidx.appcompat.app.h
                        @Override // java.lang.Runnable
                        public final void run() {
                            AbstractC1565g.c.m5059a(this.f7561d, runnable);
                        }
                    });
                    if (this.f7560g == null) {
                        m5060b();
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    /* compiled from: AppCompatDelegate.java */
    /* renamed from: androidx.appcompat.app.g$d */
    public static class d implements Executor {
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            new Thread(runnable).start();
        }
    }

    /* renamed from: C */
    public static boolean m5035C(Context context) {
        if (f7552h == null) {
            try {
                Bundle bundle = ServiceC1577s.m5089a(context).metaData;
                if (bundle != null) {
                    f7552h = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                f7552h = Boolean.FALSE;
            }
        }
        return f7552h.booleanValue();
    }

    /* renamed from: L */
    public static void m5036L(@NonNull AbstractC1565g abstractC1565g) {
        synchronized (f7555k) {
            m5037M(abstractC1565g);
        }
    }

    /* renamed from: M */
    public static void m5037M(@NonNull AbstractC1565g abstractC1565g) {
        synchronized (f7555k) {
            try {
                Iterator<WeakReference<AbstractC1565g>> it = f7554j.iterator();
                while (it.hasNext()) {
                    AbstractC1565g abstractC1565g2 = it.next().get();
                    if (abstractC1565g2 == abstractC1565g || abstractC1565g2 == null) {
                        it.remove();
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: O */
    public static void m5038O(@NonNull C33550h c33550h) {
        Objects.requireNonNull(c33550h);
        if (Build.VERSION.SDK_INT >= 33) {
            Object objM5051v = m5051v();
            if (objM5051v != null) {
                b.m5058b(objM5051v, a.m5056a(c33550h.m99665g()));
                return;
            }
            return;
        }
        if (c33550h.equals(f7550f)) {
            return;
        }
        synchronized (f7555k) {
            f7550f = c33550h;
            m5046j();
        }
    }

    /* renamed from: S */
    public static void m5039S(int i14) {
        if (i14 != -1 && i14 != 0 && i14 != 1 && i14 != 2 && i14 != 3) {
            Log.d("AppCompatDelegate", "setDefaultNightMode() called with an unknown mode");
        } else if (f7549e != i14) {
            f7549e = i14;
            m5045i();
        }
    }

    /* renamed from: Y */
    public static void m5040Y(Context context) {
        if (Build.VERSION.SDK_INT >= 33) {
            ComponentName componentName = new ComponentName(context, "androidx.appcompat.app.AppLocalesMetadataHolderService");
            if (context.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                if (m5049q().m99663e()) {
                    String strM16234b = C3734d.m16234b(context);
                    Object systemService = context.getSystemService(C20314k.a.f69542n);
                    if (systemService != null) {
                        b.m5058b(systemService, a.m5056a(strM16234b));
                    }
                }
                context.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
            }
        }
    }

    /* renamed from: Z */
    public static void m5041Z(final Context context) {
        if (m5035C(context)) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (f7553i) {
                    return;
                }
                f7548d.execute(new Runnable() { // from class: androidx.appcompat.app.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1565g.m5042c(context);
                    }
                });
                return;
            }
            synchronized (f7556l) {
                try {
                    C33550h c33550h = f7550f;
                    if (c33550h == null) {
                        if (f7551g == null) {
                            f7551g = C33550h.m99659b(C3734d.m16234b(context));
                        }
                        if (f7551g.m99663e()) {
                        } else {
                            f7550f = f7551g;
                        }
                    } else if (!c33550h.equals(f7551g)) {
                        C33550h c33550h2 = f7550f;
                        f7551g = c33550h2;
                        C3734d.m16233a(context, c33550h2.m99665g());
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m5042c(Context context) {
        m5040Y(context);
        f7553i = true;
    }

    /* renamed from: e */
    public static void m5044e(@NonNull AbstractC1565g abstractC1565g) {
        synchronized (f7555k) {
            m5037M(abstractC1565g);
            f7554j.add(new WeakReference<>(abstractC1565g));
        }
    }

    /* renamed from: i */
    public static void m5045i() {
        synchronized (f7555k) {
            try {
                Iterator<WeakReference<AbstractC1565g>> it = f7554j.iterator();
                while (it.hasNext()) {
                    AbstractC1565g abstractC1565g = it.next().get();
                    if (abstractC1565g != null) {
                        abstractC1565g.mo4930h();
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: j */
    public static void m5046j() {
        Iterator<WeakReference<AbstractC1565g>> it = f7554j.iterator();
        while (it.hasNext()) {
            AbstractC1565g abstractC1565g = it.next().get();
            if (abstractC1565g != null) {
                abstractC1565g.mo4927g();
            }
        }
    }

    @NonNull
    /* renamed from: n */
    public static AbstractC1565g m5047n(@NonNull Activity activity, InterfaceC1562d interfaceC1562d) {
        return new AppCompatDelegateImpl(activity, interfaceC1562d);
    }

    @NonNull
    /* renamed from: o */
    public static AbstractC1565g m5048o(@NonNull Dialog dialog, InterfaceC1562d interfaceC1562d) {
        return new AppCompatDelegateImpl(dialog, interfaceC1562d);
    }

    @NonNull
    /* renamed from: q */
    public static C33550h m5049q() {
        if (Build.VERSION.SDK_INT >= 33) {
            Object objM5051v = m5051v();
            if (objM5051v != null) {
                return C33550h.m99661i(b.m5057a(objM5051v));
            }
        } else {
            C33550h c33550h = f7550f;
            if (c33550h != null) {
                return c33550h;
            }
        }
        return C33550h.m99660d();
    }

    /* renamed from: s */
    public static int m5050s() {
        return f7549e;
    }

    /* renamed from: v */
    public static Object m5051v() {
        Context contextMo4950r;
        Iterator<WeakReference<AbstractC1565g>> it = f7554j.iterator();
        while (it.hasNext()) {
            AbstractC1565g abstractC1565g = it.next().get();
            if (abstractC1565g != null && (contextMo4950r = abstractC1565g.mo4950r()) != null) {
                return contextMo4950r.getSystemService(C20314k.a.f69542n);
            }
        }
        return null;
    }

    /* renamed from: x */
    public static C33550h m5052x() {
        return f7550f;
    }

    /* renamed from: y */
    public static C33550h m5053y() {
        return f7551g;
    }

    /* renamed from: A */
    public abstract void mo4867A();

    /* renamed from: B */
    public abstract void mo4869B();

    /* renamed from: D */
    public abstract void mo4872D(Configuration configuration);

    /* renamed from: E */
    public abstract void mo4874E(Bundle bundle);

    /* renamed from: F */
    public abstract void mo4876F();

    /* renamed from: G */
    public abstract void mo4878G(Bundle bundle);

    /* renamed from: H */
    public abstract void mo4880H();

    /* renamed from: I */
    public abstract void mo4882I(Bundle bundle);

    /* renamed from: J */
    public abstract void mo4884J();

    /* renamed from: K */
    public abstract void mo4886K();

    /* renamed from: N */
    public abstract boolean mo4890N(int i14);

    /* renamed from: P */
    public abstract void mo4893P(int i14);

    /* renamed from: Q */
    public abstract void mo4895Q(View view);

    /* renamed from: R */
    public abstract void mo4897R(View view, ViewGroup.LayoutParams layoutParams);

    /* renamed from: U */
    public abstract void mo4902U(Toolbar toolbar);

    /* renamed from: W */
    public abstract void mo4906W(CharSequence charSequence);

    /* renamed from: X */
    public abstract AbstractC35845b mo4908X(@NonNull AbstractC35845b.a aVar);

    /* renamed from: f */
    public abstract void mo4924f(View view, ViewGroup.LayoutParams layoutParams);

    /* renamed from: g */
    public boolean mo4927g() {
        return false;
    }

    /* renamed from: h */
    public abstract boolean mo4930h();

    /* renamed from: k */
    public void m5054k(final Context context) {
        f7548d.execute(new Runnable() { // from class: androidx.appcompat.app.f
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC1565g.m5041Z(context);
            }
        });
    }

    @NonNull
    /* renamed from: m */
    public Context mo4941m(@NonNull Context context) {
        m5055l(context);
        return context;
    }

    /* renamed from: p */
    public abstract <T extends View> T mo4947p(int i14);

    /* renamed from: r */
    public Context mo4950r() {
        return null;
    }

    /* renamed from: t */
    public abstract InterfaceC1560b mo4953t();

    /* renamed from: u */
    public int mo4955u() {
        return -100;
    }

    /* renamed from: w */
    public abstract MenuInflater mo4957w();

    /* renamed from: z */
    public abstract AbstractC1559a mo4961z();

    /* renamed from: T */
    public void mo4900T(OnBackInvokedDispatcher onBackInvokedDispatcher) {
    }

    /* renamed from: V */
    public void mo4904V(int i14) {
    }

    @Deprecated
    /* renamed from: l */
    public void m5055l(Context context) {
    }
}
