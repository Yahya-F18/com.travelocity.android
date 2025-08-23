package com.quantummetric.instrument.internal;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.view.AbstractC4126q;
import androidx.view.ComponentActivity;
import com.quantummetric.instrument.EventType;
import com.quantummetric.instrument.QuantumMetric;
import com.quantummetric.instrument.internal.C19915ak.AnonymousClass12;
import com.quantummetric.instrument.internal.C20011dw;
import com.quantummetric.instrument.internal.C20033l;
import com.quantummetric.instrument.internal.C20039o;
import com.quantummetric.instrument.internal.C20040p;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.quantummetric.instrument.internal.b */
/* loaded from: classes11.dex */
public final class C19931b implements Application.ActivityLifecycleCallbacks {

    /* renamed from: B */
    private boolean f66832B;

    /* renamed from: O */
    private C20039o f66845O;

    /* renamed from: Q */
    private C19915ak f66847Q;

    /* renamed from: R */
    private C20011dw.AnonymousClass1.RunnableC896051.C896061 f66848R;

    /* renamed from: T */
    private boolean f66850T;

    /* renamed from: V */
    private boolean f66852V;

    /* renamed from: X */
    private int f66854X;

    /* renamed from: a */
    private final C19985cy f66857a;

    /* renamed from: aa */
    private String f66858aa;

    /* renamed from: b */
    private int f66859b;

    /* renamed from: c */
    private long f66860c;

    /* renamed from: d */
    private boolean f66861d;

    /* renamed from: e */
    private boolean f66862e;

    /* renamed from: f */
    private boolean f66863f;

    /* renamed from: g */
    private boolean f66864g;

    /* renamed from: i */
    private boolean f66866i;

    /* renamed from: j */
    private volatile boolean f66867j;

    /* renamed from: k */
    private boolean f66868k;

    /* renamed from: l */
    private WeakReference<Activity> f66869l;

    /* renamed from: h */
    private boolean f66865h = true;

    /* renamed from: o */
    private boolean f66872o = false;

    /* renamed from: q */
    private volatile boolean f66874q = true;

    /* renamed from: r */
    private final Set<String> f66875r = Collections.synchronizedSet(new HashSet());

    /* renamed from: s */
    private boolean f66876s = false;

    /* renamed from: w */
    private int f66880w = 100;

    /* renamed from: A */
    private boolean f66831A = true;

    /* renamed from: U */
    private boolean f66851U = true;

    /* renamed from: W */
    private String f66853W = "";

    /* renamed from: Y */
    private int f66855Y = -1;

    /* renamed from: Z */
    private boolean f66856Z = false;

    /* renamed from: K */
    private List<Integer> f66841K = new ArrayList();

    /* renamed from: L */
    private List<Integer> f66842L = new ArrayList();

    /* renamed from: N */
    private Map<Integer, List<Integer>> f66844N = new HashMap();

    /* renamed from: z */
    private List<String> f66883z = new ArrayList();

    /* renamed from: m */
    private List<String> f66870m = new CopyOnWriteArrayList();

    /* renamed from: n */
    private List<String> f66871n = new CopyOnWriteArrayList();

    /* renamed from: t */
    private List<String> f66877t = new CopyOnWriteArrayList();

    /* renamed from: p */
    private List<String> f66873p = new CopyOnWriteArrayList();

    /* renamed from: u */
    private List<String> f66878u = new ArrayList();

    /* renamed from: v */
    private List<String> f66879v = new ArrayList();

    /* renamed from: x */
    private List<String> f66881x = new ArrayList();

    /* renamed from: y */
    private List<String> f66882y = new ArrayList();

    /* renamed from: M */
    private Set<Integer> f66843M = new HashSet();

    /* renamed from: C */
    private final List<String> f66833C = new CopyOnWriteArrayList();

    /* renamed from: D */
    private final List<String> f66834D = new CopyOnWriteArrayList();

    /* renamed from: E */
    private final List<String> f66835E = new CopyOnWriteArrayList();

    /* renamed from: F */
    private final List<String> f66836F = new CopyOnWriteArrayList();

    /* renamed from: G */
    private final List<String> f66837G = new CopyOnWriteArrayList();

    /* renamed from: H */
    private final List<String> f66838H = new CopyOnWriteArrayList();

    /* renamed from: S */
    private Map<f, WeakReference<View>> f66849S = new HashMap();

    /* renamed from: I */
    private List<String> f66839I = new ArrayList();

    /* renamed from: J */
    private List<String> f66840J = new ArrayList();

    /* renamed from: P */
    private e f66846P = new e(this, 0);

    /* renamed from: com.quantummetric.instrument.internal.b$9, reason: invalid class name */
    public class AnonymousClass9 implements f {

        /* renamed from: a */
        WeakReference<View> f66911a;

        /* renamed from: b */
        boolean f66912b;

        /* renamed from: c */
        final float f66913c = (float) C20020ed.m57182a(8.0d);

        /* renamed from: e */
        private boolean f66915e;

        /* renamed from: f */
        private /* synthetic */ String f66916f;

        public AnonymousClass9(String str) {
            this.f66916f = str;
            this.f66915e = !C19931b.this.f66881x.contains(this.f66916f);
        }

        @Override // com.quantummetric.instrument.internal.C19931b.f
        /* renamed from: a */
        public final void mo56469a(final float f14, final float f15, final float f16, final float f17, final boolean z14) {
            if (!this.f66915e || C19931b.this.f66867j) {
                return;
            }
            final WeakReference weakReference = (WeakReference) C19931b.this.f66849S.get(this);
            C19911ag.m56199b(new Runnable() { // from class: com.quantummetric.instrument.internal.b.9.1
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r9v0, types: [com.quantummetric.instrument.internal.b$9$1$1] */
                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    WeakReference weakReference2 = weakReference;
                    if (weakReference2 == null || weakReference2.get() == null) {
                        return;
                    }
                    View view = (View) weakReference.get();
                    AnonymousClass9 anonymousClass9 = AnonymousClass9.this;
                    anonymousClass9.f66912b = false;
                    int[] iArr = {0, 0};
                    WeakReference<View> weakReference3 = anonymousClass9.f66911a;
                    if (weakReference3 != null && weakReference3.get() != null) {
                        AnonymousClass9 anonymousClass92 = AnonymousClass9.this;
                        C19931b c19931b = C19931b.this;
                        if (C19931b.m56419b(anonymousClass92.f66911a.get(), f14, f15, iArr) && C20020ed.m57245d(AnonymousClass9.this.f66911a.get())) {
                            view = AnonymousClass9.this.f66911a.get();
                        }
                    }
                    View view2 = view;
                    final C20042r c20042r = new C20042r();
                    boolean z15 = Math.abs(f17) > AnonymousClass9.this.f66913c;
                    float fAbs = Math.abs(f16);
                    AnonymousClass9 anonymousClass93 = AnonymousClass9.this;
                    boolean z16 = fAbs > anonymousClass93.f66913c;
                    View viewM56374a = C19931b.this.m56374a(view2, f14, f15, z15, iArr, new c() { // from class: com.quantummetric.instrument.internal.b.9.1.1

                        /* renamed from: a */
                        private boolean f66924a = false;

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // com.quantummetric.instrument.internal.C19931b.c
                        /* renamed from: a */
                        public final void mo56470a(View view3) {
                            try {
                                C20042r c20042r2 = c20042r;
                                if (c20042r2.f68010a == 0 || !this.f66924a) {
                                    c20042r2.f68010a = view3;
                                    C19931b c19931b2 = C19931b.this;
                                    this.f66924a = C19931b.m56430e(view3);
                                }
                            } catch (Exception unused) {
                            }
                        }
                    });
                    if (viewM56374a == null || C19931b.m56406a(C19931b.this, viewM56374a)) {
                        if (viewM56374a != null) {
                            AnonymousClass9.this.f66911a = new WeakReference<>(viewM56374a);
                        }
                        if (C20029j.m57357m(viewM56374a) && C19931b.this.f66857a.m56838x()) {
                            if (z15 || z16) {
                                return;
                            }
                            C19931b.this.f66857a.m56837w().m57302a(viewM56374a, f14, f15, z14);
                            return;
                        }
                        if ((viewM56374a instanceof AbsListView) && z15 && C19931b.this.f66847Q != null) {
                            C19931b.this.f66847Q.m56273a((AbsListView) viewM56374a, f17);
                            return;
                        }
                        if (C20029j.m57361q(viewM56374a)) {
                            return;
                        }
                        View view3 = (View) c20042r.f68010a;
                        if (z14 && view3 != null) {
                            viewM56374a = view3;
                        }
                        String strM57322b = view3 != null ? C20027i.m57322b(view3) : "";
                        if (viewM56374a != null && !(viewM56374a instanceof WebView)) {
                            C19931b c19931b2 = C19931b.this;
                            C19931b.m56391a(C19931b.this, viewM56374a, C19931b.m56411b(viewM56374a, (String) null, true), strM57322b, z14);
                        }
                        if (view3 == null || (view3 instanceof WebView)) {
                            return;
                        }
                        C19931b.m56390a(C19931b.this, view3, strM57322b, f14, f15);
                    }
                }
            });
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.b$a */
    public interface a {
        /* renamed from: a */
        void mo56471a();

        /* renamed from: b */
        void mo56472b();
    }

    /* renamed from: com.quantummetric.instrument.internal.b$b */
    public interface b {
        /* renamed from: a */
        void mo56464a(int i14);

        /* renamed from: a */
        void mo56465a(C20039o.a aVar);
    }

    /* renamed from: com.quantummetric.instrument.internal.b$c */
    public interface c {
        /* renamed from: a */
        void mo56470a(View view);
    }

    /* renamed from: com.quantummetric.instrument.internal.b$d */
    public interface d {
        /* renamed from: a */
        void mo56468a(AccessibilityEvent accessibilityEvent);
    }

    /* renamed from: com.quantummetric.instrument.internal.b$e */
    public static class e implements View.OnAttachStateChangeListener {

        /* renamed from: a */
        private final C19931b f66927a;

        private e(C19931b c19931b) {
            this.f66927a = c19931b;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            this.f66927a.m56445a(view);
        }

        public /* synthetic */ e(C19931b c19931b, byte b14) {
            this(c19931b);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.b$f */
    public interface f {
        /* renamed from: a */
        void mo56469a(float f14, float f15, float f16, float f17, boolean z14);
    }

    public C19931b(C19985cy c19985cy) {
        this.f66857a = c19985cy;
    }

    /* renamed from: a */
    public static /* synthetic */ int m56373a(int i14) {
        if (i14 <= 0 || i14 > 99) {
            return i14 == 2038 ? 11 : 3;
        }
        return 2;
    }

    /* renamed from: f */
    private static String m56431f(View view) {
        CharSequence text;
        try {
            if ((view instanceof TextView) && (text = ((TextView) view).getText()) != null && text.length() < 50) {
                C19963cc c19963cc = C19915ak.f66585c.get(Integer.valueOf(view.hashCode()));
                if ((c19963cc instanceof C19962cb) && !((C19962cb) c19963cc).mo56510a() && !((C19962cb) c19963cc).mo56512b()) {
                    return text.toString();
                }
            }
        } catch (Exception unused) {
        }
        return "";
    }

    /* renamed from: j */
    private static WeakReference<Activity> m56438j() {
        try {
            Map map = (Map) C19905aa.m56169b(C19905aa.m56165a("currentActivityThread", Class.forName("android.app.ActivityThread"), null, new Object[0]), "mActivities");
            if (map != null && !map.isEmpty()) {
                if (map.size() == 1) {
                    return new WeakReference<>((Activity) C19905aa.m56169b(map.values().iterator().next(), "activity"));
                }
                Iterator it = map.values().iterator();
                while (it.hasNext()) {
                    Activity activity = (Activity) C19905aa.m56169b(it.next(), "activity");
                    if (((Boolean) C19905aa.m56168b(activity, Activity.class, "mResumed")).booleanValue()) {
                        return new WeakReference<>(activity);
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* renamed from: k */
    private List<View> m56440k() {
        ArrayList arrayList = new ArrayList();
        List<View> listM56443n = m56443n();
        if (listM56443n.size() > 0) {
            arrayList.addAll(listM56443n);
            return arrayList;
        }
        if (this.f66869l.get() != null) {
            Activity activity = this.f66869l.get();
            View viewFindViewById = activity.findViewById(R.id.content);
            if (viewFindViewById == null) {
                viewFindViewById = activity.getWindow().getDecorView().findViewById(R.id.content);
            }
            arrayList.add(viewFindViewById);
        }
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [com.quantummetric.instrument.internal.b$10] */
    /* renamed from: l */
    private void m56441l() {
        try {
            if (this.f66861d && C20029j.f67880c && this.f66845O == null) {
                this.f66845O = new C20039o(new b() { // from class: com.quantummetric.instrument.internal.b.10
                    @Override // com.quantummetric.instrument.internal.C19931b.b
                    /* renamed from: a */
                    public final void mo56464a(int i14) {
                        if (C19931b.this.f66847Q != null) {
                            C19931b.this.f66847Q.m56280b(i14);
                        }
                    }

                    @Override // com.quantummetric.instrument.internal.C19931b.b
                    /* renamed from: a */
                    public final void mo56465a(C20039o.a aVar) {
                        if (C19931b.this.f66847Q == null || C19931b.this.f66869l == null || C19931b.this.f66869l.get() == null) {
                            return;
                        }
                        C19931b.m56393a(C19931b.this, aVar);
                        C19931b.this.f66847Q.m56275a(aVar);
                        if (C19931b.this.f66831A) {
                            C19931b c19931b = C19931b.this;
                            C19931b.m56388a(c19931b, (Activity) c19931b.f66869l.get());
                        }
                    }
                }, this.f66857a.m56830p(), this.f66857a.m56831q(), this.f66857a.m56835u(), this.f66857a);
            }
            WeakReference<Activity> weakReference = this.f66869l;
            if (weakReference == null || !C20029j.m57326a(weakReference.get())) {
                return;
            }
            FragmentManager supportFragmentManager = ((FragmentActivity) this.f66869l.get()).getSupportFragmentManager();
            m56387a(supportFragmentManager);
            supportFragmentManager.m18123O1(this.f66845O);
            supportFragmentManager.m18183q1(this.f66845O, true);
        } catch (Throwable unused) {
        }
    }

    @SuppressLint({"PrivateApi"})
    /* renamed from: m */
    private static List<View> m56442m() {
        ArrayList arrayList = new ArrayList();
        try {
            Object objInvoke = Class.forName("android.view.WindowManagerGlobal").getMethod("getInstance", null).invoke(null, null);
            Object objM56169b = C19905aa.m56169b(objInvoke, "mViews");
            Object objM56169b2 = C19905aa.m56169b(objInvoke, "mLock");
            if ((objM56169b instanceof Collection) && objM56169b2 != null) {
                synchronized (objM56169b2) {
                    arrayList.addAll((Collection) objM56169b);
                }
                return arrayList;
            }
        } catch (Throwable unused) {
        }
        return arrayList;
    }

    /* renamed from: n */
    private List<View> m56443n() {
        ArrayList arrayList = new ArrayList();
        try {
            List<View> listM56442m = m56442m();
            for (View view : listM56442m) {
                if (C19934bb.m56473a(view)) {
                    Activity activityM57236c = null;
                    childAt = null;
                    View childAt = null;
                    if (((!(view instanceof ViewGroup) || ((ViewGroup) view).getChildCount() <= 0) ? null : ((ViewGroup) view).getChildAt(0)) != null) {
                        if ((view instanceof ViewGroup) && ((ViewGroup) view).getChildCount() > 0) {
                            childAt = ((ViewGroup) view).getChildAt(0);
                        }
                        activityM57236c = C20020ed.m57236c(childAt);
                    }
                    if (activityM57236c == null || this.f66841K.contains(Integer.valueOf(activityM57236c.hashCode()))) {
                    }
                }
                arrayList.add(view);
            }
            if (arrayList.isEmpty()) {
                arrayList.addAll(listM56442m);
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }

    /* renamed from: e */
    public final String m56457e() {
        String str = this.f66858aa;
        return str == null ? "" : str;
    }

    /* renamed from: i */
    public final void m56463i() {
        this.f66861d = false;
        this.f66854X = 0;
        C19915ak c19915ak = this.f66847Q;
        if (c19915ak != null) {
            c19915ak.m56279b();
        }
        C20020ed.m57209a((List<?>[]) new List[]{this.f66842L, this.f66841K, this.f66883z, this.f66870m, this.f66871n, this.f66881x, this.f66882y, this.f66833C, this.f66834D, this.f66835E, this.f66836F, this.f66837G, this.f66838H, this.f66873p, this.f66877t, this.f66878u, this.f66879v});
        Map<Integer, List<Integer>> map = this.f66844N;
        if (map != null) {
            map.clear();
        }
        m56385a((Window) null);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        this.f66852V = false;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        this.f66852V = false;
        this.f66843M.remove(Integer.valueOf(activity.hashCode()));
        m56385a(activity.getWindow());
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0040  */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityPaused(android.app.Activity r10) {
        /*
            r9 = this;
            r0 = 0
            r9.f66852V = r0
            boolean r1 = r9.f66861d
            if (r1 == 0) goto Lc9
            java.util.List<java.lang.Integer> r1 = r9.f66841K
            r1.clear()
            if (r10 == 0) goto L76
            boolean r1 = r10.isFinishing()
            if (r1 == 0) goto L76
            int r1 = r10.hashCode()
            java.util.List r2 = m56442m()
            java.util.Iterator r2 = r2.iterator()
            r3 = r0
        L21:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L76
            java.lang.Object r4 = r2.next()
            android.view.View r4 = (android.view.View) r4
            boolean r5 = r4 instanceof android.view.ViewGroup
            r6 = 0
            if (r5 == 0) goto L40
            r7 = r4
            android.view.ViewGroup r7 = (android.view.ViewGroup) r7
            int r8 = r7.getChildCount()
            if (r8 <= 0) goto L40
            android.view.View r7 = r7.getChildAt(r0)
            goto L41
        L40:
            r7 = r6
        L41:
            if (r7 == 0) goto L55
            if (r5 == 0) goto L51
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            int r5 = r4.getChildCount()
            if (r5 <= 0) goto L51
            android.view.View r6 = r4.getChildAt(r0)
        L51:
            android.app.Activity r6 = com.quantummetric.instrument.internal.C20020ed.m57236c(r6)
        L55:
            if (r6 == 0) goto L21
            int r4 = r6.hashCode()
            java.util.List<java.lang.Integer> r5 = r9.f66841K
            java.lang.Integer r6 = java.lang.Integer.valueOf(r4)
            boolean r5 = r5.contains(r6)
            if (r5 != 0) goto L6a
            if (r1 != r4) goto L6a
            r3 = 1
        L6a:
            if (r3 == 0) goto L21
            java.util.List<java.lang.Integer> r5 = r9.f66841K
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r5.add(r4)
            goto L21
        L76:
            r0 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r1 = r10.findViewById(r0)
            if (r1 != 0) goto L8b
            android.view.Window r10 = r10.getWindow()
            android.view.View r10 = r10.getDecorView()
            android.view.View r1 = r10.findViewById(r0)
        L8b:
            android.view.View r10 = com.quantummetric.instrument.internal.C20020ed.m57248e(r1)
            if (r10 == 0) goto Lbc
            java.util.Map<java.lang.Integer, java.util.List<java.lang.Integer>> r0 = r9.f66844N
            int r1 = r10.hashCode()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            boolean r0 = r0.containsKey(r1)
            if (r0 != 0) goto Lbc
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r9.m56399a(r0, r10)
            int r1 = r0.size()
            if (r1 <= 0) goto Lbc
            java.util.Map<java.lang.Integer, java.util.List<java.lang.Integer>> r1 = r9.f66844N
            int r10 = r10.hashCode()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r1.put(r10, r0)
        Lbc:
            boolean r10 = com.quantummetric.instrument.internal.C20014dz.m57169b()
            if (r10 != 0) goto Lc9
            com.quantummetric.instrument.internal.ak r9 = r9.f66847Q
            if (r9 == 0) goto Lc9
            com.quantummetric.instrument.internal.C19915ak.m56252e()
        Lc9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.quantummetric.instrument.internal.C19931b.onActivityPaused(android.app.Activity):void");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        if (this.f66852V) {
            return;
        }
        if (this.f66850T) {
            this.f66852V = true;
        }
        this.f66869l = new WeakReference<>(activity);
        if (!this.f66843M.contains(Integer.valueOf(activity.hashCode()))) {
            this.f66843M.add(Integer.valueOf(activity.hashCode()));
            this.f66859b++;
        }
        if (this.f66861d) {
            if (this.f66863f) {
                this.f66863f = false;
                this.f66864g = true;
                str = C20020ed.m57232b(this.f66858aa) ? null : this.f66858aa;
                this.f66857a.m56832r().m57368a(C20033l.a.APP_RESUME);
            } else {
                this.f66858aa = null;
            }
            m56382a(activity, str, this.f66832B);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        this.f66869l = new WeakReference<>(activity);
        this.f66843M.add(Integer.valueOf(activity.hashCode()));
        this.f66852V = false;
        if (this.f66861d) {
            m56441l();
        }
        if (this.f66859b == 0) {
            if (this.f66860c > 0 && this.f66861d && !this.f66868k) {
                this.f66863f = true;
                this.f66865h = true;
                C19984cx.m56770d().m56803h();
                C20011dw.AnonymousClass1.RunnableC896051.C896061 c896061 = this.f66848R;
                if (c896061 != null) {
                    c896061.mo56472b();
                }
                C19915ak c19915ak = this.f66847Q;
                if (c19915ak != null) {
                    c19915ak.m56288g();
                }
                this.f66853W = "";
            }
            this.f66860c = System.currentTimeMillis();
        }
        this.f66868k = activity.isChangingConfigurations();
        this.f66859b++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        int i14;
        this.f66852V = false;
        if (this.f66843M.contains(Integer.valueOf(activity.hashCode())) && (i14 = this.f66859b) > 0) {
            this.f66859b = i14 - 1;
        }
        boolean zIsChangingConfigurations = activity.isChangingConfigurations();
        this.f66868k = zIsChangingConfigurations;
        if (!zIsChangingConfigurations && this.f66859b == 0 && this.f66861d) {
            this.f66865h = false;
            C19984cx.m56770d().m56802g();
            WindowCallbackC19917am.m56304a(true);
            C20011dw.AnonymousClass1.RunnableC896051.C896061 c896061 = this.f66848R;
            if (c896061 != null) {
                c896061.mo56471a();
            }
            this.f66857a.m56832r().m57368a(C20033l.a.APP_SUSPEND);
            C19915ak c19915ak = this.f66847Q;
            if (c19915ak != null) {
                c19915ak.m56287f();
            }
            List<Integer> list = this.f66841K;
            if (list != null) {
                list.clear();
            }
            C19915ak c19915ak2 = this.f66847Q;
            if (c19915ak2 != null) {
                c19915ak2.m56285d();
            }
            List<Integer> list2 = this.f66842L;
            if (list2 != null) {
                list2.clear();
            }
            if (C20014dz.m57169b()) {
                return;
            }
            QuantumMetric.sendEvent(-20, "", new EventType[0]);
        }
    }

    /* renamed from: b */
    private static int m56409b(Activity activity) {
        WindowManager windowManager = activity.getWindowManager();
        Display defaultDisplay = windowManager != null ? windowManager.getDefaultDisplay() : null;
        if (defaultDisplay == null) {
            return 0;
        }
        int rotation = defaultDisplay.getRotation();
        return (rotation == 1 || rotation == 3) ? 90 : 0;
    }

    /* renamed from: j */
    public static /* synthetic */ void m56439j(C19931b c19931b) {
        C19915ak c19915ak;
        Object objM56169b;
        View viewFindViewById;
        if (C20014dz.m57169b() || c19931b.f66842L == null || c19931b.f66866i || c19931b.f66867j) {
            return;
        }
        try {
            List<View> listM56423c = c19931b.m56423c(c19931b.m56440k());
            if (c19931b.f66842L.size() > 1 || listM56423c.size() > 1) {
                ArrayList arrayList = new ArrayList(listM56423c.size());
                for (View view : listM56423c) {
                    if (view == null) {
                        return;
                    } else {
                        arrayList.add(Integer.valueOf(view.hashCode()));
                    }
                }
                for (Integer num : c19931b.f66842L) {
                    int iIntValue = num.intValue();
                    if (!arrayList.contains(num)) {
                        C19989da.m56873c(C19989da.m56871c(iIntValue));
                    }
                }
                boolean zM56435g = c19931b.m56435g(c19931b.f66869l.get().getClass().getSimpleName());
                for (int i14 = 0; i14 < arrayList.size(); i14++) {
                    View view2 = listM56423c.get(i14);
                    Integer num2 = (Integer) arrayList.get(i14);
                    int iIntValue2 = num2.intValue();
                    if (!c19931b.f66842L.contains(num2) && (c19915ak = c19931b.f66847Q) != null && !c19915ak.m56286d(view2)) {
                        if (zM56435g) {
                            m56424c(view2);
                        }
                        C20040p c20040pM56830p = c19931b.f66857a.m56830p();
                        C20040p.a aVarM57391a = c20040pM56830p.m57391a(iIntValue2);
                        if (aVarM57391a != null) {
                            c20040pM56830p.m57395a(aVarM57391a.f67992d);
                        } else {
                            c19931b.m56383a(view2, C19989da.m56849a(view2, "<BODY", i14, c19931b.f66847Q.new AnonymousClass12()));
                            c19931b.f66847Q.m56271a(view2);
                            View childAt = (!(view2 instanceof ViewGroup) || ((ViewGroup) view2).getChildCount() <= 0) ? null : ((ViewGroup) view2).getChildAt(0);
                            if ((childAt == null || !(childAt.getContext() instanceof Activity)) && view2.getClass().getSimpleName().equals("DecorView") && (objM56169b = C19905aa.m56169b(view2, "mWindow")) != null) {
                                String strM56282c = c19931b.f66847Q.m56282c(iIntValue2);
                                if (C20020ed.m57232b(strM56282c)) {
                                    strM56282c = "Dialog";
                                }
                                c19931b.m56386a((Window) objM56169b, strM56282c);
                            }
                            if (C19994df.f67413u && (viewFindViewById = view2.findViewById(R.id.content)) != null) {
                                c19931b.m56428d(viewFindViewById);
                            }
                        }
                    }
                }
                c19931b.f66842L = arrayList;
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public final long m56444a(long j14) {
        long j15 = j14 - this.f66860c;
        if (j15 > 0) {
            return j15;
        }
        return 0L;
    }

    /* renamed from: c */
    public final int m56453c() {
        WeakReference<Activity> weakReference = this.f66869l;
        if (weakReference == null || weakReference.get() == null) {
            return 0;
        }
        return this.f66869l.get().hashCode();
    }

    /* renamed from: d */
    public final String m56455d() {
        WeakReference<Activity> weakReference = this.f66869l;
        return (weakReference == null || weakReference.get() == null) ? "" : this.f66869l.get().getClass().getSimpleName();
    }

    /* renamed from: f */
    public final boolean m56459f() {
        return this.f66862e;
    }

    /* renamed from: g */
    public final void m56461g() {
        WeakReference<Activity> weakReference;
        Activity activity;
        if (C20014dz.m57169b() || (weakReference = this.f66869l) == null || (activity = weakReference.get()) == null) {
            return;
        }
        int iM56409b = m56409b(activity);
        int i14 = this.f66855Y;
        if (i14 < 0 || i14 == iM56409b) {
            return;
        }
        m56456d((String) null);
    }

    /* renamed from: h */
    public final boolean m56462h() {
        return this.f66855Y <= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0116 A[ADDED_TO_REGION, RETURN] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View m56374a(final android.view.View r17, float r18, float r19, boolean r20, int[] r21, com.quantummetric.instrument.internal.C19931b.c r22) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.quantummetric.instrument.internal.C19931b.m56374a(android.view.View, float, float, boolean, int[], com.quantummetric.instrument.internal.b$c):android.view.View");
    }

    /* renamed from: b */
    private int m56410b(List<View> list) {
        int i14 = -1;
        for (int i15 = 0; i15 < list.size(); i15++) {
            if (this.f66842L.contains(Integer.valueOf(list.get(i15).hashCode()))) {
                i14 = i15;
            }
        }
        return i14;
    }

    /* renamed from: c */
    private static int m56421c(int i14, List<View> list) {
        try {
            List<View> listM56442m = m56442m();
            HashMap map = new HashMap();
            for (View view : listM56442m) {
                Integer numValueOf = Integer.valueOf(view.hashCode());
                Activity activityM57236c = null;
                childAt = null;
                View childAt = null;
                if (((!(view instanceof ViewGroup) || ((ViewGroup) view).getChildCount() <= 0) ? null : ((ViewGroup) view).getChildAt(0)) != null) {
                    if ((view instanceof ViewGroup) && ((ViewGroup) view).getChildCount() > 0) {
                        childAt = ((ViewGroup) view).getChildAt(0);
                    }
                    activityM57236c = C20020ed.m57236c(childAt);
                }
                map.put(numValueOf, activityM57236c != null ? activityM57236c.getClass().getSimpleName() : "");
            }
            String str = (String) map.get(Integer.valueOf(list.get(i14).hashCode()));
            if (C20020ed.m57232b(str) || list.size() <= i14) {
                return -1;
            }
            while (true) {
                i14++;
                if (i14 >= list.size()) {
                    return -1;
                }
                String str2 = (String) map.get(Integer.valueOf(list.get(i14).hashCode()));
                if (!C20020ed.m57232b(str2) && !str.equals(str2)) {
                    return i14;
                }
            }
        } catch (Exception unused) {
            return -1;
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.quantummetric.instrument.internal.b$7] */
    /* renamed from: d */
    private void m56428d(View view) {
        try {
            View.AccessibilityDelegate accessibilityDelegate = (View.AccessibilityDelegate) View.class.getDeclaredMethod("getAccessibilityDelegate", null).invoke(view, null);
            if (!C19903a.m56158a() || m56402a(accessibilityDelegate)) {
                return;
            }
            view.setAccessibilityDelegate(new C19903a(accessibilityDelegate, new d() { // from class: com.quantummetric.instrument.internal.b.7
                @Override // com.quantummetric.instrument.internal.C19931b.d
                /* renamed from: a */
                public final void mo56468a(AccessibilityEvent accessibilityEvent) {
                    try {
                        C19931b.m56392a(C19931b.this, accessibilityEvent);
                    } catch (Throwable unused) {
                    }
                }
            }));
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static boolean m56430e(View view) {
        boolean z14 = view.getBackground() != null;
        return (z14 && (view.getBackground() instanceof ColorDrawable)) ? ((ColorDrawable) view.getBackground()).getColor() != 0 : z14;
    }

    /* renamed from: g */
    private static boolean m56434g(View view) {
        return view.getWidth() >= C20020ed.m57185a() && C20020ed.m57222b((double) (C20020ed.m57221b() - view.getHeight())) < 81;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static String m56411b(View view, String str, boolean z14) throws Resources.NotFoundException {
        String strM57195a = C20020ed.m57195a(view);
        if (!C20020ed.m57232b(strM57195a) && z14) {
            return strM57195a;
        }
        String strM56431f = m56431f(view);
        if (C20020ed.m57232b(strM56431f)) {
            if (C19994df.f67400h && C20020ed.m57230b(view)) {
                strM56431f = m56377a(view, strM57195a);
            }
            if (C20020ed.m57232b(strM56431f)) {
                return !C20020ed.m57232b(str) ? str : view.getClass().getSimpleName();
            }
        }
        return strM56431f;
    }

    /* renamed from: g */
    private boolean m56435g(String str) {
        if (this.f66871n.isEmpty() && this.f66870m.isEmpty()) {
            return false;
        }
        return m56420b(str, "blacklist") && !m56420b(str, "whitelist");
    }

    /* renamed from: d */
    public final void m56456d(String str) {
        if (this.f66857a.m56816b()) {
            if (C20020ed.m57232b(str)) {
                str = this.f66858aa;
                this.f66854X = 0;
            } else {
                this.f66858aa = str;
            }
            WeakReference<Activity> weakReference = this.f66869l;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            m56382a(this.f66869l.get(), str, true);
        }
    }

    /* renamed from: e */
    public final boolean m56458e(String str) {
        return m56408a(str, false);
    }

    /* renamed from: f */
    public final boolean m56460f(String str) {
        return m56408a(str, true);
    }

    /* renamed from: a */
    public static /* synthetic */ C19963cc m56376a(C19963cc c19963cc) {
        C19963cc c19963cc2;
        View view = c19963cc.f67122E.get();
        int i14 = 0;
        while (true) {
            if (i14 < 5) {
                if (!view.isClickable()) {
                    if (!(view.getParent() instanceof View)) {
                        break;
                    }
                    view = (View) view.getParent();
                    i14++;
                } else {
                    if (c19963cc.f67122E.get() == view || (c19963cc2 = C19915ak.m56211a().get(Integer.valueOf(view.hashCode()))) == null || c19963cc2.f67122E.get() == null) {
                        break;
                    }
                    return c19963cc2;
                }
            } else {
                break;
            }
        }
        return c19963cc;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009d  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.util.List<android.view.View> m56423c(java.util.List<android.view.View> r13) {
        /*
            r12 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            com.quantummetric.instrument.internal.b$3 r2 = new com.quantummetric.instrument.internal.b$3
            r2.<init>()
            java.util.Collections.sort(r13, r2)
            int r2 = r13.size()
            r3 = 1
            int r2 = r2 - r3
            r4 = 0
            r5 = 0
            r7 = r4
            r6 = r5
            r8 = r6
        L1d:
            if (r2 < 0) goto Lba
            java.lang.Object r9 = r13.get(r2)
            android.view.View r9 = (android.view.View) r9
            boolean r10 = r9 instanceof android.view.ViewGroup
            if (r10 == 0) goto La0
            if (r9 == 0) goto L39
            r8 = r9
            android.view.ViewGroup r8 = (android.view.ViewGroup) r8
            int r10 = r8.getChildCount()
            if (r10 <= 0) goto L39
            android.view.View r8 = r8.getChildAt(r5)
            goto L3a
        L39:
            r8 = r4
        L3a:
            if (r8 == 0) goto L52
            if (r9 == 0) goto L4c
            r8 = r9
            android.view.ViewGroup r8 = (android.view.ViewGroup) r8
            int r10 = r8.getChildCount()
            if (r10 <= 0) goto L4c
            android.view.View r8 = r8.getChildAt(r5)
            goto L4d
        L4c:
            r8 = r4
        L4d:
            android.app.Activity r8 = com.quantummetric.instrument.internal.C20020ed.m57236c(r8)
            goto L53
        L52:
            r8 = r4
        L53:
            if (r9 == 0) goto L63
            r10 = r9
            android.view.ViewGroup r10 = (android.view.ViewGroup) r10
            int r11 = r10.getChildCount()
            if (r11 <= 0) goto L63
            android.view.View r10 = r10.getChildAt(r5)
            goto L64
        L63:
            r10 = r4
        L64:
            if (r10 == 0) goto L70
            android.content.Context r10 = r10.getContext()
            boolean r10 = r10 instanceof android.app.Activity
            if (r10 == 0) goto L70
            r10 = r3
            goto L71
        L70:
            r10 = r5
        L71:
            if (r10 == 0) goto L78
            java.lang.Boolean r11 = java.lang.Boolean.TRUE
            r1.put(r8, r11)
        L78:
            if (r6 == 0) goto L7c
            if (r8 != r7) goto Lba
        L7c:
            if (r6 != 0) goto L9e
            if (r10 == 0) goto L9d
            if (r8 == 0) goto L9d
            java.lang.Class r6 = r8.getClass()
            java.lang.String r6 = r6.getSimpleName()
            if (r9 == 0) goto L9b
            boolean r7 = m56434g(r9)
            if (r7 == 0) goto L9d
            java.util.List<java.lang.String> r7 = r12.f66883z
            boolean r6 = r7.contains(r6)
            if (r6 == 0) goto L9b
            goto L9d
        L9b:
            r6 = r3
            goto L9e
        L9d:
            r6 = r5
        L9e:
            r7 = r8
            r8 = r10
        La0:
            java.lang.Object r10 = r1.get(r7)
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            if (r8 != 0) goto Lb2
            if (r10 == 0) goto Lb2
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto Lb2
            r10 = r3
            goto Lb3
        Lb2:
            r10 = r5
        Lb3:
            r0.add(r10, r9)
            int r2 = r2 + (-1)
            goto L1d
        Lba:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.quantummetric.instrument.internal.C19931b.m56423c(java.util.List):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String m56377a(android.view.View r8, java.lang.String r9) {
        /*
            boolean r0 = r8 instanceof android.view.ViewGroup
            r1 = 0
            r2 = 0
            if (r0 == 0) goto L36
            r0 = r8
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            int r3 = r0.getChildCount()
            r4 = 3
            if (r3 > r4) goto L36
            r3 = r1
            r4 = r2
        L12:
            int r5 = r0.getChildCount()
            if (r3 >= r5) goto L37
            android.view.View r5 = r0.getChildAt(r3)
            boolean r6 = r5 instanceof android.widget.TextView
            if (r6 == 0) goto L33
            if (r4 == 0) goto L23
            goto L3d
        L23:
            android.widget.TextView r5 = (android.widget.TextView) r5
            java.lang.CharSequence r6 = r5.getText()
            if (r6 == 0) goto L33
            int r6 = r5.length()
            r7 = 1
            if (r6 <= r7) goto L33
            r4 = r5
        L33:
            int r3 = r3 + 1
            goto L12
        L36:
            r4 = r2
        L37:
            if (r4 == 0) goto L3d
            java.lang.String r2 = m56431f(r4)
        L3d:
            boolean r0 = com.quantummetric.instrument.internal.C20020ed.m57232b(r2)
            if (r0 == 0) goto L98
            boolean r0 = com.quantummetric.instrument.internal.C20020ed.m57232b(r9)
            if (r0 != 0) goto L4a
            return r9
        L4a:
            boolean r9 = com.quantummetric.instrument.internal.C19994df.f67404l
            if (r9 == 0) goto L98
            java.util.concurrent.ConcurrentHashMap r9 = com.quantummetric.instrument.internal.C19915ak.m56211a()
            int r8 = r8.hashCode()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.Object r8 = r9.get(r8)
            com.quantummetric.instrument.internal.cc r8 = (com.quantummetric.instrument.internal.C19963cc) r8
            if (r8 == 0) goto L98
            com.quantummetric.instrument.internal.e r8 = r8.f67125H
            if (r8 == 0) goto L98
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            com.quantummetric.instrument.internal.e$a[] r0 = com.quantummetric.instrument.internal.C20015e.a.values()
            int r2 = r0.length
        L70:
            if (r1 >= r2) goto L93
            r3 = r0[r1]
            java.lang.String r3 = r3.name()
            java.lang.String r3 = r8.optString(r3)
            boolean r4 = com.quantummetric.instrument.internal.C20020ed.m57232b(r3)
            if (r4 != 0) goto L90
            int r4 = r9.length()
            if (r4 == 0) goto L8d
            java.lang.String r4 = "."
            r9.append(r4)
        L8d:
            r9.append(r3)
        L90:
            int r1 = r1 + 1
            goto L70
        L93:
            java.lang.String r8 = r9.toString()
            return r8
        L98:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.quantummetric.instrument.internal.C19931b.m56377a(android.view.View, java.lang.String):java.lang.String");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0032  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ void m56413b(android.app.Activity r19, java.lang.String r20, boolean r21) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 439
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.quantummetric.instrument.internal.C19931b.m56413b(android.app.Activity, java.lang.String, boolean):void");
    }

    /* renamed from: c */
    private static void m56424c(View view) {
        if (!(view instanceof ViewGroup)) {
            return;
        }
        int i14 = 0;
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i14 >= viewGroup.getChildCount()) {
                return;
            }
            View childAt = viewGroup.getChildAt(i14);
            if (childAt != null) {
                C19966cf.m56614a(childAt.hashCode());
            }
            i14++;
        }
    }

    /* renamed from: b */
    public final void m56450b(String str) {
        this.f66858aa = str;
    }

    /* renamed from: c */
    public final void m56454c(String str) {
        if (C19911ag.m56197a() || !C19994df.f67401i || this.f66847Q == null) {
            m56456d(str);
            return;
        }
        if (C20014dz.m57168a() && this.f66869l.get() != null) {
            m56396a(this.f66869l.get().getClass().getSimpleName(), str);
        }
        if (C20014dz.m57168a()) {
            return;
        }
        this.f66847Q.m56276a(str);
        this.f66866i = true;
    }

    /* renamed from: b */
    private void m56415b(String str, WeakReference<Activity> weakReference, boolean z14, boolean z15) {
        C20039o c20039o;
        try {
            WeakReference<Activity> weakReference2 = this.f66869l;
            if (weakReference2 != null && weakReference2.get() != null) {
                if (weakReference != null && this.f66869l.get() != weakReference.get()) {
                    this.f66866i = false;
                    return;
                }
                this.f66857a.m56831q().m56921a(str);
                Activity activity = this.f66869l.get();
                if (activity != null) {
                    m56386a(activity.getWindow(), activity.getClass().getSimpleName());
                }
                List<View> listM56423c = m56423c(m56440k());
                if (z14) {
                    m56398a(listM56423c);
                }
                int iM56410b = m56410b(listM56423c);
                boolean zM56417b = true;
                if (!z15 && iM56410b != -1) {
                    if (this.f66842L.size() < listM56423c.size()) {
                        m56381a(iM56410b, listM56423c);
                        zM56417b = false;
                    } else {
                        zM56417b = true ^ m56417b(iM56410b, listM56423c);
                    }
                }
                if (zM56417b) {
                    if (this.f66847Q != null && this.f66842L.size() > 0) {
                        this.f66847Q.m56283c();
                    }
                    m56400a(listM56423c, str);
                } else if (C20029j.f67880c && (c20039o = this.f66845O) != null) {
                    c20039o.m57388b();
                }
                if (!z14 && this.f66862e) {
                    C19915ak c19915ak = this.f66847Q;
                    Activity activity2 = this.f66869l.get();
                    View viewFindViewById = activity2.findViewById(R.id.content);
                    if (viewFindViewById == null) {
                        viewFindViewById = activity2.getWindow().getDecorView().findViewById(R.id.content);
                    }
                    c19915ak.m56281b(viewFindViewById);
                    Iterator<View> it = listM56423c.iterator();
                    while (it.hasNext()) {
                        this.f66847Q.m56271a(it.next());
                    }
                }
            }
        } catch (Exception unused) {
        }
        this.f66866i = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m56426c(String str, WeakReference weakReference, boolean z14, boolean z15) {
        m56415b(str, (WeakReference<Activity>) weakReference, z14, z15);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m56416b(final List<AbstractC19923as> list, final String str) {
        WindowCallbackC19917am.m56305b();
        final boolean z14 = this.f66856Z;
        final boolean z15 = this.f66864g;
        final int i14 = this.f66855Y;
        if (z14) {
            this.f66856Z = false;
        }
        if (z15) {
            this.f66864g = false;
        }
        C19911ag.m56199b(new Runnable() { // from class: com.quantummetric.instrument.internal.b.6
            /* JADX WARN: Removed duplicated region for block: B:35:0x00d6  */
            /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    r6 = this;
                    java.util.ArrayList r0 = new java.util.ArrayList
                    r0.<init>()
                    java.util.ArrayList r1 = new java.util.ArrayList
                    r1.<init>()
                    com.quantummetric.instrument.internal.dm r2 = new com.quantummetric.instrument.internal.dm
                    r3 = 500(0x1f4, float:7.0E-43)
                    r2.<init>(r3)
                    java.lang.String r3 = r2
                    r2.m57025b(r3)
                    com.quantummetric.instrument.internal.C19995dg.m56897b()
                    java.util.List r3 = r3
                    java.util.Iterator r3 = r3.iterator()
                L1f:
                    boolean r4 = r3.hasNext()
                    if (r4 == 0) goto L42
                    java.lang.Object r4 = r3.next()
                    com.quantummetric.instrument.internal.as r4 = (com.quantummetric.instrument.internal.AbstractC19923as) r4
                    if (r4 == 0) goto L1f
                    com.quantummetric.instrument.internal.cg r5 = new com.quantummetric.instrument.internal.cg
                    r5.<init>(r4)
                    r5.m56637a(r2)
                    java.util.List<com.quantummetric.instrument.internal.bz> r4 = r5.f67138a
                    r0.addAll(r4)
                    java.util.List<java.lang.String> r4 = r5.f67139b
                    if (r4 == 0) goto L1f
                    r1.addAll(r4)
                    goto L1f
                L42:
                    java.lang.String r3 = "<div style=\"display:none;\" id=\"Cache\"></div>"
                    r2.m57008a(r3)
                    java.lang.String r3 = "</body>"
                    r2.m57008a(r3)
                    java.lang.String r3 = "</html>"
                    r2.m57008a(r3)
                    com.quantummetric.instrument.internal.b r3 = com.quantummetric.instrument.internal.C19931b.this
                    java.lang.ref.WeakReference r3 = com.quantummetric.instrument.internal.C19931b.m56380a(r3)
                    java.lang.Object r3 = r3.get()
                    if (r3 == 0) goto Le0
                    boolean r3 = r2.m57022a()
                    if (r3 != 0) goto Le0
                    com.quantummetric.instrument.internal.b r3 = com.quantummetric.instrument.internal.C19931b.this
                    java.lang.String r3 = com.quantummetric.instrument.internal.C19931b.m56412b(r3)
                    boolean r3 = com.quantummetric.instrument.internal.C20020ed.m57232b(r3)
                    java.lang.String r4 = ""
                    if (r3 == 0) goto L73
                    r3 = r4
                    goto L7d
                L73:
                    com.quantummetric.instrument.internal.b r3 = com.quantummetric.instrument.internal.C19931b.this
                    java.lang.String r3 = com.quantummetric.instrument.internal.C19931b.m56412b(r3)
                    java.lang.String r3 = com.quantummetric.instrument.internal.C20020ed.m57260j(r3)
                L7d:
                    java.lang.String r5 = r2
                    java.lang.String r2 = r2.toString()
                    com.quantummetric.instrument.QuantumMetric.sendPageEvent(r5, r2, r3)
                    com.quantummetric.instrument.internal.C19989da.m56865a(r1)
                    boolean r1 = r4
                    r2 = 0
                    r3 = 0
                    if (r1 == 0) goto L96
                    r1 = -21
                    com.quantummetric.instrument.internal.dc[] r5 = new com.quantummetric.instrument.internal.C19991dc[r3]
                    com.quantummetric.instrument.internal.C20012dx.m57161a(r1, r4, r2, r5)
                L96:
                    boolean r1 = r5
                    if (r1 == 0) goto Lad
                    int r1 = r6
                    java.lang.String r1 = java.lang.Integer.toString(r1)
                    com.quantummetric.instrument.internal.dc[] r3 = new com.quantummetric.instrument.internal.C19991dc[r3]
                    r4 = -41
                    com.quantummetric.instrument.internal.C20012dx.m57161a(r4, r1, r2, r3)
                    int r1 = r6
                La9:
                    com.quantummetric.instrument.internal.C19989da.m56867b(r1)
                    goto Lb2
                Lad:
                    int r1 = r6
                    if (r1 <= 0) goto Lb2
                    goto La9
                Lb2:
                    boolean r1 = com.quantummetric.instrument.internal.C20029j.f67880c
                    if (r1 == 0) goto Lc7
                    com.quantummetric.instrument.internal.b r1 = com.quantummetric.instrument.internal.C19931b.this
                    com.quantummetric.instrument.internal.o r1 = com.quantummetric.instrument.internal.C19931b.m56422c(r1)
                    if (r1 == 0) goto Lc7
                    com.quantummetric.instrument.internal.b r1 = com.quantummetric.instrument.internal.C19931b.this
                    com.quantummetric.instrument.internal.o r1 = com.quantummetric.instrument.internal.C19931b.m56422c(r1)
                    r1.m57388b()
                Lc7:
                    com.quantummetric.instrument.internal.b r1 = com.quantummetric.instrument.internal.C19931b.this
                    java.lang.String r2 = r2
                    com.quantummetric.instrument.internal.C19931b.m56379a(r1, r2)
                    com.quantummetric.instrument.internal.b r1 = com.quantummetric.instrument.internal.C19931b.this
                    com.quantummetric.instrument.internal.ak r1 = com.quantummetric.instrument.internal.C19931b.m56427d(r1)
                    if (r1 == 0) goto Le0
                    com.quantummetric.instrument.internal.b r6 = com.quantummetric.instrument.internal.C19931b.this
                    com.quantummetric.instrument.internal.ak r6 = com.quantummetric.instrument.internal.C19931b.m56427d(r6)
                    r1 = 1
                    r6.m56278a(r0, r1)
                Le0:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.quantummetric.instrument.internal.C19931b.AnonymousClass6.run():void");
            }
        });
    }

    /* renamed from: a */
    private void m56381a(int i14, List<View> list) {
        int i15 = i14 + 1;
        if (i15 < list.size()) {
            while (i15 < list.size()) {
                View view = list.get(i15);
                if (view != null) {
                    this.f66842L.add(Integer.valueOf(view.hashCode()));
                    C19989da.m56849a(view, "<BODY", i15, this.f66847Q.new AnonymousClass12());
                    this.f66847Q.m56271a(view);
                }
                i15++;
            }
            Activity activity = this.f66869l.get();
            if (activity != null) {
                C20012dx.m57161a(-35, activity.getClass().getSimpleName(), null, new C19991dc[0]);
            }
        }
    }

    /* renamed from: b */
    public final void m56451b(String... strArr) {
        this.f66876s = true;
        this.f66875r.clear();
        this.f66875r.addAll(Arrays.asList(strArr));
        C19989da.m56878e("all_Fr " + Arrays.toString(strArr));
    }

    /* renamed from: a */
    private void m56382a(final Activity activity, final String str, final boolean z14) {
        if (activity != null) {
            try {
                m56396a(activity.getClass().getSimpleName(), str);
                if (!C20014dz.m57169b()) {
                    this.f66867j = !this.f66857a.m56830p().m57398b(str) && m56435g(str);
                }
                C19911ag.m56200c(new Runnable() { // from class: com.quantummetric.instrument.internal.e0
                    @Override // java.lang.Runnable
                    public final void run() throws Resources.NotFoundException {
                        this.f67762d.m56413b(activity, str, z14);
                    }
                });
            } catch (Throwable unused) {
                this.f66866i = false;
            }
        }
    }

    /* renamed from: b */
    public final boolean m56452b() {
        return this.f66866i || this.f66867j;
    }

    /* renamed from: b */
    private boolean m56417b(int i14, List<View> list) {
        int i15;
        if (i14 == this.f66842L.size() - 1) {
            Activity activity = this.f66869l.get();
            View viewFindViewById = activity.findViewById(R.id.content);
            if (viewFindViewById == null) {
                viewFindViewById = activity.getWindow().getDecorView().findViewById(R.id.content);
            }
            if (viewFindViewById != null) {
                int iIndexOf = this.f66842L.indexOf(Integer.valueOf(C20020ed.m57250f(viewFindViewById)));
                if (iIndexOf < i14) {
                    i14 = m56421c(iIndexOf, list) - 1;
                }
            }
        }
        if (i14 < 0 || (i15 = i14 + 1) >= this.f66842L.size()) {
            return false;
        }
        while (i15 != this.f66842L.size()) {
            final int size = this.f66842L.size() - 1;
            Integer numRemove = this.f66842L.remove(size);
            numRemove.intValue();
            if (this.f66844N.containsKey(numRemove)) {
                this.f66847Q.m56277a(this.f66844N.get(numRemove));
            }
            C19911ag.m56199b(new Runnable() { // from class: com.quantummetric.instrument.internal.b.4
                @Override // java.lang.Runnable
                public final void run() {
                    C19989da.m56853a(size);
                }
            });
        }
        return true;
    }

    /* renamed from: a */
    public final void m56445a(View view) {
        C19915ak c19915ak = this.f66847Q;
        if (c19915ak != null) {
            c19915ak.m56272a(view, true);
        }
        C19911ag.m56200c(new Runnable() { // from class: com.quantummetric.instrument.internal.b.11
            @Override // java.lang.Runnable
            public final void run() {
                C19931b.m56439j(C19931b.this);
            }
        });
    }

    /* renamed from: a */
    private void m56383a(View view, AbstractC19923as abstractC19923as) {
        try {
            if (this.f66847Q == null || !(abstractC19923as instanceof C19934bb)) {
                return;
            }
            AbstractC19924at abstractC19924at = abstractC19923as.f66776e;
            if (abstractC19924at instanceof C19952bt) {
                C19952bt c19952bt = (C19952bt) abstractC19924at;
                if (c19952bt.f67056p) {
                    return;
                }
                boolean z14 = false;
                Activity activityM57236c = null;
                childAt = null;
                View childAt = null;
                if (((!(view instanceof ViewGroup) || ((ViewGroup) view).getChildCount() <= 0) ? null : ((ViewGroup) view).getChildAt(0)) != null) {
                    if ((view instanceof ViewGroup) && ((ViewGroup) view).getChildCount() > 0) {
                        childAt = ((ViewGroup) view).getChildAt(0);
                    }
                    activityM57236c = C20020ed.m57236c(childAt);
                }
                String simpleName = activityM57236c != null ? activityM57236c.getClass().getSimpleName() : "";
                if (view != null && (!m56434g(view) || this.f66883z.contains(simpleName))) {
                    z14 = true;
                }
                c19952bt.f67056p = z14;
                if (z14) {
                    view.removeOnAttachStateChangeListener(this.f66846P);
                    view.addOnAttachStateChangeListener(this.f66846P);
                    this.f66847Q.m56274a(c19952bt);
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m56384a(View view, String str, int i14, int i15) throws Resources.NotFoundException {
        if (view.getParent() instanceof View) {
            String strM56411b = m56411b(view, (String) null, false);
            long jCurrentTimeMillis = System.currentTimeMillis();
            C20006dr c20006dr = new C20006dr();
            c20006dr.put("t", "H");
            c20006dr.put("n", strM56411b);
            c20006dr.put("PP", C20027i.m57315a((View) view.getParent()));
            c20006dr.put("P", C20027i.m57315a(view));
            c20006dr.put("ev", str);
            c20006dr.put("x", Integer.valueOf(i14));
            c20006dr.put("y", Integer.valueOf(i15));
            long j14 = jCurrentTimeMillis - this.f66860c;
            if (j14 <= 0) {
                j14 = 0;
            }
            c20006dr.put("tc", Long.valueOf(j14));
            c20006dr.put("ts", Long.valueOf(jCurrentTimeMillis));
            if (this.f66857a.m56816b()) {
                this.f66857a.m56819e().m57138a("qc", c20006dr);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static boolean m56419b(View view, float f14, float f15, int[] iArr) {
        view.getLocationOnScreen(iArr);
        int i14 = iArr[0];
        return ((float) i14) < f14 && ((float) iArr[1]) < f15 && f14 < ((float) (i14 + view.getWidth())) && f15 < ((float) (iArr[1] + view.getHeight()));
    }

    /* renamed from: a */
    private void m56385a(Window window) {
        View decorView = window != null ? window.getDecorView() : null;
        HashSet hashSet = new HashSet();
        for (Map.Entry<f, WeakReference<View>> entry : this.f66849S.entrySet()) {
            if (entry.getValue() == null || entry.getValue().get() == null || entry.getValue().get() == decorView) {
                hashSet.add(entry.getKey());
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            this.f66849S.remove((f) it.next());
        }
    }

    /* renamed from: b */
    private boolean m56420b(String str, String str2) {
        List<String> list;
        str2.getClass();
        switch (str2) {
            case "whitelist":
                list = this.f66871n;
                break;
            case "pause":
                list = this.f66873p;
                break;
            case "blacklist":
                list = this.f66870m;
                break;
            default:
                list = this.f66877t;
                break;
        }
        return !C20020ed.m57232b(str) && C20020ed.m57216a(str, list);
    }

    /* renamed from: a */
    private void m56386a(Window window, String str) {
        if (window == null || this.f66882y.contains(str) || m56405a(window.getCallback())) {
            return;
        }
        AnonymousClass9 anonymousClass9 = new AnonymousClass9(str);
        this.f66849S.put(anonymousClass9, new WeakReference<>(window.getDecorView()));
        window.setCallback(new WindowCallbackC19917am(window, anonymousClass9));
    }

    /* renamed from: a */
    private void m56387a(FragmentManager fragmentManager) {
        for (Fragment fragment : fragmentManager.m18090D0()) {
            View view = fragment.getView();
            if (view != null) {
                C20039o.a aVar = new C20039o.a(fragment, view);
                C19966cf.m56615a(aVar.f67980d, aVar.f67978b);
                if (m56407a(aVar)) {
                    C19966cf.m56614a(aVar.f67980d);
                }
            }
            m56387a(fragment.getChildFragmentManager());
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m56388a(C19931b c19931b, Activity activity) {
        if (activity != null) {
            c19931b.m56386a(activity.getWindow(), activity.getClass().getSimpleName());
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m56390a(C19931b c19931b, View view, String str, float f14, float f15) throws Resources.NotFoundException {
        view.getLocationOnScreen(new int[]{0, 0});
        c19931b.m56384a(view, str, (int) (((f14 - r1[0]) / view.getWidth()) * 100.0f), (int) (((f15 - r1[1]) / view.getHeight()) * 100.0f));
    }

    /* renamed from: a */
    public static /* synthetic */ void m56391a(C19931b c19931b, View view, String str, String str2, boolean z14) throws Resources.NotFoundException {
        View view2;
        C19915ak c19915ak;
        String strM56866b = C19989da.m56866b(view);
        String simpleName = view.getClass().getSimpleName();
        String strM57195a = C20020ed.m57195a(view);
        if (!z14) {
            if (C20020ed.m57230b(view)) {
                view2 = view;
                c19931b.f66857a.m56831q().m56920a(view2, simpleName, strM57195a, simpleName, null, true);
            }
            C19989da.m56870b(strM56866b, str, str2);
            c19931b.f66857a.m56831q().m56920a(view2, str, strM57195a, simpleName, null, false);
            if (C19946bn.m56523a(view2) || (c19915ak = c19931b.f66847Q) == null) {
            }
            c19915ak.m56284c(view2);
            return;
        }
        boolean zContains = c19931b.f66840J.contains(str);
        if (!zContains && c19931b.f66839I.size() > 0) {
            View view3 = view;
            for (int i14 = 0; i14 < 6 && view3 != null; i14++) {
                String strM57195a2 = C20020ed.m57195a(view3);
                if (!C20020ed.m57232b(strM57195a2)) {
                    zContains = c19931b.f66839I.contains(strM57195a2);
                }
                if (zContains || !(view3.getParent() instanceof View)) {
                    break;
                }
                view3 = (View) view3.getParent();
            }
        }
        if (!zContains) {
            C19989da.m56868b(str);
            if (c19931b.f66857a.m56816b()) {
                c19931b.f66857a.m56824j().m57363a(view);
            }
        }
        view2 = view;
        C19989da.m56870b(strM56866b, str, str2);
        c19931b.f66857a.m56831q().m56920a(view2, str, strM57195a, simpleName, null, false);
        if (C19946bn.m56523a(view2)) {
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m56392a(C19931b c19931b, AccessibilityEvent accessibilityEvent) {
        final ArrayList arrayList = new ArrayList(accessibilityEvent.getText());
        final String string = accessibilityEvent.getContentDescription() != null ? accessibilityEvent.getContentDescription().toString() : "";
        final String string2 = accessibilityEvent.getClassName() != null ? accessibilityEvent.getClassName().toString() : "";
        C19911ag.m56199b(new Runnable() { // from class: com.quantummetric.instrument.internal.b.8
            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                int iM57189a = arrayList.size() > 0 ? C20020ed.m57189a((CharSequence) arrayList.get(0)) : 0;
                C19963cc c19963ccM56208a = iM57189a != 0 ? C19915ak.m56208a(iM57189a) : null;
                if (c19963ccM56208a == null || c19963ccM56208a.f67122E.get() == null) {
                    String str = !C20020ed.m57232b(string) ? string : string2;
                    if (C20020ed.m57232b(str)) {
                        return;
                    }
                    C19989da.m56870b("", str, "");
                    return;
                }
                if (!C19994df.f67400h || !C20020ed.m57230b(c19963ccM56208a.f67122E.get())) {
                    c19963ccM56208a = C19931b.m56376a(c19963ccM56208a);
                }
                View view = c19963ccM56208a.f67122E.get();
                String strM56411b = C19931b.m56411b(view, string, false);
                String strM57322b = C20027i.m57322b(view);
                C19931b.m56391a(C19931b.this, view, strM56411b, strM57322b, false);
                C19931b.this.m56384a(view, strM57322b, 50, 50);
            }
        });
    }

    /* renamed from: a */
    public static /* synthetic */ void m56393a(C19931b c19931b, C20039o.a aVar) {
        C19966cf.m56615a(aVar.f67980d, aVar.f67978b);
        if (c19931b.m56407a(aVar)) {
            C19966cf.m56614a(aVar.f67980d);
        }
    }

    /* renamed from: a */
    public final void m56446a(String str) {
        this.f66870m.add(str);
    }

    /* renamed from: a */
    private void m56396a(String str, String str2) {
        if (this.f66877t.isEmpty() && this.f66873p.isEmpty()) {
            return;
        }
        boolean z14 = m56420b(str, "resume") || m56420b(str2, "resume");
        boolean z15 = m56420b(str, "pause") || m56420b(str2, "pause");
        if (this.f66874q && z15) {
            C20014dz.m57167a(true);
        } else if (z14) {
            C20014dz.m57167a(false);
        } else if (z15) {
            C20014dz.m57167a(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m56397a(final String str, final WeakReference<Activity> weakReference, final boolean z14, final boolean z15) {
        if (this.f66879v.isEmpty() || !C20020ed.m57216a(str, this.f66879v)) {
            m56415b(str, weakReference, z14, z15);
        } else {
            C19911ag.m56198b(new Runnable() { // from class: com.quantummetric.instrument.internal.d0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f67346d.m56426c(str, weakReference, z14, z15);
                }
            }, this.f66880w);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x027d  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m56447a(java.lang.ref.WeakReference<android.app.Activity> r18, com.quantummetric.instrument.internal.C19931b.a r19) {
        /*
            Method dump skipped, instructions count: 644
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.quantummetric.instrument.internal.C19931b.m56447a(java.lang.ref.WeakReference, com.quantummetric.instrument.internal.dw$1$1$1):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void m56398a(java.util.List<android.view.View> r3) {
        /*
            java.util.Iterator r3 = r3.iterator()
        L4:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L33
            java.lang.Object r0 = r3.next()
            android.view.View r0 = (android.view.View) r0
            boolean r1 = r0 instanceof android.view.ViewGroup
            if (r1 == 0) goto L23
            r1 = r0
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            int r2 = r1.getChildCount()
            if (r2 <= 0) goto L23
            r2 = 0
            android.view.View r1 = r1.getChildAt(r2)
            goto L24
        L23:
            r1 = 0
        L24:
            if (r1 == 0) goto L2f
            android.content.Context r1 = r1.getContext()
            boolean r1 = r1 instanceof android.app.Activity
            if (r1 == 0) goto L2f
            goto L4
        L2f:
            m56424c(r0)
            goto L4
        L33:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.quantummetric.instrument.internal.C19931b.m56398a(java.util.List):void");
    }

    /* renamed from: a */
    private void m56399a(List<Integer> list, View view) {
        if (view != null) {
            try {
                list.add(Integer.valueOf(view.hashCode()));
                if (view instanceof ViewGroup) {
                    for (int i14 = 0; i14 < ((ViewGroup) view).getChildCount(); i14++) {
                        m56399a(list, ((ViewGroup) view).getChildAt(i14));
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    private void m56400a(List<View> list, final String str) {
        final ArrayList arrayList = new ArrayList();
        this.f66842L.clear();
        this.f66844N.clear();
        if (!this.f66862e) {
            m56416b(arrayList, str);
            return;
        }
        C19981cu c19981cu = new C19981cu(C19984cx.m56770d(), new InterfaceC19913ai() { // from class: com.quantummetric.instrument.internal.b.5
            @Override // com.quantummetric.instrument.internal.InterfaceC19913ai
            /* renamed from: a */
            public final void mo56202a() {
                C19931b.this.m56416b((List<AbstractC19923as>) arrayList, str);
            }
        });
        boolean z14 = list.size() == 1;
        Iterator<View> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            View next = it.next();
            if (this.f66867j) {
                arrayList.add(C19966cf.m56623b(next));
                break;
            }
            this.f66842L.add(Integer.valueOf(next.hashCode()));
            AbstractC19923as abstractC19923asM56606a = C19966cf.m56606a(next, c19981cu);
            if (z14 && (abstractC19923asM56606a instanceof C19934bb)) {
                AbstractC19924at abstractC19924at = ((C19934bb) abstractC19923asM56606a).f66776e;
                if (abstractC19924at instanceof C19952bt) {
                    ((C19952bt) abstractC19924at).f67056p = false;
                }
            }
            arrayList.add(abstractC19923asM56606a);
            m56383a(next, abstractC19923asM56606a);
        }
        c19981cu.m56724a();
    }

    /* renamed from: a */
    public final void m56448a(String... strArr) {
        this.f66872o = true;
        this.f66877t.clear();
        this.f66877t.addAll(Arrays.asList(strArr));
        this.f66873p.clear();
        this.f66873p.add(".*?");
        this.f66874q = false;
    }

    /* renamed from: a */
    public final boolean m56449a() {
        return this.f66865h;
    }

    /* renamed from: a */
    private static boolean m56401a(Activity activity) {
        try {
            if (activity instanceof ComponentActivity) {
                return ((ComponentActivity) activity).getLifecycle().getState().m18755b(AbstractC4126q.b.STARTED);
            }
            return true;
        } catch (Throwable unused) {
            return true;
        }
    }

    /* renamed from: a */
    private boolean m56402a(View.AccessibilityDelegate accessibilityDelegate) {
        boolean z14 = accessibilityDelegate instanceof C19903a;
        if (!z14 && accessibilityDelegate != null) {
            try {
                for (Field field : accessibilityDelegate.getClass().getDeclaredFields()) {
                    if (field.getType() == View.AccessibilityDelegate.class) {
                        field.setAccessible(true);
                        return m56402a((View.AccessibilityDelegate) field.get(accessibilityDelegate));
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return z14;
    }

    /* renamed from: a */
    private static boolean m56404a(View view, List<String> list, List<String> list2) {
        if (list.size() <= 0 || !list.contains(C20020ed.m57195a(view))) {
            return list2.size() > 0 && list2.contains(view.getClass().getSimpleName());
        }
        return true;
    }

    /* renamed from: a */
    private boolean m56405a(Window.Callback callback) throws SecurityException {
        boolean z14 = callback instanceof WindowCallbackC19917am;
        if (callback != null && !z14) {
            try {
                for (Field field : callback.getClass().getDeclaredFields()) {
                    if (field.getType() == Window.Callback.class) {
                        field.setAccessible(true);
                        return m56405a((Window.Callback) field.get(callback));
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return z14;
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m56406a(C19931b c19931b, View view) {
        C19963cc c19963cc = C19915ak.m56211a().get(Integer.valueOf(view.hashCode()));
        if (c19931b.f66875r.isEmpty()) {
            return true;
        }
        return (c19963cc == null || c19963cc.f66804g) ? false : true;
    }

    /* renamed from: a */
    private boolean m56407a(C20039o.a aVar) {
        if (m56420b(aVar.f67978b, "blacklist")) {
            return true;
        }
        Class<?> cls = aVar.f67977a;
        return (this.f66875r.isEmpty() || this.f66875r.contains(cls.getSimpleName()) || cls.getName().startsWith("androidx")) ? false : true;
    }

    /* renamed from: a */
    private boolean m56408a(String str, boolean z14) {
        if (C20020ed.m57232b(str)) {
            return false;
        }
        String strM56455d = m56455d();
        String str2 = this.f66858aa;
        if (str2 == null) {
            str2 = "";
        }
        return z14 ? C20020ed.m57214a(strM56455d, str) || C20020ed.m57214a(str2, str) : strM56455d.equals(str) || str2.equals(str);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
