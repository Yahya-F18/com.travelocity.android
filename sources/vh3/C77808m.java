package vh3;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import bg3.C6520a;
import bg3.C6523d;
import bg3.C6524e;
import bg3.ReshopStrategyData;
import bg3.ReshopTripData;
import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookingservicing.genericBooking.headsUp.tracking.BookingServicingHeadsUpTrackingKt;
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
import wh3.C79488a;
import xf3.AbstractC82677d;
import xf3.InterfaceC82674a;
import xf3.ReshopAnalytics;
import xh3.C83015b;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: ReshopSharedHeadsUpVm.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b,\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0010J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001e\u001a\u00020\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010\"\u001a\u00020\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020$2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b%\u0010&J\u001b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R/\u0010=\u001a\u0004\u0018\u00010\u001c2\b\u00106\u001a\u0004\u0018\u00010\u001c8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R/\u0010C\u001a\u0004\u0018\u00010 2\b\u00106\u001a\u0004\u0018\u00010 8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b>\u00108\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR/\u0010I\u001a\u0004\u0018\u00010$2\b\u00106\u001a\u0004\u0018\u00010$8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bD\u00108\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u001b\u0010M\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010\u0014R\u0016\u0010P\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010R\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010O¨\u0006S"}, m122960d2 = {"Lvh3/m;", "Landroidx/lifecycle/d1;", "Lxf3/a;", "actionFactory", "Ltz2/v;", "bexTracking", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Ltj0/c0;", "rumTrackerProvider", "Lxh3/b;", "bookingServicingKeyComponents", "<init>", "(Lxf3/a;Ltz2/v;Lcom/expedia/bookings/tnl/TnLEvaluator;Ltj0/c0;Lxh3/b;)V", "", "trackScreenStart", "()V", "trackUsable", "", "isAppShellTnlEnabled", "()Z", "Lre/g3;", "action", "Lxf3/d;", "u3", "(Lre/g3;)Lxf3/d;", "", "url", "Lmd0/jr;", "queryInput", "createCriteriaInput", "(Ljava/lang/String;Lmd0/jr;)V", "Lmd0/nt;", "strategyInput", "createStrategy", "(Ljava/lang/String;Lmd0/nt;)V", "Lwh3/a;", "t3", "(Ljava/lang/String;)Lwh3/a;", "Lcom/expedia/performance/tracker/model/ScreenId;", "setScreenId", "(Lmd0/nt;)Lcom/expedia/performance/tracker/model/ScreenId;", "d", "Lxf3/a;", "e", "Ltz2/v;", PhoneLaunchActivity.TAG, "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "g", "Ltj0/c0;", "h", "Lxh3/b;", "<set-?>", "i", "Ln0/i1;", "getCriteriaInput", "()Lmd0/jr;", "setCriteriaInput", "(Lmd0/jr;)V", "criteriaInput", "j", "getStrategy", "()Lmd0/nt;", "setStrategy", "(Lmd0/nt;)V", "strategy", "k", "s3", "()Lwh3/a;", "v3", "(Lwh3/a;)V", "tracking", "l", "Lkotlin/Lazy;", "getAllowServicingPerformanceTracking", "allowServicingPerformanceTracking", "m", "Z", "hasTrackedPut", "n", "hasTrackedViewInit", "shared-heads-up_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vh3.m */
/* loaded from: classes7.dex */
public final class C77808m extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC82674a actionFactory;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v bexTracking;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final TnLEvaluator tnLEvaluator;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC72640c0 rumTrackerProvider;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C83015b bookingServicingKeyComponents;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 criteriaInput;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 strategy;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 tracking;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy allowServicingPerformanceTracking;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean hasTrackedPut;

    /* renamed from: n, reason: from kotlin metadata */
    public boolean hasTrackedViewInit;

    /* compiled from: ReshopSharedHeadsUpVm.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.experiences.sharedheadsup.presentation.ReshopSharedHeadsUpVm$createCriteriaInput$1", m123675f = "ReshopSharedHeadsUpVm.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: vh3.m$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f318765d;

        /* renamed from: f */
        public final /* synthetic */ BookingServicingHeadsUpCriteriaInput f318767f;

        /* renamed from: g */
        public final /* synthetic */ String f318768g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(BookingServicingHeadsUpCriteriaInput bookingServicingHeadsUpCriteriaInput, String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f318767f = bookingServicingHeadsUpCriteriaInput;
            this.f318768g = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C77808m.this.new a(this.f318767f, this.f318768g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String orderLineGuid;
            C23268a.m68194g();
            if (this.f318765d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C77808m c77808m = C77808m.this;
            BookingServicingHeadsUpCriteriaInput bookingServicingHeadsUpCriteriaInput = this.f318767f;
            if (bookingServicingHeadsUpCriteriaInput == null) {
                String str = this.f318768g;
                bookingServicingHeadsUpCriteriaInput = null;
                if (str != null) {
                    ReshopTripData reshopTripDataM28375a = C6524e.m28375a(str);
                    AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                    String airRecordLocator = reshopTripDataM28375a.getAirRecordLocator();
                    if (airRecordLocator == null) {
                        airRecordLocator = "";
                    }
                    AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(airRecordLocator);
                    String obid = reshopTripDataM28375a.getObid();
                    if (obid == null) {
                        obid = "";
                    }
                    AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(obid);
                    String tripId = reshopTripDataM28375a.getTripId();
                    if (tripId == null) {
                        tripId = "";
                    }
                    AbstractC46506w0 abstractC46506w0M146519c3 = companion.m146519c(tripId);
                    String tripViewId = reshopTripDataM28375a.getTripViewId();
                    if (tripViewId == null) {
                        tripViewId = "";
                    }
                    AbstractC46506w0 abstractC46506w0M146519c4 = companion.m146519c(tripViewId);
                    String tripItemId = reshopTripDataM28375a.getTripItemId();
                    if (tripItemId == null) {
                        tripItemId = "";
                    }
                    AbstractC46506w0 abstractC46506w0M146519c5 = companion.m146519c(new BookingServicingFlightHeadsUpCriteriaInput(abstractC46506w0M146519c, abstractC46506w0M146519c2, abstractC46506w0M146519c3, companion.m146519c(tripItemId), abstractC46506w0M146519c4));
                    String tripId2 = reshopTripDataM28375a.getTripId();
                    String str2 = tripId2 == null ? "" : tripId2;
                    String orderNumber = reshopTripDataM28375a.getOrderNumber();
                    String str3 = orderNumber == null ? "" : orderNumber;
                    String orderLineGuid2 = reshopTripDataM28375a.getOrderLineGuid();
                    AbstractC46506w0 abstractC46506w0M146519c6 = companion.m146519c(new BookingServicingLodgingHeadsUpCriteriaInput(orderLineGuid2 == null ? "" : orderLineGuid2, str3, str2, null, null, 24, null));
                    String orderNumber2 = reshopTripDataM28375a.getOrderNumber();
                    if (orderNumber2 == null || orderNumber2.length() == 0 || (orderLineGuid = reshopTripDataM28375a.getOrderLineGuid()) == null || orderLineGuid.length() == 0) {
                        abstractC46506w0M146519c6 = companion.m146519c(null);
                    }
                    bookingServicingHeadsUpCriteriaInput = new BookingServicingHeadsUpCriteriaInput(abstractC46506w0M146519c5, abstractC46506w0M146519c6);
                }
            }
            c77808m.setCriteriaInput(bookingServicingHeadsUpCriteriaInput);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ReshopSharedHeadsUpVm.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.experiences.sharedheadsup.presentation.ReshopSharedHeadsUpVm$createStrategy$1", m123675f = "ReshopSharedHeadsUpVm.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: vh3.m$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f318769d;

        /* renamed from: f */
        public final /* synthetic */ BookingServicingStrategyInput f318771f;

        /* renamed from: g */
        public final /* synthetic */ String f318772g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(BookingServicingStrategyInput bookingServicingStrategyInput, String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f318771f = bookingServicingStrategyInput;
            this.f318772g = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C77808m.this.new b(this.f318771f, this.f318772g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f318769d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C77808m c77808m = C77808m.this;
            BookingServicingStrategyInput bookingServicingStrategyInput = this.f318771f;
            if (bookingServicingStrategyInput == null) {
                String str = this.f318772g;
                bookingServicingStrategyInput = null;
                if (str != null) {
                    ReshopTripData reshopTripDataM28375a = C6524e.m28375a(str);
                    ReshopStrategyData strategyInput = reshopTripDataM28375a.getStrategyInput();
                    String flow = strategyInput != null ? strategyInput.getFlow() : null;
                    if (flow == null) {
                        flow = "";
                    }
                    EnumC47236cr enumC47236crM28357a = C6520a.m28357a(flow);
                    AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                    ReshopStrategyData strategyInput2 = reshopTripDataM28375a.getStrategyInput();
                    String intent = strategyInput2 != null ? strategyInput2.getIntent() : null;
                    bookingServicingStrategyInput = new BookingServicingStrategyInput(enumC47236crM28357a, companion.m146519c(C6520a.m28358b(intent != null ? intent : "")), null, 4, null);
                }
            }
            c77808m.setStrategy(bookingServicingStrategyInput);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C77808m(@NotNull InterfaceC82674a actionFactory, @NotNull InterfaceC74590v bexTracking, @NotNull TnLEvaluator tnLEvaluator, @NotNull InterfaceC72640c0 rumTrackerProvider, @NotNull C83015b bookingServicingKeyComponents) {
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
        this.allowServicingPerformanceTracking = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: vh3.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C77808m.m244684r3(this.f318753d));
            }
        });
    }

    /* renamed from: r3 */
    public static final boolean m244684r3(C77808m c77808m) {
        return TnLEvaluator.DefaultImpls.isVariant$default(c77808m.tnLEvaluator, TnLMVTValue.BOOKING_SERVICING_PERFORMANCE_TRACKING, false, 2, null);
    }

    public final void createCriteriaInput(String url, BookingServicingHeadsUpCriteriaInput queryInput) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(queryInput, url, null), 3, null);
    }

    public final void createStrategy(String url, BookingServicingStrategyInput strategyInput) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(strategyInput, url, null), 3, null);
    }

    public final boolean getAllowServicingPerformanceTracking() {
        return ((Boolean) this.allowServicingPerformanceTracking.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final BookingServicingHeadsUpCriteriaInput getCriteriaInput() {
        return (BookingServicingHeadsUpCriteriaInput) this.criteriaInput.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final BookingServicingStrategyInput getStrategy() {
        return (BookingServicingStrategyInput) this.strategy.getValue();
    }

    public final boolean isAppShellTnlEnabled() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: s3 */
    public final C79488a m244685s3() {
        return (C79488a) this.tracking.getValue();
    }

    public final void setCriteriaInput(BookingServicingHeadsUpCriteriaInput bookingServicingHeadsUpCriteriaInput) {
        this.criteriaInput.setValue(bookingServicingHeadsUpCriteriaInput);
    }

    public final ScreenId setScreenId(BookingServicingStrategyInput strategyInput) {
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

    public final void setStrategy(BookingServicingStrategyInput bookingServicingStrategyInput) {
        this.strategy.setValue(bookingServicingStrategyInput);
    }

    @NotNull
    /* renamed from: t3 */
    public final C79488a m244686t3(String url) {
        C79488a c79488aM244685s3 = m244685s3();
        if (c79488aM244685s3 == null) {
            if (url == null) {
                url = "";
            }
            c79488aM244685s3 = new C79488a(this.bexTracking, new UISPrimeData.PageIdentity(80, Intrinsics.m123810e(C6524e.m28375a(url).getProduct(), BookingServicingHeadsUpTrackingKt.BOOKING_SERVICING_HEADS_UP_SCREEN_PRODUCT_FLIGHTS) ? "F" : "H", BookingServicingHeadsUpTrackingKt.BOOKING_SERVICING_HEADS_UP_SCREEN_PAGE_ID));
            m244688v3(c79488aM244685s3);
        }
        return c79488aM244685s3;
    }

    public final void trackScreenStart() {
        ScreenId screenId;
        if (this.hasTrackedViewInit || !getAllowServicingPerformanceTracking() || (screenId = setScreenId(getStrategy())) == null) {
            return;
        }
        this.rumTrackerProvider.trackEvent(new ViewInit(screenId.getId(), screenId.getId(), this.bookingServicingKeyComponents.m262061a(screenId), null, 8, null));
        this.hasTrackedViewInit = true;
    }

    public final void trackUsable() {
        ScreenId screenId;
        if (this.hasTrackedPut || !getAllowServicingPerformanceTracking() || (screenId = setScreenId(getStrategy())) == null) {
            return;
        }
        this.rumTrackerProvider.trackEvent(new ViewUsable(screenId.getId(), null, 2, null));
        this.hasTrackedPut = true;
    }

    @NotNull
    /* renamed from: u3 */
    public final AbstractC82677d m244687u3(@NotNull BookingServicingClientActionFragment action) {
        InterfaceC74590v tracking;
        Intrinsics.checkNotNullParameter(action, "action");
        AbstractC82677d abstractC82677dCreateAction = this.actionFactory.createAction(action);
        List<ReshopAnalytics> listMo261154a = abstractC82677dCreateAction.mo261154a();
        if (listMo261154a != null) {
            for (ReshopAnalytics reshopAnalytics : listMo261154a) {
                C79488a c79488aM244685s3 = m244685s3();
                if (c79488aM244685s3 != null && (tracking = c79488aM244685s3.getTracking()) != null) {
                    InterfaceC74590v.a.m234672f(tracking, reshopAnalytics.getReferrerId(), reshopAnalytics.getLinkName(), C6523d.m28374a(reshopAnalytics.getEventType()), null, 8, null);
                }
            }
        }
        return abstractC82677dCreateAction;
    }

    /* renamed from: v3 */
    public final void m244688v3(C79488a c79488a) {
        this.tracking.setValue(c79488a);
    }
}
