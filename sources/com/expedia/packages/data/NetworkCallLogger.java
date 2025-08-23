package com.expedia.packages.data;

import com.expedia.bookings.apollographql.PropertySearchQuery;
import com.expedia.productdetails.presentation.ProductDetailsIdentifiers;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesConstants.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0011\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\b¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/packages/data/NetworkCallLogger;", "", "<init>", "()V", "packagesDynamicHSRCalls", "", "", "getPackagesDynamicHSRCalls", "()Ljava/util/List;", "packagesDynamicCSRCalls", "getPackagesDynamicCSRCalls", "packagesDynamicPDPCalls", "getPackagesDynamicPDPCalls", "packagesDynamicFlightsCalls", "getPackagesDynamicFlightsCalls", "packagesDynamicUDPCalls", "getPackagesDynamicUDPCalls", "packagesPreBundleSRPCalls", "getPackagesPreBundleSRPCalls", "packagesPreBundleUDPCalls", "getPackagesPreBundleUDPCalls", "dynamicPBCommonCalls", "getDynamicPBCommonCalls", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class NetworkCallLogger {

    @NotNull
    public static final NetworkCallLogger INSTANCE = new NetworkCallLogger();

    @NotNull
    private static final List<String> packagesDynamicHSRCalls = C41063f.m123530q(PropertySearchQuery.OPERATION_NAME, "PropertySearchUniversalFiltersQuery", "PropertySearchMap", "prepareCheckoutBySessionId");

    @NotNull
    private static final List<String> packagesDynamicCSRCalls = C41063f.m123530q("carsSearch", "carsSearchResults", "carsSearchListing");

    @NotNull
    private static final List<String> packagesDynamicPDPCalls = C41063f.m123530q(ProductDetailsIdentifiers.TEST_TAG_PROPERTY_CONTENT, "PropertySummary", "PropertyOffers", "androidPackageSearchSelectPackages", "androidPropertyOffersPropertyInfo");

    @NotNull
    private static final List<String> packagesDynamicFlightsCalls = C41063f.m123530q("androidFlightsResultsFlightsSearch", "androidFlightsUniversalSortAndFilterResult");

    @NotNull
    private static final List<String> packagesDynamicUDPCalls = C41063f.m123530q("packageDetails", "androidPackagesShoppingPathPrimers", "PackagesUdpMessagingCard", "ProductShoppingCrossSellDetails");

    @NotNull
    private static final List<String> packagesPreBundleSRPCalls = C41063f.m123530q("packageSearchResults", "PackageSearchSortAndFilter");

    @NotNull
    private static final List<String> packagesPreBundleUDPCalls = C41063f.m123530q("PackageDetailsPrimers", "FlightsProductCard", "LodgingProductCard", "PackagePriceSummary", "prebundlePlacardNotificationQuery");

    @NotNull
    private static final List<String> dynamicPBCommonCalls = C41063f.m123530q("prepareCheckout", "androidPackageSearchSelectPackages", "androidPackagesSelectProducts", "PackagesAddProduct");
    public static final int $stable = 8;

    private NetworkCallLogger() {
    }

    @NotNull
    public final List<String> getDynamicPBCommonCalls() {
        return dynamicPBCommonCalls;
    }

    @NotNull
    public final List<String> getPackagesDynamicCSRCalls() {
        return packagesDynamicCSRCalls;
    }

    @NotNull
    public final List<String> getPackagesDynamicFlightsCalls() {
        return packagesDynamicFlightsCalls;
    }

    @NotNull
    public final List<String> getPackagesDynamicHSRCalls() {
        return packagesDynamicHSRCalls;
    }

    @NotNull
    public final List<String> getPackagesDynamicPDPCalls() {
        return packagesDynamicPDPCalls;
    }

    @NotNull
    public final List<String> getPackagesDynamicUDPCalls() {
        return packagesDynamicUDPCalls;
    }

    @NotNull
    public final List<String> getPackagesPreBundleSRPCalls() {
        return packagesPreBundleSRPCalls;
    }

    @NotNull
    public final List<String> getPackagesPreBundleUDPCalls() {
        return packagesPreBundleUDPCalls;
    }
}
