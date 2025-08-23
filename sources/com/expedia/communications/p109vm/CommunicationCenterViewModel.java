package com.expedia.communications.p109vm;

import aw3.InterfaceC5625s0;
import com.expedia.bookings.notification.util.CommunicationCenterConversationActionHandler;
import com.expedia.communications.data.CommunicationCenterScreenUiState;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import md0.OptionalContextInput;
import org.jetbrains.annotations.NotNull;
import sz2.InterfaceC71247a;
import tz2.InterfaceC74591w;
import ur1.C76257d;
import ur1.CommunicationCenterAppContext;
import zr1.CommunicationCenterSharedData;

/* compiled from: CommunicationCenterViewModel.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0005H&¢\u0006\u0004\b\t\u0010\u0007J\u000f\u0010\n\u001a\u00020\u0005H&¢\u0006\u0004\b\n\u0010\u0007J\u000f\u0010\u000b\u001a\u00020\u0005H&¢\u0006\u0004\b\u000b\u0010\u0007J\u000f\u0010\f\u001a\u00020\u0005H&¢\u0006\u0004\b\f\u0010\u0007J\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H&¢\u0006\u0004\b\u0011\u0010\u0007J\u000f\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0018R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00120\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0018R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u001f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8&X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020(0\u001f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\"R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00120\u001f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\"R\u0014\u00100\u001a\u00020-8&X¦\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018&X¦\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u00120\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b5\u0010\u0018¨\u00067"}, m122960d2 = {"Lcom/expedia/communications/vm/CommunicationCenterViewModel;", "", "Lur1/d;", "clickProvider", "()Lur1/d;", "", "verifyShowPushOptIn", "()V", "onResume", "onDestroy", "refreshUserAuthenticationStatus", "clearForceSwipeToMessages", "clearConversationId", "", "id", "updateConversationId", "(Ljava/lang/String;)V", "getArgumentsFromDeepLink", "", "shouldOpenVrboConversationDetail", "()Z", "Law3/s0;", "Lcom/expedia/communications/data/CommunicationCenterScreenUiState;", "getUiState", "()Law3/s0;", "uiState", "Lzr1/e;", "getSharedData", "sharedData", "getUserLogged", "userLogged", "Ln0/d3;", "Lur1/e;", "getCommunicationCenterAppContext", "()Ln0/d3;", "communicationCenterAppContext", "Lsz2/a;", "getNotificationPermissionHelper", "()Lsz2/a;", "notificationPermissionHelper", "Lmd0/cj2;", "getOptionalContextInput", "optionalContextInput", "getRefreshView", "refreshView", "Ltz2/w;", "getLocalTracking", "()Ltz2/w;", "localTracking", "Lcom/expedia/bookings/notification/util/CommunicationCenterConversationActionHandler;", "getConversationDetailActionHandler", "()Lcom/expedia/bookings/notification/util/CommunicationCenterConversationActionHandler;", "conversationDetailActionHandler", "getDisplayPushOptIn", "displayPushOptIn", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface CommunicationCenterViewModel {
    void clearConversationId();

    void clearForceSwipeToMessages();

    @NotNull
    C76257d clickProvider();

    void getArgumentsFromDeepLink();

    @NotNull
    InterfaceC53426d3<CommunicationCenterAppContext> getCommunicationCenterAppContext();

    @NotNull
    CommunicationCenterConversationActionHandler getConversationDetailActionHandler();

    @NotNull
    InterfaceC5625s0<Boolean> getDisplayPushOptIn();

    @NotNull
    InterfaceC74591w getLocalTracking();

    @NotNull
    InterfaceC71247a getNotificationPermissionHelper();

    @NotNull
    InterfaceC53426d3<OptionalContextInput> getOptionalContextInput();

    @NotNull
    InterfaceC53426d3<Boolean> getRefreshView();

    @NotNull
    InterfaceC5625s0<CommunicationCenterSharedData> getSharedData();

    @NotNull
    InterfaceC5625s0<CommunicationCenterScreenUiState> getUiState();

    @NotNull
    InterfaceC5625s0<Boolean> getUserLogged();

    void onDestroy();

    void onResume();

    void refreshUserAuthenticationStatus();

    boolean shouldOpenVrboConversationDetail();

    void updateConversationId(@NotNull String id4);

    void verifyShowPushOptIn();
}
