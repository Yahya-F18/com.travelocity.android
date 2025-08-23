package com.expedia.bookings.androidcommon.chatbot;

import androidx.view.C4095g1;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes3.dex */
public final class AbstractChatBotUrlDialogFragment_MembersInjector implements InterfaceC53110b<AbstractChatBotUrlDialogFragment> {
    private final InterfaceC83974a<C4095g1.c> viewModelFactoryProvider;

    public AbstractChatBotUrlDialogFragment_MembersInjector(InterfaceC83974a<C4095g1.c> interfaceC83974a) {
        this.viewModelFactoryProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<AbstractChatBotUrlDialogFragment> create(InterfaceC83974a<C4095g1.c> interfaceC83974a) {
        return new AbstractChatBotUrlDialogFragment_MembersInjector(interfaceC83974a);
    }

    public static void injectViewModelFactory(AbstractChatBotUrlDialogFragment abstractChatBotUrlDialogFragment, C4095g1.c cVar) {
        abstractChatBotUrlDialogFragment.viewModelFactory = cVar;
    }

    public void injectMembers(AbstractChatBotUrlDialogFragment abstractChatBotUrlDialogFragment) {
        injectViewModelFactory(abstractChatBotUrlDialogFragment, this.viewModelFactoryProvider.get());
    }
}
