package com.expedia.profile.helpfeedback;

import com.expedia.profile.SharedUIWrapper;
import com.expedia.profile.fragment.SharedUIFragment_MembersInjector;
import com.expedia.profile.helpfeedback.actionhandler.HelpCenterExpediaActionHandler;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes6.dex */
public final class HelpCenterExpediaFragment_MembersInjector implements InterfaceC53110b<HelpCenterExpediaFragment> {
    private final InterfaceC83974a<HelpCenterExpediaActionHandler> actionHandlerProvider;
    private final InterfaceC83974a<SharedUIWrapper> uiWrapperProvider;

    public HelpCenterExpediaFragment_MembersInjector(InterfaceC83974a<SharedUIWrapper> interfaceC83974a, InterfaceC83974a<HelpCenterExpediaActionHandler> interfaceC83974a2) {
        this.uiWrapperProvider = interfaceC83974a;
        this.actionHandlerProvider = interfaceC83974a2;
    }

    public static InterfaceC53110b<HelpCenterExpediaFragment> create(InterfaceC83974a<SharedUIWrapper> interfaceC83974a, InterfaceC83974a<HelpCenterExpediaActionHandler> interfaceC83974a2) {
        return new HelpCenterExpediaFragment_MembersInjector(interfaceC83974a, interfaceC83974a2);
    }

    public static void injectActionHandler(HelpCenterExpediaFragment helpCenterExpediaFragment, HelpCenterExpediaActionHandler helpCenterExpediaActionHandler) {
        helpCenterExpediaFragment.actionHandler = helpCenterExpediaActionHandler;
    }

    public void injectMembers(HelpCenterExpediaFragment helpCenterExpediaFragment) {
        SharedUIFragment_MembersInjector.injectUiWrapper(helpCenterExpediaFragment, this.uiWrapperProvider.get());
        injectActionHandler(helpCenterExpediaFragment, this.actionHandlerProvider.get());
    }
}
