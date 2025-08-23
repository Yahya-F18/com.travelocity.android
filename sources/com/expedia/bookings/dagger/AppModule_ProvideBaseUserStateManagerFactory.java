package com.expedia.bookings.dagger;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideBaseUserStateManagerFactory implements InterfaceC86007c<IBaseUserStateManager> {
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public AppModule_ProvideBaseUserStateManagerFactory(InterfaceC83974a<IUserStateManager> interfaceC83974a) {
        this.userStateManagerProvider = interfaceC83974a;
    }

    public static AppModule_ProvideBaseUserStateManagerFactory create(InterfaceC83974a<IUserStateManager> interfaceC83974a) {
        return new AppModule_ProvideBaseUserStateManagerFactory(interfaceC83974a);
    }

    public static IBaseUserStateManager provideBaseUserStateManager(IUserStateManager iUserStateManager) {
        return (IBaseUserStateManager) C86010f.m270122e(AppModule.INSTANCE.provideBaseUserStateManager(iUserStateManager));
    }

    @Override // xt3.InterfaceC83974a
    public IBaseUserStateManager get() {
        return provideBaseUserStateManager(this.userStateManagerProvider.get());
    }
}
