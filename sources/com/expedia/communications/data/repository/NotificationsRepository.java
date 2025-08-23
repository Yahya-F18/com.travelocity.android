package com.expedia.communications.data.repository;

import aw3.InterfaceC5604i;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import qs1.AbstractC63015x;
import qs1.EnumC63016y;

/* compiled from: NotificationsRepository.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J&\u0010\b\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005H¦@¢\u0006\u0004\b\b\u0010\tR \u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/communications/data/repository/NotificationsRepository;", "", "", "", "notificationsIds", "Lqs1/y;", "state", "", "updateNotificationsState", "(Ljava/util/List;Lqs1/y;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Law3/i;", "Lqs1/x;", "getNotifications", "()Law3/i;", "notifications", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface NotificationsRepository {
    @NotNull
    InterfaceC5604i<List<AbstractC63015x>> getNotifications();

    Object updateNotificationsState(@NotNull List<String> list, @NotNull EnumC63016y enumC63016y, @NotNull Continuation<? super Boolean> continuation);
}
