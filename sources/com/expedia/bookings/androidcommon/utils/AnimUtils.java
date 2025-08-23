package com.expedia.bookings.androidcommon.utils;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import com.expedia.android.design.C9671R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.hotels.utils.HotelDetailConstants;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnimUtils.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0007J\u001e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00072\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\rJ \u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000fJ \u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000fJ\u000e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\n\u001a\u00020\u0007H\u0002¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/AnimUtils;", "", "<init>", "()V", "reverseRotate", "", Defaults.ABLY_VERSION_PARAM, "Landroid/view/View;", "rotate", "slideDownAndGone", "view", "slideUpAndVisible", "runAfterAnimation", "Lkotlin/Function0;", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "", "delay", "fadeIn", "contentView", "slideUp", "slideDown", "getDisplayMetrics", "Landroid/util/DisplayMetrics;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AnimUtils {
    public static final int $stable = 0;

    @NotNull
    public static final AnimUtils INSTANCE = new AnimUtils();

    private AnimUtils() {
    }

    public static /* synthetic */ void fadeIn$default(AnimUtils animUtils, View view, long j14, long j15, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            j15 = 0;
        }
        animUtils.fadeIn(view, j14, j15);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fadeIn$lambda$7$lambda$6(View view, long j14) {
        view.animate().alpha(1.0f).setDuration(j14).setListener(null);
    }

    private final DisplayMetrics getDisplayMetrics(View view) {
        return view.getContext().getResources().getDisplayMetrics();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void slideUpAndVisible$default(AnimUtils animUtils, View view, Function0 function0, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            function0 = new Function0() { // from class: com.expedia.bookings.androidcommon.utils.e
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.f159932a;
                }
            };
        }
        animUtils.slideUpAndVisible(view, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void slideUpAndVisible$lambda$5$lambda$4(View view, long j14) {
        view.setTranslationY(INSTANCE.getDisplayMetrics(view) != null ? r0.heightPixels - view.getY() : view.getY());
        view.setVisibility(0);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", 0.0f);
        objectAnimatorOfFloat.setDuration(j14);
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        objectAnimatorOfFloat.start();
    }

    public final void fadeIn(@NotNull final View contentView, final long duration, long delay) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        contentView.setAlpha(0.0f);
        contentView.setVisibility(0);
        contentView.postDelayed(new Runnable() { // from class: com.expedia.bookings.androidcommon.utils.g
            @Override // java.lang.Runnable
            public final void run() {
                AnimUtils.fadeIn$lambda$7$lambda$6(contentView, duration);
            }
        }, delay);
    }

    public final void reverseRotate(@NotNull View v14) {
        Intrinsics.checkNotNullParameter(v14, "v");
        v14.startAnimation(AnimationUtils.loadAnimation(v14.getContext(), C10001R.anim.rotate_reverse));
    }

    public final void rotate(@NotNull View v14) {
        Intrinsics.checkNotNullParameter(v14, "v");
        v14.startAnimation(AnimationUtils.loadAnimation(v14.getContext(), C10001R.anim.rotate));
    }

    public final void slideDown(@NotNull View v14) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(v14, "v");
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(v14.getContext(), C9671R.anim.slide_down);
        animationLoadAnimation.setDuration(400L);
        animationLoadAnimation.setFillAfter(true);
        v14.startAnimation(animationLoadAnimation);
    }

    public final void slideDownAndGone(@NotNull final View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", getDisplayMetrics(view) != null ? r2.heightPixels - view.getY() : view.getY());
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.expedia.bookings.androidcommon.utils.AnimUtils$slideDownAndGone$1$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                view.setVisibility(8);
                view.setTranslationY(0.0f);
            }
        });
        objectAnimatorOfFloat.start();
    }

    public final void slideUp(@NotNull View v14) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(v14, "v");
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(v14.getContext(), C9671R.anim.slide_up);
        animationLoadAnimation.setDuration(100L);
        v14.startAnimation(animationLoadAnimation);
    }

    public final void slideUpAndVisible(@NotNull View view, @NotNull final Function0<Unit> runAfterAnimation) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(runAfterAnimation, "runAfterAnimation");
        view.setTranslationY(getDisplayMetrics(view) != null ? r2.heightPixels - view.getY() : view.getY());
        view.setVisibility(0);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", 0.0f);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.expedia.bookings.androidcommon.utils.AnimUtils$slideUpAndVisible$2$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                runAfterAnimation.invoke();
            }
        });
        objectAnimatorOfFloat.start();
    }

    public static /* synthetic */ void slideUpAndVisible$default(AnimUtils animUtils, View view, long j14, long j15, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            j15 = 0;
        }
        animUtils.slideUpAndVisible(view, j14, j15);
    }

    public final void fadeIn(@NotNull View v14) {
        Intrinsics.checkNotNullParameter(v14, "v");
        v14.startAnimation(AnimationUtils.loadAnimation(v14.getContext(), C10001R.anim.fade_in));
    }

    public final void slideUpAndVisible(@NotNull final View view, final long duration, long delay) {
        Intrinsics.checkNotNullParameter(view, "view");
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null) {
            new Handler(looperMyLooper).postDelayed(new Runnable() { // from class: com.expedia.bookings.androidcommon.utils.f
                @Override // java.lang.Runnable
                public final void run() {
                    AnimUtils.slideUpAndVisible$lambda$5$lambda$4(view, duration);
                }
            }, delay);
        }
    }
}
