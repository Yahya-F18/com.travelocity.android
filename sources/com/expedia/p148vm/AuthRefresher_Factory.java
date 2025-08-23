package com.expedia.p148vm;

import b03.InterfaceC5835a;
import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.IUserAccountRefresher;
import com.expedia.bookings.universallogin.UniversalLoginProfileHandler;
import com.expedia.bookings.user.refresh.HomeAwaySessionRefresher;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class AuthRefresher_Factory implements InterfaceC86007c<AuthRefresher> {
    private final InterfaceC83974a<BaseFeatureConfigurationInterface> featureConfigProvider;
    private final InterfaceC83974a<HomeAwaySessionRefresher> homeAwaySessionRefresherProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<UniversalLoginProfileHandler> universalLoginProfileHandlerProvider;
    private final InterfaceC83974a<InterfaceC5835a> universalLoginProvider;
    private final InterfaceC83974a<IUserAccountRefresher> userAccountRefresherProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public AuthRefresher_Factory(InterfaceC83974a<IUserStateManager> interfaceC83974a, InterfaceC83974a<IUserAccountRefresher> interfaceC83974a2, InterfaceC83974a<SystemEventLogger> interfaceC83974a3, InterfaceC83974a<BaseFeatureConfigurationInterface> interfaceC83974a4, InterfaceC83974a<InterfaceC5835a> interfaceC83974a5, InterfaceC83974a<UniversalLoginProfileHandler> interfaceC83974a6, InterfaceC83974a<HomeAwaySessionRefresher> interfaceC83974a7) {
        this.userStateManagerProvider = interfaceC83974a;
        this.userAccountRefresherProvider = interfaceC83974a2;
        this.systemEventLoggerProvider = interfaceC83974a3;
        this.featureConfigProvider = interfaceC83974a4;
        this.universalLoginProvider = interfaceC83974a5;
        this.universalLoginProfileHandlerProvider = interfaceC83974a6;
        this.homeAwaySessionRefresherProvider = interfaceC83974a7;
    }

    public static AuthRefresher_Factory create(InterfaceC83974a<IUserStateManager> interfaceC83974a, InterfaceC83974a<IUserAccountRefresher> interfaceC83974a2, InterfaceC83974a<SystemEventLogger> interfaceC83974a3, InterfaceC83974a<BaseFeatureConfigurationInterface> interfaceC83974a4, InterfaceC83974a<InterfaceC5835a> interfaceC83974a5, InterfaceC83974a<UniversalLoginProfileHandler> interfaceC83974a6, InterfaceC83974a<HomeAwaySessionRefresher> interfaceC83974a7) {
        return new AuthRefresher_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7);
    }

    public static AuthRefresher newInstance(IUserStateManager iUserStateManager, IUserAccountRefresher iUserAccountRefresher, SystemEventLogger systemEventLogger, BaseFeatureConfigurationInterface baseFeatureConfigurationInterface, InterfaceC5835a interfaceC5835a, UniversalLoginProfileHandler universalLoginProfileHandler, HomeAwaySessionRefresher homeAwaySessionRefresher) {
        return new AuthRefresher(iUserStateManager, iUserAccountRefresher, systemEventLogger, baseFeatureConfigurationInterface, interfaceC5835a, universalLoginProfileHandler, homeAwaySessionRefresher);
    }

    @Override // xt3.InterfaceC83974a
    public AuthRefresher get() {
        return newInstance(this.userStateManagerProvider.get(), this.userAccountRefresherProvider.get(), this.systemEventLoggerProvider.get(), this.featureConfigProvider.get(), this.universalLoginProvider.get(), this.universalLoginProfileHandlerProvider.get(), this.homeAwaySessionRefresherProvider.get());
    }
}
