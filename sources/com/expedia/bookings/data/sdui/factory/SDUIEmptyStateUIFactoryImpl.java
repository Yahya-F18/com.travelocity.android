package com.expedia.bookings.data.sdui.factory;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.data.sdui.SDUIExtensionsKt;
import com.expedia.bookings.data.sdui.element.SDUIEmptyState;
import com.expedia.bookings.data.sdui.trips.SDUIRecentSearchRetryButtonFactory;
import ge.EgdsButton;
import ke.UiEmptyState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIEmptyStateUIFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/factory/SDUIEmptyStateUIFactoryImpl;", "Lcom/expedia/bookings/data/sdui/factory/SDUIEmptyStateUIFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUIRecentSearchRetryButtonFactory;", "retryButtonFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUIRecentSearchRetryButtonFactory;)V", "Lke/n3;", "state", "Lcom/expedia/bookings/data/sdui/element/SDUIEmptyState;", "createEmptyState", "(Lke/n3;)Lcom/expedia/bookings/data/sdui/element/SDUIEmptyState;", "Lcom/expedia/bookings/data/sdui/trips/SDUIRecentSearchRetryButtonFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUIEmptyStateUIFactoryImpl implements SDUIEmptyStateUIFactory {

    @NotNull
    private final SDUIRecentSearchRetryButtonFactory retryButtonFactory;

    public SDUIEmptyStateUIFactoryImpl(@NotNull SDUIRecentSearchRetryButtonFactory retryButtonFactory) {
        Intrinsics.checkNotNullParameter(retryButtonFactory, "retryButtonFactory");
        this.retryButtonFactory = retryButtonFactory;
    }

    @Override // com.expedia.bookings.data.sdui.factory.SDUIEmptyStateUIFactory
    @NotNull
    public SDUIEmptyState createEmptyState(@NotNull UiEmptyState state) {
        EgdsButton egdsButton;
        Icon icon;
        Intrinsics.checkNotNullParameter(state, "state");
        UiEmptyState.TertiaryButton tertiaryButton = state.getTertiaryButton();
        if (tertiaryButton == null || (egdsButton = tertiaryButton.getEgdsButton()) == null) {
            UiEmptyState.PrimaryButton primaryButton = state.getPrimaryButton();
            egdsButton = primaryButton != null ? primaryButton.getEgdsButton() : null;
        }
        String egdsElementId = state.getEgdsElementId();
        String heading = state.getHeading();
        String body = state.getBody();
        UiEmptyState.Icon icon2 = state.getIcon();
        return new SDUIEmptyState(egdsElementId, heading, body, (icon2 == null || (icon = icon2.getIcon()) == null) ? null : SDUIExtensionsKt.toSDUIIcon(icon), egdsButton != null ? this.retryButtonFactory.createRetryButton(egdsButton) : null);
    }
}
