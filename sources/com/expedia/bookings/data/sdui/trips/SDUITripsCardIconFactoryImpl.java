package com.expedia.bookings.data.sdui.trips;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.data.sdui.SDUIExtensionsKt;
import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.trips.SDUITripsAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s30.TripsActionOrActionContainerAction;
import s30.TripsCardIcon;
import s30.TripsIconToggleTripsIcon;
import s30.TripsImageSlimCard;
import s30.TripsPriceAlertAction;

/* compiled from: SDUITripsCardIconFactory.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000b\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsCardIconFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsCardIconFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionOrActionContainerFactory;", "actionFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsToggleActionFactory;", "toggleActionFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionOrActionContainerFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsToggleActionFactory;)V", "Ls30/pc$c;", "cardIcon", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsCardIcon;", "create", "(Ls30/pc$c;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsCardIcon;", "Ls30/hc;", "(Ls30/hc;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsCardIcon;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionOrActionContainerFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsToggleActionFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsCardIconFactoryImpl implements SDUITripsCardIconFactory {

    @NotNull
    private final SDUITripsActionOrActionContainerFactory actionFactory;

    @NotNull
    private final SDUITripsToggleActionFactory toggleActionFactory;

    public SDUITripsCardIconFactoryImpl(@NotNull SDUITripsActionOrActionContainerFactory actionFactory, @NotNull SDUITripsToggleActionFactory toggleActionFactory) {
        Intrinsics.checkNotNullParameter(actionFactory, "actionFactory");
        Intrinsics.checkNotNullParameter(toggleActionFactory, "toggleActionFactory");
        this.actionFactory = actionFactory;
        this.toggleActionFactory = toggleActionFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsCardIconFactory
    @NotNull
    public SDUITripsCardIcon create(@NotNull TripsImageSlimCard.CardIcon cardIcon) {
        Icon icon;
        TripsActionOrActionContainerAction tripsActionOrActionContainerAction;
        Intrinsics.checkNotNullParameter(cardIcon, "cardIcon");
        TripsCardIcon.Action action = cardIcon.getTripsCardIcon().getAction();
        SDUIIcon sDUIIcon = null;
        SDUITripsAction sDUITripsActionCreate = (action == null || (tripsActionOrActionContainerAction = action.getTripsActionOrActionContainerAction()) == null) ? null : this.actionFactory.create(tripsActionOrActionContainerAction);
        TripsCardIcon.Icon icon2 = cardIcon.getTripsCardIcon().getIcon();
        if (icon2 != null && (icon = icon2.getIcon()) != null) {
            sDUIIcon = SDUIExtensionsKt.toSDUIIcon(icon);
        }
        return new SDUITripsCardIcon(sDUITripsActionCreate, sDUIIcon, cardIcon.getTripsCardIcon().getLabel());
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsCardIconFactory
    @NotNull
    public SDUITripsCardIcon create(@NotNull TripsIconToggleTripsIcon cardIcon) {
        Icon icon;
        TripsPriceAlertAction tripsPriceAlertAction;
        Intrinsics.checkNotNullParameter(cardIcon, "cardIcon");
        TripsIconToggleTripsIcon.Action action = cardIcon.getAction();
        SDUIIcon sDUIIcon = null;
        SDUITripsAction.PriceAlertAction priceAlertActionCreate = (action == null || (tripsPriceAlertAction = action.getTripsPriceAlertAction()) == null) ? null : this.toggleActionFactory.create(tripsPriceAlertAction);
        TripsIconToggleTripsIcon.Icon icon2 = cardIcon.getIcon();
        if (icon2 != null && (icon = icon2.getIcon()) != null) {
            sDUIIcon = SDUIExtensionsKt.toSDUIIcon(icon);
        }
        return new SDUITripsCardIcon(priceAlertActionCreate, sDUIIcon, cardIcon.getLabel());
    }
}
