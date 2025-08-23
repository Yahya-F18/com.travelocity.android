package com.expedia.communications.core.data.sources;

import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import jg1.CommunicationCenterConversationByIdQuery;
import jg1.CommunicationCenterConversationsListQuery;
import jg1.CommunicationCenterQueryCreateOrResumeConversationQuery;
import jg1.UpdateConversationStateMutation;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import p703wg.CreateTripInviteMutation;

/* compiled from: ConversationsDataSource.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0002H¦@¢\u0006\u0004\b\u0003\u0010\u0004J.\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0005H¦@¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u0005H¦@¢\u0006\u0004\b\u000e\u0010\u000fJ8\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005H¦@¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0016\u001a\u00020\u0005H¦@¢\u0006\u0004\b\u0018\u0010\u000f¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/communications/core/data/sources/ConversationsDataSource;", "", "Ljg1/b$d;", "fetchConversations", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "itineraryNumber", CancelUrlParams.orderNumber, "orderLineId", "Ljg1/f$f;", "createOrResumeConversation", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "Ljg1/a$f;", "getConversationById", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "author", "authorChannel", "sentDateTime", "Ljg1/h$b;", "updateConversationState", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tripViewId", "Lwg/e$c;", "createConversationTripInvite", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface ConversationsDataSource {
    Object createConversationTripInvite(@NotNull String str, @NotNull Continuation<? super CreateTripInviteMutation.Data> continuation);

    Object createOrResumeConversation(@NotNull String str, String str2, String str3, @NotNull Continuation<? super CommunicationCenterQueryCreateOrResumeConversationQuery.Data> continuation);

    Object fetchConversations(@NotNull Continuation<? super CommunicationCenterConversationsListQuery.Data> continuation);

    Object getConversationById(@NotNull String str, @NotNull Continuation<? super CommunicationCenterConversationByIdQuery.Data> continuation);

    Object updateConversationState(String str, String str2, @NotNull String str3, String str4, @NotNull Continuation<? super UpdateConversationStateMutation.Data> continuation);
}
