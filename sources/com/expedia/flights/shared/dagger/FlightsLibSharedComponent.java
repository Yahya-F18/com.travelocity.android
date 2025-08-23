package com.expedia.flights.shared.dagger;

import com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel;
import com.expedia.bookings.androidcommon.socialshare.NewGrowthViewModel;
import com.expedia.bookings.androidcommon.socialshare.data.ShareScreenState;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.flights.error.dagger.FlightsErrorComponent;
import com.expedia.flights.fdo.p115di.FlightDetailSideSheetComponent;
import com.expedia.flights.fdo.p115di.JourneySummaryDetailsComponent;
import com.expedia.flights.flightsInfoSite.p116di.FlightsInfoSiteComponent;
import com.expedia.flights.postAncillaryBooking.dagger.PostAncillaryMerchComponent;
import com.expedia.flights.pricedrop.dagger.PriceDropProtectionComponent;
import com.expedia.flights.rateDetails.dagger.FlightsRateDetailsComponent;
import com.expedia.flights.results.dagger.FlightsResultComponent;
import com.expedia.flights.results.flexSearch.dagger.FlexSearchComponent;
import com.expedia.flights.results.managedBanner.dagger.ManagedBannerComponent;
import com.expedia.flights.results.oneKeyLoyalty.dagger.OneKeyLoyaltyComponent;
import com.expedia.flights.results.priceInsights.dagger.PriceInsightsComponent;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import com.expedia.flights.shared.tracking.FlightsPageIdentityProvider;
import com.expedia.flights.sortAndFilter.dagger.FlightsSortAndFilterComponent;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: FlightsLibSharedComponent.kt */
@FlightsLibSharedScope
@Metadata(m122959d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001:\u00013J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH&¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH&¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H&¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H&¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H&¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H&¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H&¢\u0006\u0004\b-\u0010.J\u0015\u00101\u001a\b\u0012\u0004\u0012\u0002000/H'¢\u0006\u0004\b1\u00102¨\u00064"}, m122960d2 = {"Lcom/expedia/flights/shared/dagger/FlightsLibSharedComponent;", "", "Lcom/expedia/flights/results/oneKeyLoyalty/dagger/OneKeyLoyaltyComponent$Factory;", "oneKeyComponentFactory", "()Lcom/expedia/flights/results/oneKeyLoyalty/dagger/OneKeyLoyaltyComponent$Factory;", "Lcom/expedia/flights/results/managedBanner/dagger/ManagedBannerComponent$Factory;", "managedBannerFactory", "()Lcom/expedia/flights/results/managedBanner/dagger/ManagedBannerComponent$Factory;", "Lcom/expedia/flights/results/priceInsights/dagger/PriceInsightsComponent$Factory;", "priceInsightsComponentFactory", "()Lcom/expedia/flights/results/priceInsights/dagger/PriceInsightsComponent$Factory;", "Lcom/expedia/flights/results/dagger/FlightsResultComponent$Builder;", "flightsResultComponentBuilder", "()Lcom/expedia/flights/results/dagger/FlightsResultComponent$Builder;", "Lcom/expedia/flights/results/flexSearch/dagger/FlexSearchComponent$Builder;", "flexSearchComponentBuilder", "()Lcom/expedia/flights/results/flexSearch/dagger/FlexSearchComponent$Builder;", "Lcom/expedia/flights/postAncillaryBooking/dagger/PostAncillaryMerchComponent$Builder;", "postAncillaryMerchFragmentBuilder", "()Lcom/expedia/flights/postAncillaryBooking/dagger/PostAncillaryMerchComponent$Builder;", "Lcom/expedia/flights/sortAndFilter/dagger/FlightsSortAndFilterComponent$Builder;", "flightsSortAndFilterComponentBuilder", "()Lcom/expedia/flights/sortAndFilter/dagger/FlightsSortAndFilterComponent$Builder;", "Lcom/expedia/flights/pricedrop/dagger/PriceDropProtectionComponent$Builder;", "priceDropProtectionComponentBuilder", "()Lcom/expedia/flights/pricedrop/dagger/PriceDropProtectionComponent$Builder;", "Lcom/expedia/flights/rateDetails/dagger/FlightsRateDetailsComponent$Builder;", "flightsRateDetailsComponentBuilder", "()Lcom/expedia/flights/rateDetails/dagger/FlightsRateDetailsComponent$Builder;", "Lcom/expedia/flights/flightsInfoSite/di/FlightsInfoSiteComponent$Builder;", "flightsInfoSiteComponentBuilder", "()Lcom/expedia/flights/flightsInfoSite/di/FlightsInfoSiteComponent$Builder;", "Lcom/expedia/flights/fdo/di/FlightDetailSideSheetComponent$Builder;", "flightDetailSideSheetComponentBuilder", "()Lcom/expedia/flights/fdo/di/FlightDetailSideSheetComponent$Builder;", "Lcom/expedia/flights/fdo/di/JourneySummaryDetailsComponent$Builder;", "journeySummaryDetailsComponentBuilder", "()Lcom/expedia/flights/fdo/di/JourneySummaryDetailsComponent$Builder;", "Lcom/expedia/flights/error/dagger/FlightsErrorComponent$Builder;", "flightsErrorComponentBuilder", "()Lcom/expedia/flights/error/dagger/FlightsErrorComponent$Builder;", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "drawableFinder", "()Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "sharedViewModel", "()Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "Lvt3/b;", "", "provideFloatingLoaderSubject", "()Lvt3/b;", "Factory", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlightsLibSharedComponent {

    /* compiled from: FlightsLibSharedComponent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J<\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\u0014\b\u0001\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\b\b\u0001\u0010\f\u001a\u00020\rH&¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/flights/shared/dagger/FlightsLibSharedComponent$Factory;", "", "create", "Lcom/expedia/flights/shared/dagger/FlightsLibSharedComponent;", "sharedViewModel", "Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "pageIdentityProvider", "Lcom/expedia/flights/shared/tracking/FlightsPageIdentityProvider;", "growthShareViewModelBuilder", "Lkotlin/Function1;", "Lcom/expedia/bookings/androidcommon/socialshare/data/ShareScreenState;", "Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareViewModel;", "newGrowthViewModelBuilder", "Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Factory {
        @NotNull
        FlightsLibSharedComponent create(@NotNull FlightsSharedViewModel sharedViewModel, @NotNull FlightsPageIdentityProvider pageIdentityProvider, @NotNull Function1<? super ShareScreenState, ? extends GrowthShareViewModel> growthShareViewModelBuilder, @NotNull NewGrowthViewModel newGrowthViewModelBuilder);
    }

    @NotNull
    NamedDrawableFinder drawableFinder();

    @NotNull
    FlexSearchComponent.Builder flexSearchComponentBuilder();

    @NotNull
    FlightDetailSideSheetComponent.Builder flightDetailSideSheetComponentBuilder();

    @NotNull
    FlightsErrorComponent.Builder flightsErrorComponentBuilder();

    @NotNull
    FlightsInfoSiteComponent.Builder flightsInfoSiteComponentBuilder();

    @NotNull
    FlightsRateDetailsComponent.Builder flightsRateDetailsComponentBuilder();

    @NotNull
    FlightsResultComponent.Builder flightsResultComponentBuilder();

    @NotNull
    FlightsSortAndFilterComponent.Builder flightsSortAndFilterComponentBuilder();

    @NotNull
    JourneySummaryDetailsComponent.Builder journeySummaryDetailsComponentBuilder();

    @NotNull
    ManagedBannerComponent.Factory managedBannerFactory();

    @NotNull
    OneKeyLoyaltyComponent.Factory oneKeyComponentFactory();

    @NotNull
    PostAncillaryMerchComponent.Builder postAncillaryMerchFragmentBuilder();

    @NotNull
    PriceDropProtectionComponent.Builder priceDropProtectionComponentBuilder();

    @NotNull
    PriceInsightsComponent.Factory priceInsightsComponentFactory();

    @NotNull
    C78332b<Boolean> provideFloatingLoaderSubject();

    @NotNull
    FlightsSharedViewModel sharedViewModel();
}
