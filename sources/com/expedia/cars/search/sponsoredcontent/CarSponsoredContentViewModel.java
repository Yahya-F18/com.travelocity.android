package com.expedia.cars.search.sponsoredcontent;

import androidx.view.AbstractC4086d1;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.bookings.androidcommon.sponsoredcontent.MesoEventCollectorDataSource;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.cars.analytics.CarsTracking;
import com.expedia.cars.data.CarSearchParamsData;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.SponsoredContentContextInput;
import org.jetbrains.annotations.NotNull;
import tl.CarAnalytics;

/* compiled from: CarSponsoredContentViewModel.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001B;\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00142\b\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010&R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010'R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010(R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010)\u001a\u0004\b*\u0010+R\"\u0010,\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010\u0012\"\u0004\b/\u0010\u0016R\u0016\u00100\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010-R$\u00102\u001a\u00020\u00102\u0006\u00101\u001a\u00020\u00108\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b2\u0010-\u001a\u0004\b2\u0010\u0012R\u0011\u00104\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b3\u0010\u0012¨\u00065"}, m122960d2 = {"Lcom/expedia/cars/search/sponsoredcontent/CarSponsoredContentViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/cars/search/sponsoredcontent/CarSponsoredContentContextMapper;", "carSponsoredContentContextMapper", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "buildConfigProvider", "Lcom/expedia/cars/analytics/CarsTracking;", "interstitialAdTracking", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventCollectorDataSource;", "mesoEventCollectorDataSource", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "remoteLogger", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/cars/search/sponsoredcontent/CarSponsoredContentContextMapper;Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;Lcom/expedia/cars/analytics/CarsTracking;Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventCollectorDataSource;Lcom/expedia/android/foundation/remotelogger/RemoteLogger;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "", "shouldShowProgressBar", "()Z", "isInitial", "", "updateInitialSearch", "(Z)V", "Lcom/expedia/cars/data/CarSearchParamsData;", "carSearchParamsData", "Lmd0/sl3;", "getCarsSponsoredContentContext", "(Lcom/expedia/cars/data/CarSearchParamsData;)Lmd0/sl3;", "Lke/l;", "clientSideAnalytics", "trackInterstitialAdImpression", "(Lke/l;)V", "", "beaconUrl", "fireRenderBeacon", "(Ljava/lang/String;)V", "Lcom/expedia/cars/search/sponsoredcontent/CarSponsoredContentContextMapper;", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "Lcom/expedia/cars/analytics/CarsTracking;", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventCollectorDataSource;", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "hasEvaluated", "Z", "getHasEvaluated", "setHasEvaluated", "showInterstitialAdResult", "value", "isInitialSearch", "getShowInterstitialAd", "showInterstitialAd", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarSponsoredContentViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final BuildConfigProvider buildConfigProvider;

    @NotNull
    private final CarSponsoredContentContextMapper carSponsoredContentContextMapper;
    private boolean hasEvaluated;

    @NotNull
    private final CarsTracking interstitialAdTracking;
    private boolean isInitialSearch;

    @NotNull
    private final MesoEventCollectorDataSource mesoEventCollectorDataSource;

    @NotNull
    private final RemoteLogger remoteLogger;
    private boolean showInterstitialAdResult;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public CarSponsoredContentViewModel(@NotNull CarSponsoredContentContextMapper carSponsoredContentContextMapper, @NotNull BuildConfigProvider buildConfigProvider, @NotNull CarsTracking interstitialAdTracking, @NotNull MesoEventCollectorDataSource mesoEventCollectorDataSource, @NotNull RemoteLogger remoteLogger, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(carSponsoredContentContextMapper, "carSponsoredContentContextMapper");
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        Intrinsics.checkNotNullParameter(interstitialAdTracking, "interstitialAdTracking");
        Intrinsics.checkNotNullParameter(mesoEventCollectorDataSource, "mesoEventCollectorDataSource");
        Intrinsics.checkNotNullParameter(remoteLogger, "remoteLogger");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.carSponsoredContentContextMapper = carSponsoredContentContextMapper;
        this.buildConfigProvider = buildConfigProvider;
        this.interstitialAdTracking = interstitialAdTracking;
        this.mesoEventCollectorDataSource = mesoEventCollectorDataSource;
        this.remoteLogger = remoteLogger;
        this.tnLEvaluator = tnLEvaluator;
        this.isInitialSearch = true;
    }

    public final void fireRenderBeacon(String beaconUrl) {
        this.mesoEventCollectorDataSource.fireBeacon(beaconUrl);
    }

    @NotNull
    public final SponsoredContentContextInput getCarsSponsoredContentContext(@NotNull CarSearchParamsData carSearchParamsData) {
        Intrinsics.checkNotNullParameter(carSearchParamsData, "carSearchParamsData");
        return this.carSponsoredContentContextMapper.toSponsoredContentContext(carSearchParamsData);
    }

    public final boolean getHasEvaluated() {
        return this.hasEvaluated;
    }

    public final boolean getShowInterstitialAd() {
        if (!this.hasEvaluated) {
            this.showInterstitialAdResult = this.tnLEvaluator.isVariant(TnLMVTValue.CARS_INTERSTITIAL_AD, true);
            this.hasEvaluated = true;
        }
        return this.showInterstitialAdResult;
    }

    @NotNull
    public final TnLEvaluator getTnLEvaluator() {
        return this.tnLEvaluator;
    }

    /* renamed from: isInitialSearch, reason: from getter */
    public final boolean getIsInitialSearch() {
        return this.isInitialSearch;
    }

    public final void setHasEvaluated(boolean z14) {
        this.hasEvaluated = z14;
    }

    public final boolean shouldShowProgressBar() {
        return getShowInterstitialAd() && this.isInitialSearch;
    }

    public final void trackInterstitialAdImpression(@NotNull ClientSideAnalytics clientSideAnalytics) {
        Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
        this.interstitialAdTracking.trackImpression(new CarAnalytics("", clientSideAnalytics.getLinkName(), clientSideAnalytics.getReferrerId()));
    }

    public final void updateInitialSearch(boolean isInitial) {
        this.isInitialSearch = isInitial;
    }
}
