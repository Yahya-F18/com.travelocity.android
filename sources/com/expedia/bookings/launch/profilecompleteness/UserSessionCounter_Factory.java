package com.expedia.bookings.launch.profilecompleteness;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UserSessionCounter_Factory implements InterfaceC86007c<UserSessionCounter> {
    private final InterfaceC83974a<ProfileCompletenessFlags> flagsProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public UserSessionCounter_Factory(InterfaceC83974a<ProfileCompletenessFlags> interfaceC83974a, InterfaceC83974a<IUserStateManager> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3) {
        this.flagsProvider = interfaceC83974a;
        this.userStateManagerProvider = interfaceC83974a2;
        this.tnLEvaluatorProvider = interfaceC83974a3;
    }

    public static UserSessionCounter_Factory create(InterfaceC83974a<ProfileCompletenessFlags> interfaceC83974a, InterfaceC83974a<IUserStateManager> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3) {
        return new UserSessionCounter_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static UserSessionCounter newInstance(ProfileCompletenessFlags profileCompletenessFlags, IUserStateManager iUserStateManager, TnLEvaluator tnLEvaluator) {
        return new UserSessionCounter(profileCompletenessFlags, iUserStateManager, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public UserSessionCounter get() {
        return newInstance(this.flagsProvider.get(), this.userStateManagerProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
