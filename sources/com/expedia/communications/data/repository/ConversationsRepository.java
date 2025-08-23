package com.expedia.communications.data.repository;

import aw3.InterfaceC5604i;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.communications.data.model.CreateConversationTripInviteModel;
import com.expedia.communications.data.model.CreateOrResumeConversationModel;
import com.expedia.communications.data.model.GetConversationByIdModel;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import qs1.ConversationModel;

/* compiled from: ConversationsRepository.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J.\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H¦@¢\u0006\u0004\b\u0007\u0010\bJ6\u0010\u000e\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0002H¦@¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000b\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0015\u0010\u0012R \u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/communications/data/repository/ConversationsRepository;", "", "", "itineraryNumber", CancelUrlParams.orderNumber, "orderLineId", "Lcom/expedia/communications/data/model/CreateOrResumeConversationModel;", "createOrResumeConversation", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "author", "authorChannel", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "sentDateTime", "", "updateConversationState", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/communications/data/model/GetConversationByIdModel;", "getConversationById", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tripViewId", "Lcom/expedia/communications/data/model/CreateConversationTripInviteModel;", "createConversationTripInvite", "Law3/i;", "", "Lqs1/d;", "getConversations", "()Law3/i;", "conversations", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface ConversationsRepository {
    Object createConversationTripInvite(@NotNull String str, @NotNull Continuation<? super CreateConversationTripInviteModel> continuation);

    Object createOrResumeConversation(@NotNull String str, String str2, String str3, @NotNull Continuation<? super CreateOrResumeConversationModel> continuation);

    Object getConversationById(@NotNull String str, @NotNull Continuation<? super GetConversationByIdModel> continuation);

    @NotNull
    InterfaceC5604i<List<ConversationModel>> getConversations();

    Object updateConversationState(String str, String str2, @NotNull String str3, String str4, @NotNull Continuation<? super Boolean> continuation);
}
