package com.expedia.packages.cars.results.tracking;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.bookings.webview.WebViewConstants;
import com.expedia.packages.data.PackagesConstants;
import com.expedia.packages.shared.PackagesSharedViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesCarPageIdentityProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/packages/cars/results/tracking/PackagesCarPageIdentityProviderImpl;", "Lcom/expedia/packages/cars/results/tracking/PackagesCarPageIdentityProvider;", "packagesSharedViewModel", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "<init>", "(Lcom/expedia/packages/shared/PackagesSharedViewModel;)V", "getPackagesCarPageIdentity", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "pageNameByPackageType", "", "packageType", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public class PackagesCarPageIdentityProviderImpl implements PackagesCarPageIdentityProvider {
    public static final int $stable = 0;

    @NotNull
    private final PackagesSharedViewModel packagesSharedViewModel;

    public PackagesCarPageIdentityProviderImpl(@NotNull PackagesSharedViewModel packagesSharedViewModel) {
        Intrinsics.checkNotNullParameter(packagesSharedViewModel, "packagesSharedViewModel");
        this.packagesSharedViewModel = packagesSharedViewModel;
    }

    private final String pageNameByPackageType(String packageType) {
        String str;
        List list = (List) C41077t.m123594n(TuplesKt.m122991a(WebViewConstants.FLIGHT_CAR, C41062e.m123518e(PackagesConstants.PACKAGES_FC_CSR)), TuplesKt.m122991a(WebViewConstants.HOTEL_CAR, C41062e.m123518e(PackagesConstants.PACKAGES_HC_CSR)), TuplesKt.m122991a(WebViewConstants.FLIGHT_HOTEL_CAR, C41062e.m123518e(PackagesConstants.PACKAGES_FHC_CSR))).get(packageType);
        return (list == null || (str = (String) CollectionsKt.firstOrNull(list)) == null) ? PackagesConstants.PACKAGES_FC_CSR : str;
    }

    @Override // com.expedia.packages.cars.results.tracking.PackagesCarPageIdentityProvider
    @NotNull
    public UISPrimeData.PageIdentity getPackagesCarPageIdentity() {
        return new UISPrimeData.PageIdentity(20, "P", pageNameByPackageType(this.packagesSharedViewModel.getPackageType().getRawValue()));
    }
}
