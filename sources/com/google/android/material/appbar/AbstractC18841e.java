package com.google.android.material.appbar;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.card.MaterialCardView;
import java.util.List;
import p259g3.C28834a;
import p423m3.C46023c1;
import p423m3.C46032e2;
import p423m3.C46089t;

/* compiled from: HeaderScrollingViewBehavior.java */
/* renamed from: com.google.android.material.appbar.e */
/* loaded from: classes10.dex */
public abstract class AbstractC18841e extends C18842f<View> {

    /* renamed from: a */
    public final Rect f61409a;

    /* renamed from: b */
    public final Rect f61410b;

    /* renamed from: c */
    public int f61411c;

    /* renamed from: d */
    public int f61412d;

    public AbstractC18841e() {
        this.f61409a = new Rect();
        this.f61410b = new Rect();
        this.f61411c = 0;
    }

    /* renamed from: g */
    public static int m49870g(int i14) {
        return i14 == 0 ? MaterialCardView.CHECKED_ICON_GRAVITY_TOP_START : i14;
    }

    /* renamed from: a */
    public abstract View mo49823a(List<View> list);

    /* renamed from: b */
    public final int m49871b(View view) {
        if (this.f61412d == 0) {
            return 0;
        }
        float fMo49824c = mo49824c(view);
        int i14 = this.f61412d;
        return C28834a.m85883b((int) (fMo49824c * i14), 0, i14);
    }

    /* renamed from: c */
    public float mo49824c(View view) {
        return 1.0f;
    }

    /* renamed from: d */
    public final int m49872d() {
        return this.f61412d;
    }

    /* renamed from: e */
    public int mo49825e(@NonNull View view) {
        return view.getMeasuredHeight();
    }

    /* renamed from: f */
    public final int m49873f() {
        return this.f61411c;
    }

    /* renamed from: h */
    public final void m49874h(int i14) {
        this.f61412d = i14;
    }

    /* renamed from: i */
    public boolean mo49875i() {
        return false;
    }

    @Override // com.google.android.material.appbar.C18842f
    public void layoutChild(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i14) {
        View viewMo49823a = mo49823a(coordinatorLayout.m16162l(view));
        if (viewMo49823a == null) {
            super.layoutChild(coordinatorLayout, view, i14);
            this.f61411c = 0;
            return;
        }
        CoordinatorLayout.C3725f c3725f = (CoordinatorLayout.C3725f) view.getLayoutParams();
        Rect rect = this.f61409a;
        rect.set(coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c3725f).leftMargin, viewMo49823a.getBottom() + ((ViewGroup.MarginLayoutParams) c3725f).topMargin, (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) c3725f).rightMargin, ((coordinatorLayout.getHeight() + viewMo49823a.getBottom()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) c3725f).bottomMargin);
        C46032e2 lastWindowInsets = coordinatorLayout.getLastWindowInsets();
        if (lastWindowInsets != null && C46023c1.m145038w(coordinatorLayout) && !C46023c1.m145038w(view)) {
            rect.left += lastWindowInsets.m145183k();
            rect.right -= lastWindowInsets.m145184l();
        }
        Rect rect2 = this.f61410b;
        C46089t.m145445a(m49870g(c3725f.f21001c), view.getMeasuredWidth(), view.getMeasuredHeight(), rect, rect2, i14);
        int iM49871b = m49871b(viewMo49823a);
        view.layout(rect2.left, rect2.top - iM49871b, rect2.right, rect2.bottom - iM49871b);
        this.f61411c = rect2.top - viewMo49823a.getBottom();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
    public boolean onMeasureChild(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i14, int i15, int i16, int i17) {
        View viewMo49823a;
        C46032e2 lastWindowInsets;
        int i18 = view.getLayoutParams().height;
        if ((i18 != -1 && i18 != -2) || (viewMo49823a = mo49823a(coordinatorLayout.m16162l(view))) == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i16);
        if (size <= 0) {
            size = coordinatorLayout.getHeight();
        } else if (C46023c1.m145038w(viewMo49823a) && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
            size += lastWindowInsets.m145185m() + lastWindowInsets.m145182j();
        }
        int iMo49825e = size + mo49825e(viewMo49823a);
        int measuredHeight = viewMo49823a.getMeasuredHeight();
        if (mo49875i()) {
            view.setTranslationY(-measuredHeight);
        } else {
            view.setTranslationY(0.0f);
            iMo49825e -= measuredHeight;
        }
        coordinatorLayout.m16143D(view, i14, i15, View.MeasureSpec.makeMeasureSpec(iMo49825e, i18 == -1 ? 1073741824 : Integer.MIN_VALUE), i17);
        return true;
    }

    public AbstractC18841e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f61409a = new Rect();
        this.f61410b = new Rect();
        this.f61411c = 0;
    }
}
