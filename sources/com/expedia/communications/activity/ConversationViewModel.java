package com.expedia.communications.activity;

import androidx.view.AbstractC4086d1;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.notification.util.CommunicationCenterConversationActionHandler;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import ur1.CommunicationCenterAppContext;

/* compiled from: ConversationViewModel.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\u0003R \u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/communications/activity/ConversationViewModel;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", "itineraryNumber", CancelUrlParams.orderNumber, "orderLineId", "", "fetchConversation", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "trackCloseConversation", "Law3/s0;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/communications/activity/ConversationGenericScreenUiState;", "getUiState", "()Law3/s0;", "uiState", "Lcom/expedia/bookings/notification/util/CommunicationCenterConversationActionHandler;", "getConversationDetailActionHandler", "()Lcom/expedia/bookings/notification/util/CommunicationCenterConversationActionHandler;", "conversationDetailActionHandler", "Ln0/d3;", "Lur1/e;", "getCommunicationCenterAppContext", "()Ln0/d3;", "communicationCenterAppContext", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class ConversationViewModel extends AbstractC4086d1 {
    public static final int $stable = 0;

    public abstract void fetchConversation(@NotNull String itineraryNumber, String orderNumber, String orderLineId);

    @NotNull
    public abstract InterfaceC53426d3<CommunicationCenterAppContext> getCommunicationCenterAppContext();

    @NotNull
    /* renamed from: getConversationDetailActionHandler */
    public abstract CommunicationCenterConversationActionHandler getConversationActionHandlerImpl();

    @NotNull
    public abstract InterfaceC5625s0<EGResult<ConversationGenericScreenUiState>> getUiState();

    public abstract void trackCloseConversation();
}
