package com.expedia.packages.udp;

import aw3.InterfaceC5625s0;
import com.expedia.flights.rateDetails.FlightsRateDetailsResponseListener;
import com.expedia.packages.udp.data.BottomPriceSummaryData;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74591w;

/* compiled from: PackagesUDPBottomPriceSummaryWidgetViewModel.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J)\u0010\n\u001a\u00020\u00022\u0018\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00070\u0006H&¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/packages/udp/PackagesUDPBottomPriceSummaryWidgetViewModel;", "Lcom/expedia/flights/rateDetails/FlightsRateDetailsResponseListener;", "", "openWebCheckout", "()V", "openPriceSummaryDialog", "", "Lkotlin/Pair;", "", "analyticsList", "trackClickAnalytics", "(Ljava/util/List;)V", "Law3/s0;", "Lcom/expedia/packages/udp/data/BottomPriceSummaryData;", "getData", "()Law3/s0;", "data", "", "getShouldUseSharedUI", "()Z", "shouldUseSharedUI", "Ltz2/w;", "getPkgUDPTracking", "()Ltz2/w;", "pkgUDPTracking", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface PackagesUDPBottomPriceSummaryWidgetViewModel extends FlightsRateDetailsResponseListener {
    @NotNull
    InterfaceC5625s0<BottomPriceSummaryData> getData();

    @NotNull
    InterfaceC74591w getPkgUDPTracking();

    boolean getShouldUseSharedUI();

    void openPriceSummaryDialog();

    void openWebCheckout();

    void trackClickAnalytics(@NotNull List<Pair<String, String>> analyticsList);
}
