package com.expedia.bookings.data.sdui;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.data.sdui.trips.SDUITripsAction;
import com.expedia.bookings.data.sdui.trips.SDUITripsActionOrActionContainerFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s30.TripsActionOrActionContainerAction;
import s30.TripsFloatingActionButton;
import s30.TripsView;

/* compiled from: SDUIFloatingActionButtonFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIFloatingActionButtonFactoryImpl;", "Lcom/expedia/bookings/data/sdui/SDUIFloatingActionButtonFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionOrActionContainerFactory;", "actionFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionOrActionContainerFactory;)V", "Ls30/ip$h;", "fab", "Lcom/expedia/bookings/data/sdui/SDUIFloatingActionButton;", "create", "(Ls30/ip$h;)Lcom/expedia/bookings/data/sdui/SDUIFloatingActionButton;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionOrActionContainerFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUIFloatingActionButtonFactoryImpl implements SDUIFloatingActionButtonFactory {

    @NotNull
    private final SDUITripsActionOrActionContainerFactory actionFactory;

    public SDUIFloatingActionButtonFactoryImpl(@NotNull SDUITripsActionOrActionContainerFactory actionFactory) {
        Intrinsics.checkNotNullParameter(actionFactory, "actionFactory");
        this.actionFactory = actionFactory;
    }

    @Override // com.expedia.bookings.data.sdui.SDUIFloatingActionButtonFactory
    public SDUIFloatingActionButton create(@NotNull TripsView.TripFloatingActionButton fab) {
        TripsActionOrActionContainerAction tripsActionOrActionContainerAction;
        SDUITripsAction sDUITripsActionCreate;
        Icon icon;
        Intrinsics.checkNotNullParameter(fab, "fab");
        TripsFloatingActionButton.Action action = fab.getTripsFloatingActionButton().getAction();
        SDUIIcon sDUIIcon = null;
        if (action == null || (tripsActionOrActionContainerAction = action.getTripsActionOrActionContainerAction()) == null || (sDUITripsActionCreate = this.actionFactory.create(tripsActionOrActionContainerAction)) == null) {
            return null;
        }
        TripsFloatingActionButton.Icon icon2 = fab.getTripsFloatingActionButton().getIcon();
        if (icon2 != null && (icon = icon2.getIcon()) != null) {
            sDUIIcon = SDUIExtensionsKt.toSDUIIcon(icon);
        }
        String primary = fab.getTripsFloatingActionButton().getPrimary();
        if (primary == null) {
            primary = "";
        }
        return new SDUIFloatingActionButton(sDUIIcon, sDUITripsActionCreate, primary, fab.getTripsFloatingActionButton().getFloatingButtonType());
    }
}
