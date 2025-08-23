package com.expedia.bookings.data.sdui.trips;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.data.sdui.SDUIExtensionsKt;
import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.trips.SDUITripsAction;
import com.expedia.bookings.data.sdui.trips.SDUITripsMenuItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s30.TripsMenu;
import s30.TripsMenuItem;
import s30.TripsMenuItemToggle;
import s30.TripsMenuListItem;
import s30.TripsPriceAlertAction;
import s30.TripsSignal;
import s30.TripsToggleMenuListItem;

/* compiled from: SDUITripsMenuItemFactory.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItemFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItemFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuListItemActionFactory;", "menuListItemActionFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsToggleActionFactory;", "toggleActionFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignalFactory;", "signalFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuListItemActionFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsToggleActionFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignalFactory;)V", "Ls30/we;", "tripsMenuItem", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuListItem;", "createTripsMenuListItem", "(Ls30/we;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuListItem;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuItemToggle;", "createTripsMenuItemToggle", "(Ls30/we;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuItemToggle;", "Ls30/se$b;", "menuItem", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem;", "create", "(Ls30/se$b;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuListItemActionFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsToggleActionFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignalFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsMenuItemFactoryImpl implements SDUITripsMenuItemFactory {

    @NotNull
    private final SDUITripsMenuListItemActionFactory menuListItemActionFactory;

    @NotNull
    private final SDUITripsSignalFactory signalFactory;

    @NotNull
    private final SDUITripsToggleActionFactory toggleActionFactory;

    public SDUITripsMenuItemFactoryImpl(@NotNull SDUITripsMenuListItemActionFactory menuListItemActionFactory, @NotNull SDUITripsToggleActionFactory toggleActionFactory, @NotNull SDUITripsSignalFactory signalFactory) {
        Intrinsics.checkNotNullParameter(menuListItemActionFactory, "menuListItemActionFactory");
        Intrinsics.checkNotNullParameter(toggleActionFactory, "toggleActionFactory");
        Intrinsics.checkNotNullParameter(signalFactory, "signalFactory");
        this.menuListItemActionFactory = menuListItemActionFactory;
        this.toggleActionFactory = toggleActionFactory;
        this.signalFactory = signalFactory;
    }

    private final SDUITripsMenuItem.TripsMenuItemToggle createTripsMenuItemToggle(TripsMenuItem tripsMenuItem) {
        SDUITripsMenuItem.TripsMenuListItem tripsMenuListItem;
        SDUITripsMenuItem.TripsMenuListItem tripsMenuListItem2;
        TripsSignal tripsSignal;
        TripsToggleMenuListItem.Action action;
        TripsPriceAlertAction tripsPriceAlertAction;
        SDUITripsAction.PriceAlertAction priceAlertActionCreate;
        Icon icon;
        TripsToggleMenuListItem.Action action2;
        TripsPriceAlertAction tripsPriceAlertAction2;
        SDUITripsAction.PriceAlertAction priceAlertActionCreate2;
        Icon icon2;
        TripsMenuItemToggle tripsMenuItemToggle = tripsMenuItem.getTripsMenuItemToggle();
        SDUITripsSignal sDUITripsSignalCreate = null;
        if (tripsMenuItemToggle == null) {
            return null;
        }
        TripsMenuItemToggle.EnabledMenuItem enabledMenuItem = tripsMenuItemToggle.getEnabledMenuItem();
        TripsToggleMenuListItem tripsToggleMenuListItem = enabledMenuItem != null ? enabledMenuItem.getTripsToggleMenuListItem() : null;
        TripsMenuItemToggle.DisabledMenuItem disabledMenuItem = tripsMenuItemToggle.getDisabledMenuItem();
        TripsToggleMenuListItem tripsToggleMenuListItem2 = disabledMenuItem != null ? disabledMenuItem.getTripsToggleMenuListItem() : null;
        SDUITripsToggleStatus sDUITripsToggleStatus = SDUITripsToggleStatusKt.toSDUITripsToggleStatus(tripsMenuItemToggle.getInitialStatus());
        if (tripsToggleMenuListItem == null || (action2 = tripsToggleMenuListItem.getAction()) == null || (tripsPriceAlertAction2 = action2.getTripsPriceAlertAction()) == null || (priceAlertActionCreate2 = this.toggleActionFactory.create(tripsPriceAlertAction2)) == null) {
            tripsMenuListItem = null;
        } else {
            String primary = tripsToggleMenuListItem.getPrimary();
            TripsToggleMenuListItem.Icon icon3 = tripsToggleMenuListItem.getIcon();
            tripsMenuListItem = new SDUITripsMenuItem.TripsMenuListItem(primary, priceAlertActionCreate2, (icon3 == null || (icon2 = icon3.getIcon()) == null) ? null : SDUIExtensionsKt.toSDUIIcon(icon2), tripsToggleMenuListItem.getAccessibility().getLabel());
        }
        if (tripsToggleMenuListItem2 == null || (action = tripsToggleMenuListItem2.getAction()) == null || (tripsPriceAlertAction = action.getTripsPriceAlertAction()) == null || (priceAlertActionCreate = this.toggleActionFactory.create(tripsPriceAlertAction)) == null) {
            tripsMenuListItem2 = null;
        } else {
            String primary2 = tripsToggleMenuListItem2.getPrimary();
            TripsToggleMenuListItem.Icon icon4 = tripsToggleMenuListItem2.getIcon();
            tripsMenuListItem2 = new SDUITripsMenuItem.TripsMenuListItem(primary2, priceAlertActionCreate, (icon4 == null || (icon = icon4.getIcon()) == null) ? null : SDUIExtensionsKt.toSDUIIcon(icon), tripsToggleMenuListItem2.getAccessibility().getLabel());
        }
        TripsMenuItemToggle.Signal signal = tripsMenuItemToggle.getSignal();
        if (signal != null && (tripsSignal = signal.getTripsSignal()) != null) {
            sDUITripsSignalCreate = this.signalFactory.create(tripsSignal);
        }
        return new SDUITripsMenuItem.TripsMenuItemToggle(sDUITripsToggleStatus, tripsMenuListItem, tripsMenuListItem2, sDUITripsSignalCreate);
    }

    private final SDUITripsMenuItem.TripsMenuListItem createTripsMenuListItem(TripsMenuItem tripsMenuItem) {
        SDUITripsAction sDUITripsActionCreate;
        Icon icon;
        TripsMenuListItem tripsMenuListItem = tripsMenuItem.getTripsMenuListItem();
        SDUIIcon sDUIIcon = null;
        if (tripsMenuListItem == null || (sDUITripsActionCreate = this.menuListItemActionFactory.create(tripsMenuListItem.getAction().getTripsMenuListItemAction())) == null) {
            return null;
        }
        String primary = tripsMenuItem.getPrimary();
        TripsMenuListItem.Icon icon2 = tripsMenuListItem.getIcon();
        if (icon2 != null && (icon = icon2.getIcon()) != null) {
            sDUIIcon = SDUIExtensionsKt.toSDUIIcon(icon);
        }
        return new SDUITripsMenuItem.TripsMenuListItem(primary, sDUITripsActionCreate, sDUIIcon, tripsMenuListItem.getAccessibility().getLabel());
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsMenuItemFactory
    public SDUITripsMenuItem create(@NotNull TripsMenu.Item menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        TripsMenuItem tripsMenuItem = menuItem.getTripsMenuItem();
        String str = tripsMenuItem.get__typename();
        switch (str.hashCode()) {
            case -652379330:
                if (str.equals("TripsMenuListItem")) {
                    return createTripsMenuListItem(tripsMenuItem);
                }
                return null;
            case 1260922765:
                if (str.equals("TripsMenuListTitle")) {
                    return new SDUITripsMenuItem.TripsMenuListTitle(tripsMenuItem.getPrimary());
                }
                return null;
            case 2010752779:
                if (str.equals("TripsMenuTitle")) {
                    return new SDUITripsMenuItem.TripsMenuTitle(tripsMenuItem.getPrimary());
                }
                return null;
            case 2074327924:
                if (str.equals("TripsMenuItemToggle")) {
                    return createTripsMenuItemToggle(tripsMenuItem);
                }
                return null;
            default:
                return null;
        }
    }
}
