package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import com.google.android.material.C18818R;
import p423m3.C46023c1;
import ul3.C75964d;
import ul3.C75965e;
import ul3.C75966f;

/* loaded from: classes10.dex */
public final class LinearProgressIndicator extends BaseProgressIndicator<C75966f> {

    /* renamed from: s */
    public static final int f62498s = C18818R.style.Widget_MaterialComponents_LinearProgressIndicator;

    public LinearProgressIndicator(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C18818R.attr.linearProgressIndicatorStyle);
    }

    public int getIndeterminateAnimationType() {
        return ((C75966f) this.f62455d).f307854g;
    }

    public int getIndicatorDirection() {
        return ((C75966f) this.f62455d).f307855h;
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    /* renamed from: o */
    public void mo51180o(int i14, boolean z14) {
        S s14 = this.f62455d;
        if (s14 != 0 && ((C75966f) s14).f307854g == 0 && isIndeterminate()) {
            return;
        }
        super.mo51180o(i14, z14);
    }

    @Override // android.view.View
    public void onLayout(boolean z14, int i14, int i15, int i16, int i17) {
        super.onLayout(z14, i14, i15, i16, i17);
        S s14 = this.f62455d;
        C75966f c75966f = (C75966f) s14;
        boolean z15 = true;
        if (((C75966f) s14).f307855h != 1 && ((C46023c1.m145044z(this) != 1 || ((C75966f) this.f62455d).f307855h != 2) && (C46023c1.m145044z(this) != 0 || ((C75966f) this.f62455d).f307855h != 3))) {
            z15 = false;
        }
        c75966f.f307856i = z15;
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onSizeChanged(int i14, int i15, int i16, int i17) {
        int paddingLeft = i14 - (getPaddingLeft() + getPaddingRight());
        int paddingTop = i15 - (getPaddingTop() + getPaddingBottom());
        IndeterminateDrawable<C75966f> indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable != null) {
            indeterminateDrawable.setBounds(0, 0, paddingLeft, paddingTop);
        }
        DeterminateDrawable<C75966f> progressDrawable = getProgressDrawable();
        if (progressDrawable != null) {
            progressDrawable.setBounds(0, 0, paddingLeft, paddingTop);
        }
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public C75966f mo51174i(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        return new C75966f(context, attributeSet);
    }

    /* renamed from: s */
    public final void m51222s() {
        setIndeterminateDrawable(IndeterminateDrawable.m51216t(getContext(), (C75966f) this.f62455d));
        setProgressDrawable(DeterminateDrawable.m51185v(getContext(), (C75966f) this.f62455d));
    }

    public void setIndeterminateAnimationType(int i14) {
        if (((C75966f) this.f62455d).f307854g == i14) {
            return;
        }
        if (m51182q() && isIndeterminate()) {
            throw new IllegalStateException("Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode.");
        }
        S s14 = this.f62455d;
        ((C75966f) s14).f307854g = i14;
        ((C75966f) s14).mo238005e();
        if (i14 == 0) {
            getIndeterminateDrawable().m51219w(new C75964d((C75966f) this.f62455d));
        } else {
            getIndeterminateDrawable().m51219w(new C75965e(getContext(), (C75966f) this.f62455d));
        }
        invalidate();
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setIndicatorColor(@NonNull int... iArr) {
        super.setIndicatorColor(iArr);
        ((C75966f) this.f62455d).mo238005e();
    }

    public void setIndicatorDirection(int i14) {
        S s14 = this.f62455d;
        ((C75966f) s14).f307855h = i14;
        C75966f c75966f = (C75966f) s14;
        boolean z14 = true;
        if (i14 != 1 && ((C46023c1.m145044z(this) != 1 || ((C75966f) this.f62455d).f307855h != 2) && (C46023c1.m145044z(this) != 0 || i14 != 3))) {
            z14 = false;
        }
        c75966f.f307856i = z14;
        invalidate();
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setTrackCornerRadius(int i14) {
        super.setTrackCornerRadius(i14);
        ((C75966f) this.f62455d).mo238005e();
        invalidate();
    }

    public LinearProgressIndicator(@NonNull Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14, f62498s);
        m51222s();
    }
}
