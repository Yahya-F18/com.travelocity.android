package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s30.TripsActionContainerAction;
import s30.TripsOpenDialogAction;
import s30.TripsOpenMenuAction;

/* compiled from: SDUITripsActionContainerActionFactory.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionContainerActionFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionContainerActionFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsOpenDialogActionFactory;", "openDialogActionFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsOpenMenuActionFactory;", "openMenuActionFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsOpenDialogActionFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsOpenMenuActionFactory;)V", "Ls30/e2;", "action", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "analytics", "", "enabledForOfflineView", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "create", "(Ls30/e2;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Z)Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsOpenDialogActionFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsOpenMenuActionFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUITripsActionContainerActionFactoryImpl implements SDUITripsActionContainerActionFactory {

    @NotNull
    private final SDUITripsOpenDialogActionFactory openDialogActionFactory;

    @NotNull
    private final SDUITripsOpenMenuActionFactory openMenuActionFactory;

    public SDUITripsActionContainerActionFactoryImpl(@NotNull SDUITripsOpenDialogActionFactory openDialogActionFactory, @NotNull SDUITripsOpenMenuActionFactory openMenuActionFactory) {
        Intrinsics.checkNotNullParameter(openDialogActionFactory, "openDialogActionFactory");
        Intrinsics.checkNotNullParameter(openMenuActionFactory, "openMenuActionFactory");
        this.openDialogActionFactory = openDialogActionFactory;
        this.openMenuActionFactory = openMenuActionFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsActionContainerActionFactory
    public SDUITripsAction create(@NotNull TripsActionContainerAction action, @NotNull SDUIAnalytics analytics, boolean enabledForOfflineView) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        TripsOpenDialogAction tripsOpenDialogAction = action.getTripsOpenDialogAction();
        TripsOpenMenuAction tripsOpenMenuAction = action.getTripsOpenMenuAction();
        if (tripsOpenDialogAction != null) {
            return this.openDialogActionFactory.create(tripsOpenDialogAction, analytics, enabledForOfflineView);
        }
        if (tripsOpenMenuAction != null) {
            return this.openMenuActionFactory.create(tripsOpenMenuAction, analytics, enabledForOfflineView);
        }
        return null;
    }
}
