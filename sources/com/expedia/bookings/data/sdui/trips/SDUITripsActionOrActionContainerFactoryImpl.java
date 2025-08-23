package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIAnalyticsExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s30.TripsActionOrActionContainerAction;

/* compiled from: SDUITripsActionOrActionContainerFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionOrActionContainerFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionOrActionContainerFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionFactory;", "actionFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionContainerActionFactory;", "actionContainerActionFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionContainerActionFactory;)V", "Ls30/k2;", "action", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "create", "(Ls30/k2;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionContainerActionFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUITripsActionOrActionContainerFactoryImpl implements SDUITripsActionOrActionContainerFactory {

    @NotNull
    private final SDUITripsActionContainerActionFactory actionContainerActionFactory;

    @NotNull
    private final SDUITripsActionFactory actionFactory;

    public SDUITripsActionOrActionContainerFactoryImpl(@NotNull SDUITripsActionFactory actionFactory, @NotNull SDUITripsActionContainerActionFactory actionContainerActionFactory) {
        Intrinsics.checkNotNullParameter(actionFactory, "actionFactory");
        Intrinsics.checkNotNullParameter(actionContainerActionFactory, "actionContainerActionFactory");
        this.actionFactory = actionFactory;
        this.actionContainerActionFactory = actionContainerActionFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsActionOrActionContainerFactory
    public SDUITripsAction create(@NotNull TripsActionOrActionContainerAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        SDUITripsAction sDUITripsActionCreate = this.actionContainerActionFactory.create(action.getTripsActionContainerAction(), SDUIAnalyticsExtensionsKt.toSDUIAnalytics$default(action.getTripsActionFields().getAnalytics().getUisPrimeClientSideAnalytics(), null, 1, null), action.getTripsActionFields().getEnabledForOfflineView());
        return sDUITripsActionCreate == null ? this.actionFactory.create(action.getTripsAction()) : sDUITripsActionCreate;
    }
}
