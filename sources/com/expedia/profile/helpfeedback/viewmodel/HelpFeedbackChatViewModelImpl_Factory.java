package com.expedia.profile.helpfeedback.viewmodel;

import com.expedia.bookings.services.chatbot.ChatBotRepo;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class HelpFeedbackChatViewModelImpl_Factory implements InterfaceC86007c<HelpFeedbackChatViewModelImpl> {
    private final InterfaceC83974a<ChatBotRepo> chatBotRepoProvider;

    public HelpFeedbackChatViewModelImpl_Factory(InterfaceC83974a<ChatBotRepo> interfaceC83974a) {
        this.chatBotRepoProvider = interfaceC83974a;
    }

    public static HelpFeedbackChatViewModelImpl_Factory create(InterfaceC83974a<ChatBotRepo> interfaceC83974a) {
        return new HelpFeedbackChatViewModelImpl_Factory(interfaceC83974a);
    }

    public static HelpFeedbackChatViewModelImpl newInstance(ChatBotRepo chatBotRepo) {
        return new HelpFeedbackChatViewModelImpl(chatBotRepo);
    }

    @Override // xt3.InterfaceC83974a
    public HelpFeedbackChatViewModelImpl get() {
        return newInstance(this.chatBotRepoProvider.get());
    }
}
