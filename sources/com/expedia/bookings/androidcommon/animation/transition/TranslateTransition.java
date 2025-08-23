package com.expedia.bookings.androidcommon.animation.transition;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TranslateTransition.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H&R\u0014\u0010\u0002\u001a\u00020\u0003X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0005X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0006\u001a\u00020\u0005X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/animation/transition/TranslateTransition;", "", "view", "Landroid/view/View;", "origin", "", "target", "<init>", "(Landroid/view/View;II)V", "getView", "()Landroid/view/View;", "getOrigin", "()I", "getTarget", "toTarget", "", "progress", "", "toOrigin", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class TranslateTransition {
    public static final int $stable = 8;
    private final int origin;
    private final int target;

    @NotNull
    private final View view;

    public TranslateTransition(@NotNull View view, int i14, int i15) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
        this.origin = i14;
        this.target = i15;
    }

    public final int getOrigin() {
        return this.origin;
    }

    public final int getTarget() {
        return this.target;
    }

    @NotNull
    public final View getView() {
        return this.view;
    }

    public abstract void toOrigin(float progress);

    public abstract void toTarget(float progress);
}
