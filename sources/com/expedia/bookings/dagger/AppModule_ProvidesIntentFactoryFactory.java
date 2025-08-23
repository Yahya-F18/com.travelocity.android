package com.expedia.bookings.dagger;

import com.expedia.bookings.utils.intent.IntentFactory;
import com.expedia.bookings.utils.intent.IntentFactoryImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvidesIntentFactoryFactory implements InterfaceC86007c<IntentFactory> {
    private final InterfaceC83974a<IntentFactoryImpl> impProvider;

    public AppModule_ProvidesIntentFactoryFactory(InterfaceC83974a<IntentFactoryImpl> interfaceC83974a) {
        this.impProvider = interfaceC83974a;
    }

    public static AppModule_ProvidesIntentFactoryFactory create(InterfaceC83974a<IntentFactoryImpl> interfaceC83974a) {
        return new AppModule_ProvidesIntentFactoryFactory(interfaceC83974a);
    }

    public static IntentFactory providesIntentFactory(IntentFactoryImpl intentFactoryImpl) {
        return (IntentFactory) C86010f.m270122e(AppModule.INSTANCE.providesIntentFactory(intentFactoryImpl));
    }

    @Override // xt3.InterfaceC83974a
    public IntentFactory get() {
        return providesIntentFactory(this.impProvider.get());
    }
}
