package com.expedia.bookings.dagger;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.universallogin.ULCookiesProvider;
import com.expedia.bookings.universallogin.UniversalLoginConfigurationSource;
import com.expedia.bookings.universallogin.UniversalLoginSMSOTPRemoteDataSource;
import d23.InterfaceC21201c;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UniversalLoginModule_ProvideSharedUIProviderFactory implements InterfaceC86007c<InterfaceC21201c> {
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final UniversalLoginModule module;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<UniversalLoginConfigurationSource> ulConfigurationProvider;
    private final InterfaceC83974a<ULCookiesProvider> ulCookiesProvider;
    private final InterfaceC83974a<UniversalLoginSMSOTPRemoteDataSource> universalLoginSMSOTPRemoteDataSourceProvider;

    public UniversalLoginModule_ProvideSharedUIProviderFactory(UniversalLoginModule universalLoginModule, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a, InterfaceC83974a<UniversalLoginConfigurationSource> interfaceC83974a2, InterfaceC83974a<ULCookiesProvider> interfaceC83974a3, InterfaceC83974a<UniversalLoginSMSOTPRemoteDataSource> interfaceC83974a4, InterfaceC83974a<SystemEventLogger> interfaceC83974a5, InterfaceC83974a<TnLEvaluator> interfaceC83974a6) {
        this.module = universalLoginModule;
        this.contextInputProvider = interfaceC83974a;
        this.ulConfigurationProvider = interfaceC83974a2;
        this.ulCookiesProvider = interfaceC83974a3;
        this.universalLoginSMSOTPRemoteDataSourceProvider = interfaceC83974a4;
        this.systemEventLoggerProvider = interfaceC83974a5;
        this.tnLEvaluatorProvider = interfaceC83974a6;
    }

    public static UniversalLoginModule_ProvideSharedUIProviderFactory create(UniversalLoginModule universalLoginModule, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a, InterfaceC83974a<UniversalLoginConfigurationSource> interfaceC83974a2, InterfaceC83974a<ULCookiesProvider> interfaceC83974a3, InterfaceC83974a<UniversalLoginSMSOTPRemoteDataSource> interfaceC83974a4, InterfaceC83974a<SystemEventLogger> interfaceC83974a5, InterfaceC83974a<TnLEvaluator> interfaceC83974a6) {
        return new UniversalLoginModule_ProvideSharedUIProviderFactory(universalLoginModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static InterfaceC21201c provideSharedUIProvider(UniversalLoginModule universalLoginModule, BexApiContextInputProvider bexApiContextInputProvider, UniversalLoginConfigurationSource universalLoginConfigurationSource, ULCookiesProvider uLCookiesProvider, UniversalLoginSMSOTPRemoteDataSource universalLoginSMSOTPRemoteDataSource, SystemEventLogger systemEventLogger, TnLEvaluator tnLEvaluator) {
        return (InterfaceC21201c) C86010f.m270122e(universalLoginModule.provideSharedUIProvider(bexApiContextInputProvider, universalLoginConfigurationSource, uLCookiesProvider, universalLoginSMSOTPRemoteDataSource, systemEventLogger, tnLEvaluator));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC21201c get() {
        return provideSharedUIProvider(this.module, this.contextInputProvider.get(), this.ulConfigurationProvider.get(), this.ulCookiesProvider.get(), this.universalLoginSMSOTPRemoteDataSourceProvider.get(), this.systemEventLoggerProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
