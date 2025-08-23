package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Handler;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;
import androidx.appcompat.view.menu.InterfaceC1598i;
import androidx.appcompat.widget.InterfaceC1713v;
import androidx.appcompat.widget.MenuPopupWindow;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p365k.AbstractC38510c;
import p423m3.C46089t;

/* compiled from: CascadingMenuPopup.java */
/* renamed from: androidx.appcompat.view.menu.b */
/* loaded from: classes.dex */
public final class ViewOnKeyListenerC1591b extends AbstractC38510c implements InterfaceC1598i, View.OnKeyListener, PopupWindow.OnDismissListener {

    /* renamed from: E */
    public static final int f7709E = C1533R.layout.abc_cascading_menu_item_layout;

    /* renamed from: A */
    public InterfaceC1598i.a f7710A;

    /* renamed from: B */
    public ViewTreeObserver f7711B;

    /* renamed from: C */
    public PopupWindow.OnDismissListener f7712C;

    /* renamed from: D */
    public boolean f7713D;

    /* renamed from: e */
    public final Context f7714e;

    /* renamed from: f */
    public final int f7715f;

    /* renamed from: g */
    public final int f7716g;

    /* renamed from: h */
    public final int f7717h;

    /* renamed from: i */
    public final boolean f7718i;

    /* renamed from: j */
    public final Handler f7719j;

    /* renamed from: r */
    public View f7727r;

    /* renamed from: s */
    public View f7728s;

    /* renamed from: u */
    public boolean f7730u;

    /* renamed from: v */
    public boolean f7731v;

    /* renamed from: w */
    public int f7732w;

    /* renamed from: x */
    public int f7733x;

    /* renamed from: z */
    public boolean f7735z;

    /* renamed from: k */
    public final List<C1594e> f7720k = new ArrayList();

    /* renamed from: l */
    public final List<d> f7721l = new ArrayList();

    /* renamed from: m */
    public final ViewTreeObserver.OnGlobalLayoutListener f7722m = new a();

    /* renamed from: n */
    public final View.OnAttachStateChangeListener f7723n = new b();

    /* renamed from: o */
    public final InterfaceC1713v f7724o = new c();

    /* renamed from: p */
    public int f7725p = 0;

    /* renamed from: q */
    public int f7726q = 0;

    /* renamed from: y */
    public boolean f7734y = false;

    /* renamed from: t */
    public int f7729t = m5196D();

    /* compiled from: CascadingMenuPopup.java */
    /* renamed from: androidx.appcompat.view.menu.b$a */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!ViewOnKeyListenerC1591b.this.mo5200c() || ViewOnKeyListenerC1591b.this.f7721l.size() <= 0 || ViewOnKeyListenerC1591b.this.f7721l.get(0).f7743a.m5838B()) {
                return;
            }
            View view = ViewOnKeyListenerC1591b.this.f7728s;
            if (view == null || !view.isShown()) {
                ViewOnKeyListenerC1591b.this.dismiss();
                return;
            }
            Iterator<d> it = ViewOnKeyListenerC1591b.this.f7721l.iterator();
            while (it.hasNext()) {
                it.next().f7743a.mo5199a();
            }
        }
    }

    /* compiled from: CascadingMenuPopup.java */
    /* renamed from: androidx.appcompat.view.menu.b$c */
    public class c implements InterfaceC1713v {

        /* compiled from: CascadingMenuPopup.java */
        /* renamed from: androidx.appcompat.view.menu.b$c$a */
        public class a implements Runnable {

            /* renamed from: d */
            public final /* synthetic */ d f7739d;

            /* renamed from: e */
            public final /* synthetic */ MenuItem f7740e;

            /* renamed from: f */
            public final /* synthetic */ C1594e f7741f;

            public a(d dVar, MenuItem menuItem, C1594e c1594e) {
                this.f7739d = dVar;
                this.f7740e = menuItem;
                this.f7741f = c1594e;
            }

            @Override // java.lang.Runnable
            public void run() {
                d dVar = this.f7739d;
                if (dVar != null) {
                    ViewOnKeyListenerC1591b.this.f7713D = true;
                    dVar.f7744b.m5259e(false);
                    ViewOnKeyListenerC1591b.this.f7713D = false;
                }
                if (this.f7740e.isEnabled() && this.f7740e.hasSubMenu()) {
                    this.f7741f.m5237M(this.f7740e, 4);
                }
            }
        }

        public c() {
        }

        @Override // androidx.appcompat.widget.InterfaceC1713v
        /* renamed from: d */
        public void mo5213d(@NonNull C1594e c1594e, @NonNull MenuItem menuItem) {
            ViewOnKeyListenerC1591b.this.f7719j.removeCallbacksAndMessages(null);
            int size = ViewOnKeyListenerC1591b.this.f7721l.size();
            int i14 = 0;
            while (true) {
                if (i14 >= size) {
                    i14 = -1;
                    break;
                } else if (c1594e == ViewOnKeyListenerC1591b.this.f7721l.get(i14).f7744b) {
                    break;
                } else {
                    i14++;
                }
            }
            if (i14 == -1) {
                return;
            }
            int i15 = i14 + 1;
            ViewOnKeyListenerC1591b.this.f7719j.postAtTime(new a(i15 < ViewOnKeyListenerC1591b.this.f7721l.size() ? ViewOnKeyListenerC1591b.this.f7721l.get(i15) : null, menuItem, c1594e), c1594e, SystemClock.uptimeMillis() + 200);
        }

        @Override // androidx.appcompat.widget.InterfaceC1713v
        /* renamed from: j */
        public void mo5214j(@NonNull C1594e c1594e, @NonNull MenuItem menuItem) {
            ViewOnKeyListenerC1591b.this.f7719j.removeCallbacksAndMessages(c1594e);
        }
    }

    /* compiled from: CascadingMenuPopup.java */
    /* renamed from: androidx.appcompat.view.menu.b$d */
    public static class d {

        /* renamed from: a */
        public final MenuPopupWindow f7743a;

        /* renamed from: b */
        public final C1594e f7744b;

        /* renamed from: c */
        public final int f7745c;

        public d(@NonNull MenuPopupWindow menuPopupWindow, @NonNull C1594e c1594e, int i14) {
            this.f7743a = menuPopupWindow;
            this.f7744b = c1594e;
            this.f7745c = i14;
        }

        /* renamed from: a */
        public ListView m5215a() {
            return this.f7743a.mo5202k();
        }
    }

    public ViewOnKeyListenerC1591b(@NonNull Context context, @NonNull View view, int i14, int i15, boolean z14) {
        this.f7714e = context;
        this.f7727r = view;
        this.f7716g = i14;
        this.f7717h = i15;
        this.f7718i = z14;
        Resources resources = context.getResources();
        this.f7715f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(C1533R.dimen.abc_config_prefDialogWidth));
        this.f7719j = new Handler();
    }

    /* renamed from: A */
    public final int m5193A(@NonNull C1594e c1594e) {
        int size = this.f7721l.size();
        for (int i14 = 0; i14 < size; i14++) {
            if (c1594e == this.f7721l.get(i14).f7744b) {
                return i14;
            }
        }
        return -1;
    }

    /* renamed from: B */
    public final MenuItem m5194B(@NonNull C1594e c1594e, @NonNull C1594e c1594e2) {
        int size = c1594e.size();
        for (int i14 = 0; i14 < size; i14++) {
            MenuItem item = c1594e.getItem(i14);
            if (item.hasSubMenu() && c1594e2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    /* renamed from: C */
    public final View m5195C(@NonNull d dVar, @NonNull C1594e c1594e) {
        C1593d c1593d;
        int headersCount;
        int firstVisiblePosition;
        MenuItem menuItemM5194B = m5194B(dVar.f7744b, c1594e);
        if (menuItemM5194B == null) {
            return null;
        }
        ListView listViewM5215a = dVar.m5215a();
        ListAdapter adapter = listViewM5215a.getAdapter();
        int i14 = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            headersCount = headerViewListAdapter.getHeadersCount();
            c1593d = (C1593d) headerViewListAdapter.getWrappedAdapter();
        } else {
            c1593d = (C1593d) adapter;
            headersCount = 0;
        }
        int count = c1593d.getCount();
        while (true) {
            if (i14 >= count) {
                i14 = -1;
                break;
            }
            if (menuItemM5194B == c1593d.getItem(i14)) {
                break;
            }
            i14++;
        }
        if (i14 != -1 && (firstVisiblePosition = (i14 + headersCount) - listViewM5215a.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < listViewM5215a.getChildCount()) {
            return listViewM5215a.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    /* renamed from: D */
    public final int m5196D() {
        return this.f7727r.getLayoutDirection() == 1 ? 0 : 1;
    }

    /* renamed from: E */
    public final int m5197E(int i14) {
        List<d> list = this.f7721l;
        ListView listViewM5215a = list.get(list.size() - 1).m5215a();
        int[] iArr = new int[2];
        listViewM5215a.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.f7728s.getWindowVisibleDisplayFrame(rect);
        return this.f7729t == 1 ? (iArr[0] + listViewM5215a.getWidth()) + i14 > rect.right ? 0 : 1 : iArr[0] - i14 < 0 ? 1 : 0;
    }

    /* renamed from: F */
    public final void m5198F(@NonNull C1594e c1594e) {
        d dVar;
        View viewM5195C;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f7714e);
        C1593d c1593d = new C1593d(c1594e, layoutInflaterFrom, this.f7718i, f7709E);
        if (!mo5200c() && this.f7734y) {
            c1593d.m5223d(true);
        } else if (mo5200c()) {
            c1593d.m5223d(AbstractC38510c.m115198x(c1594e));
        }
        int iM115197o = AbstractC38510c.m115197o(c1593d, null, this.f7714e, this.f7715f);
        MenuPopupWindow menuPopupWindowM5212z = m5212z();
        menuPopupWindowM5212z.mo5431p(c1593d);
        menuPopupWindowM5212z.m5842F(iM115197o);
        menuPopupWindowM5212z.m5843G(this.f7726q);
        if (this.f7721l.size() > 0) {
            List<d> list = this.f7721l;
            dVar = list.get(list.size() - 1);
            viewM5195C = m5195C(dVar, c1594e);
        } else {
            dVar = null;
            viewM5195C = null;
        }
        if (viewM5195C != null) {
            menuPopupWindowM5212z.m5496V(false);
            menuPopupWindowM5212z.m5493S(null);
            int iM5197E = m5197E(iM115197o);
            boolean z14 = iM5197E == 1;
            this.f7729t = iM5197E;
            menuPopupWindowM5212z.m5840D(viewM5195C);
            if ((this.f7726q & 5) != 5) {
                iM115197o = z14 ? viewM5195C.getWidth() : 0 - iM115197o;
            } else if (!z14) {
                iM115197o = 0 - viewM5195C.getWidth();
            }
            menuPopupWindowM5212z.m5860m(iM115197o);
            menuPopupWindowM5212z.m5850N(true);
            menuPopupWindowM5212z.m5857f(0);
        } else {
            if (this.f7730u) {
                menuPopupWindowM5212z.m5860m(this.f7732w);
            }
            if (this.f7731v) {
                menuPopupWindowM5212z.m5857f(this.f7733x);
            }
            menuPopupWindowM5212z.m5844H(m115200n());
        }
        this.f7721l.add(new d(menuPopupWindowM5212z, c1594e, this.f7729t));
        menuPopupWindowM5212z.mo5199a();
        ListView listViewMo5202k = menuPopupWindowM5212z.mo5202k();
        listViewMo5202k.setOnKeyListener(this);
        if (dVar == null && this.f7735z && c1594e.m5278x() != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(C1533R.layout.abc_popup_menu_header_item_layout, (ViewGroup) listViewMo5202k, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(c1594e.m5278x());
            listViewMo5202k.addHeaderView(frameLayout, null, false);
            menuPopupWindowM5212z.mo5199a();
        }
    }

    @Override // p365k.InterfaceC38512e
    /* renamed from: a */
    public void mo5199a() {
        if (mo5200c()) {
            return;
        }
        Iterator<C1594e> it = this.f7720k.iterator();
        while (it.hasNext()) {
            m5198F(it.next());
        }
        this.f7720k.clear();
        View view = this.f7727r;
        this.f7728s = view;
        if (view != null) {
            boolean z14 = this.f7711B == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f7711B = viewTreeObserver;
            if (z14) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f7722m);
            }
            this.f7728s.addOnAttachStateChangeListener(this.f7723n);
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC1598i
    /* renamed from: b */
    public void mo5178b(C1594e c1594e, boolean z14) {
        int iM5193A = m5193A(c1594e);
        if (iM5193A < 0) {
            return;
        }
        int i14 = iM5193A + 1;
        if (i14 < this.f7721l.size()) {
            this.f7721l.get(i14).f7744b.m5259e(false);
        }
        d dVarRemove = this.f7721l.remove(iM5193A);
        dVarRemove.f7744b.m5240P(this);
        if (this.f7713D) {
            dVarRemove.f7743a.m5494T(null);
            dVarRemove.f7743a.m5841E(0);
        }
        dVarRemove.f7743a.dismiss();
        int size = this.f7721l.size();
        if (size > 0) {
            this.f7729t = this.f7721l.get(size - 1).f7745c;
        } else {
            this.f7729t = m5196D();
        }
        if (size != 0) {
            if (z14) {
                this.f7721l.get(0).f7744b.m5259e(false);
                return;
            }
            return;
        }
        dismiss();
        InterfaceC1598i.a aVar = this.f7710A;
        if (aVar != null) {
            aVar.mo4981b(c1594e, true);
        }
        ViewTreeObserver viewTreeObserver = this.f7711B;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f7711B.removeGlobalOnLayoutListener(this.f7722m);
            }
            this.f7711B = null;
        }
        this.f7728s.removeOnAttachStateChangeListener(this.f7723n);
        this.f7712C.onDismiss();
    }

    @Override // p365k.InterfaceC38512e
    /* renamed from: c */
    public boolean mo5200c() {
        return this.f7721l.size() > 0 && this.f7721l.get(0).f7743a.mo5200c();
    }

    @Override // p365k.InterfaceC38512e
    public void dismiss() {
        int size = this.f7721l.size();
        if (size > 0) {
            d[] dVarArr = (d[]) this.f7721l.toArray(new d[size]);
            for (int i14 = size - 1; i14 >= 0; i14--) {
                d dVar = dVarArr[i14];
                if (dVar.f7743a.mo5200c()) {
                    dVar.f7743a.dismiss();
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC1598i
    /* renamed from: e */
    public void mo5181e(boolean z14) {
        Iterator<d> it = this.f7721l.iterator();
        while (it.hasNext()) {
            AbstractC38510c.m115199y(it.next().m5215a().getAdapter()).notifyDataSetChanged();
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
        this.f7710A = aVar;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC1598i
    /* renamed from: j */
    public boolean mo5185j(SubMenuC1601l subMenuC1601l) {
        for (d dVar : this.f7721l) {
            if (subMenuC1601l == dVar.f7744b) {
                dVar.m5215a().requestFocus();
                return true;
            }
        }
        if (!subMenuC1601l.hasVisibleItems()) {
            return false;
        }
        mo5203l(subMenuC1601l);
        InterfaceC1598i.a aVar = this.f7710A;
        if (aVar != null) {
            aVar.mo4982c(subMenuC1601l);
        }
        return true;
    }

    @Override // p365k.InterfaceC38512e
    /* renamed from: k */
    public ListView mo5202k() {
        if (this.f7721l.isEmpty()) {
            return null;
        }
        return this.f7721l.get(r1.size() - 1).m5215a();
    }

    @Override // p365k.AbstractC38510c
    /* renamed from: l */
    public void mo5203l(C1594e c1594e) {
        c1594e.m5255c(this, this.f7714e);
        if (mo5200c()) {
            m5198F(c1594e);
        } else {
            this.f7720k.add(c1594e);
        }
    }

    @Override // p365k.AbstractC38510c
    /* renamed from: m */
    public boolean mo5204m() {
        return false;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        d dVar;
        int size = this.f7721l.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size) {
                dVar = null;
                break;
            }
            dVar = this.f7721l.get(i14);
            if (!dVar.f7743a.mo5200c()) {
                break;
            } else {
                i14++;
            }
        }
        if (dVar != null) {
            dVar.f7744b.m5259e(false);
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
    public void mo5205p(@NonNull View view) {
        if (this.f7727r != view) {
            this.f7727r = view;
            this.f7726q = C46089t.m145446b(this.f7725p, view.getLayoutDirection());
        }
    }

    @Override // p365k.AbstractC38510c
    /* renamed from: r */
    public void mo5206r(boolean z14) {
        this.f7734y = z14;
    }

    @Override // p365k.AbstractC38510c
    /* renamed from: s */
    public void mo5207s(int i14) {
        if (this.f7725p != i14) {
            this.f7725p = i14;
            this.f7726q = C46089t.m145446b(i14, this.f7727r.getLayoutDirection());
        }
    }

    @Override // p365k.AbstractC38510c
    /* renamed from: t */
    public void mo5208t(int i14) {
        this.f7730u = true;
        this.f7732w = i14;
    }

    @Override // p365k.AbstractC38510c
    /* renamed from: u */
    public void mo5209u(PopupWindow.OnDismissListener onDismissListener) {
        this.f7712C = onDismissListener;
    }

    @Override // p365k.AbstractC38510c
    /* renamed from: v */
    public void mo5210v(boolean z14) {
        this.f7735z = z14;
    }

    @Override // p365k.AbstractC38510c
    /* renamed from: w */
    public void mo5211w(int i14) {
        this.f7731v = true;
        this.f7733x = i14;
    }

    /* renamed from: z */
    public final MenuPopupWindow m5212z() {
        MenuPopupWindow menuPopupWindow = new MenuPopupWindow(this.f7714e, null, this.f7716g, this.f7717h);
        menuPopupWindow.m5495U(this.f7724o);
        menuPopupWindow.m5848L(this);
        menuPopupWindow.m5847K(this);
        menuPopupWindow.m5840D(this.f7727r);
        menuPopupWindow.m5843G(this.f7726q);
        menuPopupWindow.m5846J(true);
        menuPopupWindow.m5845I(2);
        return menuPopupWindow;
    }

    /* compiled from: CascadingMenuPopup.java */
    /* renamed from: androidx.appcompat.view.menu.b$b */
    public class b implements View.OnAttachStateChangeListener {
        public b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = ViewOnKeyListenerC1591b.this.f7711B;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    ViewOnKeyListenerC1591b.this.f7711B = view.getViewTreeObserver();
                }
                ViewOnKeyListenerC1591b viewOnKeyListenerC1591b = ViewOnKeyListenerC1591b.this;
                viewOnKeyListenerC1591b.f7711B.removeGlobalOnLayoutListener(viewOnKeyListenerC1591b.f7722m);
            }
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }
}
