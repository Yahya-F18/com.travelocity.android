package com.expedia.search.recentsearches;

import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.trips.SDUITripsActionList;
import com.expedia.bookings.data.sdui.trips.SDUITripsActionListItem;
import com.expedia.search.p141vo.RecentSearchSubsection;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecentSearchSubsectionFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/search/recentsearches/RecentSearchSubsectionFactoryImpl;", "Lcom/expedia/search/recentsearches/RecentSearchSubsectionFactory;", "recentSearchItemFactory", "Lcom/expedia/search/recentsearches/RecentSearchItemFactory;", "<init>", "(Lcom/expedia/search/recentsearches/RecentSearchItemFactory;)V", "createSubsection", "Lcom/expedia/search/vo/RecentSearchSubsection;", "actionList", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionList;", "id", "", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class RecentSearchSubsectionFactoryImpl implements RecentSearchSubsectionFactory {
    public static final int $stable = 8;

    @NotNull
    private final RecentSearchItemFactory recentSearchItemFactory;

    public RecentSearchSubsectionFactoryImpl(@NotNull RecentSearchItemFactory recentSearchItemFactory) {
        Intrinsics.checkNotNullParameter(recentSearchItemFactory, "recentSearchItemFactory");
        this.recentSearchItemFactory = recentSearchItemFactory;
    }

    @Override // com.expedia.search.recentsearches.RecentSearchSubsectionFactory
    @NotNull
    public RecentSearchSubsection createSubsection(@NotNull SDUITripsActionList actionList, @NotNull String id4) {
        Intrinsics.checkNotNullParameter(actionList, "actionList");
        Intrinsics.checkNotNullParameter(id4, "id");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String heading = actionList.getHeading();
        List<SDUITripsActionListItem> items = actionList.getItems();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(items, 10));
        for (SDUITripsActionListItem sDUITripsActionListItem : items) {
            String primary = sDUITripsActionListItem.getPrimary();
            SDUIIcon icon = sDUITripsActionListItem.getIcon();
            String str = id4 + "_" + primary + "_" + (icon != null ? icon.getId() : null);
            linkedHashMap.put(str, Integer.valueOf(((Number) linkedHashMap.getOrDefault(str, 0)).intValue() + 1));
            arrayList.add(this.recentSearchItemFactory.createSearchItem(sDUITripsActionListItem, str + "_" + C41077t.m123591k(linkedHashMap, str)));
        }
        return new RecentSearchSubsection(id4, heading, arrayList, actionList.getAccessibility());
    }
}
