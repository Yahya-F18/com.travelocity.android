package com.expedia.bookings.log;

import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.tnl.TnlSDKInitializationStateHolder;
import com.expedia.bookings.tnl.TnlSDKInitializationStateHolderKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckIfShouldLogFragmentLifeCycleUseCase.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\b\u001a\u00020\tH\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/log/CheckIfShouldLogFragmentLifeCycleUseCase;", "", "tnlSDKInitializationStateHolder", "Lcom/expedia/bookings/tnl/TnlSDKInitializationStateHolder;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Lcom/expedia/bookings/tnl/TnlSDKInitializationStateHolder;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "invoke", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CheckIfShouldLogFragmentLifeCycleUseCase {
    public static final int $stable = 8;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final TnlSDKInitializationStateHolder tnlSDKInitializationStateHolder;

    public CheckIfShouldLogFragmentLifeCycleUseCase(@NotNull TnlSDKInitializationStateHolder tnlSDKInitializationStateHolder, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnlSDKInitializationStateHolder, "tnlSDKInitializationStateHolder");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.tnlSDKInitializationStateHolder = tnlSDKInitializationStateHolder;
        this.tnLEvaluator = tnLEvaluator;
    }

    public final boolean invoke() {
        return TnlSDKInitializationStateHolderKt.isReady(this.tnlSDKInitializationStateHolder.getState()) && this.tnLEvaluator.isVariant(TnLMVTValue.LOG_FRAGMENT_LIFECYCLE, false);
    }
}
