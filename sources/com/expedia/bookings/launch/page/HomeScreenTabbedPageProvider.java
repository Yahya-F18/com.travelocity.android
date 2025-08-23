package com.expedia.bookings.launch.page;

import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.tab.HomeScreenBottomNavItem;
import com.expedia.bookings.launch.referral.ShortJourneyConstants;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeScreenTabbedPageProvider.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nR \u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/launch/page/HomeScreenTabbedPageProvider;", "", "Lcom/expedia/bookings/androidcommon/tab/HomeScreenBottomNavItem;", "bottomNavItem", "Lcom/expedia/bookings/launch/page/HomeScreenPage;", ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE, "", "updatePage", "(Lcom/expedia/bookings/androidcommon/tab/HomeScreenBottomNavItem;Lcom/expedia/bookings/launch/page/HomeScreenPage;)V", "syncPages", "()V", "Law3/s0;", "", "Lcom/expedia/bookings/launch/page/HomeScreenTabbedPage;", "getTabbedPages", "()Law3/s0;", "tabbedPages", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface HomeScreenTabbedPageProvider {
    @NotNull
    InterfaceC5625s0<List<HomeScreenTabbedPage>> getTabbedPages();

    void syncPages();

    void updatePage(@NotNull HomeScreenBottomNavItem bottomNavItem, @NotNull HomeScreenPage page);
}
