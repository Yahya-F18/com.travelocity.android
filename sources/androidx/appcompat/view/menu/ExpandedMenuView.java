package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.appcompat.view.menu.C1594e;
import androidx.appcompat.widget.C1689f0;

/* loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements C1594e.b, InterfaceC1599j, AdapterView.OnItemClickListener {

    /* renamed from: f */
    public static final int[] f7669f = {R.attr.background, R.attr.divider};

    /* renamed from: d */
    public C1594e f7670d;

    /* renamed from: e */
    public int f7671e;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listViewStyle);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC1599j
    /* renamed from: a */
    public void mo5158a(C1594e c1594e) {
        this.f7670d = c1594e;
    }

    @Override // androidx.appcompat.view.menu.C1594e.b
    /* renamed from: b */
    public boolean mo5159b(C1596g c1596g) {
        return this.f7670d.m5237M(c1596g, 0);
    }

    public int getWindowAnimations() {
        return this.f7671e;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i14, long j14) {
        mo5159b((C1596g) getAdapter().getItem(i14));
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        C1689f0 c1689f0M5657v = C1689f0.m5657v(context, attributeSet, f7669f, i14, 0);
        if (c1689f0M5657v.m5676s(0)) {
            setBackgroundDrawable(c1689f0M5657v.m5664g(0));
        }
        if (c1689f0M5657v.m5676s(1)) {
            setDivider(c1689f0M5657v.m5664g(1));
        }
        c1689f0M5657v.m5678x();
    }
}
