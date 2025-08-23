package com.expedia.communications.fragment;

import com.expedia.communications.p109vm.InboxViewModel;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class InboxFragment_MembersInjector implements InterfaceC53110b<InboxFragment> {
    private final InterfaceC83974a<InboxViewModel> p0Provider;

    public InboxFragment_MembersInjector(InterfaceC83974a<InboxViewModel> interfaceC83974a) {
        this.p0Provider = interfaceC83974a;
    }

    public static InterfaceC53110b<InboxFragment> create(InterfaceC83974a<InboxViewModel> interfaceC83974a) {
        return new InboxFragment_MembersInjector(interfaceC83974a);
    }

    public static void injectSetInboxViewModel(InboxFragment inboxFragment, InboxViewModel inboxViewModel) {
        inboxFragment.setInboxViewModel(inboxViewModel);
    }

    public void injectMembers(InboxFragment inboxFragment) {
        injectSetInboxViewModel(inboxFragment, this.p0Provider.get());
    }
}
