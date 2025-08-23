package com.expedia.communications.activity;

import androidx.view.C4095g1;
import com.expedia.bookings.utils.navigation.DeepLinkActionHandler;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class ConversationActivity_MembersInjector implements InterfaceC53110b<ConversationActivity> {
    private final InterfaceC83974a<DeepLinkActionHandler> deepLinkActionHandlerProvider;
    private final InterfaceC83974a<C4095g1.c> viewModelFactoryProvider;

    public ConversationActivity_MembersInjector(InterfaceC83974a<C4095g1.c> interfaceC83974a, InterfaceC83974a<DeepLinkActionHandler> interfaceC83974a2) {
        this.viewModelFactoryProvider = interfaceC83974a;
        this.deepLinkActionHandlerProvider = interfaceC83974a2;
    }

    public static InterfaceC53110b<ConversationActivity> create(InterfaceC83974a<C4095g1.c> interfaceC83974a, InterfaceC83974a<DeepLinkActionHandler> interfaceC83974a2) {
        return new ConversationActivity_MembersInjector(interfaceC83974a, interfaceC83974a2);
    }

    public static void injectDeepLinkActionHandler(ConversationActivity conversationActivity, DeepLinkActionHandler deepLinkActionHandler) {
        conversationActivity.deepLinkActionHandler = deepLinkActionHandler;
    }

    public static void injectViewModelFactory(ConversationActivity conversationActivity, C4095g1.c cVar) {
        conversationActivity.viewModelFactory = cVar;
    }

    public void injectMembers(ConversationActivity conversationActivity) {
        injectViewModelFactory(conversationActivity, this.viewModelFactoryProvider.get());
        injectDeepLinkActionHandler(conversationActivity, this.deepLinkActionHandlerProvider.get());
    }
}
