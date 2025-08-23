package com.expedia.bookings.launch;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.animation.AnimationUtils;
import com.expedia.bookings.androidcommon.C10001R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ViewAnimations.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m122960d2 = {"animateVisibility", "", "Landroid/view/View;", "shouldShow", "", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ViewAnimationsKt {
    public static final void animateVisibility(@NotNull final View view, final boolean z14) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        float height = z14 ? 0.0f : view.getHeight();
        if (z14) {
            view.setVisibility(0);
        }
        view.animate().translationY(height).setDuration(300L).setInterpolator(AnimationUtils.loadInterpolator(view.getContext(), C10001R.anim.app_shell_slide_interpolator)).setListener(new AnimatorListenerAdapter() { // from class: com.expedia.bookings.launch.ViewAnimationsKt.animateVisibility.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (z14) {
                    return;
                }
                view.setVisibility(8);
            }
        }).start();
    }
}
