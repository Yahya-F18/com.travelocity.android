package com.expedia.bookings.androidcommon.tab;

import aw3.InterfaceC5605i0;
import aw3.InterfaceC5625s0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TabLayoutEventProducer.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\tR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\t¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/tab/TabLayoutEventProducer;", "", "Law3/s0;", "Lcom/expedia/bookings/androidcommon/tab/SelectedTab;", "getSelectedTab", "()Law3/s0;", "selectedTab", "Law3/i0;", "getOnTabSelected", "()Law3/i0;", "onTabSelected", "Lcom/expedia/bookings/androidcommon/tab/HomeScreenBottomNavItem;", "getOnTabUnselected", "onTabUnselected", "getOnTabReselected", "onTabReselected", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface TabLayoutEventProducer {
    @NotNull
    InterfaceC5605i0<HomeScreenBottomNavItem> getOnTabReselected();

    @NotNull
    InterfaceC5605i0<SelectedTab> getOnTabSelected();

    @NotNull
    InterfaceC5605i0<HomeScreenBottomNavItem> getOnTabUnselected();

    @NotNull
    InterfaceC5625s0<SelectedTab> getSelectedTab();
}
