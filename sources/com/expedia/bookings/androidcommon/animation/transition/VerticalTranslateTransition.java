package com.expedia.bookings.androidcommon.animation.transition;

import android.view.View;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: VerticalTranslateTransition.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\r\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010R%\u0010\u0013\u001a\u0010\u0012\f\u0012\n \u0012*\u0004\u0018\u00010\u000b0\u000b0\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/animation/transition/VerticalTranslateTransition;", "Lcom/expedia/bookings/androidcommon/animation/transition/TranslateTransition;", "Landroid/view/View;", "view", "", "origin", "target", "<init>", "(Landroid/view/View;II)V", "", "progress", "", "toOrigin", "(F)V", "toTarget", "jumpToTarget", "()V", "Lvt3/b;", "kotlin.jvm.PlatformType", "reachedTargetSubject", "Lvt3/b;", "getReachedTargetSubject", "()Lvt3/b;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class VerticalTranslateTransition extends TranslateTransition {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Unit> reachedTargetSubject;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerticalTranslateTransition(@NotNull View view, int i14, int i15) {
        super(view, i14, i15);
        Intrinsics.checkNotNullParameter(view, "view");
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.reachedTargetSubject = c78332bM246056c;
    }

    @NotNull
    public final C78332b<Unit> getReachedTargetSubject() {
        return this.reachedTargetSubject;
    }

    public final void jumpToTarget() {
        getView().setTranslationY(getTarget());
        this.reachedTargetSubject.onNext(Unit.f159932a);
    }

    @Override // com.expedia.bookings.androidcommon.animation.transition.TranslateTransition
    public void toOrigin(float progress) {
        getView().setTranslationY(getTarget() + (progress * (getOrigin() - getTarget())));
    }

    @Override // com.expedia.bookings.androidcommon.animation.transition.TranslateTransition
    public void toTarget(float progress) {
        getView().setTranslationY(getOrigin() + (progress * (getTarget() - getOrigin())));
    }
}
