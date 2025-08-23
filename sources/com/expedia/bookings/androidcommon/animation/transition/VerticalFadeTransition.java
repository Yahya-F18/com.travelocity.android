package com.expedia.bookings.androidcommon.animation.transition;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: VerticalFadeTransition.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/animation/transition/VerticalFadeTransition;", "", "view", "Landroid/view/View;", "origin", "", "target", "<init>", "(Landroid/view/View;II)V", "translateTransition", "Lcom/expedia/bookings/androidcommon/animation/transition/VerticalTranslateTransition;", "fadeIn", "", "progress", "", "fadeOut", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class VerticalFadeTransition {
    public static final int $stable = 8;
    private final int origin;
    private final int target;

    @NotNull
    private final VerticalTranslateTransition translateTransition;

    @NotNull
    private final View view;

    public VerticalFadeTransition(@NotNull View view, int i14, int i15) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
        this.origin = i14;
        this.target = i15;
        this.translateTransition = new VerticalTranslateTransition(view, i14, i15);
    }

    public final void fadeIn(float progress) {
        this.translateTransition.toOrigin(progress);
        this.view.setAlpha(progress);
    }

    public final void fadeOut(float progress) {
        this.translateTransition.toTarget(progress);
        this.view.setAlpha(1 - progress);
    }
}
