package com.expedia.bookings.dagger;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.platformfeatures.user.UserSignOutManager;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideUserSignOutManagerFactory implements InterfaceC86007c<UserSignOutManager> {
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public AppModule_ProvideUserSignOutManagerFactory(InterfaceC83974a<IUserStateManager> interfaceC83974a) {
        this.userStateManagerProvider = interfaceC83974a;
    }

    public static AppModule_ProvideUserSignOutManagerFactory create(InterfaceC83974a<IUserStateManager> interfaceC83974a) {
        return new AppModule_ProvideUserSignOutManagerFactory(interfaceC83974a);
    }

    public static UserSignOutManager provideUserSignOutManager(IUserStateManager iUserStateManager) {
        return (UserSignOutManager) C86010f.m270122e(AppModule.INSTANCE.provideUserSignOutManager(iUserStateManager));
    }

    @Override // xt3.InterfaceC83974a
    public UserSignOutManager get() {
        return provideUserSignOutManager(this.userStateManagerProvider.get());
    }
}
