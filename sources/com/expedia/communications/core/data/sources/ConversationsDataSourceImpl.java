package com.expedia.communications.core.data.sources;

import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.communications.core.network.apollo.CommunicationCenterApolloClient;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.google.android.gms.maps.model.PinConfig;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConversationsDataSource.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ.\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\tH\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J8\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0014\u001a\u0004\u0018\u00010\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0010\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\tH\u0096@¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001a\u001a\u00020\tH\u0096@¢\u0006\u0004\b\u001c\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/communications/core/data/sources/ConversationsDataSourceImpl;", "Lcom/expedia/communications/core/data/sources/ConversationsDataSource;", "Lcom/expedia/communications/core/network/apollo/CommunicationCenterApolloClient;", "apolloClient", "<init>", "(Lcom/expedia/communications/core/network/apollo/CommunicationCenterApolloClient;)V", "Ljg1/b$d;", "fetchConversations", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "itineraryNumber", CancelUrlParams.orderNumber, "orderLineId", "Ljg1/f$f;", "createOrResumeConversation", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "Ljg1/a$f;", "getConversationById", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "author", "authorChannel", "sentDateTime", "Ljg1/h$b;", "updateConversationState", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tripViewId", "Lwg/e$c;", "createConversationTripInvite", "Lcom/expedia/communications/core/network/apollo/CommunicationCenterApolloClient;", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ConversationsDataSourceImpl implements ConversationsDataSource {
    public static final int $stable = 8;

    @NotNull
    private final CommunicationCenterApolloClient apolloClient;

    /* compiled from: ConversationsDataSource.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.communications.core.data.sources.ConversationsDataSourceImpl", m123675f = "ConversationsDataSource.kt", m123676l = {67}, m123677m = "createConversationTripInvite")
    /* renamed from: com.expedia.communications.core.data.sources.ConversationsDataSourceImpl$createConversationTripInvite$1 */
    public static final class C141091 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C141091(Continuation<? super C141091> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ConversationsDataSourceImpl.this.createConversationTripInvite(null, this);
        }
    }

    /* compiled from: ConversationsDataSource.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.communications.core.data.sources.ConversationsDataSourceImpl", m123675f = "ConversationsDataSource.kt", m123676l = {PendingPointsDialogFragment.CRUISE_DAYS}, m123677m = "createOrResumeConversation")
    /* renamed from: com.expedia.communications.core.data.sources.ConversationsDataSourceImpl$createOrResumeConversation$1 */
    public static final class C141101 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C141101(Continuation<? super C141101> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ConversationsDataSourceImpl.this.createOrResumeConversation(null, null, null, this);
        }
    }

    /* compiled from: ConversationsDataSource.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.communications.core.data.sources.ConversationsDataSourceImpl", m123675f = "ConversationsDataSource.kt", m123676l = {PinConfig.BITMAP_LENGTH_DP}, m123677m = "fetchConversations")
    /* renamed from: com.expedia.communications.core.data.sources.ConversationsDataSourceImpl$fetchConversations$1 */
    public static final class C141111 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C141111(Continuation<? super C141111> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ConversationsDataSourceImpl.this.fetchConversations(this);
        }
    }

    /* compiled from: ConversationsDataSource.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.communications.core.data.sources.ConversationsDataSourceImpl", m123675f = "ConversationsDataSource.kt", m123676l = {49}, m123677m = "getConversationById")
    /* renamed from: com.expedia.communications.core.data.sources.ConversationsDataSourceImpl$getConversationById$1 */
    public static final class C141121 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C141121(Continuation<? super C141121> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ConversationsDataSourceImpl.this.getConversationById(null, this);
        }
    }

    /* compiled from: ConversationsDataSource.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.communications.core.data.sources.ConversationsDataSourceImpl", m123675f = "ConversationsDataSource.kt", m123676l = {58}, m123677m = "updateConversationState")
    /* renamed from: com.expedia.communications.core.data.sources.ConversationsDataSourceImpl$updateConversationState$1 */
    public static final class C141131 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C141131(Continuation<? super C141131> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ConversationsDataSourceImpl.this.updateConversationState(null, null, null, null, this);
        }
    }

    public ConversationsDataSourceImpl(@NotNull CommunicationCenterApolloClient apolloClient) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        this.apolloClient = apolloClient;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.communications.core.data.sources.ConversationsDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object createConversationTripInvite(@org.jetbrains.annotations.NotNull java.lang.String r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super p703wg.CreateTripInviteMutation.Data> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.expedia.communications.core.data.sources.ConversationsDataSourceImpl.C141091
            if (r0 == 0) goto L13
            r0 = r6
            com.expedia.communications.core.data.sources.ConversationsDataSourceImpl$createConversationTripInvite$1 r0 = (com.expedia.communications.core.data.sources.ConversationsDataSourceImpl.C141091) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.communications.core.data.sources.ConversationsDataSourceImpl$createConversationTripInvite$1 r0 = new com.expedia.communications.core.data.sources.ConversationsDataSourceImpl$createConversationTripInvite$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.m122984b(r6)
            goto L3f
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.m122984b(r6)
            com.expedia.communications.core.network.apollo.CommunicationCenterApolloClient r4 = r4.apolloClient
            r0.label = r3
            java.lang.Object r6 = r4.createConversationTripInvite(r5, r0)
            if (r6 != r1) goto L3f
            return r1
        L3f:
            ma.e r6 = (ma.C46469e) r6
            D extends ma.u0$a r4 = r6.data
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.communications.core.data.sources.ConversationsDataSourceImpl.createConversationTripInvite(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.communications.core.data.sources.ConversationsDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object createOrResumeConversation(@org.jetbrains.annotations.NotNull java.lang.String r5, java.lang.String r6, java.lang.String r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super jg1.CommunicationCenterQueryCreateOrResumeConversationQuery.Data> r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof com.expedia.communications.core.data.sources.ConversationsDataSourceImpl.C141101
            if (r0 == 0) goto L13
            r0 = r8
            com.expedia.communications.core.data.sources.ConversationsDataSourceImpl$createOrResumeConversation$1 r0 = (com.expedia.communications.core.data.sources.ConversationsDataSourceImpl.C141101) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.communications.core.data.sources.ConversationsDataSourceImpl$createOrResumeConversation$1 r0 = new com.expedia.communications.core.data.sources.ConversationsDataSourceImpl$createOrResumeConversation$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.m122984b(r8)
            goto L3f
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.m122984b(r8)
            com.expedia.communications.core.network.apollo.CommunicationCenterApolloClient r4 = r4.apolloClient
            r0.label = r3
            java.lang.Object r8 = r4.createOrResumeConversation(r5, r6, r7, r0)
            if (r8 != r1) goto L3f
            return r1
        L3f:
            ma.e r8 = (ma.C46469e) r8
            D extends ma.u0$a r4 = r8.data
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.communications.core.data.sources.ConversationsDataSourceImpl.createOrResumeConversation(java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.communications.core.data.sources.ConversationsDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object fetchConversations(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super jg1.CommunicationCenterConversationsListQuery.Data> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.expedia.communications.core.data.sources.ConversationsDataSourceImpl.C141111
            if (r0 == 0) goto L13
            r0 = r5
            com.expedia.communications.core.data.sources.ConversationsDataSourceImpl$fetchConversations$1 r0 = (com.expedia.communications.core.data.sources.ConversationsDataSourceImpl.C141111) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.communications.core.data.sources.ConversationsDataSourceImpl$fetchConversations$1 r0 = new com.expedia.communications.core.data.sources.ConversationsDataSourceImpl$fetchConversations$1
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
            java.lang.Object r5 = r4.getCommunicationCenterConversationQuery(r0)
            if (r5 != r1) goto L3f
            return r1
        L3f:
            ma.e r5 = (ma.C46469e) r5
            D extends ma.u0$a r4 = r5.data
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.communications.core.data.sources.ConversationsDataSourceImpl.fetchConversations(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.communications.core.data.sources.ConversationsDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getConversationById(@org.jetbrains.annotations.NotNull java.lang.String r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super jg1.CommunicationCenterConversationByIdQuery.Data> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.expedia.communications.core.data.sources.ConversationsDataSourceImpl.C141121
            if (r0 == 0) goto L13
            r0 = r6
            com.expedia.communications.core.data.sources.ConversationsDataSourceImpl$getConversationById$1 r0 = (com.expedia.communications.core.data.sources.ConversationsDataSourceImpl.C141121) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.communications.core.data.sources.ConversationsDataSourceImpl$getConversationById$1 r0 = new com.expedia.communications.core.data.sources.ConversationsDataSourceImpl$getConversationById$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.m122984b(r6)
            goto L3f
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.m122984b(r6)
            com.expedia.communications.core.network.apollo.CommunicationCenterApolloClient r4 = r4.apolloClient
            r0.label = r3
            java.lang.Object r6 = r4.getConversationById(r5, r0)
            if (r6 != r1) goto L3f
            return r1
        L3f:
            ma.e r6 = (ma.C46469e) r6
            D extends ma.u0$a r4 = r6.data
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.communications.core.data.sources.ConversationsDataSourceImpl.getConversationById(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // com.expedia.communications.core.data.sources.ConversationsDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object updateConversationState(java.lang.String r5, java.lang.String r6, @org.jetbrains.annotations.NotNull java.lang.String r7, java.lang.String r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super jg1.UpdateConversationStateMutation.Data> r9) {
        /*
            r4 = this;
            boolean r0 = r9 instanceof com.expedia.communications.core.data.sources.ConversationsDataSourceImpl.C141131
            if (r0 == 0) goto L14
            r0 = r9
            com.expedia.communications.core.data.sources.ConversationsDataSourceImpl$updateConversationState$1 r0 = (com.expedia.communications.core.data.sources.ConversationsDataSourceImpl.C141131) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r9 = r0
            goto L1a
        L14:
            com.expedia.communications.core.data.sources.ConversationsDataSourceImpl$updateConversationState$1 r0 = new com.expedia.communications.core.data.sources.ConversationsDataSourceImpl$updateConversationState$1
            r0.<init>(r9)
            goto L12
        L1a:
            java.lang.Object r0 = r9.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r9.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            kotlin.ResultKt.m122984b(r0)
            goto L41
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            kotlin.ResultKt.m122984b(r0)
            com.expedia.communications.core.network.apollo.CommunicationCenterApolloClient r4 = r4.apolloClient
            r9.label = r3
            java.lang.Object r0 = r4.mutateMessageState(r5, r6, r7, r8, r9)
            if (r0 != r1) goto L41
            return r1
        L41:
            ma.e r0 = (ma.C46469e) r0
            D extends ma.u0$a r4 = r0.data
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.communications.core.data.sources.ConversationsDataSourceImpl.updateConversationState(java.lang.String, java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
