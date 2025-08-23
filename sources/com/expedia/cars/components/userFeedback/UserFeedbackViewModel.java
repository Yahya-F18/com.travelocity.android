package com.expedia.cars.components.userFeedback;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5609k0;
import aw3.C5629u0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.cars.analytics.CarsTracking;
import com.expedia.cars.components.userFeedback.FeedbackEvent;
import com.expedia.cars.data.feedback.UserFeedback;
import du3.C23268a;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: UserFeedbackViewModel.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R,\u0010\u001f\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u001c0\u00188F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m122960d2 = {"Lcom/expedia/cars/components/userFeedback/UserFeedbackViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/cars/data/feedback/UserFeedback;", "userFeedback", "Lcom/expedia/cars/analytics/CarsTracking;", "tracking", "<init>", "(Lcom/expedia/cars/data/feedback/UserFeedback;Lcom/expedia/cars/analytics/CarsTracking;)V", "Law3/d0;", "Lcom/expedia/cars/components/userFeedback/FeedbackEvent;", "_oneShotEvents", "Law3/d0;", "Law3/i0;", "oneShotEvents", "Law3/i0;", "Law3/e0;", "Lcom/expedia/cars/components/userFeedback/FeedbackState;", "_state", "Law3/e0;", "Law3/s0;", "state", "Law3/s0;", "getState", "()Law3/s0;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "event", "", "getAction", "()Lkotlin/jvm/functions/Function1;", "action", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class UserFeedbackViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5595d0<FeedbackEvent> _oneShotEvents;

    @NotNull
    private final InterfaceC5597e0<FeedbackState> _state;

    @NotNull
    private final InterfaceC5605i0<FeedbackEvent> oneShotEvents;

    @NotNull
    private final InterfaceC5625s0<FeedbackState> state;

    /* compiled from: UserFeedbackViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.cars.components.userFeedback.UserFeedbackViewModel$1", m123675f = "UserFeedbackViewModel.kt", m123676l = {32}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.cars.components.userFeedback.UserFeedbackViewModel$1 */
    public static final class C136201 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CarsTracking $tracking;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C136201(CarsTracking carsTracking, Continuation<? super C136201> continuation) {
            super(2, continuation);
            this.$tracking = carsTracking;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UserFeedbackViewModel.this.new C136201(this.$tracking, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0 interfaceC5605i0 = UserFeedbackViewModel.this.oneShotEvents;
                final UserFeedbackViewModel userFeedbackViewModel = UserFeedbackViewModel.this;
                final CarsTracking carsTracking = this.$tracking;
                InterfaceC5606j interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.cars.components.userFeedback.UserFeedbackViewModel.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((FeedbackEvent) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(FeedbackEvent feedbackEvent, Continuation<? super Unit> continuation) {
                        if (feedbackEvent instanceof FeedbackEvent.UpdateSelection) {
                            Object objEmit = userFeedbackViewModel._state.emit(FeedbackState.copy$default(userFeedbackViewModel.getState().getValue(), ((FeedbackEvent.UpdateSelection) feedbackEvent).getSelection(), null, null, null, 14, null), continuation);
                            return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
                        }
                        if (feedbackEvent instanceof FeedbackEvent.UpdateState) {
                            Object objEmit2 = userFeedbackViewModel._state.emit(FeedbackState.copy$default(userFeedbackViewModel.getState().getValue(), Selection.copy$default(userFeedbackViewModel.getState().getValue().getSelection(), ((FeedbackEvent.UpdateState) feedbackEvent).getSelection(), null, null, 6, null), null, null, null, 14, null), continuation);
                            return objEmit2 == C23268a.m68194g() ? objEmit2 : Unit.f159932a;
                        }
                        if (feedbackEvent instanceof FeedbackEvent.UpdateUserInput) {
                            Object objEmit3 = userFeedbackViewModel._state.emit(FeedbackState.copy$default(userFeedbackViewModel.getState().getValue(), null, ((FeedbackEvent.UpdateUserInput) feedbackEvent).getInput(), null, null, 13, null), continuation);
                            return objEmit3 == C23268a.m68194g() ? objEmit3 : Unit.f159932a;
                        }
                        if (!(feedbackEvent instanceof FeedbackEvent.SendAnalytics)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        carsTracking.trackClick(((FeedbackEvent.SendAnalytics) feedbackEvent).getCarAnalytics());
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (interfaceC5605i0.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C136201) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public UserFeedbackViewModel(@NotNull UserFeedback userFeedback, @NotNull CarsTracking tracking) {
        Intrinsics.checkNotNullParameter(userFeedback, "userFeedback");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        InterfaceC5595d0<FeedbackEvent> interfaceC5595d0M25715b = C5609k0.m25715b(1, 0, null, 6, null);
        this._oneShotEvents = interfaceC5595d0M25715b;
        this.oneShotEvents = interfaceC5595d0M25715b;
        InterfaceC5597e0<FeedbackState> interfaceC5597e0M25784a = C5629u0.m25784a(new FeedbackState(null, null, userFeedback, null, 11, null));
        this._state = interfaceC5597e0M25784a;
        this.state = interfaceC5597e0M25784a;
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C136201(tracking, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _get_action_$lambda$0(UserFeedbackViewModel userFeedbackViewModel, FeedbackEvent act) {
        Intrinsics.checkNotNullParameter(act, "act");
        C84086k.m264625d(C4089e1.m18680a(userFeedbackViewModel), null, null, new UserFeedbackViewModel$action$1$1(act, userFeedbackViewModel, null), 3, null);
        return Unit.f159932a;
    }

    @NotNull
    public final Function1<FeedbackEvent, Unit> getAction() {
        return new Function1() { // from class: com.expedia.cars.components.userFeedback.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserFeedbackViewModel._get_action_$lambda$0(this.f50748d, (FeedbackEvent) obj);
            }
        };
    }

    @NotNull
    public final InterfaceC5625s0<FeedbackState> getState() {
        return this.state;
    }
}
