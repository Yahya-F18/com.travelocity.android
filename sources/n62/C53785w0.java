package n62;

import a03.InterfaceC0078e;
import a03.InterfaceC0087n;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.common.tracking.TrackingConstantsKt;
import du3.C23268a;
import hr.FlightsMerchHubAncillaryAvailabilityQuery;
import hr.FlightsMerchandisingBookMutation;
import java.util.Iterator;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o62.C57030a;
import org.jetbrains.annotations.NotNull;
import p356jr.FlightsMerchHubAncillaryAvailSuccess;
import p356jr.FlightsMerchandisingBookSuccessFragment;
import s72.C68042r;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: PostAncillaryViewModel.kt */
@Metadata(m122959d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\r\u001a\u00020\f2\u0010\u0010\u0007\u001a\f\u0012\u0004\u0012\u00020\u00050\u0004j\u0002`\u00062\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\u0004\u0018\u0001`\n¢\u0006\u0004\b\r\u0010\u000eJ3\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\f\u0018\u00010\u00112\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J9\u0010\u001a\u001a\u00020\f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u00182\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\f\u0018\u00010\u00112\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u001c2\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\f\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ%\u0010!\u001a\u00020 2\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\f\u0018\u00010\u0011H\u0002¢\u0006\u0004\b!\u0010\"J-\u0010#\u001a\u00020 2\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\f\u0018\u00010\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b#\u0010$J5\u0010%\u001a\u00020\f2\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00182\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\f\u0018\u00010\u0011H\u0002¢\u0006\u0004\b%\u0010&R$\u0010-\u001a\u0004\u0018\u00010\u001c8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R*\u00106\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\u0004\u0018\u0001`\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R&\u0010<\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0018098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R2\u0010D\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u00180=8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR&\u0010F\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0018098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010;R2\u0010J\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00180=8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010?\u001a\u0004\bH\u0010A\"\u0004\bI\u0010CR$\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\u0004\u0018\u0001`\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010L¨\u0006M"}, m122960d2 = {"Ln62/w0;", "Landroidx/lifecycle/d1;", "<init>", "()V", "La03/n;", "Lhr/a$c;", "Lcom/eg/shareduicomponents/flights/postancillary/Availability;", "flightsMerchAvailabilityViewModel", "La03/e;", "Lhr/e$b;", "Lcom/eg/shareduicomponents/flights/postancillary/CheckoutMutation;", "flightMerchMutationViewModel", "", "y3", "(La03/n;La03/e;)V", "Lhr/a;", "query", "Lkotlin/Function1;", "", "checkoutWebLink", "Ltz2/v;", "tracking", "z3", "(Lhr/a;Lkotlin/jvm/functions/Function1;Ltz2/v;)V", "Luz2/d;", "state", "C3", "(Luz2/d;Lkotlin/jvm/functions/Function1;Ltz2/v;)V", "Lhr/e;", "link", "A3", "(Lhr/e;Lkotlin/jvm/functions/Function1;)V", "Lxv3/b2;", "u3", "(Lkotlin/jvm/functions/Function1;)Lxv3/b2;", "t3", "(Lkotlin/jvm/functions/Function1;Ltz2/v;)Lxv3/b2;", "D3", "(Luz2/d;Lkotlin/jvm/functions/Function1;)V", "d", "Lhr/e;", "getMutationQuery$flights_productionRelease", "()Lhr/e;", "B3", "(Lhr/e;)V", "mutationQuery", "", "Ljr/r$d;", "e", "Ljava/util/List;", "w3", "()Ljava/util/List;", "setMutationLoadingData", "(Ljava/util/List;)V", "mutationLoadingData", PhoneLaunchActivity.TAG, "La03/n;", "Law3/e0;", "g", "Law3/e0;", "_mutationQueryState", "Law3/s0;", "h", "Law3/s0;", "x3", "()Law3/s0;", "setMutationQueryState", "(Law3/s0;)V", "mutationQueryState", "i", "_availabilityQueryState", "j", "v3", "setAvailabilityQueryState", "availabilityQueryState", "k", "La03/e;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: n62.w0 */
/* loaded from: classes19.dex */
public final class C53785w0 extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    public FlightsMerchandisingBookMutation mutationQuery;

    /* renamed from: e, reason: from kotlin metadata */
    public List<FlightsMerchHubAncillaryAvailSuccess.Content> mutationLoadingData = C41063f.m123527n();

    /* renamed from: f, reason: from kotlin metadata */
    public InterfaceC0087n<FlightsMerchHubAncillaryAvailabilityQuery.Data> flightsMerchAvailabilityViewModel;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5597e0<AbstractC76863d<FlightsMerchandisingBookMutation.Data>> _mutationQueryState;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5625s0<? extends AbstractC76863d<FlightsMerchandisingBookMutation.Data>> mutationQueryState;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5597e0<AbstractC76863d<FlightsMerchHubAncillaryAvailabilityQuery.Data>> _availabilityQueryState;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5625s0<? extends AbstractC76863d<FlightsMerchHubAncillaryAvailabilityQuery.Data>> availabilityQueryState;

    /* renamed from: k, reason: from kotlin metadata */
    public InterfaceC0078e<FlightsMerchandisingBookMutation.Data> flightMerchMutationViewModel;

    /* compiled from: PostAncillaryViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.postancillary.PostAncillaryViewModel$collectAvailabilityState$1", m123675f = "PostAncillaryViewModel.kt", m123676l = {TrackingConstantsKt.BOOKING_SERVICING_CANCEL_SCREEN_CONFIRM_FUNNEL_LOC_FLIGHT}, m123677m = "invokeSuspend")
    /* renamed from: n62.w0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f215542d;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f215544f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f215545g;

        /* compiled from: PostAncillaryViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: n62.w0$a$a, reason: collision with other inner class name */
        public static final class C89993a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C53785w0 f215546d;

            /* renamed from: e */
            public final /* synthetic */ Function1<String, Unit> f215547e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC74590v f215548f;

            /* JADX WARN: Multi-variable type inference failed */
            public C89993a(C53785w0 c53785w0, Function1<? super String, Unit> function1, InterfaceC74590v interfaceC74590v) {
                this.f215546d = c53785w0;
                this.f215547e = function1;
                this.f215548f = interfaceC74590v;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<FlightsMerchHubAncillaryAvailabilityQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                this.f215546d.m168571C3(abstractC76863d, this.f215547e, this.f215548f);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super String, Unit> function1, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f215544f = function1;
            this.f215545g = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C53785w0.this.new a(this.f215544f, this.f215545g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            InterfaceC5625s0 state;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f215542d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC0087n interfaceC0087n = C53785w0.this.flightsMerchAvailabilityViewModel;
                if (interfaceC0087n == null || (state = interfaceC0087n.getState()) == null) {
                    return Unit.f159932a;
                }
                C89993a c89993a = new C89993a(C53785w0.this, this.f215544f, this.f215545g);
                this.f215542d = 1;
                if (state.collect(c89993a, this) == objM68194g) {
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
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PostAncillaryViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.postancillary.PostAncillaryViewModel$collectMutation$1", m123675f = "PostAncillaryViewModel.kt", m123676l = {Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE}, m123677m = "invokeSuspend")
    /* renamed from: n62.w0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f215549d;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f215551f;

        /* compiled from: PostAncillaryViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: n62.w0$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C53785w0 f215552d;

            /* renamed from: e */
            public final /* synthetic */ Function1<String, Unit> f215553e;

            /* JADX WARN: Multi-variable type inference failed */
            public a(C53785w0 c53785w0, Function1<? super String, Unit> function1) {
                this.f215552d = c53785w0;
                this.f215553e = function1;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<FlightsMerchandisingBookMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                this.f215552d.m168572D3(abstractC76863d, this.f215553e);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super String, Unit> function1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f215551f = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C53785w0.this.new b(this.f215551f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            InterfaceC5625s0 state;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f215549d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC0078e interfaceC0078e = C53785w0.this.flightMerchMutationViewModel;
                if (interfaceC0078e == null || (state = interfaceC0078e.getState()) == null) {
                    return Unit.f159932a;
                }
                a aVar = new a(C53785w0.this, this.f215551f);
                this.f215549d = 1;
                if (state.collect(aVar, this) == objM68194g) {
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
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PostAncillaryViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.postancillary.PostAncillaryViewModel$invokeCheckoutAvailability$1", m123675f = "PostAncillaryViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: n62.w0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f215554d;

        /* renamed from: f */
        public final /* synthetic */ FlightsMerchHubAncillaryAvailabilityQuery f215556f;

        /* renamed from: g */
        public final /* synthetic */ Function1<String, Unit> f215557g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f215558h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(FlightsMerchHubAncillaryAvailabilityQuery flightsMerchHubAncillaryAvailabilityQuery, Function1<? super String, Unit> function1, InterfaceC74590v interfaceC74590v, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f215556f = flightsMerchHubAncillaryAvailabilityQuery;
            this.f215557g = function1;
            this.f215558h = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C53785w0.this.new c(this.f215556f, this.f215557g, this.f215558h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f215554d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC0087n interfaceC0087n = C53785w0.this.flightsMerchAvailabilityViewModel;
            if (interfaceC0087n != null) {
                InterfaceC0087n.a.m243a(interfaceC0087n, this.f215556f, null, null, false, 14, null);
            }
            C53785w0.this.m168573t3(this.f215557g, this.f215558h);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PostAncillaryViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.postancillary.PostAncillaryViewModel$invokeMutation$1", m123675f = "PostAncillaryViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: n62.w0$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f215559d;

        /* renamed from: f */
        public final /* synthetic */ FlightsMerchandisingBookMutation f215561f;

        /* renamed from: g */
        public final /* synthetic */ Function1<String, Unit> f215562g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(FlightsMerchandisingBookMutation flightsMerchandisingBookMutation, Function1<? super String, Unit> function1, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f215561f = flightsMerchandisingBookMutation;
            this.f215562g = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C53785w0.this.new d(this.f215561f, this.f215562g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f215559d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC0078e interfaceC0078e = C53785w0.this.flightMerchMutationViewModel;
            if (interfaceC0078e != null) {
                InterfaceC0078e.a.m222a(interfaceC0078e, this.f215561f, null, 2, null);
            }
            C53785w0.this.m168574u3(this.f215562g);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C53785w0() {
        InterfaceC5597e0<AbstractC76863d<FlightsMerchandisingBookMutation.Data>> interfaceC5597e0M25784a = C5629u0.m25784a(null);
        this._mutationQueryState = interfaceC5597e0M25784a;
        this.mutationQueryState = C5608k.m25678b(interfaceC5597e0M25784a);
        InterfaceC5597e0<AbstractC76863d<FlightsMerchHubAncillaryAvailabilityQuery.Data>> interfaceC5597e0M25784a2 = C5629u0.m25784a(null);
        this._availabilityQueryState = interfaceC5597e0M25784a2;
        this.availabilityQueryState = C5608k.m25678b(interfaceC5597e0M25784a2);
    }

    /* renamed from: A3 */
    public final void m168569A3(FlightsMerchandisingBookMutation query, Function1<? super String, Unit> link) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new d(query, link, null), 3, null);
    }

    /* renamed from: B3 */
    public final void m168570B3(FlightsMerchandisingBookMutation flightsMerchandisingBookMutation) {
        this.mutationQuery = flightsMerchandisingBookMutation;
    }

    /* renamed from: C3 */
    public final void m168571C3(@NotNull AbstractC76863d<FlightsMerchHubAncillaryAvailabilityQuery.Data> state, Function1<? super String, Unit> checkoutWebLink, @NotNull InterfaceC74590v tracking) {
        String value;
        FlightsMerchandisingBookMutation flightsMerchandisingBookMutation;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        if (!(state instanceof AbstractC76863d.Error) && !(state instanceof AbstractC76863d.Loading)) {
            if (!(state instanceof AbstractC76863d.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            FlightsMerchHubAncillaryAvailSuccess flightsMerchHubAncillaryAvailSuccess = ((FlightsMerchHubAncillaryAvailabilityQuery.Data) ((AbstractC76863d.Success) state).mo240752a()).getFlightsMerchandising().getCheckAvailability().getFlightsMerchHubAncillaryAvailSuccess();
            if (flightsMerchHubAncillaryAvailSuccess != null) {
                FlightsMerchHubAncillaryAvailSuccess.OnFlightsMerchandisingBookAction onFlightsMerchandisingBookAction = flightsMerchHubAncillaryAvailSuccess.getAction().getOnFlightsMerchandisingBookAction();
                if (onFlightsMerchandisingBookAction != null && (flightsMerchandisingBookMutation = this.mutationQuery) != null) {
                    m168569A3(flightsMerchandisingBookMutation, checkoutWebLink);
                    Iterator<T> it = onFlightsMerchandisingBookAction.m113512b().iterator();
                    while (it.hasNext()) {
                        C68042r.m213549l(tracking, C57030a.m177843c((FlightsMerchHubAncillaryAvailSuccess.AnalyticsList1) it.next()));
                    }
                }
                FlightsMerchHubAncillaryAvailSuccess.OnFlightsResourceLinkAction onFlightsResourceLinkAction = flightsMerchHubAncillaryAvailSuccess.getAction().getOnFlightsResourceLinkAction();
                if (onFlightsResourceLinkAction != null) {
                    FlightsMerchHubAncillaryAvailSuccess.OnHttpURI onHttpURI = onFlightsResourceLinkAction.getResource().getOnHttpURI();
                    if (onHttpURI != null && (value = onHttpURI.getValue()) != null && checkoutWebLink != null) {
                        checkoutWebLink.invoke(value);
                    }
                    Iterator<T> it4 = onFlightsResourceLinkAction.m113514b().iterator();
                    while (it4.hasNext()) {
                        C68042r.m213549l(tracking, C57030a.m177844d((FlightsMerchHubAncillaryAvailSuccess.AnalyticsList) it4.next()));
                    }
                }
                FlightsMerchHubAncillaryAvailSuccess.LoadingDialog loadingDialog = flightsMerchHubAncillaryAvailSuccess.getLoadingDialog();
                this.mutationLoadingData = loadingDialog != null ? loadingDialog.m113509a() : null;
            }
        }
        this._availabilityQueryState.setValue(state);
    }

    /* renamed from: D3 */
    public final void m168572D3(AbstractC76863d<FlightsMerchandisingBookMutation.Data> state, Function1<? super String, Unit> link) {
        FlightsMerchandisingBookMutation.Data data;
        FlightsMerchandisingBookMutation.FlightsMerchandisingBook flightsMerchandisingBook;
        FlightsMerchandisingBookSuccessFragment flightsMerchandisingBookSuccessFragment;
        FlightsMerchandisingBookSuccessFragment.Action action;
        FlightsMerchandisingBookSuccessFragment.OnFlightsResourceLinkAction onFlightsResourceLinkAction;
        FlightsMerchandisingBookSuccessFragment.Resource resource;
        FlightsMerchandisingBookSuccessFragment.OnHttpURI onHttpURI;
        String value;
        this._mutationQueryState.setValue(state);
        if (!(state instanceof AbstractC76863d.Success) || (data = (FlightsMerchandisingBookMutation.Data) ((AbstractC76863d.Success) state).mo240752a()) == null || (flightsMerchandisingBook = data.getFlightsMerchandisingBook()) == null || (flightsMerchandisingBookSuccessFragment = flightsMerchandisingBook.getFlightsMerchandisingBookSuccessFragment()) == null || (action = flightsMerchandisingBookSuccessFragment.getAction()) == null || (onFlightsResourceLinkAction = action.getOnFlightsResourceLinkAction()) == null || (resource = onFlightsResourceLinkAction.getResource()) == null || (onHttpURI = resource.getOnHttpURI()) == null || (value = onHttpURI.getValue()) == null || link == null) {
            return;
        }
        link.invoke(value);
    }

    /* renamed from: t3 */
    public final InterfaceC84046b2 m168573t3(Function1<? super String, Unit> checkoutWebLink, InterfaceC74590v tracking) {
        return C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(checkoutWebLink, tracking, null), 3, null);
    }

    /* renamed from: u3 */
    public final InterfaceC84046b2 m168574u3(Function1<? super String, Unit> link) {
        return C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(link, null), 3, null);
    }

    @NotNull
    /* renamed from: v3 */
    public final InterfaceC5625s0<AbstractC76863d<FlightsMerchHubAncillaryAvailabilityQuery.Data>> m168575v3() {
        return this.availabilityQueryState;
    }

    /* renamed from: w3 */
    public final List<FlightsMerchHubAncillaryAvailSuccess.Content> m168576w3() {
        return this.mutationLoadingData;
    }

    @NotNull
    /* renamed from: x3 */
    public final InterfaceC5625s0<AbstractC76863d<FlightsMerchandisingBookMutation.Data>> m168577x3() {
        return this.mutationQueryState;
    }

    /* renamed from: y3 */
    public final void m168578y3(@NotNull InterfaceC0087n<FlightsMerchHubAncillaryAvailabilityQuery.Data> flightsMerchAvailabilityViewModel, InterfaceC0078e<FlightsMerchandisingBookMutation.Data> flightMerchMutationViewModel) {
        Intrinsics.checkNotNullParameter(flightsMerchAvailabilityViewModel, "flightsMerchAvailabilityViewModel");
        this.flightsMerchAvailabilityViewModel = flightsMerchAvailabilityViewModel;
        this.flightMerchMutationViewModel = flightMerchMutationViewModel;
    }

    /* renamed from: z3 */
    public final void m168579z3(@NotNull FlightsMerchHubAncillaryAvailabilityQuery query, Function1<? super String, Unit> checkoutWebLink, @NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new c(query, checkoutWebLink, tracking, null), 3, null);
    }
}
