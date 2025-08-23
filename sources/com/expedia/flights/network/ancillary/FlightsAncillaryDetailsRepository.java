package com.expedia.flights.network.ancillary;

import aw3.InterfaceC5604i;
import cr.BaggageAncillaryDetailsLoadedQuery;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p786yr.AndroidSeatMapDetailsLoadedQuery;
import uz2.AbstractC76863d;

/* compiled from: FlightsAncillaryDetailsRepository.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00050\u00042\u0006\u0010\u0003\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/flights/network/ancillary/FlightsAncillaryDetailsRepository;", "", "Lyr/b;", "query", "Law3/i;", "Luz2/d;", "Lyr/b$c;", "getAndroidSeatMapDetailsLoadedQueryData", "(Lyr/b;)Law3/i;", "Lcr/b;", "Lcr/b$e;", "getBaggageAncillaryDetailsLoadedQueryData", "(Lcr/b;)Law3/i;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlightsAncillaryDetailsRepository {
    @NotNull
    InterfaceC5604i<AbstractC76863d<AndroidSeatMapDetailsLoadedQuery.Data>> getAndroidSeatMapDetailsLoadedQueryData(@NotNull AndroidSeatMapDetailsLoadedQuery query);

    @NotNull
    InterfaceC5604i<AbstractC76863d<BaggageAncillaryDetailsLoadedQuery.Data>> getBaggageAncillaryDetailsLoadedQueryData(@NotNull BaggageAncillaryDetailsLoadedQuery query);
}
