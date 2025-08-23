package com.expedia.cars.recommendation;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.InvokeError;
import com.expedia.bookings.utils.InvokeStarted;
import com.expedia.bookings.utils.InvokeStatus;
import com.expedia.bookings.utils.InvokeSuccess;
import com.expedia.bookings.utils.NetworkInteractor;
import com.expedia.cars.analytics.CarsTracking;
import com.expedia.cars.common.BaseComponentsKt;
import com.expedia.cars.components.userFeedback.FeedbackResponse;
import com.expedia.cars.components.userFeedback.FeedbackState;
import com.expedia.cars.data.details.Action;
import com.expedia.cars.data.feedback.CarFeedBackRequest;
import com.expedia.cars.domain.CarApiUseCase;
import com.expedia.cars.recommendation.CustomerRecommendationViewEffect;
import com.expedia.cars.recommendation.CustomerRecommendationViewEvent;
import com.expedia.cars.shared.CarsDetailSharedState;
import com.expedia.cars.shared.SharedDetailViewState;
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
import md0.EnumC47048bv;
import org.jetbrains.annotations.NotNull;
import tl.CarAnalytics;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zv3.C88751j;
import zv3.InterfaceC88748g;

/* compiled from: CustomerRecommendationViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B;\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\"\u001a\u00020!2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b\"\u0010#J3\u0010'\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u001e2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b'\u0010(J\u0019\u0010)\u001a\u00020\u00112\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010+R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010,R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010-R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010.\u001a\u0004\b/\u00100R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00101R\u001a\u00104\u001a\b\u0012\u0004\u0012\u000203028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u001a\u00107\u001a\b\u0012\u0004\u0012\u000203068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u001a098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0<8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010=\u001a\u0004\b>\u0010?R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020A0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR \u0010E\u001a\b\u0012\u0004\u0012\u00020A0D8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u00110I8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010K¨\u0006L"}, m122960d2 = {"Lcom/expedia/cars/recommendation/CustomerRecommendationViewModelImpl;", "Lcom/expedia/cars/recommendation/CustomerRecommendationViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userStateManager", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "deviceUserAgentIdProvider", "Lcom/expedia/cars/domain/CarApiUseCase;", "carApiUseCase", "Lcom/expedia/cars/analytics/CarsTracking;", "carsTracking", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "Lcom/expedia/cars/shared/CarsDetailSharedState;", "carsDetailSharedState", "<init>", "(Lcom/expedia/bookings/platformfeatures/user/UserState;Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;Lcom/expedia/cars/domain/CarApiUseCase;Lcom/expedia/cars/analytics/CarsTracking;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/cars/shared/CarsDetailSharedState;)V", "", "handleEvents", "()V", "Lcom/expedia/cars/data/details/Action;", "action", "", "args", "handleActions", "(Lcom/expedia/cars/data/details/Action;Ljava/lang/Object;)V", "Lcom/expedia/cars/recommendation/CustomerRecommendationViewEffect;", "effect", "showEffect", "(Lcom/expedia/cars/recommendation/CustomerRecommendationViewEffect;)V", "", "feedback", "referrer", "Lcom/expedia/cars/data/feedback/CarFeedBackRequest;", "getCarFeedBackRequest", "(Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/cars/data/feedback/CarFeedBackRequest;", "url", "Ltl/j;", "carAnalytics", "submitFeedback", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ltl/j;)V", "trackAnalytics", "(Ltl/j;)V", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "Lcom/expedia/cars/domain/CarApiUseCase;", "Lcom/expedia/cars/analytics/CarsTracking;", "getCarsTracking", "()Lcom/expedia/cars/analytics/CarsTracking;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "Law3/d0;", "Lcom/expedia/cars/recommendation/CustomerRecommendationViewEvent;", "_oneShotEvents", "Law3/d0;", "Law3/i0;", "oneShotEvents", "Law3/i0;", "Lzv3/g;", "_effect", "Lzv3/g;", "Law3/i;", "Law3/i;", "getEffect", "()Law3/i;", "Law3/e0;", "Lcom/expedia/cars/shared/SharedDetailViewState;", "_state", "Law3/e0;", "Law3/s0;", "state", "Law3/s0;", "getState", "()Law3/s0;", "Lkotlin/Function1;", "getAction", "()Lkotlin/jvm/functions/Function1;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CustomerRecommendationViewModelImpl extends AbstractC4086d1 implements CustomerRecommendationViewModel {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC88748g<CustomerRecommendationViewEffect> _effect;

    @NotNull
    private final InterfaceC5595d0<CustomerRecommendationViewEvent> _oneShotEvents;

    @NotNull
    private final InterfaceC5597e0<SharedDetailViewState> _state;

    @NotNull
    private final CarApiUseCase carApiUseCase;

    @NotNull
    private final CarsTracking carsTracking;

    @NotNull
    private final DeviceUserAgentIdProvider deviceUserAgentIdProvider;

    @NotNull
    private final InterfaceC5604i<CustomerRecommendationViewEffect> effect;

    @NotNull
    private final InterfaceC5605i0<CustomerRecommendationViewEvent> oneShotEvents;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    @NotNull
    private final InterfaceC5625s0<SharedDetailViewState> state;

    @NotNull
    private final UserState userStateManager;

    /* compiled from: CustomerRecommendationViewModelImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EnumC47048bv.values().length];
            try {
                iArr[EnumC47048bv.f188802G.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: CustomerRecommendationViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.cars.recommendation.CustomerRecommendationViewModelImpl$handleEvents$1", m123675f = "CustomerRecommendationViewModelImpl.kt", m123676l = {Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.cars.recommendation.CustomerRecommendationViewModelImpl$handleEvents$1 */
    public static final class C139011 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C139011(Continuation<? super C139011> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CustomerRecommendationViewModelImpl.this.new C139011(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0 interfaceC5605i0 = CustomerRecommendationViewModelImpl.this.oneShotEvents;
                final CustomerRecommendationViewModelImpl customerRecommendationViewModelImpl = CustomerRecommendationViewModelImpl.this;
                InterfaceC5606j interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.cars.recommendation.CustomerRecommendationViewModelImpl.handleEvents.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((CustomerRecommendationViewEvent) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(CustomerRecommendationViewEvent customerRecommendationViewEvent, Continuation<? super Unit> continuation) {
                        if (customerRecommendationViewEvent instanceof CustomerRecommendationViewEvent.SendAnalytics) {
                            CarAnalytics carAnalytics = ((CustomerRecommendationViewEvent.SendAnalytics) customerRecommendationViewEvent).getCarAnalytics();
                            if (carAnalytics != null) {
                                customerRecommendationViewModelImpl.getCarsTracking().trackClick(carAnalytics);
                            }
                        } else {
                            if (!(customerRecommendationViewEvent instanceof CustomerRecommendationViewEvent.HandleAction)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            CustomerRecommendationViewEvent.HandleAction handleAction = (CustomerRecommendationViewEvent.HandleAction) customerRecommendationViewEvent;
                            customerRecommendationViewModelImpl.handleActions(handleAction.getAction(), handleAction.getArgs());
                            CarAnalytics analytics = handleAction.getAction().getAnalytics();
                            if (analytics != null) {
                                customerRecommendationViewModelImpl.getCarsTracking().trackClick(analytics);
                            }
                        }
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
            return ((C139011) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CustomerRecommendationViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.cars.recommendation.CustomerRecommendationViewModelImpl$showEffect$1", m123675f = "CustomerRecommendationViewModelImpl.kt", m123676l = {129}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.cars.recommendation.CustomerRecommendationViewModelImpl$showEffect$1 */
    public static final class C139021 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CustomerRecommendationViewEffect $effect;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C139021(CustomerRecommendationViewEffect customerRecommendationViewEffect, Continuation<? super C139021> continuation) {
            super(2, continuation);
            this.$effect = customerRecommendationViewEffect;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CustomerRecommendationViewModelImpl.this.new C139021(this.$effect, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC88748g interfaceC88748g = CustomerRecommendationViewModelImpl.this._effect;
                CustomerRecommendationViewEffect customerRecommendationViewEffect = this.$effect;
                this.label = 1;
                if (interfaceC88748g.mo136340t(customerRecommendationViewEffect, this) == objM68194g) {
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
            return ((C139021) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CustomerRecommendationViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.cars.recommendation.CustomerRecommendationViewModelImpl$submitFeedback$1", m123675f = "CustomerRecommendationViewModelImpl.kt", m123676l = {97}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.cars.recommendation.CustomerRecommendationViewModelImpl$submitFeedback$1 */
    public static final class C139031 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CarAnalytics $carAnalytics;
        final /* synthetic */ String $feedback;
        final /* synthetic */ String $referrer;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C139031(CarAnalytics c73013j, String str, String str2, String str3, Continuation<? super C139031> continuation) {
            super(2, continuation);
            this.$carAnalytics = c73013j;
            this.$url = str;
            this.$feedback = str2;
            this.$referrer = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CustomerRecommendationViewModelImpl.this.new C139031(this.$carAnalytics, this.$url, this.$feedback, this.$referrer, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                CustomerRecommendationViewModelImpl.this.trackAnalytics(this.$carAnalytics);
                InterfaceC5604i interfaceC5604iInvoke$default = NetworkInteractor.invoke$default(CustomerRecommendationViewModelImpl.this.carApiUseCase, new CarApiUseCase.Params(this.$url, CustomerRecommendationViewModelImpl.this.getCarFeedBackRequest(this.$feedback, this.$referrer)), 0L, 2, null);
                final CustomerRecommendationViewModelImpl customerRecommendationViewModelImpl = CustomerRecommendationViewModelImpl.this;
                InterfaceC5606j interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.cars.recommendation.CustomerRecommendationViewModelImpl.submitFeedback.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((InvokeStatus<Unit>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(InvokeStatus<Unit> invokeStatus, Continuation<? super Unit> continuation) {
                        FeedbackResponse failure;
                        InterfaceC5597e0 interfaceC5597e0 = customerRecommendationViewModelImpl._state;
                        SharedDetailViewState value = customerRecommendationViewModelImpl.getState().getValue();
                        FeedbackState feedbackState = customerRecommendationViewModelImpl.getState().getValue().getFeedbackState();
                        if (Intrinsics.m123810e(invokeStatus, InvokeStarted.INSTANCE)) {
                            failure = FeedbackResponse.Pending.INSTANCE;
                        } else if (invokeStatus instanceof InvokeSuccess) {
                            failure = FeedbackResponse.Success.INSTANCE;
                        } else {
                            if (!(invokeStatus instanceof InvokeError)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            String message = ((InvokeError) invokeStatus).getThrowable().getMessage();
                            if (message == null) {
                                message = "";
                            }
                            failure = new FeedbackResponse.Failure(message);
                        }
                        Object objEmit = interfaceC5597e0.emit(value.copy(FeedbackState.copy$default(feedbackState, null, null, null, failure, 7, null)), continuation);
                        return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
                    }
                };
                this.label = 1;
                if (interfaceC5604iInvoke$default.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C139031) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public CustomerRecommendationViewModelImpl(@NotNull UserState userStateManager, @NotNull DeviceUserAgentIdProvider deviceUserAgentIdProvider, @NotNull CarApiUseCase carApiUseCase, @NotNull CarsTracking carsTracking, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull CarsDetailSharedState carsDetailSharedState) {
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(deviceUserAgentIdProvider, "deviceUserAgentIdProvider");
        Intrinsics.checkNotNullParameter(carApiUseCase, "carApiUseCase");
        Intrinsics.checkNotNullParameter(carsTracking, "carsTracking");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(carsDetailSharedState, "carsDetailSharedState");
        this.userStateManager = userStateManager;
        this.deviceUserAgentIdProvider = deviceUserAgentIdProvider;
        this.carApiUseCase = carApiUseCase;
        this.carsTracking = carsTracking;
        this.pointOfSaleSource = pointOfSaleSource;
        InterfaceC5595d0<CustomerRecommendationViewEvent> interfaceC5595d0M25715b = C5609k0.m25715b(1, 32, null, 4, null);
        this._oneShotEvents = interfaceC5595d0M25715b;
        this.oneShotEvents = interfaceC5595d0M25715b;
        InterfaceC88748g<CustomerRecommendationViewEffect> interfaceC88748gM278926b = C88751j.m278926b(0, null, null, 7, null);
        this._effect = interfaceC88748gM278926b;
        this.effect = C5608k.m25674Y(interfaceC88748gM278926b);
        handleEvents();
        InterfaceC5597e0<SharedDetailViewState> viewState = carsDetailSharedState.getViewState();
        this._state = viewState;
        this.state = viewState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _get_action_$lambda$0(CustomerRecommendationViewModelImpl customerRecommendationViewModelImpl, CustomerRecommendationViewEvent act) {
        Intrinsics.checkNotNullParameter(act, "act");
        BaseComponentsKt.sendEvent(act, customerRecommendationViewModelImpl._oneShotEvents);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CarFeedBackRequest getCarFeedBackRequest(String feedback, String referrer) {
        Intrinsics.m123812g(referrer);
        String url = this.pointOfSaleSource.getPointOfSale().getUrl();
        Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
        String localeIdentifier = this.pointOfSaleSource.getPointOfSale().getLocaleIdentifier();
        Intrinsics.checkNotNullExpressionValue(localeIdentifier, "getLocaleIdentifier(...)");
        String tuidString = this.userStateManager.getTuidString();
        if (tuidString == null) {
            tuidString = "";
        }
        return new CarFeedBackRequest(feedback, referrer, url, localeIdentifier, 0, tuidString, this.deviceUserAgentIdProvider.getDuaid(), this.deviceUserAgentIdProvider.getGuid(), getCarsTracking().getPageName(), null, null, 1552, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleActions(Action action, Object args) {
        if (WhenMappings.$EnumSwitchMapping$0[action.getActionType().ordinal()] == 1) {
            showEffect(new CustomerRecommendationViewEffect.Navigate(action, args));
        }
    }

    private final void handleEvents() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C139011(null), 3, null);
    }

    private final void showEffect(CustomerRecommendationViewEffect effect) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C139021(effect, null), 3, null);
    }

    @Override // com.expedia.cars.recommendation.CustomerRecommendationViewModel
    @NotNull
    public Function1<CustomerRecommendationViewEvent, Unit> getAction() {
        return new Function1() { // from class: com.expedia.cars.recommendation.q
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CustomerRecommendationViewModelImpl._get_action_$lambda$0(this.f51210d, (CustomerRecommendationViewEvent) obj);
            }
        };
    }

    @Override // com.expedia.cars.recommendation.CustomerRecommendationViewModel
    @NotNull
    public CarsTracking getCarsTracking() {
        return this.carsTracking;
    }

    @Override // com.expedia.cars.recommendation.CustomerRecommendationViewModel
    @NotNull
    public InterfaceC5604i<CustomerRecommendationViewEffect> getEffect() {
        return this.effect;
    }

    @Override // com.expedia.cars.recommendation.CustomerRecommendationViewModel
    @NotNull
    public InterfaceC5625s0<SharedDetailViewState> getState() {
        return this.state;
    }

    @Override // com.expedia.cars.recommendation.CustomerRecommendationViewModel
    public void submitFeedback(@NotNull String url, @NotNull String feedback, String referrer, CarAnalytics carAnalytics) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(feedback, "feedback");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C139031(carAnalytics, url, feedback, referrer, null), 3, null);
    }

    @Override // com.expedia.cars.recommendation.CustomerRecommendationViewModel
    public void trackAnalytics(CarAnalytics carAnalytics) {
        if (carAnalytics != null) {
            getCarsTracking().trackClick(carAnalytics);
        }
    }
}
