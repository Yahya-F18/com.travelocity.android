package com.expedia.bookings.data.sdui.trips;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIAnalyticsExtensionsKt;
import com.expedia.bookings.data.sdui.SDUIExtensionsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p775yg.TripsActionListItem;

/* compiled from: SDUITripsActionListItemFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionListItemFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionListItemFactory;", "<init>", "()V", "Lyg/e;", "item", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionListItem;", "createActionListItem", "(Lyg/e;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionListItem;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUITripsActionListItemFactoryImpl implements SDUITripsActionListItemFactory {
    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsActionListItemFactory
    @NotNull
    public SDUITripsActionListItem createActionListItem(@NotNull TripsActionListItem item) {
        Icon icon;
        Intrinsics.checkNotNullParameter(item, "item");
        SDUIAnalytics sDUIAnalytics = SDUIAnalyticsExtensionsKt.toSDUIAnalytics(item.getAction().getAnalytics().getClientSideAnalytics());
        boolean enabledForOfflineView = item.getAction().getEnabledForOfflineView();
        String primary = item.getPrimary();
        List<String> listM268198d = item.m268198d();
        if (listM268198d == null) {
            listM268198d = C41063f.m123527n();
        }
        TripsActionListItem.Icon icon2 = item.getIcon();
        return new SDUITripsActionListItem(primary, listM268198d, (icon2 == null || (icon = icon2.getIcon()) == null) ? null : SDUIExtensionsKt.toSDUIIcon(icon), SDUITripsActionExtensionsKt.toSDUITripsAction(item.getAction().getTripsNavigateToViewAction(), sDUIAnalytics, enabledForOfflineView));
    }
}
