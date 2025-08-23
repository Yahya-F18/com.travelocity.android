package com.expedia.communications.data.repository;

import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.communications.core.data.sources.NotificationsDataSource;
import du3.C23268a;
import java.util.List;
import jg1.CommunicationCenterQuery;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import qs1.AbstractC63015x;

/* compiled from: NotificationsRepository.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\u000e\u001a\u00020\r2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R&\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\b0\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/communications/data/repository/NotificationsRepositoryImpl;", "Lcom/expedia/communications/data/repository/NotificationsRepository;", "Lcom/expedia/communications/core/data/sources/NotificationsDataSource;", "notificationsDataSource", "Lcom/expedia/communications/data/repository/CommunicationCenterQueryRepository;", "queriesRepository", "<init>", "(Lcom/expedia/communications/core/data/sources/NotificationsDataSource;Lcom/expedia/communications/data/repository/CommunicationCenterQueryRepository;)V", "", "", "notificationsIds", "Lqs1/y;", "state", "", "updateNotificationsState", "(Ljava/util/List;Lqs1/y;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/communications/core/data/sources/NotificationsDataSource;", "Law3/i;", "Lqs1/x;", "notifications", "Law3/i;", "getNotifications", "()Law3/i;", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class NotificationsRepositoryImpl implements NotificationsRepository {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5604i<List<AbstractC63015x>> notifications;

    @NotNull
    private final NotificationsDataSource notificationsDataSource;

    /* compiled from: NotificationsRepository.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.communications.data.repository.NotificationsRepositoryImpl", m123675f = "NotificationsRepository.kt", m123676l = {36}, m123677m = "updateNotificationsState")
    /* renamed from: com.expedia.communications.data.repository.NotificationsRepositoryImpl$updateNotificationsState$1 */
    public static final class C141521 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C141521(Continuation<? super C141521> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NotificationsRepositoryImpl.this.updateNotificationsState(null, null, this);
        }
    }

    public NotificationsRepositoryImpl(@NotNull NotificationsDataSource notificationsDataSource, @NotNull CommunicationCenterQueryRepository queriesRepository) {
        Intrinsics.checkNotNullParameter(notificationsDataSource, "notificationsDataSource");
        Intrinsics.checkNotNullParameter(queriesRepository, "queriesRepository");
        this.notificationsDataSource = notificationsDataSource;
        final InterfaceC5604i<EGResult<CommunicationCenterQuery.Data>> notificationsQueryResult = queriesRepository.getNotificationsQueryResult();
        this.notifications = new InterfaceC5604i<List<? extends AbstractC63015x>>() { // from class: com.expedia.communications.data.repository.NotificationsRepositoryImpl$special$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.communications.data.repository.NotificationsRepositoryImpl$special$$inlined$map$1$2 */
            public static final class C141512<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.communications.data.repository.NotificationsRepositoryImpl$special$$inlined$map$1$2", m123675f = "NotificationsRepository.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.communications.data.repository.NotificationsRepositoryImpl$special$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C141512.this.emit(null, this);
                    }
                }

                public C141512(InterfaceC5606j interfaceC5606j) {
                    this.$this_unsafeFlow = interfaceC5606j;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.expedia.communications.data.repository.NotificationsRepositoryImpl$special$$inlined$map$1.C141512.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.expedia.communications.data.repository.NotificationsRepositoryImpl$special$$inlined$map$1$2$1 r0 = (com.expedia.communications.data.repository.NotificationsRepositoryImpl$special$$inlined$map$1.C141512.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.communications.data.repository.NotificationsRepositoryImpl$special$$inlined$map$1$2$1 r0 = new com.expedia.communications.data.repository.NotificationsRepositoryImpl$special$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L53
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.$this_unsafeFlow
                        com.expedia.bookings.platformfeatures.result.EGResult r5 = (com.expedia.bookings.platformfeatures.result.EGResult) r5
                        java.lang.Object r5 = r5.getData()
                        jg1.e$d r5 = (jg1.CommunicationCenterQuery.Data) r5
                        if (r5 == 0) goto L46
                        java.util.List r5 = com.expedia.communications.data.model.NotificationsResourceKt.toNotificationsList(r5)
                        if (r5 != 0) goto L4a
                    L46:
                        java.util.List r5 = kotlin.collections.C41063f.m123527n()
                    L4a:
                        r0.label = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L53
                        return r1
                    L53:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.communications.data.repository.NotificationsRepositoryImpl$special$$inlined$map$1.C141512.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super List<? extends AbstractC63015x>> interfaceC5606j, Continuation continuation) {
                Object objCollect = notificationsQueryResult.collect(new C141512(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        };
    }

    @Override // com.expedia.communications.data.repository.NotificationsRepository
    @NotNull
    public InterfaceC5604i<List<AbstractC63015x>> getNotifications() {
        return this.notifications;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.communications.data.repository.NotificationsRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object updateNotificationsState(@org.jetbrains.annotations.NotNull java.util.List<java.lang.String> r5, @org.jetbrains.annotations.NotNull qs1.EnumC63016y r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Boolean> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.expedia.communications.data.repository.NotificationsRepositoryImpl.C141521
            if (r0 == 0) goto L13
            r0 = r7
            com.expedia.communications.data.repository.NotificationsRepositoryImpl$updateNotificationsState$1 r0 = (com.expedia.communications.data.repository.NotificationsRepositoryImpl.C141521) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.communications.data.repository.NotificationsRepositoryImpl$updateNotificationsState$1 r0 = new com.expedia.communications.data.repository.NotificationsRepositoryImpl$updateNotificationsState$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.m122984b(r7)
            goto L43
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.m122984b(r7)
            com.expedia.communications.core.data.sources.NotificationsDataSource r4 = r4.notificationsDataSource
            md0.f30 r6 = com.expedia.communications.data.model.NotificationsResourceKt.toCommunicationCenterNotificationState(r6)
            r0.label = r3
            java.lang.Object r7 = r4.updateNotificationsState(r5, r6, r0)
            if (r7 != r1) goto L43
            return r1
        L43:
            jg1.g$b r7 = (jg1.CommunicationCenterUpdateNotificationsStateMutation.Data) r7
            r4 = 0
            if (r7 != 0) goto L4d
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r4)
            return r4
        L4d:
            java.util.List r5 = r7.m109372a()
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            boolean r6 = r5 instanceof java.util.Collection
            if (r6 == 0) goto L61
            r6 = r5
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L61
            goto L7b
        L61:
            java.util.Iterator r5 = r5.iterator()
        L65:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L7b
            java.lang.Object r6 = r5.next()
            jg1.g$c r6 = (jg1.CommunicationCenterUpdateNotificationsStateMutation.UpdateNotificationsState) r6
            md0.k30 r6 = r6.getOperationStatus()
            md0.k30 r7 = md0.k30.f194106j
            if (r6 != r7) goto L7a
            goto L65
        L7a:
            r3 = r4
        L7b:
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.communications.data.repository.NotificationsRepositoryImpl.updateNotificationsState(java.util.List, qs1.y, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
