package com.expedia.bookings.data.sdui.trips;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIAnalyticsExtensionsKt;
import com.expedia.bookings.data.sdui.SDUIExtensionsKt;
import com.expedia.bookings.data.sdui.trips.SDUITripsAction;
import ke.UisPrimeClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s30.TripsActionFields;
import s30.TripsCloseDialogAction;
import s30.TripsCloseDialogButton;

/* compiled from: SDUITripsCloseDialogButtonFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsCloseDialogButtonFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsCloseDialogButtonFactory;", "<init>", "()V", "Ls30/s4;", "closeDialogButton", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsCloseDialogButton;", "create", "(Ls30/s4;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsCloseDialogButton;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUITripsCloseDialogButtonFactoryImpl implements SDUITripsCloseDialogButtonFactory {
    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsCloseDialogButtonFactory
    @NotNull
    public SDUITripsCloseDialogButton create(@NotNull TripsCloseDialogButton closeDialogButton) {
        Icon icon;
        TripsCloseDialogAction tripsCloseDialogAction;
        TripsActionFields tripsActionFields;
        TripsCloseDialogAction tripsCloseDialogAction2;
        TripsActionFields tripsActionFields2;
        TripsActionFields.Analytics analytics;
        UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics;
        Intrinsics.checkNotNullParameter(closeDialogButton, "closeDialogButton");
        TripsCloseDialogButton.Action action = closeDialogButton.getAction();
        SDUIAnalytics sDUIAnalytics$default = (action == null || (tripsCloseDialogAction2 = action.getTripsCloseDialogAction()) == null || (tripsActionFields2 = tripsCloseDialogAction2.getTripsActionFields()) == null || (analytics = tripsActionFields2.getAnalytics()) == null || (uisPrimeClientSideAnalytics = analytics.getUisPrimeClientSideAnalytics()) == null) ? null : SDUIAnalyticsExtensionsKt.toSDUIAnalytics$default(uisPrimeClientSideAnalytics, null, 1, null);
        TripsCloseDialogButton.Action action2 = closeDialogButton.getAction();
        boolean enabledForOfflineView = (action2 == null || (tripsCloseDialogAction = action2.getTripsCloseDialogAction()) == null || (tripsActionFields = tripsCloseDialogAction.getTripsActionFields()) == null) ? false : tripsActionFields.getEnabledForOfflineView();
        String primary = closeDialogButton.getPrimary();
        TripsCloseDialogButton.Icon icon2 = closeDialogButton.getIcon();
        return new SDUITripsCloseDialogButton(primary, (icon2 == null || (icon = icon2.getIcon()) == null) ? null : SDUIExtensionsKt.toSDUIIcon(icon), sDUIAnalytics$default != null ? new SDUITripsAction.CloseDialogAction(sDUIAnalytics$default, enabledForOfflineView) : null);
    }
}
