package com.expedia.bookings.launch.chatbot;

import com.expedia.analytics.tracking.data.UISPrimePageDataProvider;
import com.expedia.bookings.services.chatbot.ChatBotRepo;
import com.expedia.bookings.tracking.ChatBotTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ChatBotUrlDialogFragmentViewModelImpl_Factory implements InterfaceC86007c<ChatBotUrlDialogFragmentViewModelImpl> {
    private final InterfaceC83974a<ChatBotRepo> chatBotRepoProvider;
    private final InterfaceC83974a<ChatBotTracking> chatBotTrackingProvider;
    private final InterfaceC83974a<UISPrimePageDataProvider> pageDataProvider;

    public ChatBotUrlDialogFragmentViewModelImpl_Factory(InterfaceC83974a<ChatBotTracking> interfaceC83974a, InterfaceC83974a<UISPrimePageDataProvider> interfaceC83974a2, InterfaceC83974a<ChatBotRepo> interfaceC83974a3) {
        this.chatBotTrackingProvider = interfaceC83974a;
        this.pageDataProvider = interfaceC83974a2;
        this.chatBotRepoProvider = interfaceC83974a3;
    }

    public static ChatBotUrlDialogFragmentViewModelImpl_Factory create(InterfaceC83974a<ChatBotTracking> interfaceC83974a, InterfaceC83974a<UISPrimePageDataProvider> interfaceC83974a2, InterfaceC83974a<ChatBotRepo> interfaceC83974a3) {
        return new ChatBotUrlDialogFragmentViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static ChatBotUrlDialogFragmentViewModelImpl newInstance(ChatBotTracking chatBotTracking, UISPrimePageDataProvider uISPrimePageDataProvider, ChatBotRepo chatBotRepo) {
        return new ChatBotUrlDialogFragmentViewModelImpl(chatBotTracking, uISPrimePageDataProvider, chatBotRepo);
    }

    @Override // xt3.InterfaceC83974a
    public ChatBotUrlDialogFragmentViewModelImpl get() {
        return newInstance(this.chatBotTrackingProvider.get(), this.pageDataProvider.get(), this.chatBotRepoProvider.get());
    }
}
