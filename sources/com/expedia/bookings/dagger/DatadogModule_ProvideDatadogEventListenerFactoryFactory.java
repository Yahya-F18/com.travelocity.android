package com.expedia.bookings.dagger;

import sg0.C68665a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DatadogModule_ProvideDatadogEventListenerFactoryFactory implements InterfaceC86007c<C68665a.a> {

    public static final class InstanceHolder {
        private static final DatadogModule_ProvideDatadogEventListenerFactoryFactory INSTANCE = new DatadogModule_ProvideDatadogEventListenerFactoryFactory();

        private InstanceHolder() {
        }
    }

    public static DatadogModule_ProvideDatadogEventListenerFactoryFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static C68665a.a provideDatadogEventListenerFactory() {
        return (C68665a.a) C86010f.m270122e(DatadogModule.INSTANCE.provideDatadogEventListenerFactory());
    }

    @Override // xt3.InterfaceC83974a
    public C68665a.a get() {
        return provideDatadogEventListenerFactory();
    }
}
