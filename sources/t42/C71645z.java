package t42;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import as.FlightsTriggerDialogOrSheetAction;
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
import bn0.EnumC6749c;
import bn0.Event;
import bn0.Experience;
import bn0.StepProgressionSelected;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.GuestsPickerUtils;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.p063eg.clickstream.serde.Key;
import du3.C23268a;
import java.util.List;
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
import mp.FlightsClickStreamAnalyticsFragment;
import org.jetbrains.annotations.NotNull;
import p185dq.FlightsStepperActionFragment;
import q42.FlightInfoSitePriceSummaryInputParams;
import s42.C67910d;
import t42.AbstractC71644y;
import tz2.InterfaceC74590v;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zm0.EnumC88002c;
import zm0.SkipToCheckoutSelected;

/* compiled from: PriceSummaryViewModel.kt */
@Metadata(m122959d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0015\u001a\u00020\n2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0018\u001a\u00020\n2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00170\u00102\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u000fJ\u0013\u0010\u001c\u001a\u00020\u001b*\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020!0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R#\u0010:\u001a\b\u0012\u0004\u0012\u000203028\u0006¢\u0006\u0012\n\u0004\b4\u00105\u0012\u0004\b8\u00109\u001a\u0004\b6\u00107¨\u0006;"}, m122960d2 = {"Lt42/z;", "Landroidx/lifecycle/d1;", "Ls42/d;", "priceSummaryUseCase", "<init>", "(Ls42/d;)V", "Lq42/b;", "flightInfoSitePriceSummaryInputParams", "", "tripType", "", "u3", "(Lq42/b;Ljava/lang/String;)V", "updatedInputs", "v3", "(Lq42/b;)V", "", "Ldq/a1$b;", Key.EVENTS, "Ltz2/v;", "tracking", "x3", "(Ljava/util/List;Ltz2/v;)V", "Las/t5$b;", "y3", "z3", "Lmp/s4;", "Lbn0/a;", "w3", "(Lmp/s4;)Lbn0/a;", "d", "Ls42/d;", "Law3/d0;", "", "e", "Law3/d0;", "_internalRefreshTrigger", "Law3/i0;", PhoneLaunchActivity.TAG, "Law3/i0;", "internalRefreshTrigger", "Law3/e0;", "g", "Law3/e0;", "", "h", "Z", "isFirstTimeCall", "i", "Ljava/lang/String;", "Law3/s0;", "Lt42/y;", "j", "Law3/s0;", "t3", "()Law3/s0;", "getPriceSummaryUiState$annotations", "()V", "priceSummaryUiState", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: t42.z */
/* loaded from: classes19.dex */
public final class C71645z extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C67910d priceSummaryUseCase;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<Long> _internalRefreshTrigger;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5605i0<Long> internalRefreshTrigger;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5597e0<FlightInfoSitePriceSummaryInputParams> flightInfoSitePriceSummaryInputParams;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean isFirstTimeCall;

    /* renamed from: i, reason: from kotlin metadata */
    public String tripType;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC71644y> priceSummaryUiState;

    /* compiled from: PriceSummaryViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.priceSummary.presentation.PriceSummaryViewModel$observeExternalRefresh$1", m123675f = "PriceSummaryViewModel.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED}, m123677m = "invokeSuspend")
    /* renamed from: t42.z$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f287165d;

        /* renamed from: e */
        public final /* synthetic */ FlightInfoSitePriceSummaryInputParams f287166e;

        /* renamed from: f */
        public final /* synthetic */ C71645z f287167f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(FlightInfoSitePriceSummaryInputParams flightInfoSitePriceSummaryInputParams, C71645z c71645z, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f287166e = flightInfoSitePriceSummaryInputParams;
            this.f287167f = c71645z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f287166e, this.f287167f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f287165d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                FlightInfoSitePriceSummaryInputParams flightInfoSitePriceSummaryInputParams = this.f287166e;
                if (flightInfoSitePriceSummaryInputParams != null) {
                    C71645z c71645z = this.f287167f;
                    c71645z.m223590z3(flightInfoSitePriceSummaryInputParams);
                    InterfaceC5595d0 interfaceC5595d0 = c71645z._internalRefreshTrigger;
                    Long lM123673e = Boxing.m123673e(System.currentTimeMillis());
                    this.f287165d = 1;
                    if (interfaceC5595d0.emit(lM123673e, this) == objM68194g) {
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

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PriceSummaryViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Law3/j;", "", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.priceSummary.presentation.PriceSummaryViewModel$priceSummaryUiState$1", m123675f = "PriceSummaryViewModel.kt", m123676l = {53}, m123677m = "invokeSuspend")
    /* renamed from: t42.z$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC5606j<? super Long>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f287168d;

        /* renamed from: e */
        public /* synthetic */ Object f287169e;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = C71645z.this.new b(continuation);
            bVar.f287169e = obj;
            return bVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC5606j<? super Long> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f287168d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.f287169e;
                if (C71645z.this.isFirstTimeCall) {
                    C71645z.this.isFirstTimeCall = false;
                    Long lM123673e = Boxing.m123673e(System.currentTimeMillis());
                    this.f287168d = 1;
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

    /* compiled from: PriceSummaryViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lq42/b;", "criteriaInput", "", "<unused var>", "<anonymous>", "(Lq42/b;J)Lq42/b;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.priceSummary.presentation.PriceSummaryViewModel$priceSummaryUiState$2", m123675f = "PriceSummaryViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: t42.z$c */
    public static final class c extends SuspendLambda implements Function3<FlightInfoSitePriceSummaryInputParams, Long, Continuation<? super FlightInfoSitePriceSummaryInputParams>, Object> {

        /* renamed from: d */
        public int f287171d;

        /* renamed from: e */
        public /* synthetic */ Object f287172e;

        public c(Continuation<? super c> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(FlightInfoSitePriceSummaryInputParams flightInfoSitePriceSummaryInputParams, Long l14, Continuation<? super FlightInfoSitePriceSummaryInputParams> continuation) {
            return m223591m(flightInfoSitePriceSummaryInputParams, l14.longValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f287171d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return (FlightInfoSitePriceSummaryInputParams) this.f287172e;
        }

        /* renamed from: m */
        public final Object m223591m(FlightInfoSitePriceSummaryInputParams flightInfoSitePriceSummaryInputParams, long j14, Continuation<? super FlightInfoSitePriceSummaryInputParams> continuation) {
            c cVar = new c(continuation);
            cVar.f287172e = flightInfoSitePriceSummaryInputParams;
            return cVar.invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PriceSummaryViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Law3/j;", "Lt42/y;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.priceSummary.presentation.PriceSummaryViewModel$priceSummaryUiState$3$1", m123675f = "PriceSummaryViewModel.kt", m123676l = {60, Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE, Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE, GuestsPickerUtils.MAX_RAIL_SENIORS_AGE, 80}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: t42.z$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC5606j<? super AbstractC71644y>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f287173d;

        /* renamed from: e */
        public /* synthetic */ Object f287174e;

        /* renamed from: g */
        public final /* synthetic */ FlightInfoSitePriceSummaryInputParams f287176g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(FlightInfoSitePriceSummaryInputParams flightInfoSitePriceSummaryInputParams, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f287176g = flightInfoSitePriceSummaryInputParams;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = C71645z.this.new d(this.f287176g, continuation);
            dVar.f287174e = obj;
            return dVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC5606j<? super AbstractC71644y> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:41:0x00bc, code lost:
        
            if (r1.emit(r2, r7) == r0) goto L47;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00d9, code lost:
        
            if (r1.emit(r8, r7) == r0) goto L47;
         */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0078 A[PHI: r1 r8
  0x0078: PHI (r1v5 aw3.j) = (r1v4 aw3.j), (r1v11 aw3.j) binds: [B:24:0x0075, B:14:0x0029] A[DONT_GENERATE, DONT_INLINE]
  0x0078: PHI (r8v10 java.lang.Object) = (r8v9 java.lang.Object), (r8v0 java.lang.Object) binds: [B:24:0x0075, B:14:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:28:0x007d  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x00c5  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                Method dump skipped, instructions count: 223
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: t42.C71645z.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: Merge.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0015\u0010\u0006\u001a\u00118\u0001¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005H\n"}, m122960d2 = {"R", "T", "Law3/j;", "Lkotlin/ParameterName;", "name", "value", "it", "", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.priceSummary.presentation.PriceSummaryViewModel$special$$inlined$flatMapLatest$1", m123675f = "PriceSummaryViewModel.kt", m123676l = {189}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: t42.z$e */
    public static final class e extends SuspendLambda implements Function3<InterfaceC5606j<? super AbstractC71644y>, FlightInfoSitePriceSummaryInputParams, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f287177d;

        /* renamed from: e */
        public /* synthetic */ Object f287178e;

        /* renamed from: f */
        public /* synthetic */ Object f287179f;

        /* renamed from: g */
        public final /* synthetic */ C71645z f287180g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Continuation continuation, C71645z c71645z) {
            super(3, continuation);
            this.f287180g = c71645z;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(InterfaceC5606j<? super AbstractC71644y> interfaceC5606j, FlightInfoSitePriceSummaryInputParams flightInfoSitePriceSummaryInputParams, Continuation<? super Unit> continuation) {
            e eVar = new e(continuation, this.f287180g);
            eVar.f287178e = interfaceC5606j;
            eVar.f287179f = flightInfoSitePriceSummaryInputParams;
            return eVar.invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f287177d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.f287178e;
                InterfaceC5604i interfaceC5604iM25659J = C5608k.m25659J(this.f287180g.new d((FlightInfoSitePriceSummaryInputParams) this.f287179f, null));
                this.f287177d = 1;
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

    public C71645z(@NotNull C67910d priceSummaryUseCase) {
        Intrinsics.checkNotNullParameter(priceSummaryUseCase, "priceSummaryUseCase");
        this.priceSummaryUseCase = priceSummaryUseCase;
        InterfaceC5595d0<Long> interfaceC5595d0M25715b = C5609k0.m25715b(0, 0, null, 6, null);
        this._internalRefreshTrigger = interfaceC5595d0M25715b;
        this.internalRefreshTrigger = interfaceC5595d0M25715b;
        InterfaceC5597e0<FlightInfoSitePriceSummaryInputParams> interfaceC5597e0M25784a = C5629u0.m25784a(null);
        this.flightInfoSitePriceSummaryInputParams = interfaceC5597e0M25784a;
        this.isFirstTimeCall = true;
        this.priceSummaryUiState = C5608k.m25683d0(C5608k.m25697k0(C5608k.m25707t(C5608k.m25702o(interfaceC5597e0M25784a, C5608k.m25671V(C5608k.m25707t(interfaceC5595d0M25715b), new b(null)), new c(null))), new e(null, this)), C4089e1.m18680a(this), InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 5000L, 0L, 2, null), AbstractC71644y.c.f287155a);
    }

    @NotNull
    /* renamed from: t3 */
    public final InterfaceC5625s0<AbstractC71644y> m223584t3() {
        return this.priceSummaryUiState;
    }

    /* renamed from: u3 */
    public final void m223585u3(@NotNull FlightInfoSitePriceSummaryInputParams flightInfoSitePriceSummaryInputParams, @NotNull String tripType) {
        Intrinsics.checkNotNullParameter(flightInfoSitePriceSummaryInputParams, "flightInfoSitePriceSummaryInputParams");
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        this.tripType = tripType;
        m223590z3(flightInfoSitePriceSummaryInputParams);
    }

    /* renamed from: v3 */
    public final void m223586v3(FlightInfoSitePriceSummaryInputParams updatedInputs) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(updatedInputs, this, null), 3, null);
    }

    /* renamed from: w3 */
    public final Event m223587w3(FlightsClickStreamAnalyticsFragment flightsClickStreamAnalyticsFragment) {
        return new Event(flightsClickStreamAnalyticsFragment.getEvent().getEGAnalyticsTrackingFragment().m165598i(), null, flightsClickStreamAnalyticsFragment.getEvent().getEGAnalyticsTrackingFragment().m165597h(), flightsClickStreamAnalyticsFragment.getEvent().getEGAnalyticsTrackingFragment().m165599j(), null, 18, null);
    }

    /* renamed from: x3 */
    public final void m223588x3(List<FlightsStepperActionFragment.EgcsAnalytic> events, @NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        if (this.tripType == null || events == null) {
            return;
        }
        for (FlightsStepperActionFragment.EgcsAnalytic egcsAnalytic : events) {
            Event eventM223587w3 = m223587w3(egcsAnalytic.getFlightsClickStreamAnalyticsFragment());
            EnumC6749c enumC6749c = EnumC6749c.f35315e;
            String str = this.tripType;
            if (str == null) {
                Intrinsics.m123828w("tripType");
                str = null;
            }
            tracking.track(new StepProgressionSelected(eventM223587w3, new Experience("Product Details", "Product Details Flight " + str, enumC6749c)), egcsAnalytic.getFlightsClickStreamAnalyticsFragment().getPayload());
        }
    }

    /* renamed from: y3 */
    public final void m223589y3(@NotNull List<FlightsTriggerDialogOrSheetAction.EgcsAnalytic> events, @NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        if (this.tripType == null) {
            return;
        }
        for (FlightsTriggerDialogOrSheetAction.EgcsAnalytic egcsAnalytic : events) {
            zm0.Event event = new zm0.Event(egcsAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165598i(), null, egcsAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165597h(), egcsAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165599j(), null, 18, null);
            EnumC88002c enumC88002c = EnumC88002c.f364159e;
            String str = this.tripType;
            if (str == null) {
                Intrinsics.m123828w("tripType");
                str = null;
            }
            tracking.track(new SkipToCheckoutSelected(event, new zm0.Experience("Product Details", "Product Details Flight " + str, enumC88002c)), egcsAnalytic.getFlightsClickStreamAnalyticsFragment().getPayload());
        }
    }

    /* renamed from: z3 */
    public final void m223590z3(FlightInfoSitePriceSummaryInputParams flightInfoSitePriceSummaryInputParams) {
        this.flightInfoSitePriceSummaryInputParams.setValue(flightInfoSitePriceSummaryInputParams);
    }
}
