package com.expedia.account.presenter;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.expedia.account.presenter.Presenter;
import com.expedia.account.util.PresenterUtils;

/* loaded from: classes3.dex */
public class ScaleTransitionImageSwap extends Presenter.Transition {
    private Drawable mEndDrawable;
    private float mEndScale;
    private Drawable mStartDrawable;
    private float mStartScale;
    private ImageView vTargetView;

    public ScaleTransitionImageSwap(ImageView imageView, Drawable drawable, Drawable drawable2, float f14, float f15) {
        this.vTargetView = imageView;
        this.mStartDrawable = drawable;
        this.mEndDrawable = drawable2;
        this.mStartScale = f14;
        this.mEndScale = f15;
    }

    @Override // com.expedia.account.presenter.Presenter.Transition
    public void finalizeTransition(boolean z14) {
        this.vTargetView.setImageDrawable(z14 ? this.mEndDrawable : this.mStartDrawable);
        this.vTargetView.setScaleX(z14 ? this.mEndScale : this.mStartScale);
        this.vTargetView.setScaleY(z14 ? this.mEndScale : this.mStartScale);
    }

    @Override // com.expedia.account.presenter.Presenter.Transition
    public void startTransition(boolean z14) {
        this.vTargetView.setImageDrawable(z14 ? this.mStartDrawable : this.mEndDrawable);
        this.vTargetView.setScaleX(z14 ? this.mStartScale : this.mEndScale);
        this.vTargetView.setScaleY(z14 ? this.mStartScale : this.mEndScale);
    }

    @Override // com.expedia.account.presenter.Presenter.Transition
    public void updateTransition(float f14, boolean z14) {
        float fCalculateStep = PresenterUtils.calculateStep(z14 ? this.mStartScale : this.mEndScale, z14 ? this.mEndScale : this.mStartScale, f14);
        this.vTargetView.setScaleY(fCalculateStep);
        this.vTargetView.setScaleX(fCalculateStep);
    }
}
