package com.expedia.cars.priceDetails;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5609k0;
import aw3.C5629u0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.EvaluationDataExtensionsKt;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.cars.analytics.CarsTracking;
import com.expedia.cars.common.BaseComponentsKt;
import com.expedia.cars.detail.CarDetailViewEffect;
import com.expedia.cars.detail.CarsRepository;
import com.expedia.cars.detail.DetailViewState;
import com.expedia.cars.priceDetails.PriceDetailsViewEvents;
import com.expedia.cars.priceDetails.PriceDetailsViewModelImpl;
import com.expedia.cars.utils.NetworkExceptions;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;
import p348jg.AndroidPropertyCheckoutPrepareCheckoutMutation;
import tl.CarAnalytics;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zv3.C88751j;
import zv3.InterfaceC88748g;

/* compiled from: PriceDetailsViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B#\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001b\u0010\u0011J\u000f\u0010\u001c\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001c\u0010\u0011J\u000f\u0010\u001d\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010 R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020%0(8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000b0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u00101\u001a\u0004\b2\u00103R\u001a\u00106\u001a\b\u0012\u0004\u0012\u000205048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R \u00109\u001a\b\u0012\u0004\u0012\u000205088\u0016X\u0096\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R \u0010@\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\r0=8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?¨\u0006A"}, m122960d2 = {"Lcom/expedia/cars/priceDetails/PriceDetailsViewModelImpl;", "Lcom/expedia/cars/priceDetails/PriceDetailsViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/cars/detail/CarsRepository;", "carsRepository", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnlEvaluator", "Lcom/expedia/cars/analytics/CarsTracking;", "carsTracking", "<init>", "(Lcom/expedia/cars/detail/CarsRepository;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/cars/analytics/CarsTracking;)V", "Lcom/expedia/cars/detail/CarDetailViewEffect;", "effect", "", "showEffect", "(Lcom/expedia/cars/detail/CarDetailViewEffect;)V", "handleEvents", "()V", "Lcom/expedia/cars/priceDetails/PriceDetailsViewEvents$FirePrepareCheckoutMutation;", "event", "firePrepareCheckout", "(Lcom/expedia/cars/priceDetails/PriceDetailsViewEvents$FirePrepareCheckoutMutation;)V", "", "throwable", "", "isNetworkException", "(Ljava/lang/Throwable;)Z", "hideNoInternetDialogue", "hideErrorDialogue", "shouldUsePrepareCheckoutMutation", "()Z", "Lcom/expedia/cars/detail/CarsRepository;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/cars/analytics/CarsTracking;", "getCarsTracking", "()Lcom/expedia/cars/analytics/CarsTracking;", "Law3/d0;", "Lcom/expedia/cars/priceDetails/PriceDetailsViewEvents;", "_oneShotEvents", "Law3/d0;", "Law3/i0;", "oneShotEvents", "Law3/i0;", "getOneShotEvents", "()Law3/i0;", "Lzv3/g;", "_effect", "Lzv3/g;", "Law3/i;", "Law3/i;", "getEffect", "()Law3/i;", "Law3/e0;", "Lcom/expedia/cars/detail/DetailViewState;", "_viewState", "Law3/e0;", "Law3/s0;", "viewState", "Law3/s0;", "getViewState", "()Law3/s0;", "Lkotlin/Function1;", "getAction", "()Lkotlin/jvm/functions/Function1;", "action", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PriceDetailsViewModelImpl extends AbstractC4086d1 implements PriceDetailsViewModel {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC88748g<CarDetailViewEffect> _effect;

    @NotNull
    private final InterfaceC5595d0<PriceDetailsViewEvents> _oneShotEvents;

    @NotNull
    private final InterfaceC5597e0<DetailViewState> _viewState;

    @NotNull
    private final CarsRepository carsRepository;

    @NotNull
    private final CarsTracking carsTracking;

    @NotNull
    private final InterfaceC5604i<CarDetailViewEffect> effect;

    @NotNull
    private final InterfaceC5605i0<PriceDetailsViewEvents> oneShotEvents;

    @NotNull
    private final TnLEvaluator tnlEvaluator;

    @NotNull
    private final InterfaceC5625s0<DetailViewState> viewState;

    /* compiled from: PriceDetailsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.cars.priceDetails.PriceDetailsViewModelImpl$firePrepareCheckout$2", m123675f = "PriceDetailsViewModelImpl.kt", m123676l = {114}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.cars.priceDetails.PriceDetailsViewModelImpl$firePrepareCheckout$2 */
    public static final class C138612 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ PriceDetailsViewEvents.FirePrepareCheckoutMutation $event;
        int label;

        /* compiled from: PriceDetailsViewModelImpl.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Law3/j;", "Lma/e;", "Ljg/a$b;", "", "exception", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.cars.priceDetails.PriceDetailsViewModelImpl$firePrepareCheckout$2$1", m123675f = "PriceDetailsViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.cars.priceDetails.PriceDetailsViewModelImpl$firePrepareCheckout$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<InterfaceC5606j<? super C46469e<AndroidPropertyCheckoutPrepareCheckoutMutation.Data>>, Throwable, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PriceDetailsViewModelImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(PriceDetailsViewModelImpl priceDetailsViewModelImpl, Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
                this.this$0 = priceDetailsViewModelImpl;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final DetailViewState invokeSuspend$lambda$0(DetailViewState detailViewState) {
                return DetailViewState.copy$default(detailViewState, false, null, null, null, false, null, null, false, null, false, null, null, null, false, false, false, true, false, null, 450559, null);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(InterfaceC5606j<? super C46469e<AndroidPropertyCheckoutPrepareCheckoutMutation.Data>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = th4;
                return anonymousClass1.invokeSuspend(Unit.f159932a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                if (this.this$0.isNetworkException((Throwable) this.L$0) && !((DetailViewState) this.this$0._viewState.getValue()).getShowNoInternetDialogue()) {
                    BaseComponentsKt.setState(this.this$0._viewState, new Function1() { // from class: com.expedia.cars.priceDetails.d0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return PriceDetailsViewModelImpl.C138612.AnonymousClass1.invokeSuspend$lambda$0((DetailViewState) obj2);
                        }
                    });
                }
                return Unit.f159932a;
            }
        }

        /* compiled from: PriceDetailsViewModelImpl.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: com.expedia.cars.priceDetails.PriceDetailsViewModelImpl$firePrepareCheckout$2$2, reason: invalid class name */
        public static final class AnonymousClass2<T> implements InterfaceC5606j {
            final /* synthetic */ PriceDetailsViewModelImpl this$0;

            public AnonymousClass2(PriceDetailsViewModelImpl priceDetailsViewModelImpl) {
                this.this$0 = priceDetailsViewModelImpl;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final DetailViewState emit$lambda$0(DetailViewState setState) {
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                return DetailViewState.copy$default(setState, false, null, null, null, false, null, null, false, null, false, null, null, null, false, false, false, false, true, null, 385023, null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final DetailViewState emit$lambda$1(DetailViewState setState) {
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                return DetailViewState.copy$default(setState, false, null, null, null, false, null, null, false, null, false, null, null, null, false, false, false, false, false, null, 516095, null);
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((C46469e<AndroidPropertyCheckoutPrepareCheckoutMutation.Data>) obj, (Continuation<? super Unit>) continuation);
            }

            public final Object emit(C46469e<AndroidPropertyCheckoutPrepareCheckoutMutation.Data> c46469e, Continuation<? super Unit> continuation) {
                AndroidPropertyCheckoutPrepareCheckoutMutation.PrepareCheckout cVarM109289a;
                String strM109293d;
                this.this$0.hideNoInternetDialogue();
                if (c46469e.m146408a()) {
                    BaseComponentsKt.setState(this.this$0._viewState, new Function1() { // from class: com.expedia.cars.priceDetails.e0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PriceDetailsViewModelImpl.C138612.AnonymousClass2.emit$lambda$0((DetailViewState) obj);
                        }
                    });
                } else {
                    BaseComponentsKt.setState(this.this$0._viewState, new Function1() { // from class: com.expedia.cars.priceDetails.f0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PriceDetailsViewModelImpl.C138612.AnonymousClass2.emit$lambda$1((DetailViewState) obj);
                        }
                    });
                    AndroidPropertyCheckoutPrepareCheckoutMutation.Data bVar = (AndroidPropertyCheckoutPrepareCheckoutMutation.Data) c46469e.data;
                    if (bVar != null && (cVarM109289a = bVar.getPrepareCheckout()) != null && (strM109293d = cVarM109289a.getCheckoutUrl()) != null) {
                        this.this$0.showEffect(new CarDetailViewEffect.OpenWeb(strM109293d, false, false, 6, null));
                    }
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C138612(PriceDetailsViewEvents.FirePrepareCheckoutMutation firePrepareCheckoutMutation, Continuation<? super C138612> continuation) {
            super(2, continuation);
            this.$event = firePrepareCheckoutMutation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PriceDetailsViewModelImpl.this.new C138612(this.$event, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM25688g = C5608k.m25688g(PriceDetailsViewModelImpl.this.carsRepository.fetchCheckoutUrl(this.$event.getCarDetailsOfferToken(), this.$event.getCarDetailsPriceSummary(), this.$event.getCarReserveAction()), new AnonymousClass1(PriceDetailsViewModelImpl.this, null));
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(PriceDetailsViewModelImpl.this);
                this.label = 1;
                if (interfaceC5604iM25688g.collect(anonymousClass2, this) == objM68194g) {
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
            return ((C138612) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PriceDetailsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.cars.priceDetails.PriceDetailsViewModelImpl$handleEvents$1", m123675f = "PriceDetailsViewModelImpl.kt", m123676l = {66}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.cars.priceDetails.PriceDetailsViewModelImpl$handleEvents$1 */
    public static final class C138621 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C138621(Continuation<? super C138621> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PriceDetailsViewModelImpl.this.new C138621(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<PriceDetailsViewEvents> oneShotEvents = PriceDetailsViewModelImpl.this.getOneShotEvents();
                final PriceDetailsViewModelImpl priceDetailsViewModelImpl = PriceDetailsViewModelImpl.this;
                InterfaceC5606j<? super PriceDetailsViewEvents> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.cars.priceDetails.PriceDetailsViewModelImpl.handleEvents.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((PriceDetailsViewEvents) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(PriceDetailsViewEvents priceDetailsViewEvents, Continuation<? super Unit> continuation) {
                        if (priceDetailsViewEvents instanceof PriceDetailsViewEvents.SendAnalytics) {
                            CarAnalytics carAnalytics = ((PriceDetailsViewEvents.SendAnalytics) priceDetailsViewEvents).getCarAnalytics();
                            if (carAnalytics != null) {
                                priceDetailsViewModelImpl.getCarsTracking().trackClick(carAnalytics);
                            }
                        } else if (priceDetailsViewEvents instanceof PriceDetailsViewEvents.FirePrepareCheckoutMutation) {
                            priceDetailsViewModelImpl.firePrepareCheckout((PriceDetailsViewEvents.FirePrepareCheckoutMutation) priceDetailsViewEvents);
                        } else if (priceDetailsViewEvents instanceof PriceDetailsViewEvents.HideNoInternetDialogue) {
                            priceDetailsViewModelImpl.hideNoInternetDialogue();
                        } else {
                            if (!(priceDetailsViewEvents instanceof PriceDetailsViewEvents.HideErrorDialogue)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            priceDetailsViewModelImpl.hideErrorDialogue();
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (oneShotEvents.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C138621) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PriceDetailsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.cars.priceDetails.PriceDetailsViewModelImpl$showEffect$1", m123675f = "PriceDetailsViewModelImpl.kt", m123676l = {42}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.cars.priceDetails.PriceDetailsViewModelImpl$showEffect$1 */
    public static final class C138631 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CarDetailViewEffect $effect;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C138631(CarDetailViewEffect carDetailViewEffect, Continuation<? super C138631> continuation) {
            super(2, continuation);
            this.$effect = carDetailViewEffect;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PriceDetailsViewModelImpl.this.new C138631(this.$effect, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC88748g interfaceC88748g = PriceDetailsViewModelImpl.this._effect;
                CarDetailViewEffect carDetailViewEffect = this.$effect;
                this.label = 1;
                if (interfaceC88748g.mo136340t(carDetailViewEffect, this) == objM68194g) {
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
            return ((C138631) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public PriceDetailsViewModelImpl(@NotNull CarsRepository carsRepository, @NotNull TnLEvaluator tnlEvaluator, @NotNull CarsTracking carsTracking) {
        Intrinsics.checkNotNullParameter(carsRepository, "carsRepository");
        Intrinsics.checkNotNullParameter(tnlEvaluator, "tnlEvaluator");
        Intrinsics.checkNotNullParameter(carsTracking, "carsTracking");
        this.carsRepository = carsRepository;
        this.tnlEvaluator = tnlEvaluator;
        this.carsTracking = carsTracking;
        InterfaceC5595d0<PriceDetailsViewEvents> interfaceC5595d0M25715b = C5609k0.m25715b(1, 0, null, 6, null);
        this._oneShotEvents = interfaceC5595d0M25715b;
        this.oneShotEvents = interfaceC5595d0M25715b;
        InterfaceC88748g<CarDetailViewEffect> interfaceC88748gM278926b = C88751j.m278926b(0, null, null, 7, null);
        this._effect = interfaceC88748gM278926b;
        this.effect = C5608k.m25674Y(interfaceC88748gM278926b);
        InterfaceC5597e0<DetailViewState> interfaceC5597e0M25784a = C5629u0.m25784a(new DetailViewState(false, null, null, null, false, null, null, false, null, false, null, null, null, false, false, false, false, false, null, 524287, null));
        this._viewState = interfaceC5597e0M25784a;
        this.viewState = interfaceC5597e0M25784a;
        handleEvents();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _get_action_$lambda$0(PriceDetailsViewModelImpl priceDetailsViewModelImpl, PriceDetailsViewEvents act) {
        Intrinsics.checkNotNullParameter(act, "act");
        BaseComponentsKt.sendEvent(act, priceDetailsViewModelImpl._oneShotEvents);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void firePrepareCheckout(PriceDetailsViewEvents.FirePrepareCheckoutMutation event) {
        BaseComponentsKt.setState(this._viewState, new Function1() { // from class: com.expedia.cars.priceDetails.c0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PriceDetailsViewModelImpl.firePrepareCheckout$lambda$1((DetailViewState) obj);
            }
        });
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C138612(event, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DetailViewState firePrepareCheckout$lambda$1(DetailViewState setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return DetailViewState.copy$default(setState, false, null, null, null, false, null, null, false, null, false, null, null, null, true, false, false, false, false, null, 516095, null);
    }

    private final void handleEvents() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C138621(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideErrorDialogue() {
        BaseComponentsKt.setState(this._viewState, new Function1() { // from class: com.expedia.cars.priceDetails.a0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PriceDetailsViewModelImpl.hideErrorDialogue$lambda$3((DetailViewState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DetailViewState hideErrorDialogue$lambda$3(DetailViewState setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return DetailViewState.copy$default(setState, false, null, null, null, false, null, null, false, null, false, null, null, null, false, false, false, false, false, null, 393215, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideNoInternetDialogue() {
        BaseComponentsKt.setState(this._viewState, new Function1() { // from class: com.expedia.cars.priceDetails.z
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PriceDetailsViewModelImpl.hideNoInternetDialogue$lambda$2((DetailViewState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DetailViewState hideNoInternetDialogue$lambda$2(DetailViewState setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return DetailViewState.copy$default(setState, false, null, null, null, false, null, null, false, null, false, null, null, null, false, false, false, false, false, null, 458751, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isNetworkException(Throwable throwable) {
        String simpleName = throwable != null ? throwable.getClass().getSimpleName() : null;
        if (simpleName == null) {
            return false;
        }
        int iHashCode = simpleName.hashCode();
        return iHashCode != -1994827907 ? iHashCode != -1193537328 ? iHashCode == -337703944 && simpleName.equals(NetworkExceptions.APOLLO_NO_NETWORK_HTTP_EXCEPTION) : simpleName.equals(NetworkExceptions.APOLLO_NO_NETWORK_EXCEPTION) : simpleName.equals(NetworkExceptions.UNKNOWN_HOST_EXCEPTION);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showEffect(CarDetailViewEffect effect) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C138631(effect, null), 3, null);
    }

    @Override // com.expedia.cars.priceDetails.PriceDetailsViewModel
    @NotNull
    public Function1<PriceDetailsViewEvents, Unit> getAction() {
        return new Function1() { // from class: com.expedia.cars.priceDetails.b0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PriceDetailsViewModelImpl._get_action_$lambda$0(this.f51126d, (PriceDetailsViewEvents) obj);
            }
        };
    }

    @NotNull
    public final CarsTracking getCarsTracking() {
        return this.carsTracking;
    }

    @Override // com.expedia.cars.priceDetails.PriceDetailsViewModel
    @NotNull
    public InterfaceC5604i<CarDetailViewEffect> getEffect() {
        return this.effect;
    }

    @NotNull
    public final InterfaceC5605i0<PriceDetailsViewEvents> getOneShotEvents() {
        return this.oneShotEvents;
    }

    @Override // com.expedia.cars.priceDetails.PriceDetailsViewModel
    @NotNull
    public InterfaceC5625s0<DetailViewState> getViewState() {
        return this.viewState;
    }

    @Override // com.expedia.cars.priceDetails.PriceDetailsViewModel
    public boolean shouldUsePrepareCheckoutMutation() {
        return EvaluationDataExtensionsKt.isVariant(this.tnlEvaluator.evaluateAndLog(TnLMVTValue.CAR_PREPARE_CHECKOUT_MUTATION_FEATURE_GATE.getExperimentId())) && EvaluationDataExtensionsKt.isVariant(this.tnlEvaluator.evaluateAndLog(TnLMVTValue.CAR_DNH_FOR_PREPARE_CHECKOUT_MUTATION.getExperimentId()));
    }
}
