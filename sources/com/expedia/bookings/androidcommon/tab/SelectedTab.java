package com.expedia.bookings.androidcommon.tab;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SelectedTab.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/tab/SelectedTab;", "", "item", "Lcom/expedia/bookings/androidcommon/tab/HomeScreenBottomNavItem;", "timeSelected", "", "<init>", "(Lcom/expedia/bookings/androidcommon/tab/HomeScreenBottomNavItem;J)V", "getItem", "()Lcom/expedia/bookings/androidcommon/tab/HomeScreenBottomNavItem;", "getTimeSelected", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class SelectedTab {
    public static final int $stable = 0;

    @NotNull
    private final HomeScreenBottomNavItem item;
    private final long timeSelected;

    public SelectedTab(@NotNull HomeScreenBottomNavItem item, long j14) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.item = item;
        this.timeSelected = j14;
    }

    public static /* synthetic */ SelectedTab copy$default(SelectedTab selectedTab, HomeScreenBottomNavItem homeScreenBottomNavItem, long j14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            homeScreenBottomNavItem = selectedTab.item;
        }
        if ((i14 & 2) != 0) {
            j14 = selectedTab.timeSelected;
        }
        return selectedTab.copy(homeScreenBottomNavItem, j14);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final HomeScreenBottomNavItem getItem() {
        return this.item;
    }

    /* renamed from: component2, reason: from getter */
    public final long getTimeSelected() {
        return this.timeSelected;
    }

    @NotNull
    public final SelectedTab copy(@NotNull HomeScreenBottomNavItem item, long timeSelected) {
        Intrinsics.checkNotNullParameter(item, "item");
        return new SelectedTab(item, timeSelected);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectedTab)) {
            return false;
        }
        SelectedTab selectedTab = (SelectedTab) other;
        return this.item == selectedTab.item && this.timeSelected == selectedTab.timeSelected;
    }

    @NotNull
    public final HomeScreenBottomNavItem getItem() {
        return this.item;
    }

    public final long getTimeSelected() {
        return this.timeSelected;
    }

    public int hashCode() {
        return (this.item.hashCode() * 31) + Long.hashCode(this.timeSelected);
    }

    @NotNull
    public String toString() {
        return "SelectedTab(item=" + this.item + ", timeSelected=" + this.timeSelected + ")";
    }
}
