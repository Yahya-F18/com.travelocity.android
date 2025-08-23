package com.expedia.communications.core.network.apollo;

import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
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
import ma.C46469e;
import md0.f30;
import org.jetbrains.annotations.NotNull;
import p703wg.CreateTripInviteMutation;

/* compiled from: CommunicationCenterApolloClient.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H¦@¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002H¦@¢\u0006\u0004\b\u0007\u0010\u0005J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0002H¦@¢\u0006\u0004\b\t\u0010\u0005J2\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00022\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\nH¦@¢\u0006\u0004\b\u000f\u0010\u0010J\u001e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00022\u0006\u0010\u0011\u001a\u00020\nH¦@¢\u0006\u0004\b\u0013\u0010\u0014J,\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00022\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0006\u0010\u0018\u001a\u00020\u0017H¦@¢\u0006\u0004\b\u001a\u0010\u001bJ<\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0011\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\nH¦@¢\u0006\u0004\b \u0010!J\u001e\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u00022\u0006\u0010\"\u001a\u00020\nH¦@¢\u0006\u0004\b$\u0010\u0014¨\u0006%"}, m122960d2 = {"Lcom/expedia/communications/core/network/apollo/CommunicationCenterApolloClient;", "", "Lma/e;", "Ljg1/e$d;", "getCommunicationCenterQuery", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljg1/d$d;", "getCommunicationCenterEntryPointQuery", "Ljg1/b$d;", "getCommunicationCenterConversationQuery", "", "itineraryNumber", CancelUrlParams.orderNumber, "orderLineId", "Ljg1/f$f;", "createOrResumeConversation", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "Ljg1/a$f;", "getConversationById", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "notificationsIds", "Lmd0/f30;", "state", "Ljg1/g$b;", "mutateNotificationsState", "(Ljava/util/List;Lmd0/f30;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "author", "authorChannel", "sentDateTime", "Ljg1/h$b;", "mutateMessageState", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tripViewId", "Lwg/e$c;", "createConversationTripInvite", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface CommunicationCenterApolloClient {
    Object createConversationTripInvite(@NotNull String str, @NotNull Continuation<? super C46469e<CreateTripInviteMutation.Data>> continuation);

    Object createOrResumeConversation(@NotNull String str, String str2, String str3, @NotNull Continuation<? super C46469e<CommunicationCenterQueryCreateOrResumeConversationQuery.Data>> continuation);

    Object getCommunicationCenterConversationQuery(@NotNull Continuation<? super C46469e<CommunicationCenterConversationsListQuery.Data>> continuation);

    Object getCommunicationCenterEntryPointQuery(@NotNull Continuation<? super C46469e<CommunicationCenterEntryPointQuery.Data>> continuation);

    Object getCommunicationCenterQuery(@NotNull Continuation<? super C46469e<CommunicationCenterQuery.Data>> continuation);

    Object getConversationById(@NotNull String str, @NotNull Continuation<? super C46469e<CommunicationCenterConversationByIdQuery.Data>> continuation);

    Object mutateMessageState(String str, String str2, @NotNull String str3, String str4, @NotNull Continuation<? super C46469e<UpdateConversationStateMutation.Data>> continuation);

    Object mutateNotificationsState(@NotNull List<String> list, @NotNull f30 f30Var, @NotNull Continuation<? super C46469e<CommunicationCenterUpdateNotificationsStateMutation.Data>> continuation);
}
