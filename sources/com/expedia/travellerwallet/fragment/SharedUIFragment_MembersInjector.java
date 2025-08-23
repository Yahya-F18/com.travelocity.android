package com.expedia.travellerwallet.fragment;

import com.expedia.travellerwallet.SharedUIWrapper;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes6.dex */
public final class SharedUIFragment_MembersInjector implements InterfaceC53110b<SharedUIFragment> {
    private final InterfaceC83974a<SharedUIWrapper> uiWrapperProvider;

    public SharedUIFragment_MembersInjector(InterfaceC83974a<SharedUIWrapper> interfaceC83974a) {
        this.uiWrapperProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<SharedUIFragment> create(InterfaceC83974a<SharedUIWrapper> interfaceC83974a) {
        return new SharedUIFragment_MembersInjector(interfaceC83974a);
    }

    public static void injectUiWrapper(SharedUIFragment sharedUIFragment, SharedUIWrapper sharedUIWrapper) {
        sharedUIFragment.uiWrapper = sharedUIWrapper;
    }

    public void injectMembers(SharedUIFragment sharedUIFragment) {
        injectUiWrapper(sharedUIFragment, this.uiWrapperProvider.get());
    }
}
