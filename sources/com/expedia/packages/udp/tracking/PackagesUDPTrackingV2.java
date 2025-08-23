package com.expedia.packages.udp.tracking;

import com.expedia.packages.psr.common.tracking.BasePackagesTracking;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;

/* compiled from: PackagesUDPTrackingV2.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/packages/udp/tracking/PackagesUDPTrackingV2;", "Lcom/expedia/packages/psr/common/tracking/BasePackagesTracking;", "trackPageLoadEvent", "", "mergeTraces", "", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface PackagesUDPTrackingV2 extends BasePackagesTracking {

    /* compiled from: PackagesUDPTrackingV2.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static Map<String, Object> getExtensions(@NotNull PackagesUDPTrackingV2 packagesUDPTrackingV2) {
            return BasePackagesTracking.DefaultImpls.getExtensions(packagesUDPTrackingV2);
        }
    }

    @Override // com.expedia.packages.psr.common.tracking.BasePackagesTracking, tz2.InterfaceC74591w
    @NotNull
    /* synthetic */ InterfaceC74590v getTracking();

    void trackPageLoadEvent(boolean mergeTraces);
}
