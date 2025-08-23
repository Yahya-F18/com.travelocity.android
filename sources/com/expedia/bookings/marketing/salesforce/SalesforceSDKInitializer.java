package com.expedia.bookings.marketing.salesforce;

import com.expedia.analytics.legacy.carnival.PushNotificationsBySalesforceSource;
import com.expedia.bookings.androidcommon.featureconfig.SatelliteFeatureConfigManager;
import com.expedia.bookings.androidcommon.util.Initializer;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.notification.FirebaseTokenKeeper;
import com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.utils.CompositeDisposableProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: SalesforceSDKInitializer.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001aR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001bR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/marketing/salesforce/SalesforceSDKInitializer;", "Lcom/expedia/bookings/androidcommon/util/Initializer;", "Lcom/expedia/analytics/legacy/carnival/PushNotificationsBySalesforceSource;", "pushNotificationsBySalesforceSource", "Lcom/expedia/bookings/notification/FirebaseTokenKeeper;", "firebaseTokenKeeper", "Lcom/expedia/bookings/marketing/salesforce/SalesforceAttributeManager;", "salesforceAttributeManager", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/bookings/marketing/salesforce/SalesforceNotificationChannelInitializer;", "channelInitializer", "Lcom/expedia/bookings/utils/CompositeDisposableProvider;", "compositeDisposableProvider", "Lcom/expedia/bookings/platformfeatures/featureconfig/BaseFeatureConfigurationInterface;", SatelliteFeatureConfigManager.PREFS_FILE_NAME, "<init>", "(Lcom/expedia/analytics/legacy/carnival/PushNotificationsBySalesforceSource;Lcom/expedia/bookings/notification/FirebaseTokenKeeper;Lcom/expedia/bookings/marketing/salesforce/SalesforceAttributeManager;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/bookings/marketing/salesforce/SalesforceNotificationChannelInitializer;Lcom/expedia/bookings/utils/CompositeDisposableProvider;Lcom/expedia/bookings/platformfeatures/featureconfig/BaseFeatureConfigurationInterface;)V", "", "internalInitialize", "()V", "registerForUserStateChanges", "initialize", "Lcom/expedia/analytics/legacy/carnival/PushNotificationsBySalesforceSource;", "Lcom/expedia/bookings/notification/FirebaseTokenKeeper;", "Lcom/expedia/bookings/marketing/salesforce/SalesforceAttributeManager;", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "Lcom/expedia/bookings/marketing/salesforce/SalesforceNotificationChannelInitializer;", "Lcom/expedia/bookings/platformfeatures/featureconfig/BaseFeatureConfigurationInterface;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SalesforceSDKInitializer implements Initializer {
    public static final int $stable = 8;

    @NotNull
    private final SalesforceNotificationChannelInitializer channelInitializer;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final BaseFeatureConfigurationInterface featureConfig;

    @NotNull
    private final FirebaseTokenKeeper firebaseTokenKeeper;

    @NotNull
    private final PushNotificationsBySalesforceSource pushNotificationsBySalesforceSource;

    @NotNull
    private final SalesforceAttributeManager salesforceAttributeManager;

    @NotNull
    private final UserLoginStateChangeListener userLoginStateChangeListener;

    public SalesforceSDKInitializer(@NotNull PushNotificationsBySalesforceSource pushNotificationsBySalesforceSource, @NotNull FirebaseTokenKeeper firebaseTokenKeeper, @NotNull SalesforceAttributeManager salesforceAttributeManager, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull SalesforceNotificationChannelInitializer channelInitializer, @NotNull CompositeDisposableProvider compositeDisposableProvider, @NotNull BaseFeatureConfigurationInterface featureConfig) {
        Intrinsics.checkNotNullParameter(pushNotificationsBySalesforceSource, "pushNotificationsBySalesforceSource");
        Intrinsics.checkNotNullParameter(firebaseTokenKeeper, "firebaseTokenKeeper");
        Intrinsics.checkNotNullParameter(salesforceAttributeManager, "salesforceAttributeManager");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(channelInitializer, "channelInitializer");
        Intrinsics.checkNotNullParameter(compositeDisposableProvider, "compositeDisposableProvider");
        Intrinsics.checkNotNullParameter(featureConfig, "featureConfig");
        this.pushNotificationsBySalesforceSource = pushNotificationsBySalesforceSource;
        this.firebaseTokenKeeper = firebaseTokenKeeper;
        this.salesforceAttributeManager = salesforceAttributeManager;
        this.userLoginStateChangeListener = userLoginStateChangeListener;
        this.channelInitializer = channelInitializer;
        this.featureConfig = featureConfig;
        this.compositeDisposable = compositeDisposableProvider.provide();
    }

    private final void internalInitialize() {
        this.channelInitializer.initializeChannels();
        this.pushNotificationsBySalesforceSource.configure();
        this.salesforceAttributeManager.setCommonAttributes();
        this.salesforceAttributeManager.setUserAttributes();
        registerForUserStateChanges();
        InterfaceC83962c interfaceC83962cSubscribe = this.firebaseTokenKeeper.getToken().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.marketing.salesforce.SalesforceSDKInitializer.internalInitialize.1
            @Override // zs3.InterfaceC88517g
            public final void accept(String str) {
                PushNotificationsBySalesforceSource pushNotificationsBySalesforceSource = SalesforceSDKInitializer.this.pushNotificationsBySalesforceSource;
                Intrinsics.m123812g(str);
                pushNotificationsBySalesforceSource.setDevicePushToken(str);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    private final void registerForUserStateChanges() {
        InterfaceC83962c interfaceC83962cSubscribe = this.userLoginStateChangeListener.getUserLoginStateChanged().distinctUntilChanged().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.marketing.salesforce.SalesforceSDKInitializer.registerForUserStateChanges.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                SalesforceSDKInitializer.this.salesforceAttributeManager.setUserAttributes();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    @Override // com.expedia.bookings.androidcommon.util.Initializer
    public void initialize() {
        if (this.featureConfig.shouldUseSalesforceMarketingCloud()) {
            internalInitialize();
        }
    }
}
