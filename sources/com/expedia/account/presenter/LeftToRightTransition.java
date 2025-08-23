package com.expedia.account.presenter;

import android.view.View;
import com.expedia.account.presenter.Presenter;

/* loaded from: classes3.dex */
public class LeftToRightTransition extends Presenter.Transition {
    private final String left;
    private final Presenter presenter;
    private final String right;

    public LeftToRightTransition(Presenter presenter, String str, String str2) {
        super(str, str2);
        this.presenter = presenter;
        this.left = str;
        this.right = str2;
    }

    @Override // com.expedia.account.presenter.Presenter.Transition
    public void finalizeTransition(boolean z14) {
        for (int i14 = 0; i14 < this.presenter.getChildCount(); i14++) {
            View childAt = this.presenter.getChildAt(i14);
            if (childAt.getClass().getName().equals(this.left)) {
                childAt.setVisibility(z14 ? 8 : 0);
                childAt.setTranslationX(0.0f);
            }
            if (childAt.getClass().getName().equals(this.right)) {
                childAt.setVisibility(z14 ? 0 : 8);
                childAt.setTranslationX(0.0f);
            }
        }
    }

    @Override // com.expedia.account.presenter.Presenter.Transition
    public void startTransition(boolean z14) {
        for (int i14 = 0; i14 < this.presenter.getChildCount(); i14++) {
            View childAt = this.presenter.getChildAt(i14);
            if (childAt.getClass().getName().equals(this.left)) {
                childAt.setTranslationX(z14 ? 0.0f : -childAt.getWidth());
                childAt.setVisibility(0);
            }
            if (childAt.getClass().getName().equals(this.right)) {
                childAt.setTranslationX(z14 ? childAt.getWidth() : 0.0f);
                childAt.setVisibility(0);
            }
        }
    }

    @Override // com.expedia.account.presenter.Presenter.Transition
    public void updateTransition(float f14, boolean z14) {
        for (int i14 = 0; i14 < this.presenter.getChildCount(); i14++) {
            View childAt = this.presenter.getChildAt(i14);
            if (childAt.getClass().getName().equals(this.left)) {
                childAt.setTranslationX(z14 ? (-r2) * f14 : childAt.getWidth() * (f14 - 1.0f));
            }
            if (childAt.getClass().getName().equals(this.right)) {
                childAt.setTranslationX(z14 ? (-r2) * (f14 - 1.0f) : childAt.getWidth() * f14);
            }
        }
    }

    @Override // com.expedia.account.presenter.Presenter.Transition
    public void endTransition(boolean z14) {
    }
}
