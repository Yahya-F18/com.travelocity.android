package com.expedia.bookings.services.chatbot;

import aw3.InterfaceC5604i;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphQLCoroutinesClient;
import com.expedia.bookings.services.graphql.GraphqlClient;
import com.expedia.cars.utils.Navigation;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46469e;
import md0.ChatbotIntentValueInput;
import md0.ClientInfoInput;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import p708wl.ChatbotConfigQuery;

/* compiled from: ChatBotRemoteDataSource.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J$\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0096@¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/services/chatbot/ChatBotRemoteDataSourceImpl;", "Lcom/expedia/bookings/services/chatbot/ChatBotRemoteDataSource;", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "apolloClient", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "coroutinesClient", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "<init>", "(Lcom/expedia/bookings/services/graphql/GraphqlClient;Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "Lmd0/u40;", "contextInput", "()Lmd0/u40;", "", "Lmd0/oz;", "intentMessage", "Law3/i;", "Lma/e;", "Lwl/a$d;", "chatbotConfig", "(Ljava/util/List;)Law3/i;", Navigation.CAR_SEARCH_PARAMS, "fetch", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ChatBotRemoteDataSourceImpl implements ChatBotRemoteDataSource {

    @NotNull
    private final GraphqlClient apolloClient;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    @NotNull
    private final GraphQLCoroutinesClient coroutinesClient;

    public ChatBotRemoteDataSourceImpl(@NotNull GraphqlClient apolloClient, @NotNull GraphQLCoroutinesClient coroutinesClient, @NotNull BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        Intrinsics.checkNotNullParameter(coroutinesClient, "coroutinesClient");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        this.apolloClient = apolloClient;
        this.coroutinesClient = coroutinesClient;
        this.contextInputProvider = contextInputProvider;
    }

    private final ContextInput contextInput() {
        return this.contextInputProvider.getContextInput();
    }

    @Override // com.expedia.bookings.services.chatbot.ChatBotRemoteDataSource
    @NotNull
    public InterfaceC5604i<C46469e<ChatbotConfigQuery.Data>> chatbotConfig(@NotNull List<ChatbotIntentValueInput> intentMessage) {
        Intrinsics.checkNotNullParameter(intentMessage, "intentMessage");
        ContextInput contextInput = contextInput();
        ClientInfoInput clientInfoInputM146515a = this.contextInputProvider.getContextInput().m158959c().m146515a();
        String name = clientInfoInputM146515a != null ? clientInfoInputM146515a.getName() : null;
        if (name == null) {
            name = "";
        }
        return GraphqlClient.DefaultImpls.query$default(this.apolloClient, new ChatbotConfigQuery(contextInput, name, new AbstractC46506w0.Present(intentMessage)), null, null, 6, null);
    }

    @Override // com.expedia.bookings.services.repo.EGNetworkDataSource
    public /* bridge */ /* synthetic */ Object fetch(Object obj, Continuation continuation) {
        return fetch((List<ChatbotIntentValueInput>) obj, (Continuation<? super C46469e<ChatbotConfigQuery.Data>>) continuation);
    }

    public Object fetch(@NotNull List<ChatbotIntentValueInput> list, @NotNull Continuation<? super C46469e<ChatbotConfigQuery.Data>> continuation) {
        ContextInput contextInput = contextInput();
        ClientInfoInput clientInfoInputM146515a = this.contextInputProvider.getContextInput().m158959c().m146515a();
        String name = clientInfoInputM146515a != null ? clientInfoInputM146515a.getName() : null;
        if (name == null) {
            name = "";
        }
        return GraphQLCoroutinesClient.DefaultImpls.query$default(this.coroutinesClient, new ChatbotConfigQuery(contextInput, name, new AbstractC46506w0.Present(list)), null, null, continuation, 6, null);
    }
}
