package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.transition.Transition;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.C1593d;
import androidx.appcompat.view.menu.C1594e;
import androidx.appcompat.view.menu.C1596g;
import androidx.appcompat.view.menu.ListMenuItemView;

/* loaded from: classes.dex */
public class MenuPopupWindow extends C1712u implements InterfaceC1713v {

    /* renamed from: J */
    public InterfaceC1713v f8084J;

    public static class MenuDropDownListView extends DropDownListView {

        /* renamed from: q */
        public final int f8085q;

        /* renamed from: r */
        public final int f8086r;

        /* renamed from: s */
        public InterfaceC1713v f8087s;

        /* renamed from: t */
        public MenuItem f8088t;

        public MenuDropDownListView(Context context, boolean z14) {
            super(context, z14);
            if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
                this.f8085q = 21;
                this.f8086r = 22;
            } else {
                this.f8085q = 22;
                this.f8086r = 21;
            }
        }

        @Override // androidx.appcompat.widget.DropDownListView
        /* renamed from: d */
        public /* bridge */ /* synthetic */ int mo5455d(int i14, int i15, int i16, int i17, int i18) {
            return super.mo5455d(i14, i15, i16, i17, i18);
        }

        @Override // androidx.appcompat.widget.DropDownListView
        /* renamed from: e */
        public /* bridge */ /* synthetic */ boolean mo5456e(MotionEvent motionEvent, int i14) {
            return super.mo5456e(motionEvent, i14);
        }

        @Override // androidx.appcompat.widget.DropDownListView, android.view.ViewGroup, android.view.View
        public /* bridge */ /* synthetic */ boolean hasFocus() {
            return super.hasFocus();
        }

        @Override // androidx.appcompat.widget.DropDownListView, android.view.View
        public /* bridge */ /* synthetic */ boolean hasWindowFocus() {
            return super.hasWindowFocus();
        }

        @Override // androidx.appcompat.widget.DropDownListView, android.view.View
        public /* bridge */ /* synthetic */ boolean isFocused() {
            return super.isFocused();
        }

        @Override // androidx.appcompat.widget.DropDownListView, android.view.View
        public /* bridge */ /* synthetic */ boolean isInTouchMode() {
            return super.isInTouchMode();
        }

        @Override // androidx.appcompat.widget.DropDownListView, android.view.View
        public boolean onHoverEvent(MotionEvent motionEvent) {
            C1593d c1593d;
            int headersCount;
            int iPointToPosition;
            int i14;
            if (this.f8087s != null) {
                ListAdapter adapter = getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    c1593d = (C1593d) headerViewListAdapter.getWrappedAdapter();
                } else {
                    c1593d = (C1593d) adapter;
                    headersCount = 0;
                }
                C1596g item = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i14 = iPointToPosition - headersCount) < 0 || i14 >= c1593d.getCount()) ? null : c1593d.getItem(i14);
                MenuItem menuItem = this.f8088t;
                if (menuItem != item) {
                    C1594e c1594eM5221b = c1593d.m5221b();
                    if (menuItem != null) {
                        this.f8087s.mo5214j(c1594eM5221b, menuItem);
                    }
                    this.f8088t = item;
                    if (item != null) {
                        this.f8087s.mo5213d(c1594eM5221b, item);
                    }
                }
            }
            return super.onHoverEvent(motionEvent);
        }

        @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
        public boolean onKeyDown(int i14, KeyEvent keyEvent) {
            ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
            if (listMenuItemView != null && i14 == this.f8085q) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            }
            if (listMenuItemView == null || i14 != this.f8086r) {
                return super.onKeyDown(i14, keyEvent);
            }
            setSelection(-1);
            ListAdapter adapter = getAdapter();
            (adapter instanceof HeaderViewListAdapter ? (C1593d) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (C1593d) adapter).m5221b().m5259e(false);
            return true;
        }

        @Override // androidx.appcompat.widget.DropDownListView, android.widget.AbsListView, android.view.View
        public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
            return super.onTouchEvent(motionEvent);
        }

        public void setHoverListener(InterfaceC1713v interfaceC1713v) {
            this.f8087s = interfaceC1713v;
        }

        @Override // androidx.appcompat.widget.DropDownListView, android.widget.AbsListView
        public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
            super.setSelector(drawable);
        }
    }

    /* renamed from: androidx.appcompat.widget.MenuPopupWindow$a */
    public static class C1643a {
        /* renamed from: a */
        public static void m5498a(PopupWindow popupWindow, Transition transition) {
            popupWindow.setEnterTransition(transition);
        }

        /* renamed from: b */
        public static void m5499b(PopupWindow popupWindow, Transition transition) {
            popupWindow.setExitTransition(transition);
        }
    }

    /* renamed from: androidx.appcompat.widget.MenuPopupWindow$b */
    public static class C1644b {
        /* renamed from: a */
        public static void m5500a(PopupWindow popupWindow, boolean z14) {
            popupWindow.setTouchModal(z14);
        }
    }

    public MenuPopupWindow(@NonNull Context context, AttributeSet attributeSet, int i14, int i15) {
        super(context, attributeSet, i14, i15);
    }

    /* renamed from: S */
    public void m5493S(Object obj) {
        C1643a.m5498a(this.f8396I, (Transition) obj);
    }

    /* renamed from: T */
    public void m5494T(Object obj) {
        C1643a.m5499b(this.f8396I, (Transition) obj);
    }

    /* renamed from: U */
    public void m5495U(InterfaceC1713v interfaceC1713v) {
        this.f8084J = interfaceC1713v;
    }

    /* renamed from: V */
    public void m5496V(boolean z14) {
        C1644b.m5500a(this.f8396I, z14);
    }

    @Override // androidx.appcompat.widget.InterfaceC1713v
    /* renamed from: d */
    public void mo5213d(@NonNull C1594e c1594e, @NonNull MenuItem menuItem) {
        InterfaceC1713v interfaceC1713v = this.f8084J;
        if (interfaceC1713v != null) {
            interfaceC1713v.mo5213d(c1594e, menuItem);
        }
    }

    @Override // androidx.appcompat.widget.InterfaceC1713v
    /* renamed from: j */
    public void mo5214j(@NonNull C1594e c1594e, @NonNull MenuItem menuItem) {
        InterfaceC1713v interfaceC1713v = this.f8084J;
        if (interfaceC1713v != null) {
            interfaceC1713v.mo5214j(c1594e, menuItem);
        }
    }

    @Override // androidx.appcompat.widget.C1712u
    @NonNull
    /* renamed from: s */
    public DropDownListView mo5497s(Context context, boolean z14) {
        MenuDropDownListView menuDropDownListView = new MenuDropDownListView(context, z14);
        menuDropDownListView.setHoverListener(this);
        return menuDropDownListView;
    }
}
