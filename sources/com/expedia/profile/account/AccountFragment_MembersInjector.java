package com.expedia.profile.account;

import androidx.view.C4095g1;
import com.expedia.account.user.IUserStateManager;
import com.expedia.profile.SharedUIWrapper;
import com.expedia.profile.fragment.SharedUIFragment_MembersInjector;
import com.expedia.profile.profilecompleteness.ProfileCompletenessCardDismissManagerImpl;
import com.p063eg.clickstream.debugger.EventValidator;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes6.dex */
public final class AccountFragment_MembersInjector implements InterfaceC53110b<AccountFragment> {
    private final InterfaceC83974a<EventValidator> eventValidatorProvider;
    private final InterfaceC83974a<ProfileCompletenessCardDismissManagerImpl> profileCompletenessCardDismissManagerProvider;
    private final InterfaceC83974a<SharedUIWrapper> uiWrapperProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;
    private final InterfaceC83974a<C4095g1.c> viewModelProvider;

    public AccountFragment_MembersInjector(InterfaceC83974a<SharedUIWrapper> interfaceC83974a, InterfaceC83974a<C4095g1.c> interfaceC83974a2, InterfaceC83974a<IUserStateManager> interfaceC83974a3, InterfaceC83974a<EventValidator> interfaceC83974a4, InterfaceC83974a<ProfileCompletenessCardDismissManagerImpl> interfaceC83974a5) {
        this.uiWrapperProvider = interfaceC83974a;
        this.viewModelProvider = interfaceC83974a2;
        this.userStateManagerProvider = interfaceC83974a3;
        this.eventValidatorProvider = interfaceC83974a4;
        this.profileCompletenessCardDismissManagerProvider = interfaceC83974a5;
    }

    public static InterfaceC53110b<AccountFragment> create(InterfaceC83974a<SharedUIWrapper> interfaceC83974a, InterfaceC83974a<C4095g1.c> interfaceC83974a2, InterfaceC83974a<IUserStateManager> interfaceC83974a3, InterfaceC83974a<EventValidator> interfaceC83974a4, InterfaceC83974a<ProfileCompletenessCardDismissManagerImpl> interfaceC83974a5) {
        return new AccountFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static void injectEventValidator(AccountFragment accountFragment, EventValidator eventValidator) {
        accountFragment.eventValidator = eventValidator;
    }

    public static void injectProfileCompletenessCardDismissManager(AccountFragment accountFragment, ProfileCompletenessCardDismissManagerImpl profileCompletenessCardDismissManagerImpl) {
        accountFragment.profileCompletenessCardDismissManager = profileCompletenessCardDismissManagerImpl;
    }

    public static void injectUserStateManager(AccountFragment accountFragment, IUserStateManager iUserStateManager) {
        accountFragment.userStateManager = iUserStateManager;
    }

    public static void injectViewModelProvider(AccountFragment accountFragment, C4095g1.c cVar) {
        accountFragment.viewModelProvider = cVar;
    }

    public void injectMembers(AccountFragment accountFragment) {
        SharedUIFragment_MembersInjector.injectUiWrapper(accountFragment, this.uiWrapperProvider.get());
        injectViewModelProvider(accountFragment, this.viewModelProvider.get());
        injectUserStateManager(accountFragment, this.userStateManagerProvider.get());
        injectEventValidator(accountFragment, this.eventValidatorProvider.get());
        injectProfileCompletenessCardDismissManager(accountFragment, this.profileCompletenessCardDismissManagerProvider.get());
    }
}
