package com.expedia.bookings.sdui.chatbot;

import com.expedia.bookings.services.chatbot.ChatBotRepo;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsChatBotUrlDialogViewModelImpl_Factory implements InterfaceC86007c<TripsChatBotUrlDialogViewModelImpl> {
    private final InterfaceC83974a<ChatBotRepo> chatBotRepoProvider;

    public TripsChatBotUrlDialogViewModelImpl_Factory(InterfaceC83974a<ChatBotRepo> interfaceC83974a) {
        this.chatBotRepoProvider = interfaceC83974a;
    }

    public static TripsChatBotUrlDialogViewModelImpl_Factory create(InterfaceC83974a<ChatBotRepo> interfaceC83974a) {
        return new TripsChatBotUrlDialogViewModelImpl_Factory(interfaceC83974a);
    }

    public static TripsChatBotUrlDialogViewModelImpl newInstance(ChatBotRepo chatBotRepo) {
        return new TripsChatBotUrlDialogViewModelImpl(chatBotRepo);
    }

    @Override // xt3.InterfaceC83974a
    public TripsChatBotUrlDialogViewModelImpl get() {
        return newInstance(this.chatBotRepoProvider.get());
    }
}
