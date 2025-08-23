package com.expedia.bookings.launch;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageEvent.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/launch/PageEvent;", "", "<init>", "(Ljava/lang/String;I)V", "LAUNCHSCREEN_SIGN_IN_CARD", "LAUNCHSCREEN_LOB_BUTTONS", "LAUNCHSCREEN_ACTIVE_ITINERARY", "LAUNCHSCREEN_AIR_ATTACH", "LAUNCHSCREEN_GLOBAL_NAV", "LAUNCHSCREEN_JOIN_REWARDS", "LAUNCHSCREEN_MERCHANDISING", "LAUNCHSCREEN_COUPON_CARD", "LAUNCHSCREEN_UPCOMING_TRIP_CARD", "LAUNCHSCREEN_POSSIBLE_TRIP_CARD", "LAUNCHSCREEN_HERO_POTENTIAL_TRIPS", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PageEvent {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PageEvent[] $VALUES;
    public static final PageEvent LAUNCHSCREEN_SIGN_IN_CARD = new PageEvent("LAUNCHSCREEN_SIGN_IN_CARD", 0);
    public static final PageEvent LAUNCHSCREEN_LOB_BUTTONS = new PageEvent("LAUNCHSCREEN_LOB_BUTTONS", 1);
    public static final PageEvent LAUNCHSCREEN_ACTIVE_ITINERARY = new PageEvent("LAUNCHSCREEN_ACTIVE_ITINERARY", 2);
    public static final PageEvent LAUNCHSCREEN_AIR_ATTACH = new PageEvent("LAUNCHSCREEN_AIR_ATTACH", 3);
    public static final PageEvent LAUNCHSCREEN_GLOBAL_NAV = new PageEvent("LAUNCHSCREEN_GLOBAL_NAV", 4);
    public static final PageEvent LAUNCHSCREEN_JOIN_REWARDS = new PageEvent("LAUNCHSCREEN_JOIN_REWARDS", 5);
    public static final PageEvent LAUNCHSCREEN_MERCHANDISING = new PageEvent("LAUNCHSCREEN_MERCHANDISING", 6);
    public static final PageEvent LAUNCHSCREEN_COUPON_CARD = new PageEvent("LAUNCHSCREEN_COUPON_CARD", 7);
    public static final PageEvent LAUNCHSCREEN_UPCOMING_TRIP_CARD = new PageEvent("LAUNCHSCREEN_UPCOMING_TRIP_CARD", 8);
    public static final PageEvent LAUNCHSCREEN_POSSIBLE_TRIP_CARD = new PageEvent("LAUNCHSCREEN_POSSIBLE_TRIP_CARD", 9);
    public static final PageEvent LAUNCHSCREEN_HERO_POTENTIAL_TRIPS = new PageEvent("LAUNCHSCREEN_HERO_POTENTIAL_TRIPS", 10);

    private static final /* synthetic */ PageEvent[] $values() {
        return new PageEvent[]{LAUNCHSCREEN_SIGN_IN_CARD, LAUNCHSCREEN_LOB_BUTTONS, LAUNCHSCREEN_ACTIVE_ITINERARY, LAUNCHSCREEN_AIR_ATTACH, LAUNCHSCREEN_GLOBAL_NAV, LAUNCHSCREEN_JOIN_REWARDS, LAUNCHSCREEN_MERCHANDISING, LAUNCHSCREEN_COUPON_CARD, LAUNCHSCREEN_UPCOMING_TRIP_CARD, LAUNCHSCREEN_POSSIBLE_TRIP_CARD, LAUNCHSCREEN_HERO_POTENTIAL_TRIPS};
    }

    static {
        PageEvent[] pageEventArr$values = $values();
        $VALUES = pageEventArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(pageEventArr$values);
    }

    private PageEvent(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<PageEvent> getEntries() {
        return $ENTRIES;
    }

    public static PageEvent valueOf(String str) {
        return (PageEvent) Enum.valueOf(PageEvent.class, str);
    }

    public static PageEvent[] values() {
        return (PageEvent[]) $VALUES.clone();
    }
}
