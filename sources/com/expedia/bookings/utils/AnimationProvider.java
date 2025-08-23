package com.expedia.bookings.utils;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import com.expedia.hotels.utils.HotelDetailConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnimationProvider.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0002\u0010\rJ\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/utils/AnimationProvider;", "Lcom/expedia/bookings/utils/AnimationSource;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getAlphaAnimation", "Landroid/view/animation/Animation;", "fromAlpha", "", "toAlpha", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "", "(FFLjava/lang/Long;)Landroid/view/animation/Animation;", "crossFade", "", "sourceView", "Landroid/view/View;", "targetView", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class AnimationProvider implements AnimationSource {

    @NotNull
    private final Context context;

    public AnimationProvider(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.expedia.bookings.utils.AnimationSource
    public void crossFade(@NotNull final View sourceView, @NotNull View targetView) {
        Intrinsics.checkNotNullParameter(sourceView, "sourceView");
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        long integer = this.context.getResources().getInteger(R.integer.config_shortAnimTime);
        sourceView.setAlpha(1.0f);
        sourceView.setVisibility(0);
        sourceView.animate().alpha(0.0f).setDuration(integer).setListener(new AnimatorListenerAdapter() { // from class: com.expedia.bookings.utils.AnimationProvider$crossFade$1$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                sourceView.setVisibility(4);
            }
        });
        targetView.setAlpha(0.0f);
        targetView.setVisibility(0);
        targetView.animate().alpha(1.0f).setDuration(integer).setListener(null);
    }

    @Override // com.expedia.bookings.utils.AnimationSource
    @NotNull
    public Animation getAlphaAnimation(float fromAlpha, float toAlpha, Long duration) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(fromAlpha, toAlpha);
        if (duration != null) {
            alphaAnimation.setDuration(duration.longValue());
        }
        return alphaAnimation;
    }
}
