package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.car.utils.CarsIntentProvider;
import com.expedia.bookings.deeplink.CommunicationCenterDeeplinkRouter;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.itin.confirmation.common.ItinLauncherImpl;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.tracking.CarWebViewTracking;
import com.expedia.bookings.utils.navigation.CarNavUtils;
import com.expedia.bookings.utils.navigation.FlightNavUtils;
import com.expedia.bookings.utils.navigation.LXNavUtils;
import com.expedia.bookings.utils.navigation.PackageNavUtils;
import com.expedia.p125lx.common.LXNavigator;
import com.expedia.search.utils.SearchFormHelper;
import com.google.gson.C19427e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sh3.C68757b;

/* compiled from: NavModule.kt */
@Metadata(m122959d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012Ja\u0010&\u001a\u00020%2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0001\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020#H\u0007¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0007¢\u0006\u0004\b)\u0010*¨\u0006+"}, m122960d2 = {"Lcom/expedia/bookings/dagger/NavModule;", "", "<init>", "()V", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "signInLauncher", "Lcom/expedia/search/utils/SearchFormHelper;", "searchFormHelper", "Lcom/expedia/lx/common/LXNavigator;", "providesLXNavigator", "(Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;Lcom/expedia/search/utils/SearchFormHelper;)Lcom/expedia/lx/common/LXNavigator;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/utils/navigation/FlightNavUtils;", "providesFlightNavUtils", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)Lcom/expedia/bookings/utils/navigation/FlightNavUtils;", "Lcom/expedia/bookings/deeplink/CommunicationCenterDeeplinkRouter;", "providesCommunicationCenterRouter", "()Lcom/expedia/bookings/deeplink/CommunicationCenterDeeplinkRouter;", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "abTestEvaluator", "Lcom/expedia/bookings/features/FeatureSource;", "featureSource", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "persistenceProvider", "Lcom/google/gson/e;", "gson", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "Lcom/expedia/bookings/car/utils/CarsIntentProvider;", "carsIntentProvider", "Lsh3/b;", "searchEntryRouter", "Lcom/expedia/bookings/utils/navigation/CarNavUtils;", "providesCarNavUtils", "(Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;Lcom/expedia/bookings/features/FeatureSource;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;Lcom/google/gson/e;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/bookings/car/utils/CarsIntentProvider;Lcom/expedia/bookings/tnl/TnLEvaluator;Lsh3/b;)Lcom/expedia/bookings/utils/navigation/CarNavUtils;", "Lcom/expedia/bookings/utils/navigation/PackageNavUtils;", "providesPackageNavUtils", "()Lcom/expedia/bookings/utils/navigation/PackageNavUtils;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class NavModule {
    public static final int $stable = 0;

    @NotNull
    public final CarNavUtils providesCarNavUtils(@NotNull ABTestEvaluator abTestEvaluator, @NotNull FeatureSource featureSource, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull StringSource stringSource, @NotNull PersistenceProvider persistenceProvider, @NotNull C19427e gson, @NotNull SystemEventLogger systemEventLogger, @NotNull CarsIntentProvider carsIntentProvider, @NotNull TnLEvaluator tnLEvaluator, @NotNull C68757b searchEntryRouter) {
        Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
        Intrinsics.checkNotNullParameter(featureSource, "featureSource");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(persistenceProvider, "persistenceProvider");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(carsIntentProvider, "carsIntentProvider");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(searchEntryRouter, "searchEntryRouter");
        return new CarNavUtils(abTestEvaluator, tnLEvaluator, featureSource, pointOfSaleSource, stringSource, new CarWebViewTracking(), persistenceProvider, gson, systemEventLogger, carsIntentProvider, searchEntryRouter);
    }

    @NotNull
    public final CommunicationCenterDeeplinkRouter providesCommunicationCenterRouter() {
        return CommunicationCenterDeeplinkRouter.INSTANCE;
    }

    @NotNull
    public final FlightNavUtils providesFlightNavUtils(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        return new FlightNavUtils(tnLEvaluator);
    }

    @NotNull
    public final LXNavigator providesLXNavigator(@NotNull SignInLauncher signInLauncher, @NotNull SearchFormHelper searchFormHelper) {
        Intrinsics.checkNotNullParameter(signInLauncher, "signInLauncher");
        Intrinsics.checkNotNullParameter(searchFormHelper, "searchFormHelper");
        return new LXNavUtils(new ItinLauncherImpl(), signInLauncher, searchFormHelper);
    }

    @NotNull
    public final PackageNavUtils providesPackageNavUtils() {
        return PackageNavUtils.INSTANCE;
    }
}
