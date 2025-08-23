package com.expedia.flights.rateDetails.performance;

import com.expedia.bookings.androidcommon.performance.ComponentId;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FlightRateDetailsComponents.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0003\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/performance/FlightRateDetailsComponentId;", "Lcom/expedia/bookings/androidcommon/performance/ComponentId;", "", "id", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "FLIGHT_JOURNEY_SUMMARY", "FLIGHT_SHARED_UI_JOURNEY_SUMMARY", "FLIGHT_ONE_CLICK_FARE_UPGRADE", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightRateDetailsComponentId implements ComponentId {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FlightRateDetailsComponentId[] $VALUES;

    @NotNull
    private final String id;
    public static final FlightRateDetailsComponentId FLIGHT_JOURNEY_SUMMARY = new FlightRateDetailsComponentId("FLIGHT_JOURNEY_SUMMARY", 0, "flight_journey_summary_flight_price_summary");
    public static final FlightRateDetailsComponentId FLIGHT_SHARED_UI_JOURNEY_SUMMARY = new FlightRateDetailsComponentId("FLIGHT_SHARED_UI_JOURNEY_SUMMARY", 1, "flight_shared_ui_journey_summary");
    public static final FlightRateDetailsComponentId FLIGHT_ONE_CLICK_FARE_UPGRADE = new FlightRateDetailsComponentId("FLIGHT_ONE_CLICK_FARE_UPGRADE", 2, "flight_one_click_fare_upgrade");

    private static final /* synthetic */ FlightRateDetailsComponentId[] $values() {
        return new FlightRateDetailsComponentId[]{FLIGHT_JOURNEY_SUMMARY, FLIGHT_SHARED_UI_JOURNEY_SUMMARY, FLIGHT_ONE_CLICK_FARE_UPGRADE};
    }

    static {
        FlightRateDetailsComponentId[] flightRateDetailsComponentIdArr$values = $values();
        $VALUES = flightRateDetailsComponentIdArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(flightRateDetailsComponentIdArr$values);
    }

    private FlightRateDetailsComponentId(String str, int i14, String str2) {
        this.id = str2;
    }

    @NotNull
    public static EnumEntries<FlightRateDetailsComponentId> getEntries() {
        return $ENTRIES;
    }

    public static FlightRateDetailsComponentId valueOf(String str) {
        return (FlightRateDetailsComponentId) Enum.valueOf(FlightRateDetailsComponentId.class, str);
    }

    public static FlightRateDetailsComponentId[] values() {
        return (FlightRateDetailsComponentId[]) $VALUES.clone();
    }

    @Override // com.expedia.bookings.androidcommon.performance.ComponentId
    @NotNull
    /* renamed from: id, reason: from getter */
    public String getId() {
        return this.id;
    }
}
