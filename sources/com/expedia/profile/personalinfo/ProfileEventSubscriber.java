package com.expedia.profile.personalinfo;

import aw3.InterfaceC5595d0;
import aw3.InterfaceC5606j;
import com.expedia.bookings.androidcommon.utils.coroutines.CoroutineHelper;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.profile.action.resolver.SDUIActionResolver;
import com.expedia.profile.personalinfo.Event;
import du3.C23268a;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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

/* compiled from: ProfileEventSubscriber.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B3\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0018R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/profile/personalinfo/ProfileEventSubscriber;", "Lcom/expedia/profile/personalinfo/EventSubscriber;", "Lcom/expedia/profile/action/resolver/SDUIActionResolver;", "sduiActionResolver", "Lcom/expedia/profile/personalinfo/NativeActionHandler;", "nativeActionHandler", "Lcom/expedia/profile/personalinfo/EventFlowProvider;", CancelUrlParams.flow, "Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;", "coroutineHelper", "Lxv3/k0;", "ioCoroutineDispatcher", "<init>", "(Lcom/expedia/profile/action/resolver/SDUIActionResolver;Lcom/expedia/profile/personalinfo/NativeActionHandler;Lcom/expedia/profile/personalinfo/EventFlowProvider;Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;Lxv3/k0;)V", "Lcom/expedia/profile/personalinfo/Event;", "event", "", "handleEvent", "(Lcom/expedia/profile/personalinfo/Event;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "subscribeToEvents", "()V", "Lcom/expedia/profile/action/resolver/SDUIActionResolver;", "Lcom/expedia/profile/personalinfo/NativeActionHandler;", "Lcom/expedia/profile/personalinfo/EventFlowProvider;", "Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;", "Lxv3/k0;", "Lxv3/b2;", "currentJob", "Lxv3/b2;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ProfileEventSubscriber implements EventSubscriber {
    public static final int $stable = 8;

    @NotNull
    private final CoroutineHelper coroutineHelper;
    private InterfaceC84046b2 currentJob;

    @NotNull
    private final EventFlowProvider flow;

    @NotNull
    private final AbstractC84087k0 ioCoroutineDispatcher;

    @NotNull
    private final NativeActionHandler nativeActionHandler;

    @NotNull
    private final SDUIActionResolver sduiActionResolver;

    /* compiled from: ProfileEventSubscriber.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.personalinfo.ProfileEventSubscriber$subscribeToEvents$1", m123675f = "ProfileEventSubscriber.kt", m123676l = {24}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.personalinfo.ProfileEventSubscriber$subscribeToEvents$1 */
    public static final class C177141 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C177141(Continuation<? super C177141> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProfileEventSubscriber.this.new C177141(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0<Event> getFlow = ProfileEventSubscriber.this.flow.getGetFlow();
                final ProfileEventSubscriber profileEventSubscriber = ProfileEventSubscriber.this;
                InterfaceC5606j<? super Event> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.profile.personalinfo.ProfileEventSubscriber.subscribeToEvents.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Event) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Event event, Continuation<? super Unit> continuation) {
                        Object objHandleEvent = profileEventSubscriber.handleEvent(event, continuation);
                        return objHandleEvent == C23268a.m68194g() ? objHandleEvent : Unit.f159932a;
                    }
                };
                this.label = 1;
                if (getFlow.collect(interfaceC5606j, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C177141) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public ProfileEventSubscriber(@NotNull SDUIActionResolver sduiActionResolver, @NotNull NativeActionHandler nativeActionHandler, @NotNull EventFlowProvider flow, @NotNull CoroutineHelper coroutineHelper, @NotNull AbstractC84087k0 ioCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(sduiActionResolver, "sduiActionResolver");
        Intrinsics.checkNotNullParameter(nativeActionHandler, "nativeActionHandler");
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(coroutineHelper, "coroutineHelper");
        Intrinsics.checkNotNullParameter(ioCoroutineDispatcher, "ioCoroutineDispatcher");
        this.sduiActionResolver = sduiActionResolver;
        this.nativeActionHandler = nativeActionHandler;
        this.flow = flow;
        this.coroutineHelper = coroutineHelper;
        this.ioCoroutineDispatcher = ioCoroutineDispatcher;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object handleEvent(Event event, Continuation<? super Unit> continuation) {
        if (event instanceof Event.SDUIEvent) {
            this.sduiActionResolver.resolve(((Event.SDUIEvent) event).getAction());
            return Unit.f159932a;
        }
        if (!(event instanceof Event.Native)) {
            throw new NoWhenBranchMatchedException();
        }
        Object objHandle = this.nativeActionHandler.handle(((Event.Native) event).getAction(), continuation);
        return objHandle == C23268a.m68194g() ? objHandle : Unit.f159932a;
    }

    @Override // com.expedia.profile.personalinfo.EventSubscriber
    public void subscribeToEvents() {
        this.coroutineHelper.cancelJob(this.currentJob);
        this.currentJob = C84086k.m264625d(CoroutineHelper.DefaultImpls.getCoroutineScope$default(this.coroutineHelper, this.ioCoroutineDispatcher, null, 2, null), null, null, new C177141(null), 3, null);
    }
}
