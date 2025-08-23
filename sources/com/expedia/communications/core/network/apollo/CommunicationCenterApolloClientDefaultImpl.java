package com.expedia.communications.core.network.apollo;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphQLCoroutinesClient;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.communications.inbox.CommunicationCenterBucketingUtil;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.communications.util.DarkModeChecker;
import com.expedia.communications.util.PushNotificationsEnableChecker;
import java.util.List;
import jg1.CommunicationCenterConversationByIdQuery;
import jg1.CommunicationCenterConversationsListQuery;
import jg1.CommunicationCenterEntryPointQuery;
import jg1.CommunicationCenterQuery;
import jg1.CommunicationCenterQueryCreateOrResumeConversationQuery;
import jg1.CommunicationCenterUpdateNotificationsStateMutation;
import jg1.UpdateConversationStateMutation;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46469e;
import md0.ContextInput;
import md0.OptionalContextInput;
import md0.TripInfoContextInput;
import md0.f30;
import org.jetbrains.annotations.NotNull;
import p703wg.CreateTripInviteMutation;

/* compiled from: CommunicationCenterApolloClient.kt */
@Metadata(m122959d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000eH\u0096@¢\u0006\u0004\b\u0013\u0010\u0011J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u000eH\u0096@¢\u0006\u0004\b\u0015\u0010\u0011J2\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000e2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0016H\u0096@¢\u0006\u0004\b\u001b\u0010\u001cJ\u001e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u000e2\u0006\u0010\u001d\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b\u001f\u0010 J,\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u000e2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00160!2\u0006\u0010$\u001a\u00020#H\u0096@¢\u0006\u0004\b&\u0010'J<\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u000e2\b\u0010(\u001a\u0004\u0018\u00010\u00162\b\u0010)\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001d\u001a\u00020\u00162\b\u0010*\u001a\u0004\u0018\u00010\u0016H\u0096@¢\u0006\u0004\b,\u0010-J\u001e\u00100\u001a\b\u0012\u0004\u0012\u00020/0\u000e2\u0006\u0010.\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b0\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00101R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00102R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00103R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00104R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00105¨\u00066"}, m122960d2 = {"Lcom/expedia/communications/core/network/apollo/CommunicationCenterApolloClientDefaultImpl;", "Lcom/expedia/communications/core/network/apollo/CommunicationCenterApolloClient;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextProvider", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "client", "Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;", "bucketingUtil", "Lcom/expedia/communications/util/PushNotificationsEnableChecker;", "pushNotificationsEnableChecker", "Lcom/expedia/communications/util/DarkModeChecker;", "darkModeChecker", "<init>", "(Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;Lcom/expedia/communications/util/PushNotificationsEnableChecker;Lcom/expedia/communications/util/DarkModeChecker;)V", "Lma/e;", "Ljg1/e$d;", "getCommunicationCenterQuery", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljg1/d$d;", "getCommunicationCenterEntryPointQuery", "Ljg1/b$d;", "getCommunicationCenterConversationQuery", "", "itineraryNumber", CancelUrlParams.orderNumber, "orderLineId", "Ljg1/f$f;", "createOrResumeConversation", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "Ljg1/a$f;", "getConversationById", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "notificationsIds", "Lmd0/f30;", "state", "Ljg1/g$b;", "mutateNotificationsState", "(Ljava/util/List;Lmd0/f30;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "author", "authorChannel", "sentDateTime", "Ljg1/h$b;", "mutateMessageState", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tripViewId", "Lwg/e$c;", "createConversationTripInvite", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;", "Lcom/expedia/communications/util/PushNotificationsEnableChecker;", "Lcom/expedia/communications/util/DarkModeChecker;", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CommunicationCenterApolloClientDefaultImpl implements CommunicationCenterApolloClient {
    public static final int $stable = 8;

    @NotNull
    private final CommunicationCenterBucketingUtil bucketingUtil;

    @NotNull
    private final GraphQLCoroutinesClient client;

    @NotNull
    private final BexApiContextInputProvider contextProvider;

    @NotNull
    private final DarkModeChecker darkModeChecker;

    @NotNull
    private final PushNotificationsEnableChecker pushNotificationsEnableChecker;

    public CommunicationCenterApolloClientDefaultImpl(@NotNull BexApiContextInputProvider contextProvider, @NotNull GraphQLCoroutinesClient client, @NotNull CommunicationCenterBucketingUtil bucketingUtil, @NotNull PushNotificationsEnableChecker pushNotificationsEnableChecker, @NotNull DarkModeChecker darkModeChecker) {
        Intrinsics.checkNotNullParameter(contextProvider, "contextProvider");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(bucketingUtil, "bucketingUtil");
        Intrinsics.checkNotNullParameter(pushNotificationsEnableChecker, "pushNotificationsEnableChecker");
        Intrinsics.checkNotNullParameter(darkModeChecker, "darkModeChecker");
        this.contextProvider = contextProvider;
        this.client = client;
        this.bucketingUtil = bucketingUtil;
        this.pushNotificationsEnableChecker = pushNotificationsEnableChecker;
        this.darkModeChecker = darkModeChecker;
    }

    @Override // com.expedia.communications.core.network.apollo.CommunicationCenterApolloClient
    public Object createConversationTripInvite(@NotNull String str, @NotNull Continuation<? super C46469e<CreateTripInviteMutation.Data>> continuation) {
        return GraphQLCoroutinesClient.DefaultImpls.mutation$default(this.client, new CreateTripInviteMutation(this.contextProvider.getContextInput(), str, null, 4, null), null, null, continuation, 6, null);
    }

    @Override // com.expedia.communications.core.network.apollo.CommunicationCenterApolloClient
    public Object createOrResumeConversation(@NotNull String str, String str2, String str3, @NotNull Continuation<? super C46469e<CommunicationCenterQueryCreateOrResumeConversationQuery.Data>> continuation) {
        ContextInput contextInput = this.contextProvider.getContextInput();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return GraphQLCoroutinesClient.DefaultImpls.query$default(this.client, new CommunicationCenterQueryCreateOrResumeConversationQuery(contextInput, str, companion.m146518b(new OptionalContextInput(null, null, null, null, companion.m146518b(new TripInfoContextInput(null, null, companion.m146519c(str3), companion.m146519c(str2), null, null, null, null, 243, null)), 15, null))), null, null, continuation, 6, null);
    }

    @Override // com.expedia.communications.core.network.apollo.CommunicationCenterApolloClient
    public Object getCommunicationCenterConversationQuery(@NotNull Continuation<? super C46469e<CommunicationCenterConversationsListQuery.Data>> continuation) {
        ContextInput contextInput = this.contextProvider.getContextInput();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return GraphQLCoroutinesClient.DefaultImpls.query$default(this.client, new CommunicationCenterConversationsListQuery(contextInput, companion.m146518b(new OptionalContextInput(null, companion.m146518b(Boxing.m123669a(this.darkModeChecker.isDarkModeOn())), companion.m146518b(Boxing.m123669a(this.bucketingUtil.shouldShowInboxTab())), companion.m146518b(Boxing.m123669a(this.pushNotificationsEnableChecker.arePushNotificationsEnabled())), null, 17, null))), null, null, continuation, 6, null);
    }

    @Override // com.expedia.communications.core.network.apollo.CommunicationCenterApolloClient
    public Object getCommunicationCenterEntryPointQuery(@NotNull Continuation<? super C46469e<CommunicationCenterEntryPointQuery.Data>> continuation) {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return GraphQLCoroutinesClient.DefaultImpls.query$default(this.client, new CommunicationCenterEntryPointQuery(this.contextProvider.getContextInput(), companion.m146518b(new OptionalContextInput(null, null, companion.m146518b(Boxing.m123669a(this.bucketingUtil.shouldShowInboxTab())), null, null, 27, null))), null, null, continuation, 6, null);
    }

    @Override // com.expedia.communications.core.network.apollo.CommunicationCenterApolloClient
    public Object getCommunicationCenterQuery(@NotNull Continuation<? super C46469e<CommunicationCenterQuery.Data>> continuation) {
        ContextInput contextInput = this.contextProvider.getContextInput();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return GraphQLCoroutinesClient.DefaultImpls.query$default(this.client, new CommunicationCenterQuery(contextInput, companion.m146518b(new OptionalContextInput(null, companion.m146518b(Boxing.m123669a(this.darkModeChecker.isDarkModeOn())), companion.m146518b(Boxing.m123669a(this.bucketingUtil.shouldShowInboxTab())), companion.m146518b(Boxing.m123669a(this.pushNotificationsEnableChecker.arePushNotificationsEnabled())), null, 17, null))), null, null, continuation, 6, null);
    }

    @Override // com.expedia.communications.core.network.apollo.CommunicationCenterApolloClient
    public Object getConversationById(@NotNull String str, @NotNull Continuation<? super C46469e<CommunicationCenterConversationByIdQuery.Data>> continuation) {
        return GraphQLCoroutinesClient.DefaultImpls.query$default(this.client, new CommunicationCenterConversationByIdQuery(this.contextProvider.getContextInput(), str, null, 4, null), null, null, continuation, 6, null);
    }

    @Override // com.expedia.communications.core.network.apollo.CommunicationCenterApolloClient
    public Object mutateMessageState(String str, String str2, @NotNull String str3, String str4, @NotNull Continuation<? super C46469e<UpdateConversationStateMutation.Data>> continuation) {
        ContextInput contextInput = this.contextProvider.getContextInput();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return GraphQLCoroutinesClient.DefaultImpls.mutation$default(this.client, new UpdateConversationStateMutation(companion.m146519c(str), companion.m146519c(str2), contextInput, str3, companion.m146519c(str4)), null, null, continuation, 6, null);
    }

    @Override // com.expedia.communications.core.network.apollo.CommunicationCenterApolloClient
    public Object mutateNotificationsState(@NotNull List<String> list, @NotNull f30 f30Var, @NotNull Continuation<? super C46469e<CommunicationCenterUpdateNotificationsStateMutation.Data>> continuation) {
        return GraphQLCoroutinesClient.DefaultImpls.mutation$default(this.client, new CommunicationCenterUpdateNotificationsStateMutation(this.contextProvider.getContextInput(), list, f30Var), null, null, continuation, 6, null);
    }
}
