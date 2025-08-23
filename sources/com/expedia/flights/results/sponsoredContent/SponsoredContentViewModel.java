package com.expedia.flights.results.sponsoredContent;

import aw3.InterfaceC5625s0;
import com.expedia.flights.data.FlightsBRLResultState;
import com.expedia.flights.search.params.FlightSCIndexMapper;
import com.expedia.flights.search.params.FlightSearchQueryParams;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.performance.tracker.model.ScreenId;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import md0.SponsoredContentContextInput;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsSponsoredContentAd;

/* compiled from: SponsoredContentViewModel.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0007H&¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0019\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0017H&¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0004H&¢\u0006\u0004\b\"\u0010#J\u001d\u0010&\u001a\u00020\u00042\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001b0$H&¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0004H&¢\u0006\u0004\b(\u0010#J\u001d\u0010+\u001a\u00020\u00042\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00110)H&¢\u0006\u0004\b+\u0010,J\u001b\u0010/\u001a\u00020\u00042\n\u0010.\u001a\u00060\u0017j\u0002`-H&¢\u0006\u0004\b/\u0010!R\u001a\u00104\u001a\b\u0012\u0004\u0012\u000201008&X¦\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u001b058&X¦\u0004¢\u0006\u0006\u001a\u0004\b6\u00107¨\u00069"}, m122960d2 = {"Lcom/expedia/flights/results/sponsoredContent/SponsoredContentViewModel;", "", "Lcom/expedia/performance/tracker/model/ScreenId;", "screenId", "", "setScreenId", "(Lcom/expedia/performance/tracker/model/ScreenId;)V", "", "isFromPackage", "setIsFromPackage", "(Z)V", "Lcom/expedia/flights/search/params/FlightSearchQueryParams;", "flightSearchQueryParams", "isPackages", "Lmd0/sl3;", "getSponsoredContentContext", "(Lcom/expedia/flights/search/params/FlightSearchQueryParams;Z)Lmd0/sl3;", "", "beaconUrl", "fireRenderBeacon", "(Ljava/lang/String;)V", "Lwr/md$a;", "data", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "fetchFlightsBRLData", "(Lwr/md$a;I)V", "Lcom/expedia/flights/search/params/FlightSCIndexMapper;", "result", "updateBRLPlacement", "(Lcom/expedia/flights/search/params/FlightSCIndexMapper;)V", "lastVisibleItemPosition", "updateLastVisibleIndex", "(I)V", "observeSponsoredContentEligibleForLazyFetch", "()V", "", "eligibleSponsoredContent", "lazyFetchSponsoredContent", "(Ljava/util/Set;)V", "resetLazyFetchData", "", "beaconUrls", "fireFSLBeacons", "(Ljava/util/List;)V", "Lcom/expedia/flights/results/LegNumber;", FlightsConstants.LEG_NUMBER, "setLegNumber", "Law3/s0;", "Lcom/expedia/flights/data/FlightsBRLResultState;", "getFlightsBRLResultDataState", "()Law3/s0;", "flightsBRLResultDataState", "", "getFlightSCIndexMapper", "()Ljava/util/Set;", "flightSCIndexMapper", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface SponsoredContentViewModel {

    /* compiled from: SponsoredContentViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void fetchFlightsBRLData$default(SponsoredContentViewModel sponsoredContentViewModel, FlightsSponsoredContentAd.SponsoredContentPlacement sponsoredContentPlacement, int i14, int i15, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchFlightsBRLData");
            }
            if ((i15 & 2) != 0) {
                i14 = 0;
            }
            sponsoredContentViewModel.fetchFlightsBRLData(sponsoredContentPlacement, i14);
        }
    }

    void fetchFlightsBRLData(FlightsSponsoredContentAd.SponsoredContentPlacement data, int index);

    void fireFSLBeacons(@NotNull List<String> beaconUrls);

    void fireRenderBeacon(String beaconUrl);

    @NotNull
    Set<FlightSCIndexMapper> getFlightSCIndexMapper();

    @NotNull
    InterfaceC5625s0<FlightsBRLResultState> getFlightsBRLResultDataState();

    SponsoredContentContextInput getSponsoredContentContext(@NotNull FlightSearchQueryParams flightSearchQueryParams, boolean isPackages);

    void lazyFetchSponsoredContent(@NotNull Set<FlightSCIndexMapper> eligibleSponsoredContent);

    void observeSponsoredContentEligibleForLazyFetch();

    void resetLazyFetchData();

    void setIsFromPackage(boolean isFromPackage);

    void setLegNumber(int legNumber);

    void setScreenId(ScreenId screenId);

    void updateBRLPlacement(@NotNull FlightSCIndexMapper result);

    void updateLastVisibleIndex(int lastVisibleItemPosition);
}
