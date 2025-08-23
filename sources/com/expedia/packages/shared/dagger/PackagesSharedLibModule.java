package com.expedia.packages.shared.dagger;

import android.content.Context;
import android.location.Location;
import com.expedia.analytics.tracking.helpers.AnalyticsFactory;
import com.expedia.analytics.tracking.helpers.AnalyticsFactoryImpl;
import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.analytics.tracking.uisPrime.UISPrimeService;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTrackingImpl;
import com.expedia.android.design.component.datepicker.CalendarTracking;
import com.expedia.android.design.component.datepicker.CustomDateTitleProvider;
import com.expedia.bookings.androidcommon.location.CurrentLocationObservable;
import com.expedia.bookings.androidcommon.stepIndicator.StepIndicatorResponseAdapter;
import com.expedia.bookings.androidcommon.stepIndicator.StepIndicatorResponseAdapterImpl;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.androidcommon.utils.chromestab.ChromeTabsHelper;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.services.Rx3ApolloSource;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.stepIndicator.StepIndicatorNetworkDataSource;
import com.expedia.bookings.services.stepIndicator.StepIndicatorRepository;
import com.expedia.bookings.services.stepIndicator.StepIndicatorRepositoryImpl;
import com.expedia.flights.shared.imageLoader.PicassoImageLoader;
import com.expedia.flights.shared.imageLoader.PicassoImageLoaderImpl;
import com.expedia.flights.shared.styling.FlightsStringStyleSource;
import com.expedia.flights.shared.styling.FlightsStringStyleSourceProvider;
import com.expedia.legacy.search.calendar.PackageCustomDateTitleProvider;
import com.expedia.packages.shared.PackagesSharedViewModel;
import com.expedia.packages.shared.dagger.PackagesSharedLibModule;
import com.expedia.packages.toolbar.PackageToolbarDataProvider;
import com.expedia.packages.toolbar.PackageToolbarDataProviderImpl;
import com.expedia.packages.tracking.PackageCalendarTracking;
import com.expedia.packages.tracking.PackagesPageIdentityProvider;
import com.expedia.packages.tracking.PackagesPageIdentityProviderImpl;
import com.squareup.picasso.C20383s;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmSuppressWildcards;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import la.C43325c;
import org.jetbrains.annotations.NotNull;
import ut3.C76443a;
import vs3.C78305b;
import vt3.C78332b;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;

/* compiled from: PackagesSharedLibModule.kt */
@Metadata(m122959d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b$\u0010%J'\u0010,\u001a\u00020!2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*H\u0007¢\u0006\u0004\b,\u0010-J\u0017\u00101\u001a\u0002002\u0006\u0010/\u001a\u00020.H\u0007¢\u0006\u0004\b1\u00102J\u0017\u00106\u001a\u0002052\u0006\u00104\u001a\u000203H\u0007¢\u0006\u0004\b6\u00107J\u0017\u0010;\u001a\u00020:2\u0006\u00109\u001a\u000208H\u0007¢\u0006\u0004\b;\u0010<J+\u0010@\u001a\u001e\u0012\u0004\u0012\u00020>\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010?0=H\u0007¢\u0006\u0004\b@\u0010AJ\u0017\u0010E\u001a\u00020D2\u0006\u0010C\u001a\u00020BH\u0007¢\u0006\u0004\bE\u0010FJ\u0017\u0010J\u001a\u00020I2\u0006\u0010H\u001a\u00020GH\u0007¢\u0006\u0004\bJ\u0010KJ\u0017\u0010O\u001a\u00020N2\u0006\u0010M\u001a\u00020LH\u0007¢\u0006\u0004\bO\u0010PR\u001d\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010\u0014R0\u0010T\u001a\u001e\u0012\u0004\u0012\u00020>\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010?0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010U¨\u0006V"}, m122960d2 = {"Lcom/expedia/packages/shared/dagger/PackagesSharedLibModule;", "", "<init>", "()V", "Lcom/expedia/flights/shared/styling/FlightsStringStyleSource;", "provideFlightsStringStyleSource", "()Lcom/expedia/flights/shared/styling/FlightsStringStyleSource;", "Lkotlin/Function1;", "", "Lcom/expedia/bookings/androidcommon/utils/chromestab/ChromeTabsHelper;", "provideChromeTabsHelper", "()Lkotlin/jvm/functions/Function1;", "Lcom/squareup/picasso/s;", "picasso", "Lcom/expedia/flights/shared/imageLoader/PicassoImageLoader;", "provideImageLoader", "(Lcom/squareup/picasso/s;)Lcom/expedia/flights/shared/imageLoader/PicassoImageLoader;", "Lvt3/b;", "", "provideFloatingLoaderSubject", "()Lvt3/b;", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeService;", "uisPrimeService", "Lcom/expedia/analytics/tracking/helpers/AnalyticsFactory;", "provideAnalyticsFactory$packages_release", "(Lcom/expedia/analytics/tracking/uisPrime/UISPrimeService;)Lcom/expedia/analytics/tracking/helpers/AnalyticsFactory;", "provideAnalyticsFactory", "Landroid/content/Context;", "context", "Lws3/q;", "Landroid/location/Location;", "provideLocationObservable", "(Landroid/content/Context;)Lws3/q;", "Lcom/expedia/bookings/services/stepIndicator/StepIndicatorNetworkDataSource;", "networkDataSource", "Lcom/expedia/bookings/services/stepIndicator/StepIndicatorRepository;", "provideFlightsStepIndicatorRepository", "(Lcom/expedia/bookings/services/stepIndicator/StepIndicatorNetworkDataSource;)Lcom/expedia/bookings/services/stepIndicator/StepIndicatorRepository;", "Lla/c;", "client", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "rx3ApolloSource", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "bexApiContextInputProvider", "provideFlightsStepIndicatorNetworkDataSource", "(Lla/c;Lcom/expedia/bookings/services/Rx3ApolloSource;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)Lcom/expedia/bookings/services/stepIndicator/StepIndicatorNetworkDataSource;", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "drawableFinder", "Lcom/expedia/bookings/androidcommon/stepIndicator/StepIndicatorResponseAdapter;", "provideStepIndicatorResponseAdapter", "(Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;)Lcom/expedia/bookings/androidcommon/stepIndicator/StepIndicatorResponseAdapter;", "Lcom/expedia/legacy/search/calendar/PackageCustomDateTitleProvider;", "packageCustomDateTitleProvider", "Lcom/expedia/android/design/component/datepicker/CustomDateTitleProvider;", "provideHotelCustomDateTitleProvider", "(Lcom/expedia/legacy/search/calendar/PackageCustomDateTitleProvider;)Lcom/expedia/android/design/component/datepicker/CustomDateTitleProvider;", "Lcom/expedia/packages/tracking/PackageCalendarTracking;", "calendarTracking", "Lcom/expedia/android/design/component/datepicker/CalendarTracking;", "providePackageCalendarTracking", "(Lcom/expedia/packages/tracking/PackageCalendarTracking;)Lcom/expedia/android/design/component/datepicker/CalendarTracking;", "", "Lcom/expedia/analytics/tracking/uisPrime/Component;", "", "provideExtensionsDataMap", "()Ljava/util/Map;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/packages/toolbar/PackageToolbarDataProvider;", "providerToolbarDataProvider", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)Lcom/expedia/packages/toolbar/PackageToolbarDataProvider;", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTrackingImpl;", "impl", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "provideUISPrimeTracking", "(Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTrackingImpl;)Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "packagesSharedViewModel", "Lcom/expedia/packages/tracking/PackagesPageIdentityProvider;", "providePackagesPageIdentityProvider", "(Lcom/expedia/packages/shared/PackagesSharedViewModel;)Lcom/expedia/packages/tracking/PackagesPageIdentityProvider;", "floatingLoader", "Lvt3/b;", "getFloatingLoader", "extensionsDataMap", "Ljava/util/Map;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesSharedLibModule {
    public static final int $stable = 8;

    @NotNull
    private final Map<Component, Map<String, Object>> extensionsDataMap;

    @NotNull
    private final C78332b<Boolean> floatingLoader;

    public PackagesSharedLibModule() {
        C78332b<Boolean> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.floatingLoader = c78332bM246056c;
        this.extensionsDataMap = new LinkedHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ChromeTabsHelper provideChromeTabsHelper$lambda$0(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return new ChromeTabsHelper(url);
    }

    @NotNull
    public final C78332b<Boolean> getFloatingLoader() {
        return this.floatingLoader;
    }

    @PackageSharedLibScope
    @NotNull
    public final AnalyticsFactory provideAnalyticsFactory$packages_release(@NotNull UISPrimeService uisPrimeService) {
        Intrinsics.checkNotNullParameter(uisPrimeService, "uisPrimeService");
        return new AnalyticsFactoryImpl(uisPrimeService);
    }

    @PackageSharedLibScope
    @JvmSuppressWildcards
    @NotNull
    public final Function1<String, ChromeTabsHelper> provideChromeTabsHelper() {
        return new Function1() { // from class: o83.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackagesSharedLibModule.provideChromeTabsHelper$lambda$0((String) obj);
            }
        };
    }

    @PackageSharedLibScope
    @NotNull
    public final Map<Component, Map<String, Object>> provideExtensionsDataMap() {
        return this.extensionsDataMap;
    }

    @NotNull
    public final StepIndicatorNetworkDataSource provideFlightsStepIndicatorNetworkDataSource(@NotNull C43325c client, @NotNull Rx3ApolloSource rx3ApolloSource, @NotNull BexApiContextInputProvider bexApiContextInputProvider) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(rx3ApolloSource, "rx3ApolloSource");
        Intrinsics.checkNotNullParameter(bexApiContextInputProvider, "bexApiContextInputProvider");
        AbstractC80857y abstractC80857yM245982b = C78305b.m245982b();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM245982b, "mainThread(...)");
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        return new StepIndicatorNetworkDataSource(client, abstractC80857yM245982b, abstractC80857yM239500d, rx3ApolloSource, bexApiContextInputProvider);
    }

    @NotNull
    public final StepIndicatorRepository provideFlightsStepIndicatorRepository(@NotNull StepIndicatorNetworkDataSource networkDataSource) {
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        return new StepIndicatorRepositoryImpl(networkDataSource);
    }

    @PackageSharedLibScope
    @NotNull
    public final FlightsStringStyleSource provideFlightsStringStyleSource() {
        return new FlightsStringStyleSourceProvider();
    }

    @NotNull
    public final C78332b<Boolean> provideFloatingLoaderSubject() {
        return this.floatingLoader;
    }

    @NotNull
    public final CustomDateTitleProvider provideHotelCustomDateTitleProvider(@NotNull PackageCustomDateTitleProvider packageCustomDateTitleProvider) {
        Intrinsics.checkNotNullParameter(packageCustomDateTitleProvider, "packageCustomDateTitleProvider");
        return packageCustomDateTitleProvider;
    }

    @NotNull
    public final PicassoImageLoader provideImageLoader(@NotNull C20383s picasso) {
        Intrinsics.checkNotNullParameter(picasso, "picasso");
        return new PicassoImageLoaderImpl(picasso);
    }

    @PackageSharedLibScope
    @NotNull
    public final AbstractC80849q<Location> provideLocationObservable(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AbstractC80849q<Location> abstractC80849qCreate = CurrentLocationObservable.create(context);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qCreate, "create(...)");
        return abstractC80849qCreate;
    }

    @PackageSharedLibScope
    @NotNull
    public final CalendarTracking providePackageCalendarTracking(@NotNull PackageCalendarTracking calendarTracking) {
        Intrinsics.checkNotNullParameter(calendarTracking, "calendarTracking");
        return calendarTracking;
    }

    @PackageSharedLibScope
    @NotNull
    public final PackagesPageIdentityProvider providePackagesPageIdentityProvider(@NotNull PackagesSharedViewModel packagesSharedViewModel) {
        Intrinsics.checkNotNullParameter(packagesSharedViewModel, "packagesSharedViewModel");
        return new PackagesPageIdentityProviderImpl(packagesSharedViewModel);
    }

    @NotNull
    public final StepIndicatorResponseAdapter provideStepIndicatorResponseAdapter(@NotNull NamedDrawableFinder drawableFinder) {
        Intrinsics.checkNotNullParameter(drawableFinder, "drawableFinder");
        return new StepIndicatorResponseAdapterImpl(drawableFinder);
    }

    @PackageSharedLibScope
    @NotNull
    public final UISPrimeTracking provideUISPrimeTracking(@NotNull UISPrimeTrackingImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @PackageSharedLibScope
    @NotNull
    public final PackageToolbarDataProvider providerToolbarDataProvider(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        return new PackageToolbarDataProviderImpl(stringSource);
    }
}
