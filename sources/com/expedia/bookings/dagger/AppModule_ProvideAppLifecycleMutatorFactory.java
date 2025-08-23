package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.bookings.androidcommon.utils.AppLifecycleMutator;
import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideAppLifecycleMutatorFactory implements InterfaceC86007c<AppLifecycleMutator> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<PersistenceProvider> uniquePersistenceProvider;

    public AppModule_ProvideAppLifecycleMutatorFactory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<PersistenceProvider> interfaceC83974a2) {
        this.contextProvider = interfaceC83974a;
        this.uniquePersistenceProvider = interfaceC83974a2;
    }

    public static AppModule_ProvideAppLifecycleMutatorFactory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<PersistenceProvider> interfaceC83974a2) {
        return new AppModule_ProvideAppLifecycleMutatorFactory(interfaceC83974a, interfaceC83974a2);
    }

    public static AppLifecycleMutator provideAppLifecycleMutator(Context context, PersistenceProvider persistenceProvider) {
        return (AppLifecycleMutator) C86010f.m270122e(AppModule.INSTANCE.provideAppLifecycleMutator(context, persistenceProvider));
    }

    @Override // xt3.InterfaceC83974a
    public AppLifecycleMutator get() {
        return provideAppLifecycleMutator(this.contextProvider.get(), this.uniquePersistenceProvider.get());
    }
}
