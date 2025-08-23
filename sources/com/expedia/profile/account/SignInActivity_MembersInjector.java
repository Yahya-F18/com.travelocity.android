package com.expedia.profile.account;

import com.expedia.account.user.IUserStateManager;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes6.dex */
public final class SignInActivity_MembersInjector implements InterfaceC53110b<SignInActivity> {
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public SignInActivity_MembersInjector(InterfaceC83974a<IUserStateManager> interfaceC83974a) {
        this.userStateManagerProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<SignInActivity> create(InterfaceC83974a<IUserStateManager> interfaceC83974a) {
        return new SignInActivity_MembersInjector(interfaceC83974a);
    }

    public static void injectUserStateManager(SignInActivity signInActivity, IUserStateManager iUserStateManager) {
        signInActivity.userStateManager = iUserStateManager;
    }

    public void injectMembers(SignInActivity signInActivity) {
        injectUserStateManager(signInActivity, this.userStateManagerProvider.get());
    }
}
