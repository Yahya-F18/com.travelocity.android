package com.expedia.insurtech.presentation.composables.viewModel;

import androidx.view.AbstractC4086d1;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.insurtech.performance.postPurchase.PostPurchaseKeyComponentsKt;
import com.expedia.performance.tracker.model.ScreenId;
import io.ably.lib.util.AgentHeaderCreator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;
import tj0.InterfaceC72640c0;
import tj0.ViewInit;
import tj0.ViewUsable;

/* compiled from: InsurtechPostPurchaseActivityViewModel.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/insurtech/presentation/composables/viewModel/InsurtechPostPurchaseActivityViewModel;", "Landroidx/lifecycle/d1;", "Ltj0/c0;", "rumTrackerProvider", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endPointProvider", "<init>", "(Ltj0/c0;Lcom/expedia/bookings/server/EndpointProviderInterface;)V", "", "startInsurtechPostPurchasePerformanceTracker", "()V", "stopInsurtechPostPurchasePerformanceTracker$insurtech_release", "stopInsurtechPostPurchasePerformanceTracker", "", "tripId", "lob", "paymentModuleUrl$insurtech_release", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "paymentModuleUrl", "tripDetailsUrl$insurtech_release", "(Ljava/lang/String;)Ljava/lang/String;", "tripDetailsUrl", "Ltj0/c0;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "baseUrl", "Ljava/lang/String;", "insurtech_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class InsurtechPostPurchaseActivityViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final String baseUrl;

    @NotNull
    private final EndpointProviderInterface endPointProvider;

    @NotNull
    private final InterfaceC72640c0 rumTrackerProvider;

    public InsurtechPostPurchaseActivityViewModel(@NotNull InterfaceC72640c0 rumTrackerProvider, @NotNull EndpointProviderInterface endPointProvider) {
        Intrinsics.checkNotNullParameter(rumTrackerProvider, "rumTrackerProvider");
        Intrinsics.checkNotNullParameter(endPointProvider, "endPointProvider");
        this.rumTrackerProvider = rumTrackerProvider;
        this.endPointProvider = endPointProvider;
        this.baseUrl = endPointProvider.getE3EndpointUrl();
        startInsurtechPostPurchasePerformanceTracker();
    }

    private final void startInsurtechPostPurchasePerformanceTracker() {
        InterfaceC72640c0 interfaceC72640c0 = this.rumTrackerProvider;
        ScreenId screenId = ScreenId.INSURTECH_POST_PURCHASE_CHECKOUT;
        interfaceC72640c0.trackEvent(new ViewInit(screenId.getId(), screenId.getId(), PostPurchaseKeyComponentsKt.getInsurtechPostPurchaseComponentIds(), null, 8, null));
    }

    @NotNull
    public final String paymentModuleUrl$insurtech_release(@NotNull String tripId, @NotNull String lob) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(lob, "lob");
        C41405k.m130421z(this.baseUrl, AgentHeaderCreator.AGENT_DIVIDER, false, 2, null);
        return this.baseUrl + "v2/insurance/universal-post-purchase/payment-module?tripId=" + tripId + "&lob=" + lob;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void stopInsurtechPostPurchasePerformanceTracker$insurtech_release() {
        this.rumTrackerProvider.trackEvent(new ViewUsable(ScreenId.INSURTECH_POST_PURCHASE_CHECKOUT.getId(), null, 2, 0 == true ? 1 : 0));
    }

    @NotNull
    public final String tripDetailsUrl$insurtech_release(@NotNull String tripId) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        C41405k.m130421z(this.baseUrl, AgentHeaderCreator.AGENT_DIVIDER, false, 2, null);
        return this.baseUrl + "trips/" + tripId;
    }
}
