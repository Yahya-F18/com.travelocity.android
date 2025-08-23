package com.expedia.insurtech.presentation.composables.viewModel;

import androidx.view.AbstractC4086d1;
import com.expedia.insurtech.performance.confirmation.InsurtechConfirmationKeyComponentKt;
import com.expedia.performance.tracker.model.ScreenId;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tj0.InterfaceC72640c0;
import tj0.ViewInit;
import tj0.ViewUsable;

/* compiled from: InsurtechConfirmationViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/insurtech/presentation/composables/viewModel/InsurtechConfirmationViewModel;", "Landroidx/lifecycle/d1;", "Ltj0/c0;", "rumTrackerProvider", "<init>", "(Ltj0/c0;)V", "", "startInsurtechConfirmationPerformanceTracker", "()V", "stopInsurtechConfirmationPerformanceTracker$insurtech_release", "stopInsurtechConfirmationPerformanceTracker", "Ltj0/c0;", "insurtech_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class InsurtechConfirmationViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC72640c0 rumTrackerProvider;

    public InsurtechConfirmationViewModel(@NotNull InterfaceC72640c0 rumTrackerProvider) {
        Intrinsics.checkNotNullParameter(rumTrackerProvider, "rumTrackerProvider");
        this.rumTrackerProvider = rumTrackerProvider;
        startInsurtechConfirmationPerformanceTracker();
    }

    private final void startInsurtechConfirmationPerformanceTracker() {
        InterfaceC72640c0 interfaceC72640c0 = this.rumTrackerProvider;
        ScreenId screenId = ScreenId.INSURTECH_CONFIRMATION_SCREEN;
        interfaceC72640c0.trackEvent(new ViewInit(screenId.getId(), screenId.getId(), InsurtechConfirmationKeyComponentKt.getInsurtechConfirmationComponentIds(), null, 8, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void stopInsurtechConfirmationPerformanceTracker$insurtech_release() {
        this.rumTrackerProvider.trackEvent(new ViewUsable(ScreenId.INSURTECH_CONFIRMATION_SCREEN.getId(), null, 2, 0 == true ? 1 : 0));
    }
}
