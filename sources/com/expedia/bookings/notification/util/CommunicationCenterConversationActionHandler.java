package com.expedia.bookings.notification.util;

import android.content.Context;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import qs1.InterfaceC63011t;

/* compiled from: CommunicationCenterConversationActionHandler.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\tH&¢\u0006\u0004\b\u0007\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/notification/util/CommunicationCenterConversationActionHandler;", "", "Landroid/content/Context;", "context", "Lqs1/t;", "action", "", "handle", "(Landroid/content/Context;Lqs1/t;)V", "Lcom/expedia/bookings/notification/util/CommunicationCenterConversationAction;", "(Lcom/expedia/bookings/notification/util/CommunicationCenterConversationAction;)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface CommunicationCenterConversationActionHandler {
    void handle(@NotNull Context context, @NotNull InterfaceC63011t action);

    void handle(@NotNull CommunicationCenterConversationAction action);
}
