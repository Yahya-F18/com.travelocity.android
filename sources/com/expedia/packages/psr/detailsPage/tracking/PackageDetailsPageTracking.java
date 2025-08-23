package com.expedia.packages.psr.detailsPage.tracking;

import com.expedia.packages.psr.common.tracking.BasePackagesTracking;
import java.util.Map;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;

/* compiled from: PackageDetailsPageTracking.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H&¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/packages/psr/detailsPage/tracking/PackageDetailsPageTracking;", "Lcom/expedia/packages/psr/common/tracking/BasePackagesTracking;", "Lke/l;", "analytics", "", "trackImpressionEvent", "(Lke/l;)V", "trackClickEvent", "trackPackageDetailsPageLoad", "()V", "", "loadTimeInMillis", "nonSupplyOverHead", "trackPackageDetailsPageUsableTime", "(Ljava/lang/Long;Ljava/lang/Long;)V", "", "getPageName", "()Ljava/lang/String;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface PackageDetailsPageTracking extends BasePackagesTracking {

    /* compiled from: PackageDetailsPageTracking.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static Map<String, Object> getExtensions(@NotNull PackageDetailsPageTracking packageDetailsPageTracking) {
            return BasePackagesTracking.DefaultImpls.getExtensions(packageDetailsPageTracking);
        }
    }

    @NotNull
    String getPageName();

    @Override // com.expedia.packages.psr.common.tracking.BasePackagesTracking, tz2.InterfaceC74591w
    @NotNull
    /* synthetic */ InterfaceC74590v getTracking();

    void trackClickEvent(ClientSideAnalytics analytics);

    void trackImpressionEvent(ClientSideAnalytics analytics);

    void trackPackageDetailsPageLoad();

    void trackPackageDetailsPageUsableTime(Long loadTimeInMillis, Long nonSupplyOverHead);
}
