package p365k;

import android.content.Context;
import android.graphics.Rect;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.C1593d;
import androidx.appcompat.view.menu.C1594e;
import androidx.appcompat.view.menu.C1596g;
import androidx.appcompat.view.menu.InterfaceC1598i;

/* compiled from: MenuPopup.java */
/* renamed from: k.c */
/* loaded from: classes.dex */
public abstract class AbstractC38510c implements InterfaceC38512e, InterfaceC1598i, AdapterView.OnItemClickListener {

    /* renamed from: d */
    public Rect f148849d;

    /* renamed from: o */
    public static int m115197o(ListAdapter listAdapter, ViewGroup viewGroup, Context context, int i14) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = listAdapter.getCount();
        int i15 = 0;
        int i16 = 0;
        View view = null;
        for (int i17 = 0; i17 < count; i17++) {
            int itemViewType = listAdapter.getItemViewType(i17);
            if (itemViewType != i16) {
                view = null;
                i16 = itemViewType;
            }
            if (viewGroup == null) {
                viewGroup = new FrameLayout(context);
            }
            view = listAdapter.getView(i17, view, viewGroup);
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            int measuredWidth = view.getMeasuredWidth();
            if (measuredWidth >= i14) {
                return i14;
            }
            if (measuredWidth > i15) {
                i15 = measuredWidth;
            }
        }
        return i15;
    }

    /* renamed from: x */
    public static boolean m115198x(C1594e c1594e) {
        int size = c1594e.size();
        for (int i14 = 0; i14 < size; i14++) {
            MenuItem item = c1594e.getItem(i14);
            if (item.isVisible() && item.getIcon() != null) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: y */
    public static C1593d m115199y(ListAdapter listAdapter) {
        return listAdapter instanceof HeaderViewListAdapter ? (C1593d) ((HeaderViewListAdapter) listAdapter).getWrappedAdapter() : (C1593d) listAdapter;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC1598i
    /* renamed from: d */
    public boolean mo5180d(C1594e c1594e, C1596g c1596g) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC1598i
    /* renamed from: g */
    public boolean mo5182g(C1594e c1594e, C1596g c1596g) {
        return false;
    }

    /* renamed from: l */
    public abstract void mo5203l(C1594e c1594e);

    /* renamed from: m */
    public boolean mo5204m() {
        return true;
    }

    /* renamed from: n */
    public Rect m115200n() {
        return this.f148849d;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i14, long j14) {
        ListAdapter listAdapter = (ListAdapter) adapterView.getAdapter();
        m115199y(listAdapter).f7757d.m5238N((MenuItem) listAdapter.getItem(i14), this, mo5204m() ? 0 : 4);
    }

    /* renamed from: p */
    public abstract void mo5205p(View view);

    /* renamed from: q */
    public void m115201q(Rect rect) {
        this.f148849d = rect;
    }

    /* renamed from: r */
    public abstract void mo5206r(boolean z14);

    /* renamed from: s */
    public abstract void mo5207s(int i14);

    /* renamed from: t */
    public abstract void mo5208t(int i14);

    /* renamed from: u */
    public abstract void mo5209u(PopupWindow.OnDismissListener onDismissListener);

    /* renamed from: v */
    public abstract void mo5210v(boolean z14);

    /* renamed from: w */
    public abstract void mo5211w(int i14);

    @Override // androidx.appcompat.view.menu.InterfaceC1598i
    /* renamed from: h */
    public void mo5183h(@NonNull Context context, C1594e c1594e) {
    }
}
