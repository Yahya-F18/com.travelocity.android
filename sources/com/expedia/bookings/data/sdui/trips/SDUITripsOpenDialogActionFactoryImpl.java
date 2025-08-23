package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.trips.SDUITripsAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s30.TripsModalDialog;
import s30.TripsOpenDialogAction;

/* compiled from: SDUITripsOpenDialogActionFactory.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsOpenDialogActionFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsOpenDialogActionFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsModalDialogFactory;", "modalDialogFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsModalDialogFactory;)V", "Ls30/pg;", "action", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "analytics", "", "enabledForOfflineView", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "create", "(Ls30/pg;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Z)Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsModalDialogFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsOpenDialogActionFactoryImpl implements SDUITripsOpenDialogActionFactory {

    @NotNull
    private final SDUITripsModalDialogFactory modalDialogFactory;

    public SDUITripsOpenDialogActionFactoryImpl(@NotNull SDUITripsModalDialogFactory modalDialogFactory) {
        Intrinsics.checkNotNullParameter(modalDialogFactory, "modalDialogFactory");
        this.modalDialogFactory = modalDialogFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsOpenDialogActionFactory
    public SDUITripsAction create(@NotNull TripsOpenDialogAction action, @NotNull SDUIAnalytics analytics, boolean enabledForOfflineView) {
        TripsModalDialog tripsModalDialog;
        SDUITripsModalDialog sDUITripsModalDialogCreate;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        TripsOpenDialogAction.ModalDialog modalDialog = action.getModalDialog();
        if (modalDialog == null || (tripsModalDialog = modalDialog.getTripsModalDialog()) == null || (sDUITripsModalDialogCreate = this.modalDialogFactory.create(tripsModalDialog)) == null) {
            return null;
        }
        return new SDUITripsAction.OpenDialogAction(sDUITripsModalDialogCreate, analytics, enabledForOfflineView);
    }
}
