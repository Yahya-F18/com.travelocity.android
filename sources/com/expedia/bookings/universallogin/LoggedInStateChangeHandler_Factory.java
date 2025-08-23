package com.expedia.bookings.universallogin;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.account.UserLoginStateChangeNotifier;
import com.expedia.bookings.deviceRegistry.PushNotificationDeviceRegistry;
import com.expedia.bookings.platformfeatures.user.IUserAccountRefresher;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class LoggedInStateChangeHandler_Factory implements InterfaceC86007c<LoggedInStateChangeHandler> {
    private final InterfaceC83974a<PushNotificationDeviceRegistry> pushNotificationDeviceRegistryProvider;
    private final InterfaceC83974a<UniversalLoginTelemetryProvider> telemetryProvider;
    private final InterfaceC83974a<UniversalLoginProfileHandler> universalLoginProfileHandlerProvider;
    private final InterfaceC83974a<IUserAccountRefresher> userAccountRefresherProvider;
    private final InterfaceC83974a<UserLoginStateChangeNotifier> userLoginStateChangeNotifierProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public LoggedInStateChangeHandler_Factory(InterfaceC83974a<IUserStateManager> interfaceC83974a, InterfaceC83974a<IUserAccountRefresher> interfaceC83974a2, InterfaceC83974a<UserLoginStateChangeNotifier> interfaceC83974a3, InterfaceC83974a<UniversalLoginProfileHandler> interfaceC83974a4, InterfaceC83974a<UniversalLoginTelemetryProvider> interfaceC83974a5, InterfaceC83974a<PushNotificationDeviceRegistry> interfaceC83974a6) {
        this.userStateManagerProvider = interfaceC83974a;
        this.userAccountRefresherProvider = interfaceC83974a2;
        this.userLoginStateChangeNotifierProvider = interfaceC83974a3;
        this.universalLoginProfileHandlerProvider = interfaceC83974a4;
        this.telemetryProvider = interfaceC83974a5;
        this.pushNotificationDeviceRegistryProvider = interfaceC83974a6;
    }

    public static LoggedInStateChangeHandler_Factory create(InterfaceC83974a<IUserStateManager> interfaceC83974a, InterfaceC83974a<IUserAccountRefresher> interfaceC83974a2, InterfaceC83974a<UserLoginStateChangeNotifier> interfaceC83974a3, InterfaceC83974a<UniversalLoginProfileHandler> interfaceC83974a4, InterfaceC83974a<UniversalLoginTelemetryProvider> interfaceC83974a5, InterfaceC83974a<PushNotificationDeviceRegistry> interfaceC83974a6) {
        return new LoggedInStateChangeHandler_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static LoggedInStateChangeHandler newInstance(IUserStateManager iUserStateManager, IUserAccountRefresher iUserAccountRefresher, UserLoginStateChangeNotifier userLoginStateChangeNotifier, UniversalLoginProfileHandler universalLoginProfileHandler, UniversalLoginTelemetryProvider universalLoginTelemetryProvider, PushNotificationDeviceRegistry pushNotificationDeviceRegistry) {
        return new LoggedInStateChangeHandler(iUserStateManager, iUserAccountRefresher, userLoginStateChangeNotifier, universalLoginProfileHandler, universalLoginTelemetryProvider, pushNotificationDeviceRegistry);
    }

    @Override // xt3.InterfaceC83974a
    public LoggedInStateChangeHandler get() {
        return newInstance(this.userStateManagerProvider.get(), this.userAccountRefresherProvider.get(), this.userLoginStateChangeNotifierProvider.get(), this.universalLoginProfileHandlerProvider.get(), this.telemetryProvider.get(), this.pushNotificationDeviceRegistryProvider.get());
    }
}
