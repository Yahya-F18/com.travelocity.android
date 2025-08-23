package com.expedia.bookings.graphql;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.sponsoredcontent.PrivacyTrackingConfig;
import com.expedia.bookings.androidcommon.utils.AppExposureInputs;
import com.expedia.bookings.androidcommon.utils.DeviceTypeSource;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.utils.currency.CurrencyCodeProvider;
import kotlin.coroutines.CoroutineContext;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ContextInputProvider_Factory implements InterfaceC86007c<ContextInputProvider> {
    private final InterfaceC83974a<AppExposureInputs> appExposureInputsProvider;
    private final InterfaceC83974a<CurrencyCodeProvider> currencyCodeProvider;
    private final InterfaceC83974a<DeviceTypeSource> deviceTypeSourceProvider;
    private final InterfaceC83974a<DeviceUserAgentIdProvider> deviceUserAgentIdProvider;
    private final InterfaceC83974a<CoroutineContext> dispatcherProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<PrivacyTrackingConfig> privacyTrackingConfigProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public ContextInputProvider_Factory(InterfaceC83974a<PointOfSaleSource> interfaceC83974a, InterfaceC83974a<DeviceTypeSource> interfaceC83974a2, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a3, InterfaceC83974a<IUserStateManager> interfaceC83974a4, InterfaceC83974a<CurrencyCodeProvider> interfaceC83974a5, InterfaceC83974a<AppExposureInputs> interfaceC83974a6, InterfaceC83974a<PrivacyTrackingConfig> interfaceC83974a7, InterfaceC83974a<CoroutineContext> interfaceC83974a8) {
        this.pointOfSaleSourceProvider = interfaceC83974a;
        this.deviceTypeSourceProvider = interfaceC83974a2;
        this.deviceUserAgentIdProvider = interfaceC83974a3;
        this.userStateManagerProvider = interfaceC83974a4;
        this.currencyCodeProvider = interfaceC83974a5;
        this.appExposureInputsProvider = interfaceC83974a6;
        this.privacyTrackingConfigProvider = interfaceC83974a7;
        this.dispatcherProvider = interfaceC83974a8;
    }

    public static ContextInputProvider_Factory create(InterfaceC83974a<PointOfSaleSource> interfaceC83974a, InterfaceC83974a<DeviceTypeSource> interfaceC83974a2, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a3, InterfaceC83974a<IUserStateManager> interfaceC83974a4, InterfaceC83974a<CurrencyCodeProvider> interfaceC83974a5, InterfaceC83974a<AppExposureInputs> interfaceC83974a6, InterfaceC83974a<PrivacyTrackingConfig> interfaceC83974a7, InterfaceC83974a<CoroutineContext> interfaceC83974a8) {
        return new ContextInputProvider_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8);
    }

    public static ContextInputProvider newInstance(PointOfSaleSource pointOfSaleSource, DeviceTypeSource deviceTypeSource, DeviceUserAgentIdProvider deviceUserAgentIdProvider, IUserStateManager iUserStateManager, CurrencyCodeProvider currencyCodeProvider, AppExposureInputs appExposureInputs, PrivacyTrackingConfig privacyTrackingConfig, CoroutineContext coroutineContext) {
        return new ContextInputProvider(pointOfSaleSource, deviceTypeSource, deviceUserAgentIdProvider, iUserStateManager, currencyCodeProvider, appExposureInputs, privacyTrackingConfig, coroutineContext);
    }

    @Override // xt3.InterfaceC83974a
    public ContextInputProvider get() {
        return newInstance(this.pointOfSaleSourceProvider.get(), this.deviceTypeSourceProvider.get(), this.deviceUserAgentIdProvider.get(), this.userStateManagerProvider.get(), this.currencyCodeProvider.get(), this.appExposureInputsProvider.get(), this.privacyTrackingConfigProvider.get(), this.dispatcherProvider.get());
    }
}
