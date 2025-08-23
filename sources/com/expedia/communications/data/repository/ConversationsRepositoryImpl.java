package com.expedia.communications.data.repository;

import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.communications.core.data.sources.ConversationsDataSource;
import com.expedia.communications.inbox.CommunicationCenterBucketingUtil;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import du3.C23268a;
import java.util.List;
import jg1.CommunicationCenterConversationsListQuery;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import qs1.ConversationModel;

/* compiled from: ConversationsRepository.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ.\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J6\u0010\u0016\u001a\u00020\u00152\b\u0010\u0011\u001a\u0004\u0018\u00010\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0013\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u001d\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001fR&\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0 8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"Lcom/expedia/communications/data/repository/ConversationsRepositoryImpl;", "Lcom/expedia/communications/data/repository/ConversationsRepository;", "Lcom/expedia/communications/core/data/sources/ConversationsDataSource;", "conversationsDataSource", "Lcom/expedia/communications/data/repository/CommunicationCenterQueryRepository;", "queriesRepository", "Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;", "bucketingUtil", "<init>", "(Lcom/expedia/communications/core/data/sources/ConversationsDataSource;Lcom/expedia/communications/data/repository/CommunicationCenterQueryRepository;Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;)V", "", "itineraryNumber", CancelUrlParams.orderNumber, "orderLineId", "Lcom/expedia/communications/data/model/CreateOrResumeConversationModel;", "createOrResumeConversation", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "author", "authorChannel", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "sentDateTime", "", "updateConversationState", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/communications/data/model/GetConversationByIdModel;", "getConversationById", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tripViewId", "Lcom/expedia/communications/data/model/CreateConversationTripInviteModel;", "createConversationTripInvite", "Lcom/expedia/communications/core/data/sources/ConversationsDataSource;", "Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;", "Law3/i;", "", "Lqs1/d;", "conversations", "Law3/i;", "getConversations", "()Law3/i;", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class ConversationsRepositoryImpl implements ConversationsRepository {
    public static final int $stable = 8;

    @NotNull
    private final CommunicationCenterBucketingUtil bucketingUtil;

    @NotNull
    private final InterfaceC5604i<List<ConversationModel>> conversations;

    @NotNull
    private final ConversationsDataSource conversationsDataSource;

    /* compiled from: ConversationsRepository.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.communications.data.repository.ConversationsRepositoryImpl", m123675f = "ConversationsRepository.kt", m123676l = {103}, m123677m = "createConversationTripInvite")
    /* renamed from: com.expedia.communications.data.repository.ConversationsRepositoryImpl$createConversationTripInvite$1 */
    public static final class C141461 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C141461(Continuation<? super C141461> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ConversationsRepositoryImpl.this.createConversationTripInvite(null, this);
        }
    }

    /* compiled from: ConversationsRepository.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.communications.data.repository.ConversationsRepositoryImpl", m123675f = "ConversationsRepository.kt", m123676l = {56}, m123677m = "createOrResumeConversation")
    /* renamed from: com.expedia.communications.data.repository.ConversationsRepositoryImpl$createOrResumeConversation$1 */
    public static final class C141471 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C141471(Continuation<? super C141471> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ConversationsRepositoryImpl.this.createOrResumeConversation(null, null, null, this);
        }
    }

    /* compiled from: ConversationsRepository.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.communications.data.repository.ConversationsRepositoryImpl", m123675f = "ConversationsRepository.kt", m123676l = {86}, m123677m = "getConversationById")
    /* renamed from: com.expedia.communications.data.repository.ConversationsRepositoryImpl$getConversationById$1 */
    public static final class C141481 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C141481(Continuation<? super C141481> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ConversationsRepositoryImpl.this.getConversationById(null, this);
        }
    }

    /* compiled from: ConversationsRepository.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.communications.data.repository.ConversationsRepositoryImpl", m123675f = "ConversationsRepository.kt", m123676l = {71}, m123677m = "updateConversationState")
    /* renamed from: com.expedia.communications.data.repository.ConversationsRepositoryImpl$updateConversationState$1 */
    public static final class C141491 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C141491(Continuation<? super C141491> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ConversationsRepositoryImpl.this.updateConversationState(null, null, null, null, this);
        }
    }

    public ConversationsRepositoryImpl(@NotNull ConversationsDataSource conversationsDataSource, @NotNull CommunicationCenterQueryRepository queriesRepository, @NotNull CommunicationCenterBucketingUtil bucketingUtil) {
        Intrinsics.checkNotNullParameter(conversationsDataSource, "conversationsDataSource");
        Intrinsics.checkNotNullParameter(queriesRepository, "queriesRepository");
        Intrinsics.checkNotNullParameter(bucketingUtil, "bucketingUtil");
        this.conversationsDataSource = conversationsDataSource;
        this.bucketingUtil = bucketingUtil;
        final InterfaceC5604i<EGResult<CommunicationCenterConversationsListQuery.Data>> conversationsQueryResult = queriesRepository.getConversationsQueryResult();
        this.conversations = new InterfaceC5604i<List<? extends ConversationModel>>() { // from class: com.expedia.communications.data.repository.ConversationsRepositoryImpl$special$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.communications.data.repository.ConversationsRepositoryImpl$special$$inlined$map$1$2 */
            public static final class C141452<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.communications.data.repository.ConversationsRepositoryImpl$special$$inlined$map$1$2", m123675f = "ConversationsRepository.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.communications.data.repository.ConversationsRepositoryImpl$special$$inlined$map$1$2$1, reason: invalid class name */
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
                        return C141452.this.emit(null, this);
                    }
                }

                public C141452(InterfaceC5606j interfaceC5606j) {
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
                        boolean r0 = r6 instanceof com.expedia.communications.data.repository.ConversationsRepositoryImpl$special$$inlined$map$1.C141452.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.expedia.communications.data.repository.ConversationsRepositoryImpl$special$$inlined$map$1$2$1 r0 = (com.expedia.communications.data.repository.ConversationsRepositoryImpl$special$$inlined$map$1.C141452.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.communications.data.repository.ConversationsRepositoryImpl$special$$inlined$map$1$2$1 r0 = new com.expedia.communications.data.repository.ConversationsRepositoryImpl$special$$inlined$map$1$2$1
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
                        jg1.b$d r5 = (jg1.CommunicationCenterConversationsListQuery.Data) r5
                        if (r5 == 0) goto L46
                        java.util.List r5 = com.expedia.communications.data.model.ConversationsResourceKt.toConversationsList(r5)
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
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.communications.data.repository.ConversationsRepositoryImpl$special$$inlined$map$1.C141452.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super List<? extends ConversationModel>> interfaceC5606j, Continuation continuation) {
                Object objCollect = conversationsQueryResult.collect(new C141452(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.communications.data.repository.ConversationsRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object createConversationTripInvite(@org.jetbrains.annotations.NotNull java.lang.String r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.expedia.communications.data.model.CreateConversationTripInviteModel> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.expedia.communications.data.repository.ConversationsRepositoryImpl.C141461
            if (r0 == 0) goto L13
            r0 = r6
            com.expedia.communications.data.repository.ConversationsRepositoryImpl$createConversationTripInvite$1 r0 = (com.expedia.communications.data.repository.ConversationsRepositoryImpl.C141461) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.communications.data.repository.ConversationsRepositoryImpl$createConversationTripInvite$1 r0 = new com.expedia.communications.data.repository.ConversationsRepositoryImpl$createConversationTripInvite$1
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
            com.expedia.communications.core.data.sources.ConversationsDataSource r4 = r4.conversationsDataSource
            r0.label = r3
            java.lang.Object r6 = r4.createConversationTripInvite(r5, r0)
            if (r6 != r1) goto L3f
            return r1
        L3f:
            wg.e$c r6 = (p703wg.CreateTripInviteMutation.Data) r6
            if (r6 == 0) goto L48
            com.expedia.communications.data.model.CreateConversationTripInviteModel r4 = com.expedia.communications.data.model.CreateConversationTripInviteModelKt.toCreateConversationTripInviteModel(r6)
            return r4
        L48:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.communications.data.repository.ConversationsRepositoryImpl.createConversationTripInvite(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.communications.data.repository.ConversationsRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object createOrResumeConversation(@org.jetbrains.annotations.NotNull java.lang.String r5, java.lang.String r6, java.lang.String r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.expedia.communications.data.model.CreateOrResumeConversationModel> r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof com.expedia.communications.data.repository.ConversationsRepositoryImpl.C141471
            if (r0 == 0) goto L13
            r0 = r8
            com.expedia.communications.data.repository.ConversationsRepositoryImpl$createOrResumeConversation$1 r0 = (com.expedia.communications.data.repository.ConversationsRepositoryImpl.C141471) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.communications.data.repository.ConversationsRepositoryImpl$createOrResumeConversation$1 r0 = new com.expedia.communications.data.repository.ConversationsRepositoryImpl$createOrResumeConversation$1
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
            com.expedia.communications.core.data.sources.ConversationsDataSource r4 = r4.conversationsDataSource
            r0.label = r3
            java.lang.Object r8 = r4.createOrResumeConversation(r5, r6, r7, r0)
            if (r8 != r1) goto L3f
            return r1
        L3f:
            jg1.f$f r8 = (jg1.CommunicationCenterQueryCreateOrResumeConversationQuery.Data) r8
            if (r8 == 0) goto L48
            com.expedia.communications.data.model.CreateOrResumeConversationModel r4 = com.expedia.communications.data.model.CreateOrResumeConversationModelKt.toCreateOrResumeConversationModel(r8)
            return r4
        L48:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.communications.data.repository.ConversationsRepositoryImpl.createOrResumeConversation(java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.communications.data.repository.ConversationsRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getConversationById(@org.jetbrains.annotations.NotNull java.lang.String r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.expedia.communications.data.model.GetConversationByIdModel> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.expedia.communications.data.repository.ConversationsRepositoryImpl.C141481
            if (r0 == 0) goto L13
            r0 = r7
            com.expedia.communications.data.repository.ConversationsRepositoryImpl$getConversationById$1 r0 = (com.expedia.communications.data.repository.ConversationsRepositoryImpl.C141481) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.communications.data.repository.ConversationsRepositoryImpl$getConversationById$1 r0 = new com.expedia.communications.data.repository.ConversationsRepositoryImpl$getConversationById$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r5 = r0.L$0
            com.expedia.communications.data.repository.ConversationsRepositoryImpl r5 = (com.expedia.communications.data.repository.ConversationsRepositoryImpl) r5
            kotlin.ResultKt.m122984b(r7)     // Catch: java.lang.Exception -> L71
            goto L54
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L36:
            kotlin.ResultKt.m122984b(r7)
            int r7 = r6.length()
            if (r7 != 0) goto L47
            com.expedia.communications.data.model.GetConversationByIdModel r5 = new com.expedia.communications.data.model.GetConversationByIdModel
            com.expedia.communications.data.model.CommunicationCenterError$NotEnoughDataError r6 = com.expedia.communications.data.model.CommunicationCenterError.NotEnoughDataError.INSTANCE
            r5.<init>(r4, r6)
            return r5
        L47:
            com.expedia.communications.core.data.sources.ConversationsDataSource r7 = r5.conversationsDataSource     // Catch: java.lang.Exception -> L71
            r0.L$0 = r5     // Catch: java.lang.Exception -> L71
            r0.label = r3     // Catch: java.lang.Exception -> L71
            java.lang.Object r7 = r7.getConversationById(r6, r0)     // Catch: java.lang.Exception -> L71
            if (r7 != r1) goto L54
            return r1
        L54:
            jg1.a$f r7 = (jg1.CommunicationCenterConversationByIdQuery.Data) r7     // Catch: java.lang.Exception -> L71
            if (r7 != 0) goto L60
            com.expedia.communications.data.model.GetConversationByIdModel r5 = new com.expedia.communications.data.model.GetConversationByIdModel     // Catch: java.lang.Exception -> L71
            com.expedia.communications.data.model.CommunicationCenterError$GenericError r6 = com.expedia.communications.data.model.CommunicationCenterError.GenericError.INSTANCE     // Catch: java.lang.Exception -> L71
            r5.<init>(r4, r6)     // Catch: java.lang.Exception -> L71
            return r5
        L60:
            com.expedia.communications.data.model.GetConversationByIdModel r6 = new com.expedia.communications.data.model.GetConversationByIdModel     // Catch: java.lang.Exception -> L71
            com.expedia.communications.inbox.CommunicationCenterBucketingUtil r5 = r5.bucketingUtil     // Catch: java.lang.Exception -> L71
            boolean r5 = r5.shouldShowGroupChatsOnInbox()     // Catch: java.lang.Exception -> L71
            qs1.d r5 = com.expedia.communications.data.model.ConversationsResourceKt.toConversationModel(r7, r5)     // Catch: java.lang.Exception -> L71
            r7 = 2
            r6.<init>(r5, r4, r7, r4)     // Catch: java.lang.Exception -> L71
            return r6
        L71:
            com.expedia.communications.data.model.GetConversationByIdModel r5 = new com.expedia.communications.data.model.GetConversationByIdModel
            com.expedia.communications.data.model.CommunicationCenterError$GenericError r6 = com.expedia.communications.data.model.CommunicationCenterError.GenericError.INSTANCE
            r5.<init>(r4, r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.communications.data.repository.ConversationsRepositoryImpl.getConversationById(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.expedia.communications.data.repository.ConversationsRepository
    @NotNull
    public InterfaceC5604i<List<ConversationModel>> getConversations() {
        return this.conversations;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // com.expedia.communications.data.repository.ConversationsRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object updateConversationState(java.lang.String r5, java.lang.String r6, @org.jetbrains.annotations.NotNull java.lang.String r7, java.lang.String r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Boolean> r9) {
        /*
            r4 = this;
            boolean r0 = r9 instanceof com.expedia.communications.data.repository.ConversationsRepositoryImpl.C141491
            if (r0 == 0) goto L14
            r0 = r9
            com.expedia.communications.data.repository.ConversationsRepositoryImpl$updateConversationState$1 r0 = (com.expedia.communications.data.repository.ConversationsRepositoryImpl.C141491) r0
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
            com.expedia.communications.data.repository.ConversationsRepositoryImpl$updateConversationState$1 r0 = new com.expedia.communications.data.repository.ConversationsRepositoryImpl$updateConversationState$1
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
            com.expedia.communications.core.data.sources.ConversationsDataSource r4 = r4.conversationsDataSource
            r9.label = r3
            java.lang.Object r0 = r4.updateConversationState(r5, r6, r7, r8, r9)
            if (r0 != r1) goto L41
            return r1
        L41:
            jg1.h$b r0 = (jg1.UpdateConversationStateMutation.Data) r0
            r4 = 0
            if (r0 != 0) goto L4b
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r4)
            return r4
        L4b:
            jg1.h$c r5 = r0.getUpdateConversationState()
            md0.k30 r5 = r5.getOperationStatus()
            md0.k30 r6 = md0.k30.f194106j
            if (r5 != r6) goto L58
            goto L59
        L58:
            r3 = r4
        L59:
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.communications.data.repository.ConversationsRepositoryImpl.updateConversationState(java.lang.String, java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
