package com.expedia.bookings.graphql;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.androidcommon.cookiemanagement.CookieManagementRefactorFeatureController;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.sponsoredcontent.PrivacyTrackingConfig;
import com.expedia.bookings.androidcommon.utils.DeviceTypeSource;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.utils.BexApiExposureInputs;
import com.expedia.bookings.utils.PersistentCookieManager;
import com.expedia.bookings.utils.currency.CurrencyCodeProvider;
import kotlin.coroutines.CoroutineContext;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class BexApiContextInputProviderImpl_Factory implements InterfaceC86007c<BexApiContextInputProviderImpl> {
    private final InterfaceC83974a<BexApiExposureInputs> appExposureInputsProvider;
    private final InterfaceC83974a<CookieManagementRefactorFeatureController> cookieManagementFeatureControllerProvider;
    private final InterfaceC83974a<PersistentCookieManager> cookieManagerProvider;
    private final InterfaceC83974a<CurrencyCodeProvider> currencyCodeProvider;
    private final InterfaceC83974a<DeviceTypeSource> deviceTypeSourceProvider;
    private final InterfaceC83974a<DeviceUserAgentIdProvider> deviceUserAgentIdProvider;
    private final InterfaceC83974a<CoroutineContext> dispatcherProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<PrivacyTrackingConfig> privacyTrackingConfigProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public BexApiContextInputProviderImpl_Factory(InterfaceC83974a<PersistentCookieManager> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2, InterfaceC83974a<DeviceTypeSource> interfaceC83974a3, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a4, InterfaceC83974a<IUserStateManager> interfaceC83974a5, InterfaceC83974a<CurrencyCodeProvider> interfaceC83974a6, InterfaceC83974a<BexApiExposureInputs> interfaceC83974a7, InterfaceC83974a<PrivacyTrackingConfig> interfaceC83974a8, InterfaceC83974a<CoroutineContext> interfaceC83974a9, InterfaceC83974a<CookieManagementRefactorFeatureController> interfaceC83974a10) {
        this.cookieManagerProvider = interfaceC83974a;
        this.pointOfSaleSourceProvider = interfaceC83974a2;
        this.deviceTypeSourceProvider = interfaceC83974a3;
        this.deviceUserAgentIdProvider = interfaceC83974a4;
        this.userStateManagerProvider = interfaceC83974a5;
        this.currencyCodeProvider = interfaceC83974a6;
        this.appExposureInputsProvider = interfaceC83974a7;
        this.privacyTrackingConfigProvider = interfaceC83974a8;
        this.dispatcherProvider = interfaceC83974a9;
        this.cookieManagementFeatureControllerProvider = interfaceC83974a10;
    }

    public static BexApiContextInputProviderImpl_Factory create(InterfaceC83974a<PersistentCookieManager> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2, InterfaceC83974a<DeviceTypeSource> interfaceC83974a3, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a4, InterfaceC83974a<IUserStateManager> interfaceC83974a5, InterfaceC83974a<CurrencyCodeProvider> interfaceC83974a6, InterfaceC83974a<BexApiExposureInputs> interfaceC83974a7, InterfaceC83974a<PrivacyTrackingConfig> interfaceC83974a8, InterfaceC83974a<CoroutineContext> interfaceC83974a9, InterfaceC83974a<CookieManagementRefactorFeatureController> interfaceC83974a10) {
        return new BexApiContextInputProviderImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10);
    }

    public static BexApiContextInputProviderImpl newInstance(PersistentCookieManager persistentCookieManager, PointOfSaleSource pointOfSaleSource, DeviceTypeSource deviceTypeSource, DeviceUserAgentIdProvider deviceUserAgentIdProvider, IUserStateManager iUserStateManager, CurrencyCodeProvider currencyCodeProvider, BexApiExposureInputs bexApiExposureInputs, PrivacyTrackingConfig privacyTrackingConfig, CoroutineContext coroutineContext, CookieManagementRefactorFeatureController cookieManagementRefactorFeatureController) {
        return new BexApiContextInputProviderImpl(persistentCookieManager, pointOfSaleSource, deviceTypeSource, deviceUserAgentIdProvider, iUserStateManager, currencyCodeProvider, bexApiExposureInputs, privacyTrackingConfig, coroutineContext, cookieManagementRefactorFeatureController);
    }

    @Override // xt3.InterfaceC83974a
    public BexApiContextInputProviderImpl get() {
        return newInstance(this.cookieManagerProvider.get(), this.pointOfSaleSourceProvider.get(), this.deviceTypeSourceProvider.get(), this.deviceUserAgentIdProvider.get(), this.userStateManagerProvider.get(), this.currencyCodeProvider.get(), this.appExposureInputsProvider.get(), this.privacyTrackingConfigProvider.get(), this.dispatcherProvider.get(), this.cookieManagementFeatureControllerProvider.get());
    }
}
