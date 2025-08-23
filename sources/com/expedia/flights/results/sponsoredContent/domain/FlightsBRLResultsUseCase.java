package com.expedia.flights.results.sponsoredContent.domain;

import aw3.InterfaceC5604i;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.cars.utils.Navigation;
import com.expedia.flights.network.search.FlightsBRLNetworkDataSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.SponsoredContentContextInput;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import x20.BrandResultsListingFlightsAdQuery;

/* compiled from: FlightsBRLResultsUseCase.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001:\u0001\u0011B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b0\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/flights/results/sponsoredContent/domain/FlightsBRLResultsUseCase;", "", "Lcom/expedia/flights/network/search/FlightsBRLNetworkDataSource;", "flightsBRLNetworkDataSource", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "<init>", "(Lcom/expedia/flights/network/search/FlightsBRLNetworkDataSource;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "Lcom/expedia/flights/results/sponsoredContent/domain/FlightsBRLResultsUseCase$FlightsBRLRequest;", Navigation.CAR_SEARCH_PARAMS, "Law3/i;", "Luz2/d;", "Lx20/c$c;", "invoke", "(Lcom/expedia/flights/results/sponsoredContent/domain/FlightsBRLResultsUseCase$FlightsBRLRequest;)Law3/i;", "Lcom/expedia/flights/network/search/FlightsBRLNetworkDataSource;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "FlightsBRLRequest", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public class FlightsBRLResultsUseCase {
    public static final int $stable = 8;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    @NotNull
    private final FlightsBRLNetworkDataSource flightsBRLNetworkDataSource;

    /* compiled from: FlightsBRLResultsUseCase.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/flights/results/sponsoredContent/domain/FlightsBRLResultsUseCase$FlightsBRLRequest;", "", "Lmd0/sl3;", "sponsoredContentContextInput", "<init>", "(Lmd0/sl3;)V", "component1", "()Lmd0/sl3;", "copy", "(Lmd0/sl3;)Lcom/expedia/flights/results/sponsoredContent/domain/FlightsBRLResultsUseCase$FlightsBRLRequest;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/sl3;", "getSponsoredContentContextInput", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class FlightsBRLRequest {
        public static final int $stable = 8;

        @NotNull
        private final SponsoredContentContextInput sponsoredContentContextInput;

        public FlightsBRLRequest(@NotNull SponsoredContentContextInput sponsoredContentContextInput) {
            Intrinsics.checkNotNullParameter(sponsoredContentContextInput, "sponsoredContentContextInput");
            this.sponsoredContentContextInput = sponsoredContentContextInput;
        }

        public static /* synthetic */ FlightsBRLRequest copy$default(FlightsBRLRequest flightsBRLRequest, SponsoredContentContextInput sponsoredContentContextInput, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                sponsoredContentContextInput = flightsBRLRequest.sponsoredContentContextInput;
            }
            return flightsBRLRequest.copy(sponsoredContentContextInput);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final SponsoredContentContextInput getSponsoredContentContextInput() {
            return this.sponsoredContentContextInput;
        }

        @NotNull
        public final FlightsBRLRequest copy(@NotNull SponsoredContentContextInput sponsoredContentContextInput) {
            Intrinsics.checkNotNullParameter(sponsoredContentContextInput, "sponsoredContentContextInput");
            return new FlightsBRLRequest(sponsoredContentContextInput);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FlightsBRLRequest) && Intrinsics.m123810e(this.sponsoredContentContextInput, ((FlightsBRLRequest) other).sponsoredContentContextInput);
        }

        @NotNull
        public final SponsoredContentContextInput getSponsoredContentContextInput() {
            return this.sponsoredContentContextInput;
        }

        public int hashCode() {
            return this.sponsoredContentContextInput.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsBRLRequest(sponsoredContentContextInput=" + this.sponsoredContentContextInput + ")";
        }
    }

    public FlightsBRLResultsUseCase(@NotNull FlightsBRLNetworkDataSource flightsBRLNetworkDataSource, @NotNull BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(flightsBRLNetworkDataSource, "flightsBRLNetworkDataSource");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        this.flightsBRLNetworkDataSource = flightsBRLNetworkDataSource;
        this.contextInputProvider = contextInputProvider;
    }

    @NotNull
    public final InterfaceC5604i<AbstractC76863d<BrandResultsListingFlightsAdQuery.Data>> invoke(@NotNull FlightsBRLRequest params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return this.flightsBRLNetworkDataSource.searchBRL(new BrandResultsListingFlightsAdQuery(this.contextInputProvider.getContextInput(), params.getSponsoredContentContextInput()));
    }
}
