package com.expedia.communications.p109vm;

import androidx.view.AbstractC4086d1;
import aw3.InterfaceC5605i0;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74591w;
import ur1.C76257d;

/* compiled from: CommCenterConversationDetailsViewModel.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/communications/vm/CommCenterConversationDetailsViewModel;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "", "refreshConversationDetailsScreen", "(Ljava/lang/String;)V", "Ltz2/w;", "getLocalTracking", "()Ltz2/w;", "localTracking", "Lur1/d;", "getClickProvider", "()Lur1/d;", "clickProvider", "Law3/i0;", "Lcom/expedia/communications/vm/ConversationDetailsActions;", "getConversationDetailsState", "()Law3/i0;", "conversationDetailsState", "getConversationIdState", "conversationIdState", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class CommCenterConversationDetailsViewModel extends AbstractC4086d1 {
    public static final int $stable = 0;

    @NotNull
    public abstract C76257d getClickProvider();

    @NotNull
    public abstract InterfaceC5605i0<ConversationDetailsActions> getConversationDetailsState();

    @NotNull
    public abstract InterfaceC5605i0<String> getConversationIdState();

    @NotNull
    public abstract InterfaceC74591w getLocalTracking();

    public abstract void refreshConversationDetailsScreen(@NotNull String conversationId);
}
