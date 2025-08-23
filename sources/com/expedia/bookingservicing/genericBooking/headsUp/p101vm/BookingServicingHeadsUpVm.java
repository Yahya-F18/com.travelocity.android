package com.expedia.bookingservicing.genericBooking.headsUp.p101vm;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookingservicing.cancelBooking.flight.data.BookingServicingTripData;
import com.expedia.bookingservicing.cancelBooking.flight.utils.UrlUtilsKt;
import com.expedia.bookingservicing.common.action.BookingServicingAction;
import com.expedia.bookingservicing.common.action.BookingServicingActionFactory;
import com.expedia.bookingservicing.common.action.BookingServicingAnalytics;
import com.expedia.bookingservicing.common.util.ExtensionsKt;
import com.expedia.bookingservicing.genericBooking.headsUp.BookingServicingStrategyData;
import com.expedia.bookingservicing.genericBooking.headsUp.GenericExtensionsKt;
import com.expedia.bookingservicing.genericBooking.headsUp.tracking.BookingServicingHeadsUpTracking;
import com.expedia.bookingservicing.genericBooking.headsUp.tracking.BookingServicingHeadsUpTrackingKt;
import com.expedia.bookingservicing.ntti.BookingServicingKeyComponents;
import com.expedia.performance.tracker.model.ScreenId;
import du3.C23268a;
import java.util.List;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.BookingServicingFlightHeadsUpCriteriaInput;
import md0.BookingServicingHeadsUpCriteriaInput;
import md0.BookingServicingLodgingHeadsUpCriteriaInput;
import md0.BookingServicingStrategyInput;
import md0.EnumC47236cr;
import md0.EnumC50544sr;
import org.jetbrains.annotations.NotNull;
import re.BookingServicingClientActionFragment;
import tj0.InterfaceC72640c0;
import tj0.ViewInit;
import tj0.ViewUsable;
import tz2.InterfaceC74590v;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: BookingServicingHeadsUpVm.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b$\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0015J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ#\u0010#\u001a\u00020\u00132\b\u0010 \u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b#\u0010$J#\u0010%\u001a\u00020\u00132\b\u0010 \u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020'2\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010+R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010,\u001a\u0004\b-\u0010.R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010/R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00100R/\u00108\u001a\u0004\u0018\u00010!2\b\u00101\u001a\u0004\u0018\u00010!8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R/\u0010>\u001a\u0004\u0018\u00010\u000e2\b\u00101\u001a\u0004\u0018\u00010\u000e8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b9\u00103\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R/\u0010C\u001a\u0004\u0018\u00010'2\b\u00101\u001a\u0004\u0018\u00010'8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b?\u00103\u001a\u0004\b(\u0010@\"\u0004\bA\u0010BR\u001b\u0010G\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010\u0019R\u0016\u0010H\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010J\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010I¨\u0006K"}, m122960d2 = {"Lcom/expedia/bookingservicing/genericBooking/headsUp/vm/BookingServicingHeadsUpVm;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookingservicing/common/action/BookingServicingActionFactory;", "actionFactory", "Ltz2/v;", "bexTracking", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Ltj0/c0;", "rumTrackerProvider", "Lcom/expedia/bookingservicing/ntti/BookingServicingKeyComponents;", "bookingServicingKeyComponents", "<init>", "(Lcom/expedia/bookingservicing/common/action/BookingServicingActionFactory;Ltz2/v;Lcom/expedia/bookings/tnl/TnLEvaluator;Ltj0/c0;Lcom/expedia/bookingservicing/ntti/BookingServicingKeyComponents;)V", "Lmd0/nt;", "strategyInput", "Lcom/expedia/performance/tracker/model/ScreenId;", "setScreenId", "(Lmd0/nt;)Lcom/expedia/performance/tracker/model/ScreenId;", "", "trackScreenStart", "()V", "trackUsable", "", "isAppShellTnlEnabled", "()Z", "Lre/g3;", "action", "Lcom/expedia/bookingservicing/common/action/BookingServicingAction;", "handleAction", "(Lre/g3;)Lcom/expedia/bookingservicing/common/action/BookingServicingAction;", "", "url", "Lmd0/jr;", "queryInput", "createCriteriaInput", "(Ljava/lang/String;Lmd0/jr;)V", "createStrategy", "(Ljava/lang/String;Lmd0/nt;)V", "Lcom/expedia/bookingservicing/genericBooking/headsUp/tracking/BookingServicingHeadsUpTracking;", "getTracking", "(Ljava/lang/String;)Lcom/expedia/bookingservicing/genericBooking/headsUp/tracking/BookingServicingHeadsUpTracking;", "Lcom/expedia/bookingservicing/common/action/BookingServicingActionFactory;", "Ltz2/v;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "Ltj0/c0;", "Lcom/expedia/bookingservicing/ntti/BookingServicingKeyComponents;", "<set-?>", "criteriaInput$delegate", "Ln0/i1;", "getCriteriaInput", "()Lmd0/jr;", "setCriteriaInput", "(Lmd0/jr;)V", "criteriaInput", "strategy$delegate", "getStrategy", "()Lmd0/nt;", "setStrategy", "(Lmd0/nt;)V", "strategy", "tracking$delegate", "()Lcom/expedia/bookingservicing/genericBooking/headsUp/tracking/BookingServicingHeadsUpTracking;", "setTracking", "(Lcom/expedia/bookingservicing/genericBooking/headsUp/tracking/BookingServicingHeadsUpTracking;)V", "tracking", "allowServicingPerformanceTracking$delegate", "Lkotlin/Lazy;", "getAllowServicingPerformanceTracking", "allowServicingPerformanceTracking", "hasTrackedPut", "Z", "hasTrackedViewInit", "BookingServicing_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class BookingServicingHeadsUpVm extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final BookingServicingActionFactory actionFactory;

    /* renamed from: allowServicingPerformanceTracking$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy allowServicingPerformanceTracking;

    @NotNull
    private final InterfaceC74590v bexTracking;

    @NotNull
    private final BookingServicingKeyComponents bookingServicingKeyComponents;

    /* renamed from: criteriaInput$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53449i1 criteriaInput;
    private boolean hasTrackedPut;
    private boolean hasTrackedViewInit;

    @NotNull
    private final InterfaceC72640c0 rumTrackerProvider;

    /* renamed from: strategy$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53449i1 strategy;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    /* renamed from: tracking$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53449i1 tracking;

    /* compiled from: BookingServicingHeadsUpVm.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookingservicing.genericBooking.headsUp.vm.BookingServicingHeadsUpVm$createCriteriaInput$1", m123675f = "BookingServicingHeadsUpVm.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookingservicing.genericBooking.headsUp.vm.BookingServicingHeadsUpVm$createCriteriaInput$1 */
    public static final class C130801 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ BookingServicingHeadsUpCriteriaInput $queryInput;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C130801(BookingServicingHeadsUpCriteriaInput c48682jr, String str, Continuation<? super C130801> continuation) {
            super(2, continuation);
            this.$queryInput = c48682jr;
            this.$url = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BookingServicingHeadsUpVm.this.new C130801(this.$queryInput, this.$url, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String orderLineGuid;
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            BookingServicingHeadsUpVm bookingServicingHeadsUpVm = BookingServicingHeadsUpVm.this;
            BookingServicingHeadsUpCriteriaInput c48682jr = this.$queryInput;
            if (c48682jr == null) {
                String str = this.$url;
                c48682jr = null;
                if (str != null) {
                    BookingServicingTripData paramsFromHeadsUpUrl = UrlUtilsKt.getParamsFromHeadsUpUrl(str);
                    AbstractC46506w0.Companion bVar = AbstractC46506w0.INSTANCE;
                    String airRecordLocator = paramsFromHeadsUpUrl.getAirRecordLocator();
                    if (airRecordLocator == null) {
                        airRecordLocator = "";
                    }
                    AbstractC46506w0 abstractC46506w0M146519c = bVar.m146519c(airRecordLocator);
                    String obid = paramsFromHeadsUpUrl.getObid();
                    if (obid == null) {
                        obid = "";
                    }
                    AbstractC46506w0 abstractC46506w0M146519c2 = bVar.m146519c(obid);
                    String tripId = paramsFromHeadsUpUrl.getTripId();
                    if (tripId == null) {
                        tripId = "";
                    }
                    AbstractC46506w0 abstractC46506w0M146519c3 = bVar.m146519c(tripId);
                    String tripViewId = paramsFromHeadsUpUrl.getTripViewId();
                    if (tripViewId == null) {
                        tripViewId = "";
                    }
                    AbstractC46506w0 abstractC46506w0M146519c4 = bVar.m146519c(tripViewId);
                    String tripItemId = paramsFromHeadsUpUrl.getTripItemId();
                    if (tripItemId == null) {
                        tripItemId = "";
                    }
                    AbstractC46506w0 abstractC46506w0M146519c5 = bVar.m146519c(new BookingServicingFlightHeadsUpCriteriaInput(abstractC46506w0M146519c, abstractC46506w0M146519c2, abstractC46506w0M146519c3, bVar.m146519c(tripItemId), abstractC46506w0M146519c4));
                    String tripId2 = paramsFromHeadsUpUrl.getTripId();
                    String str2 = tripId2 == null ? "" : tripId2;
                    String orderNumber = paramsFromHeadsUpUrl.getOrderNumber();
                    String str3 = orderNumber == null ? "" : orderNumber;
                    String orderLineGuid2 = paramsFromHeadsUpUrl.getOrderLineGuid();
                    AbstractC46506w0 abstractC46506w0M146519c6 = bVar.m146519c(new BookingServicingLodgingHeadsUpCriteriaInput(orderLineGuid2 == null ? "" : orderLineGuid2, str3, str2, null, null, 24, null));
                    String orderNumber2 = paramsFromHeadsUpUrl.getOrderNumber();
                    if (orderNumber2 == null || orderNumber2.length() == 0 || (orderLineGuid = paramsFromHeadsUpUrl.getOrderLineGuid()) == null || orderLineGuid.length() == 0) {
                        abstractC46506w0M146519c6 = bVar.m146519c(null);
                    }
                    c48682jr = new BookingServicingHeadsUpCriteriaInput(abstractC46506w0M146519c5, abstractC46506w0M146519c6);
                }
            }
            bookingServicingHeadsUpVm.setCriteriaInput(c48682jr);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C130801) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BookingServicingHeadsUpVm.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookingservicing.genericBooking.headsUp.vm.BookingServicingHeadsUpVm$createStrategy$1", m123675f = "BookingServicingHeadsUpVm.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookingservicing.genericBooking.headsUp.vm.BookingServicingHeadsUpVm$createStrategy$1 */
    public static final class C130811 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ BookingServicingStrategyInput $strategyInput;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C130811(BookingServicingStrategyInput c49519nt, String str, Continuation<? super C130811> continuation) {
            super(2, continuation);
            this.$strategyInput = c49519nt;
            this.$url = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BookingServicingHeadsUpVm.this.new C130811(this.$strategyInput, this.$url, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            BookingServicingHeadsUpVm bookingServicingHeadsUpVm = BookingServicingHeadsUpVm.this;
            BookingServicingStrategyInput c49519nt = this.$strategyInput;
            if (c49519nt == null) {
                String str = this.$url;
                c49519nt = null;
                if (str != null) {
                    BookingServicingTripData paramsFromHeadsUpUrl = UrlUtilsKt.getParamsFromHeadsUpUrl(str);
                    BookingServicingStrategyData strategyInput = paramsFromHeadsUpUrl.getStrategyInput();
                    String flow = strategyInput != null ? strategyInput.getFlow() : null;
                    if (flow == null) {
                        flow = "";
                    }
                    EnumC47236cr bookingServicingFlow = GenericExtensionsKt.toBookingServicingFlow(flow);
                    AbstractC46506w0.Companion bVar = AbstractC46506w0.INSTANCE;
                    BookingServicingStrategyData strategyInput2 = paramsFromHeadsUpUrl.getStrategyInput();
                    String intent = strategyInput2 != null ? strategyInput2.getIntent() : null;
                    c49519nt = new BookingServicingStrategyInput(bookingServicingFlow, bVar.m146519c(GenericExtensionsKt.toBookingServicingIntent(intent != null ? intent : "")), null, 4, null);
                }
            }
            bookingServicingHeadsUpVm.setStrategy(c49519nt);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C130811) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public BookingServicingHeadsUpVm(@NotNull BookingServicingActionFactory actionFactory, @NotNull InterfaceC74590v bexTracking, @NotNull TnLEvaluator tnLEvaluator, @NotNull InterfaceC72640c0 rumTrackerProvider, @NotNull BookingServicingKeyComponents bookingServicingKeyComponents) {
        Intrinsics.checkNotNullParameter(actionFactory, "actionFactory");
        Intrinsics.checkNotNullParameter(bexTracking, "bexTracking");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(rumTrackerProvider, "rumTrackerProvider");
        Intrinsics.checkNotNullParameter(bookingServicingKeyComponents, "bookingServicingKeyComponents");
        this.actionFactory = actionFactory;
        this.bexTracking = bexTracking;
        this.tnLEvaluator = tnLEvaluator;
        this.rumTrackerProvider = rumTrackerProvider;
        this.bookingServicingKeyComponents = bookingServicingKeyComponents;
        this.criteriaInput = C53513x2.m167685f(null, null, 2, null);
        this.strategy = C53513x2.m167685f(null, null, 2, null);
        this.tracking = C53513x2.m167685f(null, null, 2, null);
        this.allowServicingPerformanceTracking = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookingservicing.genericBooking.headsUp.vm.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(BookingServicingHeadsUpVm.allowServicingPerformanceTracking_delegate$lambda$0(this.f49728d));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean allowServicingPerformanceTracking_delegate$lambda$0(BookingServicingHeadsUpVm bookingServicingHeadsUpVm) {
        return TnLEvaluator.DefaultImpls.isVariant$default(bookingServicingHeadsUpVm.tnLEvaluator, TnLMVTValue.BOOKING_SERVICING_PERFORMANCE_TRACKING, false, 2, null);
    }

    public static /* synthetic */ void createCriteriaInput$default(BookingServicingHeadsUpVm bookingServicingHeadsUpVm, String str, BookingServicingHeadsUpCriteriaInput c48682jr, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            c48682jr = null;
        }
        bookingServicingHeadsUpVm.createCriteriaInput(str, c48682jr);
    }

    public static /* synthetic */ void createStrategy$default(BookingServicingHeadsUpVm bookingServicingHeadsUpVm, String str, BookingServicingStrategyInput c49519nt, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            c49519nt = null;
        }
        bookingServicingHeadsUpVm.createStrategy(str, c49519nt);
    }

    private final boolean getAllowServicingPerformanceTracking() {
        return ((Boolean) this.allowServicingPerformanceTracking.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCriteriaInput(BookingServicingHeadsUpCriteriaInput c48682jr) {
        this.criteriaInput.setValue(c48682jr);
    }

    private final ScreenId setScreenId(BookingServicingStrategyInput strategyInput) {
        AbstractC46506w0<EnumC50544sr> abstractC46506w0M154661b;
        Pair pairM122991a = TuplesKt.m122991a(strategyInput != null ? strategyInput.getFlow() : null, (strategyInput == null || (abstractC46506w0M154661b = strategyInput.m154661b()) == null) ? null : abstractC46506w0M154661b.m146515a());
        EnumC47236cr enumC47236cr = EnumC47236cr.f189343h;
        if (Intrinsics.m123810e(pairM122991a, TuplesKt.m122991a(enumC47236cr, EnumC50544sr.f200995i))) {
            return ScreenId.BOOKING_SERVICING_VOL_CHANGE_HUD;
        }
        EnumC50544sr enumC50544sr = EnumC50544sr.f200994h;
        if (Intrinsics.m123810e(pairM122991a, TuplesKt.m122991a(enumC47236cr, enumC50544sr))) {
            return ScreenId.BOOKING_SERVICING_VOL_CANCEL_HUD;
        }
        EnumC47236cr enumC47236cr2 = EnumC47236cr.f189342g;
        if (Intrinsics.m123810e(pairM122991a, TuplesKt.m122991a(enumC47236cr2, enumC50544sr))) {
            return ScreenId.BOOKING_SERVICING_ASC_CANCEL_HUD;
        }
        if (Intrinsics.m123810e(pairM122991a, TuplesKt.m122991a(enumC47236cr2, EnumC50544sr.f200993g))) {
            return ScreenId.BOOKING_SERVICING_ASC_ACCEPT_HUD;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setStrategy(BookingServicingStrategyInput c49519nt) {
        this.strategy.setValue(c49519nt);
    }

    private final void setTracking(BookingServicingHeadsUpTracking bookingServicingHeadsUpTracking) {
        this.tracking.setValue(bookingServicingHeadsUpTracking);
    }

    public final void createCriteriaInput(String url, BookingServicingHeadsUpCriteriaInput queryInput) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C130801(queryInput, url, null), 3, null);
    }

    public final void createStrategy(String url, BookingServicingStrategyInput strategyInput) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C130811(strategyInput, url, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final BookingServicingHeadsUpCriteriaInput getCriteriaInput() {
        return (BookingServicingHeadsUpCriteriaInput) this.criteriaInput.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final BookingServicingStrategyInput getStrategy() {
        return (BookingServicingStrategyInput) this.strategy.getValue();
    }

    @NotNull
    public final TnLEvaluator getTnLEvaluator() {
        return this.tnLEvaluator;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final BookingServicingHeadsUpTracking getTracking() {
        return (BookingServicingHeadsUpTracking) this.tracking.getValue();
    }

    @NotNull
    public final BookingServicingAction handleAction(@NotNull BookingServicingClientActionFragment action) {
        InterfaceC74590v tracking;
        Intrinsics.checkNotNullParameter(action, "action");
        BookingServicingAction bookingServicingActionCreateAction = this.actionFactory.createAction(action);
        List<BookingServicingAnalytics> analytics = bookingServicingActionCreateAction.getAnalytics();
        if (analytics != null) {
            for (BookingServicingAnalytics bookingServicingAnalytics : analytics) {
                BookingServicingHeadsUpTracking tracking2 = getTracking();
                if (tracking2 != null && (tracking = tracking2.getTracking()) != null) {
                    InterfaceC74590v.a.m234672f(tracking, bookingServicingAnalytics.getReferrerId(), bookingServicingAnalytics.getLinkName(), ExtensionsKt.toEventType(bookingServicingAnalytics.getEventType()), null, 8, null);
                }
            }
        }
        return bookingServicingActionCreateAction;
    }

    public final boolean isAppShellTnlEnabled() {
        return true;
    }

    public final void trackScreenStart() {
        ScreenId screenId;
        if (this.hasTrackedViewInit || !getAllowServicingPerformanceTracking() || (screenId = setScreenId(getStrategy())) == null) {
            return;
        }
        this.rumTrackerProvider.trackEvent(new ViewInit(screenId.getId(), screenId.getId(), this.bookingServicingKeyComponents.getHUDComponentIds(screenId), null, 8, null));
        this.hasTrackedViewInit = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void trackUsable() {
        ScreenId screenId;
        if (this.hasTrackedPut || !getAllowServicingPerformanceTracking() || (screenId = setScreenId(getStrategy())) == null) {
            return;
        }
        this.rumTrackerProvider.trackEvent(new ViewUsable(screenId.getId(), null, 2, 0 == true ? 1 : 0));
        this.hasTrackedPut = true;
    }

    @NotNull
    public final BookingServicingHeadsUpTracking getTracking(String url) {
        String str;
        BookingServicingHeadsUpTracking tracking = getTracking();
        if (tracking == null) {
            if (url == null) {
                url = "";
            }
            BookingServicingTripData paramsFromHeadsUpUrl = UrlUtilsKt.getParamsFromHeadsUpUrl(url);
            InterfaceC74590v interfaceC74590v = this.bexTracking;
            if (Intrinsics.m123810e(paramsFromHeadsUpUrl.getProduct(), BookingServicingHeadsUpTrackingKt.BOOKING_SERVICING_HEADS_UP_SCREEN_PRODUCT_FLIGHTS)) {
                str = "F";
            } else {
                str = "H";
            }
            tracking = new BookingServicingHeadsUpTracking(interfaceC74590v, new UISPrimeData.PageIdentity(80, str, BookingServicingHeadsUpTrackingKt.BOOKING_SERVICING_HEADS_UP_SCREEN_PAGE_ID));
            setTracking(tracking);
        }
        return tracking;
    }
}
