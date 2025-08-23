package com.expedia.bookings.androidcommon.presenter.transition;

import com.expedia.bookings.androidcommon.presenter.Presenter;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CompoundTransition.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000eB#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/presenter/transition/TransitionPortion;", "", "transition", "Lcom/expedia/bookings/androidcommon/presenter/Presenter$Transition;", "startPercent", "", "endPercent", "<init>", "(Lcom/expedia/bookings/androidcommon/presenter/Presenter$Transition;FF)V", "getTransition", "()Lcom/expedia/bookings/androidcommon/presenter/Presenter$Transition;", "getStartPercent", "()F", "getEndPercent", "ImpossibleTransitionTimeFrameException", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TransitionPortion {
    public static final int $stable = 8;
    private final float endPercent;
    private final float startPercent;

    @NotNull
    private final Presenter.Transition transition;

    /* compiled from: CompoundTransition.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/presenter/transition/TransitionPortion$ImpossibleTransitionTimeFrameException;", "", GrowthMobileProviderImpl.MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ImpossibleTransitionTimeFrameException extends Throwable {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ImpossibleTransitionTimeFrameException(@NotNull String message) {
            super(message, null);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    public TransitionPortion(@NotNull Presenter.Transition transition, float f14, float f15) throws ImpossibleTransitionTimeFrameException {
        Intrinsics.checkNotNullParameter(transition, "transition");
        this.transition = transition;
        this.startPercent = f14;
        this.endPercent = f15;
        if (f14 >= f15) {
            throw new ImpossibleTransitionTimeFrameException("PortionalTransition can not be instantiated with a startPercent that is equal to or greater than an endPercent");
        }
        if (f14 < 0.0f) {
            throw new ImpossibleTransitionTimeFrameException("PortionalTransition can not be instantiated with a startPercent less than 0.0");
        }
        if (f15 > 1.0f) {
            throw new ImpossibleTransitionTimeFrameException("PortionalTransition can not be instantiated with an endPercent greater than 1.0");
        }
    }

    public final float getEndPercent() {
        return this.endPercent;
    }

    public final float getStartPercent() {
        return this.startPercent;
    }

    @NotNull
    public final Presenter.Transition getTransition() {
        return this.transition;
    }

    public /* synthetic */ TransitionPortion(Presenter.Transition transition, float f14, float f15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(transition, (i14 & 2) != 0 ? 0.0f : f14, (i14 & 4) != 0 ? 1.0f : f15);
    }
}
