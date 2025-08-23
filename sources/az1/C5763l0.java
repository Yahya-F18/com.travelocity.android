package az1;

import android.content.Context;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import az1.C5763l0;
import bz1.C7273t;
import bz1.TCEButton;
import bz1.TCECalendarComponentData;
import bz1.TCEInputEstimatePayload;
import bz1.TCEMonth;
import bz1.TCEServerError;
import bz1.TCEStepIndicator;
import bz1.TCETextInputData;
import bz1.TripCostEstimatorData;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import cz1.C21007a;
import cz1.C21008b;
import du3.C23268a;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ld3.C43635d;
import ld3.EnumC43634c;
import md0.ContextInput;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import rz2.C66892f0;
import rz2.C66903q;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68178c;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vq1.C78233p;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;

/* compiled from: TripCostEstimator.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u000f\u001aE\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0007¢\u0006\u0004\b\f\u0010\r\u001a+\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aC\u0010\u0013\u001a\u00020\n2\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u00102\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a%\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001aY\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u00042\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n\u0018\u00010\b2\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n\u0018\u00010\b2\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n\u0018\u00010\bH\u0007¢\u0006\u0004\b\u001f\u0010 ¨\u0006'²\u0006\u000e\u0010!\u001a\u0004\u0018\u00010\u00028\nX\u008a\u0084\u0002²\u0006\f\u0010\"\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010#\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010$\u001a\u00020\t8\nX\u008a\u0084\u0002²\u0006\f\u0010%\u001a\u00020\t8\nX\u008a\u0084\u0002²\u0006\f\u0010&\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lbz1/i0;", "data", "", "isLoading", "Laz1/b1;", "viewModel", "Lkotlin/Function1;", "Lbz1/z;", "", "onGetEstimate", "k", "(Landroidx/compose/ui/Modifier;Lbz1/i0;ZLaz1/b1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "m", "(Laz1/b1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lkotlin/Function2;", "resultContent", "formContent", "i", "(Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;I)V", "Lld3/c;", "size", "Lkotlin/Pair;", "", "A", "(Lld3/c;)Lkotlin/Pair;", "isTablet", "getEstimateButton", "viewPackagesButton", "viewHotelsButton", "g", "(ZLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "tceData", "isLoadingResult", "isRefreshingResult", "temporalPayload", "payload", "buttonState", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: az1.l0 */
/* loaded from: classes18.dex */
public final class C5763l0 {

    /* compiled from: TripCostEstimator.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.tripcost.TripCostEstimatorKt$TripCostEstimator$1$1", m123675f = "TripCostEstimator.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: az1.l0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f30577d;

        /* renamed from: e */
        public final /* synthetic */ C5743b1 f30578e;

        /* renamed from: f */
        public final /* synthetic */ TripCostEstimatorData f30579f;

        /* renamed from: g */
        public final /* synthetic */ boolean f30580g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C5743b1 c5743b1, TripCostEstimatorData tripCostEstimatorData, boolean z14, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f30578e = c5743b1;
            this.f30579f = tripCostEstimatorData;
            this.f30580g = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f30578e, this.f30579f, this.f30580g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f30577d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f30578e.m26104K3(this.f30579f, this.f30580g);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripCostEstimator.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: az1.l0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C5743b1 f30581d;

        /* renamed from: e */
        public final /* synthetic */ Function1<TCEInputEstimatePayload, Unit> f30582e;

        /* JADX WARN: Multi-variable type inference failed */
        public b(C5743b1 c5743b1, Function1<? super TCEInputEstimatePayload, Unit> function1) {
            this.f30581d = c5743b1;
            this.f30582e = function1;
        }

        /* renamed from: a */
        public final void m26155a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1641841543, i14, -1, "com.eg.shareduicomponents.destination.tripcost.TripCostEstimator.<anonymous> (TripCostEstimator.kt:78)");
            }
            C5763l0.m26141m(this.f30581d, this.f30582e, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m26155a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripCostEstimator.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: az1.l0$c */
    public static final class c implements Function4<Modifier, Boolean, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripCostEstimatorData f30583d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f30584e;

        public c(TripCostEstimatorData tripCostEstimatorData, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f30583d = tripCostEstimatorData;
            this.f30584e = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m26156a(Modifier modifier, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(modifier, "modifier");
            if ((i14 & 6) == 0) {
                i15 = (interfaceC3048a.mo12268t(modifier) ? 4 : 2) | i14;
            } else {
                i15 = i14;
            }
            if ((i14 & 48) == 0) {
                i15 |= interfaceC3048a.mo12274v(z14) ? 32 : 16;
            }
            if ((i15 & 147) == 146 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(297934356, i15, -1, "com.eg.shareduicomponents.destination.tripcost.TripCostEstimatorContent.<anonymous>.<anonymous>.<anonymous> (TripCostEstimator.kt:118)");
            }
            C5742b0.m26063g(modifier, this.f30583d.getEstimatedResult(), C5763l0.m26146r(this.f30584e), z14, interfaceC3048a, (i15 & 14) | ((i15 << 6) & 7168), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, Boolean bool, InterfaceC3048a interfaceC3048a, Integer num) {
            m26156a(modifier, bool.booleanValue(), interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripCostEstimator.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: az1.l0$d */
    public static final class d implements Function4<Modifier, Boolean, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC74590v f30585d;

        /* renamed from: e */
        public final /* synthetic */ TripCostEstimatorData f30586e;

        /* renamed from: f */
        public final /* synthetic */ C5743b1 f30587f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<TCEInputEstimatePayload> f30588g;

        /* renamed from: h */
        public final /* synthetic */ Function1<TCEInputEstimatePayload, Unit> f30589h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<TCEInputEstimatePayload> f30590i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f30591j;

        /* renamed from: k */
        public final /* synthetic */ Context f30592k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f30593l;

        /* compiled from: TripCostEstimator.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: az1.l0$d$a */
        public static final class a implements Function3<Modifier, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ TripCostEstimatorData f30594d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC74590v f30595e;

            /* renamed from: f */
            public final /* synthetic */ C5743b1 f30596f;

            /* renamed from: g */
            public final /* synthetic */ Function1<TCEInputEstimatePayload, Unit> f30597g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC53449i1<TCEInputEstimatePayload> f30598h;

            /* renamed from: i */
            public final /* synthetic */ InterfaceC53426d3<Boolean> f30599i;

            /* JADX WARN: Multi-variable type inference failed */
            public a(TripCostEstimatorData tripCostEstimatorData, InterfaceC74590v interfaceC74590v, C5743b1 c5743b1, Function1<? super TCEInputEstimatePayload, Unit> function1, InterfaceC53449i1<TCEInputEstimatePayload> interfaceC53449i1, InterfaceC53426d3<Boolean> interfaceC53426d3) {
                this.f30594d = tripCostEstimatorData;
                this.f30595e = interfaceC74590v;
                this.f30596f = c5743b1;
                this.f30597g = function1;
                this.f30598h = interfaceC53449i1;
                this.f30599i = interfaceC53426d3;
            }

            /* renamed from: h */
            public static final Unit m26173h(InterfaceC74590v interfaceC74590v, TripCostEstimatorData tripCostEstimatorData, C5743b1 c5743b1, Function1 function1, InterfaceC53449i1 interfaceC53449i1) {
                C21008b.m61558d(interfaceC74590v, tripCostEstimatorData.getViewEstimateButton().getAnalytics());
                c5743b1.m26114t3();
                function1.invoke(C5763l0.m26148t(interfaceC53449i1));
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m26174g(Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(modifier, "modifier");
                if ((i14 & 6) == 0) {
                    i14 |= interfaceC3048a.mo12268t(modifier) ? 4 : 2;
                }
                if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1165135278, i14, -1, "com.eg.shareduicomponents.destination.tripcost.TripCostEstimatorContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TripCostEstimator.kt:203)");
                }
                Modifier modifierM15206a = C3519q2.m15206a(modifier, "tce_estimate_button");
                AbstractC82441k.Primary primary = new AbstractC82441k.Primary(EnumC82438h.f340253g);
                TCEButton viewEstimateButton = this.f30594d.getViewEstimateButton();
                boolean zM26150v = C5763l0.m26150v(this.f30599i);
                interfaceC3048a.mo12271u(-2108775929);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f30595e) | interfaceC3048a.mo12203Q(this.f30594d) | interfaceC3048a.mo12203Q(this.f30596f) | interfaceC3048a.mo12268t(this.f30597g) | interfaceC3048a.mo12268t(this.f30598h);
                final InterfaceC74590v interfaceC74590v = this.f30595e;
                final TripCostEstimatorData tripCostEstimatorData = this.f30594d;
                final C5743b1 c5743b1 = this.f30596f;
                final Function1<TCEInputEstimatePayload, Unit> function1 = this.f30597g;
                final InterfaceC53449i1<TCEInputEstimatePayload> interfaceC53449i1 = this.f30598h;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    Function0 function0 = new Function0() { // from class: az1.t0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C5763l0.d.a.m26173h(interfaceC74590v, tripCostEstimatorData, c5743b1, function1, interfaceC53449i1);
                        }
                    };
                    interfaceC3048a.mo12187I(function0);
                    objMo12199O = function0;
                }
                interfaceC3048a.mo12262r();
                C5776s.m26215r(modifierM15206a, primary, viewEstimateButton, zM26150v, (Function0) objMo12199O, interfaceC3048a, 48, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
                m26174g(modifier, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: TripCostEstimator.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: az1.l0$d$b */
        public static final class b implements Function3<Modifier, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ TripCostEstimatorData f30600d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC74590v f30601e;

            /* renamed from: f */
            public final /* synthetic */ Context f30602f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC53426d3<Boolean> f30603g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f30604h;

            public b(TripCostEstimatorData tripCostEstimatorData, InterfaceC74590v interfaceC74590v, Context context, InterfaceC53426d3<Boolean> interfaceC53426d3, InterfaceC53449i1<Boolean> interfaceC53449i1) {
                this.f30600d = tripCostEstimatorData;
                this.f30601e = interfaceC74590v;
                this.f30602f = context;
                this.f30603g = interfaceC53426d3;
                this.f30604h = interfaceC53449i1;
            }

            /* renamed from: h */
            public static final Unit m26176h(InterfaceC74590v interfaceC74590v, TripCostEstimatorData tripCostEstimatorData, Context context) {
                C21008b.m61564j(interfaceC74590v, tripCostEstimatorData.getViewPackageButton().getAnalytics());
                C21007a c21007a = C21007a.f72480a;
                TCEButton viewPackageButton = tripCostEstimatorData.getViewPackageButton();
                String actionUrl = viewPackageButton != null ? viewPackageButton.getActionUrl() : null;
                if (actionUrl == null) {
                    actionUrl = "";
                }
                C21007a.m61553b(c21007a, context, actionUrl, false, false, false, false, false, 124, null);
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m26177g(Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(modifier, "modifier");
                if ((i14 & 6) == 0) {
                    i14 |= interfaceC3048a.mo12268t(modifier) ? 4 : 2;
                }
                if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(634658899, i14, -1, "com.eg.shareduicomponents.destination.tripcost.TripCostEstimatorContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TripCostEstimator.kt:216)");
                }
                AbstractC82441k.Secondary secondary = new AbstractC82441k.Secondary(EnumC82438h.f340253g);
                TCEButton viewPackageButton = this.f30600d.getViewPackageButton();
                boolean z14 = (C5763l0.m26150v(this.f30603g) || C5763l0.m26146r(this.f30604h)) ? false : true;
                interfaceC3048a.mo12271u(-2108750237);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f30601e) | interfaceC3048a.mo12203Q(this.f30600d) | interfaceC3048a.mo12203Q(this.f30602f);
                final InterfaceC74590v interfaceC74590v = this.f30601e;
                final TripCostEstimatorData tripCostEstimatorData = this.f30600d;
                final Context context = this.f30602f;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: az1.u0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C5763l0.d.b.m26176h(interfaceC74590v, tripCostEstimatorData, context);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C5776s.m26215r(modifier, secondary, viewPackageButton, z14, (Function0) objMo12199O, interfaceC3048a, (i14 & 14) | 48, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
                m26177g(modifier, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: TripCostEstimator.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: az1.l0$d$c */
        public static final class c implements Function3<Modifier, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ TripCostEstimatorData f30605d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC74590v f30606e;

            /* renamed from: f */
            public final /* synthetic */ Context f30607f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC53426d3<Boolean> f30608g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f30609h;

            public c(TripCostEstimatorData tripCostEstimatorData, InterfaceC74590v interfaceC74590v, Context context, InterfaceC53426d3<Boolean> interfaceC53426d3, InterfaceC53449i1<Boolean> interfaceC53449i1) {
                this.f30605d = tripCostEstimatorData;
                this.f30606e = interfaceC74590v;
                this.f30607f = context;
                this.f30608g = interfaceC53426d3;
                this.f30609h = interfaceC53449i1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: h */
            public static final Unit m26179h(InterfaceC74590v interfaceC74590v, TripCostEstimatorData tripCostEstimatorData, Context context) {
                C21008b.m61564j(interfaceC74590v, tripCostEstimatorData.getViewHotelsButton().getAnalytics());
                C21007a c21007a = C21007a.f72480a;
                TCEButton viewHotelsButton = tripCostEstimatorData.getViewHotelsButton();
                String actionUrl = viewHotelsButton != null ? viewHotelsButton.getActionUrl() : null;
                if (actionUrl == null) {
                    actionUrl = "";
                }
                C21007a.m61553b(c21007a, context, actionUrl, false, false, false, false, false, 124, null);
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m26180g(Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(modifier, "modifier");
                if ((i14 & 6) == 0) {
                    i14 |= interfaceC3048a.mo12268t(modifier) ? 4 : 2;
                }
                if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1860514220, i14, -1, "com.eg.shareduicomponents.destination.tripcost.TripCostEstimatorContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TripCostEstimator.kt:227)");
                }
                AbstractC82441k.Secondary secondary = new AbstractC82441k.Secondary(EnumC82438h.f340253g);
                TCEButton viewHotelsButton = this.f30605d.getViewHotelsButton();
                boolean z14 = (C5763l0.m26150v(this.f30608g) || C5763l0.m26146r(this.f30609h)) ? false : true;
                interfaceC3048a.mo12271u(-2108724799);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f30606e) | interfaceC3048a.mo12203Q(this.f30605d) | interfaceC3048a.mo12203Q(this.f30607f);
                final InterfaceC74590v interfaceC74590v = this.f30606e;
                final TripCostEstimatorData tripCostEstimatorData = this.f30605d;
                final Context context = this.f30607f;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: az1.v0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C5763l0.d.c.m26179h(interfaceC74590v, tripCostEstimatorData, context);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C5776s.m26215r(modifier, secondary, viewHotelsButton, z14, (Function0) objMo12199O, interfaceC3048a, (i14 & 14) | 48, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
                m26180g(modifier, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public d(InterfaceC74590v interfaceC74590v, TripCostEstimatorData tripCostEstimatorData, C5743b1 c5743b1, InterfaceC53449i1<TCEInputEstimatePayload> interfaceC53449i1, Function1<? super TCEInputEstimatePayload, Unit> function1, InterfaceC53449i1<TCEInputEstimatePayload> interfaceC53449i12, InterfaceC53426d3<Boolean> interfaceC53426d3, Context context, InterfaceC53449i1<Boolean> interfaceC53449i13) {
            this.f30585d = interfaceC74590v;
            this.f30586e = tripCostEstimatorData;
            this.f30587f = c5743b1;
            this.f30588g = interfaceC53449i1;
            this.f30589h = function1;
            this.f30590i = interfaceC53449i12;
            this.f30591j = interfaceC53426d3;
            this.f30592k = context;
            this.f30593l = interfaceC53449i13;
        }

        /* renamed from: C */
        public static final Unit m26157C() {
            return Unit.f159932a;
        }

        /* renamed from: D */
        public static final Unit m26158D(C5743b1 c5743b1, TCEMonth tCEMonth) {
            c5743b1.m26107O3(tCEMonth);
            return Unit.f159932a;
        }

        /* renamed from: E */
        public static final Unit m26159E(InterfaceC74590v interfaceC74590v, TripCostEstimatorData tripCostEstimatorData, C5743b1 c5743b1, int i14) {
            TCEStepIndicator daysStepIndicator = tripCostEstimatorData.getDaysStepIndicator();
            C21008b.m61565k(interfaceC74590v, daysStepIndicator != null ? daysStepIndicator.getIncreaseAnalytics() : null);
            c5743b1.m26106M3(i14);
            return Unit.f159932a;
        }

        /* renamed from: v */
        public static final Unit m26167v(InterfaceC74590v interfaceC74590v, TripCostEstimatorData tripCostEstimatorData) {
            C21008b.m61560f(interfaceC74590v, tripCostEstimatorData.getAnalytics());
            return Unit.f159932a;
        }

        /* renamed from: w */
        public static final Unit m26168w(InterfaceC74590v interfaceC74590v, TripCostEstimatorData tripCostEstimatorData, C5743b1 c5743b1, int i14) {
            TCEStepIndicator travelersStepIndicator = tripCostEstimatorData.getTravelersStepIndicator();
            C21008b.m61565k(interfaceC74590v, travelersStepIndicator != null ? travelersStepIndicator.getIncreaseAnalytics() : null);
            c5743b1.m26112W3(i14);
            return Unit.f159932a;
        }

        /* renamed from: x */
        public static final Unit m26169x(InterfaceC74590v interfaceC74590v, TripCostEstimatorData tripCostEstimatorData, C5743b1 c5743b1, int i14) {
            TCEStepIndicator roomsStepIndicator = tripCostEstimatorData.getRoomsStepIndicator();
            C21008b.m61565k(interfaceC74590v, roomsStepIndicator != null ? roomsStepIndicator.getIncreaseAnalytics() : null);
            c5743b1.m26109R3(i14);
            return Unit.f159932a;
        }

        /* renamed from: y */
        public static final Unit m26170y(InterfaceC74590v interfaceC74590v, TripCostEstimatorData tripCostEstimatorData, C5743b1 c5743b1) {
            C21008b.m61566l(interfaceC74590v, tripCostEstimatorData.getSrcTypeAhead().getAnalyticsPayload());
            c5743b1.m26103J3();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, Boolean bool, InterfaceC3048a interfaceC3048a, Integer num) {
            m26171r(modifier, bool.booleanValue(), interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m26171r(Modifier modifier, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            TripCostEstimatorData tripCostEstimatorData;
            InterfaceC74590v interfaceC74590v;
            InterfaceC76973a interfaceC76973aM241308e;
            Context context;
            InterfaceC53449i1<Boolean> interfaceC53449i1;
            InterfaceC76973a interfaceC76973aM241308e2;
            Intrinsics.checkNotNullParameter(modifier, "modifier");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(modifier) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i14 & 48) == 0) {
                i15 |= interfaceC3048a.mo12274v(z14) ? 32 : 16;
            }
            int i16 = i15;
            if ((i16 & 147) == 146 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(144161301, i16, -1, "com.eg.shareduicomponents.destination.tripcost.TripCostEstimatorContent.<anonymous>.<anonymous>.<anonymous> (TripCostEstimator.kt:126)");
            }
            Modifier modifierM6778d = C1882e.m6778d(modifier, C18516a.f60310a.m47206S3(interfaceC3048a, C18516a.f60311b), null, 2, null);
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(modifierM6778d, c18518c.m48144E5(interfaceC3048a, i17));
            interfaceC3048a.mo12271u(-271765608);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f30585d) | interfaceC3048a.mo12203Q(this.f30586e);
            final InterfaceC74590v interfaceC74590v2 = this.f30585d;
            final TripCostEstimatorData tripCostEstimatorData2 = this.f30586e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: az1.m0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C5763l0.d.m26167v(interfaceC74590v2, tripCostEstimatorData2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM245735z = C78233p.m245735z(modifierM7348k, "TCE Module Presented", null, true, false, false, null, (Function0) objMo12199O, 58, null);
            final TripCostEstimatorData tripCostEstimatorData3 = this.f30586e;
            final InterfaceC74590v interfaceC74590v3 = this.f30585d;
            final C5743b1 c5743b1 = this.f30587f;
            InterfaceC53449i1<TCEInputEstimatePayload> interfaceC53449i12 = this.f30588g;
            Function1<TCEInputEstimatePayload, Unit> function1 = this.f30589h;
            InterfaceC53449i1<TCEInputEstimatePayload> interfaceC53449i13 = this.f30590i;
            InterfaceC53426d3<Boolean> interfaceC53426d3 = this.f30591j;
            Context context2 = this.f30592k;
            InterfaceC53449i1<Boolean> interfaceC53449i14 = this.f30593l;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM245735z);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C5776s.m26222y(tripCostEstimatorData3.getEstimatedResult(), tripCostEstimatorData3.getHeading(), tripCostEstimatorData3.getSubheading(), interfaceC3048a, 0);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion2, 0.0f, 0.0f, 0.0f, c18518c.m48112A5(interfaceC3048a, i17), 7, null), "tce_source_input_field");
            TCETextInputData textInput = tripCostEstimatorData3.getSrcTypeAhead().getTextInput();
            String sourceLabel = C5763l0.m26147s(interfaceC53449i12).getSourceLabel();
            String sourceId = C5763l0.m26147s(interfaceC53449i12).getSearchParams().getSourceId();
            boolean z15 = !(sourceId == null || sourceId.length() == 0);
            interfaceC3048a.mo12271u(202098140);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(interfaceC74590v3) | interfaceC3048a.mo12203Q(tripCostEstimatorData3) | interfaceC3048a.mo12203Q(c5743b1);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: az1.n0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C5763l0.d.m26170y(interfaceC74590v3, tripCostEstimatorData3, c5743b1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C5776s.m26188H(modifierM15206a, z15, textInput, sourceLabel, false, (Function0) objMo12199O2, interfaceC3048a, 0, 16);
            Modifier modifierM15206a2 = C3519q2.m15206a(C1998d1.m7352o(companion2, 0.0f, 0.0f, 0.0f, c18518c.m48112A5(interfaceC3048a, i17), 7, null), "tce_destination_input_field");
            TCETextInputData textInput2 = tripCostEstimatorData3.getDestTypeAhead().getTextInput();
            String destinationLabel = C5763l0.m26147s(interfaceC53449i12).getDestinationLabel();
            interfaceC3048a.mo12271u(202116550);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O3 == companion3.m12453a()) {
                objMo12199O3 = new Function0() { // from class: az1.o0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C5763l0.d.m26157C();
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            C5776s.m26188H(modifierM15206a2, false, textInput2, destinationLabel, false, (Function0) objMo12199O3, interfaceC3048a, 196608, 18);
            Modifier modifierM15206a3 = C3519q2.m15206a(C1998d1.m7352o(companion2, 0.0f, 0.0f, 0.0f, c18518c.m48112A5(interfaceC3048a, i17), 7, null), "tce_calendar_entrypoint_input");
            TCECalendarComponentData calendarComponentData = tripCostEstimatorData3.getCalendarComponentData();
            TCEMonth month = C5763l0.m26147s(interfaceC53449i12).getSearchParams().getMonth();
            interfaceC3048a.mo12271u(202129568);
            boolean zMo12203Q3 = interfaceC3048a.mo12203Q(c5743b1);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12203Q3 || objMo12199O4 == companion3.m12453a()) {
                objMo12199O4 = new Function1() { // from class: az1.p0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C5763l0.d.m26158D(c5743b1, (TCEMonth) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            C7273t.m30648n(modifierM15206a3, calendarComponentData, month, (Function1) objMo12199O4, interfaceC3048a, 0, 0);
            Modifier modifierM15206a4 = C3519q2.m15206a(companion2, "tce_days_step");
            TCEStepIndicator daysStepIndicator = tripCostEstimatorData3.getDaysStepIndicator();
            int days = C5763l0.m26147s(interfaceC53449i12).getSearchParams().getDays();
            interfaceC3048a.mo12271u(202142552);
            boolean zMo12203Q4 = interfaceC3048a.mo12203Q(interfaceC74590v3) | interfaceC3048a.mo12203Q(tripCostEstimatorData3) | interfaceC3048a.mo12203Q(c5743b1);
            Object objMo12199O5 = interfaceC3048a.mo12199O();
            if (zMo12203Q4 || objMo12199O5 == companion3.m12453a()) {
                objMo12199O5 = new Function1() { // from class: az1.q0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C5763l0.d.m26159E(interfaceC74590v3, tripCostEstimatorData3, c5743b1, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O5);
            }
            interfaceC3048a.mo12262r();
            C5776s.m26185E(modifierM15206a4, daysStepIndicator, days, (Function1) objMo12199O5, interfaceC3048a, 6, 0);
            Modifier modifierM15206a5 = C3519q2.m15206a(companion2, "tce_traveler_step");
            TCEStepIndicator travelersStepIndicator = tripCostEstimatorData3.getTravelersStepIndicator();
            int travelers = C5763l0.m26147s(interfaceC53449i12).getSearchParams().getTravelers();
            interfaceC3048a.mo12271u(202159724);
            boolean zMo12203Q5 = interfaceC3048a.mo12203Q(interfaceC74590v3) | interfaceC3048a.mo12203Q(tripCostEstimatorData3) | interfaceC3048a.mo12203Q(c5743b1);
            Object objMo12199O6 = interfaceC3048a.mo12199O();
            if (zMo12203Q5 || objMo12199O6 == companion3.m12453a()) {
                objMo12199O6 = new Function1() { // from class: az1.r0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C5763l0.d.m26168w(interfaceC74590v3, tripCostEstimatorData3, c5743b1, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O6);
            }
            interfaceC3048a.mo12262r();
            C5776s.m26185E(modifierM15206a5, travelersStepIndicator, travelers, (Function1) objMo12199O6, interfaceC3048a, 6, 0);
            Modifier modifierM15206a6 = C3519q2.m15206a(C1998d1.m7352o(companion2, 0.0f, 0.0f, 0.0f, c18518c.m48128C5(interfaceC3048a, i17), 7, null), "tce_rooms_step");
            TCEStepIndicator roomsStepIndicator = tripCostEstimatorData3.getRoomsStepIndicator();
            int rooms = C5763l0.m26147s(interfaceC53449i12).getSearchParams().getRooms();
            interfaceC3048a.mo12271u(202179452);
            boolean zMo12203Q6 = interfaceC3048a.mo12203Q(interfaceC74590v3) | interfaceC3048a.mo12203Q(tripCostEstimatorData3) | interfaceC3048a.mo12203Q(c5743b1);
            Object objMo12199O7 = interfaceC3048a.mo12199O();
            if (zMo12203Q6 || objMo12199O7 == companion3.m12453a()) {
                objMo12199O7 = new Function1() { // from class: az1.s0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C5763l0.d.m26169x(interfaceC74590v3, tripCostEstimatorData3, c5743b1, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O7);
            }
            interfaceC3048a.mo12262r();
            C5776s.m26185E(modifierM15206a6, roomsStepIndicator, rooms, (Function1) objMo12199O7, interfaceC3048a, 0, 0);
            interfaceC3048a.mo12271u(202191287);
            if (tripCostEstimatorData3.getViewEstimateButton() != null) {
                tripCostEstimatorData = tripCostEstimatorData3;
                interfaceC74590v = interfaceC74590v3;
                interfaceC76973aM241308e = C76975c.m241308e(-1165135278, true, new a(tripCostEstimatorData, interfaceC74590v, c5743b1, function1, interfaceC53449i13, interfaceC53426d3), interfaceC3048a, 54);
            } else {
                tripCostEstimatorData = tripCostEstimatorData3;
                interfaceC74590v = interfaceC74590v3;
                interfaceC76973aM241308e = null;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(202218095);
            if (tripCostEstimatorData.getViewPackageButton() != null) {
                context = context2;
                interfaceC53449i1 = interfaceC53449i14;
                interfaceC76973aM241308e2 = C76975c.m241308e(634658899, true, new b(tripCostEstimatorData, interfaceC74590v, context, interfaceC53426d3, interfaceC53449i1), interfaceC3048a, 54);
            } else {
                context = context2;
                interfaceC53449i1 = interfaceC53449i14;
                interfaceC76973aM241308e2 = null;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(202243595);
            InterfaceC76973a interfaceC76973aM241308e3 = tripCostEstimatorData.getViewHotelsButton() != null ? C76975c.m241308e(-1860514220, true, new c(tripCostEstimatorData, interfaceC74590v, context, interfaceC53426d3, interfaceC53449i1), interfaceC3048a, 54) : null;
            interfaceC3048a.mo12262r();
            C5763l0.m26135g(z14, interfaceC76973aM241308e, interfaceC76973aM241308e2, interfaceC76973aM241308e3, interfaceC3048a, (i16 >> 3) & 14);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: TripCostEstimator.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: az1.l0$e */
    public /* synthetic */ class e {

        /* renamed from: a */
        public static final /* synthetic */ int[] f30610a;

        static {
            int[] iArr = new int[EnumC43634c.values().length];
            try {
                iArr[EnumC43634c.f174740f.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC43634c.f174741g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC43634c.f174742h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f30610a = iArr;
        }
    }

    /* renamed from: A */
    public static final Pair<Float, Float> m26128A(EnumC43634c enumC43634c) {
        Float fValueOf = Float.valueOf(0.5f);
        int i14 = e.f30610a[enumC43634c.ordinal()];
        if (i14 == 1) {
            return TuplesKt.m122991a(fValueOf, fValueOf);
        }
        if (i14 == 2) {
            return TuplesKt.m122991a(Float.valueOf(0.4f), Float.valueOf(0.6f));
        }
        if (i14 != 3) {
            return null;
        }
        return TuplesKt.m122991a(Float.valueOf(0.3f), Float.valueOf(0.7f));
    }

    /* renamed from: g */
    public static final void m26135g(final boolean z14, final Function3<? super Modifier, ? super InterfaceC3048a, ? super Integer, Unit> function3, final Function3<? super Modifier, ? super InterfaceC3048a, ? super Integer, Unit> function32, final Function3<? super Modifier, ? super InterfaceC3048a, ? super Integer, Unit> function33, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1953914051);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function32) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function33) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1953914051, i15, -1, "com.eg.shareduicomponents.destination.tripcost.CTASection (TripCostEstimator.kt:297)");
            }
            List listM123532s = C41063f.m123532s(function3, function32, function33);
            boolean z15 = listM123532s.size() == 1;
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(1989230866);
                Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
                C2008g c2008g = C2008g.f10113a;
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(z15 ? c2008g.m7426g() : c2008g.m7424e(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                interfaceC3048aMo12172C.mo12271u(1665570881);
                int i16 = 0;
                for (Object obj : listM123532s) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        C41063f.m123537x();
                    }
                    ((Function3) obj).invoke((z15 && i16 == 0) ? C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null) : Modifier.INSTANCE, interfaceC3048aMo12172C, 0);
                    i16 = i17;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1989669392);
                Iterator it = listM123532s.iterator();
                while (it.hasNext()) {
                    ((Function3) it.next()).invoke(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), interfaceC3048aMo12172C, 6);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: az1.k0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C5763l0.m26136h(z14, function3, function32, function33, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m26136h(boolean z14, Function3 function3, Function3 function32, Function3 function33, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m26135g(z14, function3, function32, function33, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m26137i(@NotNull final Function4<? super Modifier, ? super Boolean, ? super InterfaceC3048a, ? super Integer, Unit> resultContent, @NotNull final Function4<? super Modifier, ? super Boolean, ? super InterfaceC3048a, ? super Integer, Unit> formContent, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(resultContent, "resultContent");
        Intrinsics.checkNotNullParameter(formContent, "formContent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1444795869);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(resultContent) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(formContent) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1444795869, i15, -1, "com.eg.shareduicomponents.destination.tripcost.TCEResponsiveContent (TripCostEstimator.kt:262)");
            }
            Pair<Float, Float> pairM26128A = m26128A(C43635d.m137068a(interfaceC3048aMo12172C, 0));
            if (pairM26128A == null) {
                interfaceC3048aMo12172C.mo12271u(-359873055);
                Modifier.Companion companion = Modifier.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
                InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2044s c2044s = C2044s.f10280a;
                Boolean bool = Boolean.FALSE;
                resultContent.invoke(companion, bool, interfaceC3048aMo12172C, Integer.valueOf(((i15 << 6) & 896) | 54));
                formContent.invoke(companion, bool, interfaceC3048aMo12172C, Integer.valueOf(((i15 << 3) & 896) | 54));
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-359747412);
                float fFloatValue = pairM26128A.m122967a().floatValue();
                float fFloatValue2 = pairM26128A.m122968b().floatValue();
                Modifier.Companion companion3 = Modifier.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion3);
                InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, companion3, fFloatValue, false, 2, null);
                Boolean bool2 = Boolean.TRUE;
                resultContent.invoke(modifierM7538e, bool2, interfaceC3048aMo12172C, Integer.valueOf(((i15 << 6) & 896) | 48));
                formContent.invoke(InterfaceC2035o1.m7538e(c2038p1, companion3, fFloatValue2, false, 2, null), bool2, interfaceC3048aMo12172C, Integer.valueOf(((i15 << 3) & 896) | 48));
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: az1.j0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5763l0.m26138j(resultContent, formContent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m26138j(Function4 function4, Function4 function42, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m26137i(function4, function42, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m26139k(Modifier modifier, @NotNull final TripCostEstimatorData data, final boolean z14, @NotNull C5743b1 c5743b1, @NotNull final Function1<? super TCEInputEstimatePayload, Unit> onGetEstimate, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        Modifier modifier3;
        final C5743b1 viewModel = c5743b1;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onGetEstimate, "onGetEstimate");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1469965800);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onGetEstimate) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1469965800, i16, -1, "com.eg.shareduicomponents.destination.tripcost.TripCostEstimator (TripCostEstimator.kt:57)");
            }
            boolean z15 = false;
            ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048aMo12172C, 0);
            Boolean boolValueOf = Boolean.valueOf(z14);
            interfaceC3048aMo12172C.mo12271u(778223852);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(viewModel) | interfaceC3048aMo12172C.mo12203Q(data);
            if ((i16 & 896) == 256) {
                z15 = true;
            }
            boolean z16 = z15 | zMo12203Q;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(viewModel, data, z14, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167426f(data, boolValueOf, (Function2) objMo12199O, interfaceC3048aMo12172C, (i16 >> 3) & WebSocketProtocol.PAYLOAD_SHORT);
            C5776s.m26195O(C3519q2.m15206a(Modifier.INSTANCE, "tce_source_typeahead"), contextInputM209675E, data.getSrcTypeAhead(), c5743b1, interfaceC3048aMo12172C, (i16 & 7168) | 6, 0);
            viewModel = c5743b1;
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(-1641841543, true, new b(viewModel, onGetEstimate), interfaceC3048aMo12172C, 54), 2, null), null, null, null, EnumC68178c.f272728e, false, false, 110, null), C3519q2.m15206a(modifier3, "tce_destination_container"), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 4);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final Modifier modifier4 = modifier3;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: az1.f0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5763l0.m26140l(modifier4, data, z14, viewModel, onGetEstimate, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m26140l(Modifier modifier, TripCostEstimatorData tripCostEstimatorData, boolean z14, C5743b1 c5743b1, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m26139k(modifier, tripCostEstimatorData, z14, c5743b1, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m26141m(@NotNull final C5743b1 viewModel, @NotNull Function1<? super TCEInputEstimatePayload, Unit> onGetEstimate, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC53449i1<Boolean> interfaceC53449i1;
        final C5743b1 c5743b1;
        final Function1<? super TCEInputEstimatePayload, Unit> function1;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onGetEstimate, "onGetEstimate");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1431596434);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onGetEstimate) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c5743b1 = viewModel;
            function1 = onGetEstimate;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1431596434, i15, -1, "com.eg.shareduicomponents.destination.tripcost.TripCostEstimatorContent (TripCostEstimator.kt:93)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            InterfaceC53449i1<TripCostEstimatorData> interfaceC53449i1M26118x3 = viewModel.m26118x3();
            final InterfaceC53449i1<Boolean> interfaceC53449i1M26097D3 = viewModel.m26097D3();
            final InterfaceC53449i1<Boolean> interfaceC53449i1M26098E3 = viewModel.m26098E3();
            final InterfaceC53449i1<TCEInputEstimatePayload> interfaceC53449i1M26119y3 = viewModel.m26119y3();
            final InterfaceC53449i1<TCEInputEstimatePayload> interfaceC53449i1M26115u3 = viewModel.m26115u3();
            interfaceC3048aMo12172C.mo12271u(829045528);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                interfaceC53449i1 = interfaceC53449i1M26097D3;
                objMo12199O = C53493s2.m167617d(new Function0() { // from class: az1.g0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(C5763l0.m26149u(viewModel, interfaceC53449i1M26097D3, interfaceC53449i1M26098E3, interfaceC53449i1M26115u3, interfaceC53449i1M26119y3));
                    }
                });
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            } else {
                interfaceC53449i1 = interfaceC53449i1M26097D3;
            }
            InterfaceC53426d3 interfaceC53426d3 = (InterfaceC53426d3) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            TripCostEstimatorData tripCostEstimatorDataM26144p = m26144p(interfaceC53449i1M26118x3);
            if (tripCostEstimatorDataM26144p == null) {
                c5743b1 = viewModel;
                function1 = onGetEstimate;
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                Modifier.Companion companion2 = Modifier.INSTANCE;
                Modifier modifierM6778d = C1882e.m6778d(companion2, C18516a.f60310a.m46891G0(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null);
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6778d);
                InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
                C2024l c2024l = C2024l.f10204a;
                InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(297934356, true, new c(tripCostEstimatorDataM26144p, interfaceC53449i1M26098E3), interfaceC3048aMo12172C, 54);
                d dVar = new d(tracking, tripCostEstimatorDataM26144p, viewModel, interfaceC53449i1M26119y3, onGetEstimate, interfaceC53449i1M26115u3, interfaceC53426d3, context, interfaceC53449i1M26098E3);
                c5743b1 = viewModel;
                function1 = onGetEstimate;
                m26137i(interfaceC76973aM241308e, C76975c.m241308e(144161301, true, dVar, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 54);
                C5776s.m26193M(c2024l.mo7509j(companion2), m26145q(interfaceC53449i1), interfaceC3048aMo12172C, 0, 0);
                Modifier modifierMo7509j = c2024l.mo7509j(companion2);
                TCEServerError serverError = tripCostEstimatorDataM26144p.getServerError();
                interfaceC3048aMo12172C.mo12271u(-1424011778);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c5743b1);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: az1.h0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C5763l0.m26142n(c5743b1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                Function0 function0 = (Function0) objMo12199O2;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C5776s.m26181A(modifierMo7509j, serverError, function0, interfaceC3048a2, 0, 0);
                interfaceC3048a2.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: az1.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5763l0.m26143o(c5743b1, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m26142n(C5743b1 c5743b1) {
        c5743b1.m26101H3();
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m26143o(C5743b1 c5743b1, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m26141m(c5743b1, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final TripCostEstimatorData m26144p(InterfaceC53449i1<TripCostEstimatorData> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: q */
    public static final boolean m26145q(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: r */
    public static final boolean m26146r(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: s */
    public static final TCEInputEstimatePayload m26147s(InterfaceC53449i1<TCEInputEstimatePayload> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: t */
    public static final TCEInputEstimatePayload m26148t(InterfaceC53449i1<TCEInputEstimatePayload> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: u */
    public static final boolean m26149u(C5743b1 c5743b1, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, InterfaceC53449i1 interfaceC53449i14) {
        return c5743b1.m26113Y3(m26145q(interfaceC53449i1) || m26146r(interfaceC53449i12), m26148t(interfaceC53449i13), m26147s(interfaceC53449i14));
    }

    /* renamed from: v */
    public static final boolean m26150v(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }
}
