package com.expedia.packages.tracking;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookings.webview.WebViewConstants;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.packages.data.PackagesConstants;
import com.expedia.packages.shared.PackagesSharedViewModel;
import com.expedia.packages.tracking.PackagesPageIdentityProvider;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesPageIdentityProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\u0007H\u0016J\b\u0010\f\u001a\u00020\u0007H\u0016J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/packages/tracking/PackagesPageIdentityProviderImpl;", "Lcom/expedia/packages/tracking/PackagesPageIdentityProvider;", "packagesSharedViewModel", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "<init>", "(Lcom/expedia/packages/shared/PackagesSharedViewModel;)V", "getRateDetailsPageIdentity", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "getResultsPageIdentity", FlightsConstants.LEG_NUMBER, "", "getHSRPageIdentity", "getHISPageIdentity", "getFlightPageNameByPackageType", "", "packageType", "hsrPageNameByPackageType", "hisPageNameByPackageType", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesPageIdentityProviderImpl implements PackagesPageIdentityProvider {
    public static final int $stable = 0;

    @NotNull
    private final PackagesSharedViewModel packagesSharedViewModel;

    public PackagesPageIdentityProviderImpl(@NotNull PackagesSharedViewModel packagesSharedViewModel) {
        Intrinsics.checkNotNullParameter(packagesSharedViewModel, "packagesSharedViewModel");
        this.packagesSharedViewModel = packagesSharedViewModel;
    }

    private final String getFlightPageNameByPackageType(String packageType, int legNumber) {
        String str;
        List list = (List) C41077t.m123594n(TuplesKt.m122991a(WebViewConstants.FLIGHT_CAR, C41063f.m123530q(PackagesConstants.PACKAGES_FC_FLIGHT_SEARCH_OUT, PackagesConstants.PACKAGES_FC_FLIGHT_SEARCH_IN)), TuplesKt.m122991a("FLIGHT_HOTEL", C41063f.m123530q("App.Packages.FH.Flight.Search.Roundtrip.Out", "App.Packages.FH.Flight.Search.Roundtrip.In")), TuplesKt.m122991a(WebViewConstants.FLIGHT_HOTEL_CAR, C41063f.m123530q(PackagesConstants.PACKAGES_FHC_FLIGHT_SEARCH_OUT, PackagesConstants.PACKAGES_FHC_FLIGHT_SEARCH_IN))).get(packageType);
        return (list == null || (str = (String) CollectionsKt.m123365x0(list, legNumber)) == null) ? "" : str;
    }

    private final String hisPageNameByPackageType(String packageType) {
        String str;
        List list = (List) C41077t.m123594n(TuplesKt.m122991a("FLIGHT_HOTEL", C41062e.m123518e("App.Packages.FH.Hotel.Infosite")), TuplesKt.m122991a(WebViewConstants.HOTEL_CAR, C41062e.m123518e(PackagesConstants.PACKAGES_HC_HIS)), TuplesKt.m122991a(WebViewConstants.FLIGHT_HOTEL_CAR, C41062e.m123518e(PackagesConstants.PACKAGES_FHC_HIS))).get(packageType);
        return (list == null || (str = (String) CollectionsKt.firstOrNull(list)) == null) ? PackagesConstants.PACKAGES_FC_CSR : str;
    }

    private final String hsrPageNameByPackageType(String packageType) {
        String str;
        List list = (List) C41077t.m123594n(TuplesKt.m122991a("FLIGHT_HOTEL", C41062e.m123518e(PackagesConstants.PACKAGES_FH_HSR)), TuplesKt.m122991a(WebViewConstants.HOTEL_CAR, C41062e.m123518e(PackagesConstants.PACKAGES_HC_HSR)), TuplesKt.m122991a(WebViewConstants.FLIGHT_HOTEL_CAR, C41062e.m123518e(PackagesConstants.PACKAGES_FHC_HSR))).get(packageType);
        return (list == null || (str = (String) CollectionsKt.firstOrNull(list)) == null) ? PackagesConstants.PACKAGES_FC_CSR : str;
    }

    @Override // com.expedia.packages.tracking.PackagesPageIdentityProvider
    @NotNull
    public UISPrimeData.PageIdentity getHISPageIdentity() {
        return new UISPrimeData.PageIdentity(30, "P", hisPageNameByPackageType(this.packagesSharedViewModel.getPackageType().getRawValue()));
    }

    @Override // com.expedia.packages.tracking.PackagesPageIdentityProvider
    @NotNull
    public UISPrimeData.PageIdentity getHSRPageIdentity() {
        return new UISPrimeData.PageIdentity(20, "P", hsrPageNameByPackageType(this.packagesSharedViewModel.getPackageType().getRawValue()));
    }

    @Override // com.expedia.flights.shared.tracking.FlightsPageIdentityProvider
    @NotNull
    public UISPrimeData.PageIdentity getRateDetailsPageIdentity() {
        return new UISPrimeData.PageIdentity(30, "P", PackagesConstants.PACKAGES_FH_UDP);
    }

    @Override // com.expedia.flights.shared.tracking.FlightsPageIdentityProvider
    @NotNull
    public UISPrimeData.PageIdentity getResultsPageIdentity(int legNumber) {
        return new UISPrimeData.PageIdentity(20, "P", getFlightPageNameByPackageType(this.packagesSharedViewModel.getPackageType().getRawValue(), legNumber));
    }

    @Override // com.expedia.flights.shared.tracking.FlightsPageIdentityProvider
    public void setTripType(@NotNull FlightSearchParams.TripType tripType) {
        PackagesPageIdentityProvider.DefaultImpls.setTripType(this, tripType);
    }
}
