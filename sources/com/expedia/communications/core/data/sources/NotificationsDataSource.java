package com.expedia.communications.core.data.sources;

import java.util.List;
import jg1.CommunicationCenterQuery;
import jg1.CommunicationCenterUpdateNotificationsStateMutation;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import md0.f30;
import org.jetbrains.annotations.NotNull;

/* compiled from: NotificationsDataSource.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0002H¦@¢\u0006\u0004\b\u0003\u0010\u0004J(\u0010\u000b\u001a\u0004\u0018\u00010\n2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\bH¦@¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/communications/core/data/sources/NotificationsDataSource;", "", "Ljg1/e$d;", "fetchNotifications", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "", "notificationsIds", "Lmd0/f30;", "state", "Ljg1/g$b;", "updateNotificationsState", "(Ljava/util/List;Lmd0/f30;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface NotificationsDataSource {
    Object fetchNotifications(@NotNull Continuation<? super CommunicationCenterQuery.Data> continuation);

    Object updateNotificationsState(@NotNull List<String> list, @NotNull f30 f30Var, @NotNull Continuation<? super CommunicationCenterUpdateNotificationsStateMutation.Data> continuation);
}
