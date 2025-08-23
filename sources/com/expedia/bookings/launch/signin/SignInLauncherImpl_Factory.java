package com.expedia.bookings.launch.signin;

import com.expedia.account.user.IUserStateManager;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SignInLauncherImpl_Factory implements InterfaceC86007c<SignInLauncherImpl> {
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public SignInLauncherImpl_Factory(InterfaceC83974a<IUserStateManager> interfaceC83974a) {
        this.userStateManagerProvider = interfaceC83974a;
    }

    public static SignInLauncherImpl_Factory create(InterfaceC83974a<IUserStateManager> interfaceC83974a) {
        return new SignInLauncherImpl_Factory(interfaceC83974a);
    }

    public static SignInLauncherImpl newInstance(IUserStateManager iUserStateManager) {
        return new SignInLauncherImpl(iUserStateManager);
    }

    @Override // xt3.InterfaceC83974a
    public SignInLauncherImpl get() {
        return newInstance(this.userStateManagerProvider.get());
    }
}
