package com.expedia.communications.p109vm;

import androidx.view.C4089e1;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5605i0;
import com.expedia.communications.p109vm.MessagePreviewsEvent;
import com.expedia.communications.performance.VrboInboxComponentsKt;
import com.expedia.communications.tracking.CommunicationCenterTracking;
import com.expedia.performance.tracker.model.ScreenId;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tj0.InterfaceC72640c0;
import tj0.ViewInit;
import tz2.InterfaceC74591w;
import ur1.C76257d;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: MessagePreviewsViewModel.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R \u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00140\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, m122960d2 = {"Lcom/expedia/communications/vm/MessagePreviewsViewModelImpl;", "Lcom/expedia/communications/vm/MessagePreviewsViewModel;", "Lcom/expedia/communications/tracking/CommunicationCenterTracking;", "communicationCenterTracking", "Lur1/d;", "commCenterClickProvider", "Ltj0/c0;", "rumTrackerProvider", "<init>", "(Lcom/expedia/communications/tracking/CommunicationCenterTracking;Lur1/d;Ltj0/c0;)V", "", "refreshPage", "()V", "trackScreenStarted", "Lcom/expedia/communications/tracking/CommunicationCenterTracking;", "getCommunicationCenterTracking", "()Lcom/expedia/communications/tracking/CommunicationCenterTracking;", "Lur1/d;", "Ltj0/c0;", "Law3/d0;", "Lcom/expedia/communications/vm/MessagePreviewsEvent;", "_refreshTrigger", "Law3/d0;", "Law3/i0;", "refreshTrigger", "Law3/i0;", "getRefreshTrigger", "()Law3/i0;", "Ltz2/w;", "getLocalTracking", "()Ltz2/w;", "localTracking", "getClickProvider", "()Lur1/d;", "clickProvider", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class MessagePreviewsViewModelImpl extends MessagePreviewsViewModel {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5595d0<MessagePreviewsEvent> _refreshTrigger;

    @NotNull
    private final C76257d commCenterClickProvider;

    @NotNull
    private final CommunicationCenterTracking communicationCenterTracking;

    @NotNull
    private final InterfaceC5605i0<MessagePreviewsEvent> refreshTrigger;

    @NotNull
    private final InterfaceC72640c0 rumTrackerProvider;

    /* compiled from: MessagePreviewsViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.communications.vm.MessagePreviewsViewModelImpl$refreshPage$1", m123675f = "MessagePreviewsViewModel.kt", m123676l = {42}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.communications.vm.MessagePreviewsViewModelImpl$refreshPage$1 */
    public static final class C142351 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C142351(Continuation<? super C142351> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MessagePreviewsViewModelImpl.this.new C142351(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = MessagePreviewsViewModelImpl.this._refreshTrigger;
                MessagePreviewsEvent.RefreshScreen refreshScreen = MessagePreviewsEvent.RefreshScreen.INSTANCE;
                this.label = 1;
                if (interfaceC5595d0.emit(refreshScreen, this) == objM68194g) {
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
            return ((C142351) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public MessagePreviewsViewModelImpl(@NotNull CommunicationCenterTracking communicationCenterTracking, @NotNull C76257d commCenterClickProvider, @NotNull InterfaceC72640c0 rumTrackerProvider) {
        Intrinsics.checkNotNullParameter(communicationCenterTracking, "communicationCenterTracking");
        Intrinsics.checkNotNullParameter(commCenterClickProvider, "commCenterClickProvider");
        Intrinsics.checkNotNullParameter(rumTrackerProvider, "rumTrackerProvider");
        this.communicationCenterTracking = communicationCenterTracking;
        this.commCenterClickProvider = commCenterClickProvider;
        this.rumTrackerProvider = rumTrackerProvider;
        InterfaceC5595d0<MessagePreviewsEvent> interfaceC5595d0M25715b = C5609k0.m25715b(0, 0, null, 7, null);
        this._refreshTrigger = interfaceC5595d0M25715b;
        this.refreshTrigger = interfaceC5595d0M25715b;
    }

    @Override // com.expedia.communications.p109vm.MessagePreviewsViewModel
    @NotNull
    /* renamed from: getClickProvider, reason: from getter */
    public C76257d getCommCenterClickProvider() {
        return this.commCenterClickProvider;
    }

    @NotNull
    public final CommunicationCenterTracking getCommunicationCenterTracking() {
        return this.communicationCenterTracking;
    }

    @Override // com.expedia.communications.p109vm.MessagePreviewsViewModel
    @NotNull
    public InterfaceC74591w getLocalTracking() {
        return this.communicationCenterTracking;
    }

    @Override // com.expedia.communications.p109vm.MessagePreviewsViewModel
    @NotNull
    public InterfaceC5605i0<MessagePreviewsEvent> getRefreshTrigger() {
        return this.refreshTrigger;
    }

    @Override // com.expedia.communications.p109vm.MessagePreviewsViewModel
    public void refreshPage() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C142351(null), 3, null);
    }

    @Override // com.expedia.communications.p109vm.MessagePreviewsViewModel
    public void trackScreenStarted() {
        InterfaceC72640c0 interfaceC72640c0 = this.rumTrackerProvider;
        ScreenId screenId = ScreenId.VRBO_INBOX;
        interfaceC72640c0.trackEvent(new ViewInit(screenId.getId(), screenId.getId(), VrboInboxComponentsKt.getVrboInboxComponentsIds(), null, 8, null));
    }
}
