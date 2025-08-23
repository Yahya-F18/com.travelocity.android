package com.expedia.analytics.legacy;

import com.expedia.analytics.legacy.omnitureData.UISPrimeDataMapper;
import com.expedia.analytics.tracking.uisPrime.UISPrimeService;
import com.expedia.analytics.tracking.uisPrime.UUIDProvider;
import com.expedia.analytics.tracking.uisPrime.UserDataProvider;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class UISPrimeProviderImpl_Factory implements InterfaceC86007c<UISPrimeProviderImpl> {
    private final InterfaceC83974a<UISPrimeDataMapper> dataMapperProvider;
    private final InterfaceC83974a<FeatureSource> featureSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<UISPrimeService> uisPrimeLoggerProvider;
    private final InterfaceC83974a<UserDataProvider> userDataProvider;
    private final InterfaceC83974a<UUIDProvider> uuidProvider;

    public UISPrimeProviderImpl_Factory(InterfaceC83974a<UISPrimeDataMapper> interfaceC83974a, InterfaceC83974a<UISPrimeService> interfaceC83974a2, InterfaceC83974a<FeatureSource> interfaceC83974a3, InterfaceC83974a<UUIDProvider> interfaceC83974a4, InterfaceC83974a<UserDataProvider> interfaceC83974a5, InterfaceC83974a<TnLEvaluator> interfaceC83974a6) {
        this.dataMapperProvider = interfaceC83974a;
        this.uisPrimeLoggerProvider = interfaceC83974a2;
        this.featureSourceProvider = interfaceC83974a3;
        this.uuidProvider = interfaceC83974a4;
        this.userDataProvider = interfaceC83974a5;
        this.tnLEvaluatorProvider = interfaceC83974a6;
    }

    public static UISPrimeProviderImpl_Factory create(InterfaceC83974a<UISPrimeDataMapper> interfaceC83974a, InterfaceC83974a<UISPrimeService> interfaceC83974a2, InterfaceC83974a<FeatureSource> interfaceC83974a3, InterfaceC83974a<UUIDProvider> interfaceC83974a4, InterfaceC83974a<UserDataProvider> interfaceC83974a5, InterfaceC83974a<TnLEvaluator> interfaceC83974a6) {
        return new UISPrimeProviderImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static UISPrimeProviderImpl newInstance(UISPrimeDataMapper uISPrimeDataMapper, UISPrimeService uISPrimeService, FeatureSource featureSource, UUIDProvider uUIDProvider, UserDataProvider userDataProvider, TnLEvaluator tnLEvaluator) {
        return new UISPrimeProviderImpl(uISPrimeDataMapper, uISPrimeService, featureSource, uUIDProvider, userDataProvider, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public UISPrimeProviderImpl get() {
        return newInstance(this.dataMapperProvider.get(), this.uisPrimeLoggerProvider.get(), this.featureSourceProvider.get(), this.uuidProvider.get(), this.userDataProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
