package com.expedia.analytics.dagger;

import com.expedia.analytics.appsflyer.AppsFlyerEventTracking;
import com.expedia.analytics.appsflyer.AppsFlyerTracking;
import com.expedia.analytics.appsflyer.AppsFlyerTrackingImpl;
import com.expedia.analytics.core.ClickstreamAnalyticsProvider;
import com.expedia.analytics.core.DecoratorAnalyticsAdapter;
import com.expedia.analytics.core.UisPrimeAnalyticsProvider;
import com.expedia.analytics.legacy.shopping.ShoppingCustomerNotificationTrackingImpl;
import com.expedia.analytics.tracking.PushNotificationsTracking;
import com.expedia.analytics.tracking.PushNotificationsTrackingImpl;
import com.expedia.analytics.tracking.helpers.AnalyticsFactory;
import com.expedia.analytics.tracking.helpers.AnalyticsFactoryImpl;
import com.expedia.analytics.tracking.helpers.TrackingBuilder;
import com.expedia.analytics.tracking.helpers.TrackingProviders;
import com.expedia.analytics.tracking.uisPrime.UISPrimeService;
import com.expedia.bookings.androidcommon.data.C10185Db;
import com.expedia.bookings.data.abacus.AbacusResponse;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.tracking.ShoppingCustomerNotificationTracking;
import com.p063eg.clickstream.Tracker;
import kotlin.Metadata;
import kotlin.collections.C41081x;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pj0.InterfaceC60322c;

/* compiled from: AnalyticsModule.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b#\u0010$J\u001f\u0010*\u001a\u00020)2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'H\u0007¢\u0006\u0004\b*\u0010+¨\u0006,"}, m122960d2 = {"Lcom/expedia/analytics/dagger/AnalyticsModule;", "", "<init>", "()V", "Lcom/expedia/analytics/tracking/helpers/AnalyticsFactory;", "analyticsFactory", "Lcom/expedia/analytics/tracking/helpers/TrackingProviders;", "provideTrackingBuilder", "(Lcom/expedia/analytics/tracking/helpers/AnalyticsFactory;)Lcom/expedia/analytics/tracking/helpers/TrackingProviders;", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeService;", "uisPrimeService", "provideAnalyticsFactory", "(Lcom/expedia/analytics/tracking/uisPrime/UISPrimeService;)Lcom/expedia/analytics/tracking/helpers/AnalyticsFactory;", "Lcom/expedia/bookings/data/abacus/AbacusResponse;", "provideAbacusResponse", "()Lcom/expedia/bookings/data/abacus/AbacusResponse;", "Lcom/expedia/analytics/core/ClickstreamAnalyticsProvider;", "clickstreamAnalyticsProvider", "Lcom/expedia/analytics/core/UisPrimeAnalyticsProvider;", "uisPrimeAnalyticsProvider", "Lpj0/c;", "provideMultiAnalyticsHandler", "(Lcom/expedia/analytics/core/ClickstreamAnalyticsProvider;Lcom/expedia/analytics/core/UisPrimeAnalyticsProvider;)Lpj0/c;", "Lcom/eg/clickstream/Tracker;", "clickstreamTracker", "provideClickstreamAnalyticsProvider", "(Lcom/eg/clickstream/Tracker;)Lcom/expedia/analytics/core/ClickstreamAnalyticsProvider;", "provideUisPrimeAnalyticsProvider", "(Lcom/expedia/analytics/tracking/uisPrime/UISPrimeService;)Lcom/expedia/analytics/core/UisPrimeAnalyticsProvider;", "Lcom/expedia/bookings/tracking/ShoppingCustomerNotificationTracking;", "providesShoppingCustomerNotificationTracking", "()Lcom/expedia/bookings/tracking/ShoppingCustomerNotificationTracking;", "Lcom/expedia/analytics/tracking/PushNotificationsTrackingImpl;", "impl", "Lcom/expedia/analytics/tracking/PushNotificationsTracking;", "providesPushNotificationsTracking", "(Lcom/expedia/analytics/tracking/PushNotificationsTrackingImpl;)Lcom/expedia/analytics/tracking/PushNotificationsTracking;", "Lcom/expedia/analytics/appsflyer/AppsFlyerEventTracking;", "appsFlyerEventTracking", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userState", "Lcom/expedia/analytics/appsflyer/AppsFlyerTracking;", "providesAppsFlyerTracking", "(Lcom/expedia/analytics/appsflyer/AppsFlyerEventTracking;Lcom/expedia/bookings/platformfeatures/user/UserState;)Lcom/expedia/analytics/appsflyer/AppsFlyerTracking;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AnalyticsModule {
    @NotNull
    public final AbacusResponse provideAbacusResponse() {
        AbacusResponse abacusResponse = C10185Db.sharedInstance.getAbacusResponse();
        Intrinsics.checkNotNullExpressionValue(abacusResponse, "getAbacusResponse(...)");
        return abacusResponse;
    }

    @NotNull
    public final AnalyticsFactory provideAnalyticsFactory(@NotNull UISPrimeService uisPrimeService) {
        Intrinsics.checkNotNullParameter(uisPrimeService, "uisPrimeService");
        return new AnalyticsFactoryImpl(uisPrimeService);
    }

    @NotNull
    public final ClickstreamAnalyticsProvider provideClickstreamAnalyticsProvider(@NotNull Tracker clickstreamTracker) {
        Intrinsics.checkNotNullParameter(clickstreamTracker, "clickstreamTracker");
        return new ClickstreamAnalyticsProvider(clickstreamTracker);
    }

    @NotNull
    public final InterfaceC60322c provideMultiAnalyticsHandler(@NotNull ClickstreamAnalyticsProvider clickstreamAnalyticsProvider, @NotNull UisPrimeAnalyticsProvider uisPrimeAnalyticsProvider) {
        Intrinsics.checkNotNullParameter(clickstreamAnalyticsProvider, "clickstreamAnalyticsProvider");
        Intrinsics.checkNotNullParameter(uisPrimeAnalyticsProvider, "uisPrimeAnalyticsProvider");
        return new DecoratorAnalyticsAdapter(C41081x.m123634j(clickstreamAnalyticsProvider, uisPrimeAnalyticsProvider));
    }

    @NotNull
    public final TrackingProviders provideTrackingBuilder(@NotNull AnalyticsFactory analyticsFactory) {
        Intrinsics.checkNotNullParameter(analyticsFactory, "analyticsFactory");
        return TrackingBuilder.INSTANCE.getInstance(analyticsFactory);
    }

    @NotNull
    public final UisPrimeAnalyticsProvider provideUisPrimeAnalyticsProvider(@NotNull UISPrimeService uisPrimeService) {
        Intrinsics.checkNotNullParameter(uisPrimeService, "uisPrimeService");
        return new UisPrimeAnalyticsProvider(uisPrimeService);
    }

    @NotNull
    public final AppsFlyerTracking providesAppsFlyerTracking(@NotNull AppsFlyerEventTracking appsFlyerEventTracking, @NotNull UserState userState) {
        Intrinsics.checkNotNullParameter(appsFlyerEventTracking, "appsFlyerEventTracking");
        Intrinsics.checkNotNullParameter(userState, "userState");
        return new AppsFlyerTrackingImpl(appsFlyerEventTracking, userState);
    }

    @NotNull
    public final PushNotificationsTracking providesPushNotificationsTracking(@NotNull PushNotificationsTrackingImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final ShoppingCustomerNotificationTracking providesShoppingCustomerNotificationTracking() {
        return ShoppingCustomerNotificationTrackingImpl.INSTANCE;
    }
}
