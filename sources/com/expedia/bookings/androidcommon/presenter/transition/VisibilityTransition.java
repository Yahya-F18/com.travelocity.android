package com.expedia.bookings.androidcommon.presenter.transition;

import android.view.View;
import android.view.animation.Interpolator;
import com.expedia.bookings.androidcommon.presenter.Presenter;

/* loaded from: classes3.dex */
public class VisibilityTransition extends Presenter.Transition {
    private final Presenter presenter;

    public VisibilityTransition(Presenter presenter, Class cls, Class cls2) {
        super(cls.getName(), cls2.getName(), (Interpolator) null, 0);
        this.presenter = presenter;
    }

    @Override // com.expedia.bookings.androidcommon.presenter.Presenter.Transition
    public void endTransition(boolean z14) {
        String str = z14 ? this.state2 : this.state1;
        String str2 = z14 ? this.state1 : this.state2;
        for (int i14 = 0; i14 < this.presenter.getChildCount(); i14++) {
            View childAt = this.presenter.getChildAt(i14);
            if (childAt.getClass().getName().equals(str)) {
                childAt.setVisibility(0);
            } else if (childAt.getClass().getName().equals(str2)) {
                childAt.setVisibility(8);
            }
        }
    }
}
