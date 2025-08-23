package com.expedia.flights.flightsInfoSite.performance;

import com.expedia.bookings.androidcommon.performance.ComponentRequest;
import com.expedia.cars.utils.ReqResponseLog;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FlightsInfoSiteKeyComponents.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\n\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/flights/flightsInfoSite/performance/FlightsInfoSiteComponentRequest;", "Lcom/expedia/bookings/androidcommon/performance/ComponentRequest;", "", "requestName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "FLIGHT_JOURNEY_SUMMARY", "FLIGHT_ONE_CLICK_FARE_UPGRADE", "FLIGHT_PRICE_SUMMARY", ReqResponseLog.KEY_REQUEST, "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsInfoSiteComponentRequest implements ComponentRequest {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FlightsInfoSiteComponentRequest[] $VALUES;
    public static final FlightsInfoSiteComponentRequest FLIGHT_JOURNEY_SUMMARY = new FlightsInfoSiteComponentRequest("FLIGHT_JOURNEY_SUMMARY", 0, "FlightsJourneySummaryLoadedQuery");
    public static final FlightsInfoSiteComponentRequest FLIGHT_ONE_CLICK_FARE_UPGRADE = new FlightsInfoSiteComponentRequest("FLIGHT_ONE_CLICK_FARE_UPGRADE", 1, "FlightsOneClickFareUpgradeLoadedQuery");
    public static final FlightsInfoSiteComponentRequest FLIGHT_PRICE_SUMMARY = new FlightsInfoSiteComponentRequest("FLIGHT_PRICE_SUMMARY", 2, "FlightsDetailPriceSummary");

    @NotNull
    private final String requestName;

    private static final /* synthetic */ FlightsInfoSiteComponentRequest[] $values() {
        return new FlightsInfoSiteComponentRequest[]{FLIGHT_JOURNEY_SUMMARY, FLIGHT_ONE_CLICK_FARE_UPGRADE, FLIGHT_PRICE_SUMMARY};
    }

    static {
        FlightsInfoSiteComponentRequest[] flightsInfoSiteComponentRequestArr$values = $values();
        $VALUES = flightsInfoSiteComponentRequestArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(flightsInfoSiteComponentRequestArr$values);
    }

    private FlightsInfoSiteComponentRequest(String str, int i14, String str2) {
        this.requestName = str2;
    }

    @NotNull
    public static EnumEntries<FlightsInfoSiteComponentRequest> getEntries() {
        return $ENTRIES;
    }

    public static FlightsInfoSiteComponentRequest valueOf(String str) {
        return (FlightsInfoSiteComponentRequest) Enum.valueOf(FlightsInfoSiteComponentRequest.class, str);
    }

    public static FlightsInfoSiteComponentRequest[] values() {
        return (FlightsInfoSiteComponentRequest[]) $VALUES.clone();
    }

    @Override // com.expedia.bookings.androidcommon.performance.ComponentRequest
    @NotNull
    /* renamed from: request, reason: from getter */
    public String getRequestName() {
        return this.requestName;
    }
}
