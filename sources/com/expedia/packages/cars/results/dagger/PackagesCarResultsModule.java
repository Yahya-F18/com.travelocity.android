package com.expedia.packages.cars.results.dagger;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.services.Rx3ApolloSource;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphqlClient;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.cars.analytics.CarsTracking;
import com.expedia.cars.common.ReqResponseLoggingManager;
import com.expedia.cars.domain.CarSearchResultsQueryUseCase;
import com.expedia.cars.network.search.CarsSearchRepository;
import com.expedia.cars.shared.CarSearchResultsSharedViewModel;
import com.expedia.cars.shared.CarSearchResultsSharedViewModelImpl;
import com.expedia.cars.sortAndFilter.tracking.CarsSortAndFilterTracking;
import com.expedia.cars.telemetry.CarsTelemetryLogger;
import com.expedia.cars.telemetry.CarsTelemetryLoggerImpl;
import com.expedia.packages.cars.results.tracking.PackagesCarPageIdentityProvider;
import com.expedia.packages.cars.results.tracking.PackagesCarPageIdentityProviderImpl;
import com.expedia.packages.cars.results.tracking.PackagesCarsExtensionProviderImpl;
import com.expedia.packages.cars.results.tracking.PackagesCarsTracking;
import com.expedia.packages.cars.results.tracking.PackagesReqResponseLoggingManager;
import com.expedia.packages.cars.sortAndFilter.tracking.PackagesCarsSortAndFilterTrackingImpl;
import com.expedia.packages.network.cars.PackagesCarsSearchRepositoryImpl;
import com.expedia.packages.network.changeSelectedProduct.MishopUIChangeSelectedProductNetworkDataSource;
import com.expedia.packages.network.changeSelectedProduct.MishopUIChangeSelectedProductRepository;
import com.expedia.packages.network.changeSelectedProduct.MishopUIChangeSelectedProductRepositoryImpl;
import com.expedia.packages.network.checkout.PackagesPrepareCheckoutNetworkDataSource;
import com.expedia.packages.network.checkout.PackagesPrepareCheckoutRepository;
import com.expedia.packages.network.checkout.PackagesPrepareCheckoutRepositoryImpl;
import com.expedia.packages.psr.common.tracking.PackageSearchResultsPageLoadOmnitureTracking;
import com.expedia.packages.psr.common.tracking.PackageSearchResultsPageLoadOmnitureTrackingImpl;
import com.expedia.packages.shared.PackagesNavigationSource;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import la.C43325c;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;
import ut3.C76443a;
import vs3.C78305b;
import ws3.AbstractC80857y;

/* compiled from: PackagesCarResultsModule.kt */
@Metadata(m122959d1 = {"\u0000ò\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJG\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJU\u0010,\u001a\u00020+2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u001a2$\b\u0001\u0010)\u001a\u001e\u0012\u0004\u0012\u00020&\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020(\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010'0%2\u0006\u0010*\u001a\u00020\u001dH\u0007¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020/2\u0006\u0010.\u001a\u00020+H\u0007¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\u00162\u0006\u0010\t\u001a\u000202H\u0007¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u00020\u00142\u0006\u0010\t\u001a\u000205H\u0007¢\u0006\u0004\b6\u00107J\u0017\u0010:\u001a\u0002092\u0006\u0010\t\u001a\u000208H\u0007¢\u0006\u0004\b:\u0010;J\u0017\u0010?\u001a\u00020>2\u0006\u0010=\u001a\u00020<H\u0007¢\u0006\u0004\b?\u0010@J\u0017\u0010C\u001a\u00020B2\u0006\u0010\t\u001a\u00020AH\u0007¢\u0006\u0004\bC\u0010DJ\u000f\u0010F\u001a\u00020EH\u0007¢\u0006\u0004\bF\u0010GJ\u001f\u0010N\u001a\u00020K2\u0006\u0010I\u001a\u00020H2\u0006\u0010J\u001a\u00020\"H\u0001¢\u0006\u0004\bL\u0010MJ\u0017\u0010Q\u001a\u00020P2\u0006\u0010O\u001a\u00020KH\u0007¢\u0006\u0004\bQ\u0010RJ'\u0010V\u001a\u00020U2\u0006\u0010!\u001a\u00020H2\u0006\u0010T\u001a\u00020S2\u0006\u0010J\u001a\u00020\"H\u0007¢\u0006\u0004\bV\u0010WJ\u0017\u0010Y\u001a\u00020X2\u0006\u0010O\u001a\u00020UH\u0007¢\u0006\u0004\bY\u0010ZR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010[¨\u0006\\"}, m122960d2 = {"Lcom/expedia/packages/cars/results/dagger/PackagesCarResultsModule;", "", "Lcom/expedia/packages/shared/PackagesNavigationSource;", "navSource", "<init>", "(Lcom/expedia/packages/shared/PackagesNavigationSource;)V", "providePackagesNavigationSource", "()Lcom/expedia/packages/shared/PackagesNavigationSource;", "Lcom/expedia/packages/cars/results/tracking/PackagesCarsExtensionProviderImpl;", "impl", "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "provideExtensionProvider", "(Lcom/expedia/packages/cars/results/tracking/PackagesCarsExtensionProviderImpl;)Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "Lcom/expedia/analytics/legacy/AppAnalytics;", "appAnalytics", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "uisPrimeTracking", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "parentViewProvider", "extensionProvider", "Lcom/expedia/packages/cars/results/tracking/PackagesCarPageIdentityProvider;", "packagesCarsPageIdentityProvider", "Lcom/expedia/packages/psr/common/tracking/PackageSearchResultsPageLoadOmnitureTracking;", "pageLoadOmnitureTracking", "Ltz2/v;", "clickstreamTracking", "Lcom/expedia/cars/analytics/CarsTracking;", "providePackagesCarsTracking", "(Lcom/expedia/analytics/legacy/AppAnalytics;Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;Lcom/expedia/packages/cars/results/tracking/PackagesCarPageIdentityProvider;Lcom/expedia/packages/psr/common/tracking/PackageSearchResultsPageLoadOmnitureTracking;Ltz2/v;)Lcom/expedia/cars/analytics/CarsTracking;", "Lcom/expedia/cars/common/ReqResponseLoggingManager;", "provideReqResponseLoggingManager", "()Lcom/expedia/cars/common/ReqResponseLoggingManager;", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "apolloClient", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "carsTracking", "", "Lcom/expedia/analytics/tracking/uisPrime/Component;", "", "", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "reqResponseLoggingManager", "Lcom/expedia/cars/network/search/CarsSearchRepository;", "providePackagesCarsSearchRepository", "(Lcom/expedia/bookings/services/graphql/GraphqlClient;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lcom/expedia/cars/analytics/CarsTracking;Ljava/util/Map;Lcom/expedia/cars/common/ReqResponseLoggingManager;)Lcom/expedia/cars/network/search/CarsSearchRepository;", "carsSearchRepository", "Lcom/expedia/cars/domain/CarSearchResultsQueryUseCase;", "provideCarSearchResultsQueryUseCase", "(Lcom/expedia/cars/network/search/CarsSearchRepository;)Lcom/expedia/cars/domain/CarSearchResultsQueryUseCase;", "Lcom/expedia/packages/psr/common/tracking/PackageSearchResultsPageLoadOmnitureTrackingImpl;", "providePageLoadOmnitureTracking", "(Lcom/expedia/packages/psr/common/tracking/PackageSearchResultsPageLoadOmnitureTrackingImpl;)Lcom/expedia/packages/psr/common/tracking/PackageSearchResultsPageLoadOmnitureTracking;", "Lcom/expedia/packages/cars/results/tracking/PackagesCarPageIdentityProviderImpl;", "providePackagesCarPageIdentityProvider", "(Lcom/expedia/packages/cars/results/tracking/PackagesCarPageIdentityProviderImpl;)Lcom/expedia/packages/cars/results/tracking/PackagesCarPageIdentityProvider;", "Lcom/expedia/packages/cars/sortAndFilter/tracking/PackagesCarsSortAndFilterTrackingImpl;", "Lcom/expedia/cars/sortAndFilter/tracking/CarsSortAndFilterTracking;", "providePackagesCarsSortAndFilterTracking", "(Lcom/expedia/packages/cars/sortAndFilter/tracking/PackagesCarsSortAndFilterTrackingImpl;)Lcom/expedia/cars/sortAndFilter/tracking/CarsSortAndFilterTracking;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/cars/shared/CarSearchResultsSharedViewModel;", "provideCarSearchResultsSharedViewModel", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)Lcom/expedia/cars/shared/CarSearchResultsSharedViewModel;", "Lcom/expedia/cars/telemetry/CarsTelemetryLoggerImpl;", "Lcom/expedia/cars/telemetry/CarsTelemetryLogger;", "providePackageCarTelemetry", "(Lcom/expedia/cars/telemetry/CarsTelemetryLoggerImpl;)Lcom/expedia/cars/telemetry/CarsTelemetryLogger;", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "providePageUsableData", "()Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "Lla/c;", "client", "contextInput", "Lcom/expedia/packages/network/changeSelectedProduct/MishopUIChangeSelectedProductNetworkDataSource;", "providePackagesChangeSelectedProductNetworkDataSource$packages_release", "(Lla/c;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)Lcom/expedia/packages/network/changeSelectedProduct/MishopUIChangeSelectedProductNetworkDataSource;", "providePackagesChangeSelectedProductNetworkDataSource", "networkDataSource", "Lcom/expedia/packages/network/changeSelectedProduct/MishopUIChangeSelectedProductRepository;", "provideChangeSelectedProductRepository", "(Lcom/expedia/packages/network/changeSelectedProduct/MishopUIChangeSelectedProductNetworkDataSource;)Lcom/expedia/packages/network/changeSelectedProduct/MishopUIChangeSelectedProductRepository;", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "rx3ApolloSource", "Lcom/expedia/packages/network/checkout/PackagesPrepareCheckoutNetworkDataSource;", "providePackagesPrepareCheckoutNetworkDataSource", "(Lla/c;Lcom/expedia/bookings/services/Rx3ApolloSource;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)Lcom/expedia/packages/network/checkout/PackagesPrepareCheckoutNetworkDataSource;", "Lcom/expedia/packages/network/checkout/PackagesPrepareCheckoutRepository;", "providePackagesPrepareCheckoutRepository", "(Lcom/expedia/packages/network/checkout/PackagesPrepareCheckoutNetworkDataSource;)Lcom/expedia/packages/network/checkout/PackagesPrepareCheckoutRepository;", "Lcom/expedia/packages/shared/PackagesNavigationSource;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesCarResultsModule {
    public static final int $stable = 8;

    @NotNull
    private final PackagesNavigationSource navSource;

    public PackagesCarResultsModule(@NotNull PackagesNavigationSource navSource) {
        Intrinsics.checkNotNullParameter(navSource, "navSource");
        this.navSource = navSource;
    }

    @PackagesCarScope
    @NotNull
    public final CarSearchResultsQueryUseCase provideCarSearchResultsQueryUseCase(@NotNull CarsSearchRepository carsSearchRepository) {
        Intrinsics.checkNotNullParameter(carsSearchRepository, "carsSearchRepository");
        return new CarSearchResultsQueryUseCase(carsSearchRepository);
    }

    @PackagesCarScope
    @NotNull
    public final CarSearchResultsSharedViewModel provideCarSearchResultsSharedViewModel(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        return new CarSearchResultsSharedViewModelImpl(tnLEvaluator);
    }

    @PackagesCarScope
    @NotNull
    public final MishopUIChangeSelectedProductRepository provideChangeSelectedProductRepository(@NotNull MishopUIChangeSelectedProductNetworkDataSource networkDataSource) {
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        return new MishopUIChangeSelectedProductRepositoryImpl(networkDataSource);
    }

    @PackagesCarScope
    @NotNull
    public final ExtensionProvider provideExtensionProvider(@NotNull PackagesCarsExtensionProviderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesCarScope
    @NotNull
    public final CarsTelemetryLogger providePackageCarTelemetry(@NotNull CarsTelemetryLoggerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesCarScope
    @NotNull
    public final PackagesCarPageIdentityProvider providePackagesCarPageIdentityProvider(@NotNull PackagesCarPageIdentityProviderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesCarScope
    @NotNull
    public final CarsSearchRepository providePackagesCarsSearchRepository(@NotNull GraphqlClient apolloClient, @NotNull BexApiContextInputProvider contextInputProvider, @NotNull CarsTracking carsTracking, @NotNull Map<Component, Map<String, Object>> extensions, @NotNull ReqResponseLoggingManager reqResponseLoggingManager) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(carsTracking, "carsTracking");
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        Intrinsics.checkNotNullParameter(reqResponseLoggingManager, "reqResponseLoggingManager");
        return new PackagesCarsSearchRepositoryImpl(apolloClient, contextInputProvider, carsTracking, extensions, reqResponseLoggingManager);
    }

    @PackagesCarScope
    @NotNull
    public final CarsSortAndFilterTracking providePackagesCarsSortAndFilterTracking(@NotNull PackagesCarsSortAndFilterTrackingImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesCarScope
    @NotNull
    public final CarsTracking providePackagesCarsTracking(@NotNull AppAnalytics appAnalytics, @NotNull UISPrimeTracking uisPrimeTracking, @NotNull ParentViewProvider parentViewProvider, @NotNull ExtensionProvider extensionProvider, @NotNull PackagesCarPageIdentityProvider packagesCarsPageIdentityProvider, @NotNull PackageSearchResultsPageLoadOmnitureTracking pageLoadOmnitureTracking, @NotNull InterfaceC74590v clickstreamTracking) {
        Intrinsics.checkNotNullParameter(appAnalytics, "appAnalytics");
        Intrinsics.checkNotNullParameter(uisPrimeTracking, "uisPrimeTracking");
        Intrinsics.checkNotNullParameter(parentViewProvider, "parentViewProvider");
        Intrinsics.checkNotNullParameter(extensionProvider, "extensionProvider");
        Intrinsics.checkNotNullParameter(packagesCarsPageIdentityProvider, "packagesCarsPageIdentityProvider");
        Intrinsics.checkNotNullParameter(pageLoadOmnitureTracking, "pageLoadOmnitureTracking");
        Intrinsics.checkNotNullParameter(clickstreamTracking, "clickstreamTracking");
        return new PackagesCarsTracking(appAnalytics, uisPrimeTracking, parentViewProvider, extensionProvider, packagesCarsPageIdentityProvider, pageLoadOmnitureTracking, clickstreamTracking);
    }

    @PackagesCarScope
    @NotNull
    /* renamed from: providePackagesChangeSelectedProductNetworkDataSource$packages_release */
    public final MishopUIChangeSelectedProductNetworkDataSource m44282x75e2569c(@NotNull C43325c client, @NotNull BexApiContextInputProvider contextInput) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        return new MishopUIChangeSelectedProductNetworkDataSource(client, contextInput);
    }

    @PackagesCarScope
    @NotNull
    /* renamed from: providePackagesNavigationSource, reason: from getter */
    public final PackagesNavigationSource getNavSource() {
        return this.navSource;
    }

    @PackagesCarScope
    @NotNull
    public final PackagesPrepareCheckoutNetworkDataSource providePackagesPrepareCheckoutNetworkDataSource(@NotNull C43325c apolloClient, @NotNull Rx3ApolloSource rx3ApolloSource, @NotNull BexApiContextInputProvider contextInput) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        Intrinsics.checkNotNullParameter(rx3ApolloSource, "rx3ApolloSource");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        AbstractC80857y abstractC80857yM245982b = C78305b.m245982b();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM245982b, "mainThread(...)");
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        return new PackagesPrepareCheckoutNetworkDataSource(apolloClient, abstractC80857yM245982b, abstractC80857yM239500d, rx3ApolloSource, contextInput.getContextInput());
    }

    @PackagesCarScope
    @NotNull
    public final PackagesPrepareCheckoutRepository providePackagesPrepareCheckoutRepository(@NotNull PackagesPrepareCheckoutNetworkDataSource networkDataSource) {
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        return new PackagesPrepareCheckoutRepositoryImpl(networkDataSource);
    }

    @PackagesCarScope
    @NotNull
    public final PackageSearchResultsPageLoadOmnitureTracking providePageLoadOmnitureTracking(@NotNull PackageSearchResultsPageLoadOmnitureTrackingImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackagesCarScope
    @NotNull
    public final PageUsableData providePageUsableData() {
        return new PageUsableData();
    }

    @PackagesCarScope
    @NotNull
    public final ReqResponseLoggingManager provideReqResponseLoggingManager() {
        return new PackagesReqResponseLoggingManager();
    }
}
