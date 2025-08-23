package com.expedia.packages.udp.tracking;

import com.expedia.flights.details.tracking.FlightsDetailsViewTracking;
import com.expedia.flights.rateDetails.banners.tracking.FlightsBannerCardTracking;
import com.expedia.flights.rateDetails.messagingcard.tracking.FlightsMessagingCardTracking;
import com.expedia.packages.psr.common.tracking.BasePackagesTracking;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;

/* compiled from: PackagesUDPTracking.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004J\"\u0010\u0005\u001a\u00020\u00062\u0018\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t0\bH&¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/packages/udp/tracking/PackagesUDPTracking;", "Lcom/expedia/flights/details/tracking/FlightsDetailsViewTracking;", "Lcom/expedia/flights/rateDetails/messagingcard/tracking/FlightsMessagingCardTracking;", "Lcom/expedia/flights/rateDetails/banners/tracking/FlightsBannerCardTracking;", "Lcom/expedia/packages/psr/common/tracking/BasePackagesTracking;", "trackClickEvent", "", "analyticsList", "", "Lkotlin/Pair;", "", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface PackagesUDPTracking extends FlightsDetailsViewTracking, FlightsMessagingCardTracking, FlightsBannerCardTracking, BasePackagesTracking {

    /* compiled from: PackagesUDPTracking.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static Map<String, Object> getExtensions(@NotNull PackagesUDPTracking packagesUDPTracking) {
            return BasePackagesTracking.DefaultImpls.getExtensions(packagesUDPTracking);
        }
    }

    @Override // com.expedia.packages.psr.common.tracking.BasePackagesTracking, tz2.InterfaceC74591w
    @NotNull
    /* synthetic */ InterfaceC74590v getTracking();

    @Override // com.expedia.flights.details.tracking.FlightsDetailsViewTracking
    void trackClickEvent(@NotNull List<Pair<String, String>> analyticsList);
}
