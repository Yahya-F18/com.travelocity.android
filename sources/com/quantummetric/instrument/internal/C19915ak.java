package com.quantummetric.instrument.internal;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.CheckedTextView;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.quantummetric.instrument.internal.C19911ag;
import com.quantummetric.instrument.internal.C20021f;
import com.quantummetric.instrument.internal.C20039o;
import com.quantummetric.instrument.internal.C20044t;
import com.quantummetric.instrument.internal.C20046v;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* renamed from: com.quantummetric.instrument.internal.ak */
/* loaded from: classes11.dex */
public final class C19915ak {

    /* renamed from: a */
    public static boolean f66583a = false;

    /* renamed from: b */
    public static boolean f66584b = false;

    /* renamed from: d */
    private static int f66586d = 1000;

    /* renamed from: e */
    private static int f66587e = 0;

    /* renamed from: f */
    private static C19907ac f66588f = null;

    /* renamed from: s */
    private static AnonymousClass1 f66589s = null;

    /* renamed from: v */
    private static int f66590v = 5000;

    /* renamed from: A */
    private int f66591A;

    /* renamed from: B */
    private boolean f66592B;

    /* renamed from: C */
    private boolean f66593C;

    /* renamed from: D */
    private int f66594D;

    /* renamed from: E */
    private boolean f66595E;

    /* renamed from: I */
    private List<String> f66598I;

    /* renamed from: J */
    private boolean f66599J;

    /* renamed from: K */
    private volatile String f66600K;

    /* renamed from: L */
    private C19911ag.a f66601L;

    /* renamed from: g */
    private final C20046v f66602g;

    /* renamed from: h */
    private final C20021f f66603h;

    /* renamed from: i */
    private final C19931b f66604i;

    /* renamed from: j */
    private final C20040p f66605j;

    /* renamed from: k */
    private AnonymousClass35 f66606k;

    /* renamed from: l */
    private AnonymousClass5 f66607l;

    /* renamed from: m */
    private c f66608m;

    /* renamed from: n */
    private b f66609n;

    /* renamed from: r */
    private Timer f66613r;

    /* renamed from: y */
    private List<String> f66618y;

    /* renamed from: z */
    private List<String> f66619z;

    /* renamed from: c */
    public static ConcurrentHashMap<Integer, C19963cc> f66585c = new ConcurrentHashMap<>();

    /* renamed from: G */
    private static Map<Integer, C19963cc> f66582G = new HashMap();

    /* renamed from: w */
    private HashSet<Integer> f66616w = new HashSet<>();

    /* renamed from: x */
    private HashSet<Integer> f66617x = new HashSet<>();

    /* renamed from: F */
    private HashSet<C20039o.a> f66596F = new HashSet<>();

    /* renamed from: q */
    private Set<C19963cc> f66612q = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: o */
    private HashSet<Integer> f66610o = new HashSet<>();

    /* renamed from: p */
    private HashSet<Integer> f66611p = new HashSet<>();

    /* renamed from: H */
    private final Set<Integer> f66597H = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: t */
    private List<String> f66614t = new ArrayList();

    /* renamed from: u */
    private List<String> f66615u = new ArrayList();

    /* renamed from: com.quantummetric.instrument.internal.ak$12, reason: invalid class name */
    public class AnonymousClass12 implements InterfaceC20018eb<C19967cg> {
        public AnonymousClass12() {
        }

        @Override // com.quantummetric.instrument.internal.InterfaceC20018eb
        /* renamed from: a */
        public final /* bridge */ /* synthetic */ void mo56291a(C19967cg c19967cg) {
            C19915ak.this.m56278a(c19967cg.f67138a, false);
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.ak$2, reason: invalid class name */
    public class AnonymousClass2 implements Runnable {

        /* renamed from: a */
        private /* synthetic */ WeakReference f66647a;

        /* renamed from: b */
        private /* synthetic */ int f66648b;

        /* renamed from: c */
        private /* synthetic */ boolean f66649c;

        /* renamed from: d */
        private /* synthetic */ int f66650d;

        public AnonymousClass2(WeakReference weakReference, int i14, boolean z14, int i15) {
            this.f66647a = weakReference;
            this.f66648b = i14;
            this.f66649c = z14;
            this.f66650d = i15;
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void run() {
            /*
                r6 = this;
                java.lang.ref.WeakReference r0 = r6.f66647a
                java.lang.Object r0 = r0.get()
                android.view.View r0 = (android.view.View) r0
                if (r0 == 0) goto L78
                android.graphics.drawable.Drawable r1 = com.quantummetric.instrument.internal.C19915ak.m56256f(r0)
                boolean r2 = r1 instanceof android.graphics.drawable.AnimatedStateListDrawable
                r3 = 0
                if (r2 == 0) goto L22
                android.graphics.drawable.Drawable r1 = r1.getCurrent()
                boolean r2 = r1 instanceof android.graphics.drawable.AnimatedVectorDrawable
                if (r2 == 0) goto L22
                android.graphics.drawable.AnimatedVectorDrawable r1 = (android.graphics.drawable.AnimatedVectorDrawable) r1
                boolean r1 = r1.isRunning()
                goto L23
            L22:
                r1 = r3
            L23:
                boolean r2 = com.quantummetric.instrument.internal.C20029j.m57354j(r0)
                r4 = 4
                r5 = 1
                if (r2 == 0) goto L38
                boolean r2 = com.quantummetric.instrument.internal.C20020ed.m57245d(r0)
                if (r2 != 0) goto L38
                int r1 = r6.f66648b
                if (r1 > r4) goto L37
                r1 = r5
                goto L38
            L37:
                r1 = r3
            L38:
                if (r1 == 0) goto L4b
                int r0 = r6.f66648b
                if (r0 > r4) goto L78
                com.quantummetric.instrument.internal.ak r1 = com.quantummetric.instrument.internal.C19915ak.this
                java.lang.ref.WeakReference r2 = r6.f66647a
                int r0 = r0 + r5
                boolean r3 = r6.f66649c
                int r6 = r6.f66650d
                com.quantummetric.instrument.internal.C19915ak.m56227a(r1, r2, r0, r3, r6)
                return
            L4b:
                boolean r1 = r6.f66649c
                if (r1 == 0) goto L73
                android.view.ViewParent r1 = r0.getParent()
                boolean r1 = r1 instanceof android.widget.RadioGroup
                if (r1 == 0) goto L73
                android.view.ViewParent r0 = r0.getParent()
                android.widget.RadioGroup r0 = (android.widget.RadioGroup) r0
            L5d:
                int r1 = r0.getChildCount()
                if (r3 >= r1) goto L78
                android.view.View r1 = r0.getChildAt(r3)
                boolean r2 = r1 instanceof android.widget.RadioButton
                if (r2 == 0) goto L70
                com.quantummetric.instrument.internal.ak r2 = com.quantummetric.instrument.internal.C19915ak.this
                com.quantummetric.instrument.internal.C19915ak.m56244c(r2, r1)
            L70:
                int r3 = r3 + 1
                goto L5d
            L73:
                com.quantummetric.instrument.internal.ak r6 = com.quantummetric.instrument.internal.C19915ak.this
                com.quantummetric.instrument.internal.C19915ak.m56244c(r6, r0)
            L78:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.quantummetric.instrument.internal.C19915ak.AnonymousClass2.run():void");
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.ak$21, reason: invalid class name */
    public class AnonymousClass21 implements Runnable {

        /* renamed from: a */
        private /* synthetic */ WeakReference f66654a;

        public AnonymousClass21(WeakReference weakReference) {
            this.f66654a = weakReference;
        }

        @Override // java.lang.Runnable
        public final void run() throws Resources.NotFoundException {
            C19954bv c19954bv = (C19954bv) this.f66654a.get();
            if (c19954bv == null || !(c19954bv.f67122E.get() instanceof ProgressBar)) {
                return;
            }
            ProgressBar progressBar = (ProgressBar) c19954bv.f67122E.get();
            if (c19954bv.m56556a(progressBar.getIndeterminateDrawable())) {
                String strM57195a = C20020ed.m57195a((View) progressBar);
                if (C20020ed.m57232b(strM57195a)) {
                    strM57195a = progressBar.getClass().getSimpleName();
                }
                if (C19954bv.m56555a(strM57195a)) {
                    return;
                }
                C20012dx.m57161a(-22, strM57195a + ": Load exceeded " + C19938bf.f66959C + " seconds", null, new C19991dc[0]);
            }
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.ak$29, reason: invalid class name */
    public class AnonymousClass29 implements Runnable {
        public AnonymousClass29() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            String str = C19915ak.this.f66600K;
            C19915ak.this.f66600K = "";
            C19915ak.this.f66604i.m56456d(str);
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.ak$a */
    public class a implements Runnable {

        /* renamed from: a */
        boolean f66733a = false;

        /* renamed from: b */
        private final WeakReference<C19953bu> f66734b;

        /* renamed from: c */
        private float f66735c;

        public a(C19953bu c19953bu, float f14) {
            this.f66734b = new WeakReference<>(c19953bu);
            this.f66735c = f14;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C19953bu c19953bu = this.f66734b.get();
            if (c19953bu != null && (c19953bu.f67122E.get() instanceof ImageView)) {
                Drawable drawable = ((ImageView) c19953bu.f67122E.get()).getDrawable();
                if (C20029j.m57332b(drawable)) {
                    DrawerArrowDrawable drawerArrowDrawable = (DrawerArrowDrawable) drawable;
                    if (this.f66735c != drawerArrowDrawable.m5147a()) {
                        this.f66735c = drawerArrowDrawable.m5147a();
                        C19915ak.m56221a(C19915ak.this, (ImageView) c19953bu.f67122E.get(), c19953bu);
                    }
                }
            }
            this.f66733a = false;
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.ak$b */
    public class b implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: b */
        private List<WeakReference<C19963cc>> f66738b = new CopyOnWriteArrayList();

        public b() {
        }

        /* renamed from: a */
        public final void m56293a(final C19952bt c19952bt) {
            if (c19952bt == null || c19952bt.f67122E.get() == null) {
                return;
            }
            Iterator<WeakReference<C19963cc>> it = this.f66738b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    View view = c19952bt.f67122E.get();
                    view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    view.getViewTreeObserver().addOnGlobalLayoutListener(this);
                    this.f66738b.add(new WeakReference<>(c19952bt));
                    break;
                }
                WeakReference<C19963cc> next = it.next();
                if (next.get() != null && next.get().f67122E.get() == c19952bt.f67122E.get()) {
                    break;
                }
            }
            if (c19952bt.f66798a) {
                C19911ag.m56196a(new Runnable() { // from class: com.quantummetric.instrument.internal.ak.b.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C19915ak.this.m56246c(c19952bt);
                    }
                }, 1000);
            }
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            try {
                if (C20014dz.m57169b()) {
                    return;
                }
                for (WeakReference<C19963cc> weakReference : this.f66738b) {
                    C19963cc c19963cc = weakReference.get();
                    if (c19963cc == null || c19963cc.f67122E.get() == null) {
                        this.f66738b.remove(weakReference);
                    } else {
                        C19915ak.this.m56246c(c19963cc);
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.ak$c */
    public class c implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a */
        boolean f66741a = true;

        /* renamed from: b */
        boolean f66742b = false;

        public c() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            if (this.f66742b || C20014dz.m57169b()) {
                return;
            }
            int i14 = this.f66741a ? 1000 : AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS;
            this.f66741a = false;
            this.f66742b = true;
            C19911ag.m56196a(new Runnable() { // from class: com.quantummetric.instrument.internal.ak.c.1
                @Override // java.lang.Runnable
                public final void run() {
                    Iterator<C19963cc> it = C19915ak.f66585c.values().iterator();
                    while (it.hasNext()) {
                        C19915ak.this.m56246c(it.next());
                    }
                    c.this.f66742b = false;
                }
            }, i14);
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.ak$d */
    public static class d implements ViewTreeObserver.OnScrollChangedListener {

        /* renamed from: a */
        private WeakReference<C19958bz> f66745a = new WeakReference<>(null);

        /* renamed from: b */
        private final WeakReference<View> f66746b;

        /* renamed from: c */
        private final WeakReference<ViewTreeObserver> f66747c;

        public d(View view) {
            this.f66746b = new WeakReference<>(view);
            this.f66747c = new WeakReference<>(view.getViewTreeObserver());
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public final void onScrollChanged() {
            try {
                View view = this.f66746b.get();
                if (view == null) {
                    if (this.f66747c.get() != null) {
                        this.f66747c.get().removeOnScrollChangedListener(this);
                        return;
                    }
                    return;
                }
                if (this.f66745a.get() == null) {
                    C19963cc c19963cc = C19915ak.f66585c.get(Integer.valueOf(view.hashCode()));
                    if (c19963cc instanceof C19958bz) {
                        this.f66745a = new WeakReference<>((C19958bz) c19963cc);
                    }
                }
                C19958bz c19958bz = this.f66745a.get();
                if (c19958bz == null || !c19958bz.m56564b(view)) {
                    return;
                }
                C19915ak.m56238b(view, c19958bz);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.ak$e */
    public interface e {
        /* renamed from: a */
        void mo56289a(C19963cc c19963cc);
    }

    /* JADX WARN: Type inference failed for: r8v15, types: [com.quantummetric.instrument.internal.ak$1] */
    public C19915ak(C20046v c20046v, C20021f c20021f, C19931b c19931b, C20040p c20040p, C19985cy c19985cy) {
        JSONObject jSONObjectOptJSONObject;
        boolean z14;
        this.f66592B = true;
        this.f66593C = true;
        this.f66594D = 200;
        this.f66595E = false;
        this.f66602g = c20046v;
        this.f66603h = c20021f;
        this.f66604i = c19931b;
        this.f66605j = c20040p;
        this.f66618y = new ArrayList();
        this.f66619z = new ArrayList();
        this.f66598I = new ArrayList();
        f66589s = new e() { // from class: com.quantummetric.instrument.internal.ak.1
            @Override // com.quantummetric.instrument.internal.C19915ak.e
            /* renamed from: a */
            public final void mo56289a(C19963cc c19963cc) {
                C19915ak.m56223a(C19915ak.this, c19963cc);
            }
        };
        f66588f = new C19907ac();
        if (c19985cy.m56817c()) {
            C19973cm c19973cmM56820f = c19985cy.m56820f();
            try {
                boolean z15 = C20029j.f67879b;
                JSONObject jSONObjectOptJSONObject2 = c19973cmM56820f.optJSONObject("view");
                if (jSONObjectOptJSONObject2 != null) {
                    boolean zOptBoolean = jSONObjectOptJSONObject2.optBoolean("v_track", z15);
                    boolean zOptBoolean2 = jSONObjectOptJSONObject2.optBoolean("t_track", z15);
                    int iOptInt = jSONObjectOptJSONObject2.optInt("v_track_interval", 5000);
                    f66590v = iOptInt > 0 ? iOptInt : 5000;
                    f66587e = jSONObjectOptJSONObject2.optInt("scroll_update_delay");
                    List<String> listM56649a = C19973cm.m56649a(jSONObjectOptJSONObject2, "add_v_track");
                    List<String> listM56649a2 = C19973cm.m56649a(jSONObjectOptJSONObject2, "add_class_track");
                    this.f66614t.addAll(listM56649a);
                    this.f66615u.addAll(listM56649a2);
                    List<String> listM56649a3 = C19973cm.m56649a(jSONObjectOptJSONObject2, "add_delay_views");
                    List<String> listM56649a4 = C19973cm.m56649a(jSONObjectOptJSONObject2, "child_delay_class");
                    int iOptInt2 = jSONObjectOptJSONObject2.optInt("add_delay", 50);
                    this.f66618y = listM56649a3;
                    this.f66619z = listM56649a4;
                    this.f66591A = iOptInt2;
                    JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("optimization");
                    if (jSONObjectOptJSONObject3 != null) {
                        this.f66592B = jSONObjectOptJSONObject3.optBoolean("wait_layout", true);
                        this.f66593C = jSONObjectOptJSONObject3.optBoolean("block_layout_updates", true);
                        this.f66594D = jSONObjectOptJSONObject3.optInt("layout_update_delay", this.f66594D);
                        this.f66595E = jSONObjectOptJSONObject3.optBoolean("recycler_children", this.f66595E);
                    }
                    this.f66598I = C19973cm.m56649a(jSONObjectOptJSONObject2, "ellips_text_listener");
                    C19941bi.m56492a(jSONObjectOptJSONObject2);
                    C19994df.f67410r = jSONObjectOptJSONObject2.optBoolean("zindex_enabled", true);
                    C19994df.f67416x = jSONObjectOptJSONObject2.optBoolean("custom_drawing_order", false);
                    C19945bm.f66977a = (float) jSONObjectOptJSONObject2.optDouble("decrease_font_size", 1.0d);
                    C19961ca.f67090q = jSONObjectOptJSONObject2.optBoolean("input_refl", true);
                    C19973cm.f67153i = C19973cm.m56649a(jSONObjectOptJSONObject2, "block_tint_for_views");
                    C19973cm.f67154j = C19973cm.m56649a(jSONObjectOptJSONObject2, "get_wrapped_drawable");
                    z14 = zOptBoolean2;
                    z15 = zOptBoolean;
                } else {
                    z14 = z15;
                }
                f66583a = z15;
                f66584b = z14;
            } catch (Exception unused) {
            }
            C19907ac c19907ac = f66588f;
            try {
                JSONObject jSONObjectOptJSONObject4 = c19973cmM56820f.optJSONObject("stat");
                if (jSONObjectOptJSONObject4 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject4.optJSONObject("scroll")) != null) {
                    c19907ac.m56178a(jSONObjectOptJSONObject);
                }
            } catch (Exception unused2) {
            }
            this.f66599J = c20046v.m57492b();
        }
    }

    /* renamed from: a */
    public static /* synthetic */ ViewGroup.OnHierarchyChangeListener m56207a(ViewGroup viewGroup) {
        return (ViewGroup.OnHierarchyChangeListener) C19905aa.m56168b(viewGroup, ViewGroup.class, "mOnHierarchyChangeListener");
    }

    /* renamed from: b */
    private static int m56236b(View view, View view2) {
        C19963cc c19963cc = f66585c.get(Integer.valueOf(view2.hashCode()));
        return (c19963cc != null ? c19963cc.f66810m : (short) 0) + ((ViewGroup) view2).indexOfChild(view);
    }

    /* renamed from: g */
    public final void m56288g() {
        Set<C19963cc> set = this.f66612q;
        if (set == null || set.size() <= 0) {
            return;
        }
        m56264i();
    }

    /* renamed from: a */
    public static C19963cc m56208a(int i14) {
        for (C19963cc c19963cc : f66585c.values()) {
            if ((c19963cc instanceof C19962cb) && ((C19962cb) c19963cc).f67114v == i14) {
                return c19963cc;
            }
        }
        return null;
    }

    /* renamed from: e */
    public static void m56252e() {
        C19907ac c19907ac = f66588f;
        if (c19907ac != null) {
            c19907ac.m56179a(true, System.currentTimeMillis());
        }
    }

    /* renamed from: f */
    public static /* synthetic */ Drawable m56256f(View view) {
        if (view instanceof CompoundButton) {
            return ((CompoundButton) view).getButtonDrawable();
        }
        if (view instanceof CheckedTextView) {
            return ((CheckedTextView) view).getCheckMarkDrawable();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.quantummetric.instrument.internal.ak$5] */
    /* renamed from: g */
    public boolean m56258g(View view) {
        if (view != null) {
            try {
                if (!C20014dz.m57169b()) {
                    if (view.getParent() != null) {
                        this.f66611p.add(Integer.valueOf(view.hashCode()));
                    }
                    boolean z14 = true;
                    if (C19966cf.m56621a(view)) {
                        return true;
                    }
                    C20046v.a aVarM57489a = this.f66602g.m57489a(view);
                    C19963cc c19963ccM56610a = f66585c.get(Integer.valueOf(view.hashCode()));
                    if (c19963ccM56610a == null && view.getParent() != null) {
                        c19963ccM56610a = C19966cf.m56610a(view, f66585c.get(Integer.valueOf(view.getParent().hashCode())));
                        m56212a(view.hashCode(), c19963ccM56610a);
                    }
                    boolean zM56233a = m56233a(view, c19963ccM56610a, aVarM57489a);
                    if ((view instanceof ViewGroup) && !C20029j.m57357m(view)) {
                        final ViewGroup viewGroup = (ViewGroup) view;
                        if (!zM56233a) {
                            if (aVarM57489a == null) {
                                z14 = false;
                            }
                            if (!z14 || !aVarM57489a.f68096a.contains(C20046v.b.All)) {
                                final C20021f.a aVar = null;
                                if (!z14 || !aVarM57489a.f68096a.contains(C20046v.b.Hierarchy)) {
                                    if (!(c19963ccM56610a.f67123F.get() instanceof C19921aq ? ((C19921aq) c19963ccM56610a.f67123F.get()).m56316f() : false)) {
                                        if (C20029j.m57328a((View) viewGroup)) {
                                            final ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = C20029j.m57328a((View) viewGroup) ? (ViewGroup.OnHierarchyChangeListener) C19905aa.m56168b(viewGroup, ViewGroup.class, "mOnHierarchyChangeListener") : null;
                                            viewGroup.setOnHierarchyChangeListener(new ViewGroup.OnHierarchyChangeListener() { // from class: com.quantummetric.instrument.internal.ak.5
                                                @Override // android.view.ViewGroup.OnHierarchyChangeListener
                                                public final void onChildViewAdded(View view2, View view3) {
                                                    if (view2 == null || view3 == null) {
                                                        return;
                                                    }
                                                    ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener2 = onHierarchyChangeListener;
                                                    if (onHierarchyChangeListener2 != null) {
                                                        onHierarchyChangeListener2.onChildViewAdded(view2, view3);
                                                    }
                                                    int iHashCode = view2.hashCode();
                                                    if (!C19915ak.m56242b(C19915ak.this, iHashCode) || C19915ak.this.f66616w.contains(Integer.valueOf(iHashCode))) {
                                                        return;
                                                    }
                                                    int iHashCode2 = view3.hashCode();
                                                    C19915ak.this.f66616w.remove(Integer.valueOf(iHashCode2));
                                                    if (C19915ak.this.f66595E && C20029j.m57328a(view2) && C19915ak.m56235a(C19915ak.this, iHashCode, iHashCode2, true)) {
                                                        return;
                                                    }
                                                    if (!C19915ak.this.f66592B || view3.getHeight() != 0 || view3.getWidth() != 0) {
                                                        C19915ak.m56218a(C19915ak.this, view2, view3);
                                                    } else {
                                                        C19915ak.this.m56258g(view3);
                                                        C19915ak.this.f66616w.add(Integer.valueOf(iHashCode2));
                                                    }
                                                }

                                                @Override // android.view.ViewGroup.OnHierarchyChangeListener
                                                public final void onChildViewRemoved(View view2, View view3) {
                                                    if (view3 == null || view2 == null) {
                                                        return;
                                                    }
                                                    ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener2 = onHierarchyChangeListener;
                                                    if (onHierarchyChangeListener2 != null) {
                                                        onHierarchyChangeListener2.onChildViewRemoved(view2, view3);
                                                    }
                                                    int iHashCode = view3.hashCode();
                                                    int iHashCode2 = view2.hashCode();
                                                    if (C20014dz.m57169b()) {
                                                        return;
                                                    }
                                                    if (C19915ak.this.f66595E && C20029j.m57328a(view2) && C19915ak.m56235a(C19915ak.this, iHashCode2, iHashCode, false)) {
                                                        return;
                                                    }
                                                    if (C19915ak.this.f66617x.remove(Integer.valueOf(iHashCode))) {
                                                        C19915ak.this.f66611p.remove(Integer.valueOf(iHashCode));
                                                        return;
                                                    }
                                                    if (C19915ak.this.f66611p.contains(Integer.valueOf(iHashCode2)) && C19915ak.this.f66611p.contains(Integer.valueOf(iHashCode))) {
                                                        if (C19915ak.this.f66616w.contains(Integer.valueOf(iHashCode))) {
                                                            C19915ak.this.f66616w.remove(Integer.valueOf(iHashCode));
                                                            C19915ak.this.f66611p.remove(Integer.valueOf(iHashCode));
                                                        } else {
                                                            if (C19915ak.f66585c.get(Integer.valueOf(iHashCode)) == null) {
                                                                return;
                                                            }
                                                            C19915ak.m56253e(C19915ak.this, view3);
                                                        }
                                                    }
                                                }
                                            });
                                        } else {
                                            if (this.f66607l == null) {
                                                final ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener2 = C20029j.m57328a((View) viewGroup) ? (ViewGroup.OnHierarchyChangeListener) C19905aa.m56168b(viewGroup, ViewGroup.class, "mOnHierarchyChangeListener") : null;
                                                this.f66607l = new ViewGroup.OnHierarchyChangeListener() { // from class: com.quantummetric.instrument.internal.ak.5
                                                    @Override // android.view.ViewGroup.OnHierarchyChangeListener
                                                    public final void onChildViewAdded(View view2, View view3) {
                                                        if (view2 == null || view3 == null) {
                                                            return;
                                                        }
                                                        ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener22 = onHierarchyChangeListener2;
                                                        if (onHierarchyChangeListener22 != null) {
                                                            onHierarchyChangeListener22.onChildViewAdded(view2, view3);
                                                        }
                                                        int iHashCode = view2.hashCode();
                                                        if (!C19915ak.m56242b(C19915ak.this, iHashCode) || C19915ak.this.f66616w.contains(Integer.valueOf(iHashCode))) {
                                                            return;
                                                        }
                                                        int iHashCode2 = view3.hashCode();
                                                        C19915ak.this.f66616w.remove(Integer.valueOf(iHashCode2));
                                                        if (C19915ak.this.f66595E && C20029j.m57328a(view2) && C19915ak.m56235a(C19915ak.this, iHashCode, iHashCode2, true)) {
                                                            return;
                                                        }
                                                        if (!C19915ak.this.f66592B || view3.getHeight() != 0 || view3.getWidth() != 0) {
                                                            C19915ak.m56218a(C19915ak.this, view2, view3);
                                                        } else {
                                                            C19915ak.this.m56258g(view3);
                                                            C19915ak.this.f66616w.add(Integer.valueOf(iHashCode2));
                                                        }
                                                    }

                                                    @Override // android.view.ViewGroup.OnHierarchyChangeListener
                                                    public final void onChildViewRemoved(View view2, View view3) {
                                                        if (view3 == null || view2 == null) {
                                                            return;
                                                        }
                                                        ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener22 = onHierarchyChangeListener2;
                                                        if (onHierarchyChangeListener22 != null) {
                                                            onHierarchyChangeListener22.onChildViewRemoved(view2, view3);
                                                        }
                                                        int iHashCode = view3.hashCode();
                                                        int iHashCode2 = view2.hashCode();
                                                        if (C20014dz.m57169b()) {
                                                            return;
                                                        }
                                                        if (C19915ak.this.f66595E && C20029j.m57328a(view2) && C19915ak.m56235a(C19915ak.this, iHashCode2, iHashCode, false)) {
                                                            return;
                                                        }
                                                        if (C19915ak.this.f66617x.remove(Integer.valueOf(iHashCode))) {
                                                            C19915ak.this.f66611p.remove(Integer.valueOf(iHashCode));
                                                            return;
                                                        }
                                                        if (C19915ak.this.f66611p.contains(Integer.valueOf(iHashCode2)) && C19915ak.this.f66611p.contains(Integer.valueOf(iHashCode))) {
                                                            if (C19915ak.this.f66616w.contains(Integer.valueOf(iHashCode))) {
                                                                C19915ak.this.f66616w.remove(Integer.valueOf(iHashCode));
                                                                C19915ak.this.f66611p.remove(Integer.valueOf(iHashCode));
                                                            } else {
                                                                if (C19915ak.f66585c.get(Integer.valueOf(iHashCode)) == null) {
                                                                    return;
                                                                }
                                                                C19915ak.m56253e(C19915ak.this, view3);
                                                            }
                                                        }
                                                    }
                                                };
                                            }
                                            viewGroup.setOnHierarchyChangeListener(this.f66607l);
                                        }
                                    }
                                }
                                if (!z14 || !aVarM57489a.f68096a.contains(C20046v.b.Scroll)) {
                                    if (C19941bi.m56495c(viewGroup)) {
                                        viewGroup.getViewTreeObserver().addOnScrollChangedListener(new d(viewGroup));
                                    }
                                    try {
                                        if (C20029j.m57328a((View) viewGroup)) {
                                            ((RecyclerView) viewGroup).addOnScrollListener(new RecyclerView.AbstractC4683u() { // from class: com.quantummetric.instrument.internal.ak.14

                                                /* renamed from: a */
                                                private WeakReference<C19958bz> f66631a;

                                                @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4683u
                                                public final void onScrolled(@NonNull RecyclerView recyclerView, int i14, int i15) {
                                                    super.onScrolled(recyclerView, i14, i15);
                                                    WeakReference<C19958bz> weakReference = this.f66631a;
                                                    if (weakReference == null || weakReference.get() == null || this.f66631a.get().f67080x) {
                                                        this.f66631a = new WeakReference<>((C19958bz) C19915ak.f66585c.get(Integer.valueOf(recyclerView.hashCode())));
                                                    }
                                                    C19958bz c19958bz = this.f66631a.get();
                                                    if (c19958bz == null || C20014dz.m57169b()) {
                                                        return;
                                                    }
                                                    c19958bz.mo56563a(i14, i15);
                                                    C19915ak.m56238b(recyclerView, c19958bz);
                                                }
                                            });
                                        }
                                    } catch (Throwable unused) {
                                    }
                                    try {
                                        if (viewGroup instanceof DrawerLayout) {
                                            ((DrawerLayout) viewGroup).m17903a(new DrawerLayout.InterfaceC3938a() { // from class: com.quantummetric.instrument.internal.ak.34
                                                @Override // androidx.drawerlayout.widget.DrawerLayout.InterfaceC3938a
                                                public final void onDrawerClosed(@NonNull View view2) {
                                                    C19915ak.m56217a(C19915ak.this, view2);
                                                }

                                                @Override // androidx.drawerlayout.widget.DrawerLayout.InterfaceC3938a
                                                public final void onDrawerOpened(@NonNull View view2) {
                                                    C19915ak.m56217a(C19915ak.this, view2);
                                                }

                                                @Override // androidx.drawerlayout.widget.DrawerLayout.InterfaceC3938a
                                                public final void onDrawerStateChanged(int i14) {
                                                }

                                                @Override // androidx.drawerlayout.widget.DrawerLayout.InterfaceC3938a
                                                public final void onDrawerSlide(@NonNull View view2, float f14) {
                                                }
                                            });
                                        }
                                    } catch (Throwable unused2) {
                                    }
                                    if (viewGroup.getClass().getSimpleName().equals("AppBarLayout")) {
                                        try {
                                            if (viewGroup.getParent() instanceof CoordinatorLayout) {
                                                AppBarLayout appBarLayout = (AppBarLayout) viewGroup;
                                                List<View> listM16163m = ((CoordinatorLayout) appBarLayout.getParent()).m16163m(appBarLayout);
                                                if (listM16163m.size() > 0 && listM16163m.get(0) != null) {
                                                    final WeakReference weakReference = new WeakReference(listM16163m.get(0));
                                                    final int[] iArr = {listM16163m.get(0).getTop(), listM16163m.get(0).getLeft()};
                                                    aVar = new C20021f.a();
                                                    aVar.f67790g = new C20021f.b() { // from class: com.quantummetric.instrument.internal.ak.13
                                                        @Override // com.quantummetric.instrument.internal.C20021f.b
                                                        /* renamed from: a */
                                                        public final void mo56290a() {
                                                            View view2 = (View) weakReference.get();
                                                            if (view2 == null || !C19915ak.this.m56249d(view2.hashCode())) {
                                                                return;
                                                            }
                                                            if (view2.getTop() == iArr[0] && view2.getLeft() == iArr[1]) {
                                                                return;
                                                            }
                                                            iArr[0] = view2.getTop();
                                                            iArr[1] = view2.getLeft();
                                                            WindowCallbackC19917am.m56307c();
                                                            C19989da.m56869b(C19989da.m56866b(view2), -C20020ed.m57222b(iArr[1]), -C20020ed.m57222b(iArr[0]));
                                                        }
                                                    };
                                                }
                                            }
                                            ((AppBarLayout) viewGroup).m49795d(new AppBarLayout.InterfaceC18831g() { // from class: com.quantummetric.instrument.internal.ak.9

                                                /* renamed from: a */
                                                private int f66730a;

                                                @Override // com.google.android.material.appbar.AppBarLayout.InterfaceC18826b
                                                public final void onOffsetChanged(AppBarLayout appBarLayout2, int i14) {
                                                    if (appBarLayout2 == null || this.f66730a == appBarLayout2.getTop()) {
                                                        return;
                                                    }
                                                    int top = appBarLayout2.getTop();
                                                    this.f66730a = top;
                                                    C19915ak.m56225a(C19915ak.this, aVar, top, appBarLayout2.getHeight(), appBarLayout2.hashCode());
                                                }
                                            });
                                        } catch (Throwable unused3) {
                                        }
                                    }
                                }
                                if (viewGroup instanceof WebView) {
                                    m56229a(c19963ccM56610a, (WebView) viewGroup);
                                }
                                if (C19994df.f67400h && (viewGroup instanceof FrameLayout) && viewGroup.getParent() != null && viewGroup.getParent().getClass().getSimpleName().equals("ContentFrameLayout")) {
                                    C19911ag.m56198b(new Runnable() { // from class: com.quantummetric.instrument.internal.ak.19
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            ViewGroup viewGroup2 = viewGroup;
                                            if (viewGroup2 == null || !C20020ed.m57213a(C19915ak.m56207a(viewGroup2)) || C19915ak.this.f66607l == null) {
                                                return;
                                            }
                                            for (int i14 = 0; i14 < viewGroup.getChildCount(); i14++) {
                                                View childAt = viewGroup.getChildAt(i14);
                                                if (childAt != null && !C19915ak.this.f66611p.contains(Integer.valueOf(childAt.hashCode()))) {
                                                    C19915ak.m56218a(C19915ak.this, viewGroup, childAt);
                                                }
                                            }
                                            viewGroup.setOnHierarchyChangeListener(C19915ak.this.f66607l);
                                        }
                                    }, 2000);
                                }
                            }
                        }
                    }
                }
            } catch (Exception unused4) {
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public boolean m56261h(final View view) {
        final int iHashCode = view.hashCode();
        try {
            if ((view.getParent() instanceof CoordinatorLayout) && (((CoordinatorLayout.C3725f) view.getLayoutParams()).m16185f() instanceof BottomSheetBehavior)) {
                C19911ag.m56198b(new Runnable() { // from class: com.quantummetric.instrument.internal.ak.24
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (view == null || !C19915ak.this.f66611p.contains(Integer.valueOf(iHashCode))) {
                            return;
                        }
                        C19915ak.m56217a(C19915ak.this, view);
                    }
                }, f66586d);
                return true;
            }
        } catch (Throwable unused) {
        }
        return this.f66597H.contains(Integer.valueOf(iHashCode));
    }

    /* renamed from: i */
    private void m56264i() {
        if (f66583a || f66584b) {
            this.f66613r = new Timer(true);
            final HashSet hashSet = new HashSet();
            Timer timer = this.f66613r;
            TimerTask timerTask = new TimerTask() { // from class: com.quantummetric.instrument.internal.ak.31
                @Override // java.util.TimerTask, java.lang.Runnable
                public final void run() {
                    try {
                        if (C20014dz.m57169b()) {
                            return;
                        }
                        for (C19963cc c19963cc : C19915ak.this.f66612q) {
                            if (c19963cc == null || c19963cc.f67122E.get() == null) {
                                hashSet.add(c19963cc);
                            } else {
                                C19915ak.this.m56246c(c19963cc);
                            }
                        }
                        if (hashSet.size() > 0) {
                            C19915ak.this.f66612q.removeAll(hashSet);
                            hashSet.clear();
                        }
                    } catch (Exception unused) {
                    }
                }
            };
            int i14 = f66590v;
            timer.scheduleAtFixedRate(timerTask, i14, i14);
        }
    }

    /* renamed from: j */
    private boolean m56267j(View view) {
        boolean zM57232b = C20020ed.m57232b(this.f66600K);
        boolean z14 = !zM57232b;
        if (zM57232b) {
            return z14;
        }
        return ((float) view.getWidth()) / ((float) C20020ed.m57185a()) > 0.9f && ((float) view.getHeight()) / ((float) C20020ed.m57221b()) > 0.6f;
    }

    /* renamed from: c */
    public final String m56282c(int i14) {
        Iterator<C20039o.a> it = this.f66596F.iterator();
        while (it.hasNext()) {
            C20039o.a next = it.next();
            if (next.f67981e == i14) {
                return next.f67978b;
            }
        }
        return null;
    }

    /* renamed from: d */
    public final void m56285d() {
        HashSet<Integer> hashSet = this.f66611p;
        if (hashSet != null) {
            hashSet.clear();
        } else {
            this.f66611p = new HashSet<>();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public boolean m56249d(int i14) {
        return (C20014dz.m57169b() || !this.f66611p.contains(Integer.valueOf(i14)) || this.f66604i.m56452b()) ? false : true;
    }

    /* renamed from: e */
    public static /* synthetic */ void m56253e(C19915ak c19915ak, View view) {
        if (c19915ak.m56267j(view)) {
            C19911ag.m56193a(c19915ak.f66601L);
            c19915ak.f66601L = C19911ag.m56198b(c19915ak.new AnonymousClass29(), TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY);
        } else {
            if (c19915ak.f66604i.m56452b()) {
                return;
            }
            c19915ak.m56272a(view, true);
            final String strM56866b = C19989da.m56866b(view);
            C19911ag.m56199b(new Runnable() { // from class: com.quantummetric.instrument.internal.ak.8
                @Override // java.lang.Runnable
                public final void run() {
                    C19989da.m56873c(strM56866b);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public static boolean m56265i(View view) {
        C19963cc c19963cc;
        if (view == null || (c19963cc = f66585c.get(Integer.valueOf(view.hashCode()))) == null) {
            return false;
        }
        if (C19919ao.m56309a(c19963cc.f67123F.get())) {
            return true;
        }
        if (C19965ce.m56605b(view.getBackground())) {
            Drawable drawable = c19963cc.f67123F.get();
            if (!(drawable instanceof C19919ao) && drawable != view.getBackground()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public final void m56279b() {
        Map<Integer, C19963cc> map = f66582G;
        if (map != null && map.size() > 2000) {
            f66582G.clear();
        }
        HashSet<Integer> hashSet = this.f66610o;
        if (hashSet != null && hashSet.size() > 50000) {
            this.f66610o.clear();
        }
        m56283c();
    }

    /* renamed from: c */
    public final void m56283c() {
        try {
            ConcurrentHashMap<Integer, C19963cc> concurrentHashMap = f66585c;
            if (concurrentHashMap != null) {
                concurrentHashMap.clear();
                Iterator<Map.Entry<Integer, C19963cc>> it = f66582G.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<Integer, C19963cc> next = it.next();
                    if (next.getValue() == null || next.getValue().f67122E.get() == null) {
                        it.remove();
                    } else {
                        f66585c.put(next.getKey(), next.getValue());
                    }
                }
            }
            HashSet<Integer> hashSet = this.f66611p;
            if (hashSet != null) {
                hashSet.clear();
            } else {
                this.f66611p = new HashSet<>();
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: f */
    public final void m56287f() {
        Timer timer = this.f66613r;
        if (timer != null) {
            timer.cancel();
        }
    }

    /* renamed from: b */
    public final void m56280b(int i14) {
        C20039o.a next;
        Iterator<C20039o.a> it = this.f66596F.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (next.f67979c == i14) {
                    break;
                }
            }
        }
        if (next != null) {
            this.f66596F.remove(next);
        }
    }

    /* renamed from: c */
    public final void m56284c(View view) {
        C19963cc c19963cc = f66585c.get(Integer.valueOf(view.hashCode()));
        HashSet<Integer> hashSet = this.f66611p;
        if ((hashSet == null ? false : hashSet.contains(Integer.valueOf(view.hashCode()))) && (c19963cc instanceof C19962cb)) {
            C19962cb c19962cb = (C19962cb) c19963cc;
            boolean z14 = true;
            boolean z15 = (C20020ed.m57232b(c19962cb.f67116x) && C20020ed.m57232b(c19962cb.f67117y)) ? false : true;
            if (z15) {
                z14 = z15;
            } else {
                for (String str : c19962cb.f67115w) {
                    if (!C20020ed.m57232b(str)) {
                        break;
                    }
                }
                z14 = z15;
            }
            if (z14) {
                int i14 = (!C20029j.m57354j(view) || (!(view.getBackground() instanceof RippleDrawable) && C20020ed.m57245d(view))) ? 200 : 600;
                C19911ag.m56198b(new AnonymousClass2(new WeakReference(view), 0, true, i14), i14);
            }
        }
    }

    /* renamed from: d */
    public final boolean m56286d(View view) {
        HashSet<Integer> hashSet;
        if (view == null || (hashSet = this.f66611p) == null) {
            return false;
        }
        return hashSet.contains(Integer.valueOf(view.hashCode()));
    }

    /* renamed from: a */
    public static ConcurrentHashMap<Integer, C19963cc> m56211a() {
        return f66585c;
    }

    /* JADX WARN: Type inference failed for: r6v2, types: [V, com.quantummetric.instrument.internal.ce] */
    /* renamed from: c */
    public static /* synthetic */ void m56244c(C19915ak c19915ak, View view) {
        if ((view instanceof TextView) && (view.getParent() instanceof View)) {
            View view2 = (View) view.getParent();
            final String strM56850a = C19989da.m56850a(view2);
            final int iM56236b = m56236b(view, view2);
            final C20042r c20042r = new C20042r();
            C19981cu c19981cu = new C19981cu(C19984cx.m56770d(), new InterfaceC19913ai() { // from class: com.quantummetric.instrument.internal.ak.26
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.quantummetric.instrument.internal.InterfaceC19913ai
                /* renamed from: a */
                public final void mo56202a() {
                    V v14 = c20042r.f68010a;
                    if (v14 != 0) {
                        C19989da.m56854a((AbstractC19923as) v14, iM56236b, strM56850a);
                    }
                }
            });
            AbstractC19923as abstractC19923asM56622b = C19966cf.m56622b(view, c19981cu);
            if (abstractC19923asM56622b instanceof C19965ce) {
                c20042r.f68010a = (C19965ce) abstractC19923asM56622b;
                c19981cu.m56724a();
            }
        }
    }

    /* renamed from: b */
    public final void m56281b(View view) {
        if (view != null) {
            if (this.f66608m == null) {
                this.f66608m = new c();
            }
            this.f66608m.f66741a = true;
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this.f66608m);
            view.getViewTreeObserver().addOnGlobalLayoutListener(this.f66608m);
        }
    }

    /* renamed from: a */
    public static void m56212a(int i14, C19963cc c19963cc) {
        try {
            ConcurrentHashMap<Integer, C19963cc> concurrentHashMap = f66585c;
            if (concurrentHashMap == null || f66582G == null || c19963cc == null) {
                return;
            }
            concurrentHashMap.put(Integer.valueOf(i14), c19963cc);
            if ((c19963cc instanceof C19964cd) || (c19963cc instanceof C19958bz)) {
                f66582G.put(Integer.valueOf(i14), c19963cc);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m56238b(View view, final C19958bz c19958bz) {
        if (!c19958bz.f67081y || C20014dz.m57169b()) {
            return;
        }
        c19958bz.f67081y = false;
        final String strM56850a = C19989da.m56850a(view);
        C19911ag.m56196a(new Runnable() { // from class: com.quantummetric.instrument.internal.ak.18
            @Override // java.lang.Runnable
            public final void run() {
                c19958bz.f67081y = true;
                int iM57222b = C20020ed.m57222b(r0.f67076t);
                int iM57222b2 = C20020ed.m57222b(c19958bz.f67077u);
                if (c19958bz.f67073A) {
                    C19989da.m56857a(strM56850a, iM57222b, iM57222b2);
                } else {
                    C19989da.m56869b(strM56850a, iM57222b, iM57222b2);
                }
                if (c19958bz.f67082z) {
                    C19915ak.f66588f.m56181b(c19958bz);
                }
            }
        }, f66587e);
    }

    /* renamed from: a */
    public final void m56271a(View view) {
        if (view != null) {
            try {
                if (m56258g(view) || !(view instanceof ViewGroup)) {
                    return;
                }
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i14 = 0; i14 < viewGroup.getChildCount(); i14++) {
                    m56271a(viewGroup.getChildAt(i14));
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m56213a(View view, View view2) {
        if (view2 == null || view == null || C20014dz.m57169b()) {
            return;
        }
        C19963cc c19963cc = f66585c.get(Integer.valueOf(view.hashCode()));
        Iterator<C20039o.a> it = this.f66596F.iterator();
        while (it.hasNext()) {
            C20039o.a next = it.next();
            if (next.f67980d == view2.hashCode() && this.f66605j.m57397a(next.f67978b, view, view2)) {
                this.f66605j.m57395a(next.f67978b);
                return;
            }
        }
        if (C20029j.m57328a(view) && (c19963cc instanceof C19958bz)) {
            ((C19958bz) c19963cc).f67079w = true;
        }
        if (m56267j(view2)) {
            C19911ag.m56193a(this.f66601L);
            this.f66601L = C19911ag.m56198b(new AnonymousClass29(), TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY);
            return;
        }
        if (this.f66604i.m56452b()) {
            return;
        }
        final AbstractC19923as abstractC19923asM56849a = C19989da.m56849a(view2, C19989da.m56850a(view), m56236b(view2, view), new AnonymousClass12());
        m56271a(view2);
        if ((abstractC19923asM56849a instanceof C19965ce) && abstractC19923asM56849a.f66785n == 0.0f) {
            C19911ag.m56196a(new Runnable() { // from class: com.quantummetric.instrument.internal.ak.7
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC19924at abstractC19924at = abstractC19923asM56849a.f66776e;
                    if (abstractC19924at instanceof C19963cc) {
                        C19915ak.this.m56246c((C19963cc) abstractC19924at);
                    }
                }
            }, ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED);
        }
        if (f66584b) {
            if ((view.getTranslationX() == 0.0f && view.getTranslationY() == 0.0f) || c19963cc == null) {
                return;
            }
            this.f66612q.add(c19963cc);
            if (this.f66613r == null) {
                m56264i();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void m56246c(C19963cc c19963cc) {
        WeakReference<View> weakReference;
        if (c19963cc == null || (weakReference = c19963cc.f67122E) == null || weakReference.get() == null) {
            return;
        }
        final View view = c19963cc.f67122E.get();
        int iHashCode = view.hashCode();
        if (this.f66611p.contains(Integer.valueOf(iHashCode)) && !this.f66616w.contains(Integer.valueOf(iHashCode)) && c19963cc.mo56549a_(view)) {
            C19911ag.m56200c(new Runnable() { // from class: com.quantummetric.instrument.internal.ak.30
                @Override // java.lang.Runnable
                public final void run() {
                    C20046v.a aVarM57489a = C19915ak.this.f66602g.m57489a(view);
                    if (aVarM57489a == null || !aVarM57489a.f68096a.contains(C20046v.b.Visibility)) {
                        C19915ak.m56217a(C19915ak.this, view);
                    }
                }
            });
        }
    }

    /* renamed from: a */
    private void m56215a(final View view, C19963cc c19963cc) {
        Drawable drawable = c19963cc.f67123F.get();
        if (drawable instanceof C19921aq) {
            C19921aq c19921aq = (C19921aq) drawable;
            if (c19921aq.m56313a()) {
                C19911ag.m56198b(new Runnable() { // from class: com.quantummetric.instrument.internal.ak.28
                    @Override // java.lang.Runnable
                    public final void run() {
                        C19915ak.this.m56216a(view, true, false);
                    }
                }, c19921aq.m56314d());
            }
        }
    }

    /* renamed from: b */
    public static /* synthetic */ boolean m56242b(C19915ak c19915ak, int i14) {
        return !C20014dz.m57169b() && c19915ak.f66611p.contains(Integer.valueOf(i14));
    }

    /* renamed from: a */
    public final void m56272a(View view, boolean z14) {
        if (view != null) {
            try {
                int iHashCode = view.hashCode();
                this.f66611p.remove(Integer.valueOf(iHashCode));
                if (z14) {
                    C19963cc c19963ccRemove = f66585c.remove(Integer.valueOf(iHashCode));
                    if (C20029j.m57328a(view) && (c19963ccRemove instanceof C19958bz)) {
                        ((C19958bz) c19963ccRemove).f67080x = true;
                    }
                }
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int i14 = 0; i14 < viewGroup.getChildCount(); i14++) {
                        m56272a(viewGroup.getChildAt(i14), z14);
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r8v2, types: [V, com.quantummetric.instrument.internal.as, com.quantummetric.instrument.internal.ce] */
    /* JADX WARN: Type inference failed for: r9v4, types: [V, java.lang.Boolean] */
    /* renamed from: a */
    public void m56216a(final View view, final boolean z14, boolean z15) {
        C20021f.a aVarM57263a;
        try {
            final C20042r c20042r = new C20042r();
            final C20042r c20042r2 = new C20042r(Boolean.FALSE);
            C19981cu c19981cu = new C19981cu(C19984cx.m56770d(), new InterfaceC19913ai() { // from class: com.quantummetric.instrument.internal.ak.27
                @Override // com.quantummetric.instrument.internal.InterfaceC19913ai
                /* renamed from: a */
                public final void mo56202a() {
                    if (c20042r.f68010a != 0) {
                        final String strM56866b = C19989da.m56866b(view);
                        C19911ag.m56199b(new Runnable() { // from class: com.quantummetric.instrument.internal.ak.27.1
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Removed duplicated region for block: B:12:0x004e  */
                            @Override // java.lang.Runnable
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void run() {
                                /*
                                    Method dump skipped, instructions count: 261
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.quantummetric.instrument.internal.C19915ak.AnonymousClass27.AnonymousClass1.run():void");
                            }
                        });
                    }
                }
            });
            AbstractC19923as abstractC19923asM56622b = C19966cf.m56622b(view, c19981cu);
            if (abstractC19923asM56622b instanceof C19965ce) {
                ?? r84 = (C19965ce) abstractC19923asM56622b;
                c20042r2.f68010a = Boolean.valueOf(z14 && !C20020ed.m57232b(r84.f66776e.f66811n));
                if (z15) {
                    m56215a(view, (C19963cc) r84.f66776e);
                }
                c20042r.f68010a = r84;
                c19981cu.m56724a();
                if (!this.f66603h.m57269b() || (aVarM57263a = this.f66603h.m57263a(view, C20021f.c.STYLE)) == null) {
                    return;
                }
                if (!C20020ed.m57195a(view).equals(aVarM57263a.f67784a) && !view.getClass().getSimpleName().equals(aVarM57263a.f67785b)) {
                    return;
                }
                C20021f.b bVar = aVarM57263a.f67790g;
                if (bVar != null) {
                    bVar.mo56290a();
                }
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public final void m56273a(final AbsListView absListView, float f14) {
        try {
            if (this.f66599J) {
                C19963cc c19963cc = f66585c.get(Integer.valueOf(absListView.hashCode()));
                if (absListView.canScrollList((int) f14) && (c19963cc instanceof C19958bz) && !C20014dz.m57169b()) {
                    final C19958bz c19958bz = (C19958bz) c19963cc;
                    c19958bz.mo56563a(0, (int) f14);
                    m56238b(absListView, c19958bz);
                    C19911ag.m56198b(new Runnable() { // from class: com.quantummetric.instrument.internal.ak.16
                        @Override // java.lang.Runnable
                        public final void run() {
                            C19915ak.m56220a(C19915ak.this, absListView, c19958bz);
                        }
                    }, TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m56217a(C19915ak c19915ak, View view) {
        c19915ak.m56216a(view, !(view instanceof ImageView) && (m56265i(view) || (view instanceof ProgressBar)), true);
    }

    /* renamed from: a */
    public static /* synthetic */ void m56218a(C19915ak c19915ak, final View view, final View view2) {
        if (view == null || view2 == null) {
            return;
        }
        try {
            if ((c19915ak.f66618y.size() <= 0 || !c19915ak.f66618y.contains(C20020ed.m57195a(view))) && (c19915ak.f66619z.size() <= 0 || !c19915ak.f66619z.contains(view2.getClass().getSimpleName()))) {
                c19915ak.m56213a(view, view2);
            } else {
                c19915ak.f66617x.add(Integer.valueOf(view2.hashCode()));
                C19911ag.m56198b(new Runnable() { // from class: com.quantummetric.instrument.internal.ak.6
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (view2 == null || !C19915ak.this.f66617x.remove(Integer.valueOf(view2.hashCode()))) {
                            return;
                        }
                        C19915ak.this.m56213a(view, view2);
                    }
                }, c19915ak.f66591A);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m56219a(C19915ak c19915ak, View view, C19962cb c19962cb) {
        ViewGroup viewGroup;
        int iIndexOfChild;
        final View childAt;
        if (C19994df.f67400h && view.getClass().getSimpleName().equals("ReactEditText") && c19962cb.f67114v == 0 && (iIndexOfChild = (viewGroup = (ViewGroup) view.getParent()).indexOfChild(view)) > 0 && (childAt = viewGroup.getChildAt(iIndexOfChild - 1)) != null) {
            C19911ag.m56199b(new Runnable() { // from class: com.quantummetric.instrument.internal.ak.3
                @Override // java.lang.Runnable
                public final void run() {
                    C19989da.m56856a(C19989da.m56866b(childAt), C20020ed.m57222b(childAt.getY()));
                }
            });
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m56220a(C19915ak c19915ak, ViewGroup viewGroup, C19958bz c19958bz) {
        if (viewGroup != null) {
            for (int i14 = 0; i14 < viewGroup.getChildCount(); i14++) {
                View childAt = viewGroup.getChildAt(i14);
                if (childAt != null && c19915ak.f66611p.contains(Integer.valueOf(childAt.hashCode()))) {
                    final String strM56866b = C19989da.m56866b(childAt);
                    final int iM57222b = C20020ed.m57222b(childAt.getTop() + c19958bz.f67077u);
                    C19911ag.m56199b(new Runnable() { // from class: com.quantummetric.instrument.internal.ak.25
                        @Override // java.lang.Runnable
                        public final void run() {
                            C19989da.m56856a(strM56866b, iM57222b);
                        }
                    });
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.quantummetric.instrument.internal.ak$23] */
    /* renamed from: a */
    public static /* synthetic */ void m56221a(C19915ak c19915ak, ImageView imageView, C19963cc c19963cc) {
        if (imageView != null && c19915ak.m56249d(imageView.hashCode()) && (c19963cc instanceof C19953bu)) {
            C19953bu c19953bu = (C19953bu) c19963cc;
            if (imageView.getDrawable() != null || c19953bu.mo56551c_()) {
                if (!c19953bu.m56552d()) {
                    Drawable drawable = c19953bu.f67123F.get();
                    if (((drawable instanceof C19919ao) || drawable == imageView.getBackground()) && !c19953bu.m56554f()) {
                        return;
                    }
                }
                final String str = c19953bu.f66811n;
                final String str2 = C19989da.m56850a(imageView) + " 0";
                c19953bu.m56553e();
                c19953bu.m56548a(new C19981cu(C19984cx.m56770d(), null), new InterfaceC19990db<String>() { // from class: com.quantummetric.instrument.internal.ak.23
                    @Override // com.quantummetric.instrument.internal.InterfaceC19990db
                    /* renamed from: a */
                    public final /* synthetic */ void mo56149a(String str3) {
                        final String str4 = str3;
                        if ((C20020ed.m57232b(str) || !str.equals(str4)) && !C20020ed.m57232b(str4)) {
                            final boolean zM57232b = C20020ed.m57232b(str);
                            C19911ag.m56199b(new Runnable() { // from class: com.quantummetric.instrument.internal.ak.23.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C19989da.m56862a(str2, "src", str4);
                                    if (zM57232b) {
                                        C19989da.m56876d(str2);
                                    }
                                }
                            });
                        }
                    }
                });
            }
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m56222a(C19915ak c19915ak, final C19962cb c19962cb, CharSequence charSequence) {
        if (c19962cb == null || !(c19962cb.f67122E.get() instanceof TextView)) {
            return;
        }
        TextView textView = (TextView) c19962cb.f67122E.get();
        final boolean z14 = textView instanceof EditText;
        final String string = charSequence != null ? charSequence.toString() : "";
        final String strM56866b = C19989da.m56866b(textView);
        c19962cb.m56591a(textView);
        C19911ag.m56199b(new Runnable() { // from class: com.quantummetric.instrument.internal.ak.37
            @Override // java.lang.Runnable
            public final void run() {
                c19962cb.m56589a(string);
                C20001dm c20001dm = new C20001dm();
                String strM56588a = c19962cb.m56588a(string, c20001dm);
                String str = strM56866b;
                String string2 = c20001dm.toString();
                TextView textView2 = (TextView) c19962cb.f67122E.get();
                int i14 = 0;
                if (textView2 != null) {
                    Drawable[] compoundDrawables = textView2.getCompoundDrawables();
                    boolean z15 = (textView2 instanceof CompoundButton) && ((CompoundButton) textView2).getButtonDrawable() != null;
                    Drawable drawable = compoundDrawables[0];
                    if (drawable != null && z15) {
                        i14 = 2;
                    } else if (drawable != null || compoundDrawables[1] != null || z15) {
                        i14 = 1;
                    }
                }
                C19989da.m56861a(str, string2, i14);
                if (z14) {
                    C19989da.m56863a(strM56866b, strM56588a, c19962cb.mo56512b());
                    WindowCallbackC19917am.m56302a(1);
                }
            }
        });
    }

    /* renamed from: a */
    public static /* synthetic */ void m56223a(C19915ak c19915ak, C19963cc c19963cc) {
        if (c19963cc != null) {
            c19915ak.f66612q.add(c19963cc);
            if (c19915ak.f66613r == null) {
                c19915ak.m56264i();
            }
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m56225a(C19915ak c19915ak, final C20021f.a aVar, int i14, int i15, int i16) {
        if (c19915ak.m56249d(i16)) {
            WindowCallbackC19917am.m56307c();
            final C20006dr c20006dr = new C20006dr();
            c20006dr.put(C19994df.f67389ab, C20020ed.m57222b(i14) + C19994df.f67397e);
            c20006dr.put(C19994df.f67383W, Integer.valueOf(C20020ed.m57222b((double) i15)));
            final String strM56874d = C19989da.m56874d(i16);
            C19911ag.m56199b(new Runnable() { // from class: com.quantummetric.instrument.internal.ak.10
                @Override // java.lang.Runnable
                public final void run() {
                    C20021f.b bVar;
                    C20021f.a aVar2 = aVar;
                    if (aVar2 != null && (bVar = aVar2.f67790g) != null) {
                        bVar.mo56290a();
                    }
                    C19989da.m56859a(strM56874d, c20006dr);
                }
            });
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m56226a(C19915ak c19915ak, WeakReference weakReference) {
        if (C19938bf.f66958B) {
            C19911ag.m56198b(c19915ak.new AnonymousClass21(weakReference), C19938bf.f66959C * 1000);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m56227a(C19915ak c19915ak, WeakReference weakReference, int i14, boolean z14, int i15) {
        C19911ag.m56198b(c19915ak.new AnonymousClass2(weakReference, i14, z14, i15), i15);
    }

    /* renamed from: a */
    public final void m56274a(C19952bt c19952bt) {
        if (this.f66609n == null) {
            this.f66609n = new b();
        }
        this.f66609n.m56293a(c19952bt);
    }

    /* renamed from: a */
    public static void m56228a(C19963cc c19963cc) {
        f66589s.mo56289a(c19963cc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m56229a(final C19963cc c19963cc, WebView webView) {
        C20044t c20044tM57425a;
        if (!C20044t.f68040b || !(c19963cc instanceof C19964cd) || webView.getHeight() <= 0 || (c20044tM57425a = C20044t.m57425a(webView)) == null) {
            return;
        }
        c20044tM57425a.m57478a(new C20044t.a() { // from class: com.quantummetric.instrument.internal.a0
            @Override // com.quantummetric.instrument.internal.C20044t.a
            public final void onLoad() {
                this.f66536a.m56246c(c19963cc);
            }
        });
        ((C19964cd) c19963cc).m56599a(c20044tM57425a);
    }

    /* renamed from: a */
    public static /* synthetic */ void m56230a(C19965ce c19965ce, String str) {
        C20001dm c20001dm = new C20001dm();
        c19965ce.m56328d(c20001dm);
        C19989da.m56858a(str, 0, (List<String>) null, c20001dm.toString());
    }

    /* renamed from: a */
    public final void m56275a(C20039o.a aVar) {
        this.f66596F.remove(aVar);
        this.f66596F.add(aVar);
    }

    /* renamed from: a */
    public final void m56276a(String str) {
        this.f66600K = str;
        C19911ag.m56193a(this.f66601L);
        this.f66601L = C19911ag.m56198b(new AnonymousClass29(), AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS);
    }

    /* renamed from: a */
    public final void m56277a(List<Integer> list) {
        this.f66611p.removeAll(list);
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            f66585c.remove(it.next());
        }
    }

    /* renamed from: a */
    public final void m56278a(List<C19958bz> list, boolean z14) {
        if (z14) {
            try {
                f66588f.m56176a();
            } catch (Exception unused) {
                return;
            }
        }
        for (C19958bz c19958bz : list) {
            if (c19958bz != null && c19958bz.f67122E.get() != null) {
                if (f66588f.m56182c()) {
                    f66588f.m56177a(c19958bz);
                }
                if (c19958bz.f67073A && (c19958bz.f67076t != 0 || c19958bz.f67077u != 0)) {
                    View view = c19958bz.f67122E.get();
                    if (this.f66611p.contains(Integer.valueOf(view.hashCode()))) {
                        C19989da.m56857a(C19989da.m56850a(view), C20020ed.m57222b(c19958bz.f67076t), C20020ed.m57222b(c19958bz.f67077u));
                    }
                }
            }
        }
        f66588f.m56180b();
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m56232a(View view, int i14) {
        if (!C19934bb.m56473a(view)) {
            return false;
        }
        C19963cc c19963cc = f66585c.get(Integer.valueOf(i14));
        if (c19963cc instanceof C19952bt) {
            return ((C19952bt) c19963cc).m56542c();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01ba A[Catch: Exception -> 0x0230, TryCatch #0 {Exception -> 0x0230, blocks: (B:5:0x0004, B:8:0x000c, B:15:0x0024, B:18:0x002f, B:20:0x003f, B:26:0x005b, B:28:0x0062, B:34:0x007c, B:36:0x0082, B:38:0x0086, B:40:0x009d, B:42:0x00a6, B:44:0x00ae, B:45:0x00b6, B:48:0x00be, B:52:0x00cc, B:54:0x00d0, B:56:0x00dc, B:58:0x00e0, B:60:0x00f4, B:62:0x00fa, B:65:0x0103, B:67:0x0109, B:71:0x0126, B:73:0x012a, B:82:0x0157, B:84:0x015d, B:85:0x0165, B:87:0x016d, B:89:0x0175, B:90:0x017c, B:92:0x0186, B:97:0x01a5, B:99:0x01a9, B:101:0x01ad, B:103:0x01ba, B:104:0x01dc, B:106:0x01e0, B:108:0x01e4, B:110:0x01e8, B:113:0x01fa, B:115:0x0202, B:117:0x0213, B:119:0x021a, B:120:0x0225, B:121:0x022d, B:96:0x0191, B:77:0x0131, B:79:0x0139, B:81:0x0142, B:69:0x0113, B:70:0x011e, B:30:0x006c, B:32:0x0070, B:33:0x0077, B:22:0x004b, B:24:0x0053), top: B:125:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0213 A[Catch: Exception -> 0x0230, TryCatch #0 {Exception -> 0x0230, blocks: (B:5:0x0004, B:8:0x000c, B:15:0x0024, B:18:0x002f, B:20:0x003f, B:26:0x005b, B:28:0x0062, B:34:0x007c, B:36:0x0082, B:38:0x0086, B:40:0x009d, B:42:0x00a6, B:44:0x00ae, B:45:0x00b6, B:48:0x00be, B:52:0x00cc, B:54:0x00d0, B:56:0x00dc, B:58:0x00e0, B:60:0x00f4, B:62:0x00fa, B:65:0x0103, B:67:0x0109, B:71:0x0126, B:73:0x012a, B:82:0x0157, B:84:0x015d, B:85:0x0165, B:87:0x016d, B:89:0x0175, B:90:0x017c, B:92:0x0186, B:97:0x01a5, B:99:0x01a9, B:101:0x01ad, B:103:0x01ba, B:104:0x01dc, B:106:0x01e0, B:108:0x01e4, B:110:0x01e8, B:113:0x01fa, B:115:0x0202, B:117:0x0213, B:119:0x021a, B:120:0x0225, B:121:0x022d, B:96:0x0191, B:77:0x0131, B:79:0x0139, B:81:0x0142, B:69:0x0113, B:70:0x011e, B:30:0x006c, B:32:0x0070, B:33:0x0077, B:22:0x004b, B:24:0x0053), top: B:125:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x011e A[Catch: Exception -> 0x0230, TryCatch #0 {Exception -> 0x0230, blocks: (B:5:0x0004, B:8:0x000c, B:15:0x0024, B:18:0x002f, B:20:0x003f, B:26:0x005b, B:28:0x0062, B:34:0x007c, B:36:0x0082, B:38:0x0086, B:40:0x009d, B:42:0x00a6, B:44:0x00ae, B:45:0x00b6, B:48:0x00be, B:52:0x00cc, B:54:0x00d0, B:56:0x00dc, B:58:0x00e0, B:60:0x00f4, B:62:0x00fa, B:65:0x0103, B:67:0x0109, B:71:0x0126, B:73:0x012a, B:82:0x0157, B:84:0x015d, B:85:0x0165, B:87:0x016d, B:89:0x0175, B:90:0x017c, B:92:0x0186, B:97:0x01a5, B:99:0x01a9, B:101:0x01ad, B:103:0x01ba, B:104:0x01dc, B:106:0x01e0, B:108:0x01e4, B:110:0x01e8, B:113:0x01fa, B:115:0x0202, B:117:0x0213, B:119:0x021a, B:120:0x0225, B:121:0x022d, B:96:0x0191, B:77:0x0131, B:79:0x0139, B:81:0x0142, B:69:0x0113, B:70:0x011e, B:30:0x006c, B:32:0x0070, B:33:0x0077, B:22:0x004b, B:24:0x0053), top: B:125:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0131 A[Catch: Exception -> 0x0230, TryCatch #0 {Exception -> 0x0230, blocks: (B:5:0x0004, B:8:0x000c, B:15:0x0024, B:18:0x002f, B:20:0x003f, B:26:0x005b, B:28:0x0062, B:34:0x007c, B:36:0x0082, B:38:0x0086, B:40:0x009d, B:42:0x00a6, B:44:0x00ae, B:45:0x00b6, B:48:0x00be, B:52:0x00cc, B:54:0x00d0, B:56:0x00dc, B:58:0x00e0, B:60:0x00f4, B:62:0x00fa, B:65:0x0103, B:67:0x0109, B:71:0x0126, B:73:0x012a, B:82:0x0157, B:84:0x015d, B:85:0x0165, B:87:0x016d, B:89:0x0175, B:90:0x017c, B:92:0x0186, B:97:0x01a5, B:99:0x01a9, B:101:0x01ad, B:103:0x01ba, B:104:0x01dc, B:106:0x01e0, B:108:0x01e4, B:110:0x01e8, B:113:0x01fa, B:115:0x0202, B:117:0x0213, B:119:0x021a, B:120:0x0225, B:121:0x022d, B:96:0x0191, B:77:0x0131, B:79:0x0139, B:81:0x0142, B:69:0x0113, B:70:0x011e, B:30:0x006c, B:32:0x0070, B:33:0x0077, B:22:0x004b, B:24:0x0053), top: B:125:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x015d A[Catch: Exception -> 0x0230, TryCatch #0 {Exception -> 0x0230, blocks: (B:5:0x0004, B:8:0x000c, B:15:0x0024, B:18:0x002f, B:20:0x003f, B:26:0x005b, B:28:0x0062, B:34:0x007c, B:36:0x0082, B:38:0x0086, B:40:0x009d, B:42:0x00a6, B:44:0x00ae, B:45:0x00b6, B:48:0x00be, B:52:0x00cc, B:54:0x00d0, B:56:0x00dc, B:58:0x00e0, B:60:0x00f4, B:62:0x00fa, B:65:0x0103, B:67:0x0109, B:71:0x0126, B:73:0x012a, B:82:0x0157, B:84:0x015d, B:85:0x0165, B:87:0x016d, B:89:0x0175, B:90:0x017c, B:92:0x0186, B:97:0x01a5, B:99:0x01a9, B:101:0x01ad, B:103:0x01ba, B:104:0x01dc, B:106:0x01e0, B:108:0x01e4, B:110:0x01e8, B:113:0x01fa, B:115:0x0202, B:117:0x0213, B:119:0x021a, B:120:0x0225, B:121:0x022d, B:96:0x0191, B:77:0x0131, B:79:0x0139, B:81:0x0142, B:69:0x0113, B:70:0x011e, B:30:0x006c, B:32:0x0070, B:33:0x0077, B:22:0x004b, B:24:0x0053), top: B:125:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0191 A[Catch: Exception -> 0x0230, TryCatch #0 {Exception -> 0x0230, blocks: (B:5:0x0004, B:8:0x000c, B:15:0x0024, B:18:0x002f, B:20:0x003f, B:26:0x005b, B:28:0x0062, B:34:0x007c, B:36:0x0082, B:38:0x0086, B:40:0x009d, B:42:0x00a6, B:44:0x00ae, B:45:0x00b6, B:48:0x00be, B:52:0x00cc, B:54:0x00d0, B:56:0x00dc, B:58:0x00e0, B:60:0x00f4, B:62:0x00fa, B:65:0x0103, B:67:0x0109, B:71:0x0126, B:73:0x012a, B:82:0x0157, B:84:0x015d, B:85:0x0165, B:87:0x016d, B:89:0x0175, B:90:0x017c, B:92:0x0186, B:97:0x01a5, B:99:0x01a9, B:101:0x01ad, B:103:0x01ba, B:104:0x01dc, B:106:0x01e0, B:108:0x01e4, B:110:0x01e8, B:113:0x01fa, B:115:0x0202, B:117:0x0213, B:119:0x021a, B:120:0x0225, B:121:0x022d, B:96:0x0191, B:77:0x0131, B:79:0x0139, B:81:0x0142, B:69:0x0113, B:70:0x011e, B:30:0x006c, B:32:0x0070, B:33:0x0077, B:22:0x004b, B:24:0x0053), top: B:125:0x0004 }] */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.quantummetric.instrument.internal.ak$35] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean m56233a(final android.view.View r12, final com.quantummetric.instrument.internal.C19963cc r13, com.quantummetric.instrument.internal.C20046v.a r14) {
        /*
            Method dump skipped, instructions count: 562
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.quantummetric.instrument.internal.C19915ak.m56233a(android.view.View, com.quantummetric.instrument.internal.cc, com.quantummetric.instrument.internal.v$a):boolean");
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m56235a(C19915ak c19915ak, int i14, int i15, boolean z14) {
        C19963cc c19963cc = f66585c.get(Integer.valueOf(i14));
        if (c19963cc instanceof C19957by) {
            C19957by c19957by = (C19957by) c19963cc;
            if (!c19957by.f67078v && c19915ak.f66611p.contains(Integer.valueOf(i15))) {
                if (c19957by.f67072s.contains(Integer.valueOf(i15))) {
                    return true;
                }
                if (!z14) {
                    c19957by.f67072s.add(Integer.valueOf(i15));
                }
            }
        }
        return false;
    }
}
