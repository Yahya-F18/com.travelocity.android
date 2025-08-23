package com.expedia.bookings.androidcommon.tab;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: HomeScreenBottomNavItem.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/tab/HomeScreenBottomNavItem;", "", "<init>", "(Ljava/lang/String;I)V", "HOME", "LOYALTY", "TRIPS", "INBOX", "PROFILE", "SEARCH", "NOTIFICATIONS", "DISCOVER", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class HomeScreenBottomNavItem {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ HomeScreenBottomNavItem[] $VALUES;
    public static final HomeScreenBottomNavItem HOME = new HomeScreenBottomNavItem("HOME", 0);
    public static final HomeScreenBottomNavItem LOYALTY = new HomeScreenBottomNavItem("LOYALTY", 1);
    public static final HomeScreenBottomNavItem TRIPS = new HomeScreenBottomNavItem("TRIPS", 2);
    public static final HomeScreenBottomNavItem INBOX = new HomeScreenBottomNavItem("INBOX", 3);
    public static final HomeScreenBottomNavItem PROFILE = new HomeScreenBottomNavItem("PROFILE", 4);
    public static final HomeScreenBottomNavItem SEARCH = new HomeScreenBottomNavItem("SEARCH", 5);
    public static final HomeScreenBottomNavItem NOTIFICATIONS = new HomeScreenBottomNavItem("NOTIFICATIONS", 6);
    public static final HomeScreenBottomNavItem DISCOVER = new HomeScreenBottomNavItem("DISCOVER", 7);

    private static final /* synthetic */ HomeScreenBottomNavItem[] $values() {
        return new HomeScreenBottomNavItem[]{HOME, LOYALTY, TRIPS, INBOX, PROFILE, SEARCH, NOTIFICATIONS, DISCOVER};
    }

    static {
        HomeScreenBottomNavItem[] homeScreenBottomNavItemArr$values = $values();
        $VALUES = homeScreenBottomNavItemArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(homeScreenBottomNavItemArr$values);
    }

    private HomeScreenBottomNavItem(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<HomeScreenBottomNavItem> getEntries() {
        return $ENTRIES;
    }

    public static HomeScreenBottomNavItem valueOf(String str) {
        return (HomeScreenBottomNavItem) Enum.valueOf(HomeScreenBottomNavItem.class, str);
    }

    public static HomeScreenBottomNavItem[] values() {
        return (HomeScreenBottomNavItem[]) $VALUES.clone();
    }
}
