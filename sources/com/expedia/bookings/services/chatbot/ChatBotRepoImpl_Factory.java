package com.expedia.bookings.services.chatbot;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ChatBotRepoImpl_Factory implements InterfaceC86007c<ChatBotRepoImpl> {
    private final InterfaceC83974a<ChatBotRemoteDataSource> remoteDataSourceProvider;

    public ChatBotRepoImpl_Factory(InterfaceC83974a<ChatBotRemoteDataSource> interfaceC83974a) {
        this.remoteDataSourceProvider = interfaceC83974a;
    }

    public static ChatBotRepoImpl_Factory create(InterfaceC83974a<ChatBotRemoteDataSource> interfaceC83974a) {
        return new ChatBotRepoImpl_Factory(interfaceC83974a);
    }

    public static ChatBotRepoImpl newInstance(ChatBotRemoteDataSource chatBotRemoteDataSource) {
        return new ChatBotRepoImpl(chatBotRemoteDataSource);
    }

    @Override // xt3.InterfaceC83974a
    public ChatBotRepoImpl get() {
        return newInstance(this.remoteDataSourceProvider.get());
    }
}
