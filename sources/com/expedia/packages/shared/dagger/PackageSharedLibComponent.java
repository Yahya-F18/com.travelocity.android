package com.expedia.packages.shared.dagger;

import com.expedia.bookings.androidcommon.filters.viewmodel.FilterViewModel;
import com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel;
import com.expedia.bookings.androidcommon.utils.PhoneCallUtil;
import com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource;
import com.expedia.bookings.utils.navigation.ItinCheckoutUtil;
import com.expedia.hotels.searchresults.sortfilter.tracking.FilterTracker;
import com.expedia.hotels.utils.HotelSearchManager;
import com.expedia.legacy.tracking.PackagesSearchTracking;
import com.expedia.legacy.utils.PackagesWebViewNavUtils;
import com.expedia.packages.cars.results.dagger.PackagesCarResultsComponent;
import com.expedia.packages.checkout.dagger.PackagesCheckoutComponent;
import com.expedia.packages.error.dagger.PackagesErrorComponent;
import com.expedia.packages.hotels.details.PackagesHotelDetailFragmentComponent;
import com.expedia.packages.hotels.results.PackagesHotelFragmentComponent;
import com.expedia.packages.psr.dagger.PackagesSearchResultsFragmentComponent;
import com.expedia.packages.search.dagger.PackagesSearchComponent;
import com.expedia.packages.shared.PackagesSharedViewModel;
import com.expedia.packages.statemanagers.PackagesErrorDetails;
import com.expedia.packages.udp.dagger.PackagesUDPComponent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: PackageSharedLibComponent.kt */
@PackageSharedLibScope
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001:\u0001\u001eJ\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH'¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/packages/shared/dagger/PackageSharedLibComponent;", "", "Lcom/expedia/packages/hotels/results/PackagesHotelFragmentComponent$Builder;", "packagesHotelFragmentComponentBuilder", "()Lcom/expedia/packages/hotels/results/PackagesHotelFragmentComponent$Builder;", "Lcom/expedia/packages/hotels/details/PackagesHotelDetailFragmentComponent$Builder;", "packagesHotelDetailFragmentComponentBuilder", "()Lcom/expedia/packages/hotels/details/PackagesHotelDetailFragmentComponent$Builder;", "Lcom/expedia/packages/checkout/dagger/PackagesCheckoutComponent$Builder;", "packagesCheckoutComponentBuilder", "()Lcom/expedia/packages/checkout/dagger/PackagesCheckoutComponent$Builder;", "Lcom/expedia/packages/udp/dagger/PackagesUDPComponent$Builder;", "packagesUDPComponentBuilder", "()Lcom/expedia/packages/udp/dagger/PackagesUDPComponent$Builder;", "Lcom/expedia/packages/error/dagger/PackagesErrorComponent$Builder;", "packagesErrorComponentBuilder", "()Lcom/expedia/packages/error/dagger/PackagesErrorComponent$Builder;", "Lcom/expedia/packages/search/dagger/PackagesSearchComponent$Builder;", "packagesSearchComponentBuilder", "()Lcom/expedia/packages/search/dagger/PackagesSearchComponent$Builder;", "Lcom/expedia/packages/psr/dagger/PackagesSearchResultsFragmentComponent$Builder;", "packagesSearchResultsFragmentComponentBuilder", "()Lcom/expedia/packages/psr/dagger/PackagesSearchResultsFragmentComponent$Builder;", "Lcom/expedia/packages/cars/results/dagger/PackagesCarResultsComponent$Builder;", "packagesCarResultsComponentBuilder", "()Lcom/expedia/packages/cars/results/dagger/PackagesCarResultsComponent$Builder;", "Lvt3/b;", "", "floatingLoaderSubject", "()Lvt3/b;", "Builder", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface PackageSharedLibComponent {

    /* compiled from: PackageSharedLibComponent.kt */
    @Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001Jv\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\u0010\u001a\u00020\u00112\b\b\u0001\u0010\u0012\u001a\u00020\u00132\b\b\u0001\u0010\u0014\u001a\u00020\u00152\b\b\u0001\u0010\u0016\u001a\u00020\u00172\b\b\u0001\u0010\u0018\u001a\u00020\u0019H&¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/packages/shared/dagger/PackageSharedLibComponent$Builder;", "", "create", "Lcom/expedia/packages/shared/dagger/PackageSharedLibComponent;", "packageTracking", "Lcom/expedia/legacy/tracking/PackagesSearchTracking;", "growthShareViewModel", "Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareViewModel;", "webViewConfirmationUtilsSource", "Lcom/expedia/bookings/androidcommon/utils/WebViewConfirmationUtilsSource;", "filterTracker", "Lcom/expedia/hotels/searchresults/sortfilter/tracking/FilterTracker;", "pkgSharedViewModel", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "packagesWebViewNavUtils", "Lcom/expedia/legacy/utils/PackagesWebViewNavUtils;", "filterViewModel", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterViewModel;", "hotelSearchManager", "Lcom/expedia/hotels/utils/HotelSearchManager;", "packageErrorDetails", "Lcom/expedia/packages/statemanagers/PackagesErrorDetails;", "phoneCallUtil", "Lcom/expedia/bookings/androidcommon/utils/PhoneCallUtil;", "itinCheckoutUtil", "Lcom/expedia/bookings/utils/navigation/ItinCheckoutUtil;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Builder {
        @NotNull
        PackageSharedLibComponent create(@NotNull PackagesSearchTracking packageTracking, @NotNull GrowthShareViewModel growthShareViewModel, @NotNull WebViewConfirmationUtilsSource webViewConfirmationUtilsSource, @NotNull FilterTracker filterTracker, @NotNull PackagesSharedViewModel pkgSharedViewModel, @NotNull PackagesWebViewNavUtils packagesWebViewNavUtils, @NotNull FilterViewModel filterViewModel, @NotNull HotelSearchManager hotelSearchManager, @NotNull PackagesErrorDetails packageErrorDetails, @NotNull PhoneCallUtil phoneCallUtil, @NotNull ItinCheckoutUtil itinCheckoutUtil);
    }

    @NotNull
    C78332b<Boolean> floatingLoaderSubject();

    @NotNull
    PackagesCarResultsComponent.Builder packagesCarResultsComponentBuilder();

    @NotNull
    PackagesCheckoutComponent.Builder packagesCheckoutComponentBuilder();

    @NotNull
    PackagesErrorComponent.Builder packagesErrorComponentBuilder();

    @NotNull
    PackagesHotelDetailFragmentComponent.Builder packagesHotelDetailFragmentComponentBuilder();

    @NotNull
    PackagesHotelFragmentComponent.Builder packagesHotelFragmentComponentBuilder();

    @NotNull
    PackagesSearchComponent.Builder packagesSearchComponentBuilder();

    @NotNull
    PackagesSearchResultsFragmentComponent.Builder packagesSearchResultsFragmentComponentBuilder();

    @NotNull
    PackagesUDPComponent.Builder packagesUDPComponentBuilder();
}
