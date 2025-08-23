package w42;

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
import aw3.InterfaceC5617o0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import du3.C23268a;
import k42.FlightInfoSiteDetailsStepInputParams;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.FlightsDetailCriteriaInput;
import org.jetbrains.annotations.NotNull;
import v42.C77260d;
import w42.AbstractC78854i;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: FlightInfoSiteStepperViewModel.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R#\u0010/\u001a\b\u0012\u0004\u0012\u00020(0'8\u0006¢\u0006\u0012\n\u0004\b)\u0010*\u0012\u0004\b-\u0010.\u001a\u0004\b+\u0010,¨\u00060"}, m122960d2 = {"Lw42/j;", "Landroidx/lifecycle/d1;", "Lv42/d;", "flightInfoSiteStepperUseCase", "<init>", "(Lv42/d;)V", "Lmd0/x21;", "flightsDetailCriteriaInput", "", "tripType", "", "u3", "(Lmd0/x21;Ljava/lang/String;)V", "getTripType", "()Ljava/lang/String;", "Lk42/f;", "updatedInputs", "v3", "(Lk42/f;)V", "d", "Lv42/d;", "Law3/e0;", "e", "Law3/e0;", PhoneLaunchActivity.TAG, "Ljava/lang/String;", "Law3/d0;", "", "g", "Law3/d0;", "_internalRefreshTrigger", "Law3/i0;", "h", "Law3/i0;", "internalRefreshTrigger", "", "i", "Z", "isFirstTimeCall", "Law3/s0;", "Lw42/i;", "j", "Law3/s0;", "t3", "()Law3/s0;", "getFlightInfoSiteStepperUIState$annotations", "()V", "flightInfoSiteStepperUIState", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: w42.j */
/* loaded from: classes19.dex */
public final class C78855j extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C77260d flightInfoSiteStepperUseCase;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<FlightsDetailCriteriaInput> flightsDetailCriteriaInput;

    /* renamed from: f, reason: from kotlin metadata */
    public String tripType;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<Long> _internalRefreshTrigger;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5605i0<Long> internalRefreshTrigger;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean isFirstTimeCall;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC78854i> flightInfoSiteStepperUIState;

    /* compiled from: FlightInfoSiteStepperViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Law3/j;", "", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.stepper.presentation.FlightInfoSiteStepperViewModel$flightInfoSiteStepperUIState$1", m123675f = "FlightInfoSiteStepperViewModel.kt", m123676l = {PendingPointsDialogFragment.CRUISE_DAYS}, m123677m = "invokeSuspend")
    /* renamed from: w42.j$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC5606j<? super Long>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f323576d;

        /* renamed from: e */
        public /* synthetic */ Object f323577e;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = C78855j.this.new a(continuation);
            aVar.f323577e = obj;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC5606j<? super Long> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f323576d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.f323577e;
                if (C78855j.this.isFirstTimeCall) {
                    C78855j.this.isFirstTimeCall = false;
                    Long lM123673e = Boxing.m123673e(System.currentTimeMillis());
                    this.f323576d = 1;
                    if (interfaceC5606j.emit(lM123673e, this) == objM68194g) {
                        return objM68194g;
                    }
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightInfoSiteStepperViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lmd0/x21;", "criteria", "", "<unused var>", "<anonymous>", "(Lmd0/x21;J)Lmd0/x21;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.stepper.presentation.FlightInfoSiteStepperViewModel$flightInfoSiteStepperUIState$2", m123675f = "FlightInfoSiteStepperViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: w42.j$b */
    public static final class b extends SuspendLambda implements Function3<FlightsDetailCriteriaInput, Long, Continuation<? super FlightsDetailCriteriaInput>, Object> {

        /* renamed from: d */
        public int f323579d;

        /* renamed from: e */
        public /* synthetic */ Object f323580e;

        public b(Continuation<? super b> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(FlightsDetailCriteriaInput flightsDetailCriteriaInput, Long l14, Continuation<? super FlightsDetailCriteriaInput> continuation) {
            return m247597m(flightsDetailCriteriaInput, l14.longValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f323579d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return (FlightsDetailCriteriaInput) this.f323580e;
        }

        /* renamed from: m */
        public final Object m247597m(FlightsDetailCriteriaInput flightsDetailCriteriaInput, long j14, Continuation<? super FlightsDetailCriteriaInput> continuation) {
            b bVar = new b(continuation);
            bVar.f323580e = flightsDetailCriteriaInput;
            return bVar.invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightInfoSiteStepperViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\r\u0012\t\u0012\u00070\u0001¢\u0006\u0002\b\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Law3/j;", "Lw42/i;", "Lkotlin/internal/Exact;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.stepper.presentation.FlightInfoSiteStepperViewModel$flightInfoSiteStepperUIState$3$1", m123675f = "FlightInfoSiteStepperViewModel.kt", m123676l = {52, 53, 53, 55}, m123677m = "invokeSuspend")
    /* renamed from: w42.j$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC5606j<? super AbstractC78854i>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f323581d;

        /* renamed from: e */
        public /* synthetic */ Object f323582e;

        /* renamed from: g */
        public final /* synthetic */ FlightsDetailCriteriaInput f323584g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(FlightsDetailCriteriaInput flightsDetailCriteriaInput, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f323584g = flightsDetailCriteriaInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = C78855j.this.new c(this.f323584g, continuation);
            cVar.f323582e = obj;
            return cVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC5606j<? super AbstractC78854i> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:38:0x009f, code lost:
        
            if (r1.emit(r3, r6) == r0) goto L39;
         */
        /* JADX WARN: Removed duplicated region for block: B:23:0x006e A[PHI: r1 r7
  0x006e: PHI (r1v5 aw3.j) = (r1v4 aw3.j), (r1v11 aw3.j) binds: [B:21:0x006b, B:11:0x0021] A[DONT_GENERATE, DONT_INLINE]
  0x006e: PHI (r7v10 java.lang.Object) = (r7v9 java.lang.Object), (r7v0 java.lang.Object) binds: [B:21:0x006b, B:11:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0072  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r6.f323581d
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L39
                if (r1 == r5) goto L31
                if (r1 == r4) goto L29
                if (r1 == r3) goto L21
                if (r1 != r2) goto L19
                kotlin.ResultKt.m122984b(r7)
                goto La8
            L19:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L21:
                java.lang.Object r1 = r6.f323582e
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r7)
                goto L6e
            L29:
                java.lang.Object r1 = r6.f323582e
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r7)
                goto L61
            L31:
                java.lang.Object r1 = r6.f323582e
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r7)
                goto L4e
            L39:
                kotlin.ResultKt.m122984b(r7)
                java.lang.Object r7 = r6.f323582e
                r1 = r7
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                w42.i$b r7 = w42.AbstractC78854i.b.f323567a
                r6.f323582e = r1
                r6.f323581d = r5
                java.lang.Object r7 = r1.emit(r7, r6)
                if (r7 != r0) goto L4e
                goto La1
            L4e:
                w42.j r7 = w42.C78855j.this
                v42.d r7 = w42.C78855j.m247589o3(r7)
                md0.x21 r5 = r6.f323584g
                r6.f323582e = r1
                r6.f323581d = r4
                java.lang.Object r7 = r7.m242517a(r5, r6)
                if (r7 != r0) goto L61
                goto La1
            L61:
                aw3.i r7 = (aw3.InterfaceC5604i) r7
                r6.f323582e = r1
                r6.f323581d = r3
                java.lang.Object r7 = aw3.C5608k.m25655F(r7, r6)
                if (r7 != r0) goto L6e
                goto La1
            L6e:
                uz2.d r7 = (uz2.AbstractC76863d) r7
                if (r7 == 0) goto La8
                boolean r3 = r7 instanceof uz2.AbstractC76863d.Success
                if (r3 == 0) goto L89
                uz2.d$c r7 = (uz2.AbstractC76863d.Success) r7
                java.lang.Object r7 = r7.mo240752a()
                v42.b r7 = (v42.FlightInfoSiteStepIndicator) r7
                if (r7 == 0) goto L86
                w42.i$c r3 = new w42.i$c
                r3.<init>(r7)
                goto L96
            L86:
                w42.i$a r3 = w42.AbstractC78854i.a.f323566a
                goto L96
            L89:
                boolean r3 = r7 instanceof uz2.AbstractC76863d.Error
                if (r3 == 0) goto L90
                w42.i$a r3 = w42.AbstractC78854i.a.f323566a
                goto L96
            L90:
                boolean r7 = r7 instanceof uz2.AbstractC76863d.Loading
                if (r7 == 0) goto La2
                w42.i$b r3 = w42.AbstractC78854i.b.f323567a
            L96:
                r7 = 0
                r6.f323582e = r7
                r6.f323581d = r2
                java.lang.Object r6 = r1.emit(r3, r6)
                if (r6 != r0) goto La8
            La1:
                return r0
            La2:
                kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
                r6.<init>()
                throw r6
            La8:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: w42.C78855j.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: FlightInfoSiteStepperViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.stepper.presentation.FlightInfoSiteStepperViewModel$refreshFlightInfoSiteStepper$1", m123675f = "FlightInfoSiteStepperViewModel.kt", m123676l = {87}, m123677m = "invokeSuspend")
    /* renamed from: w42.j$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f323585d;

        /* renamed from: e */
        public final /* synthetic */ FlightInfoSiteDetailsStepInputParams f323586e;

        /* renamed from: f */
        public final /* synthetic */ C78855j f323587f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(FlightInfoSiteDetailsStepInputParams flightInfoSiteDetailsStepInputParams, C78855j c78855j, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f323586e = flightInfoSiteDetailsStepInputParams;
            this.f323587f = c78855j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f323586e, this.f323587f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AbstractC46506w0<FlightsDetailCriteriaInput> abstractC46506w0M115666d;
            FlightsDetailCriteriaInput flightsDetailCriteriaInputM146515a;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f323585d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                FlightInfoSiteDetailsStepInputParams flightInfoSiteDetailsStepInputParams = this.f323586e;
                if (flightInfoSiteDetailsStepInputParams != null && (abstractC46506w0M115666d = flightInfoSiteDetailsStepInputParams.m115666d()) != null && (flightsDetailCriteriaInputM146515a = abstractC46506w0M115666d.m146515a()) != null) {
                    this.f323587f.flightsDetailCriteriaInput.setValue(flightsDetailCriteriaInputM146515a);
                }
                InterfaceC5595d0 interfaceC5595d0 = this.f323587f._internalRefreshTrigger;
                Long lM123673e = Boxing.m123673e(System.currentTimeMillis());
                this.f323585d = 1;
                if (interfaceC5595d0.emit(lM123673e, this) == objM68194g) {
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
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Merge.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0015\u0010\u0006\u001a\u00118\u0001¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005H\n"}, m122960d2 = {"R", "T", "Law3/j;", "Lkotlin/ParameterName;", "name", "value", "it", "", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.stepper.presentation.FlightInfoSiteStepperViewModel$special$$inlined$flatMapLatest$1", m123675f = "FlightInfoSiteStepperViewModel.kt", m123676l = {189}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: w42.j$e */
    public static final class e extends SuspendLambda implements Function3<InterfaceC5606j<? super AbstractC78854i>, FlightsDetailCriteriaInput, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f323588d;

        /* renamed from: e */
        public /* synthetic */ Object f323589e;

        /* renamed from: f */
        public /* synthetic */ Object f323590f;

        /* renamed from: g */
        public final /* synthetic */ C78855j f323591g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Continuation continuation, C78855j c78855j) {
            super(3, continuation);
            this.f323591g = c78855j;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(InterfaceC5606j<? super AbstractC78854i> interfaceC5606j, FlightsDetailCriteriaInput flightsDetailCriteriaInput, Continuation<? super Unit> continuation) {
            e eVar = new e(continuation, this.f323591g);
            eVar.f323589e = interfaceC5606j;
            eVar.f323590f = flightsDetailCriteriaInput;
            return eVar.invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f323588d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.f323589e;
                InterfaceC5604i interfaceC5604iM25659J = C5608k.m25659J(this.f323591g.new c((FlightsDetailCriteriaInput) this.f323590f, null));
                this.f323588d = 1;
                if (C5608k.m25712y(interfaceC5606j, interfaceC5604iM25659J, this) == objM68194g) {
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
    }

    public C78855j(@NotNull C77260d flightInfoSiteStepperUseCase) {
        Intrinsics.checkNotNullParameter(flightInfoSiteStepperUseCase, "flightInfoSiteStepperUseCase");
        this.flightInfoSiteStepperUseCase = flightInfoSiteStepperUseCase;
        InterfaceC5597e0<FlightsDetailCriteriaInput> interfaceC5597e0M25784a = C5629u0.m25784a(new FlightsDetailCriteriaInput(null, null, null, AbstractC46506w0.a.f186573b, null, "", null, null, null, null, 983, null));
        this.flightsDetailCriteriaInput = interfaceC5597e0M25784a;
        InterfaceC5595d0<Long> interfaceC5595d0M25715b = C5609k0.m25715b(0, 0, null, 6, null);
        this._internalRefreshTrigger = interfaceC5595d0M25715b;
        this.internalRefreshTrigger = interfaceC5595d0M25715b;
        this.isFirstTimeCall = true;
        this.flightInfoSiteStepperUIState = C5608k.m25683d0(C5608k.m25697k0(C5608k.m25702o(interfaceC5597e0M25784a, C5608k.m25671V(interfaceC5595d0M25715b, new a(null)), new b(null)), new e(null, this)), C4089e1.m18680a(this), InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 5000L, 0L, 2, null), AbstractC78854i.b.f323567a);
    }

    @NotNull
    public final String getTripType() {
        String str = this.tripType;
        if (str != null) {
            return str;
        }
        Intrinsics.m123828w("tripType");
        return null;
    }

    @NotNull
    /* renamed from: t3 */
    public final InterfaceC5625s0<AbstractC78854i> m247594t3() {
        return this.flightInfoSiteStepperUIState;
    }

    /* renamed from: u3 */
    public final void m247595u3(@NotNull FlightsDetailCriteriaInput flightsDetailCriteriaInput, @NotNull String tripType) {
        Intrinsics.checkNotNullParameter(flightsDetailCriteriaInput, "flightsDetailCriteriaInput");
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        this.flightsDetailCriteriaInput.setValue(flightsDetailCriteriaInput);
        this.tripType = tripType;
    }

    /* renamed from: v3 */
    public final void m247596v3(FlightInfoSiteDetailsStepInputParams updatedInputs) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new d(updatedInputs, this, null), 3, null);
    }
}
