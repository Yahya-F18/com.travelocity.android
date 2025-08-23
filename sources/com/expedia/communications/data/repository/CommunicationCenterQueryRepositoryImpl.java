package com.expedia.communications.data.repository;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookingservicing.common.tracking.TrackingConstantsKt;
import com.expedia.communications.core.data.sources.CommunicationsEntryPointDataSource;
import com.expedia.communications.core.data.sources.ConversationsDataSource;
import com.expedia.communications.core.data.sources.NotificationsDataSource;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import jg1.CommunicationCenterConversationsListQuery;
import jg1.CommunicationCenterEntryPointQuery;
import jg1.CommunicationCenterQuery;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CommunicationCenterQueryRepository.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\nH\u0096@¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u000e\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011R\"\u0010\u0015\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R(\u0010\u0018\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00130\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\"\u0010\u001d\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0016R(\u0010\u001e\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u00130\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001bR\"\u0010!\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0016R(\u0010\"\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u00130\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010\u0019\u001a\u0004\b#\u0010\u001b¨\u0006$"}, m122960d2 = {"Lcom/expedia/communications/data/repository/CommunicationCenterQueryRepositoryImpl;", "Lcom/expedia/communications/data/repository/CommunicationCenterQueryRepository;", "Lcom/expedia/communications/core/data/sources/NotificationsDataSource;", "notificationsDataSource", "Lcom/expedia/communications/core/data/sources/ConversationsDataSource;", "conversationsDataSource", "Lcom/expedia/communications/core/data/sources/CommunicationsEntryPointDataSource;", "entryPointDataSource", "<init>", "(Lcom/expedia/communications/core/data/sources/NotificationsDataSource;Lcom/expedia/communications/core/data/sources/ConversationsDataSource;Lcom/expedia/communications/core/data/sources/CommunicationsEntryPointDataSource;)V", "", "fetchNewNotificationsQuery", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchNewConversationsQuery", "fetchNewEntryPointQuery", "Lcom/expedia/communications/core/data/sources/NotificationsDataSource;", "Lcom/expedia/communications/core/data/sources/ConversationsDataSource;", "Lcom/expedia/communications/core/data/sources/CommunicationsEntryPointDataSource;", "Law3/e0;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Ljg1/e$d;", "_notificationsQueryResult", "Law3/e0;", "Law3/i;", "notificationsQueryResult", "Law3/i;", "getNotificationsQueryResult", "()Law3/i;", "Ljg1/b$d;", "_conversationsQueryResult", "conversationsQueryResult", "getConversationsQueryResult", "Ljg1/d$d;", "_newActivityQueryResult", "newActivityQueryResult", "getNewActivityQueryResult", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CommunicationCenterQueryRepositoryImpl implements CommunicationCenterQueryRepository {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<EGResult<CommunicationCenterConversationsListQuery.Data>> _conversationsQueryResult;

    @NotNull
    private final InterfaceC5597e0<EGResult<CommunicationCenterEntryPointQuery.Data>> _newActivityQueryResult;

    @NotNull
    private final InterfaceC5597e0<EGResult<CommunicationCenterQuery.Data>> _notificationsQueryResult;

    @NotNull
    private final ConversationsDataSource conversationsDataSource;

    @NotNull
    private final InterfaceC5604i<EGResult<CommunicationCenterConversationsListQuery.Data>> conversationsQueryResult;

    @NotNull
    private final CommunicationsEntryPointDataSource entryPointDataSource;

    @NotNull
    private final InterfaceC5604i<EGResult<CommunicationCenterEntryPointQuery.Data>> newActivityQueryResult;

    @NotNull
    private final NotificationsDataSource notificationsDataSource;

    @NotNull
    private final InterfaceC5604i<EGResult<CommunicationCenterQuery.Data>> notificationsQueryResult;

    /* compiled from: CommunicationCenterQueryRepository.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.communications.data.repository.CommunicationCenterQueryRepositoryImpl", m123675f = "CommunicationCenterQueryRepository.kt", m123676l = {64, RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH, 68, TrackingConstantsKt.BOOKING_SERVICING_CANCEL_SCREEN_CONFIRM_FUNNEL_LOC_FLIGHT, 73}, m123677m = "fetchNewConversationsQuery")
    /* renamed from: com.expedia.communications.data.repository.CommunicationCenterQueryRepositoryImpl$fetchNewConversationsQuery$1 */
    public static final class C141401 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C141401(Continuation<? super C141401> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommunicationCenterQueryRepositoryImpl.this.fetchNewConversationsQuery(this);
        }
    }

    /* compiled from: CommunicationCenterQueryRepository.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.communications.data.repository.CommunicationCenterQueryRepositoryImpl", m123675f = "CommunicationCenterQueryRepository.kt", m123676l = {78, 79, 81, 83}, m123677m = "fetchNewEntryPointQuery")
    /* renamed from: com.expedia.communications.data.repository.CommunicationCenterQueryRepositoryImpl$fetchNewEntryPointQuery$1 */
    public static final class C141411 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C141411(Continuation<? super C141411> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommunicationCenterQueryRepositoryImpl.this.fetchNewEntryPointQuery(this);
        }
    }

    /* compiled from: CommunicationCenterQueryRepository.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.communications.data.repository.CommunicationCenterQueryRepositoryImpl", m123675f = "CommunicationCenterQueryRepository.kt", m123676l = {50, 51, 54, 56, 59}, m123677m = "fetchNewNotificationsQuery")
    /* renamed from: com.expedia.communications.data.repository.CommunicationCenterQueryRepositoryImpl$fetchNewNotificationsQuery$1 */
    public static final class C141421 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C141421(Continuation<? super C141421> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommunicationCenterQueryRepositoryImpl.this.fetchNewNotificationsQuery(this);
        }
    }

    public CommunicationCenterQueryRepositoryImpl(@NotNull NotificationsDataSource notificationsDataSource, @NotNull ConversationsDataSource conversationsDataSource, @NotNull CommunicationsEntryPointDataSource entryPointDataSource) {
        Intrinsics.checkNotNullParameter(notificationsDataSource, "notificationsDataSource");
        Intrinsics.checkNotNullParameter(conversationsDataSource, "conversationsDataSource");
        Intrinsics.checkNotNullParameter(entryPointDataSource, "entryPointDataSource");
        this.notificationsDataSource = notificationsDataSource;
        this.conversationsDataSource = conversationsDataSource;
        this.entryPointDataSource = entryPointDataSource;
        InterfaceC5597e0<EGResult<CommunicationCenterQuery.Data>> interfaceC5597e0M25784a = C5629u0.m25784a(new EGResult.Loading(null));
        this._notificationsQueryResult = interfaceC5597e0M25784a;
        this.notificationsQueryResult = interfaceC5597e0M25784a;
        InterfaceC5597e0<EGResult<CommunicationCenterConversationsListQuery.Data>> interfaceC5597e0M25784a2 = C5629u0.m25784a(new EGResult.Loading(null));
        this._conversationsQueryResult = interfaceC5597e0M25784a2;
        this.conversationsQueryResult = interfaceC5597e0M25784a2;
        InterfaceC5597e0<EGResult<CommunicationCenterEntryPointQuery.Data>> interfaceC5597e0M25784a3 = C5629u0.m25784a(new EGResult.Loading(null));
        this._newActivityQueryResult = interfaceC5597e0M25784a3;
        this.newActivityQueryResult = interfaceC5597e0M25784a3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x009a, code lost:
    
        if (r9.emit(r3, r0) == r1) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00af, code lost:
    
        if (r9.emit(r2, r0) == r1) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c9, code lost:
    
        if (r9.emit(r10, r0) == r1) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.communications.data.repository.CommunicationCenterQueryRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object fetchNewConversationsQuery(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.expedia.communications.data.repository.CommunicationCenterQueryRepositoryImpl.C141401
            if (r0 == 0) goto L13
            r0 = r10
            com.expedia.communications.data.repository.CommunicationCenterQueryRepositoryImpl$fetchNewConversationsQuery$1 r0 = (com.expedia.communications.data.repository.CommunicationCenterQueryRepositoryImpl.C141401) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.communications.data.repository.CommunicationCenterQueryRepositoryImpl$fetchNewConversationsQuery$1 r0 = new com.expedia.communications.data.repository.CommunicationCenterQueryRepositoryImpl$fetchNewConversationsQuery$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 5
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            r8 = 0
            if (r2 == 0) goto L58
            if (r2 == r7) goto L50
            if (r2 == r6) goto L48
            if (r2 == r5) goto L44
            if (r2 == r4) goto L3f
            if (r2 != r3) goto L37
            kotlin.ResultKt.m122984b(r10)
            goto Lcc
        L37:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3f:
            kotlin.ResultKt.m122984b(r10)
            goto Lb2
        L44:
            kotlin.ResultKt.m122984b(r10)
            goto L9d
        L48:
            java.lang.Object r9 = r0.L$0
            com.expedia.communications.data.repository.CommunicationCenterQueryRepositoryImpl r9 = (com.expedia.communications.data.repository.CommunicationCenterQueryRepositoryImpl) r9
            kotlin.ResultKt.m122984b(r10)
            goto L7a
        L50:
            java.lang.Object r9 = r0.L$0
            com.expedia.communications.data.repository.CommunicationCenterQueryRepositoryImpl r9 = (com.expedia.communications.data.repository.CommunicationCenterQueryRepositoryImpl) r9
            kotlin.ResultKt.m122984b(r10)
            goto L6d
        L58:
            kotlin.ResultKt.m122984b(r10)
            aw3.e0<com.expedia.bookings.platformfeatures.result.EGResult<jg1.b$d>> r10 = r9._conversationsQueryResult
            com.expedia.bookings.platformfeatures.result.EGResult$Loading r2 = new com.expedia.bookings.platformfeatures.result.EGResult$Loading
            r2.<init>(r8)
            r0.L$0 = r9
            r0.label = r7
            java.lang.Object r10 = r10.emit(r2, r0)
            if (r10 != r1) goto L6d
            goto Lcb
        L6d:
            com.expedia.communications.core.data.sources.ConversationsDataSource r10 = r9.conversationsDataSource
            r0.L$0 = r9
            r0.label = r6
            java.lang.Object r10 = r10.fetchConversations(r0)
            if (r10 != r1) goto L7a
            goto Lcb
        L7a:
            jg1.b$d r10 = (jg1.CommunicationCenterConversationsListQuery.Data) r10
            java.lang.String r2 = "Error"
            if (r10 == 0) goto Lb5
            boolean r3 = com.expedia.communications.data.model.ConversationsResourceKt.hasError(r10)
            if (r3 == 0) goto La0
            aw3.e0<com.expedia.bookings.platformfeatures.result.EGResult<jg1.b$d>> r9 = r9._conversationsQueryResult
            com.expedia.bookings.platformfeatures.result.EGResult$Error r3 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
            java.lang.Throwable r4 = new java.lang.Throwable
            r4.<init>(r2)
            r3.<init>(r10, r4)
            r0.L$0 = r8
            r0.label = r5
            java.lang.Object r9 = r9.emit(r3, r0)
            if (r9 != r1) goto L9d
            goto Lcb
        L9d:
            kotlin.Unit r9 = kotlin.Unit.f159932a
            return r9
        La0:
            aw3.e0<com.expedia.bookings.platformfeatures.result.EGResult<jg1.b$d>> r9 = r9._conversationsQueryResult
            com.expedia.bookings.platformfeatures.result.EGResult$Success r2 = new com.expedia.bookings.platformfeatures.result.EGResult$Success
            r2.<init>(r10)
            r0.L$0 = r8
            r0.label = r4
            java.lang.Object r9 = r9.emit(r2, r0)
            if (r9 != r1) goto Lb2
            goto Lcb
        Lb2:
            kotlin.Unit r9 = kotlin.Unit.f159932a
            return r9
        Lb5:
            aw3.e0<com.expedia.bookings.platformfeatures.result.EGResult<jg1.b$d>> r9 = r9._conversationsQueryResult
            com.expedia.bookings.platformfeatures.result.EGResult$Error r10 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
            java.lang.Throwable r4 = new java.lang.Throwable
            r4.<init>(r2)
            r10.<init>(r8, r4)
            r0.L$0 = r8
            r0.label = r3
            java.lang.Object r9 = r9.emit(r10, r0)
            if (r9 != r1) goto Lcc
        Lcb:
            return r1
        Lcc:
            kotlin.Unit r9 = kotlin.Unit.f159932a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.communications.data.repository.CommunicationCenterQueryRepositoryImpl.fetchNewConversationsQuery(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0085, code lost:
    
        if (r8.emit(r2, r0) == r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a1, code lost:
    
        if (r8.emit(r9, r0) == r1) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.communications.data.repository.CommunicationCenterQueryRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object fetchNewEntryPointQuery(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.expedia.communications.data.repository.CommunicationCenterQueryRepositoryImpl.C141411
            if (r0 == 0) goto L13
            r0 = r9
            com.expedia.communications.data.repository.CommunicationCenterQueryRepositoryImpl$fetchNewEntryPointQuery$1 r0 = (com.expedia.communications.data.repository.CommunicationCenterQueryRepositoryImpl.C141411) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.communications.data.repository.CommunicationCenterQueryRepositoryImpl$fetchNewEntryPointQuery$1 r0 = new com.expedia.communications.data.repository.CommunicationCenterQueryRepositoryImpl$fetchNewEntryPointQuery$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            if (r2 == 0) goto L50
            if (r2 == r6) goto L48
            if (r2 == r5) goto L40
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L34
            kotlin.ResultKt.m122984b(r9)
            goto La4
        L34:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3c:
            kotlin.ResultKt.m122984b(r9)
            goto L88
        L40:
            java.lang.Object r8 = r0.L$0
            com.expedia.communications.data.repository.CommunicationCenterQueryRepositoryImpl r8 = (com.expedia.communications.data.repository.CommunicationCenterQueryRepositoryImpl) r8
            kotlin.ResultKt.m122984b(r9)
            goto L72
        L48:
            java.lang.Object r8 = r0.L$0
            com.expedia.communications.data.repository.CommunicationCenterQueryRepositoryImpl r8 = (com.expedia.communications.data.repository.CommunicationCenterQueryRepositoryImpl) r8
            kotlin.ResultKt.m122984b(r9)
            goto L65
        L50:
            kotlin.ResultKt.m122984b(r9)
            aw3.e0<com.expedia.bookings.platformfeatures.result.EGResult<jg1.d$d>> r9 = r8._newActivityQueryResult
            com.expedia.bookings.platformfeatures.result.EGResult$Loading r2 = new com.expedia.bookings.platformfeatures.result.EGResult$Loading
            r2.<init>(r7)
            r0.L$0 = r8
            r0.label = r6
            java.lang.Object r9 = r9.emit(r2, r0)
            if (r9 != r1) goto L65
            goto La3
        L65:
            com.expedia.communications.core.data.sources.CommunicationsEntryPointDataSource r9 = r8.entryPointDataSource
            r0.L$0 = r8
            r0.label = r5
            java.lang.Object r9 = r9.fetchEntryPoint(r0)
            if (r9 != r1) goto L72
            goto La3
        L72:
            jg1.d$d r9 = (jg1.CommunicationCenterEntryPointQuery.Data) r9
            if (r9 == 0) goto L8b
            aw3.e0<com.expedia.bookings.platformfeatures.result.EGResult<jg1.d$d>> r8 = r8._newActivityQueryResult
            com.expedia.bookings.platformfeatures.result.EGResult$Success r2 = new com.expedia.bookings.platformfeatures.result.EGResult$Success
            r2.<init>(r9)
            r0.L$0 = r7
            r0.label = r4
            java.lang.Object r8 = r8.emit(r2, r0)
            if (r8 != r1) goto L88
            goto La3
        L88:
            kotlin.Unit r8 = kotlin.Unit.f159932a
            return r8
        L8b:
            aw3.e0<com.expedia.bookings.platformfeatures.result.EGResult<jg1.d$d>> r8 = r8._newActivityQueryResult
            com.expedia.bookings.platformfeatures.result.EGResult$Error r9 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
            java.lang.Throwable r2 = new java.lang.Throwable
            java.lang.String r4 = "Error"
            r2.<init>(r4)
            r9.<init>(r7, r2)
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r8 = r8.emit(r9, r0)
            if (r8 != r1) goto La4
        La3:
            return r1
        La4:
            kotlin.Unit r8 = kotlin.Unit.f159932a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.communications.data.repository.CommunicationCenterQueryRepositoryImpl.fetchNewEntryPointQuery(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x009a, code lost:
    
        if (r9.emit(r3, r0) == r1) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00af, code lost:
    
        if (r9.emit(r2, r0) == r1) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c9, code lost:
    
        if (r9.emit(r10, r0) == r1) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.communications.data.repository.CommunicationCenterQueryRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object fetchNewNotificationsQuery(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.expedia.communications.data.repository.CommunicationCenterQueryRepositoryImpl.C141421
            if (r0 == 0) goto L13
            r0 = r10
            com.expedia.communications.data.repository.CommunicationCenterQueryRepositoryImpl$fetchNewNotificationsQuery$1 r0 = (com.expedia.communications.data.repository.CommunicationCenterQueryRepositoryImpl.C141421) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.communications.data.repository.CommunicationCenterQueryRepositoryImpl$fetchNewNotificationsQuery$1 r0 = new com.expedia.communications.data.repository.CommunicationCenterQueryRepositoryImpl$fetchNewNotificationsQuery$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 5
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            r8 = 0
            if (r2 == 0) goto L58
            if (r2 == r7) goto L50
            if (r2 == r6) goto L48
            if (r2 == r5) goto L44
            if (r2 == r4) goto L3f
            if (r2 != r3) goto L37
            kotlin.ResultKt.m122984b(r10)
            goto Lcc
        L37:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3f:
            kotlin.ResultKt.m122984b(r10)
            goto Lb2
        L44:
            kotlin.ResultKt.m122984b(r10)
            goto L9d
        L48:
            java.lang.Object r9 = r0.L$0
            com.expedia.communications.data.repository.CommunicationCenterQueryRepositoryImpl r9 = (com.expedia.communications.data.repository.CommunicationCenterQueryRepositoryImpl) r9
            kotlin.ResultKt.m122984b(r10)
            goto L7a
        L50:
            java.lang.Object r9 = r0.L$0
            com.expedia.communications.data.repository.CommunicationCenterQueryRepositoryImpl r9 = (com.expedia.communications.data.repository.CommunicationCenterQueryRepositoryImpl) r9
            kotlin.ResultKt.m122984b(r10)
            goto L6d
        L58:
            kotlin.ResultKt.m122984b(r10)
            aw3.e0<com.expedia.bookings.platformfeatures.result.EGResult<jg1.e$d>> r10 = r9._notificationsQueryResult
            com.expedia.bookings.platformfeatures.result.EGResult$Loading r2 = new com.expedia.bookings.platformfeatures.result.EGResult$Loading
            r2.<init>(r8)
            r0.L$0 = r9
            r0.label = r7
            java.lang.Object r10 = r10.emit(r2, r0)
            if (r10 != r1) goto L6d
            goto Lcb
        L6d:
            com.expedia.communications.core.data.sources.NotificationsDataSource r10 = r9.notificationsDataSource
            r0.L$0 = r9
            r0.label = r6
            java.lang.Object r10 = r10.fetchNotifications(r0)
            if (r10 != r1) goto L7a
            goto Lcb
        L7a:
            jg1.e$d r10 = (jg1.CommunicationCenterQuery.Data) r10
            java.lang.String r2 = "Error"
            if (r10 == 0) goto Lb5
            boolean r3 = com.expedia.communications.data.model.NotificationsResourceKt.hasError(r10)
            if (r3 == 0) goto La0
            aw3.e0<com.expedia.bookings.platformfeatures.result.EGResult<jg1.e$d>> r9 = r9._notificationsQueryResult
            com.expedia.bookings.platformfeatures.result.EGResult$Error r3 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
            java.lang.Throwable r4 = new java.lang.Throwable
            r4.<init>(r2)
            r3.<init>(r10, r4)
            r0.L$0 = r8
            r0.label = r5
            java.lang.Object r9 = r9.emit(r3, r0)
            if (r9 != r1) goto L9d
            goto Lcb
        L9d:
            kotlin.Unit r9 = kotlin.Unit.f159932a
            return r9
        La0:
            aw3.e0<com.expedia.bookings.platformfeatures.result.EGResult<jg1.e$d>> r9 = r9._notificationsQueryResult
            com.expedia.bookings.platformfeatures.result.EGResult$Success r2 = new com.expedia.bookings.platformfeatures.result.EGResult$Success
            r2.<init>(r10)
            r0.L$0 = r8
            r0.label = r4
            java.lang.Object r9 = r9.emit(r2, r0)
            if (r9 != r1) goto Lb2
            goto Lcb
        Lb2:
            kotlin.Unit r9 = kotlin.Unit.f159932a
            return r9
        Lb5:
            aw3.e0<com.expedia.bookings.platformfeatures.result.EGResult<jg1.e$d>> r9 = r9._notificationsQueryResult
            com.expedia.bookings.platformfeatures.result.EGResult$Error r10 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
            java.lang.Throwable r4 = new java.lang.Throwable
            r4.<init>(r2)
            r10.<init>(r8, r4)
            r0.L$0 = r8
            r0.label = r3
            java.lang.Object r9 = r9.emit(r10, r0)
            if (r9 != r1) goto Lcc
        Lcb:
            return r1
        Lcc:
            kotlin.Unit r9 = kotlin.Unit.f159932a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.communications.data.repository.CommunicationCenterQueryRepositoryImpl.fetchNewNotificationsQuery(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.expedia.communications.data.repository.CommunicationCenterQueryRepository
    @NotNull
    public InterfaceC5604i<EGResult<CommunicationCenterConversationsListQuery.Data>> getConversationsQueryResult() {
        return this.conversationsQueryResult;
    }

    @Override // com.expedia.communications.data.repository.CommunicationCenterQueryRepository
    @NotNull
    public InterfaceC5604i<EGResult<CommunicationCenterEntryPointQuery.Data>> getNewActivityQueryResult() {
        return this.newActivityQueryResult;
    }

    @Override // com.expedia.communications.data.repository.CommunicationCenterQueryRepository
    @NotNull
    public InterfaceC5604i<EGResult<CommunicationCenterQuery.Data>> getNotificationsQueryResult() {
        return this.notificationsQueryResult;
    }
}
