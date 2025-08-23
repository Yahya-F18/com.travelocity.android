package com.expedia.bookings.androidcommon.util;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import androidx.core.app.C3733c;
import com.expedia.android.design.C9671R;
import com.expedia.bookings.androidcommon.C10001R;
import p005a3.C0149a;

/* loaded from: classes3.dex */
public class AnimUtils {
    private static final float[] FADE_IN = {0.0f, 1.0f};
    private static final float[] FADE_OUT = {1.0f, 0.0f};

    public static Bundle createActivityScaleBundle(View view) {
        return C3733c.m16231b(view, 0, 0, view.getWidth(), view.getHeight()).mo16232c();
    }

    public static Animator createFadeAnimator(View view, boolean z14) {
        return ObjectAnimator.ofFloat(view, "alpha", z14 ? FADE_IN : FADE_OUT);
    }

    public static void doTheHarlemShake(View view) {
        view.startAnimation(AnimationUtils.loadAnimation(view.getContext(), C10001R.anim.wiggle));
    }

    public static void progressForward(View view) {
        Context context = view.getContext();
        int i14 = context.getResources().getDisplayMetrics().widthPixels;
        int intrinsicWidth = C0149a.getDrawable(context, C10001R.drawable.packages_loading_pattern).getIntrinsicWidth();
        int i15 = 0;
        while (i15 < i14) {
            i15 += intrinsicWidth;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = i15 + (intrinsicWidth * 3);
        view.setLayoutParams(layoutParams);
        Animation translateAnimation = new TranslateAnimation(-(intrinsicWidth * 2), 0.0f, 0.0f, 0.0f);
        translateAnimation.setInterpolator(new LinearInterpolator());
        translateAnimation.setRepeatCount(-1);
        translateAnimation.setDuration(1000L);
        view.startAnimation(translateAnimation);
    }

    public static void reverseRotate(View view) {
        view.startAnimation(AnimationUtils.loadAnimation(view.getContext(), C10001R.anim.rotate_reverse));
    }

    public static void rotate(View view) {
        view.startAnimation(AnimationUtils.loadAnimation(view.getContext(), C10001R.anim.rotate));
    }

    public static void slideUp(View view) throws Resources.NotFoundException {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(view.getContext(), C9671R.anim.slide_up);
        animationLoadAnimation.setDuration(100L);
        view.startAnimation(animationLoadAnimation);
    }

    public static Animator createFadeAnimator(View view, boolean z14, long j14) {
        return createFadeAnimator(view, z14).setDuration(j14);
    }
}
