package com.expedia.communications.inbox;

import aw3.InterfaceC5625s0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CommunicationCenterRepo.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\u0003\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\u0003\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\u0004R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0010¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/communications/inbox/CommunicationCenterRepo;", "", "", "updateEntryPoint", "()V", "", "unseenNotifications", "unreadConversations", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "clearUnseenNotifications", "clearUnseenNotificationsOnTabLoaded", "clearUnseenActivityOnAllConversationsSeen", "trackImpression", "trackClicks", "Law3/s0;", "getUnseenNotifications", "()Law3/s0;", "getUnreadMessages", "unreadMessages", "", "getNewActivity", "newActivity", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface CommunicationCenterRepo {
    void clearUnseenActivityOnAllConversationsSeen();

    void clearUnseenNotifications();

    void clearUnseenNotificationsOnTabLoaded();

    @NotNull
    InterfaceC5625s0<Boolean> getNewActivity();

    @NotNull
    InterfaceC5625s0<Integer> getUnreadMessages();

    @NotNull
    InterfaceC5625s0<Integer> getUnseenNotifications();

    void trackClicks();

    void trackImpression();

    void updateEntryPoint();

    void updateEntryPoint(Integer unseenNotifications, Integer unreadConversations);
}
