package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;
import androidx.appcompat.app.AbstractC1559a;
import androidx.appcompat.view.menu.C1594e;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.InterfaceC1708q;
import androidx.appcompat.widget.ScrollingTabContainerView;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import p330j.AbstractC35845b;
import p330j.C35844a;
import p330j.C35850g;
import p330j.C35851h;
import p423m3.C46023c1;
import p423m3.C46063m1;
import p423m3.C46071o1;
import p423m3.InterfaceC46067n1;
import p423m3.InterfaceC46075p1;

/* compiled from: WindowDecorActionBar.java */
/* renamed from: androidx.appcompat.app.y */
/* loaded from: classes.dex */
public class C1583y extends AbstractC1559a implements ActionBarOverlayLayout.InterfaceC1609d {

    /* renamed from: E */
    public static final Interpolator f7603E = new AccelerateInterpolator();

    /* renamed from: F */
    public static final Interpolator f7604F = new DecelerateInterpolator();

    /* renamed from: A */
    public boolean f7605A;

    /* renamed from: a */
    public Context f7609a;

    /* renamed from: b */
    public Context f7610b;

    /* renamed from: c */
    public Activity f7611c;

    /* renamed from: d */
    public ActionBarOverlayLayout f7612d;

    /* renamed from: e */
    public ActionBarContainer f7613e;

    /* renamed from: f */
    public InterfaceC1708q f7614f;

    /* renamed from: g */
    public ActionBarContextView f7615g;

    /* renamed from: h */
    public View f7616h;

    /* renamed from: i */
    public ScrollingTabContainerView f7617i;

    /* renamed from: l */
    public boolean f7620l;

    /* renamed from: m */
    public d f7621m;

    /* renamed from: n */
    public AbstractC35845b f7622n;

    /* renamed from: o */
    public AbstractC35845b.a f7623o;

    /* renamed from: p */
    public boolean f7624p;

    /* renamed from: r */
    public boolean f7626r;

    /* renamed from: u */
    public boolean f7629u;

    /* renamed from: v */
    public boolean f7630v;

    /* renamed from: w */
    public boolean f7631w;

    /* renamed from: y */
    public C35851h f7633y;

    /* renamed from: z */
    public boolean f7634z;

    /* renamed from: j */
    public ArrayList<Object> f7618j = new ArrayList<>();

    /* renamed from: k */
    public int f7619k = -1;

    /* renamed from: q */
    public ArrayList<AbstractC1559a.b> f7625q = new ArrayList<>();

    /* renamed from: s */
    public int f7627s = 0;

    /* renamed from: t */
    public boolean f7628t = true;

    /* renamed from: x */
    public boolean f7632x = true;

    /* renamed from: B */
    public final InterfaceC46067n1 f7606B = new a();

    /* renamed from: C */
    public final InterfaceC46067n1 f7607C = new b();

    /* renamed from: D */
    public final InterfaceC46075p1 f7608D = new c();

    /* compiled from: WindowDecorActionBar.java */
    /* renamed from: androidx.appcompat.app.y$a */
    public class a extends C46071o1 {
        public a() {
        }

        @Override // p423m3.InterfaceC46067n1
        /* renamed from: b */
        public void mo4978b(View view) {
            View view2;
            C1583y c1583y = C1583y.this;
            if (c1583y.f7628t && (view2 = c1583y.f7616h) != null) {
                view2.setTranslationY(0.0f);
                C1583y.this.f7613e.setTranslationY(0.0f);
            }
            C1583y.this.f7613e.setVisibility(8);
            C1583y.this.f7613e.setTransitioning(false);
            C1583y c1583y2 = C1583y.this;
            c1583y2.f7633y = null;
            c1583y2.m5110F();
            ActionBarOverlayLayout actionBarOverlayLayout = C1583y.this.f7612d;
            if (actionBarOverlayLayout != null) {
                C46023c1.m145015k0(actionBarOverlayLayout);
            }
        }
    }

    /* compiled from: WindowDecorActionBar.java */
    /* renamed from: androidx.appcompat.app.y$b */
    public class b extends C46071o1 {
        public b() {
        }

        @Override // p423m3.InterfaceC46067n1
        /* renamed from: b */
        public void mo4978b(View view) {
            C1583y c1583y = C1583y.this;
            c1583y.f7633y = null;
            c1583y.f7613e.requestLayout();
        }
    }

    /* compiled from: WindowDecorActionBar.java */
    /* renamed from: androidx.appcompat.app.y$c */
    public class c implements InterfaceC46075p1 {
        public c() {
        }

        @Override // p423m3.InterfaceC46075p1
        /* renamed from: a */
        public void mo5129a(View view) {
            ((View) C1583y.this.f7613e.getParent()).invalidate();
        }
    }

    /* compiled from: WindowDecorActionBar.java */
    /* renamed from: androidx.appcompat.app.y$d */
    public class d extends AbstractC35845b implements C1594e.a {

        /* renamed from: f */
        public final Context f7638f;

        /* renamed from: g */
        public final C1594e f7639g;

        /* renamed from: h */
        public AbstractC35845b.a f7640h;

        /* renamed from: i */
        public WeakReference<View> f7641i;

        public d(Context context, AbstractC35845b.a aVar) {
            this.f7638f = context;
            this.f7640h = aVar;
            C1594e c1594eM5244T = new C1594e(context).m5244T(1);
            this.f7639g = c1594eM5244T;
            c1594eM5244T.mo5243S(this);
        }

        @Override // androidx.appcompat.view.menu.C1594e.a
        /* renamed from: a */
        public boolean mo4912a(@NonNull C1594e c1594e, @NonNull MenuItem menuItem) {
            AbstractC35845b.a aVar = this.f7640h;
            if (aVar != null) {
                return aVar.mo4986d(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.C1594e.a
        /* renamed from: b */
        public void mo4915b(@NonNull C1594e c1594e) {
            if (this.f7640h == null) {
                return;
            }
            mo5136k();
            C1583y.this.f7615g.m5344l();
        }

        @Override // p330j.AbstractC35845b
        /* renamed from: c */
        public void mo5130c() {
            C1583y c1583y = C1583y.this;
            if (c1583y.f7621m != this) {
                return;
            }
            if (C1583y.m5108E(c1583y.f7629u, c1583y.f7630v, false)) {
                this.f7640h.mo4983a(this);
            } else {
                C1583y c1583y2 = C1583y.this;
                c1583y2.f7622n = this;
                c1583y2.f7623o = this.f7640h;
            }
            this.f7640h = null;
            C1583y.this.m5109D(false);
            C1583y.this.f7615g.m5339g();
            C1583y c1583y3 = C1583y.this;
            c1583y3.f7612d.setHideOnContentScrollEnabled(c1583y3.f7605A);
            C1583y.this.f7621m = null;
        }

        @Override // p330j.AbstractC35845b
        /* renamed from: d */
        public View mo5131d() {
            WeakReference<View> weakReference = this.f7641i;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // p330j.AbstractC35845b
        /* renamed from: e */
        public Menu mo5132e() {
            return this.f7639g;
        }

        @Override // p330j.AbstractC35845b
        /* renamed from: f */
        public MenuInflater mo5133f() {
            return new C35850g(this.f7638f);
        }

        @Override // p330j.AbstractC35845b
        /* renamed from: g */
        public CharSequence mo5134g() {
            return C1583y.this.f7615g.getSubtitle();
        }

        @Override // p330j.AbstractC35845b
        /* renamed from: i */
        public CharSequence mo5135i() {
            return C1583y.this.f7615g.getTitle();
        }

        @Override // p330j.AbstractC35845b
        /* renamed from: k */
        public void mo5136k() {
            if (C1583y.this.f7621m != this) {
                return;
            }
            this.f7639g.m5260e0();
            try {
                this.f7640h.mo4984b(this, this.f7639g);
            } finally {
                this.f7639g.m5258d0();
            }
        }

        @Override // p330j.AbstractC35845b
        /* renamed from: l */
        public boolean mo5137l() {
            return C1583y.this.f7615g.m5342j();
        }

        @Override // p330j.AbstractC35845b
        /* renamed from: m */
        public void mo5138m(View view) {
            C1583y.this.f7615g.setCustomView(view);
            this.f7641i = new WeakReference<>(view);
        }

        @Override // p330j.AbstractC35845b
        /* renamed from: n */
        public void mo5139n(int i14) {
            mo5140o(C1583y.this.f7609a.getResources().getString(i14));
        }

        @Override // p330j.AbstractC35845b
        /* renamed from: o */
        public void mo5140o(CharSequence charSequence) {
            C1583y.this.f7615g.setSubtitle(charSequence);
        }

        @Override // p330j.AbstractC35845b
        /* renamed from: q */
        public void mo5141q(int i14) {
            mo5142r(C1583y.this.f7609a.getResources().getString(i14));
        }

        @Override // p330j.AbstractC35845b
        /* renamed from: r */
        public void mo5142r(CharSequence charSequence) {
            C1583y.this.f7615g.setTitle(charSequence);
        }

        @Override // p330j.AbstractC35845b
        /* renamed from: s */
        public void mo5143s(boolean z14) {
            super.mo5143s(z14);
            C1583y.this.f7615g.setTitleOptional(z14);
        }

        /* renamed from: t */
        public boolean m5144t() {
            this.f7639g.m5260e0();
            try {
                return this.f7640h.mo4985c(this, this.f7639g);
            } finally {
                this.f7639g.m5258d0();
            }
        }
    }

    public C1583y(Activity activity, boolean z14) {
        this.f7611c = activity;
        View decorView = activity.getWindow().getDecorView();
        m5116L(decorView);
        if (z14) {
            return;
        }
        this.f7616h = decorView.findViewById(R.id.content);
    }

    /* renamed from: E */
    public static boolean m5108E(boolean z14, boolean z15, boolean z16) {
        if (z16) {
            return true;
        }
        return (z14 || z15) ? false : true;
    }

    @Override // androidx.appcompat.app.AbstractC1559a
    /* renamed from: A */
    public void mo5002A(CharSequence charSequence) {
        this.f7614f.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.AbstractC1559a
    /* renamed from: B */
    public void mo5003B() {
        if (this.f7629u) {
            this.f7629u = false;
            m5123S(false);
        }
    }

    @Override // androidx.appcompat.app.AbstractC1559a
    /* renamed from: C */
    public AbstractC35845b mo5004C(AbstractC35845b.a aVar) {
        d dVar = this.f7621m;
        if (dVar != null) {
            dVar.mo5130c();
        }
        this.f7612d.setHideOnContentScrollEnabled(false);
        this.f7615g.m5343k();
        d dVar2 = new d(this.f7615g.getContext(), aVar);
        if (!dVar2.m5144t()) {
            return null;
        }
        this.f7621m = dVar2;
        dVar2.mo5136k();
        this.f7615g.m5340h(dVar2);
        m5109D(true);
        return dVar2;
    }

    /* renamed from: D */
    public void m5109D(boolean z14) {
        C46063m1 c46063m1Mo5332f;
        C46063m1 c46063m1Mo5332f2;
        if (z14) {
            m5122R();
        } else {
            m5115K();
        }
        if (!m5121Q()) {
            if (z14) {
                this.f7614f.mo5725o(4);
                this.f7615g.setVisibility(0);
                return;
            } else {
                this.f7614f.mo5725o(0);
                this.f7615g.setVisibility(8);
                return;
            }
        }
        if (z14) {
            c46063m1Mo5332f = this.f7614f.mo5729s(4, 100L);
            c46063m1Mo5332f2 = this.f7615g.mo5332f(0, 200L);
        } else {
            C46063m1 c46063m1Mo5729s = this.f7614f.mo5729s(0, 200L);
            c46063m1Mo5332f = this.f7615g.mo5332f(8, 100L);
            c46063m1Mo5332f2 = c46063m1Mo5729s;
        }
        C35851h c35851h = new C35851h();
        c35851h.m107202d(c46063m1Mo5332f, c46063m1Mo5332f2);
        c35851h.m107206h();
    }

    /* renamed from: F */
    public void m5110F() {
        AbstractC35845b.a aVar = this.f7623o;
        if (aVar != null) {
            aVar.mo4983a(this.f7622n);
            this.f7622n = null;
            this.f7623o = null;
        }
    }

    /* renamed from: G */
    public void m5111G(boolean z14) {
        View view;
        C35851h c35851h = this.f7633y;
        if (c35851h != null) {
            c35851h.m107199a();
        }
        if (this.f7627s != 0 || (!this.f7634z && !z14)) {
            this.f7606B.mo4978b(null);
            return;
        }
        this.f7613e.setAlpha(1.0f);
        this.f7613e.setTransitioning(true);
        C35851h c35851h2 = new C35851h();
        float f14 = -this.f7613e.getHeight();
        if (z14) {
            this.f7613e.getLocationInWindow(new int[]{0, 0});
            f14 -= r5[1];
        }
        C46063m1 c46063m1M145341l = C46023c1.m145002e(this.f7613e).m145341l(f14);
        c46063m1M145341l.m145339j(this.f7608D);
        c35851h2.m107201c(c46063m1M145341l);
        if (this.f7628t && (view = this.f7616h) != null) {
            c35851h2.m107201c(C46023c1.m145002e(view).m145341l(f14));
        }
        c35851h2.m107204f(f7603E);
        c35851h2.m107203e(250L);
        c35851h2.m107205g(this.f7606B);
        this.f7633y = c35851h2;
        c35851h2.m107206h();
    }

    /* renamed from: H */
    public void m5112H(boolean z14) {
        View view;
        View view2;
        C35851h c35851h = this.f7633y;
        if (c35851h != null) {
            c35851h.m107199a();
        }
        this.f7613e.setVisibility(0);
        if (this.f7627s == 0 && (this.f7634z || z14)) {
            this.f7613e.setTranslationY(0.0f);
            float f14 = -this.f7613e.getHeight();
            if (z14) {
                this.f7613e.getLocationInWindow(new int[]{0, 0});
                f14 -= r5[1];
            }
            this.f7613e.setTranslationY(f14);
            C35851h c35851h2 = new C35851h();
            C46063m1 c46063m1M145341l = C46023c1.m145002e(this.f7613e).m145341l(0.0f);
            c46063m1M145341l.m145339j(this.f7608D);
            c35851h2.m107201c(c46063m1M145341l);
            if (this.f7628t && (view2 = this.f7616h) != null) {
                view2.setTranslationY(f14);
                c35851h2.m107201c(C46023c1.m145002e(this.f7616h).m145341l(0.0f));
            }
            c35851h2.m107204f(f7604F);
            c35851h2.m107203e(250L);
            c35851h2.m107205g(this.f7607C);
            this.f7633y = c35851h2;
            c35851h2.m107206h();
        } else {
            this.f7613e.setAlpha(1.0f);
            this.f7613e.setTranslationY(0.0f);
            if (this.f7628t && (view = this.f7616h) != null) {
                view.setTranslationY(0.0f);
            }
            this.f7607C.mo4978b(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f7612d;
        if (actionBarOverlayLayout != null) {
            C46023c1.m145015k0(actionBarOverlayLayout);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: I */
    public final InterfaceC1708q m5113I(View view) {
        if (view instanceof InterfaceC1708q) {
            return (InterfaceC1708q) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append("Can't make a decor toolbar out of ");
        sb4.append(view != 0 ? view.getClass().getSimpleName() : "null");
        throw new IllegalStateException(sb4.toString());
    }

    /* renamed from: J */
    public int m5114J() {
        return this.f7614f.mo5721k();
    }

    /* renamed from: K */
    public final void m5115K() {
        if (this.f7631w) {
            this.f7631w = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f7612d;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            m5123S(false);
        }
    }

    /* renamed from: L */
    public final void m5116L(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(C1533R.id.decor_content_parent);
        this.f7612d = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f7614f = m5113I(view.findViewById(C1533R.id.action_bar));
        this.f7615g = (ActionBarContextView) view.findViewById(C1533R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(C1533R.id.action_bar_container);
        this.f7613e = actionBarContainer;
        InterfaceC1708q interfaceC1708q = this.f7614f;
        if (interfaceC1708q == null || this.f7615g == null || actionBarContainer == null) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f7609a = interfaceC1708q.getContext();
        boolean z14 = (this.f7614f.mo5726p() & 4) != 0;
        if (z14) {
            this.f7620l = true;
        }
        C35844a c35844aM107168b = C35844a.m107168b(this.f7609a);
        m5120P(c35844aM107168b.m107169a() || z14);
        m5118N(c35844aM107168b.m107174g());
        TypedArray typedArrayObtainStyledAttributes = this.f7609a.obtainStyledAttributes(null, C1533R.styleable.ActionBar, C1533R.attr.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(C1533R.styleable.ActionBar_hideOnContentScroll, false)) {
            m5119O(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1533R.styleable.ActionBar_elevation, 0);
        if (dimensionPixelSize != 0) {
            mo5022w(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: M */
    public void m5117M(int i14, int i15) {
        int iMo5726p = this.f7614f.mo5726p();
        if ((i15 & 4) != 0) {
            this.f7620l = true;
        }
        this.f7614f.mo5720j((i14 & i15) | ((~i15) & iMo5726p));
    }

    /* renamed from: N */
    public final void m5118N(boolean z14) {
        this.f7626r = z14;
        if (z14) {
            this.f7613e.setTabContainer(null);
            this.f7614f.mo5732v(this.f7617i);
        } else {
            this.f7614f.mo5732v(null);
            this.f7613e.setTabContainer(this.f7617i);
        }
        boolean z15 = m5114J() == 2;
        ScrollingTabContainerView scrollingTabContainerView = this.f7617i;
        if (scrollingTabContainerView != null) {
            if (z15) {
                scrollingTabContainerView.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.f7612d;
                if (actionBarOverlayLayout != null) {
                    C46023c1.m145015k0(actionBarOverlayLayout);
                }
            } else {
                scrollingTabContainerView.setVisibility(8);
            }
        }
        this.f7614f.mo5723m(!this.f7626r && z15);
        this.f7612d.setHasNonEmbeddedTabs(!this.f7626r && z15);
    }

    /* renamed from: O */
    public void m5119O(boolean z14) {
        if (z14 && !this.f7612d.m5362r()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        }
        this.f7605A = z14;
        this.f7612d.setHideOnContentScrollEnabled(z14);
    }

    /* renamed from: P */
    public void m5120P(boolean z14) {
        this.f7614f.mo5731u(z14);
    }

    /* renamed from: Q */
    public final boolean m5121Q() {
        return this.f7613e.isLaidOut();
    }

    /* renamed from: R */
    public final void m5122R() {
        if (this.f7631w) {
            return;
        }
        this.f7631w = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.f7612d;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setShowingForActionMode(true);
        }
        m5123S(false);
    }

    /* renamed from: S */
    public final void m5123S(boolean z14) {
        if (m5108E(this.f7629u, this.f7630v, this.f7631w)) {
            if (this.f7632x) {
                return;
            }
            this.f7632x = true;
            m5112H(z14);
            return;
        }
        if (this.f7632x) {
            this.f7632x = false;
            m5111G(z14);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC1609d
    /* renamed from: a */
    public void mo5124a() {
        if (this.f7630v) {
            this.f7630v = false;
            m5123S(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC1609d
    /* renamed from: c */
    public void mo5126c() {
        if (this.f7630v) {
            return;
        }
        this.f7630v = true;
        m5123S(true);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC1609d
    /* renamed from: d */
    public void mo5127d() {
        C35851h c35851h = this.f7633y;
        if (c35851h != null) {
            c35851h.m107199a();
            this.f7633y = null;
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC1609d
    /* renamed from: e */
    public void mo5128e(boolean z14) {
        this.f7628t = z14;
    }

    @Override // androidx.appcompat.app.AbstractC1559a
    /* renamed from: g */
    public boolean mo5006g() {
        InterfaceC1708q interfaceC1708q = this.f7614f;
        if (interfaceC1708q == null || !interfaceC1708q.mo5719i()) {
            return false;
        }
        this.f7614f.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.AbstractC1559a
    /* renamed from: h */
    public void mo5007h(boolean z14) {
        if (z14 == this.f7624p) {
            return;
        }
        this.f7624p = z14;
        int size = this.f7625q.size();
        for (int i14 = 0; i14 < size; i14++) {
            this.f7625q.get(i14).onMenuVisibilityChanged(z14);
        }
    }

    @Override // androidx.appcompat.app.AbstractC1559a
    /* renamed from: i */
    public int mo5008i() {
        return this.f7614f.mo5726p();
    }

    @Override // androidx.appcompat.app.AbstractC1559a
    /* renamed from: j */
    public Context mo5009j() {
        if (this.f7610b == null) {
            TypedValue typedValue = new TypedValue();
            this.f7609a.getTheme().resolveAttribute(C1533R.attr.actionBarWidgetTheme, typedValue, true);
            int i14 = typedValue.resourceId;
            if (i14 != 0) {
                this.f7610b = new ContextThemeWrapper(this.f7609a, i14);
            } else {
                this.f7610b = this.f7609a;
            }
        }
        return this.f7610b;
    }

    @Override // androidx.appcompat.app.AbstractC1559a
    /* renamed from: k */
    public void mo5010k() {
        if (this.f7629u) {
            return;
        }
        this.f7629u = true;
        m5123S(false);
    }

    @Override // androidx.appcompat.app.AbstractC1559a
    /* renamed from: m */
    public void mo5012m(Configuration configuration) {
        m5118N(C35844a.m107168b(this.f7609a).m107174g());
    }

    @Override // androidx.appcompat.app.AbstractC1559a
    /* renamed from: o */
    public boolean mo5014o(int i14, KeyEvent keyEvent) {
        Menu menuMo5132e;
        d dVar = this.f7621m;
        if (dVar == null || (menuMo5132e = dVar.mo5132e()) == null) {
            return false;
        }
        menuMo5132e.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuMo5132e.performShortcut(i14, keyEvent, 0);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC1609d
    public void onWindowVisibilityChanged(int i14) {
        this.f7627s = i14;
    }

    @Override // androidx.appcompat.app.AbstractC1559a
    /* renamed from: r */
    public void mo5017r(Drawable drawable) {
        this.f7613e.setPrimaryBackground(drawable);
    }

    @Override // androidx.appcompat.app.AbstractC1559a
    /* renamed from: s */
    public void mo5018s(boolean z14) {
        if (this.f7620l) {
            return;
        }
        mo5019t(z14);
    }

    @Override // androidx.appcompat.app.AbstractC1559a
    /* renamed from: t */
    public void mo5019t(boolean z14) {
        m5117M(z14 ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.AbstractC1559a
    /* renamed from: u */
    public void mo5020u(boolean z14) {
        m5117M(z14 ? 2 : 0, 2);
    }

    @Override // androidx.appcompat.app.AbstractC1559a
    /* renamed from: v */
    public void mo5021v(boolean z14) {
        m5117M(z14 ? 8 : 0, 8);
    }

    @Override // androidx.appcompat.app.AbstractC1559a
    /* renamed from: w */
    public void mo5022w(float f14) {
        C46023c1.m145037v0(this.f7613e, f14);
    }

    @Override // androidx.appcompat.app.AbstractC1559a
    /* renamed from: x */
    public void mo5023x(int i14) {
        this.f7614f.mo5734x(i14);
    }

    @Override // androidx.appcompat.app.AbstractC1559a
    /* renamed from: y */
    public void mo5024y(boolean z14) {
        C35851h c35851h;
        this.f7634z = z14;
        if (z14 || (c35851h = this.f7633y) == null) {
            return;
        }
        c35851h.m107199a();
    }

    @Override // androidx.appcompat.app.AbstractC1559a
    /* renamed from: z */
    public void mo5025z(CharSequence charSequence) {
        this.f7614f.setTitle(charSequence);
    }

    public C1583y(Dialog dialog) {
        m5116L(dialog.getWindow().getDecorView());
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC1609d
    /* renamed from: b */
    public void mo5125b() {
    }
}
