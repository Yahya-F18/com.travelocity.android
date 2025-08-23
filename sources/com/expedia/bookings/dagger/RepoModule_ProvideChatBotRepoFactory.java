package com.expedia.bookings.dagger;

import com.expedia.bookings.services.chatbot.ChatBotRepo;
import com.expedia.bookings.services.chatbot.ChatBotRepoImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvideChatBotRepoFactory implements InterfaceC86007c<ChatBotRepo> {
    private final InterfaceC83974a<ChatBotRepoImpl> implProvider;

    public RepoModule_ProvideChatBotRepoFactory(InterfaceC83974a<ChatBotRepoImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static RepoModule_ProvideChatBotRepoFactory create(InterfaceC83974a<ChatBotRepoImpl> interfaceC83974a) {
        return new RepoModule_ProvideChatBotRepoFactory(interfaceC83974a);
    }

    public static ChatBotRepo provideChatBotRepo(ChatBotRepoImpl chatBotRepoImpl) {
        return (ChatBotRepo) C86010f.m270122e(RepoModule.INSTANCE.provideChatBotRepo(chatBotRepoImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ChatBotRepo get() {
        return provideChatBotRepo(this.implProvider.get());
    }
}
