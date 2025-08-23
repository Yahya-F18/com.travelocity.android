package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.navigation.TripsActionFactory;
import com.expedia.bookings.data.sdui.trips.SDUITripsAction;
import com.expedia.bookings.sdui.EGClickListener;
import com.expedia.bookings.sdui.triplist.TripsActionHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGClickListenerFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/EGClickListenerFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/EGClickListenerFactory;", "actionHandler", "Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;", "tripsActionFactory", "Lcom/expedia/bookings/androidcommon/navigation/TripsActionFactory;", "<init>", "(Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;Lcom/expedia/bookings/androidcommon/navigation/TripsActionFactory;)V", "create", "Lcom/expedia/bookings/sdui/EGClickListener;", "action", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class EGClickListenerFactoryImpl implements EGClickListenerFactory {
    public static final int $stable = 8;

    @NotNull
    private final TripsActionHandler actionHandler;

    @NotNull
    private final TripsActionFactory tripsActionFactory;

    public EGClickListenerFactoryImpl(@NotNull TripsActionHandler actionHandler, @NotNull TripsActionFactory tripsActionFactory) {
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        Intrinsics.checkNotNullParameter(tripsActionFactory, "tripsActionFactory");
        this.actionHandler = actionHandler;
        this.tripsActionFactory = tripsActionFactory;
    }

    @Override // com.expedia.bookings.sdui.factory.EGClickListenerFactory
    @NotNull
    public EGClickListener create(SDUITripsAction action) {
        return action == null ? EGClickListener.NoAction.INSTANCE : new EGClickListener.ActionHandler(this.tripsActionFactory.create(action), action.getAnalytics(), Boolean.valueOf(action.getEnabledForOfflineView()), this.actionHandler);
    }
}
