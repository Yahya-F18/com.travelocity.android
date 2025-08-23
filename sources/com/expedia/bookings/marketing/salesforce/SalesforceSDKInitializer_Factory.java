package com.expedia.bookings.marketing.salesforce;

import com.expedia.analytics.legacy.carnival.PushNotificationsBySalesforceSource;
import com.expedia.bookings.notification.FirebaseTokenKeeper;
import com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.utils.CompositeDisposableProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SalesforceSDKInitializer_Factory implements InterfaceC86007c<SalesforceSDKInitializer> {
    private final InterfaceC83974a<SalesforceNotificationChannelInitializer> channelInitializerProvider;
    private final InterfaceC83974a<CompositeDisposableProvider> compositeDisposableProvider;
    private final InterfaceC83974a<BaseFeatureConfigurationInterface> featureConfigProvider;
    private final InterfaceC83974a<FirebaseTokenKeeper> firebaseTokenKeeperProvider;
    private final InterfaceC83974a<PushNotificationsBySalesforceSource> pushNotificationsBySalesforceSourceProvider;
    private final InterfaceC83974a<SalesforceAttributeManager> salesforceAttributeManagerProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;

    public SalesforceSDKInitializer_Factory(InterfaceC83974a<PushNotificationsBySalesforceSource> interfaceC83974a, InterfaceC83974a<FirebaseTokenKeeper> interfaceC83974a2, InterfaceC83974a<SalesforceAttributeManager> interfaceC83974a3, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a4, InterfaceC83974a<SalesforceNotificationChannelInitializer> interfaceC83974a5, InterfaceC83974a<CompositeDisposableProvider> interfaceC83974a6, InterfaceC83974a<BaseFeatureConfigurationInterface> interfaceC83974a7) {
        this.pushNotificationsBySalesforceSourceProvider = interfaceC83974a;
        this.firebaseTokenKeeperProvider = interfaceC83974a2;
        this.salesforceAttributeManagerProvider = interfaceC83974a3;
        this.userLoginStateChangeListenerProvider = interfaceC83974a4;
        this.channelInitializerProvider = interfaceC83974a5;
        this.compositeDisposableProvider = interfaceC83974a6;
        this.featureConfigProvider = interfaceC83974a7;
    }

    public static SalesforceSDKInitializer_Factory create(InterfaceC83974a<PushNotificationsBySalesforceSource> interfaceC83974a, InterfaceC83974a<FirebaseTokenKeeper> interfaceC83974a2, InterfaceC83974a<SalesforceAttributeManager> interfaceC83974a3, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a4, InterfaceC83974a<SalesforceNotificationChannelInitializer> interfaceC83974a5, InterfaceC83974a<CompositeDisposableProvider> interfaceC83974a6, InterfaceC83974a<BaseFeatureConfigurationInterface> interfaceC83974a7) {
        return new SalesforceSDKInitializer_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7);
    }

    public static SalesforceSDKInitializer newInstance(PushNotificationsBySalesforceSource pushNotificationsBySalesforceSource, FirebaseTokenKeeper firebaseTokenKeeper, SalesforceAttributeManager salesforceAttributeManager, UserLoginStateChangeListener userLoginStateChangeListener, SalesforceNotificationChannelInitializer salesforceNotificationChannelInitializer, CompositeDisposableProvider compositeDisposableProvider, BaseFeatureConfigurationInterface baseFeatureConfigurationInterface) {
        return new SalesforceSDKInitializer(pushNotificationsBySalesforceSource, firebaseTokenKeeper, salesforceAttributeManager, userLoginStateChangeListener, salesforceNotificationChannelInitializer, compositeDisposableProvider, baseFeatureConfigurationInterface);
    }

    @Override // xt3.InterfaceC83974a
    public SalesforceSDKInitializer get() {
        return newInstance(this.pushNotificationsBySalesforceSourceProvider.get(), this.firebaseTokenKeeperProvider.get(), this.salesforceAttributeManagerProvider.get(), this.userLoginStateChangeListenerProvider.get(), this.channelInitializerProvider.get(), this.compositeDisposableProvider.get(), this.featureConfigProvider.get());
    }
}
