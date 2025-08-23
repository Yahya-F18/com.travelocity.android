package com.expedia.bookings.storefront.mojo;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SDUIMojoData.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/storefront/mojo/MojoPlacement;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "NEXT_UPCOMING_STACK_AND_TRIP_ATTACH", "SAVED_TRIPS", "MERCH_HERO", "SLIM_BRAND_MESSAGING", "MERCH_TILES", "SNOWFLAKE", "RECENT_SEARCHES_ALL_LOBS", "RECENT_SEARCHES_FLIGHTS", "RECENT_SEARCHES_STAYS", "RECENT_SEARCHES_CARS", "RECENT_SEARCHES_PACKAGES", "RECENT_SEARCHES_ACTIVITIES", "REASONS_TO_BELIEVE", "PROMOTIONS", "DEALS_BANNER", "SAVING_FOOTNOTES", "AEROFOILHERO", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class MojoPlacement {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MojoPlacement[] $VALUES;

    @NotNull
    private final String value;
    public static final MojoPlacement NEXT_UPCOMING_STACK_AND_TRIP_ATTACH = new MojoPlacement("NEXT_UPCOMING_STACK_AND_TRIP_ATTACH", 0, "next-upcoming-and-trip-attach");
    public static final MojoPlacement SAVED_TRIPS = new MojoPlacement("SAVED_TRIPS", 1, "saved-trips");
    public static final MojoPlacement MERCH_HERO = new MojoPlacement("MERCH_HERO", 2, "home-merch-hero-1");
    public static final MojoPlacement SLIM_BRAND_MESSAGING = new MojoPlacement("SLIM_BRAND_MESSAGING", 3, "brand-value-proposition-v2");
    public static final MojoPlacement MERCH_TILES = new MojoPlacement("MERCH_TILES", 4, "merch-tiles-v2");
    public static final MojoPlacement SNOWFLAKE = new MojoPlacement("SNOWFLAKE", 5, "snowflake-banner");
    public static final MojoPlacement RECENT_SEARCHES_ALL_LOBS = new MojoPlacement("RECENT_SEARCHES_ALL_LOBS", 6, "recent-searches");
    public static final MojoPlacement RECENT_SEARCHES_FLIGHTS = new MojoPlacement("RECENT_SEARCHES_FLIGHTS", 7, "recent-searches-flights");
    public static final MojoPlacement RECENT_SEARCHES_STAYS = new MojoPlacement("RECENT_SEARCHES_STAYS", 8, "recent-searches-stays");
    public static final MojoPlacement RECENT_SEARCHES_CARS = new MojoPlacement("RECENT_SEARCHES_CARS", 9, "recent-searches-cars");
    public static final MojoPlacement RECENT_SEARCHES_PACKAGES = new MojoPlacement("RECENT_SEARCHES_PACKAGES", 10, "recent-searches-packages");
    public static final MojoPlacement RECENT_SEARCHES_ACTIVITIES = new MojoPlacement("RECENT_SEARCHES_ACTIVITIES", 11, "recent-searches-activities");
    public static final MojoPlacement REASONS_TO_BELIEVE = new MojoPlacement("REASONS_TO_BELIEVE", 12, "reasons-to-believe");
    public static final MojoPlacement PROMOTIONS = new MojoPlacement("PROMOTIONS", 13, "promotions");
    public static final MojoPlacement DEALS_BANNER = new MojoPlacement("DEALS_BANNER", 14, "deals-banner");
    public static final MojoPlacement SAVING_FOOTNOTES = new MojoPlacement("SAVING_FOOTNOTES", 15, "savings-footnote");
    public static final MojoPlacement AEROFOILHERO = new MojoPlacement("AEROFOILHERO", 16, "/storefront/merchandising/hero");

    private static final /* synthetic */ MojoPlacement[] $values() {
        return new MojoPlacement[]{NEXT_UPCOMING_STACK_AND_TRIP_ATTACH, SAVED_TRIPS, MERCH_HERO, SLIM_BRAND_MESSAGING, MERCH_TILES, SNOWFLAKE, RECENT_SEARCHES_ALL_LOBS, RECENT_SEARCHES_FLIGHTS, RECENT_SEARCHES_STAYS, RECENT_SEARCHES_CARS, RECENT_SEARCHES_PACKAGES, RECENT_SEARCHES_ACTIVITIES, REASONS_TO_BELIEVE, PROMOTIONS, DEALS_BANNER, SAVING_FOOTNOTES, AEROFOILHERO};
    }

    static {
        MojoPlacement[] mojoPlacementArr$values = $values();
        $VALUES = mojoPlacementArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(mojoPlacementArr$values);
    }

    private MojoPlacement(String str, int i14, String str2) {
        this.value = str2;
    }

    @NotNull
    public static EnumEntries<MojoPlacement> getEntries() {
        return $ENTRIES;
    }

    public static MojoPlacement valueOf(String str) {
        return (MojoPlacement) Enum.valueOf(MojoPlacement.class, str);
    }

    public static MojoPlacement[] values() {
        return (MojoPlacement[]) $VALUES.clone();
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
