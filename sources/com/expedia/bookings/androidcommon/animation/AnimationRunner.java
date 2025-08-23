package com.expedia.bookings.androidcommon.animation;

import android.content.Context;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.expedia.hotels.utils.HotelDetailConstants;
import java.lang.ref.WeakReference;
import k23.AnimationAnimationListenerC38628a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnimationRunner.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0014\u001a\u00020\u00002\b\b\u0001\u0010\u0015\u001a\u00020\u0016J\u0010\u0010\u0017\u001a\u00020\u00002\b\b\u0001\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0010J\u0014\u0010\u000e\u001a\u00020\u00002\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fJ\u0006\u0010\u0019\u001a\u00020\rJ\b\u0010\u001a\u001a\u00020\rH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/animation/AnimationRunner;", "", "view", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/view/View;Landroid/content/Context;)V", "animationIn", "Landroid/view/animation/Animation;", "animationOut", "beforeAction", "Lkotlin/Function0;", "", "afterAction", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "", "outDelay", "viewRef", "Ljava/lang/ref/WeakReference;", "animIn", "anim", "", "animOut", "delay", "run", "build", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AnimationRunner {
    public static final int $stable = 8;

    @NotNull
    private Function0<Unit> afterAction;
    private Animation animationIn;
    private Animation animationOut;

    @NotNull
    private Function0<Unit> beforeAction;

    @NotNull
    private final Context context;
    private long duration;
    private long outDelay;

    @NotNull
    private final WeakReference<View> viewRef;

    public AnimationRunner(@NotNull View view, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.beforeAction = new Function0() { // from class: com.expedia.bookings.androidcommon.animation.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.f159932a;
            }
        };
        this.afterAction = new Function0() { // from class: com.expedia.bookings.androidcommon.animation.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.f159932a;
            }
        };
        this.duration = 500L;
        this.outDelay = 1000L;
        this.viewRef = new WeakReference<>(view);
    }

    private final void build() {
        Animation animation = this.animationOut;
        if (animation != null) {
            animation.setDuration(this.duration);
            animation.setStartOffset(this.outDelay);
            animation.setAnimationListener(new AnimationAnimationListenerC38628a() { // from class: com.expedia.bookings.androidcommon.animation.AnimationRunner$build$1$1
                @Override // k23.AnimationAnimationListenerC38628a, android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation2) {
                    this.this$0.afterAction.invoke();
                }
            });
        }
        Animation animation2 = this.animationIn;
        if (animation2 != null) {
            animation2.setDuration(this.duration);
            animation2.setAnimationListener(new AnimationAnimationListenerC38628a() { // from class: com.expedia.bookings.androidcommon.animation.AnimationRunner$build$2$1
                @Override // k23.AnimationAnimationListenerC38628a, android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation3) {
                    View view = (View) this.this$0.viewRef.get();
                    if (view != null) {
                        view.startAnimation(this.this$0.animationOut);
                    }
                }

                @Override // k23.AnimationAnimationListenerC38628a, android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation3) {
                    this.this$0.beforeAction.invoke();
                }
            });
        }
    }

    @NotNull
    public final AnimationRunner afterAction(@NotNull Function0<Unit> afterAction) {
        Intrinsics.checkNotNullParameter(afterAction, "afterAction");
        this.afterAction = afterAction;
        return this;
    }

    @NotNull
    public final AnimationRunner animIn(int anim) {
        this.animationIn = AnimationUtils.loadAnimation(this.context, anim);
        return this;
    }

    @NotNull
    public final AnimationRunner animOut(int anim) {
        this.animationOut = AnimationUtils.loadAnimation(this.context, anim);
        return this;
    }

    @NotNull
    public final AnimationRunner duration(long duration) {
        this.duration = duration;
        return this;
    }

    @NotNull
    public final AnimationRunner outDelay(long delay) {
        this.outDelay = delay;
        return this;
    }

    public final void run() {
        build();
        View view = this.viewRef.get();
        if (view != null) {
            view.startAnimation(this.animationIn);
        }
    }
}
