package com.expedia.bookings.launch.pullrefresh;

import android.animation.Animator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.design.extensions.ViewExtensionsKt;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.utils.AnimatorSource;
import com.expedia.bookings.utils.Constants;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: PullRefreshMessageViewHolder.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/launch/pullrefresh/PullRefreshMessageViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Lcom/eg/android/ui/components/TextView;", "messageTextView", "Lcom/expedia/bookings/utils/AnimatorSource;", "animatorSource", "<init>", "(Lcom/eg/android/ui/components/TextView;Lcom/expedia/bookings/utils/AnimatorSource;)V", "Landroid/view/View;", "view", "", "animateMessageTextView", "(Landroid/view/View;)V", "Lcom/expedia/bookings/launch/pullrefresh/PullRefreshMessageViewModel;", "pullRefreshMessageViewModel", "bind", "(Lcom/expedia/bookings/launch/pullrefresh/PullRefreshMessageViewModel;)V", "Lcom/eg/android/ui/components/TextView;", "Lcom/expedia/bookings/utils/AnimatorSource;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class PullRefreshMessageViewHolder extends RecyclerView.AbstractC4667e0 {
    public static final int $stable = 8;

    @NotNull
    private final AnimatorSource animatorSource;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final TextView messageTextView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PullRefreshMessageViewHolder(@NotNull TextView messageTextView, @NotNull AnimatorSource animatorSource) {
        super(messageTextView);
        Intrinsics.checkNotNullParameter(messageTextView, "messageTextView");
        Intrinsics.checkNotNullParameter(animatorSource, "animatorSource");
        this.messageTextView = messageTextView;
        this.animatorSource = animatorSource;
        this.compositeDisposable = new C83961b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void animateMessageTextView(final View view) {
        view.measure(View.MeasureSpec.makeMeasureSpec(view.getWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredHeight = view.getMeasuredHeight();
        ViewExtensionsKt.changeHeight(view, 0);
        view.setAlpha(0.0f);
        Animator heightChangeAnimator = this.animatorSource.getHeightChangeAnimator(view, 0, measuredHeight, 500L, null);
        final Animator alphaAnimator = this.animatorSource.getAlphaAnimator(view, 0.0f, 1.0f, 500L, null);
        final Animator heightChangeAnimator2 = this.animatorSource.getHeightChangeAnimator(view, measuredHeight, 0, 500L, null);
        final Animator alphaAnimator2 = this.animatorSource.getAlphaAnimator(view, 1.0f, 0.0f, 500L, null);
        alphaAnimator2.setStartDelay(Constants.REVIEWS_SCREEN_LOADING_ANIMATION_DURATION);
        heightChangeAnimator.addListener(new Animator.AnimatorListener() { // from class: com.expedia.bookings.launch.pullrefresh.PullRefreshMessageViewHolder$animateMessageTextView$$inlined$doOnEnd$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator animator) {
                ViewExtensionsKt.changeHeight(view, -2);
                alphaAnimator.start();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(@NotNull Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(@NotNull Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(@NotNull Animator animator) {
            }
        });
        alphaAnimator.addListener(new Animator.AnimatorListener() { // from class: com.expedia.bookings.launch.pullrefresh.PullRefreshMessageViewHolder$animateMessageTextView$$inlined$doOnEnd$2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator animator) {
                view.setAlpha(1.0f);
                alphaAnimator2.start();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(@NotNull Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(@NotNull Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(@NotNull Animator animator) {
            }
        });
        alphaAnimator2.addListener(new Animator.AnimatorListener() { // from class: com.expedia.bookings.launch.pullrefresh.PullRefreshMessageViewHolder$animateMessageTextView$$inlined$doOnEnd$3
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator animator) {
                view.setAlpha(0.0f);
                heightChangeAnimator2.start();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(@NotNull Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(@NotNull Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(@NotNull Animator animator) {
            }
        });
        heightChangeAnimator2.addListener(new Animator.AnimatorListener() { // from class: com.expedia.bookings.launch.pullrefresh.PullRefreshMessageViewHolder$animateMessageTextView$$inlined$doOnEnd$4
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator animator) {
                ViewExtensionsKt.changeHeight(view, 0);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(@NotNull Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(@NotNull Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(@NotNull Animator animator) {
            }
        });
        heightChangeAnimator.start();
    }

    public final void bind(@NotNull PullRefreshMessageViewModel pullRefreshMessageViewModel) {
        Intrinsics.checkNotNullParameter(pullRefreshMessageViewModel, "pullRefreshMessageViewModel");
        this.compositeDisposable.m264282e();
        InterfaceC83962c interfaceC83962cSubscribe = pullRefreshMessageViewModel.getAnimateMessageObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.launch.pullrefresh.PullRefreshMessageViewHolder.bind.1
            @Override // zs3.InterfaceC88517g
            public final void accept(String str) {
                PullRefreshMessageViewHolder.this.messageTextView.setText(str);
                PullRefreshMessageViewHolder pullRefreshMessageViewHolder = PullRefreshMessageViewHolder.this;
                pullRefreshMessageViewHolder.animateMessageTextView(pullRefreshMessageViewHolder.messageTextView);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }
}
