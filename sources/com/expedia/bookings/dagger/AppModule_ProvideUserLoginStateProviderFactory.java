package com.expedia.bookings.dagger;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.itin.utils.IUserLoginStateProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideUserLoginStateProviderFactory implements InterfaceC86007c<IUserLoginStateProvider> {
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public AppModule_ProvideUserLoginStateProviderFactory(InterfaceC83974a<IUserStateManager> interfaceC83974a) {
        this.userStateManagerProvider = interfaceC83974a;
    }

    public static AppModule_ProvideUserLoginStateProviderFactory create(InterfaceC83974a<IUserStateManager> interfaceC83974a) {
        return new AppModule_ProvideUserLoginStateProviderFactory(interfaceC83974a);
    }

    public static IUserLoginStateProvider provideUserLoginStateProvider(IUserStateManager iUserStateManager) {
        return (IUserLoginStateProvider) C86010f.m270122e(AppModule.INSTANCE.provideUserLoginStateProvider(iUserStateManager));
    }

    @Override // xt3.InterfaceC83974a
    public IUserLoginStateProvider get() {
        return provideUserLoginStateProvider(this.userStateManagerProvider.get());
    }
}
