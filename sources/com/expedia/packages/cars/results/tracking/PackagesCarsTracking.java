package com.expedia.packages.cars.results.tracking;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.cars.analytics.CarsTracking;
import com.expedia.packages.psr.common.tracking.BasePackagesTrackingImpl;
import com.expedia.packages.psr.common.tracking.PackageSearchResultsPageLoadOmnitureTracking;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import tl.CarAnalytics;
import tz2.InterfaceC74590v;

/* compiled from: PackagesCarsTracking.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B?\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0017\u001a\u00020\u00162\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J%\u0010\u001f\u001a\u00020\u00162\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00132\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0016H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u00162\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010*¨\u0006+"}, m122960d2 = {"Lcom/expedia/packages/cars/results/tracking/PackagesCarsTracking;", "Lcom/expedia/cars/analytics/CarsTracking;", "Lcom/expedia/packages/psr/common/tracking/BasePackagesTrackingImpl;", "Lcom/expedia/analytics/legacy/AppAnalytics;", "appAnalytics", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "uisPrimeTracking", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "parentViewProvider", "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "extensionProvider", "Lcom/expedia/packages/cars/results/tracking/PackagesCarPageIdentityProvider;", "packagesCarsPageIdentityProvider", "Lcom/expedia/packages/psr/common/tracking/PackageSearchResultsPageLoadOmnitureTracking;", "pageLoadOmnitureTracking", "Ltz2/v;", "clickstreamTracking", "<init>", "(Lcom/expedia/analytics/legacy/AppAnalytics;Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;Lcom/expedia/packages/cars/results/tracking/PackagesCarPageIdentityProvider;Lcom/expedia/packages/psr/common/tracking/PackageSearchResultsPageLoadOmnitureTracking;Ltz2/v;)V", "", "Ltl/j;", "analytics", "", "trackClick", "(Ljava/util/List;)V", "(Ltl/j;)V", "trackImpression", "Lcom/expedia/analytics/tracking/data/UISPrimeData;", C20312i.f69494e, "", "addPageIdentifier", "trackCustomEvents", "(Ljava/util/List;Z)V", "trackOmnitureEvent", "()V", "", "loadTimeInMillis", "trackPageUsableTime", "(J)V", "", "getPageName", "()Ljava/lang/String;", "Lcom/expedia/packages/cars/results/tracking/PackagesCarPageIdentityProvider;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackagesCarsTracking extends BasePackagesTrackingImpl implements CarsTracking {
    public static final int $stable = 8;

    @NotNull
    private final PackagesCarPageIdentityProvider packagesCarsPageIdentityProvider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PackagesCarsTracking(@NotNull AppAnalytics appAnalytics, @NotNull UISPrimeTracking uisPrimeTracking, @NotNull ParentViewProvider parentViewProvider, @NotNull ExtensionProvider extensionProvider, @NotNull PackagesCarPageIdentityProvider packagesCarsPageIdentityProvider, @NotNull PackageSearchResultsPageLoadOmnitureTracking pageLoadOmnitureTracking, @NotNull InterfaceC74590v clickstreamTracking) {
        super(appAnalytics, parentViewProvider, uisPrimeTracking, packagesCarsPageIdentityProvider.getPackagesCarPageIdentity(), extensionProvider, pageLoadOmnitureTracking, clickstreamTracking);
        Intrinsics.checkNotNullParameter(appAnalytics, "appAnalytics");
        Intrinsics.checkNotNullParameter(uisPrimeTracking, "uisPrimeTracking");
        Intrinsics.checkNotNullParameter(parentViewProvider, "parentViewProvider");
        Intrinsics.checkNotNullParameter(extensionProvider, "extensionProvider");
        Intrinsics.checkNotNullParameter(packagesCarsPageIdentityProvider, "packagesCarsPageIdentityProvider");
        Intrinsics.checkNotNullParameter(pageLoadOmnitureTracking, "pageLoadOmnitureTracking");
        Intrinsics.checkNotNullParameter(clickstreamTracking, "clickstreamTracking");
        this.packagesCarsPageIdentityProvider = packagesCarsPageIdentityProvider;
    }

    @Override // com.expedia.cars.analytics.CarsTracking
    @NotNull
    public String getPageName() {
        return this.packagesCarsPageIdentityProvider.getPackagesCarPageIdentity().getPageIdentifier();
    }

    @Override // com.expedia.cars.analytics.CarsTracking
    public void trackClick(@NotNull List<CarAnalytics> analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        List<CarAnalytics> list = analytics;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (CarAnalytics carAnalytics : list) {
            arrayList.add(new Pair<>(carAnalytics.getReferrerId(), carAnalytics.getLinkName()));
        }
        trackClickEvent$packages_release(arrayList);
    }

    @Override // com.expedia.cars.analytics.CarsTracking
    public void trackCustomEvents(@NotNull List<? extends UISPrimeData> messages, boolean addPageIdentifier) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        trackCustomMicroMessages$packages_release(messages, addPageIdentifier);
    }

    @Override // com.expedia.cars.analytics.CarsTracking
    public void trackImpression(@NotNull CarAnalytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        trackImpression$packages_release(C41062e.m123518e(new Pair(analytics.getReferrerId(), analytics.getLinkName())));
    }

    @Override // com.expedia.cars.analytics.CarsTracking
    public void trackOmnitureEvent() {
        BasePackagesTrackingImpl.trackPageLoad$packages_release$default(this, false, 1, null);
    }

    @Override // com.expedia.cars.analytics.CarsTracking
    public void trackPageUsableTime(long loadTimeInMillis) {
        trackPageUsableTime$packages_release(Long.valueOf(loadTimeInMillis), null);
    }

    @Override // com.expedia.cars.analytics.CarsTracking
    public void trackClick(@NotNull CarAnalytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        trackClickEvent$packages_release(C41062e.m123518e(new Pair(analytics.getReferrerId(), analytics.getLinkName())));
    }
}
