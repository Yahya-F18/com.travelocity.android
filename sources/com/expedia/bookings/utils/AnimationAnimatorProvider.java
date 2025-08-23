package com.expedia.bookings.utils;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import com.expedia.bookings.androidcommon.utils.AnimationAnimatorSource;
import com.expedia.bookings.utils.GlobalSettingsUtils;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnimationAnimatorProvider.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J \u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/utils/AnimationAnimatorProvider;", "Lcom/expedia/bookings/androidcommon/utils/AnimationAnimatorSource;", "globalSettingsUtils", "Lcom/expedia/bookings/utils/GlobalSettingsUtils$Companion;", "<init>", "(Lcom/expedia/bookings/utils/GlobalSettingsUtils$Companion;)V", "argbEvaluator", "Landroid/animation/ArgbEvaluator;", "setupLoadingAnimation", "Landroid/animation/ValueAnimator;", "view", "Landroid/view/View;", "forward", "", "animateBackground", "startColor", "", "endColor", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class AnimationAnimatorProvider implements AnimationAnimatorSource {
    public static final int $stable = 8;

    @NotNull
    private final ArgbEvaluator argbEvaluator;

    @NotNull
    private final GlobalSettingsUtils.Companion globalSettingsUtils;

    /* JADX WARN: Multi-variable type inference failed */
    public AnimationAnimatorProvider() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final ValueAnimator animateBackground(final View view, int startColor, int endColor) {
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(this.argbEvaluator, Integer.valueOf(startColor), Integer.valueOf(endColor));
        valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.expedia.bookings.utils.i
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AnimationAnimatorProvider.animateBackground$lambda$0(view, valueAnimator);
            }
        });
        valueAnimatorOfObject.setRepeatMode(2);
        valueAnimatorOfObject.setRepeatCount(-1);
        valueAnimatorOfObject.setDuration(600L);
        valueAnimatorOfObject.start();
        Intrinsics.m123812g(valueAnimatorOfObject);
        return valueAnimatorOfObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateBackground$lambda$0(View view, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.m123813h(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        view.setBackgroundColor(((Integer) animatedValue).intValue());
    }

    @Override // com.expedia.bookings.androidcommon.utils.AnimationAnimatorSource
    public ValueAnimator setupLoadingAnimation(@NotNull View view, boolean forward) {
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = view.getContext();
        int color = context.getColor(C18515R.color.card__placeholder__light__background_color);
        int color2 = context.getColor(C18515R.color.card__placeholder__dark__background_color);
        GlobalSettingsUtils.Companion companion = this.globalSettingsUtils;
        Intrinsics.m123812g(context);
        if (companion.getAnimatorDurationScale(context) != 0.0f) {
            return forward ? animateBackground(view, color2, color) : animateBackground(view, color, color2);
        }
        view.setBackgroundColor(color);
        return null;
    }

    public AnimationAnimatorProvider(@NotNull GlobalSettingsUtils.Companion globalSettingsUtils) {
        Intrinsics.checkNotNullParameter(globalSettingsUtils, "globalSettingsUtils");
        this.globalSettingsUtils = globalSettingsUtils;
        this.argbEvaluator = new ArgbEvaluator();
    }

    public /* synthetic */ AnimationAnimatorProvider(GlobalSettingsUtils.Companion companion, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? GlobalSettingsUtils.INSTANCE : companion);
    }
}
