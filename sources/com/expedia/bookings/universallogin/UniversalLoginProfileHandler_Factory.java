package com.expedia.bookings.universallogin;

import com.expedia.account.user.IUserStateManager;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class UniversalLoginProfileHandler_Factory implements InterfaceC86007c<UniversalLoginProfileHandler> {
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public UniversalLoginProfileHandler_Factory(InterfaceC83974a<IUserStateManager> interfaceC83974a) {
        this.userStateManagerProvider = interfaceC83974a;
    }

    public static UniversalLoginProfileHandler_Factory create(InterfaceC83974a<IUserStateManager> interfaceC83974a) {
        return new UniversalLoginProfileHandler_Factory(interfaceC83974a);
    }

    public static UniversalLoginProfileHandler newInstance(IUserStateManager iUserStateManager) {
        return new UniversalLoginProfileHandler(iUserStateManager);
    }

    @Override // xt3.InterfaceC83974a
    public UniversalLoginProfileHandler get() {
        return newInstance(this.userStateManagerProvider.get());
    }
}
