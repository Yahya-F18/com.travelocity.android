package com.expedia.communications.data.repository;

import aw3.InterfaceC5604i;
import com.expedia.bookings.platformfeatures.result.EGResult;
import jg1.CommunicationCenterConversationsListQuery;
import jg1.CommunicationCenterEntryPointQuery;
import jg1.CommunicationCenterQuery;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: CommunicationCenterQueryRepository.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0006\u0010\u0004R\"\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b0\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\"\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\b0\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000bR\"\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\b0\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/communications/data/repository/CommunicationCenterQueryRepository;", "", "", "fetchNewNotificationsQuery", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchNewConversationsQuery", "fetchNewEntryPointQuery", "Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Ljg1/e$d;", "getNotificationsQueryResult", "()Law3/i;", "notificationsQueryResult", "Ljg1/b$d;", "getConversationsQueryResult", "conversationsQueryResult", "Ljg1/d$d;", "getNewActivityQueryResult", "newActivityQueryResult", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface CommunicationCenterQueryRepository {
    Object fetchNewConversationsQuery(@NotNull Continuation<? super Unit> continuation);

    Object fetchNewEntryPointQuery(@NotNull Continuation<? super Unit> continuation);

    Object fetchNewNotificationsQuery(@NotNull Continuation<? super Unit> continuation);

    @NotNull
    InterfaceC5604i<EGResult<CommunicationCenterConversationsListQuery.Data>> getConversationsQueryResult();

    @NotNull
    InterfaceC5604i<EGResult<CommunicationCenterEntryPointQuery.Data>> getNewActivityQueryResult();

    @NotNull
    InterfaceC5604i<EGResult<CommunicationCenterQuery.Data>> getNotificationsQueryResult();
}
