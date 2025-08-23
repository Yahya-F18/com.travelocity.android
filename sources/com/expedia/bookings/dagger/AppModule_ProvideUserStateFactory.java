package com.expedia.bookings.dagger;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.platformfeatures.user.UserState;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideUserStateFactory implements InterfaceC86007c<UserState> {
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public AppModule_ProvideUserStateFactory(InterfaceC83974a<IUserStateManager> interfaceC83974a) {
        this.userStateManagerProvider = interfaceC83974a;
    }

    public static AppModule_ProvideUserStateFactory create(InterfaceC83974a<IUserStateManager> interfaceC83974a) {
        return new AppModule_ProvideUserStateFactory(interfaceC83974a);
    }

    public static UserState provideUserState(IUserStateManager iUserStateManager) {
        return (UserState) C86010f.m270122e(AppModule.INSTANCE.provideUserState(iUserStateManager));
    }

    @Override // xt3.InterfaceC83974a
    public UserState get() {
        return provideUserState(this.userStateManagerProvider.get());
    }
}
