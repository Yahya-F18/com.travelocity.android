package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* compiled from: ViewOffsetBehavior.java */
/* renamed from: com.google.android.material.appbar.f */
/* loaded from: classes10.dex */
public class C18842f<V extends View> extends CoordinatorLayout.AbstractC3722c<V> {
    private int tempLeftRightOffset;
    private int tempTopBottomOffset;
    private C18843g viewOffsetHelper;

    public C18842f() {
        this.tempTopBottomOffset = 0;
        this.tempLeftRightOffset = 0;
    }

    public int getLeftAndRightOffset() {
        C18843g c18843g = this.viewOffsetHelper;
        if (c18843g != null) {
            return c18843g.m49878c();
        }
        return 0;
    }

    public int getTopAndBottomOffset() {
        C18843g c18843g = this.viewOffsetHelper;
        if (c18843g != null) {
            return c18843g.m49879d();
        }
        return 0;
    }

    public boolean isHorizontalOffsetEnabled() {
        C18843g c18843g = this.viewOffsetHelper;
        return c18843g != null && c18843g.m49880e();
    }

    public boolean isVerticalOffsetEnabled() {
        C18843g c18843g = this.viewOffsetHelper;
        return c18843g != null && c18843g.m49881f();
    }

    public void layoutChild(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, int i14) {
        coordinatorLayout.m16142C(v14, i14);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
    public boolean onLayoutChild(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, int i14) {
        layoutChild(coordinatorLayout, v14, i14);
        if (this.viewOffsetHelper == null) {
            this.viewOffsetHelper = new C18843g(v14);
        }
        this.viewOffsetHelper.m49882g();
        this.viewOffsetHelper.m49876a();
        int i15 = this.tempTopBottomOffset;
        if (i15 != 0) {
            this.viewOffsetHelper.m49885j(i15);
            this.tempTopBottomOffset = 0;
        }
        int i16 = this.tempLeftRightOffset;
        if (i16 == 0) {
            return true;
        }
        this.viewOffsetHelper.m49884i(i16);
        this.tempLeftRightOffset = 0;
        return true;
    }

    public void setHorizontalOffsetEnabled(boolean z14) {
        C18843g c18843g = this.viewOffsetHelper;
        if (c18843g != null) {
            c18843g.m49883h(z14);
        }
    }

    public boolean setLeftAndRightOffset(int i14) {
        C18843g c18843g = this.viewOffsetHelper;
        if (c18843g != null) {
            return c18843g.m49884i(i14);
        }
        this.tempLeftRightOffset = i14;
        return false;
    }

    public boolean setTopAndBottomOffset(int i14) {
        C18843g c18843g = this.viewOffsetHelper;
        if (c18843g != null) {
            return c18843g.m49885j(i14);
        }
        this.tempTopBottomOffset = i14;
        return false;
    }

    public void setVerticalOffsetEnabled(boolean z14) {
        C18843g c18843g = this.viewOffsetHelper;
        if (c18843g != null) {
            c18843g.m49886k(z14);
        }
    }

    public C18842f(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.tempTopBottomOffset = 0;
        this.tempLeftRightOffset = 0;
    }
}
