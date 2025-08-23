package com.expedia.communications.util;

import com.expedia.bookings.androidcommon.connectivity.NetworkConnectivity;
import com.expedia.bookings.androidcommon.permissions.sharedUI.PushNotificationPersistenceSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CommunicationCenterAppContextProvider_Factory implements InterfaceC86007c<CommunicationCenterAppContextProvider> {
    private final InterfaceC83974a<PushNotificationPersistenceSource> ccPersistenceSourceProvider;
    private final InterfaceC83974a<NetworkConnectivity> networkConnectivityProvider;
    private final InterfaceC83974a<PushNotificationsEnableChecker> pushNotificationsEnableCheckerProvider;

    public CommunicationCenterAppContextProvider_Factory(InterfaceC83974a<NetworkConnectivity> interfaceC83974a, InterfaceC83974a<PushNotificationPersistenceSource> interfaceC83974a2, InterfaceC83974a<PushNotificationsEnableChecker> interfaceC83974a3) {
        this.networkConnectivityProvider = interfaceC83974a;
        this.ccPersistenceSourceProvider = interfaceC83974a2;
        this.pushNotificationsEnableCheckerProvider = interfaceC83974a3;
    }

    public static CommunicationCenterAppContextProvider_Factory create(InterfaceC83974a<NetworkConnectivity> interfaceC83974a, InterfaceC83974a<PushNotificationPersistenceSource> interfaceC83974a2, InterfaceC83974a<PushNotificationsEnableChecker> interfaceC83974a3) {
        return new CommunicationCenterAppContextProvider_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static CommunicationCenterAppContextProvider newInstance(NetworkConnectivity networkConnectivity, PushNotificationPersistenceSource pushNotificationPersistenceSource, PushNotificationsEnableChecker pushNotificationsEnableChecker) {
        return new CommunicationCenterAppContextProvider(networkConnectivity, pushNotificationPersistenceSource, pushNotificationsEnableChecker);
    }

    @Override // xt3.InterfaceC83974a
    public CommunicationCenterAppContextProvider get() {
        return newInstance(this.networkConnectivityProvider.get(), this.ccPersistenceSourceProvider.get(), this.pushNotificationsEnableCheckerProvider.get());
    }
}
