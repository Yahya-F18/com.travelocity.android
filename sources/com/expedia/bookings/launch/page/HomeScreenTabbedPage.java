package com.expedia.bookings.launch.page;

import com.expedia.bookings.androidcommon.tab.HomeScreenBottomNavItem;
import com.expedia.bookings.launch.referral.ShortJourneyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeScreenTabbedPage.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/launch/page/HomeScreenTabbedPage;", "", "tab", "Lcom/expedia/bookings/androidcommon/tab/HomeScreenBottomNavItem;", ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE, "Lcom/expedia/bookings/launch/page/HomeScreenPage;", "<init>", "(Lcom/expedia/bookings/androidcommon/tab/HomeScreenBottomNavItem;Lcom/expedia/bookings/launch/page/HomeScreenPage;)V", "getTab", "()Lcom/expedia/bookings/androidcommon/tab/HomeScreenBottomNavItem;", "getPage", "()Lcom/expedia/bookings/launch/page/HomeScreenPage;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class HomeScreenTabbedPage {
    public static final int $stable = 0;

    @NotNull
    private final HomeScreenPage page;

    @NotNull
    private final HomeScreenBottomNavItem tab;

    public HomeScreenTabbedPage(@NotNull HomeScreenBottomNavItem tab, @NotNull HomeScreenPage page) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(page, "page");
        this.tab = tab;
        this.page = page;
    }

    public static /* synthetic */ HomeScreenTabbedPage copy$default(HomeScreenTabbedPage homeScreenTabbedPage, HomeScreenBottomNavItem homeScreenBottomNavItem, HomeScreenPage homeScreenPage, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            homeScreenBottomNavItem = homeScreenTabbedPage.tab;
        }
        if ((i14 & 2) != 0) {
            homeScreenPage = homeScreenTabbedPage.page;
        }
        return homeScreenTabbedPage.copy(homeScreenBottomNavItem, homeScreenPage);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final HomeScreenBottomNavItem getTab() {
        return this.tab;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final HomeScreenPage getPage() {
        return this.page;
    }

    @NotNull
    public final HomeScreenTabbedPage copy(@NotNull HomeScreenBottomNavItem tab, @NotNull HomeScreenPage page) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(page, "page");
        return new HomeScreenTabbedPage(tab, page);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomeScreenTabbedPage)) {
            return false;
        }
        HomeScreenTabbedPage homeScreenTabbedPage = (HomeScreenTabbedPage) other;
        return this.tab == homeScreenTabbedPage.tab && this.page == homeScreenTabbedPage.page;
    }

    @NotNull
    public final HomeScreenPage getPage() {
        return this.page;
    }

    @NotNull
    public final HomeScreenBottomNavItem getTab() {
        return this.tab;
    }

    public int hashCode() {
        return (this.tab.hashCode() * 31) + this.page.hashCode();
    }

    @NotNull
    public String toString() {
        return "HomeScreenTabbedPage(tab=" + this.tab + ", page=" + this.page + ")";
    }
}
