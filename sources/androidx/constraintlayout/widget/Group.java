package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: classes.dex */
public class Group extends ConstraintHelper {
    public Group(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: j */
    public void mo16025j(ConstraintLayout constraintLayout) {
        m16024i(constraintLayout);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: n */
    public void mo15805n(AttributeSet attributeSet) {
        super.mo15805n(attributeSet);
        this.f20671h = false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onAttachedToWindow() throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        super.onAttachedToWindow();
        m16023h();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: p */
    public void mo16029p(ConstraintLayout constraintLayout) {
        ConstraintLayout.C3708b c3708b = (ConstraintLayout.C3708b) getLayoutParams();
        c3708b.f20746v0.m242028m1(0);
        c3708b.f20746v0.m241970N0(0);
    }

    @Override // android.view.View
    public void setElevation(float f14) {
        super.setElevation(f14);
        m16023h();
    }

    @Override // android.view.View
    public void setVisibility(int i14) {
        super.setVisibility(i14);
        m16023h();
    }
}
