package com.expedia.bookings.inbox;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.inbox.InboxVrboFragment;
import com.expedia.bookings.utils.UserAccountRefresher;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class InboxVrboFragment_Dependencies_Factory implements InterfaceC86007c<InboxVrboFragment.Dependencies> {
    private final InterfaceC83974a<UserAccountRefresher> userAccountRefresherProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public InboxVrboFragment_Dependencies_Factory(InterfaceC83974a<IUserStateManager> interfaceC83974a, InterfaceC83974a<UserAccountRefresher> interfaceC83974a2) {
        this.userStateManagerProvider = interfaceC83974a;
        this.userAccountRefresherProvider = interfaceC83974a2;
    }

    public static InboxVrboFragment_Dependencies_Factory create(InterfaceC83974a<IUserStateManager> interfaceC83974a, InterfaceC83974a<UserAccountRefresher> interfaceC83974a2) {
        return new InboxVrboFragment_Dependencies_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static InboxVrboFragment.Dependencies newInstance(IUserStateManager iUserStateManager, UserAccountRefresher userAccountRefresher) {
        return new InboxVrboFragment.Dependencies(iUserStateManager, userAccountRefresher);
    }

    @Override // xt3.InterfaceC83974a
    public InboxVrboFragment.Dependencies get() {
        return newInstance(this.userStateManagerProvider.get(), this.userAccountRefresherProvider.get());
    }
}
