package com.p063eg.clickstream.debugger;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.InterfaceC5625s0;
import com.p063eg.clickstream.serde.Key;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vx3.C78546a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: EventDebuggerViewModel.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\tR#\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/eg/clickstream/debugger/EventDebuggerViewModel;", "Landroidx/lifecycle/d1;", "Lcom/eg/clickstream/debugger/EventValidator;", "eventValidator", "<init>", "(Lcom/eg/clickstream/debugger/EventValidator;)V", "", "clearEvents", "()V", "Lcom/eg/clickstream/debugger/EventValidator;", "Law3/s0;", "", "Lcom/eg/clickstream/debugger/ValidatedEvent;", Key.EVENTS, "Law3/s0;", "getEvents", "()Law3/s0;", "", "eventCountMax", "I", "getEventCountMax", "()I", "clickstream-debugger_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final class EventDebuggerViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;
    private final int eventCountMax;

    @NotNull
    private final EventValidator eventValidator;

    @NotNull
    private final InterfaceC5625s0<List<ValidatedEvent>> events;

    /* compiled from: EventDebuggerViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.eg.clickstream.debugger.EventDebuggerViewModel$clearEvents$1", m123675f = "EventDebuggerViewModel.kt", m123676l = {19}, m123677m = "invokeSuspend")
    /* renamed from: com.eg.clickstream.debugger.EventDebuggerViewModel$clearEvents$1 */
    public static final class C90141 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C90141(Continuation<? super C90141> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return EventDebuggerViewModel.this.new C90141(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                EventValidator eventValidator = EventDebuggerViewModel.this.eventValidator;
                this.label = 1;
                if (eventValidator.clearAll(this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C90141) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public EventDebuggerViewModel(@NotNull EventValidator eventValidator) {
        Intrinsics.checkNotNullParameter(eventValidator, "eventValidator");
        this.eventValidator = eventValidator;
        this.events = eventValidator.getValidatedEvents();
        this.eventCountMax = eventValidator.getEventCountMax();
    }

    public final void clearEvents() {
        C78546a.m246632b("Cleared " + this.events.getValue().size() + " events", new Object[0]);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C90141(null), 3, null);
    }

    public final int getEventCountMax() {
        return this.eventCountMax;
    }

    @NotNull
    public final InterfaceC5625s0<List<ValidatedEvent>> getEvents() {
        return this.events;
    }
}
