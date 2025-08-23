package com.expedia.bookings.androidcommon.animation;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ResizeHeightAnimator.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0013B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0001H\u0016J \u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0011R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/animation/ResizeHeightAnimator;", "Landroid/animation/ValueAnimator;", "Landroid/animation/ValueAnimator$AnimatorUpdateListener;", "animationDuration", "", "<init>", "(J)V", "onAnimationUpdate", "", "anim", "resizeSpecList", "Ljava/util/ArrayList;", "Lcom/expedia/bookings/androidcommon/animation/ResizeHeightAnimator$ResizeSpec;", "addViewSpec", "view", "Landroid/view/View;", "targetHeight", "", "startHeight", "ResizeSpec", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ResizeHeightAnimator extends ValueAnimator implements ValueAnimator.AnimatorUpdateListener {
    public static final int $stable = 8;

    @NotNull
    private ArrayList<ResizeSpec> resizeSpecList = new ArrayList<>();

    /* compiled from: ResizeHeightAnimator.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/animation/ResizeHeightAnimator$ResizeSpec;", "", "view", "Landroid/view/View;", "startHeight", "", "targetHeight", "<init>", "(Landroid/view/View;II)V", "getView", "()Landroid/view/View;", "getStartHeight", "()I", "getTargetHeight", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ResizeSpec {
        private final int startHeight;
        private final int targetHeight;

        @NotNull
        private final View view;

        public ResizeSpec(@NotNull View view, int i14, int i15) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.view = view;
            this.startHeight = i14;
            this.targetHeight = i15;
        }

        public static /* synthetic */ ResizeSpec copy$default(ResizeSpec resizeSpec, View view, int i14, int i15, int i16, Object obj) {
            if ((i16 & 1) != 0) {
                view = resizeSpec.view;
            }
            if ((i16 & 2) != 0) {
                i14 = resizeSpec.startHeight;
            }
            if ((i16 & 4) != 0) {
                i15 = resizeSpec.targetHeight;
            }
            return resizeSpec.copy(view, i14, i15);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final View getView() {
            return this.view;
        }

        /* renamed from: component2, reason: from getter */
        public final int getStartHeight() {
            return this.startHeight;
        }

        /* renamed from: component3, reason: from getter */
        public final int getTargetHeight() {
            return this.targetHeight;
        }

        @NotNull
        public final ResizeSpec copy(@NotNull View view, int startHeight, int targetHeight) {
            Intrinsics.checkNotNullParameter(view, "view");
            return new ResizeSpec(view, startHeight, targetHeight);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ResizeSpec)) {
                return false;
            }
            ResizeSpec resizeSpec = (ResizeSpec) other;
            return Intrinsics.m123810e(this.view, resizeSpec.view) && this.startHeight == resizeSpec.startHeight && this.targetHeight == resizeSpec.targetHeight;
        }

        public final int getStartHeight() {
            return this.startHeight;
        }

        public final int getTargetHeight() {
            return this.targetHeight;
        }

        @NotNull
        public final View getView() {
            return this.view;
        }

        public int hashCode() {
            return (((this.view.hashCode() * 31) + Integer.hashCode(this.startHeight)) * 31) + Integer.hashCode(this.targetHeight);
        }

        @NotNull
        public String toString() {
            return "ResizeSpec(view=" + this.view + ", startHeight=" + this.startHeight + ", targetHeight=" + this.targetHeight + ")";
        }
    }

    public ResizeHeightAnimator(long j14) {
        setFloatValues(0.0f, 1.0f);
        setInterpolator(new AccelerateDecelerateInterpolator());
        setDuration(j14);
        addUpdateListener(this);
    }

    public static /* synthetic */ void addViewSpec$default(ResizeHeightAnimator resizeHeightAnimator, View view, int i14, int i15, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            i15 = view.getHeight();
        }
        resizeHeightAnimator.addViewSpec(view, i14, i15);
    }

    public final void addViewSpec(@NotNull View view, int targetHeight, int startHeight) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.resizeSpecList.add(new ResizeSpec(view, startHeight, Math.max(0, targetHeight)));
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(@NotNull ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        Iterator<ResizeSpec> it = this.resizeSpecList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            ResizeSpec next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            ResizeSpec resizeSpec = next;
            int targetHeight = resizeSpec.getTargetHeight() - resizeSpec.getStartHeight();
            float startHeight = resizeSpec.getStartHeight();
            Object animatedValue = getAnimatedValue();
            Intrinsics.m123813h(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue = startHeight + (targetHeight * ((Float) animatedValue).floatValue());
            ViewGroup.LayoutParams layoutParams = resizeSpec.getView().getLayoutParams();
            layoutParams.height = (int) fFloatValue;
            resizeSpec.getView().setLayoutParams(layoutParams);
        }
    }
}
