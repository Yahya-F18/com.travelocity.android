package com.expedia.bookings.dagger;

import com.expedia.bookings.services.chatbot.ChatBotRemoteDataSource;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import java.util.List;
import md0.ChatbotIntentValueInput;
import p708wl.ChatbotConfigQuery;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvideChatbotRefreshableRepoFactory implements InterfaceC86007c<RefreshableEGResultRepo<List<ChatbotIntentValueInput>, ChatbotConfigQuery.ChatbotConfig>> {
    private final InterfaceC83974a<ChatBotRemoteDataSource> remoteDataSourceProvider;

    public RepoModule_ProvideChatbotRefreshableRepoFactory(InterfaceC83974a<ChatBotRemoteDataSource> interfaceC83974a) {
        this.remoteDataSourceProvider = interfaceC83974a;
    }

    public static RepoModule_ProvideChatbotRefreshableRepoFactory create(InterfaceC83974a<ChatBotRemoteDataSource> interfaceC83974a) {
        return new RepoModule_ProvideChatbotRefreshableRepoFactory(interfaceC83974a);
    }

    public static RefreshableEGResultRepo<List<ChatbotIntentValueInput>, ChatbotConfigQuery.ChatbotConfig> provideChatbotRefreshableRepo(ChatBotRemoteDataSource chatBotRemoteDataSource) {
        return (RefreshableEGResultRepo) C86010f.m270122e(RepoModule.INSTANCE.provideChatbotRefreshableRepo(chatBotRemoteDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public RefreshableEGResultRepo<List<ChatbotIntentValueInput>, ChatbotConfigQuery.ChatbotConfig> get() {
        return provideChatbotRefreshableRepo(this.remoteDataSourceProvider.get());
    }
}
