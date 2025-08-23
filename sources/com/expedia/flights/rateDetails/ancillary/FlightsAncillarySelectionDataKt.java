package com.expedia.flights.rateDetails.ancillary;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.p01;
import org.jetbrains.annotations.NotNull;
import p573rf.AndroidFlightsRateDetailFlightsDetailLoadingQuery;
import tf.FlightsInformationSupportedAncillaryInfo;
import tf.FlightsUiComponentsMetadata;

/* compiled from: FlightsAncillarySelectionData.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001d\u0010\u0002\u001a\u00020\u00012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0002\u0010\t\u001a\u001d\u0010\n\u001a\u00020\u00012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\t\u001a\u0011\u0010\n\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\n\u0010\u0003¨\u0006\u000b"}, m122960d2 = {"Lrf/c$c;", "", "isBagsV2Supported", "(Lrf/c$c;)Z", "", "Lmd0/p01;", "getSupportedAncillaries", "(Lrf/c$c;)Ljava/util/List;", "supportedAncillaries", "(Ljava/util/List;)Z", "isSeatSupported", "flights_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsAncillarySelectionDataKt {
    public static final List<p01> getSupportedAncillaries(@NotNull AndroidFlightsRateDetailFlightsDetailLoadingQuery.FlightsClientMetadata flightsClientMetadata) {
        FlightsUiComponentsMetadata flightsUiComponentsMetadata;
        FlightsUiComponentsMetadata.FlightsSupportedAncillaries flightsSupportedAncillaries;
        FlightsInformationSupportedAncillaryInfo flightsInformationSupportedAncillaryInfo;
        Intrinsics.checkNotNullParameter(flightsClientMetadata, "<this>");
        AndroidFlightsRateDetailFlightsDetailLoadingQuery.UiComponentsMetadata uiComponentsMetadata = flightsClientMetadata.getUiComponentsMetadata();
        if (uiComponentsMetadata == null || (flightsUiComponentsMetadata = uiComponentsMetadata.getFlightsUiComponentsMetadata()) == null || (flightsSupportedAncillaries = flightsUiComponentsMetadata.getFlightsSupportedAncillaries()) == null || (flightsInformationSupportedAncillaryInfo = flightsSupportedAncillaries.getFlightsInformationSupportedAncillaryInfo()) == null) {
            return null;
        }
        return flightsInformationSupportedAncillaryInfo.m226625a();
    }

    public static final boolean isBagsV2Supported(@NotNull AndroidFlightsRateDetailFlightsDetailLoadingQuery.FlightsClientMetadata flightsClientMetadata) {
        FlightsUiComponentsMetadata flightsUiComponentsMetadata;
        FlightsUiComponentsMetadata.FlightsSupportedAncillaries flightsSupportedAncillaries;
        FlightsInformationSupportedAncillaryInfo flightsInformationSupportedAncillaryInfo;
        Intrinsics.checkNotNullParameter(flightsClientMetadata, "<this>");
        AndroidFlightsRateDetailFlightsDetailLoadingQuery.UiComponentsMetadata uiComponentsMetadata = flightsClientMetadata.getUiComponentsMetadata();
        return isBagsV2Supported((uiComponentsMetadata == null || (flightsUiComponentsMetadata = uiComponentsMetadata.getFlightsUiComponentsMetadata()) == null || (flightsSupportedAncillaries = flightsUiComponentsMetadata.getFlightsSupportedAncillaries()) == null || (flightsInformationSupportedAncillaryInfo = flightsSupportedAncillaries.getFlightsInformationSupportedAncillaryInfo()) == null) ? null : flightsInformationSupportedAncillaryInfo.m226625a());
    }

    public static final boolean isSeatSupported(List<? extends p01> list) {
        return list != null && list.contains(p01.f197417j);
    }

    public static final boolean isSeatSupported(@NotNull AndroidFlightsRateDetailFlightsDetailLoadingQuery.FlightsClientMetadata flightsClientMetadata) {
        FlightsUiComponentsMetadata flightsUiComponentsMetadata;
        FlightsUiComponentsMetadata.FlightsSupportedAncillaries flightsSupportedAncillaries;
        FlightsInformationSupportedAncillaryInfo flightsInformationSupportedAncillaryInfo;
        Intrinsics.checkNotNullParameter(flightsClientMetadata, "<this>");
        AndroidFlightsRateDetailFlightsDetailLoadingQuery.UiComponentsMetadata uiComponentsMetadata = flightsClientMetadata.getUiComponentsMetadata();
        return isSeatSupported((uiComponentsMetadata == null || (flightsUiComponentsMetadata = uiComponentsMetadata.getFlightsUiComponentsMetadata()) == null || (flightsSupportedAncillaries = flightsUiComponentsMetadata.getFlightsSupportedAncillaries()) == null || (flightsInformationSupportedAncillaryInfo = flightsSupportedAncillaries.getFlightsInformationSupportedAncillaryInfo()) == null) ? null : flightsInformationSupportedAncillaryInfo.m226625a());
    }

    public static final boolean isBagsV2Supported(List<? extends p01> list) {
        return list != null && list.contains(p01.f197415h);
    }
}
