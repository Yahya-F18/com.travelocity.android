package com.expedia.flights.network.ancillary;

import aw3.InterfaceC5604i;
import cr.BaggageAncillaryDetailsLoadedQuery;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p786yr.AndroidSeatMapDetailsLoadedQuery;
import uz2.AbstractC76863d;

/* compiled from: FlightsAncillaryDetailsRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\t0\b2\u0006\u0010\u0007\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/flights/network/ancillary/FlightsAncillaryDetailsRepositoryImpl;", "Lcom/expedia/flights/network/ancillary/FlightsAncillaryDetailsRepository;", "Lcom/expedia/flights/network/ancillary/FlightsAncillaryDetailsNetworkSource;", "networkDataSource", "<init>", "(Lcom/expedia/flights/network/ancillary/FlightsAncillaryDetailsNetworkSource;)V", "Lyr/b;", "query", "Law3/i;", "Luz2/d;", "Lyr/b$c;", "getAndroidSeatMapDetailsLoadedQueryData", "(Lyr/b;)Law3/i;", "Lcr/b;", "Lcr/b$e;", "getBaggageAncillaryDetailsLoadedQueryData", "(Lcr/b;)Law3/i;", "Lcom/expedia/flights/network/ancillary/FlightsAncillaryDetailsNetworkSource;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsAncillaryDetailsRepositoryImpl implements FlightsAncillaryDetailsRepository {
    public static final int $stable = 8;

    @NotNull
    private final FlightsAncillaryDetailsNetworkSource networkDataSource;

    public FlightsAncillaryDetailsRepositoryImpl(@NotNull FlightsAncillaryDetailsNetworkSource networkDataSource) {
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        this.networkDataSource = networkDataSource;
    }

    @Override // com.expedia.flights.network.ancillary.FlightsAncillaryDetailsRepository
    @NotNull
    public InterfaceC5604i<AbstractC76863d<AndroidSeatMapDetailsLoadedQuery.Data>> getAndroidSeatMapDetailsLoadedQueryData(@NotNull AndroidSeatMapDetailsLoadedQuery query) {
        Intrinsics.checkNotNullParameter(query, "query");
        return this.networkDataSource.fetchSeatMapDetails(query);
    }

    @Override // com.expedia.flights.network.ancillary.FlightsAncillaryDetailsRepository
    @NotNull
    public InterfaceC5604i<AbstractC76863d<BaggageAncillaryDetailsLoadedQuery.Data>> getBaggageAncillaryDetailsLoadedQueryData(@NotNull BaggageAncillaryDetailsLoadedQuery query) {
        Intrinsics.checkNotNullParameter(query, "query");
        return this.networkDataSource.fetchBaggageDetails(query);
    }
}
