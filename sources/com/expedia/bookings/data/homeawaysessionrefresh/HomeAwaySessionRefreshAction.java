package com.expedia.bookings.data.homeawaysessionrefresh;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: HomeAwaySessionRefreshAction.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/data/homeawaysessionrefresh/HomeAwaySessionRefreshAction;", "", "<init>", "(Ljava/lang/String;I)V", "PROCEED", "LOGOUT", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class HomeAwaySessionRefreshAction {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ HomeAwaySessionRefreshAction[] $VALUES;
    public static final HomeAwaySessionRefreshAction PROCEED = new HomeAwaySessionRefreshAction("PROCEED", 0);
    public static final HomeAwaySessionRefreshAction LOGOUT = new HomeAwaySessionRefreshAction("LOGOUT", 1);

    private static final /* synthetic */ HomeAwaySessionRefreshAction[] $values() {
        return new HomeAwaySessionRefreshAction[]{PROCEED, LOGOUT};
    }

    static {
        HomeAwaySessionRefreshAction[] homeAwaySessionRefreshActionArr$values = $values();
        $VALUES = homeAwaySessionRefreshActionArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(homeAwaySessionRefreshActionArr$values);
    }

    private HomeAwaySessionRefreshAction(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<HomeAwaySessionRefreshAction> getEntries() {
        return $ENTRIES;
    }

    public static HomeAwaySessionRefreshAction valueOf(String str) {
        return (HomeAwaySessionRefreshAction) Enum.valueOf(HomeAwaySessionRefreshAction.class, str);
    }

    public static HomeAwaySessionRefreshAction[] values() {
        return (HomeAwaySessionRefreshAction[]) $VALUES.clone();
    }
}
