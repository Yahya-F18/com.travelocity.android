package com.expedia.communications.core.data.sources;

import com.expedia.bookings.utils.Constants;
import com.expedia.communications.core.network.apollo.CommunicationCenterApolloClient;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NotificationsDataSource.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ(\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/communications/core/data/sources/NotificationsDataSourceImpl;", "Lcom/expedia/communications/core/data/sources/NotificationsDataSource;", "Lcom/expedia/communications/core/network/apollo/CommunicationCenterApolloClient;", "apolloClient", "<init>", "(Lcom/expedia/communications/core/network/apollo/CommunicationCenterApolloClient;)V", "Ljg1/e$d;", "fetchNotifications", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "", "notificationsIds", "Lmd0/f30;", "state", "Ljg1/g$b;", "updateNotificationsState", "(Ljava/util/List;Lmd0/f30;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/communications/core/network/apollo/CommunicationCenterApolloClient;", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class NotificationsDataSourceImpl implements NotificationsDataSource {
    public static final int $stable = 8;

    @NotNull
    private final CommunicationCenterApolloClient apolloClient;

    /* compiled from: NotificationsDataSource.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.communications.core.data.sources.NotificationsDataSourceImpl", m123675f = "NotificationsDataSource.kt", m123676l = {21}, m123677m = "fetchNotifications")
    /* renamed from: com.expedia.communications.core.data.sources.NotificationsDataSourceImpl$fetchNotifications$1 */
    public static final class C141141 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C141141(Continuation<? super C141141> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NotificationsDataSourceImpl.this.fetchNotifications(this);
        }
    }

    /* compiled from: NotificationsDataSource.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.communications.core.data.sources.NotificationsDataSourceImpl", m123675f = "NotificationsDataSource.kt", m123676l = {Constants.MAX_NUMBER_OF_DAYS_SELECTED}, m123677m = "updateNotificationsState")
    /* renamed from: com.expedia.communications.core.data.sources.NotificationsDataSourceImpl$updateNotificationsState$1 */
    public static final class C141151 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C141151(Continuation<? super C141151> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NotificationsDataSourceImpl.this.updateNotificationsState(null, null, this);
        }
    }

    public NotificationsDataSourceImpl(@NotNull CommunicationCenterApolloClient apolloClient) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        this.apolloClient = apolloClient;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.communications.core.data.sources.NotificationsDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object fetchNotifications(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super jg1.CommunicationCenterQuery.Data> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.expedia.communications.core.data.sources.NotificationsDataSourceImpl.C141141
            if (r0 == 0) goto L13
            r0 = r5
            com.expedia.communications.core.data.sources.NotificationsDataSourceImpl$fetchNotifications$1 r0 = (com.expedia.communications.core.data.sources.NotificationsDataSourceImpl.C141141) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.communications.core.data.sources.NotificationsDataSourceImpl$fetchNotifications$1 r0 = new com.expedia.communications.core.data.sources.NotificationsDataSourceImpl$fetchNotifications$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.m122984b(r5)
            goto L3f
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.m122984b(r5)
            com.expedia.communications.core.network.apollo.CommunicationCenterApolloClient r4 = r4.apolloClient
            r0.label = r3
            java.lang.Object r5 = r4.getCommunicationCenterQuery(r0)
            if (r5 != r1) goto L3f
            return r1
        L3f:
            ma.e r5 = (ma.C46469e) r5
            D extends ma.u0$a r4 = r5.data
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.communications.core.data.sources.NotificationsDataSourceImpl.fetchNotifications(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.communications.core.data.sources.NotificationsDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object updateNotificationsState(@org.jetbrains.annotations.NotNull java.util.List<java.lang.String> r5, @org.jetbrains.annotations.NotNull md0.f30 r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super jg1.CommunicationCenterUpdateNotificationsStateMutation.Data> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.expedia.communications.core.data.sources.NotificationsDataSourceImpl.C141151
            if (r0 == 0) goto L13
            r0 = r7
            com.expedia.communications.core.data.sources.NotificationsDataSourceImpl$updateNotificationsState$1 r0 = (com.expedia.communications.core.data.sources.NotificationsDataSourceImpl.C141151) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.communications.core.data.sources.NotificationsDataSourceImpl$updateNotificationsState$1 r0 = new com.expedia.communications.core.data.sources.NotificationsDataSourceImpl$updateNotificationsState$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.m122984b(r7)
            goto L3f
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.m122984b(r7)
            com.expedia.communications.core.network.apollo.CommunicationCenterApolloClient r4 = r4.apolloClient
            r0.label = r3
            java.lang.Object r7 = r4.mutateNotificationsState(r5, r6, r0)
            if (r7 != r1) goto L3f
            return r1
        L3f:
            ma.e r7 = (ma.C46469e) r7
            D extends ma.u0$a r4 = r7.data
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.communications.core.data.sources.NotificationsDataSourceImpl.updateNotificationsState(java.util.List, md0.f30, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
