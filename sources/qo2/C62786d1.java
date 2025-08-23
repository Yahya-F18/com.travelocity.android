package qo2;

import android.view.View;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bp2.DatePickerData;
import c10.FlightSearchFormFragment;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18448p;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.p063eg.shareduicomponents.searchtools.forms.flights.model.FullScreenMode;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.RegionNames;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4;
import du3.C23268a;
import ep2.C25398c;
import j10.EGDSOpenDatePickerActionFragment;
import java.util.List;
import kotlin.AbstractC27767l2;
import kotlin.C27721a0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C85857x;
import kotlin.C90450v;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.InterfaceC73805a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.ranges.IntRange;
import kotlin.reflect.KFunction;
import kp2.C41469a0;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.FlightSearchCriteriaInput;
import md0.kl0;
import md0.ud1;
import md0.zl2;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import okhttp3.internal.p482ws.WebSocketProtocol;
import p659v1.C77036u;
import p659v1.InterfaceC77038w;
import p689w1.C78665b;
import p689w1.EnumC78664a;
import p692w4.AbstractC78835a;
import p760y0.SnapshotStateList;
import p760y0.SnapshotStateMap;
import q10.EGDSBasicCheckBoxFragment;
import q10.EGDSBasicTravelerSelectorFragment;
import q10.EgdsSearchFormTravelersField;
import qo2.AbstractC62778b;
import qr1.C62959d;
import qr1.C62963h;
import ro2.C65767a;
import ro2.C65777k;
import ro2.EnumC65778l;
import ro2.FlightSearchFormPaddings;
import ro2.FullScreenComponentConfig;
import ro2.LegState;
import ro2.SoftPackagesState;
import rz2.C66892f0;
import sb3.Option;
import so2.C69509e;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.AbstractC74583o;
import tz2.InterfaceC74589u;
import uo2.C76118a;
import xv3.InterfaceC84103o0;
import yp2.C85881j;

/* compiled from: FlightSearchForm.kt */
@Metadata(m122959d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aµ\u0001\u0010\u001b\u001a\u00020\u00192\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\r\u001a\u00020\u00062\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00062\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0017H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a[\u0010\"\u001a\u00020\u00192\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010!\u001a\u00020\u001f2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0017H\u0001¢\u0006\u0004\b\"\u0010#\u001a+\u0010$\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001d2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0017H\u0003¢\u0006\u0004\b$\u0010%\u001aÁ\u0001\u00103\u001a\u00020\u00192\u0012\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0'0&2\u0006\u0010 \u001a\u00020\u001f2\u0010\b\u0002\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060*2\u0016\b\u0002\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020,\u0018\u00010\n0*2\u0010\b\u0002\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060*2\u0010\b\u0002\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060*2\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040*2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u00190\u00172\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u0019012\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0017H\u0001¢\u0006\u0004\b3\u00104\u001a+\u00105\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001d2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0017H\u0003¢\u0006\u0004\b5\u0010%\u001a+\u00106\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001d2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0017H\u0003¢\u0006\u0004\b6\u0010%\u001a+\u00107\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001d2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0017H\u0003¢\u0006\u0004\b7\u0010%\u001a+\u00108\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001d2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0017H\u0003¢\u0006\u0004\b8\u0010%\u001au\u0010C\u001a\u00020\u00192\u0006\u0010:\u001a\u0002092\b\u0010<\u001a\u0004\u0018\u00010;2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020\u00190\u00172\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u0019012\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u0019012\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u0019012\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\u0006\u0010\u001e\u001a\u00020\u001dH\u0003¢\u0006\u0004\bC\u0010D\u001a;\u0010H\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020E2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00172\u0006\u0010G\u001a\u00020FH\u0003¢\u0006\u0004\bH\u0010I\u001a;\u0010M\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010K\u001a\u00020J2\u0006\u0010L\u001a\u00020\u00062\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0017H\u0002¢\u0006\u0004\bM\u0010N¨\u0006Q²\u0006\f\u0010P\u001a\u00020O8\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lcom/eg/shareduicomponents/searchtools/forms/flights/model/FullScreenMode;", "fullScreenMode", "Lmd0/uy0;", "flightSearchCriteria", "", "queryReadOnlyTravelers", "queryIncludeFlightType", "queryIncludeCabinClass", "", "Lro2/b;", "features", "isScrollable", "Ln0/i1;", "resetForm", "Lro2/e;", "formPaddings", "Ltz2/u;", "telemetryProvider", "Lmd0/zl2;", "pageLocation", "warmStart", "Lkotlin/Function1;", "Lqo2/b;", "", "formAction", "j0", "(Landroidx/compose/ui/Modifier;Lcom/eg/shareduicomponents/searchtools/forms/flights/model/FullScreenMode;Lmd0/uy0;ZZZLjava/util/List;ZLn0/i1;Lro2/e;Ltz2/u;Lmd0/zl2;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "Lso2/e;", "viewModel", "Landroidx/compose/foundation/layout/f1;", "contentPaddingValues", "searchButtonPaddingValues", "t0", "(Landroidx/compose/ui/Modifier;Lso2/e;Lcom/eg/shareduicomponents/searchtools/forms/flights/model/FullScreenMode;ZLandroidx/compose/foundation/layout/f1;Landroidx/compose/foundation/layout/f1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "C0", "(Lso2/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Ln0/d3;", "Luz2/d;", "La10/a$b;", "state", "Lma/w0;", "fixedTravelers", "", "includeFlightType", "includeCabinClass", "Lc10/a;", "addFlightTypeFragment", "Lkotlin/Function0;", "changeFirstLaunch", "A0", "(Ln0/d3;Landroidx/compose/foundation/layout/f1;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "p0", "M0", "c1", "V0", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lro2/j;", "legState", "Lro2/g;", "onNewConfig", "onTypeaheadClick", "onDatePickerClick", "onSwapClick", "showErrorMessage", "b0", "(ILro2/j;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ln0/i1;Lso2/e;Landroidx/compose/runtime/a;I)V", "Lro2/n;", "Ll2/h;", "verticalPadding", "j1", "(Lso2/e;Lro2/n;Lkotlin/jvm/functions/Function1;FLandroidx/compose/runtime/a;I)V", "Lfp2/l2;", "action", "isSmallScreen", "n1", "(Lso2/e;Lfp2/l2;ZLkotlin/jvm/functions/Function1;)V", "Lqo2/f1;", "fullScreenComponentState", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qo2.d1 */
/* loaded from: classes2.dex */
public final class C62786d1 {

    /* compiled from: FlightSearchForm.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.flights.FlightSearchFormKt$FlightSearchForm$1$1", m123675f = "FlightSearchForm.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: qo2.d1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f250464d;

        /* renamed from: e */
        public final /* synthetic */ C69509e f250465e;

        /* renamed from: f */
        public final /* synthetic */ FlightSearchCriteriaInput f250466f;

        /* renamed from: g */
        public final /* synthetic */ List<String> f250467g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C69509e c69509e, FlightSearchCriteriaInput flightSearchCriteriaInput, List<String> list, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f250465e = c69509e;
            this.f250466f = flightSearchCriteriaInput;
            this.f250467g = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f250465e, this.f250466f, this.f250467g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f250464d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f250465e.m217082P4(this.f250466f, this.f250467g)) {
                this.f250465e.m217124z4();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightSearchForm.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.flights.FlightSearchFormKt$FlightSearchForm$2$1", m123675f = "FlightSearchForm.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: qo2.d1$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f250468d;

        /* renamed from: e */
        public final /* synthetic */ C69509e f250469e;

        /* renamed from: f */
        public final /* synthetic */ zl2 f250470f;

        /* renamed from: g */
        public final /* synthetic */ boolean f250471g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C69509e c69509e, zl2 zl2Var, boolean z14, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f250469e = c69509e;
            this.f250470f = zl2Var;
            this.f250471g = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f250469e, this.f250470f, this.f250471g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f250468d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f250469e.m217073L3().setValue(this.f250470f);
            this.f250469e.m217089T3().setValue(Boxing.m123669a(this.f250471g));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightSearchForm.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qo2.d1$c */
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<FlightSearchFormFragment, Unit> {
        public c(Object obj) {
            super(1, obj, C69509e.class, "addFlightTypeFragment", "addFlightTypeFragment(Lcom/bex/graphqlmodels/spinner/searchTools/forms/flights/fragment/FlightSearchFormFragment;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlightSearchFormFragment flightSearchFormFragment) {
            m195681r(flightSearchFormFragment);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m195681r(FlightSearchFormFragment p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            ((C69509e) this.receiver).m217114s3(p04);
        }
    }

    /* compiled from: FlightSearchForm.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qo2.d1$d */
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function1<FlightSearchFormFragment, Unit> {
        public d(Object obj) {
            super(1, obj, C69509e.class, "addFlightTypeFragment", "addFlightTypeFragment(Lcom/bex/graphqlmodels/spinner/searchTools/forms/flights/fragment/FlightSearchFormFragment;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlightSearchFormFragment flightSearchFormFragment) {
            m195682r(flightSearchFormFragment);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m195682r(FlightSearchFormFragment p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            ((C69509e) this.receiver).m217114s3(p04);
        }
    }

    /* compiled from: FlightSearchForm.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qo2.d1$e */
    public /* synthetic */ class e {

        /* renamed from: a */
        public static final /* synthetic */ int[] f250472a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f250473b;

        static {
            int[] iArr = new int[EnumC62792f1.values().length];
            try {
                iArr[EnumC62792f1.f250483d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC62792f1.f250484e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC62792f1.f250485f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f250472a = iArr;
            int[] iArr2 = new int[ud1.values().length];
            try {
                iArr2[ud1.f202150h.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ud1.f202151i.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ud1.f202149g.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            f250473b = iArr2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x036e  */
    /* renamed from: A0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m195564A0(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<a10.FlightSearchFormQuery.Data>> r24, @org.jetbrains.annotations.NotNull final androidx.compose.foundation.layout.InterfaceC2006f1 r25, ma.AbstractC46506w0<java.lang.Boolean> r26, ma.AbstractC46506w0<? extends java.util.List<java.lang.String>> r27, ma.AbstractC46506w0<java.lang.Boolean> r28, ma.AbstractC46506w0<java.lang.Boolean> r29, ma.AbstractC46506w0<md0.FlightSearchCriteriaInput> r30, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super c10.FlightSearchFormFragment, kotlin.Unit> r31, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r32, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super qo2.AbstractC62778b, kotlin.Unit> r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 912
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qo2.C62786d1.m195564A0(n0.d3, androidx.compose.foundation.layout.f1, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: B0 */
    public static final Unit m195566B0(InterfaceC53426d3 interfaceC53426d3, InterfaceC2006f1 interfaceC2006f1, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, Function1 function1, Function0 function0, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m195564A0(interfaceC53426d3, interfaceC2006f1, abstractC46506w0, abstractC46506w02, abstractC46506w03, abstractC46506w04, abstractC46506w05, function1, function0, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: C0 */
    public static final void m195568C0(final C69509e c69509e, final Function1<? super AbstractC62778b, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1911477644);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(c69509e) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1911477644, i15, -1, "com.eg.shareduicomponents.searchtools.forms.flights.FullScreenComponent (FlightSearchForm.kt:272)");
            }
            int i16 = e.f250472a[c69509e.m217057D3().getValue().ordinal()];
            if (i16 == 1) {
                interfaceC3048aMo12172C.mo12271u(1402572651);
                final boolean zM238297j = C76118a.m238297j(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12271u(45247902);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c69509e) | interfaceC3048aMo12172C.mo12274v(zM238297j) | ((i15 & 112) == 32);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: qo2.h
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C62786d1.m195570D0(c69509e, zM238297j, function1, (AbstractC27767l2) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C27721a0.m82643o(null, (Function1) objMo12199O, c69509e.m217087S3(C66892f0.m209675E(interfaceC3048aMo12172C, 0)), false, false, c69509e.m217073L3().getValue(), interfaceC3048aMo12172C, 0, 25);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            } else if (i16 == 2) {
                interfaceC3048aMo12172C.mo12271u(1403167324);
                EGDSOpenDatePickerActionFragment.DatePicker datePickerM217078N4 = c69509e.m217078N4();
                if (datePickerM217078N4 != null) {
                    DatePickerData datePickerData = new DatePickerData(datePickerM217078N4, null, null, 6, null);
                    interfaceC3048aMo12172C.mo12271u(1617411530);
                    boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(c69509e);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function0() { // from class: qo2.i
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C62786d1.m195572E0(c69509e);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    Function0 function0 = (Function0) objMo12199O2;
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12271u(1617414809);
                    boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(c69509e) | ((i15 & 112) == 32);
                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O3 = new Function3() { // from class: qo2.j
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return C62786d1.m195574F0(c69509e, function1, (String) obj, (String) obj2, (DatePickerData) obj3);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                    }
                    Function3 function3 = (Function3) objMo12199O3;
                    interfaceC3048aMo12172C.mo12262r();
                    C85857x.m269490F(null, datePickerData, null, function0, false, false, false, null, function3, null, c69509e.m217055C3().m206382a().getValue() != ud1.f202151i, false, null, interfaceC3048aMo12172C, 0, 0, 6901);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            } else if (i16 != 3) {
                interfaceC3048aMo12172C.mo12271u(1405809795);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1404114932);
                EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragmentM206459k = c69509e.m217085R3().m206459k();
                if (eGDSBasicTravelerSelectorFragmentM206459k == null) {
                    c69509e.m217108m4();
                    interfaceC3048aMo12172C.mo12262r();
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                    InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                    if (interfaceC53450i2Mo12181F != null) {
                        interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qo2.k
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return C62786d1.m195576G0(c69509e, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                C65767a c65767aM217117w3 = c69509e.m217097b4() ? c69509e.m217117w3() : null;
                interfaceC3048aMo12172C.mo12271u(45310033);
                int i17 = i15 & 112;
                boolean zMo12203Q4 = interfaceC3048aMo12172C.mo12203Q(c69509e) | (i17 == 32);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new Function1() { // from class: qo2.l
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C62786d1.m195578H0(c69509e, function1, (InterfaceC73805a) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                Function1 function12 = (Function1) objMo12199O4;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(45344815);
                boolean zMo12203Q5 = interfaceC3048aMo12172C.mo12203Q(c69509e);
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q5 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O5 = new Function0() { // from class: qo2.m
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C62786d1.m195580I0(c69509e);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                }
                Function0 function02 = (Function0) objMo12199O5;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(45314078);
                boolean zMo12203Q6 = interfaceC3048aMo12172C.mo12203Q(c69509e) | (i17 == 32);
                Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q6 || objMo12199O6 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O6 = new Function1() { // from class: qo2.o
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C62786d1.m195582J0(c69509e, function1, (EGDSBasicTravelerSelectorFragment) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O6);
                }
                Function1 function13 = (Function1) objMo12199O6;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(45328542);
                boolean zMo12203Q7 = interfaceC3048aMo12172C.mo12203Q(c69509e) | (i17 == 32);
                Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q7 || objMo12199O7 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O7 = new Function1() { // from class: qo2.p
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C62786d1.m195584K0(c69509e, function1, (EGDSBasicTravelerSelectorFragment) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O7);
                }
                interfaceC3048aMo12172C.mo12262r();
                C41469a0.m130718D(eGDSBasicTravelerSelectorFragmentM206459k, c65767aM217117w3, function12, false, false, function02, function13, (Function1) objMo12199O7, interfaceC3048aMo12172C, 0, 24);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: qo2.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C62786d1.m195586L0(c69509e, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D0 */
    public static final Unit m195570D0(C69509e c69509e, boolean z14, Function1 function1, AbstractC27767l2 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m195656n1(c69509e, it, z14, function1);
        return Unit.f159932a;
    }

    /* renamed from: E0 */
    public static final Unit m195572E0(C69509e c69509e) {
        c69509e.m217108m4();
        return Unit.f159932a;
    }

    /* renamed from: F0 */
    public static final Unit m195574F0(C69509e c69509e, Function1 function1, String str, String str2, DatePickerData datePickerData) {
        Intrinsics.checkNotNullParameter(datePickerData, "datePickerData");
        EGDSOpenDatePickerActionFragment.DatePicker picker = datePickerData.getPicker();
        if (picker != null) {
            c69509e.m217084Q4(picker);
        }
        c69509e.m217109n4(function1);
        if (!c69509e.m217096a4()) {
            c69509e.m217108m4();
        }
        return Unit.f159932a;
    }

    /* renamed from: G0 */
    public static final Unit m195576G0(C69509e c69509e, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m195568C0(c69509e, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H0 */
    public static final Unit m195578H0(C69509e c69509e, Function1 function1, InterfaceC73805a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c69509e.m217105j4(it, function1);
        return Unit.f159932a;
    }

    /* renamed from: I0 */
    public static final Unit m195580I0(C69509e c69509e) {
        c69509e.m217108m4();
        return Unit.f159932a;
    }

    /* renamed from: J0 */
    public static final Unit m195582J0(C69509e c69509e, Function1 function1, EGDSBasicTravelerSelectorFragment basicTravelerSelectorFragment) {
        Intrinsics.checkNotNullParameter(basicTravelerSelectorFragment, "basicTravelerSelectorFragment");
        c69509e.m217085R3().m206463o(basicTravelerSelectorFragment);
        if (!c69509e.m217096a4()) {
            c69509e.m217108m4();
        }
        c69509e.m217118w4(function1);
        return Unit.f159932a;
    }

    /* renamed from: K0 */
    public static final Unit m195584K0(C69509e c69509e, Function1 function1, EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment) {
        if (eGDSBasicTravelerSelectorFragment != null) {
            c69509e.m217085R3().m206463o(eGDSBasicTravelerSelectorFragment);
        }
        if (!c69509e.m217096a4()) {
            c69509e.m217108m4();
        }
        c69509e.m217118w4(function1);
        return Unit.f159932a;
    }

    /* renamed from: L0 */
    public static final Unit m195586L0(C69509e c69509e, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m195568C0(c69509e, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: M0 */
    public static final void m195588M0(final C69509e c69509e, final Function1<? super AbstractC62778b, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        final C65777k c65777k;
        int i15;
        final C69509e c69509e2;
        String str;
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1660161511);
        int i17 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(c69509e) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i17 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c69509e2 = c69509e;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1660161511, i17, -1, "com.eg.shareduicomponents.searchtools.forms.flights.MultiDestinationForm (FlightSearchForm.kt:484)");
            }
            final C65777k c65777kM217059E3 = c69509e.m217059E3();
            interfaceC3048aMo12172C.mo12271u(678115054);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = c65777kM217059E3.m206426l();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            SnapshotStateList snapshotStateList = (SnapshotStateList) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(664693530);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c69509e);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: qo2.e0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C62786d1.m195590N0(c69509e);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i18 = 1;
            String str2 = null;
            int i19 = 0;
            C90450v.m232880b((Function0) objMo12199O2, c69509e.m217085R3().m206454f().getValue(), C3519q2.m15206a(C1998d1.m7352o(C2043r1.m7573h(companion2, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "TravelerSelectorField"), null, interfaceC3048aMo12172C, 0, 8);
            interfaceC3048aMo12172C.mo12271u(664712517);
            if (snapshotStateList == null) {
                c65777k = c65777kM217059E3;
                i15 = 1;
                c69509e2 = c69509e;
                str = null;
                i16 = 2;
            } else {
                final int i24 = 0;
                for (Object obj : snapshotStateList) {
                    int i25 = i24 + 1;
                    if (i24 < 0) {
                        C41063f.m123537x();
                    }
                    LegState legState = (LegState) obj;
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    C18518c c18518c = C18518c.f60317a;
                    int i26 = C18518c.f60318b;
                    Modifier modifierM7352o = C1998d1.m7352o(companion4, 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i26), 0.0f, 0.0f, 13, null);
                    InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, i19);
                    int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, i19);
                    InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
                    InterfaceC3377c.Companion companion5 = InterfaceC3377c.INSTANCE;
                    int i27 = i17;
                    Function0<InterfaceC3377c> function0M14357a2 = companion5.m14357a();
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
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion5.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion5.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion5.m14358b();
                    if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                        interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                        interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion5.m14362f());
                    C2038p1 c2038p1 = C2038p1.f10238a;
                    C18465v0.m46468a(c69509e.m217067I3(i25), new AbstractC52073a.c(EnumC52076d.f208150g, null, 0, null, 14, null), C1998d1.m7352o(companion4, 0.0f, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i26), 0.0f, 11, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
                    interfaceC3048aMo12172C.mo12271u(-1058834335);
                    if (i24 > 1) {
                        AbstractC72106j.c cVar = new AbstractC72106j.c(c69509e.m217069J3(), EnumC72105i.f289076g, false, false, 0.0f, 0, null, 124, null);
                        interfaceC3048aMo12172C.mo12271u(-1058825292);
                        boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(c69509e) | interfaceC3048aMo12172C.mo12203Q(c65777kM217059E3) | interfaceC3048aMo12172C.mo12283y(i24);
                        Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12203Q2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O3 = new Function0() { // from class: qo2.f0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C62786d1.m195592O0(c69509e, c65777kM217059E3, i24);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        C18409b0.m45711a(cVar, null, (Function0) objMo12199O3, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k, 10);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12244l();
                    interfaceC3048aMo12172C.mo12271u(-205522902);
                    boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(c69509e);
                    Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q3 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O4 = new Function1() { // from class: qo2.g0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return C62786d1.m195594P0(c69509e, (FullScreenComponentConfig) obj2);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                    }
                    Function1 function12 = (Function1) objMo12199O4;
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12271u(-205520253);
                    boolean zMo12203Q4 = interfaceC3048aMo12172C.mo12203Q(c69509e);
                    Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q4 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O5 = new Function0() { // from class: qo2.h0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C62786d1.m195596Q0(c69509e);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                    }
                    Function0 function0 = (Function0) objMo12199O5;
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12271u(-205517788);
                    boolean zMo12203Q5 = interfaceC3048aMo12172C.mo12203Q(c69509e);
                    Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q5 || objMo12199O6 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O6 = new Function0() { // from class: qo2.i0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C62786d1.m195598R0(c69509e);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O6);
                    }
                    Function0 function02 = (Function0) objMo12199O6;
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12271u(-205515483);
                    boolean zMo12203Q6 = interfaceC3048aMo12172C.mo12203Q(c69509e) | ((i27 & 112) == 32);
                    Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q6 || objMo12199O7 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O7 = new Function0() { // from class: qo2.k0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C62786d1.m195600S0(c69509e, function1);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O7);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                    m195619b0(i24, legState, function12, function0, function02, (Function0) objMo12199O7, c69509e.m217075M3(), c69509e, interfaceC3048a2, (i27 << 21) & 29360128);
                    interfaceC3048aMo12172C = interfaceC3048a2;
                    str2 = null;
                    c65777kM217059E3 = c65777kM217059E3;
                    i18 = 1;
                    i17 = i27;
                    i24 = i25;
                    i19 = 0;
                }
                c65777k = c65777kM217059E3;
                i15 = i18;
                c69509e2 = c69509e;
                str = str2;
                i16 = 2;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(664768445);
            IntRange intRangeM123966D = C41123b.m123966D(i16, c69509e2.m217071K3());
            SnapshotStateList<LegState> snapshotStateListM206426l = c65777k.m206426l();
            Integer numValueOf = snapshotStateListM206426l != null ? Integer.valueOf(snapshotStateListM206426l.size()) : str;
            if (numValueOf != 0 && intRangeM123966D.m123936u(numValueOf.intValue())) {
                String strM217065H3 = c69509e2.m217065H3();
                EnumC72105i enumC72105i = EnumC72105i.f289076g;
                C62959d c62959dM217063G3 = c69509e2.m217063G3();
                String token = c62959dM217063G3 != null ? c62959dM217063G3.getToken() : str;
                interfaceC3048aMo12172C.mo12271u(664779147);
                Integer numM195972m = token == null ? str : C62963h.m195972m(token, str, interfaceC3048aMo12172C, 0, i15);
                interfaceC3048aMo12172C.mo12262r();
                AbstractC72106j.b bVar = new AbstractC72106j.b(strM217065H3, enumC72105i, false, false, numM195972m != 0 ? numM195972m.intValue() : C18515R.drawable.icon__add, null, 44, null);
                Modifier modifierM7352o2 = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                interfaceC3048aMo12172C.mo12271u(664782856);
                boolean zMo12203Q7 = interfaceC3048aMo12172C.mo12203Q(c69509e2) | interfaceC3048aMo12172C.mo12203Q(c65777k);
                Object objMo12199O8 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q7 || objMo12199O8 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O8 = new Function0() { // from class: qo2.l0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C62786d1.m195602T0(c69509e2, c65777k);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O8);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18409b0.m45711a(bVar, modifierM7352o2, (Function0) objMo12199O8, false, interfaceC3048aMo12172C, AbstractC72106j.b.f289103l, 8);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qo2.m0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C62786d1.m195604U0(c69509e2, function1, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: N0 */
    public static final Unit m195590N0(C69509e c69509e) {
        c69509e.m217085R3().m206458j(c69509e.getTracking());
        c69509e.m217103h4("Multi City Traveler selector displayed");
        c69509e.m217116v4();
        return Unit.f159932a;
    }

    /* renamed from: O0 */
    public static final Unit m195592O0(C69509e c69509e, C65777k c65777k, int i14) {
        c69509e.m217072K4();
        c69509e.m217103h4("Remove leg clicked");
        c65777k.m206434t(i14);
        return Unit.f159932a;
    }

    /* renamed from: P0 */
    public static final Unit m195594P0(C69509e c69509e, FullScreenComponentConfig it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c69509e.m217056C4(it);
        return Unit.f159932a;
    }

    /* renamed from: Q0 */
    public static final Unit m195596Q0(C69509e c69509e) {
        c69509e.m217120x4();
        return Unit.f159932a;
    }

    /* renamed from: R0 */
    public static final Unit m195598R0(C69509e c69509e) {
        c69509e.m217107l4();
        return Unit.f159932a;
    }

    /* renamed from: S0 */
    public static final Unit m195600S0(C69509e c69509e, Function1 function1) {
        c69509e.m217112q4(function1);
        return Unit.f159932a;
    }

    /* renamed from: T0 */
    public static final Unit m195602T0(C69509e c69509e, C65777k c65777k) {
        c69509e.m217060E4();
        c69509e.m217103h4("Add leg clicked");
        c65777k.m206433s();
        c65777k.m206437w();
        return Unit.f159932a;
    }

    /* renamed from: U0 */
    public static final Unit m195604U0(C69509e c69509e, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m195588M0(c69509e, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: V0 */
    public static final void m195606V0(final C69509e c69509e, final Function1<? super AbstractC62778b, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final C69509e c69509e2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2132222469);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(c69509e) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c69509e2 = c69509e;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2132222469, i15, -1, "com.eg.shareduicomponents.searchtools.forms.flights.OneWayForm (FlightSearchForm.kt:595)");
            }
            LegState legStateM206427m = c69509e.m217059E3().m206427m();
            interfaceC3048aMo12172C.mo12271u(-1548016128);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c69509e);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: qo2.x
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C62786d1.m195608W0(c69509e, (FullScreenComponentConfig) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function1 function12 = (Function1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1548013735);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(c69509e);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: qo2.z
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C62786d1.m195610X0(c69509e);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function0 function0 = (Function0) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1548011526);
            boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(c69509e);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function0() { // from class: qo2.a0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C62786d1.m195612Y0(c69509e);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            Function0 function02 = (Function0) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1548009477);
            boolean zMo12203Q4 = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(c69509e);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new Function0() { // from class: qo2.b0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C62786d1.m195614Z0(c69509e, function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            m195619b0(0, legStateM206427m, function12, function0, function02, (Function0) objMo12199O4, c69509e.m217075M3(), c69509e, interfaceC3048aMo12172C, ((i15 << 21) & 29360128) | 6);
            c69509e2 = c69509e;
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12271u(-1548003556);
            boolean zMo12203Q5 = interfaceC3048aMo12172C.mo12203Q(c69509e2);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q5 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O5 = new Function0() { // from class: qo2.c0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C62786d1.m195617a1(c69509e2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90450v.m232880b((Function0) objMo12199O5, c69509e2.m217085R3().m206454f().getValue(), C3519q2.m15206a(C1998d1.m7352o(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "TravelerSelectorField"), null, interfaceC3048aMo12172C, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qo2.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C62786d1.m195620b1(c69509e2, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: W0 */
    public static final Unit m195608W0(C69509e c69509e, FullScreenComponentConfig it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c69509e.m217056C4(it);
        return Unit.f159932a;
    }

    /* renamed from: X0 */
    public static final Unit m195610X0(C69509e c69509e) {
        c69509e.m217120x4();
        return Unit.f159932a;
    }

    /* renamed from: Y0 */
    public static final Unit m195612Y0(C69509e c69509e) {
        c69509e.m217107l4();
        return Unit.f159932a;
    }

    /* renamed from: Z0 */
    public static final Unit m195614Z0(C69509e c69509e, Function1 function1) {
        c69509e.m217112q4(function1);
        return Unit.f159932a;
    }

    /* renamed from: a1 */
    public static final Unit m195617a1(C69509e c69509e) {
        c69509e.m217085R3().m206458j(c69509e.getTracking());
        c69509e.m217103h4("One Way Traveler selector displayed");
        c69509e.m217116v4();
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x039c  */
    /* renamed from: b0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m195619b0(final int r31, final ro2.LegState r32, final kotlin.jvm.functions.Function1<? super ro2.FullScreenComponentConfig, kotlin.Unit> r33, final kotlin.jvm.functions.Function0<kotlin.Unit> r34, final kotlin.jvm.functions.Function0<kotlin.Unit> r35, final kotlin.jvm.functions.Function0<kotlin.Unit> r36, final kotlin.InterfaceC53449i1<java.lang.Boolean> r37, final so2.C69509e r38, androidx.compose.runtime.InterfaceC3048a r39, final int r40) {
        /*
            Method dump skipped, instructions count: 958
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qo2.C62786d1.m195619b0(int, ro2.j, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, n0.i1, so2.e, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: b1 */
    public static final Unit m195620b1(C69509e c69509e, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m195606V0(c69509e, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final Unit m195622c0(int i14, LegState legState, Function1 function1, Function0 function0, Function0 function02, Function0 function03, InterfaceC53449i1 interfaceC53449i1, C69509e c69509e, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m195619b0(i14, legState, function1, function0, function02, function03, interfaceC53449i1, c69509e, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: c1 */
    public static final void m195623c1(C69509e c69509e, final Function1<? super AbstractC62778b, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function1<? super AbstractC62778b, Unit> function12;
        final C69509e c69509e2 = c69509e;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1159767415);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(c69509e2) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function12 = function1;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1159767415, i16, -1, "com.eg.shareduicomponents.searchtools.forms.flights.RoundTripForm (FlightSearchForm.kt:557)");
            }
            LegState legStateM206429o = c69509e2.m217059E3().m206429o();
            interfaceC3048aMo12172C.mo12271u(-1194336032);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c69509e2);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: qo2.r
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C62786d1.m195626d1(c69509e2, (FullScreenComponentConfig) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function1 function13 = (Function1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1194333639);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(c69509e2);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: qo2.s
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C62786d1.m195629e1(c69509e2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function0 function0 = (Function0) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1194331430);
            boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(c69509e2);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function0() { // from class: qo2.t
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C62786d1.m195632f1(c69509e2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            Function0 function02 = (Function0) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1194329381);
            boolean zMo12203Q4 = ((i16 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(c69509e2);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new Function0() { // from class: qo2.u
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C62786d1.m195635g1(c69509e2, function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            m195619b0(0, legStateM206429o, function13, function0, function02, (Function0) objMo12199O4, c69509e2.m217075M3(), c69509e, interfaceC3048aMo12172C, ((i16 << 21) & 29360128) | 6);
            c69509e2 = c69509e;
            interfaceC3048aMo12172C.mo12271u(-1194323457);
            boolean zMo12203Q5 = interfaceC3048aMo12172C.mo12203Q(c69509e2);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q5 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O5 = new Function0() { // from class: qo2.v
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C62786d1.m195638h1(c69509e2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            EgdsSearchFormTravelersField value = c69509e2.m217085R3().m206454f().getValue();
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            C90450v.m232880b((Function0) objMo12199O5, value, C3519q2.m15206a(C1998d1.m7352o(modifierM7573h, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 13, null), "TravelerSelectorField"), null, interfaceC3048aMo12172C, 0, 8);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            SoftPackagesState value2 = c69509e2.m217077N3().m206444c().getValue();
            if (value2.getAddHotel() != null) {
                function12 = function1;
                m195644j1(c69509e2, value2, function12, c18518c.m48120B5(interfaceC3048aMo12172C, i17), interfaceC3048aMo12172C, ((i16 << 3) & 896) | (i16 & 14));
            } else {
                function12 = function1;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qo2.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C62786d1.m195641i1(c69509e2, function12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d0 */
    public static final Unit m195625d0(Function1 function1, int i14, Function0 function0) {
        function1.invoke(new FullScreenComponentConfig(i14, EnumC65778l.f264226d));
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: d1 */
    public static final Unit m195626d1(C69509e c69509e, FullScreenComponentConfig it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c69509e.m217056C4(it);
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final Unit m195628e0(Function1 function1, int i14, Function0 function0) {
        function1.invoke(new FullScreenComponentConfig(i14, EnumC65778l.f264227e));
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: e1 */
    public static final Unit m195629e1(C69509e c69509e) {
        c69509e.m217120x4();
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final Unit m195631f0(Function1 function1, int i14, C69509e c69509e, Function0 function0, View view, LegState legState) {
        function1.invoke(new FullScreenComponentConfig(i14, null, 2, null));
        c69509e.m217076M4();
        c69509e.m217103h4("Swapper clicked");
        function0.invoke();
        view.announceForAccessibility(legState.m206408g().getValue().getLabel());
        view.announceForAccessibility(legState.m206408g().getValue().getValue());
        view.announceForAccessibility(legState.m206405d().getValue().getLabel());
        view.announceForAccessibility(legState.m206405d().getValue().getValue());
        return Unit.f159932a;
    }

    /* renamed from: f1 */
    public static final Unit m195632f1(C69509e c69509e) {
        c69509e.m217107l4();
        return Unit.f159932a;
    }

    /* renamed from: g0 */
    public static final String m195634g0(C69509e c69509e, int i14, EnumC65778l fullScreenComponentLocation) {
        Intrinsics.checkNotNullParameter(fullScreenComponentLocation, "fullScreenComponentLocation");
        return c69509e.m217061F3(i14, fullScreenComponentLocation);
    }

    /* renamed from: g1 */
    public static final Unit m195635g1(C69509e c69509e, Function1 function1) {
        c69509e.m217112q4(function1);
        return Unit.f159932a;
    }

    /* renamed from: h0 */
    public static final Unit m195637h0(Function1 function1, int i14, Function0 function0) {
        function1.invoke(new FullScreenComponentConfig(i14, null, 2, null));
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: h1 */
    public static final Unit m195638h1(C69509e c69509e) {
        c69509e.m217085R3().m206458j(c69509e.getTracking());
        c69509e.m217103h4("Round Trip Traveler selector displayed");
        c69509e.m217116v4();
        return Unit.f159932a;
    }

    /* renamed from: i0 */
    public static final Unit m195640i0(int i14, LegState legState, Function1 function1, Function0 function0, Function0 function02, Function0 function03, InterfaceC53449i1 interfaceC53449i1, C69509e c69509e, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m195619b0(i14, legState, function1, function0, function02, function03, interfaceC53449i1, c69509e, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i1 */
    public static final Unit m195641i1(C69509e c69509e, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m195623c1(c69509e, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0309 A[LOOP:0: B:225:0x0303->B:227:0x0309, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x06af  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x06cd  */
    /* JADX WARN: Removed duplicated region for block: B:322:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011f  */
    /* renamed from: j0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m195643j0(androidx.compose.p019ui.Modifier r35, com.p063eg.shareduicomponents.searchtools.forms.flights.model.FullScreenMode r36, md0.FlightSearchCriteriaInput r37, boolean r38, boolean r39, boolean r40, java.util.List<? extends ro2.EnumC65768b> r41, boolean r42, kotlin.InterfaceC53449i1<java.lang.Boolean> r43, ro2.FlightSearchFormPaddings r44, tz2.InterfaceC74589u r45, md0.zl2 r46, boolean r47, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super qo2.AbstractC62778b, kotlin.Unit> r48, androidx.compose.runtime.InterfaceC3048a r49, final int r50, final int r51, final int r52) {
        /*
            Method dump skipped, instructions count: 1749
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qo2.C62786d1.m195643j0(androidx.compose.ui.Modifier, com.eg.shareduicomponents.searchtools.forms.flights.model.FullScreenMode, md0.uy0, boolean, boolean, boolean, java.util.List, boolean, n0.i1, ro2.e, tz2.u, md0.zl2, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: j1 */
    public static final void m195644j1(final C69509e c69509e, final SoftPackagesState softPackagesState, final Function1<? super AbstractC62778b, Unit> function1, final float f14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        SoftPackagesState softPackagesState2;
        final Function1<? super AbstractC62778b, Unit> function12;
        float f15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-297872520);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(c69509e) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            softPackagesState2 = softPackagesState;
            i15 |= interfaceC3048aMo12172C.mo12203Q(softPackagesState2) ? 32 : 16;
        } else {
            softPackagesState2 = softPackagesState;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function12 = function1;
            f15 = f14;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-297872520, i15, -1, "com.eg.shareduicomponents.searchtools.forms.flights.SoftPackagesComponent (FlightSearchForm.kt:704)");
            }
            if (softPackagesState2.getAddHotel() == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    final SoftPackagesState softPackagesState3 = softPackagesState2;
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qo2.v0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C62786d1.m195647k1(c69509e, softPackagesState3, function1, f14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            function12 = function1;
            f15 = f14;
            Modifier.Companion companion = Modifier.INSTANCE;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier modifierM7574i = C2043r1.m7574i(C1998d1.m7350m(C2043r1.m7573h(companion, 0.0f, 1, null), 0.0f, f15, 1, null), C85881j.m269683e(interfaceC3048aMo12172C, 0));
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7574i);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(-431135303);
            EGDSBasicCheckBoxFragment addHotel = softPackagesState.getAddHotel();
            String text = addHotel.getLabel().getText();
            EnumC78664a enumC78664aM247018a = C78665b.m247018a(addHotel.getState() == kl0.f194392g);
            interfaceC3048aMo12172C.mo12271u(-158910428);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c69509e) | ((i15 & 896) == 256);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: qo2.w0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C62786d1.m195650l1(c69509e, function12, (EnumC78664a) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18448p.m46206h(text, enumC78664aM247018a, (Function1) objMo12199O, C3519q2.m15206a(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), "SoftPackagesAddHotelCheckBox"), addHotel.getEnabled(), false, null, null, addHotel.getErrorMessage(), addHotel.getDescription(), interfaceC3048aMo12172C, 0, 224);
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            final Function1<? super AbstractC62778b, Unit> function13 = function12;
            final float f16 = f15;
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: qo2.x0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C62786d1.m195653m1(c69509e, softPackagesState, function13, f16, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k0 */
    public static final Unit m195646k0(C69509e c69509e) {
        c69509e.m217100e4().setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: k1 */
    public static final Unit m195647k1(C69509e c69509e, SoftPackagesState softPackagesState, Function1 function1, float f14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m195644j1(c69509e, softPackagesState, function1, f14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l0 */
    public static final Unit m195649l0(Function1 function1) {
        function1.invoke(AbstractC62778b.e.f250432a);
        return Unit.f159932a;
    }

    /* renamed from: l1 */
    public static final Unit m195650l1(C69509e c69509e, Function1 function1, EnumC78664a toggleableState) {
        Intrinsics.checkNotNullParameter(toggleableState, "toggleableState");
        c69509e.m217086R4(toggleableState == EnumC78664a.On ? kl0.f194392g : kl0.f194394i);
        c69509e.m217104i4(function1);
        return Unit.f159932a;
    }

    /* renamed from: m0 */
    public static final Unit m195652m0(Modifier modifier, FullScreenMode fullScreenMode, FlightSearchCriteriaInput flightSearchCriteriaInput, boolean z14, boolean z15, boolean z16, List list, boolean z17, InterfaceC53449i1 interfaceC53449i1, FlightSearchFormPaddings flightSearchFormPaddings, InterfaceC74589u interfaceC74589u, zl2 zl2Var, boolean z18, Function1 function1, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m195643j0(modifier, fullScreenMode, flightSearchCriteriaInput, z14, z15, z16, list, z17, interfaceC53449i1, flightSearchFormPaddings, interfaceC74589u, zl2Var, z18, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: m1 */
    public static final Unit m195653m1(C69509e c69509e, SoftPackagesState softPackagesState, Function1 function1, float f14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m195644j1(c69509e, softPackagesState, function1, f14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n0 */
    public static final C69509e m195655n0(FlightSearchCriteriaInput flightSearchCriteriaInput, ContextInput contextInput, AbstractC74583o abstractC74583o, InterfaceC74589u interfaceC74589u, List list, AbstractC78835a viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new C69509e(flightSearchCriteriaInput, contextInput, abstractC74583o, interfaceC74589u, list);
    }

    /* renamed from: n1 */
    public static final void m195656n1(C69509e c69509e, AbstractC27767l2 abstractC27767l2, boolean z14, Function1<? super AbstractC62778b, Unit> function1) {
        RegionNames regionNames;
        if (abstractC27767l2 instanceof AbstractC27767l2.a) {
            AbstractC27767l2.a aVar = (AbstractC27767l2.a) abstractC27767l2;
            c69509e.m217088S4(aVar.getSelectedSuggestions());
            SuggestionV4 selectedSuggestions = aVar.getSelectedSuggestions();
            c69509e.m217066H4((selectedSuggestions == null || (regionNames = selectedSuggestions.getRegionNames()) == null) ? null : regionNames.getShortestRegionName());
            c69509e.m217103h4("Location field changed");
            c69509e.m217068I4();
            c69509e.m217103h4("Location field closed");
            c69509e.m217109n4(function1);
            if (c69509e.m217096a4() && z14) {
                return;
            }
            c69509e.m217108m4();
            return;
        }
        if (!(abstractC27767l2 instanceof AbstractC27767l2.b)) {
            c69509e.m217068I4();
            c69509e.m217103h4("Location field closed");
            c69509e.m217108m4();
            return;
        }
        c69509e.m217111p4(function1, ((AbstractC27767l2.b) abstractC27767l2).getLinkData());
        c69509e.m217068I4();
        c69509e.m217103h4("Location field closed");
        if (c69509e.m217096a4() && z14) {
            return;
        }
        c69509e.m217108m4();
    }

    /* renamed from: o0 */
    public static final Unit m195658o0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77036u.m241678a(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: p0 */
    public static final void m195660p0(final C69509e c69509e, Function1<? super AbstractC62778b, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function1<? super AbstractC62778b, Unit> function12 = function1;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1447775217);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12203Q(c69509e) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1447775217, i16, -1, "com.eg.shareduicomponents.searchtools.forms.flights.FlightSearchFormContent (FlightSearchForm.kt:434)");
            }
            interfaceC3048aMo12172C.mo12271u(1586000583);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = c69509e.m217055C3().m206382a();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1586002959);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = c69509e.m217053B3();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            if (((SnapshotStateMap) objMo12199O2).containsKey(interfaceC53449i1.getValue())) {
                interfaceC3048aMo12172C.mo12271u(1922267705);
                InterfaceC53449i1<Boolean> interfaceC53449i1M217075M3 = c69509e.m217075M3();
                String strM217121y3 = c69509e.m217121y3();
                interfaceC3048aMo12172C.mo12271u(1586034417);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new C3143y();
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                C3143y c3143y = (C3143y) objMo12199O3;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(1586037224);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c69509e);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: qo2.e
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C62786d1.m195664r0(c69509e);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                C25398c.m75322d(interfaceC53449i1M217075M3, strM217121y3, c3143y, null, null, (Function0) objMo12199O4, interfaceC3048aMo12172C, 384, 24);
                int i17 = e.f250473b[((ud1) interfaceC53449i1.getValue()).ordinal()];
                if (i17 == 1) {
                    interfaceC3048aMo12172C.mo12271u(1922737417);
                    m195606V0(c69509e, function12, interfaceC3048aMo12172C, i16 & WebSocketProtocol.PAYLOAD_SHORT);
                    interfaceC3048aMo12172C.mo12262r();
                } else if (i17 == 2) {
                    interfaceC3048aMo12172C.mo12271u(1922845638);
                    m195623c1(c69509e, function12, interfaceC3048aMo12172C, i16 & WebSocketProtocol.PAYLOAD_SHORT);
                    interfaceC3048aMo12172C.mo12262r();
                } else if (i17 != 3) {
                    interfaceC3048aMo12172C.mo12271u(1923059073);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(1922963903);
                    m195588M0(c69509e, function12, interfaceC3048aMo12172C, i16 & WebSocketProtocol.PAYLOAD_SHORT);
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1921583845);
                AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
                AbstractC46506w0.Present presentM146518b = companion2.m146518b(C62789e1.f250476a.m195683a((ud1) interfaceC53449i1.getValue()));
                AbstractC46506w0 abstractC46506w0M146518b = c69509e.m217123z3().isEmpty() ? AbstractC46506w0.a.f186573b : companion2.m146518b(c69509e.m217123z3());
                Boolean bool = Boolean.FALSE;
                AbstractC46506w0 abstractC46506w0 = abstractC46506w0M146518b;
                AbstractC46506w0.Present presentM146518b2 = companion2.m146518b(bool);
                AbstractC46506w0.Present presentM146518b3 = companion2.m146518b(bool);
                interfaceC3048aMo12172C.mo12271u(1586023864);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(c69509e);
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O5 == companion.m12453a()) {
                    objMo12199O5 = new d(c69509e);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                }
                interfaceC3048aMo12172C.mo12262r();
                InterfaceC2006f1 interfaceC2006f1M7340c = C1998d1.m7340c(0.0f, 0.0f, 3, null);
                Function1 function13 = (Function1) ((KFunction) objMo12199O5);
                interfaceC3048aMo12172C.mo12271u(1586021345);
                boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(c69509e);
                Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q3 || objMo12199O6 == companion.m12453a()) {
                    objMo12199O6 = new Function0() { // from class: qo2.d
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C62786d1.m195662q0(c69509e);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O6);
                }
                interfaceC3048aMo12172C.mo12262r();
                C62798h1.m195686b(null, presentM146518b, abstractC46506w0, null, presentM146518b2, presentM146518b3, null, null, null, false, null, null, null, interfaceC2006f1M7340c, function13, (Function0) objMo12199O6, function1, interfaceC3048aMo12172C, 0, ((i16 << 15) & 3670016) | 3072, 8137);
                function12 = function1;
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qo2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C62786d1.m195666s0(c69509e, function12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q0 */
    public static final Unit m195662q0(C69509e c69509e) {
        c69509e.m217100e4().setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: r0 */
    public static final Unit m195664r0(C69509e c69509e) {
        c69509e.m217074L4();
        c69509e.m217103h4("Show summary error");
        return Unit.f159932a;
    }

    /* renamed from: s0 */
    public static final Unit m195666s0(C69509e c69509e, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m195660p0(c69509e, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:196:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011a  */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [int] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* renamed from: t0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m195668t0(androidx.compose.p019ui.Modifier r29, @org.jetbrains.annotations.NotNull final so2.C69509e r30, @org.jetbrains.annotations.NotNull final com.p063eg.shareduicomponents.searchtools.forms.flights.model.FullScreenMode r31, boolean r32, androidx.compose.foundation.layout.InterfaceC2006f1 r33, androidx.compose.foundation.layout.InterfaceC2006f1 r34, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super qo2.AbstractC62778b, kotlin.Unit> r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38) {
        /*
            Method dump skipped, instructions count: 1124
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qo2.C62786d1.m195668t0(androidx.compose.ui.Modifier, so2.e, com.eg.shareduicomponents.searchtools.forms.flights.model.FullScreenMode, boolean, androidx.compose.foundation.layout.f1, androidx.compose.foundation.layout.f1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: u0 */
    public static final Unit m195670u0(Modifier modifier, C69509e c69509e, FullScreenMode fullScreenMode, boolean z14, InterfaceC2006f1 interfaceC2006f1, InterfaceC2006f1 interfaceC2006f12, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m195668t0(modifier, c69509e, fullScreenMode, z14, interfaceC2006f1, interfaceC2006f12, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: v0 */
    public static final EnumC62792f1 m195672v0(InterfaceC53449i1<EnumC62792f1> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: w0 */
    public static final Unit m195674w0(InterfaceC53434f1 interfaceC53434f1, C69509e c69509e, Function1 function1, int i14) {
        interfaceC53434f1.setIntValue(i14);
        c69509e.m217055C3().m206385d(i14);
        c69509e.m217113r4(function1);
        c69509e.m217054B4();
        c69509e.m217055C3().m206386e(c69509e.getTracking());
        c69509e.m217103h4("Tab changed " + i14);
        return Unit.f159932a;
    }

    /* renamed from: x0 */
    public static final Unit m195676x0(C69509e c69509e, Function1 function1, Option it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c69509e.m217117w3().m206365b().setValue(it);
        c69509e.m217062F4(it.getIdentifier(), c69509e.m217117w3().getCabinClassFragment());
        c69509e.m217106k4(function1);
        return Unit.f159932a;
    }

    /* renamed from: y0 */
    public static final Unit m195678y0(C69509e c69509e, Function1 function1) {
        c69509e.m217110o4(function1);
        return Unit.f159932a;
    }

    /* renamed from: z0 */
    public static final Unit m195680z0(Modifier modifier, C69509e c69509e, FullScreenMode fullScreenMode, boolean z14, InterfaceC2006f1 interfaceC2006f1, InterfaceC2006f1 interfaceC2006f12, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m195668t0(modifier, c69509e, fullScreenMode, z14, interfaceC2006f1, interfaceC2006f12, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
