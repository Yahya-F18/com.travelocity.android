package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.C1533R;
import androidx.appcompat.view.menu.InterfaceC1598i;
import androidx.appcompat.widget.MenuPopupWindow;
import p365k.AbstractC38510c;

/* compiled from: StandardMenuPopup.java */
/* renamed from: androidx.appcompat.view.menu.k */
/* loaded from: classes.dex */
public final class ViewOnKeyListenerC1600k extends AbstractC38510c implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, InterfaceC1598i, View.OnKeyListener {

    /* renamed from: y */
    public static final int f7839y = C1533R.layout.abc_popup_menu_item_layout;

    /* renamed from: e */
    public final Context f7840e;

    /* renamed from: f */
    public final C1594e f7841f;

    /* renamed from: g */
    public final C1593d f7842g;

    /* renamed from: h */
    public final boolean f7843h;

    /* renamed from: i */
    public final int f7844i;

    /* renamed from: j */
    public final int f7845j;

    /* renamed from: k */
    public final int f7846k;

    /* renamed from: l */
    public final MenuPopupWindow f7847l;

    /* renamed from: o */
    public PopupWindow.OnDismissListener f7850o;

    /* renamed from: p */
    public View f7851p;

    /* renamed from: q */
    public View f7852q;

    /* renamed from: r */
    public InterfaceC1598i.a f7853r;

    /* renamed from: s */
    public ViewTreeObserver f7854s;

    /* renamed from: t */
    public boolean f7855t;

    /* renamed from: u */
    public boolean f7856u;

    /* renamed from: v */
    public int f7857v;

    /* renamed from: x */
    public boolean f7859x;

    /* renamed from: m */
    public final ViewTreeObserver.OnGlobalLayoutListener f7848m = new a();

    /* renamed from: n */
    public final View.OnAttachStateChangeListener f7849n = new b();

    /* renamed from: w */
    public int f7858w = 0;

    /* compiled from: StandardMenuPopup.java */
    /* renamed from: androidx.appcompat.view.menu.k$a */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!ViewOnKeyListenerC1600k.this.mo5200c() || ViewOnKeyListenerC1600k.this.f7847l.m5838B()) {
                return;
            }
            View view = ViewOnKeyListenerC1600k.this.f7852q;
            if (view == null || !view.isShown()) {
                ViewOnKeyListenerC1600k.this.dismiss();
            } else {
                ViewOnKeyListenerC1600k.this.f7847l.mo5199a();
            }
        }
    }

    public ViewOnKeyListenerC1600k(Context context, C1594e c1594e, View view, int i14, int i15, boolean z14) {
        this.f7840e = context;
        this.f7841f = c1594e;
        this.f7843h = z14;
        this.f7842g = new C1593d(c1594e, LayoutInflater.from(context), z14, f7839y);
        this.f7845j = i14;
        this.f7846k = i15;
        Resources resources = context.getResources();
        this.f7844i = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(C1533R.dimen.abc_config_prefDialogWidth));
        this.f7851p = view;
        this.f7847l = new MenuPopupWindow(context, null, i14, i15);
        c1594e.m5255c(this, context);
    }

    @Override // p365k.InterfaceC38512e
    /* renamed from: a */
    public void mo5199a() {
        if (!m5325z()) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC1598i
    /* renamed from: b */
    public void mo5178b(C1594e c1594e, boolean z14) {
        if (c1594e != this.f7841f) {
            return;
        }
        dismiss();
        InterfaceC1598i.a aVar = this.f7853r;
        if (aVar != null) {
            aVar.mo4981b(c1594e, z14);
        }
    }

    @Override // p365k.InterfaceC38512e
    /* renamed from: c */
    public boolean mo5200c() {
        return !this.f7855t && this.f7847l.mo5200c();
    }

    @Override // p365k.InterfaceC38512e
    public void dismiss() {
        if (mo5200c()) {
            this.f7847l.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC1598i
    /* renamed from: e */
    public void mo5181e(boolean z14) {
        this.f7856u = false;
        C1593d c1593d = this.f7842g;
        if (c1593d != null) {
            c1593d.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC1598i
    /* renamed from: f */
    public boolean mo5201f() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC1598i
    /* renamed from: i */
    public void mo5184i(InterfaceC1598i.a aVar) {
        this.f7853r = aVar;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC1598i
    /* renamed from: j */
    public boolean mo5185j(SubMenuC1601l subMenuC1601l) {
        if (subMenuC1601l.hasVisibleItems()) {
            C1597h c1597h = new C1597h(this.f7840e, subMenuC1601l, this.f7852q, this.f7843h, this.f7845j, this.f7846k);
            c1597h.m5320j(this.f7853r);
            c1597h.m5317g(AbstractC38510c.m115198x(subMenuC1601l));
            c1597h.m5319i(this.f7850o);
            this.f7850o = null;
            this.f7841f.m5259e(false);
            int iM5859l = this.f7847l.m5859l();
            int iM5858i = this.f7847l.m5858i();
            if ((Gravity.getAbsoluteGravity(this.f7858w, this.f7851p.getLayoutDirection()) & 7) == 5) {
                iM5859l += this.f7851p.getWidth();
            }
            if (c1597h.m5324n(iM5859l, iM5858i)) {
                InterfaceC1598i.a aVar = this.f7853r;
                if (aVar == null) {
                    return true;
                }
                aVar.mo4982c(subMenuC1601l);
                return true;
            }
        }
        return false;
    }

    @Override // p365k.InterfaceC38512e
    /* renamed from: k */
    public ListView mo5202k() {
        return this.f7847l.mo5202k();
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f7855t = true;
        this.f7841f.close();
        ViewTreeObserver viewTreeObserver = this.f7854s;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f7854s = this.f7852q.getViewTreeObserver();
            }
            this.f7854s.removeGlobalOnLayoutListener(this.f7848m);
            this.f7854s = null;
        }
        this.f7852q.removeOnAttachStateChangeListener(this.f7849n);
        PopupWindow.OnDismissListener onDismissListener = this.f7850o;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i14, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i14 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // p365k.AbstractC38510c
    /* renamed from: p */
    public void mo5205p(View view) {
        this.f7851p = view;
    }

    @Override // p365k.AbstractC38510c
    /* renamed from: r */
    public void mo5206r(boolean z14) {
        this.f7842g.m5223d(z14);
    }

    @Override // p365k.AbstractC38510c
    /* renamed from: s */
    public void mo5207s(int i14) {
        this.f7858w = i14;
    }

    @Override // p365k.AbstractC38510c
    /* renamed from: t */
    public void mo5208t(int i14) {
        this.f7847l.m5860m(i14);
    }

    @Override // p365k.AbstractC38510c
    /* renamed from: u */
    public void mo5209u(PopupWindow.OnDismissListener onDismissListener) {
        this.f7850o = onDismissListener;
    }

    @Override // p365k.AbstractC38510c
    /* renamed from: v */
    public void mo5210v(boolean z14) {
        this.f7859x = z14;
    }

    @Override // p365k.AbstractC38510c
    /* renamed from: w */
    public void mo5211w(int i14) {
        this.f7847l.m5857f(i14);
    }

    /* renamed from: z */
    public final boolean m5325z() {
        View view;
        if (mo5200c()) {
            return true;
        }
        if (this.f7855t || (view = this.f7851p) == null) {
            return false;
        }
        this.f7852q = view;
        this.f7847l.m5847K(this);
        this.f7847l.m5848L(this);
        this.f7847l.m5846J(true);
        View view2 = this.f7852q;
        boolean z14 = this.f7854s == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f7854s = viewTreeObserver;
        if (z14) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f7848m);
        }
        view2.addOnAttachStateChangeListener(this.f7849n);
        this.f7847l.m5840D(view2);
        this.f7847l.m5843G(this.f7858w);
        if (!this.f7856u) {
            this.f7857v = AbstractC38510c.m115197o(this.f7842g, null, this.f7840e, this.f7844i);
            this.f7856u = true;
        }
        this.f7847l.m5842F(this.f7857v);
        this.f7847l.m5845I(2);
        this.f7847l.m5844H(m115200n());
        this.f7847l.mo5199a();
        ListView listViewMo5202k = this.f7847l.mo5202k();
        listViewMo5202k.setOnKeyListener(this);
        if (this.f7859x && this.f7841f.m5278x() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f7840e).inflate(C1533R.layout.abc_popup_menu_header_item_layout, (ViewGroup) listViewMo5202k, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            if (textView != null) {
                textView.setText(this.f7841f.m5278x());
            }
            frameLayout.setEnabled(false);
            listViewMo5202k.addHeaderView(frameLayout, null, false);
        }
        this.f7847l.mo5431p(this.f7842g);
        this.f7847l.mo5199a();
        return true;
    }

    /* compiled from: StandardMenuPopup.java */
    /* renamed from: androidx.appcompat.view.menu.k$b */
    public class b implements View.OnAttachStateChangeListener {
        public b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = ViewOnKeyListenerC1600k.this.f7854s;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    ViewOnKeyListenerC1600k.this.f7854s = view.getViewTreeObserver();
                }
                ViewOnKeyListenerC1600k viewOnKeyListenerC1600k = ViewOnKeyListenerC1600k.this;
                viewOnKeyListenerC1600k.f7854s.removeGlobalOnLayoutListener(viewOnKeyListenerC1600k.f7848m);
            }
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }

    @Override // p365k.AbstractC38510c
    /* renamed from: l */
    public void mo5203l(C1594e c1594e) {
    }
}
