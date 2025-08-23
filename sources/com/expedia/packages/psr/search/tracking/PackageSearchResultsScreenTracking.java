package com.expedia.packages.psr.search.tracking;

import com.expedia.packages.psr.common.tracking.BasePackagesTracking;
import java.util.List;
import java.util.Map;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;

/* compiled from: PackageSearchResultsScreenTracking.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\t\u0010\bJ#\u0010\r\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0013\u001a\u00020\u00022\u0018\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00100\u000fH&¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0011H&¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/packages/psr/search/tracking/PackageSearchResultsScreenTracking;", "Lcom/expedia/packages/psr/common/tracking/BasePackagesTracking;", "", "trackPSRPageLoad", "()V", "Lke/l;", "analytics", "trackPSRImpression", "(Lke/l;)V", "trackPSRClickEvent", "", "loadTimeInMillis", "nonSupplyOverHead", "trackPSRPageUsableTime", "(Ljava/lang/Long;Ljava/lang/Long;)V", "", "Lkotlin/Pair;", "", "data", "trackMicroMessages", "(Ljava/util/List;)V", "getPageName", "()Ljava/lang/String;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface PackageSearchResultsScreenTracking extends BasePackagesTracking {

    /* compiled from: PackageSearchResultsScreenTracking.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static Map<String, Object> getExtensions(@NotNull PackageSearchResultsScreenTracking packageSearchResultsScreenTracking) {
            return BasePackagesTracking.DefaultImpls.getExtensions(packageSearchResultsScreenTracking);
        }
    }

    @NotNull
    String getPageName();

    @Override // com.expedia.packages.psr.common.tracking.BasePackagesTracking, tz2.InterfaceC74591w
    @NotNull
    /* synthetic */ InterfaceC74590v getTracking();

    void trackMicroMessages(@NotNull List<Pair<String, String>> data);

    void trackPSRClickEvent(ClientSideAnalytics analytics);

    void trackPSRImpression(ClientSideAnalytics analytics);

    void trackPSRPageLoad();

    void trackPSRPageUsableTime(Long loadTimeInMillis, Long nonSupplyOverHead);
}
