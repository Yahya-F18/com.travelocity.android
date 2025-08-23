package com.expedia.packages.search.dagger;

import com.expedia.bookings.androidcommon.travelerselector.analytics.TravelerSelectorTracker;
import com.expedia.bookings.androidcommon.travelerselector.utils.TravelerSelectorFactory;
import com.expedia.bookings.androidcommon.travelerselector.utils.TravelerSelectorFactoryImpl;
import com.expedia.bookings.services.ISuggestionV4Services;
import com.expedia.legacy.search.p123vm.PackageSearchViewModel;
import com.expedia.legacy.tracking.PackageSearchClickStreamTracking;
import com.expedia.legacy.tracking.PackageSearchClickStreamTrackingImpl;
import com.expedia.legacy.tracking.PackageTravelerSelectorTracker;
import com.expedia.legacy.utils.PackagesSearchParamsHistoryUtil;
import com.expedia.packages.search.PackagesSuggestionV4ServicesImpl;
import com.expedia.packages.search.viewModel.PackagesSearchFragmentViewModel;
import com.expedia.packages.search.viewModel.PackagesSearchFragmentViewModelImpl;
import com.expedia.packages.shared.PackagesNavigationSource;
import com.expedia.packages.shared.PackagesSharedViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesSearchModule.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\r\u0010\u0010\u001a\u00020\u0003H\u0001¢\u0006\u0002\b\u0011J\r\u0010\u0012\u001a\u00020\u0013H\u0001¢\u0006\u0002\b\u0014J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u0017H\u0007J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u001aH\u0007J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\b\u001a\u00020\u001dH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/packages/search/dagger/PackagesSearchModule;", "", "pkgNavigationSource", "Lcom/expedia/packages/shared/PackagesNavigationSource;", "<init>", "(Lcom/expedia/packages/shared/PackagesNavigationSource;)V", "providePackageSuggestionV4Services", "Lcom/expedia/bookings/services/ISuggestionV4Services;", "impl", "Lcom/expedia/packages/search/PackagesSuggestionV4ServicesImpl;", "provideFragmentViewModel", "Lcom/expedia/packages/search/viewModel/PackagesSearchFragmentViewModel;", "packageSearchViewModel", "Lcom/expedia/legacy/search/vm/PackageSearchViewModel;", "pkgSharedViewModel", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "provideNavSource", "provideNavSource$packages_release", "providePackagesSearchParamsHistoryUtil", "Lcom/expedia/legacy/utils/PackagesSearchParamsHistoryUtil;", "providePackagesSearchParamsHistoryUtil$packages_release", "provideHotelTravelerSelectorFactory", "Lcom/expedia/bookings/androidcommon/travelerselector/utils/TravelerSelectorFactory;", "Lcom/expedia/bookings/androidcommon/travelerselector/utils/TravelerSelectorFactoryImpl;", "provideTravelerSelectorTracker", "Lcom/expedia/bookings/androidcommon/travelerselector/analytics/TravelerSelectorTracker;", "Lcom/expedia/legacy/tracking/PackageTravelerSelectorTracker;", "providePackageSearchClickStreamTracking", "Lcom/expedia/legacy/tracking/PackageSearchClickStreamTracking;", "Lcom/expedia/legacy/tracking/PackageSearchClickStreamTrackingImpl;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesSearchModule {
    public static final int $stable = 8;

    @NotNull
    private final PackagesNavigationSource pkgNavigationSource;

    public PackagesSearchModule(@NotNull PackagesNavigationSource pkgNavigationSource) {
        Intrinsics.checkNotNullParameter(pkgNavigationSource, "pkgNavigationSource");
        this.pkgNavigationSource = pkgNavigationSource;
    }

    @PackagesSearchScope
    @NotNull
    public final PackagesSearchFragmentViewModel provideFragmentViewModel(@NotNull PackageSearchViewModel packageSearchViewModel, @NotNull PackagesSharedViewModel pkgSharedViewModel) {
        Intrinsics.checkNotNullParameter(packageSearchViewModel, "packageSearchViewModel");
        Intrinsics.checkNotNullParameter(pkgSharedViewModel, "pkgSharedViewModel");
        return new PackagesSearchFragmentViewModelImpl(packageSearchViewModel, pkgSharedViewModel);
    }

    @PackagesSearchScope
    @NotNull
    public final TravelerSelectorFactory provideHotelTravelerSelectorFactory(@NotNull TravelerSelectorFactoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesSearchScope
    @NotNull
    /* renamed from: provideNavSource$packages_release, reason: from getter */
    public final PackagesNavigationSource getPkgNavigationSource() {
        return this.pkgNavigationSource;
    }

    @PackagesSearchScope
    @NotNull
    public final PackageSearchClickStreamTracking providePackageSearchClickStreamTracking(@NotNull PackageSearchClickStreamTrackingImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesSearchScope
    @NotNull
    public final ISuggestionV4Services providePackageSuggestionV4Services(@NotNull PackagesSuggestionV4ServicesImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesSearchScope
    @NotNull
    public final PackagesSearchParamsHistoryUtil providePackagesSearchParamsHistoryUtil$packages_release() {
        return PackagesSearchParamsHistoryUtil.INSTANCE;
    }

    @PackagesSearchScope
    @NotNull
    public final TravelerSelectorTracker provideTravelerSelectorTracker(@NotNull PackageTravelerSelectorTracker impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
