package com.expedia.communications.inbox;

import as1.AnalyticsUiState;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.communications.CommunicationCenterService;
import com.expedia.communications.data.EntryPointUiState;
import com.expedia.communications.tracking.CommunicationCenterTracking;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jg1.CommunicationCenterEntryPointQuery;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: CommunicationCenterRepo.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J#\u0010\u0013\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0013\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0018\u0010\u0012J\u000f\u0010\u0019\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0019\u0010\u0012J\u000f\u0010\u001a\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001a\u0010\u0012J\u000f\u0010\u001b\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001b\u0010\u0012J\u000f\u0010\u001c\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001c\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010 R\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00140$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010&R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020)0$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010&¨\u0006,"}, m122960d2 = {"Lcom/expedia/communications/inbox/CommunicationCenterRepoImpl;", "Lcom/expedia/communications/inbox/CommunicationCenterRepo;", "Lcom/expedia/communications/CommunicationCenterService;", "service", "Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;", "bucketingUtil", "Lcom/expedia/communications/tracking/CommunicationCenterTracking;", "communicationCenterTracking", "Lxv3/o0;", "ioScope", "<init>", "(Lcom/expedia/communications/CommunicationCenterService;Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;Lcom/expedia/communications/tracking/CommunicationCenterTracking;Lxv3/o0;)V", "Ljg1/d$d;", "", "handleUpdate", "(Ljg1/d$d;)V", "updateAnalyticsValues", "updateUnseenActivity", "()V", "updateEntryPoint", "", "unseenNotifications", "unreadConversations", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "clearUnseenNotifications", "clearUnseenNotificationsOnTabLoaded", "clearUnseenActivityOnAllConversationsSeen", "trackImpression", "trackClicks", "Lcom/expedia/communications/CommunicationCenterService;", "Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;", "Lcom/expedia/communications/tracking/CommunicationCenterTracking;", "Lxv3/o0;", "Lcom/expedia/communications/data/EntryPointUiState;", "entryPointUiState", "Lcom/expedia/communications/data/EntryPointUiState;", "Law3/s0;", "getUnseenNotifications", "()Law3/s0;", "getUnreadMessages", "unreadMessages", "", "getNewActivity", "newActivity", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CommunicationCenterRepoImpl implements CommunicationCenterRepo {
    public static final int $stable = 8;

    @NotNull
    private final CommunicationCenterBucketingUtil bucketingUtil;

    @NotNull
    private final CommunicationCenterTracking communicationCenterTracking;

    @NotNull
    private final EntryPointUiState entryPointUiState;

    @NotNull
    private final InterfaceC84103o0 ioScope;

    @NotNull
    private final CommunicationCenterService service;

    /* compiled from: CommunicationCenterRepo.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.communications.inbox.CommunicationCenterRepoImpl$updateEntryPoint$1", m123675f = "CommunicationCenterRepo.kt", m123676l = {58}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.communications.inbox.CommunicationCenterRepoImpl$updateEntryPoint$1 */
    public static final class C141771 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: CommunicationCenterRepo.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Law3/j;", "Lma/e;", "Ljg1/d$d;", "", "it", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.communications.inbox.CommunicationCenterRepoImpl$updateEntryPoint$1$1", m123675f = "CommunicationCenterRepo.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.communications.inbox.CommunicationCenterRepoImpl$updateEntryPoint$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<InterfaceC5606j<? super C46469e<CommunicationCenterEntryPointQuery.Data>>, Throwable, Continuation<? super Unit>, Object> {
            int label;

            public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(InterfaceC5606j<? super C46469e<CommunicationCenterEntryPointQuery.Data>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
                return new AnonymousClass1(continuation).invokeSuspend(Unit.f159932a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                return Unit.f159932a;
            }
        }

        /* compiled from: CommunicationCenterRepo.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lma/e;", "Ljg1/d$d;", "it", "", "<anonymous>", "(Lma/e;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.communications.inbox.CommunicationCenterRepoImpl$updateEntryPoint$1$2", m123675f = "CommunicationCenterRepo.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.communications.inbox.CommunicationCenterRepoImpl$updateEntryPoint$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<C46469e<CommunicationCenterEntryPointQuery.Data>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ CommunicationCenterRepoImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(CommunicationCenterRepoImpl communicationCenterRepoImpl, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = communicationCenterRepoImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                CommunicationCenterEntryPointQuery.Data data = (CommunicationCenterEntryPointQuery.Data) ((C46469e) this.L$0).data;
                if (data == null) {
                    return null;
                }
                this.this$0.handleUpdate(data);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(C46469e<CommunicationCenterEntryPointQuery.Data> c46469e, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(c46469e, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public C141771(Continuation<? super C141771> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CommunicationCenterRepoImpl.this.new C141771(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM25665P = C5608k.m25665P(C5608k.m25688g(CommunicationCenterRepoImpl.this.service.fetchEntryPoint(), new AnonymousClass1(null)), new AnonymousClass2(CommunicationCenterRepoImpl.this, null));
                this.label = 1;
                if (C5608k.m25694j(interfaceC5604iM25665P, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C141771) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public CommunicationCenterRepoImpl(@NotNull CommunicationCenterService service, @NotNull CommunicationCenterBucketingUtil bucketingUtil, @NotNull CommunicationCenterTracking communicationCenterTracking, @NotNull InterfaceC84103o0 ioScope) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(bucketingUtil, "bucketingUtil");
        Intrinsics.checkNotNullParameter(communicationCenterTracking, "communicationCenterTracking");
        Intrinsics.checkNotNullParameter(ioScope, "ioScope");
        this.service = service;
        this.bucketingUtil = bucketingUtil;
        this.communicationCenterTracking = communicationCenterTracking;
        this.ioScope = ioScope;
        this.entryPointUiState = new EntryPointUiState(null, null, C5629u0.m25784a(0), C5629u0.m25784a(0), C5629u0.m25784a(Boolean.FALSE), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleUpdate(CommunicationCenterEntryPointQuery.Data data) {
        Integer value;
        Integer notificationUnseenCount;
        Integer value2;
        Integer messageUnseenCount;
        EntryPointUiState entryPointUiState = this.entryPointUiState;
        InterfaceC5597e0<Integer> unseenNotifications = entryPointUiState.getUnseenNotifications();
        do {
            value = unseenNotifications.getValue();
            value.intValue();
            notificationUnseenCount = data.getCommunicationCenterEntryPoint().getNotificationUnseenCount();
        } while (!unseenNotifications.compareAndSet(value, Integer.valueOf(notificationUnseenCount != null ? notificationUnseenCount.intValue() : entryPointUiState.getUnseenNotifications().getValue().intValue())));
        InterfaceC5597e0<Integer> unreadConversations = entryPointUiState.getUnreadConversations();
        do {
            value2 = unreadConversations.getValue();
            value2.intValue();
            messageUnseenCount = data.getCommunicationCenterEntryPoint().getMessageUnseenCount();
        } while (!unreadConversations.compareAndSet(value2, Integer.valueOf(messageUnseenCount != null ? messageUnseenCount.intValue() : entryPointUiState.getUnreadConversations().getValue().intValue())));
        updateAnalyticsValues(data);
        updateUnseenActivity();
    }

    private final void updateAnalyticsValues(CommunicationCenterEntryPointQuery.Data data) {
        List<AnalyticsUiState> listM123527n;
        List<AnalyticsUiState> listM123527n2;
        CommunicationCenterEntryPointQuery.CommunicationCenterEntryPoint communicationCenterEntryPoint = data.getCommunicationCenterEntryPoint();
        EntryPointUiState entryPointUiState = this.entryPointUiState;
        List<CommunicationCenterEntryPointQuery.ImpressionAnalytic> listM109336d = communicationCenterEntryPoint.m109336d();
        if (listM109336d != null) {
            List<CommunicationCenterEntryPointQuery.ImpressionAnalytic> list = listM109336d;
            listM123527n = new ArrayList<>(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                listM123527n.add(new AnalyticsUiState(((CommunicationCenterEntryPointQuery.ImpressionAnalytic) it.next()).getClientSideImpressionEventAnalytics(), false, 2, (DefaultConstructorMarker) null));
            }
        } else {
            listM123527n = C41063f.m123527n();
        }
        entryPointUiState.setImpressionAnalytics(listM123527n);
        EntryPointUiState entryPointUiState2 = this.entryPointUiState;
        List<CommunicationCenterEntryPointQuery.ClickAnalytic> listM109333a = communicationCenterEntryPoint.m109333a();
        if (listM109333a != null) {
            List<CommunicationCenterEntryPointQuery.ClickAnalytic> list2 = listM109333a;
            listM123527n2 = new ArrayList<>(C41064g.m123540y(list2, 10));
            Iterator<T> it4 = list2.iterator();
            while (it4.hasNext()) {
                listM123527n2.add(new AnalyticsUiState(((CommunicationCenterEntryPointQuery.ClickAnalytic) it4.next()).getClientSideAnalytics(), false, 2, (DefaultConstructorMarker) null));
            }
        } else {
            listM123527n2 = C41063f.m123527n();
        }
        entryPointUiState2.setClickAnalytics(listM123527n2);
    }

    private final void updateUnseenActivity() {
        Boolean value;
        EntryPointUiState entryPointUiState = this.entryPointUiState;
        boolean z14 = false;
        if (!this.bucketingUtil.shouldShowAppBadging() || this.bucketingUtil.shouldShowInboxTab() ? !(!this.bucketingUtil.shouldShowInboxTab() ? entryPointUiState.getUnseenNotifications().getValue().intValue() <= 0 : entryPointUiState.getUnreadConversations().getValue().intValue() + entryPointUiState.getUnseenNotifications().getValue().intValue() <= 0) : entryPointUiState.getUnreadConversations().getValue().intValue() > 0) {
            z14 = true;
        }
        InterfaceC5597e0<Boolean> unseenActivity = entryPointUiState.getUnseenActivity();
        do {
            value = unseenActivity.getValue();
            value.getClass();
        } while (!unseenActivity.compareAndSet(value, Boolean.valueOf(z14)));
    }

    @Override // com.expedia.communications.inbox.CommunicationCenterRepo
    public void clearUnseenActivityOnAllConversationsSeen() {
        updateEntryPoint(0, 0);
    }

    @Override // com.expedia.communications.inbox.CommunicationCenterRepo
    public void clearUnseenNotifications() {
        if (this.bucketingUtil.shouldShowInboxTab() || this.bucketingUtil.shouldShowAppBadging()) {
            return;
        }
        clearUnseenNotificationsOnTabLoaded();
    }

    @Override // com.expedia.communications.inbox.CommunicationCenterRepo
    public void clearUnseenNotificationsOnTabLoaded() {
        Integer value;
        InterfaceC5597e0<Integer> unseenNotifications = this.entryPointUiState.getUnseenNotifications();
        do {
            value = unseenNotifications.getValue();
            value.intValue();
        } while (!unseenNotifications.compareAndSet(value, 0));
        updateUnseenActivity();
    }

    @Override // com.expedia.communications.inbox.CommunicationCenterRepo
    @NotNull
    public InterfaceC5625s0<Boolean> getNewActivity() {
        return this.entryPointUiState.getUnseenActivity();
    }

    @Override // com.expedia.communications.inbox.CommunicationCenterRepo
    @NotNull
    public InterfaceC5625s0<Integer> getUnreadMessages() {
        return this.entryPointUiState.getUnreadConversations();
    }

    @Override // com.expedia.communications.inbox.CommunicationCenterRepo
    @NotNull
    public InterfaceC5625s0<Integer> getUnseenNotifications() {
        return this.entryPointUiState.getUnseenNotifications();
    }

    @Override // com.expedia.communications.inbox.CommunicationCenterRepo
    public void trackClicks() {
        if (this.entryPointUiState.getClickAnalytics().isEmpty()) {
            this.communicationCenterTracking.trackMainNavClick(this.entryPointUiState.getUnreadConversations().getValue().intValue(), this.entryPointUiState.getUnreadConversations().getValue());
            return;
        }
        Iterator<T> it = this.entryPointUiState.getClickAnalytics().iterator();
        while (it.hasNext()) {
            this.communicationCenterTracking.trackAnalyticsUiState((AnalyticsUiState) it.next());
        }
    }

    @Override // com.expedia.communications.inbox.CommunicationCenterRepo
    public void trackImpression() {
        if (this.entryPointUiState.getImpressionAnalytics().isEmpty()) {
            this.communicationCenterTracking.trackMainNavIndicatorImpression();
            return;
        }
        Iterator<T> it = this.entryPointUiState.getImpressionAnalytics().iterator();
        while (it.hasNext()) {
            this.communicationCenterTracking.trackAnalyticsUiState((AnalyticsUiState) it.next());
        }
    }

    @Override // com.expedia.communications.inbox.CommunicationCenterRepo
    public void updateEntryPoint() {
        C84086k.m264625d(this.ioScope, null, null, new C141771(null), 3, null);
    }

    @Override // com.expedia.communications.inbox.CommunicationCenterRepo
    public void updateEntryPoint(Integer unseenNotifications, Integer unreadConversations) {
        Integer value;
        Integer value2;
        if (unseenNotifications != null) {
            int iIntValue = unseenNotifications.intValue();
            InterfaceC5597e0<Integer> unseenNotifications2 = this.entryPointUiState.getUnseenNotifications();
            do {
                value2 = unseenNotifications2.getValue();
                value2.intValue();
            } while (!unseenNotifications2.compareAndSet(value2, Integer.valueOf(iIntValue)));
        }
        if (unreadConversations != null) {
            int iIntValue2 = unreadConversations.intValue();
            InterfaceC5597e0<Integer> unreadConversations2 = this.entryPointUiState.getUnreadConversations();
            do {
                value = unreadConversations2.getValue();
                value.intValue();
            } while (!unreadConversations2.compareAndSet(value, Integer.valueOf(iIntValue2)));
        }
        updateUnseenActivity();
    }
}
