package com.expedia.bookings.androidcommon.animation.transition;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HorizontalTranslateTransition.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\r\u001a\u00020\n¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/animation/transition/HorizontalTranslateTransition;", "Lcom/expedia/bookings/androidcommon/animation/transition/TranslateTransition;", "view", "Landroid/view/View;", "origin", "", "target", "<init>", "(Landroid/view/View;II)V", "toOrigin", "", "progress", "", "toTarget", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class HorizontalTranslateTransition extends TranslateTransition {
    public static final int $stable = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalTranslateTransition(@NotNull View view, int i14, int i15) {
        super(view, i14, i15);
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.expedia.bookings.androidcommon.animation.transition.TranslateTransition
    public void toOrigin(float progress) {
        getView().setTranslationX(getTarget() + (progress * (getOrigin() - getTarget())));
    }

    @Override // com.expedia.bookings.androidcommon.animation.transition.TranslateTransition
    public void toTarget(float progress) {
        getView().setTranslationX(getOrigin() + (progress * (getTarget() - getOrigin())));
    }

    public final void toOrigin() {
        getView().setTranslationX(getOrigin());
    }

    public final void toTarget() {
        getView().setTranslationX(getTarget());
    }
}
