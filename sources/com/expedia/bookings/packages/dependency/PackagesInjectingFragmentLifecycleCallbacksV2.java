package com.expedia.bookings.packages.dependency;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.navigation.fragment.NavHostFragment;
import com.expedia.bookings.androidcommon.error.ErrorFragment;
import com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment;
import com.expedia.bookings.dagger.AppComponent;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.fdo.FlightDetailSideSheetFragment;
import com.expedia.flights.fdo.JourneySummaryDetailsFragment;
import com.expedia.flights.fdo.p115di.JourneySummaryDetailsModule;
import com.expedia.flights.rateDetails.bag.FlightsBagsSelectionFragment;
import com.expedia.flights.rateDetails.seatMap.FlightsSeatMapFragment;
import com.expedia.flights.results.FlightResultsFragment;
import com.expedia.flights.results.oneKeyLoyalty.dagger.OneKeyLoyaltyModule;
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import com.expedia.flights.shared.dagger.FlightsLibSharedComponent;
import com.expedia.hotels.infosite.etp.ETPBottomSheetFragment;
import com.expedia.packages.cars.results.dagger.PackagesCarResultsModule;
import com.expedia.packages.cars.results.view.PackagesCarResultsFragment;
import com.expedia.packages.checkout.PackagesWebCheckoutFragment;
import com.expedia.packages.checkout.dagger.PackagesCheckoutModule;
import com.expedia.packages.error.dagger.PackagesErrorModule;
import com.expedia.packages.hotels.details.PackagesHotelDetailFragmentModule;
import com.expedia.packages.hotels.details.PackagesHotelDetailsFragment;
import com.expedia.packages.hotels.results.PackagesHotelFragmentModule;
import com.expedia.packages.hotels.results.PackagesHotelResultsFragment;
import com.expedia.packages.psr.dagger.PackagesSearchResultsFragmentModule;
import com.expedia.packages.psr.search.view.PackagesSearchResultsFragment;
import com.expedia.packages.search.dagger.PackagesSearchComponent;
import com.expedia.packages.search.dagger.PackagesSearchModule;
import com.expedia.packages.search.view.PackagesSearchFragment;
import com.expedia.packages.shared.PackagesSharedViewModel;
import com.expedia.packages.shared.dagger.PackageSharedLibComponent;
import com.expedia.packages.udp.PackagesUDPFragment;
import com.expedia.packages.udp.dagger.PackagesUDPComponent;
import com.expedia.packages.udp.dagger.PackagesUDPModule;
import com.expedia.packages.udp.priceSummary.PackagesPriceSummaryFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesInjectingFragmentLifecycleCallbacksV2.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/packages/dependency/PackagesInjectingFragmentLifecycleCallbacksV2;", "Landroidx/fragment/app/FragmentManager$l;", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "pkgSharedViewModel", "Lcom/expedia/packages/shared/dagger/PackageSharedLibComponent;", "pkgSharedComponent", "Lcom/expedia/flights/shared/dagger/FlightsLibSharedComponent;", "flightsLibSharedComponent", "Lcom/expedia/bookings/dagger/AppComponent;", "appComponent", "<init>", "(Lcom/expedia/packages/shared/PackagesSharedViewModel;Lcom/expedia/packages/shared/dagger/PackageSharedLibComponent;Lcom/expedia/flights/shared/dagger/FlightsLibSharedComponent;Lcom/expedia/bookings/dagger/AppComponent;)V", "Lcom/expedia/flights/results/oneKeyLoyalty/presentation/view/OneKeyLoyaltyFragment;", "fragment", "", "injectOneKeyLoyaltyFragment", "(Lcom/expedia/flights/results/oneKeyLoyalty/presentation/view/OneKeyLoyaltyFragment;)V", "Landroidx/fragment/app/FragmentManager;", "fm", "Landroidx/fragment/app/Fragment;", PhoneLaunchActivity.TAG, "Landroid/content/Context;", "context", "onFragmentPreAttached", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;Landroid/content/Context;)V", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "Lcom/expedia/packages/shared/dagger/PackageSharedLibComponent;", "Lcom/expedia/flights/shared/dagger/FlightsLibSharedComponent;", "Lcom/expedia/bookings/dagger/AppComponent;", "Lcom/expedia/packages/udp/dagger/PackagesUDPComponent;", "cachedPackagesUDPComponent", "Lcom/expedia/packages/udp/dagger/PackagesUDPComponent;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PackagesInjectingFragmentLifecycleCallbacksV2 extends FragmentManager.AbstractC3984l {
    public static final int $stable = 8;

    @NotNull
    private final AppComponent appComponent;
    private PackagesUDPComponent cachedPackagesUDPComponent;

    @NotNull
    private final FlightsLibSharedComponent flightsLibSharedComponent;

    @NotNull
    private final PackageSharedLibComponent pkgSharedComponent;

    @NotNull
    private final PackagesSharedViewModel pkgSharedViewModel;

    public PackagesInjectingFragmentLifecycleCallbacksV2(@NotNull PackagesSharedViewModel pkgSharedViewModel, @NotNull PackageSharedLibComponent pkgSharedComponent, @NotNull FlightsLibSharedComponent flightsLibSharedComponent, @NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(pkgSharedViewModel, "pkgSharedViewModel");
        Intrinsics.checkNotNullParameter(pkgSharedComponent, "pkgSharedComponent");
        Intrinsics.checkNotNullParameter(flightsLibSharedComponent, "flightsLibSharedComponent");
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        this.pkgSharedViewModel = pkgSharedViewModel;
        this.pkgSharedComponent = pkgSharedComponent;
        this.flightsLibSharedComponent = flightsLibSharedComponent;
        this.appComponent = appComponent;
    }

    private final void injectOneKeyLoyaltyFragment(OneKeyLoyaltyFragment fragment) {
        this.flightsLibSharedComponent.oneKeyComponentFactory().create(new OneKeyLoyaltyModule()).inject(fragment);
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
    public void onFragmentPreAttached(@NotNull FragmentManager fm4, @NotNull Fragment f14, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(fm4, "fm");
        Intrinsics.checkNotNullParameter(f14, "f");
        Intrinsics.checkNotNullParameter(context, "context");
        super.onFragmentPreAttached(fm4, f14, context);
        if (f14 instanceof OneKeyLoyaltyFragment) {
            injectOneKeyLoyaltyFragment((OneKeyLoyaltyFragment) f14);
            return;
        }
        PackagesUDPComponent packagesUDPComponent = null;
        if (f14 instanceof PackagesHotelResultsFragment) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            this.pkgSharedComponent.packagesHotelFragmentComponentBuilder().packagesHotelFragmentModule(new PackagesHotelFragmentModule(new PackagesNavigationProvider(applicationContext, NavHostFragment.INSTANCE.m22033c(f14), this.pkgSharedViewModel, null))).build().inject((PackagesHotelResultsFragment) f14);
            return;
        }
        if (f14 instanceof PackagesHotelDetailsFragment) {
            Context applicationContext2 = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
            this.pkgSharedComponent.packagesHotelDetailFragmentComponentBuilder().packagesHotelDetailFragmentModule(new PackagesHotelDetailFragmentModule(new PackagesNavigationProvider(applicationContext2, NavHostFragment.INSTANCE.m22033c(f14), this.pkgSharedViewModel, this.pkgSharedComponent.floatingLoaderSubject()))).build().inject((PackagesHotelDetailsFragment) f14);
            return;
        }
        if (f14 instanceof PackagesSearchFragment) {
            PackagesSearchComponent.Builder builderPackagesSearchComponentBuilder = this.pkgSharedComponent.packagesSearchComponentBuilder();
            Context applicationContext3 = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext3, "getApplicationContext(...)");
            builderPackagesSearchComponentBuilder.packagesSearchModule(new PackagesSearchModule(new PackagesNavigationProvider(applicationContext3, NavHostFragment.INSTANCE.m22033c(f14), this.pkgSharedViewModel, null))).build().inject((PackagesSearchFragment) f14);
            return;
        }
        if (f14 instanceof FlightResultsFragment) {
            this.flightsLibSharedComponent.flightsResultComponentBuilder().build().inject((FlightResultsFragment) f14);
            return;
        }
        if (f14 instanceof SortAndFilterFragment) {
            this.flightsLibSharedComponent.flightsSortAndFilterComponentBuilder().build().inject((SortAndFilterFragment) f14);
            return;
        }
        if (f14 instanceof FlightDetailSideSheetFragment) {
            this.flightsLibSharedComponent.flightDetailSideSheetComponentBuilder().build().inject((FlightDetailSideSheetFragment) f14);
            return;
        }
        if (f14 instanceof ErrorFragment) {
            this.pkgSharedComponent.packagesErrorComponentBuilder().packagesErrorModule(new PackagesErrorModule()).build().inject((ErrorFragment) f14);
            return;
        }
        if (f14 instanceof JourneySummaryDetailsFragment) {
            this.flightsLibSharedComponent.journeySummaryDetailsComponentBuilder().journeySummaryDetailsModule(new JourneySummaryDetailsModule()).build().inject((JourneySummaryDetailsFragment) f14);
            return;
        }
        if (f14 instanceof PackagesUDPFragment) {
            Context applicationContext4 = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext4, "getApplicationContext(...)");
            PackagesUDPComponent packagesUDPComponentBuild = this.pkgSharedComponent.packagesUDPComponentBuilder().packagesUDPModule(new PackagesUDPModule(new PackagesNavigationProvider(applicationContext4, NavHostFragment.INSTANCE.m22033c(f14), this.pkgSharedViewModel, null))).build();
            this.cachedPackagesUDPComponent = packagesUDPComponentBuild;
            if (packagesUDPComponentBuild == null) {
                Intrinsics.m123828w("cachedPackagesUDPComponent");
            } else {
                packagesUDPComponent = packagesUDPComponentBuild;
            }
            packagesUDPComponent.inject((PackagesUDPFragment) f14);
            return;
        }
        if (f14 instanceof PackagesPriceSummaryFragment) {
            PackagesUDPComponent packagesUDPComponent2 = this.cachedPackagesUDPComponent;
            if (packagesUDPComponent2 == null) {
                Intrinsics.m123828w("cachedPackagesUDPComponent");
            } else {
                packagesUDPComponent = packagesUDPComponent2;
            }
            packagesUDPComponent.inject((PackagesPriceSummaryFragment) f14);
            return;
        }
        if (f14 instanceof PackagesWebCheckoutFragment) {
            Context applicationContext5 = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext5, "getApplicationContext(...)");
            this.pkgSharedComponent.packagesCheckoutComponentBuilder().packagesCheckoutModule(new PackagesCheckoutModule(new PackagesNavigationProvider(applicationContext5, NavHostFragment.INSTANCE.m22033c(f14), this.pkgSharedViewModel, null))).build().inject((PackagesWebCheckoutFragment) f14);
            return;
        }
        if (f14 instanceof ETPBottomSheetFragment) {
            this.appComponent.inject((ETPBottomSheetFragment) f14);
            return;
        }
        if (f14 instanceof PackagesSearchResultsFragment) {
            Context applicationContext6 = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext6, "getApplicationContext(...)");
            this.pkgSharedComponent.packagesSearchResultsFragmentComponentBuilder().packagesSearchResultsFragmentModule(new PackagesSearchResultsFragmentModule(new PackagesNavigationProvider(applicationContext6, NavHostFragment.INSTANCE.m22033c(f14), this.pkgSharedViewModel, null))).build().inject((PackagesSearchResultsFragment) f14);
            return;
        }
        if (f14 instanceof FlightsSeatMapFragment) {
            PackagesUDPComponent packagesUDPComponent3 = this.cachedPackagesUDPComponent;
            if (packagesUDPComponent3 == null) {
                Intrinsics.m123828w("cachedPackagesUDPComponent");
            } else {
                packagesUDPComponent = packagesUDPComponent3;
            }
            packagesUDPComponent.flightsSeatMapComponent().create(f14).inject((FlightsSeatMapFragment) f14);
            return;
        }
        if (f14 instanceof FlightsBagsSelectionFragment) {
            PackagesUDPComponent packagesUDPComponent4 = this.cachedPackagesUDPComponent;
            if (packagesUDPComponent4 == null) {
                Intrinsics.m123828w("cachedPackagesUDPComponent");
            } else {
                packagesUDPComponent = packagesUDPComponent4;
            }
            packagesUDPComponent.flightsBagSelectionComponent().create(f14).inject((FlightsBagsSelectionFragment) f14);
            return;
        }
        if (f14 instanceof PackagesCarResultsFragment) {
            Context applicationContext7 = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext7, "getApplicationContext(...)");
            this.pkgSharedComponent.packagesCarResultsComponentBuilder().packagesCarResultsModule(new PackagesCarResultsModule(new PackagesNavigationProvider(applicationContext7, NavHostFragment.INSTANCE.m22033c(f14), this.pkgSharedViewModel, null))).build().inject((PackagesCarResultsFragment) f14);
        }
    }
}
