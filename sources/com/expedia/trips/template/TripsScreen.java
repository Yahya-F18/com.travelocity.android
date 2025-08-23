package com.expedia.trips.template;

import com.expedia.bookings.deeplink.DeepLinkConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TripsScreen.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/trips/template/TripsScreen;", "", "screenName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getScreenName", "()Ljava/lang/String;", "TRIP_OVERVIEW", "TRIP_ITEM_DETAILS", "TRIP_ASSIST", "TRIP_LIST", "TRIP_PENDING_INVITE", "TRIP_RIDE_SHARE", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class TripsScreen {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TripsScreen[] $VALUES;

    @NotNull
    private final String screenName;
    public static final TripsScreen TRIP_OVERVIEW = new TripsScreen("TRIP_OVERVIEW", 0, "overview");
    public static final TripsScreen TRIP_ITEM_DETAILS = new TripsScreen("TRIP_ITEM_DETAILS", 1, "itemDetails");
    public static final TripsScreen TRIP_ASSIST = new TripsScreen("TRIP_ASSIST", 2, "tripAssist");
    public static final TripsScreen TRIP_LIST = new TripsScreen("TRIP_LIST", 3, "tripList");
    public static final TripsScreen TRIP_PENDING_INVITE = new TripsScreen("TRIP_PENDING_INVITE", 4, DeepLinkConstants.TRIPS_PENDING_INVITE);
    public static final TripsScreen TRIP_RIDE_SHARE = new TripsScreen("TRIP_RIDE_SHARE", 5, "rideShare");

    private static final /* synthetic */ TripsScreen[] $values() {
        return new TripsScreen[]{TRIP_OVERVIEW, TRIP_ITEM_DETAILS, TRIP_ASSIST, TRIP_LIST, TRIP_PENDING_INVITE, TRIP_RIDE_SHARE};
    }

    static {
        TripsScreen[] tripsScreenArr$values = $values();
        $VALUES = tripsScreenArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(tripsScreenArr$values);
    }

    private TripsScreen(String str, int i14, String str2) {
        this.screenName = str2;
    }

    @NotNull
    public static EnumEntries<TripsScreen> getEntries() {
        return $ENTRIES;
    }

    public static TripsScreen valueOf(String str) {
        return (TripsScreen) Enum.valueOf(TripsScreen.class, str);
    }

    public static TripsScreen[] values() {
        return (TripsScreen[]) $VALUES.clone();
    }

    @NotNull
    public final String getScreenName() {
        return this.screenName;
    }
}
