package com.expedia.profile.personalinfo;

import aw3.InterfaceC5595d0;
import com.expedia.bookings.androidcommon.utils.coroutines.CoroutineHelper;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.google.android.gms.maps.model.PinConfig;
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
import xv3.AbstractC84087k0;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: EventHandler.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/profile/personalinfo/EventHandlerImpl;", "Lcom/expedia/profile/personalinfo/EventHandler;", "Lcom/expedia/profile/personalinfo/EventFlowProvider;", CancelUrlParams.flow, "Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;", "coroutineHelper", "Lxv3/k0;", "ioCoroutineDispatcher", "<init>", "(Lcom/expedia/profile/personalinfo/EventFlowProvider;Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;Lxv3/k0;)V", "Lcom/expedia/profile/personalinfo/Event;", "event", "", "takeEvent", "(Lcom/expedia/profile/personalinfo/Event;)V", "Lcom/expedia/profile/personalinfo/EventFlowProvider;", "Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;", "Lxv3/k0;", "Lxv3/b2;", "currentJob", "Lxv3/b2;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class EventHandlerImpl implements EventHandler {
    public static final int $stable = 8;

    @NotNull
    private final CoroutineHelper coroutineHelper;
    private InterfaceC84046b2 currentJob;

    @NotNull
    private final EventFlowProvider flow;

    @NotNull
    private final AbstractC84087k0 ioCoroutineDispatcher;

    /* compiled from: EventHandler.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.personalinfo.EventHandlerImpl$takeEvent$1", m123675f = "EventHandler.kt", m123676l = {PinConfig.BITMAP_WIDTH_DP}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.personalinfo.EventHandlerImpl$takeEvent$1 */
    public static final class C177091 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Event $event;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C177091(Event event, Continuation<? super C177091> continuation) {
            super(2, continuation);
            this.$event = event;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EventHandlerImpl.this.new C177091(this.$event, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0<Event> getFlow = EventHandlerImpl.this.flow.getGetFlow();
                Event event = this.$event;
                this.label = 1;
                if (getFlow.emit(event, this) == objM68194g) {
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
            return ((C177091) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public EventHandlerImpl(@NotNull EventFlowProvider flow, @NotNull CoroutineHelper coroutineHelper, @NotNull AbstractC84087k0 ioCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(coroutineHelper, "coroutineHelper");
        Intrinsics.checkNotNullParameter(ioCoroutineDispatcher, "ioCoroutineDispatcher");
        this.flow = flow;
        this.coroutineHelper = coroutineHelper;
        this.ioCoroutineDispatcher = ioCoroutineDispatcher;
    }

    @Override // com.expedia.profile.personalinfo.EventHandler
    public void takeEvent(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.coroutineHelper.cancelJob(this.currentJob);
        this.currentJob = C84086k.m264625d(CoroutineHelper.DefaultImpls.getCoroutineScope$default(this.coroutineHelper, this.ioCoroutineDispatcher, null, 2, null), null, null, new C177091(event, null), 3, null);
    }
}
