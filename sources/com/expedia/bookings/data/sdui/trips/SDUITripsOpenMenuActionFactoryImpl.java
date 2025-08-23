package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIAnalyticsExtensionsKt;
import com.expedia.bookings.data.sdui.trips.SDUITripsAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s30.TripsMenu;
import s30.TripsOpenMenuAction;

/* compiled from: SDUITripsOpenMenuActionFactory.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsOpenMenuActionFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsOpenMenuActionFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItemFactory;", "menuItemFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItemFactory;)V", "Ls30/lh;", "tripsOpenMenuAction", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "analytics", "", "enabledForOfflineView", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "create", "(Ls30/lh;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Z)Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItemFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsOpenMenuActionFactoryImpl implements SDUITripsOpenMenuActionFactory {

    @NotNull
    private final SDUITripsMenuItemFactory menuItemFactory;

    public SDUITripsOpenMenuActionFactoryImpl(@NotNull SDUITripsMenuItemFactory menuItemFactory) {
        Intrinsics.checkNotNullParameter(menuItemFactory, "menuItemFactory");
        this.menuItemFactory = menuItemFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsOpenMenuActionFactory
    public SDUITripsAction create(@NotNull TripsOpenMenuAction tripsOpenMenuAction, @NotNull SDUIAnalytics analytics, boolean enabledForOfflineView) {
        TripsMenu tripsMenu;
        Intrinsics.checkNotNullParameter(tripsOpenMenuAction, "tripsOpenMenuAction");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        TripsOpenMenuAction.BottomMenu bottomMenu = tripsOpenMenuAction.getBottomMenu();
        if (bottomMenu == null || (tripsMenu = bottomMenu.getTripsMenu()) == null) {
            return null;
        }
        List<TripsMenu.Item> listM212386b = tripsMenu.m212386b();
        SDUITripsMenuItemFactory sDUITripsMenuItemFactory = this.menuItemFactory;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM212386b.iterator();
        while (it.hasNext()) {
            SDUITripsMenuItem sDUITripsMenuItemCreate = sDUITripsMenuItemFactory.create((TripsMenu.Item) it.next());
            if (sDUITripsMenuItemCreate != null) {
                arrayList.add(sDUITripsMenuItemCreate);
            }
        }
        return new SDUITripsAction.OpenMenuAction(analytics, enabledForOfflineView, new SDUITripsBottomMenu(arrayList, SDUIAnalyticsExtensionsKt.toSDUIAnalytics(tripsMenu.getImpressionTracking())));
    }
}
