package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.appcompat.C1533R;
import androidx.appcompat.view.menu.C1594e;
import androidx.appcompat.view.menu.InterfaceC1598i;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.card.MaterialCardView;
import p273h.C31123a;
import p365k.C38508a;
import p423m3.C46023c1;
import p423m3.C46063m1;
import p423m3.C46071o1;

/* compiled from: ToolbarWidgetWrapper.java */
/* renamed from: androidx.appcompat.widget.j0 */
/* loaded from: classes.dex */
public class C1697j0 implements InterfaceC1708q {

    /* renamed from: a */
    public Toolbar f8308a;

    /* renamed from: b */
    public int f8309b;

    /* renamed from: c */
    public View f8310c;

    /* renamed from: d */
    public View f8311d;

    /* renamed from: e */
    public Drawable f8312e;

    /* renamed from: f */
    public Drawable f8313f;

    /* renamed from: g */
    public Drawable f8314g;

    /* renamed from: h */
    public boolean f8315h;

    /* renamed from: i */
    public CharSequence f8316i;

    /* renamed from: j */
    public CharSequence f8317j;

    /* renamed from: k */
    public CharSequence f8318k;

    /* renamed from: l */
    public Window.Callback f8319l;

    /* renamed from: m */
    public boolean f8320m;

    /* renamed from: n */
    public ActionMenuPresenter f8321n;

    /* renamed from: o */
    public int f8322o;

    /* renamed from: p */
    public int f8323p;

    /* renamed from: q */
    public Drawable f8324q;

    /* compiled from: ToolbarWidgetWrapper.java */
    /* renamed from: androidx.appcompat.widget.j0$a */
    public class a implements View.OnClickListener {

        /* renamed from: d */
        public final C38508a f8325d;

        public a() {
            this.f8325d = new C38508a(C1697j0.this.f8308a.getContext(), 0, R.id.home, 0, 0, C1697j0.this.f8316i);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C1697j0 c1697j0 = C1697j0.this;
            Window.Callback callback = c1697j0.f8319l;
            if (callback == null || !c1697j0.f8320m) {
                return;
            }
            callback.onMenuItemSelected(0, this.f8325d);
        }
    }

    /* compiled from: ToolbarWidgetWrapper.java */
    /* renamed from: androidx.appcompat.widget.j0$b */
    public class b extends C46071o1 {

        /* renamed from: a */
        public boolean f8327a = false;

        /* renamed from: b */
        public final /* synthetic */ int f8328b;

        public b(int i14) {
            this.f8328b = i14;
        }

        @Override // p423m3.C46071o1, p423m3.InterfaceC46067n1
        /* renamed from: a */
        public void mo5333a(View view) {
            this.f8327a = true;
        }

        @Override // p423m3.InterfaceC46067n1
        /* renamed from: b */
        public void mo4978b(View view) {
            if (this.f8327a) {
                return;
            }
            C1697j0.this.f8308a.setVisibility(this.f8328b);
        }

        @Override // p423m3.C46071o1, p423m3.InterfaceC46067n1
        /* renamed from: c */
        public void mo4979c(View view) {
            C1697j0.this.f8308a.setVisibility(0);
        }
    }

    public C1697j0(Toolbar toolbar, boolean z14) {
        this(toolbar, z14, C1533R.string.abc_action_bar_up_description, C1533R.drawable.abc_ic_ab_back_material);
    }

    /* renamed from: A */
    public void m5700A(View view) {
        View view2 = this.f8311d;
        if (view2 != null && (this.f8309b & 16) != 0) {
            this.f8308a.removeView(view2);
        }
        this.f8311d = view;
        if (view == null || (this.f8309b & 16) == 0) {
            return;
        }
        this.f8308a.addView(view);
    }

    /* renamed from: B */
    public void m5701B(int i14) {
        if (i14 == this.f8323p) {
            return;
        }
        this.f8323p = i14;
        if (TextUtils.isEmpty(this.f8308a.getNavigationContentDescription())) {
            m5703D(this.f8323p);
        }
    }

    /* renamed from: C */
    public void m5702C(Drawable drawable) {
        this.f8313f = drawable;
        m5710K();
    }

    /* renamed from: D */
    public void m5703D(int i14) {
        m5704E(i14 == 0 ? null : getContext().getString(i14));
    }

    /* renamed from: E */
    public void m5704E(CharSequence charSequence) {
        this.f8318k = charSequence;
        m5708I();
    }

    /* renamed from: F */
    public void m5705F(Drawable drawable) {
        this.f8314g = drawable;
        m5709J();
    }

    /* renamed from: G */
    public void m5706G(CharSequence charSequence) {
        this.f8317j = charSequence;
        if ((this.f8309b & 8) != 0) {
            this.f8308a.setSubtitle(charSequence);
        }
    }

    /* renamed from: H */
    public final void m5707H(CharSequence charSequence) {
        this.f8316i = charSequence;
        if ((this.f8309b & 8) != 0) {
            this.f8308a.setTitle(charSequence);
            if (this.f8315h) {
                C46023c1.m145027q0(this.f8308a.getRootView(), charSequence);
            }
        }
    }

    /* renamed from: I */
    public final void m5708I() {
        if ((this.f8309b & 4) != 0) {
            if (TextUtils.isEmpty(this.f8318k)) {
                this.f8308a.setNavigationContentDescription(this.f8323p);
            } else {
                this.f8308a.setNavigationContentDescription(this.f8318k);
            }
        }
    }

    /* renamed from: J */
    public final void m5709J() {
        if ((this.f8309b & 4) == 0) {
            this.f8308a.setNavigationIcon((Drawable) null);
            return;
        }
        Toolbar toolbar = this.f8308a;
        Drawable drawable = this.f8314g;
        if (drawable == null) {
            drawable = this.f8324q;
        }
        toolbar.setNavigationIcon(drawable);
    }

    /* renamed from: K */
    public final void m5710K() {
        Drawable drawable;
        int i14 = this.f8309b;
        if ((i14 & 2) == 0) {
            drawable = null;
        } else if ((i14 & 1) == 0 || (drawable = this.f8313f) == null) {
            drawable = this.f8312e;
        }
        this.f8308a.setLogo(drawable);
    }

    @Override // androidx.appcompat.widget.InterfaceC1708q
    /* renamed from: a */
    public boolean mo5711a() {
        return this.f8308a.canShowOverflowMenu();
    }

    @Override // androidx.appcompat.widget.InterfaceC1708q
    /* renamed from: b */
    public void mo5712b(Drawable drawable) {
        this.f8308a.setBackground(drawable);
    }

    @Override // androidx.appcompat.widget.InterfaceC1708q
    /* renamed from: c */
    public boolean mo5713c() {
        return this.f8308a.showOverflowMenu();
    }

    @Override // androidx.appcompat.widget.InterfaceC1708q
    public void collapseActionView() {
        this.f8308a.collapseActionView();
    }

    @Override // androidx.appcompat.widget.InterfaceC1708q
    /* renamed from: d */
    public boolean mo5714d() {
        return this.f8308a.isOverflowMenuShowing();
    }

    @Override // androidx.appcompat.widget.InterfaceC1708q
    /* renamed from: e */
    public boolean mo5715e() {
        return this.f8308a.hideOverflowMenu();
    }

    @Override // androidx.appcompat.widget.InterfaceC1708q
    /* renamed from: f */
    public void mo5716f(Menu menu, InterfaceC1598i.a aVar) {
        if (this.f8321n == null) {
            ActionMenuPresenter actionMenuPresenter = new ActionMenuPresenter(this.f8308a.getContext());
            this.f8321n = actionMenuPresenter;
            actionMenuPresenter.m5191p(C1533R.id.action_menu_presenter);
        }
        this.f8321n.mo5184i(aVar);
        this.f8308a.setMenu((C1594e) menu, this.f8321n);
    }

    @Override // androidx.appcompat.widget.InterfaceC1708q
    /* renamed from: g */
    public void mo5717g() {
        this.f8320m = true;
    }

    @Override // androidx.appcompat.widget.InterfaceC1708q
    public Context getContext() {
        return this.f8308a.getContext();
    }

    @Override // androidx.appcompat.widget.InterfaceC1708q
    public CharSequence getTitle() {
        return this.f8308a.getTitle();
    }

    @Override // androidx.appcompat.widget.InterfaceC1708q
    /* renamed from: h */
    public boolean mo5718h() {
        return this.f8308a.isOverflowMenuShowPending();
    }

    @Override // androidx.appcompat.widget.InterfaceC1708q
    /* renamed from: i */
    public boolean mo5719i() {
        return this.f8308a.hasExpandedActionView();
    }

    @Override // androidx.appcompat.widget.InterfaceC1708q
    /* renamed from: j */
    public void mo5720j(int i14) {
        View view;
        int i15 = this.f8309b ^ i14;
        this.f8309b = i14;
        if (i15 != 0) {
            if ((i15 & 4) != 0) {
                if ((i14 & 4) != 0) {
                    m5708I();
                }
                m5709J();
            }
            if ((i15 & 3) != 0) {
                m5710K();
            }
            if ((i15 & 8) != 0) {
                if ((i14 & 8) != 0) {
                    this.f8308a.setTitle(this.f8316i);
                    this.f8308a.setSubtitle(this.f8317j);
                } else {
                    this.f8308a.setTitle((CharSequence) null);
                    this.f8308a.setSubtitle((CharSequence) null);
                }
            }
            if ((i15 & 16) == 0 || (view = this.f8311d) == null) {
                return;
            }
            if ((i14 & 16) != 0) {
                this.f8308a.addView(view);
            } else {
                this.f8308a.removeView(view);
            }
        }
    }

    @Override // androidx.appcompat.widget.InterfaceC1708q
    /* renamed from: k */
    public int mo5721k() {
        return this.f8322o;
    }

    @Override // androidx.appcompat.widget.InterfaceC1708q
    /* renamed from: l */
    public void mo5722l() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.InterfaceC1708q
    /* renamed from: m */
    public void mo5723m(boolean z14) {
        this.f8308a.setCollapsible(z14);
    }

    @Override // androidx.appcompat.widget.InterfaceC1708q
    /* renamed from: n */
    public void mo5724n() {
        this.f8308a.dismissPopupMenus();
    }

    @Override // androidx.appcompat.widget.InterfaceC1708q
    /* renamed from: o */
    public void mo5725o(int i14) {
        this.f8308a.setVisibility(i14);
    }

    @Override // androidx.appcompat.widget.InterfaceC1708q
    /* renamed from: p */
    public int mo5726p() {
        return this.f8309b;
    }

    @Override // androidx.appcompat.widget.InterfaceC1708q
    /* renamed from: q */
    public void mo5727q() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.InterfaceC1708q
    /* renamed from: r */
    public Menu mo5728r() {
        return this.f8308a.getMenu();
    }

    @Override // androidx.appcompat.widget.InterfaceC1708q
    /* renamed from: s */
    public C46063m1 mo5729s(int i14, long j14) {
        return C46023c1.m145002e(this.f8308a).m145331b(i14 == 0 ? 1.0f : 0.0f).m145334e(j14).m145336g(new b(i14));
    }

    @Override // androidx.appcompat.widget.InterfaceC1708q
    public void setIcon(int i14) {
        setIcon(i14 != 0 ? C31123a.m92802b(getContext(), i14) : null);
    }

    @Override // androidx.appcompat.widget.InterfaceC1708q
    public void setTitle(CharSequence charSequence) {
        this.f8315h = true;
        m5707H(charSequence);
    }

    @Override // androidx.appcompat.widget.InterfaceC1708q
    public void setWindowCallback(Window.Callback callback) {
        this.f8319l = callback;
    }

    @Override // androidx.appcompat.widget.InterfaceC1708q
    public void setWindowTitle(CharSequence charSequence) {
        if (this.f8315h) {
            return;
        }
        m5707H(charSequence);
    }

    @Override // androidx.appcompat.widget.InterfaceC1708q
    /* renamed from: t */
    public ViewGroup mo5730t() {
        return this.f8308a;
    }

    @Override // androidx.appcompat.widget.InterfaceC1708q
    /* renamed from: v */
    public void mo5732v(ScrollingTabContainerView scrollingTabContainerView) {
        View view = this.f8310c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f8308a;
            if (parent == toolbar) {
                toolbar.removeView(this.f8310c);
            }
        }
        this.f8310c = scrollingTabContainerView;
        if (scrollingTabContainerView == null || this.f8322o != 2) {
            return;
        }
        this.f8308a.addView(scrollingTabContainerView, 0);
        Toolbar.C1675g c1675g = (Toolbar.C1675g) this.f8310c.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) c1675g).width = -2;
        ((ViewGroup.MarginLayoutParams) c1675g).height = -2;
        c1675g.f7543a = MaterialCardView.CHECKED_ICON_GRAVITY_BOTTOM_START;
        scrollingTabContainerView.setAllowCollapse(true);
    }

    @Override // androidx.appcompat.widget.InterfaceC1708q
    /* renamed from: w */
    public void mo5733w(int i14) {
        m5702C(i14 != 0 ? C31123a.m92802b(getContext(), i14) : null);
    }

    @Override // androidx.appcompat.widget.InterfaceC1708q
    /* renamed from: x */
    public void mo5734x(int i14) {
        m5705F(i14 != 0 ? C31123a.m92802b(getContext(), i14) : null);
    }

    @Override // androidx.appcompat.widget.InterfaceC1708q
    /* renamed from: y */
    public void mo5735y(InterfaceC1598i.a aVar, C1594e.a aVar2) {
        this.f8308a.setMenuCallbacks(aVar, aVar2);
    }

    /* renamed from: z */
    public final int m5736z() {
        if (this.f8308a.getNavigationIcon() == null) {
            return 11;
        }
        this.f8324q = this.f8308a.getNavigationIcon();
        return 15;
    }

    public C1697j0(Toolbar toolbar, boolean z14, int i14, int i15) {
        Drawable drawable;
        this.f8322o = 0;
        this.f8323p = 0;
        this.f8308a = toolbar;
        this.f8316i = toolbar.getTitle();
        this.f8317j = toolbar.getSubtitle();
        this.f8315h = this.f8316i != null;
        this.f8314g = toolbar.getNavigationIcon();
        C1689f0 c1689f0M5657v = C1689f0.m5657v(toolbar.getContext(), null, C1533R.styleable.ActionBar, C1533R.attr.actionBarStyle, 0);
        this.f8324q = c1689f0M5657v.m5664g(C1533R.styleable.ActionBar_homeAsUpIndicator);
        if (z14) {
            CharSequence charSequenceM5673p = c1689f0M5657v.m5673p(C1533R.styleable.ActionBar_title);
            if (!TextUtils.isEmpty(charSequenceM5673p)) {
                setTitle(charSequenceM5673p);
            }
            CharSequence charSequenceM5673p2 = c1689f0M5657v.m5673p(C1533R.styleable.ActionBar_subtitle);
            if (!TextUtils.isEmpty(charSequenceM5673p2)) {
                m5706G(charSequenceM5673p2);
            }
            Drawable drawableM5664g = c1689f0M5657v.m5664g(C1533R.styleable.ActionBar_logo);
            if (drawableM5664g != null) {
                m5702C(drawableM5664g);
            }
            Drawable drawableM5664g2 = c1689f0M5657v.m5664g(C1533R.styleable.ActionBar_icon);
            if (drawableM5664g2 != null) {
                setIcon(drawableM5664g2);
            }
            if (this.f8314g == null && (drawable = this.f8324q) != null) {
                m5705F(drawable);
            }
            mo5720j(c1689f0M5657v.m5668k(C1533R.styleable.ActionBar_displayOptions, 0));
            int iM5671n = c1689f0M5657v.m5671n(C1533R.styleable.ActionBar_customNavigationLayout, 0);
            if (iM5671n != 0) {
                m5700A(LayoutInflater.from(this.f8308a.getContext()).inflate(iM5671n, (ViewGroup) this.f8308a, false));
                mo5720j(this.f8309b | 16);
            }
            int iM5670m = c1689f0M5657v.m5670m(C1533R.styleable.ActionBar_height, 0);
            if (iM5670m > 0) {
                ViewGroup.LayoutParams layoutParams = this.f8308a.getLayoutParams();
                layoutParams.height = iM5670m;
                this.f8308a.setLayoutParams(layoutParams);
            }
            int iM5662e = c1689f0M5657v.m5662e(C1533R.styleable.ActionBar_contentInsetStart, -1);
            int iM5662e2 = c1689f0M5657v.m5662e(C1533R.styleable.ActionBar_contentInsetEnd, -1);
            if (iM5662e >= 0 || iM5662e2 >= 0) {
                this.f8308a.setContentInsetsRelative(Math.max(iM5662e, 0), Math.max(iM5662e2, 0));
            }
            int iM5671n2 = c1689f0M5657v.m5671n(C1533R.styleable.ActionBar_titleTextStyle, 0);
            if (iM5671n2 != 0) {
                Toolbar toolbar2 = this.f8308a;
                toolbar2.setTitleTextAppearance(toolbar2.getContext(), iM5671n2);
            }
            int iM5671n3 = c1689f0M5657v.m5671n(C1533R.styleable.ActionBar_subtitleTextStyle, 0);
            if (iM5671n3 != 0) {
                Toolbar toolbar3 = this.f8308a;
                toolbar3.setSubtitleTextAppearance(toolbar3.getContext(), iM5671n3);
            }
            int iM5671n4 = c1689f0M5657v.m5671n(C1533R.styleable.ActionBar_popupTheme, 0);
            if (iM5671n4 != 0) {
                this.f8308a.setPopupTheme(iM5671n4);
            }
        } else {
            this.f8309b = m5736z();
        }
        c1689f0M5657v.m5678x();
        m5701B(i14);
        this.f8318k = this.f8308a.getNavigationContentDescription();
        this.f8308a.setNavigationOnClickListener(new a());
    }

    @Override // androidx.appcompat.widget.InterfaceC1708q
    public void setIcon(Drawable drawable) {
        this.f8312e = drawable;
        m5710K();
    }

    @Override // androidx.appcompat.widget.InterfaceC1708q
    /* renamed from: u */
    public void mo5731u(boolean z14) {
    }
}
