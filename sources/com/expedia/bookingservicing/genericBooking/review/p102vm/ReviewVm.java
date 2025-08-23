package com.expedia.bookingservicing.genericBooking.review.p102vm;

import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5617o0;
import aw3.InterfaceC5625s0;
import bm1.C6736a;
import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookingservicing.common.action.BookingServicingAction;
import com.expedia.bookingservicing.common.action.BookingServicingActionFactory;
import com.expedia.bookingservicing.common.action.BookingServicingAnalytics;
import com.expedia.bookingservicing.common.tracking.BookingServicingTracking;
import com.expedia.bookingservicing.common.tracking.TrackingConstantsKt;
import com.expedia.bookingservicing.common.util.ExtensionsKt;
import com.expedia.bookingservicing.ntti.BookingServicingKeyComponents;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.performance.tracker.model.ScreenId;
import du3.C23268a;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.EnumC49088lq;
import org.jetbrains.annotations.NotNull;
import re.BookingServicingClientActionFragment;
import tj0.InterfaceC72640c0;
import tj0.ViewInit;
import tj0.ViewUsable;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import xl1.C83214c;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zl1.AbstractC87981a;
import zl1.AbstractC87982b;

/* compiled from: ReviewVm.kt */
@Metadata(m122959d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0012J\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0010¢\u0006\u0004\b\u001f\u0010\u0012J\r\u0010 \u001a\u00020\u0010¢\u0006\u0004\b \u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\"R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010#R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010$R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010%R\u001b\u0010+\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R&\u0010.\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001b0-0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020\u001b008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001d\u00103\u001a\b\u0012\u0004\u0012\u00020\u001b008\u0006¢\u0006\f\n\u0004\b3\u00102\u001a\u0004\b4\u00105R\u0017\u00107\u001a\u0002068\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0016\u0010;\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010=\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010<R$\u0010@\u001a\u00020>2\u0006\u0010?\u001a\u00020>8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C¨\u0006D"}, m122960d2 = {"Lcom/expedia/bookingservicing/genericBooking/review/vm/ReviewVm;", "Lbm1/a;", "Lxl1/c;", "getBookingServicingReviewUseCase", "Lcom/expedia/bookingservicing/common/action/BookingServicingActionFactory;", "actionFactory", "Ltz2/v;", "tracking", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Ltj0/c0;", "rumTrackerProvider", "Lcom/expedia/bookingservicing/ntti/BookingServicingKeyComponents;", "bookingServicingKeyComponents", "<init>", "(Lxl1/c;Lcom/expedia/bookingservicing/common/action/BookingServicingActionFactory;Ltz2/v;Lcom/expedia/bookings/tnl/TnLEvaluator;Ltj0/c0;Lcom/expedia/bookingservicing/ntti/BookingServicingKeyComponents;)V", "", "trackScreenStart", "()V", "trackPut", "Lre/g3;", "action", "Lcom/expedia/bookingservicing/common/action/BookingServicingAction;", "handleAction", "(Lre/g3;)Lcom/expedia/bookingservicing/common/action/BookingServicingAction;", "Lmd0/lq;", CarsTestingTags.CHECKBOX_COMPONENT, "Lzl1/b;", "state", "onExtComponentStateChange", "(Lmd0/lq;Lzl1/b;)V", "clearExtComponents", "onQueryRetry", "Lcom/expedia/bookingservicing/common/action/BookingServicingActionFactory;", "Ltz2/v;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Ltj0/c0;", "Lcom/expedia/bookingservicing/ntti/BookingServicingKeyComponents;", "", "allowServicingPerformanceTracking$delegate", "Lkotlin/Lazy;", "getAllowServicingPerformanceTracking", "()Z", "allowServicingPerformanceTracking", "Law3/e0;", "", "_extComponentsMap", "Law3/e0;", "Law3/s0;", "_extComponentState", "Law3/s0;", "extComponentState", "getExtComponentState", "()Law3/s0;", "Lcom/expedia/bookingservicing/common/tracking/BookingServicingTracking;", "trackingWithPageId", "Lcom/expedia/bookingservicing/common/tracking/BookingServicingTracking;", "getTrackingWithPageId", "()Lcom/expedia/bookingservicing/common/tracking/BookingServicingTracking;", "hasTrackedPut", "Z", "hasTrackedViewInit", "", "value", "retryCount", "I", "getRetryCount", "()I", "BookingServicing_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class ReviewVm extends C6736a {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5625s0<AbstractC87982b> _extComponentState;

    @NotNull
    private final InterfaceC5597e0<Map<EnumC49088lq, AbstractC87982b>> _extComponentsMap;

    @NotNull
    private final BookingServicingActionFactory actionFactory;

    /* renamed from: allowServicingPerformanceTracking$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy allowServicingPerformanceTracking;

    @NotNull
    private final BookingServicingKeyComponents bookingServicingKeyComponents;

    @NotNull
    private final InterfaceC5625s0<AbstractC87982b> extComponentState;
    private boolean hasTrackedPut;
    private boolean hasTrackedViewInit;
    private int retryCount;

    @NotNull
    private final InterfaceC72640c0 rumTrackerProvider;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final InterfaceC74590v tracking;

    @NotNull
    private final BookingServicingTracking trackingWithPageId;

    /* compiled from: ReviewVm.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookingservicing.genericBooking.review.vm.ReviewVm$1", m123675f = "ReviewVm.kt", m123676l = {98}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookingservicing.genericBooking.review.vm.ReviewVm$1 */
    public static final class C131071 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: ReviewVm.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lzl1/a;", "it", "", "<anonymous>", "(Lzl1/a;)Z"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.bookingservicing.genericBooking.review.vm.ReviewVm$1$1", m123675f = "ReviewVm.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.bookingservicing.genericBooking.review.vm.ReviewVm$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<AbstractC87981a, Continuation<? super Boolean>, Object> {
            int label;
            final /* synthetic */ ReviewVm this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ReviewVm reviewVm, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = reviewVm;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                return Boxing.m123669a(!this.this$0.hasTrackedPut);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(AbstractC87981a abstractC87981a, Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(abstractC87981a, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public C131071(Continuation<? super C131071> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReviewVm.this.new C131071(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM25687f0 = C5608k.m25687f0(ReviewVm.this.getUiState(), new AnonymousClass1(ReviewVm.this, null));
                final ReviewVm reviewVm = ReviewVm.this;
                InterfaceC5606j interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookingservicing.genericBooking.review.vm.ReviewVm.1.2
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((AbstractC87981a) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(AbstractC87981a abstractC87981a, Continuation<? super Unit> continuation) {
                        if ((abstractC87981a instanceof AbstractC87981a.ServicingError) || (abstractC87981a instanceof AbstractC87981a.a)) {
                            reviewVm.trackPut();
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (interfaceC5604iM25687f0.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C131071) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReviewVm(@NotNull C83214c getBookingServicingReviewUseCase, @NotNull BookingServicingActionFactory actionFactory, @NotNull InterfaceC74590v tracking, @NotNull TnLEvaluator tnLEvaluator, @NotNull InterfaceC72640c0 rumTrackerProvider, @NotNull BookingServicingKeyComponents bookingServicingKeyComponents) {
        super(getBookingServicingReviewUseCase);
        Intrinsics.checkNotNullParameter(getBookingServicingReviewUseCase, "getBookingServicingReviewUseCase");
        Intrinsics.checkNotNullParameter(actionFactory, "actionFactory");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(rumTrackerProvider, "rumTrackerProvider");
        Intrinsics.checkNotNullParameter(bookingServicingKeyComponents, "bookingServicingKeyComponents");
        this.actionFactory = actionFactory;
        this.tracking = tracking;
        this.tnLEvaluator = tnLEvaluator;
        this.rumTrackerProvider = rumTrackerProvider;
        this.bookingServicingKeyComponents = bookingServicingKeyComponents;
        this.allowServicingPerformanceTracking = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookingservicing.genericBooking.review.vm.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(ReviewVm.allowServicingPerformanceTracking_delegate$lambda$0(this.f49764d));
            }
        });
        final InterfaceC5597e0<Map<EnumC49088lq, AbstractC87982b>> interfaceC5597e0M25784a = C5629u0.m25784a(C41077t.m123590j());
        this._extComponentsMap = interfaceC5597e0M25784a;
        InterfaceC5625s0<AbstractC87982b> interfaceC5625s0M25683d0 = C5608k.m25683d0(new InterfaceC5604i<AbstractC87982b>() { // from class: com.expedia.bookingservicing.genericBooking.review.vm.ReviewVm$special$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookingservicing.genericBooking.review.vm.ReviewVm$special$$inlined$map$1$2 */
            public static final class C131062<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ ReviewVm this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookingservicing.genericBooking.review.vm.ReviewVm$special$$inlined$map$1$2", m123675f = "ReviewVm.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookingservicing.genericBooking.review.vm.ReviewVm$special$$inlined$map$1$2$1, reason: invalid class name */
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
                        return C131062.this.emit(null, this);
                    }
                }

                public C131062(InterfaceC5606j interfaceC5606j, ReviewVm reviewVm) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = reviewVm;
                }

                /* JADX WARN: Removed duplicated region for block: B:46:0x00c6  */
                /* JADX WARN: Removed duplicated region for block: B:49:0x00d0  */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                    /*
                        Method dump skipped, instructions count: 245
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookingservicing.genericBooking.review.p102vm.ReviewVm$special$$inlined$map$1.C131062.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super AbstractC87982b> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5597e0M25784a.collect(new C131062(interfaceC5606j, this), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }, C4089e1.m18680a(this), InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 0L, 0L, 3, null), AbstractC87982b.b.f364119b);
        this._extComponentState = interfaceC5625s0M25683d0;
        this.extComponentState = interfaceC5625s0M25683d0;
        this.trackingWithPageId = new BookingServicingTracking(tracking, new UISPrimeData.PageIdentity(10, "F", TrackingConstantsKt.BOOKING_SERVICING_REVIEW_SCREEN_PAGE_ID));
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C131071(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean allowServicingPerformanceTracking_delegate$lambda$0(ReviewVm reviewVm) {
        return TnLEvaluator.DefaultImpls.isVariant$default(reviewVm.tnLEvaluator, TnLMVTValue.BOOKING_SERVICING_PERFORMANCE_TRACKING, false, 2, null);
    }

    private final boolean getAllowServicingPerformanceTracking() {
        return ((Boolean) this.allowServicingPerformanceTracking.getValue()).booleanValue();
    }

    public final void clearExtComponents() {
        InterfaceC5597e0<Map<EnumC49088lq, AbstractC87982b>> interfaceC5597e0 = this._extComponentsMap;
        while (!interfaceC5597e0.compareAndSet(interfaceC5597e0.getValue(), C41077t.m123590j())) {
        }
    }

    @NotNull
    public final InterfaceC5625s0<AbstractC87982b> getExtComponentState() {
        return this.extComponentState;
    }

    public final int getRetryCount() {
        return this.retryCount;
    }

    @NotNull
    public final BookingServicingTracking getTrackingWithPageId() {
        return this.trackingWithPageId;
    }

    @NotNull
    public final BookingServicingAction handleAction(@NotNull BookingServicingClientActionFragment action) {
        Intrinsics.checkNotNullParameter(action, "action");
        BookingServicingAction bookingServicingActionCreateAction = this.actionFactory.createAction(action);
        List<BookingServicingAnalytics> analytics = bookingServicingActionCreateAction.getAnalytics();
        if (analytics != null) {
            for (BookingServicingAnalytics bookingServicingAnalytics : analytics) {
                InterfaceC74590v.a.m234672f(C74592x.m234673a(this.trackingWithPageId), bookingServicingAnalytics.getReferrerId(), bookingServicingAnalytics.getLinkName(), ExtensionsKt.toEventType(bookingServicingAnalytics.getEventType()), null, 8, null);
            }
        }
        return bookingServicingActionCreateAction;
    }

    public final void onExtComponentStateChange(@NotNull EnumC49088lq component, @NotNull AbstractC87982b state) {
        Map<EnumC49088lq, AbstractC87982b> value;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC5597e0<Map<EnumC49088lq, AbstractC87982b>> interfaceC5597e0 = this._extComponentsMap;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, C41077t.m123598r(value, TuplesKt.m122991a(component, state))));
    }

    public final void onQueryRetry() {
        clearExtComponents();
        int i14 = this.retryCount + 1;
        this.retryCount = i14;
        setCanRetryQuery(i14 < 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void trackPut() {
        if (this.hasTrackedPut || !getAllowServicingPerformanceTracking()) {
            return;
        }
        this.rumTrackerProvider.trackEvent(new ViewUsable(ScreenId.BOOKING_SERVICING_REVIEW.getId(), null, 2, 0 == true ? 1 : 0));
        this.hasTrackedPut = true;
    }

    public final void trackScreenStart() {
        if (this.hasTrackedViewInit || !getAllowServicingPerformanceTracking()) {
            return;
        }
        InterfaceC72640c0 interfaceC72640c0 = this.rumTrackerProvider;
        ScreenId screenId = ScreenId.BOOKING_SERVICING_REVIEW;
        interfaceC72640c0.trackEvent(new ViewInit(screenId.getId(), screenId.getId(), this.bookingServicingKeyComponents.getReviewComponentIds(), null, 8, null));
        this.hasTrackedViewInit = true;
    }
}
