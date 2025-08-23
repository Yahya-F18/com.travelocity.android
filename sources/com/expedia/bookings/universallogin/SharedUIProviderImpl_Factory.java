package com.expedia.bookings.universallogin;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class SharedUIProviderImpl_Factory implements InterfaceC86007c<SharedUIProviderImpl> {
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<AbstractC84087k0> ioDispatcherProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<ULCookiesProvider> ulCookieProvider;
    private final InterfaceC83974a<UniversalLoginConfigurationSource> universalLoginConfigurationSourceProvider;
    private final InterfaceC83974a<UniversalLoginSMSOTPRemoteDataSource> universalLoginSMSOTPRemoteDataSourceProvider;

    public SharedUIProviderImpl_Factory(InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a, InterfaceC83974a<UniversalLoginConfigurationSource> interfaceC83974a2, InterfaceC83974a<ULCookiesProvider> interfaceC83974a3, InterfaceC83974a<UniversalLoginSMSOTPRemoteDataSource> interfaceC83974a4, InterfaceC83974a<AbstractC84087k0> interfaceC83974a5, InterfaceC83974a<SystemEventLogger> interfaceC83974a6, InterfaceC83974a<TnLEvaluator> interfaceC83974a7) {
        this.contextInputProvider = interfaceC83974a;
        this.universalLoginConfigurationSourceProvider = interfaceC83974a2;
        this.ulCookieProvider = interfaceC83974a3;
        this.universalLoginSMSOTPRemoteDataSourceProvider = interfaceC83974a4;
        this.ioDispatcherProvider = interfaceC83974a5;
        this.systemEventLoggerProvider = interfaceC83974a6;
        this.tnLEvaluatorProvider = interfaceC83974a7;
    }

    public static SharedUIProviderImpl_Factory create(InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a, InterfaceC83974a<UniversalLoginConfigurationSource> interfaceC83974a2, InterfaceC83974a<ULCookiesProvider> interfaceC83974a3, InterfaceC83974a<UniversalLoginSMSOTPRemoteDataSource> interfaceC83974a4, InterfaceC83974a<AbstractC84087k0> interfaceC83974a5, InterfaceC83974a<SystemEventLogger> interfaceC83974a6, InterfaceC83974a<TnLEvaluator> interfaceC83974a7) {
        return new SharedUIProviderImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7);
    }

    public static SharedUIProviderImpl newInstance(BexApiContextInputProvider bexApiContextInputProvider, UniversalLoginConfigurationSource universalLoginConfigurationSource, ULCookiesProvider uLCookiesProvider, UniversalLoginSMSOTPRemoteDataSource universalLoginSMSOTPRemoteDataSource, AbstractC84087k0 abstractC84087k0, SystemEventLogger systemEventLogger, TnLEvaluator tnLEvaluator) {
        return new SharedUIProviderImpl(bexApiContextInputProvider, universalLoginConfigurationSource, uLCookiesProvider, universalLoginSMSOTPRemoteDataSource, abstractC84087k0, systemEventLogger, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public SharedUIProviderImpl get() {
        return newInstance(this.contextInputProvider.get(), this.universalLoginConfigurationSourceProvider.get(), this.ulCookieProvider.get(), this.universalLoginSMSOTPRemoteDataSourceProvider.get(), this.ioDispatcherProvider.get(), this.systemEventLoggerProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
