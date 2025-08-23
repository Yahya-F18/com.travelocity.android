package com.expedia.bookings.deviceRegistry;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.notification.FirebaseTokenKeeper;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.server.EndpointProviderInterface;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PushNotificationDeviceRegistry_Factory implements InterfaceC86007c<PushNotificationDeviceRegistry> {
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<DeviceRegistryService> deviceRegistryServiceProvider;
    private final InterfaceC83974a<DeviceUserAgentIdProvider> duaidProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProviderInterfaceProvider;
    private final InterfaceC83974a<FirebaseTokenKeeper> firebaseTokenKeeperProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<ProductFlavourFeatureConfig> productFlavourFeatureConfigProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public PushNotificationDeviceRegistry_Factory(InterfaceC83974a<IUserStateManager> interfaceC83974a, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a2, InterfaceC83974a<FirebaseTokenKeeper> interfaceC83974a3, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a4, InterfaceC83974a<BuildConfigProvider> interfaceC83974a5, InterfaceC83974a<PointOfSaleSource> interfaceC83974a6, InterfaceC83974a<DeviceRegistryService> interfaceC83974a7, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a8) {
        this.userStateManagerProvider = interfaceC83974a;
        this.productFlavourFeatureConfigProvider = interfaceC83974a2;
        this.firebaseTokenKeeperProvider = interfaceC83974a3;
        this.duaidProvider = interfaceC83974a4;
        this.buildConfigProvider = interfaceC83974a5;
        this.pointOfSaleSourceProvider = interfaceC83974a6;
        this.deviceRegistryServiceProvider = interfaceC83974a7;
        this.endpointProviderInterfaceProvider = interfaceC83974a8;
    }

    public static PushNotificationDeviceRegistry_Factory create(InterfaceC83974a<IUserStateManager> interfaceC83974a, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a2, InterfaceC83974a<FirebaseTokenKeeper> interfaceC83974a3, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a4, InterfaceC83974a<BuildConfigProvider> interfaceC83974a5, InterfaceC83974a<PointOfSaleSource> interfaceC83974a6, InterfaceC83974a<DeviceRegistryService> interfaceC83974a7, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a8) {
        return new PushNotificationDeviceRegistry_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8);
    }

    public static PushNotificationDeviceRegistry newInstance(IUserStateManager iUserStateManager, ProductFlavourFeatureConfig productFlavourFeatureConfig, FirebaseTokenKeeper firebaseTokenKeeper, DeviceUserAgentIdProvider deviceUserAgentIdProvider, BuildConfigProvider buildConfigProvider, PointOfSaleSource pointOfSaleSource, DeviceRegistryService deviceRegistryService, EndpointProviderInterface endpointProviderInterface) {
        return new PushNotificationDeviceRegistry(iUserStateManager, productFlavourFeatureConfig, firebaseTokenKeeper, deviceUserAgentIdProvider, buildConfigProvider, pointOfSaleSource, deviceRegistryService, endpointProviderInterface);
    }

    @Override // xt3.InterfaceC83974a
    public PushNotificationDeviceRegistry get() {
        return newInstance(this.userStateManagerProvider.get(), this.productFlavourFeatureConfigProvider.get(), this.firebaseTokenKeeperProvider.get(), this.duaidProvider.get(), this.buildConfigProvider.get(), this.pointOfSaleSourceProvider.get(), this.deviceRegistryServiceProvider.get(), this.endpointProviderInterfaceProvider.get());
    }
}
