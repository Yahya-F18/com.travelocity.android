package z32;

import a42.FlightsBagSizeAndWeightLimitSheetData;
import a42.FlightsBagsSizeAndWeightInfoLink;
import android.content.res.Resources;
import android.view.View;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.material.C2738f2;
import androidx.compose.material.C2749h3;
import androidx.compose.material.InterfaceC2728d3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import androidx.constraintlayout.compose.InterfaceC3691y;
import androidx.view.AbstractC4086d1;
import androidx.view.C4098h1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import b42.C6011p;
import c32.C7471f;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18467w0;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import ge.EgdsStandardSwitch;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import mp.BagsClientActionFragment;
import mp.FlightsBagExperienceActionButtonFragment;
import mp.FlightsBaggageDetailsLoadedFragment;
import mp.FlightsBaggagePerTravelerFragment;
import mp.FlightsClickStreamAnalyticsFragment;
import mp.FlightsStandardSwitchFragment;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import oz2.InterfaceC59117a;
import p658v0.C76975c;
import p659v1.InterfaceC77038w;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;
import qr1.C62963h;
import rz2.C66903q;
import sb3.EnumC68193r;
import tc3.AbstractC72106j;
import tc3.EnumC72099c;
import tc3.EnumC72105i;
import tz2.InterfaceC74575g;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.InterfaceC76873n;
import w32.AbstractC78809a;
import w32.AbstractC78815g;
import w32.C78811c;
import w32.C78818j;
import w32.JourneyAncillaryDetails;
import w32.JourneyPill;
import w32.TravelerData;
import x42.AbstractC81561a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import y32.C84760a;
import z32.AbstractC86720d;

/* compiled from: BagsSteppedContainer.kt */
@Metadata(m122959d1 = {"\u0000Â\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u001aO\u0010\f\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a=\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000e2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a=\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001aE\u0010#\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b#\u0010$\u001a\u001f\u0010'\u001a\u00020\n2\u0006\u0010%\u001a\u00020!2\u0006\u0010&\u001a\u00020\u001dH\u0000¢\u0006\u0004\b'\u0010(\u001a\u009f\u0001\u00108\u001a\u00020\n2\u0006\u0010*\u001a\u00020)2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020+2\u0018\u00100\u001a\u0014\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0.0-2\u0006\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0018\u00103\u001a\u0014\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\n012\u000e\b\u0002\u00105\u001a\b\u0012\u0004\u0012\u00020\n042\f\u00106\u001a\b\u0012\u0004\u0012\u00020\n042\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\n0\bH\u0001¢\u0006\u0004\b8\u00109\u001a5\u0010<\u001a\u00020\n2\u0006\u0010;\u001a\u00020:2\u0006\u0010\u0003\u001a\u00020\u00002\f\u00106\u001a\b\u0012\u0004\u0012\u00020\n042\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b<\u0010=\u001a\u001d\u0010@\u001a\u0004\u0018\u00010?*\u00020>2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b@\u0010A\u001au\u0010F\u001a\u00020\n2\u0006\u0010B\u001a\u00020+2\u0006\u0010D\u001a\u00020C2\u0018\u00100\u001a\u0014\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0.0-2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010E\u001a\u00020+2\u0006\u0010\u0003\u001a\u00020\u00002\u0018\u00103\u001a\u0014\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\n012\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\bF\u0010G\u001aM\u0010L\u001a\u00020\n2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020H0.2\u0006\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010J\u001a\u00020\u001b2\u0012\u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\n0\bH\u0001¢\u0006\u0004\bL\u0010M\u001a1\u0010P\u001a\u00020\n2\u0006\u0010O\u001a\u00020N2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u00105\u001a\b\u0012\u0004\u0012\u00020\n04H\u0001¢\u0006\u0004\bP\u0010Q\u001a?\u0010T\u001a\u00020\n2\u0006\u0010S\u001a\u00020R2\u0006\u0010,\u001a\u00020+2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0014\b\u0002\u00107\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\n0\bH\u0001¢\u0006\u0004\bT\u0010U\u001a\u001f\u0010Y\u001a\u00020\n2\u0006\u0010V\u001a\u00020\u000e2\u0006\u0010X\u001a\u00020WH\u0007¢\u0006\u0004\bY\u0010Z\u001a!\u0010\\\u001a\u00020\n2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010[\u001a\u00020WH\u0001¢\u0006\u0004\b\\\u0010]¨\u0006_²\u0006\u001e\u00100\u001a\u0014\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0.0-8\nX\u008a\u0084\u0002²\u0006\u0012\u0010^\u001a\b\u0012\u0004\u0012\u00020+0.8\nX\u008a\u0084\u0002"}, m122960d2 = {"", "journeyContinuationId", "selectedOfferToken", "tripType", "Landroidx/lifecycle/h1;", "viewModelStore", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lx42/a;", "", "viewState", "K", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/lifecycle/h1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lz32/e;", "s0", "(Landroidx/lifecycle/h1;Landroidx/compose/runtime/a;I)Lz32/e;", "Lw32/a;", "bagsSteppedUIState", "bagDetailViewModel", "e0", "(Lw32/a;Lz32/e;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lw32/a$b;", "bagDetailsResult", "V", "(Lz32/e;Lw32/a$b;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ln0/i1;", "", "selectedPillIndex", "Landroidx/compose/material/f2;", "modalBottomSheetState", "Lcq1/j;", "bottomSheetDialogHelper", "Lxv3/o0;", "scope", "B", "(Ljava/lang/String;Lw32/a$b;Ln0/i1;Landroidx/compose/material/f2;Lcq1/j;Lxv3/o0;Landroidx/compose/runtime/a;I)V", "coroutineScope", "bottomSheetDialogState", "u0", "(Lxv3/o0;Landroidx/compose/material/f2;)V", "Lw32/m;", "journeyAncillaryDetails", "", "isToggleEnabled", "", "", "Lw32/p;", "travelerBaggageSelectionState", "Lkotlin/Function2;", "Lw32/g;", "onBaggageSteppedAncillaryActionPerTraveler", "Lkotlin/Function0;", "onNextFlightButtonClick", "onLinkClicked", "onToggleSwitch", "O", "(Lw32/m;IZLjava/util/Map;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "La42/b;", "link", "E", "(La42/b;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Lge/u8;", "", "r0", "(Lge/u8;Z)Ljava/lang/CharSequence;", "showAncillary", "Lmp/j3;", "flightsBaggagePerTravelerFragment", "shouldApplyBagDisableLogic", "H", "(ZLmp/j3;Ljava/util/Map;IZLjava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lw32/n;", "flightsJourneyPills", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "onPillClick", "S", "(Ljava/util/List;Ljava/lang/String;Landroidx/compose/ui/Modifier;ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lmp/x0;", "nextFlightButtonData", "b0", "(Lmp/x0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lmp/h6;", "applySameAncillarySwitch", "j0", "(Lmp/h6;ZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "viewModel", "Landroidx/compose/material/h3;", "state", "h0", "(Lz32/e;Landroidx/compose/material/h3;Landroidx/compose/runtime/a;I)V", "snackBarHostState", "n0", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material/h3;Landroidx/compose/runtime/a;II)V", "toggleState", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: z32.z0 */
/* loaded from: classes19.dex */
public final class C86765z0 {

    /* compiled from: BagsSteppedContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.presentation.BagsSteppedContainerKt$BagsSizeAndWeightBottomSheet$1$1$1", m123675f = "BagsSteppedContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: z32.z0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f358141d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC78809a.BagDetailsModel f358142e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Integer> f358143f;

        /* renamed from: g */
        public final /* synthetic */ C20475j f358144g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f358145h;

        /* renamed from: i */
        public final /* synthetic */ String f358146i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC78809a.BagDetailsModel bagDetailsModel, InterfaceC53449i1<Integer> interfaceC53449i1, C20475j c20475j, InterfaceC74590v interfaceC74590v, String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f358142e = bagDetailsModel;
            this.f358143f = interfaceC53449i1;
            this.f358144g = c20475j;
            this.f358145h = interfaceC74590v;
            this.f358146i = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f358142e, this.f358143f, this.f358144g, this.f358145h, this.f358146i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<FlightsClickStreamAnalyticsFragment> listM680b;
            C23268a.m68194g();
            if (this.f358141d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            FlightsBagSizeAndWeightLimitSheetData sizeAndWeightLimitSheetData = this.f358142e.m247472f().get(this.f358143f.getValue().intValue()).getSizeAndWeightLimitSheetData();
            if (sizeAndWeightLimitSheetData != null && (listM680b = sizeAndWeightLimitSheetData.m680b()) != null) {
                List<FlightsClickStreamAnalyticsFragment> list = listM680b;
                InterfaceC74590v interfaceC74590v = this.f358145h;
                String str = this.f358146i;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    C78811c.m247482g(interfaceC74590v, (FlightsClickStreamAnalyticsFragment) it.next(), str);
                    arrayList.add(Unit.f159932a);
                }
            }
            this.f358144g.m59708g();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BagsSteppedContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z32.z0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f358147d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f358148e;

        /* renamed from: f */
        public final /* synthetic */ C20475j f358149f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC78809a.BagDetailsModel f358150g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Integer> f358151h;

        public b(String str, C2738f2 c2738f2, C20475j c20475j, AbstractC78809a.BagDetailsModel bagDetailsModel, InterfaceC53449i1<Integer> interfaceC53449i1) {
            this.f358147d = str;
            this.f358148e = c2738f2;
            this.f358149f = c20475j;
            this.f358150g = bagDetailsModel;
            this.f358151h = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m272390a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1609624685, i14, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.presentation.BagsSizeAndWeightBottomSheet.<anonymous> (BagsSteppedContainer.kt:359)");
            }
            C6011p.m26761D(this.f358147d, this.f358148e, this.f358149f, this.f358150g.m247472f().get(this.f358151h.getValue().intValue()).getSizeAndWeightLimitSheetData(), interfaceC3048a, (C2738f2.f14586e << 3) | (C20475j.f70343e << 6));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m272390a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: BagsSteppedContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.presentation.BagsSteppedContainerKt$BagsSteppedContainer$1$1", m123675f = "BagsSteppedContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: z32.z0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f358152d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC86722e f358153e;

        /* renamed from: f */
        public final /* synthetic */ String f358154f;

        /* renamed from: g */
        public final /* synthetic */ String f358155g;

        /* renamed from: h */
        public final /* synthetic */ String f358156h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractC86722e abstractC86722e, String str, String str2, String str3, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f358153e = abstractC86722e;
            this.f358154f = str;
            this.f358155g = str2;
            this.f358156h = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f358153e, this.f358154f, this.f358155g, this.f358156h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f358152d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f358153e.mo272225z3(this.f358154f);
            this.f358153e.mo272214o3(this.f358155g, this.f358156h);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BagsSteppedContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.presentation.BagsSteppedContainerKt$BagsSteppedContainer$2$1", m123675f = "BagsSteppedContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: z32.z0$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f358157d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC86720d f358158e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f358159f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC86722e f358160g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(AbstractC86720d abstractC86720d, InterfaceC74590v interfaceC74590v, AbstractC86722e abstractC86722e, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f358158e = abstractC86720d;
            this.f358159f = interfaceC74590v;
            this.f358160g = abstractC86722e;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f358158e, this.f358159f, this.f358160g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f358157d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List listS0 = CollectionsKt.m123355s0(((AbstractC86720d.Error) this.f358158e).getError().m93413a());
            InterfaceC74590v interfaceC74590v = this.f358159f;
            AbstractC86722e abstractC86722e = this.f358160g;
            Iterator it = listS0.iterator();
            while (it.hasNext()) {
                C78811c.m247478c(interfaceC74590v, abstractC86722e.getTripType(), (FlightsClickStreamAnalyticsFragment) it.next());
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BagsSteppedContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.presentation.BagsSteppedContainerKt$BagsSteppedContainer$4$1", m123675f = "BagsSteppedContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: z32.z0$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f358161d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f358162e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC86722e f358163f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC74590v interfaceC74590v, AbstractC86722e abstractC86722e, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f358162e = interfaceC74590v;
            this.f358163f = abstractC86722e;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f358162e, this.f358163f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f358161d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C78811c.m247479d(this.f358162e, this.f358163f.getTripType(), null, 2, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BagsSteppedContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.presentation.BagsSteppedContainerKt$BagsSteppedLoaded$1$1", m123675f = "BagsSteppedContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: z32.z0$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f358164d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC78809a.BagDetailsModel f358165e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f358166f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC86722e f358167g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(AbstractC78809a.BagDetailsModel bagDetailsModel, InterfaceC74590v interfaceC74590v, AbstractC86722e abstractC86722e, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f358165e = bagDetailsModel;
            this.f358166f = interfaceC74590v;
            this.f358167g = abstractC86722e;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f358165e, this.f358166f, this.f358167g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f358164d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<FlightsBaggageDetailsLoadedFragment.EgcsDisplayAnalytic> listM247470d = this.f358165e.m247470d();
            if (listM247470d != null) {
                InterfaceC74590v interfaceC74590v = this.f358166f;
                AbstractC86722e abstractC86722e = this.f358167g;
                Iterator<T> it = listM247470d.iterator();
                while (it.hasNext()) {
                    C78811c.m247481f(interfaceC74590v, ((FlightsBaggageDetailsLoadedFragment.EgcsDisplayAnalytic) it.next()).getFlightsClickStreamAnalyticsFragment(), abstractC86722e.getTripType());
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BagsSteppedContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z32.z0$g */
    public static final class g implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final g f358168d = new g();

        /* renamed from: a */
        public final void m272391a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            constrainAs.m15652s(InterfaceC3691y.INSTANCE.m15785a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m272391a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: BagsSteppedContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z32.z0$h */
    public static final class h implements Function2<Integer, AbstractC78815g, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC86722e f358169d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f358170e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC81561a, Unit> f358171f;

        /* JADX WARN: Multi-variable type inference failed */
        public h(AbstractC86722e abstractC86722e, InterfaceC74590v interfaceC74590v, Function1<? super AbstractC81561a, Unit> function1) {
            this.f358169d = abstractC86722e;
            this.f358170e = interfaceC74590v;
            this.f358171f = function1;
        }

        /* renamed from: a */
        public final void m272392a(int i14, AbstractC78815g onBaggageSteppedAncillaryAction) {
            Intrinsics.checkNotNullParameter(onBaggageSteppedAncillaryAction, "onBaggageSteppedAncillaryAction");
            this.f358169d.mo272220u3(i14, onBaggageSteppedAncillaryAction, this.f358170e, this.f358171f);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, AbstractC78815g abstractC78815g) {
            m272392a(num.intValue(), abstractC78815g);
            return Unit.f159932a;
        }
    }

    /* compiled from: BagsSteppedContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: z32.z0$i */
    public static final class i implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ JourneyAncillaryDetails f358172d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Integer> f358173e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC78809a.BagDetailsModel f358174f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC86722e f358175g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f358176h;

        public i(JourneyAncillaryDetails journeyAncillaryDetails, InterfaceC53449i1<Integer> interfaceC53449i1, AbstractC78809a.BagDetailsModel bagDetailsModel, AbstractC86722e abstractC86722e, InterfaceC74590v interfaceC74590v) {
            this.f358172d = journeyAncillaryDetails;
            this.f358173e = interfaceC53449i1;
            this.f358174f = bagDetailsModel;
            this.f358175g = abstractC86722e;
            this.f358176h = interfaceC74590v;
        }

        /* renamed from: a */
        public final void m272393a() {
            FlightsBagExperienceActionButtonFragment.ClientAction clientAction;
            BagsClientActionFragment bagsClientActionFragment;
            List<BagsClientActionFragment.EgcsAnalytic> listM165534c;
            FlightsBagExperienceActionButtonFragment nextFlightButton = this.f358172d.getNextFlightButton();
            if (nextFlightButton != null && (clientAction = nextFlightButton.getClientAction()) != null && (bagsClientActionFragment = clientAction.getBagsClientActionFragment()) != null && (listM165534c = bagsClientActionFragment.m165534c()) != null) {
                InterfaceC74590v interfaceC74590v = this.f358176h;
                AbstractC86722e abstractC86722e = this.f358175g;
                Iterator<T> it = listM165534c.iterator();
                while (it.hasNext()) {
                    C78811c.m247482g(interfaceC74590v, ((BagsClientActionFragment.EgcsAnalytic) it.next()).getFlightsClickStreamAnalyticsFragment(), abstractC86722e.getTripType());
                }
            }
            if (this.f358173e.getValue().intValue() < this.f358174f.m247471e().size() - 1) {
                InterfaceC53449i1<Integer> interfaceC53449i1 = this.f358173e;
                interfaceC53449i1.setValue(Integer.valueOf(interfaceC53449i1.getValue().intValue() + 1));
                this.f358175g.mo272221v3(this.f358173e.getValue().intValue());
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m272393a();
            return Unit.f159932a;
        }
    }

    /* compiled from: BagsSteppedContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z32.z0$j */
    public static final class j implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC84103o0 f358177d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f358178e;

        public j(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
            this.f358177d = interfaceC84103o0;
            this.f358178e = c2738f2;
        }

        /* renamed from: a */
        public final void m272394a() {
            C86765z0.m272384u0(this.f358177d, this.f358178e);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m272394a();
            return Unit.f159932a;
        }
    }

    /* compiled from: BagsSteppedContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z32.z0$k */
    public static final class k implements Function1<Boolean, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC86722e f358179d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f358180e;

        /* renamed from: f */
        public final /* synthetic */ JourneyAncillaryDetails f358181f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC81561a, Unit> f358182g;

        /* JADX WARN: Multi-variable type inference failed */
        public k(AbstractC86722e abstractC86722e, InterfaceC74590v interfaceC74590v, JourneyAncillaryDetails journeyAncillaryDetails, Function1<? super AbstractC81561a, Unit> function1) {
            this.f358179d = abstractC86722e;
            this.f358180e = interfaceC74590v;
            this.f358181f = journeyAncillaryDetails;
            this.f358182g = function1;
        }

        /* renamed from: a */
        public final void m272395a(boolean z14) {
            AbstractC86722e abstractC86722e = this.f358179d;
            InterfaceC74590v interfaceC74590v = this.f358180e;
            FlightsStandardSwitchFragment applySameAncillarySwitch = this.f358181f.getApplySameAncillarySwitch();
            List<FlightsStandardSwitchFragment.ToggleOnAnalytic> listM165819c = applySameAncillarySwitch != null ? applySameAncillarySwitch.m165819c() : null;
            FlightsStandardSwitchFragment applySameAncillarySwitch2 = this.f358181f.getApplySameAncillarySwitch();
            abstractC86722e.mo272222w3(z14, interfaceC74590v, listM165819c, applySameAncillarySwitch2 != null ? applySameAncillarySwitch2.m165818b() : null, this.f358182g);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m272395a(bool.booleanValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: BagsSteppedContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z32.z0$l */
    public static final class l implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final l f358183d = new l();

        /* renamed from: a */
        public final void m272396a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15785a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m272396a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z32.z0$m */
    public static final class m extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f358184d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(C3673l0 c3673l0) {
            super(1);
            this.f358184d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f358184d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: z32.z0$n */
    public static final class n extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f358185d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f358186e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f358187f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC78809a.BagDetailsModel f358188g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1 f358189h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC86722e f358190i;

        /* renamed from: j */
        public final /* synthetic */ C2738f2 f358191j;

        /* renamed from: k */
        public final /* synthetic */ C20475j f358192k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC84103o0 f358193l;

        /* renamed from: m */
        public final /* synthetic */ C2749h3 f358194m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC74590v f358195n;

        /* renamed from: o */
        public final /* synthetic */ Function1 f358196o;

        /* renamed from: p */
        public final /* synthetic */ InterfaceC53426d3 f358197p;

        /* renamed from: q */
        public final /* synthetic */ InterfaceC53426d3 f358198q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, AbstractC78809a.BagDetailsModel bagDetailsModel, InterfaceC53449i1 interfaceC53449i1, AbstractC86722e abstractC86722e, C2738f2 c2738f2, C20475j c20475j, InterfaceC84103o0 interfaceC84103o0, C2749h3 c2749h3, InterfaceC74590v interfaceC74590v, Function1 function1, InterfaceC53426d3 interfaceC53426d3, InterfaceC53426d3 interfaceC53426d32) {
            super(2);
            this.f358186e = constraintLayoutScope;
            this.f358187f = function0;
            this.f358188g = bagDetailsModel;
            this.f358189h = interfaceC53449i1;
            this.f358190i = abstractC86722e;
            this.f358191j = c2738f2;
            this.f358192k = c20475j;
            this.f358193l = interfaceC84103o0;
            this.f358194m = c2749h3;
            this.f358195n = interfaceC74590v;
            this.f358196o = function1;
            this.f358197p = interfaceC53426d3;
            this.f358198q = interfaceC53426d32;
            this.f358185d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            ConstraintLayoutScope constraintLayoutScope;
            int i15;
            C3662g c3662g;
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f358186e.getHelpersHashCode();
            this.f358186e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope2 = this.f358186e;
            interfaceC3048a.mo12271u(2082697110);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope2.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            JourneyAncillaryDetails journeyAncillaryDetails = (JourneyAncillaryDetails) CollectionsKt.m123365x0(this.f358188g.m247472f(), ((Number) this.f358189h.getValue()).intValue());
            interfaceC3048a.mo12271u(-625548772);
            if (journeyAncillaryDetails != null) {
                this.f358190i.mo272213A3(journeyAncillaryDetails.m247530d(), this.f358195n);
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048a.mo12271u(99867330);
                Object objMo12199O = interfaceC3048a.mo12199O();
                InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion2.m12453a()) {
                    objMo12199O = g.f358168d;
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM15580o = constraintLayoutScope2.m15580o(companion, c3662gM15583a, (Function1) objMo12199O);
                Map mapM272339W = C86765z0.m272339W(this.f358197p);
                int iIntValue = ((Number) this.f358189h.getValue()).intValue();
                boolean zBooleanValue = ((Boolean) C86765z0.m272340X(this.f358198q).get(((Number) this.f358189h.getValue()).intValue())).booleanValue();
                String tripType = this.f358190i.getTripType();
                interfaceC3048a.mo12271u(99922746);
                boolean zMo12268t = interfaceC3048a.mo12268t(this.f358190i) | interfaceC3048a.mo12203Q(this.f358195n) | interfaceC3048a.mo12268t(this.f358196o);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O2 == companion2.m12453a()) {
                    objMo12199O2 = new h(this.f358190i, this.f358195n, this.f358196o);
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                Function2 function2 = (Function2) objMo12199O2;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(99895838);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(journeyAncillaryDetails) | interfaceC3048a.mo12203Q(this.f358195n) | interfaceC3048a.mo12268t(this.f358190i) | interfaceC3048a.mo12268t(this.f358189h) | interfaceC3048a.mo12203Q(this.f358188g);
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O3 == companion2.m12453a()) {
                    Object iVar = new i(journeyAncillaryDetails, this.f358189h, this.f358188g, this.f358190i, this.f358195n);
                    interfaceC3048a.mo12187I(iVar);
                    objMo12199O3 = iVar;
                }
                Function0 function0 = (Function0) objMo12199O3;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(99946167);
                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f358193l) | interfaceC3048a.mo12203Q(this.f358191j);
                Object objMo12199O4 = interfaceC3048a.mo12199O();
                if (zMo12203Q2 || objMo12199O4 == companion2.m12453a()) {
                    objMo12199O4 = new j(this.f358193l, this.f358191j);
                    interfaceC3048a.mo12187I(objMo12199O4);
                }
                Function0 function02 = (Function0) objMo12199O4;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(99878667);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f358190i) | interfaceC3048a.mo12203Q(this.f358195n) | interfaceC3048a.mo12203Q(journeyAncillaryDetails) | interfaceC3048a.mo12268t(this.f358196o);
                Object objMo12199O5 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O5 == companion2.m12453a()) {
                    objMo12199O5 = new k(this.f358190i, this.f358195n, journeyAncillaryDetails, this.f358196o);
                    interfaceC3048a.mo12187I(objMo12199O5);
                }
                interfaceC3048a.mo12262r();
                constraintLayoutScope = constraintLayoutScope2;
                i15 = helpersHashCode;
                c3662g = c3662gM15584b;
                C86765z0.m272331O(journeyAncillaryDetails, iIntValue, zBooleanValue, mapM272339W, tripType, modifierM15580o, function2, function0, function02, (Function1) objMo12199O5, interfaceC3048a, 0, 0);
            } else {
                constraintLayoutScope = constraintLayoutScope2;
                i15 = helpersHashCode;
                c3662g = c3662gM15584b;
            }
            interfaceC3048a.mo12262r();
            C86765z0.m272318B(this.f358190i.getTripType(), this.f358188g, this.f358189h, this.f358191j, this.f358192k, this.f358193l, interfaceC3048a, (C20475j.f70343e << 12) | (C2738f2.f14586e << 9));
            Modifier.Companion companion3 = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(-625438597);
            Object objMo12199O6 = interfaceC3048a.mo12199O();
            if (objMo12199O6 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O6 = l.f358183d;
                interfaceC3048a.mo12187I(objMo12199O6);
            }
            interfaceC3048a.mo12262r();
            C86765z0.m272370n0(C2043r1.m7563G(constraintLayoutScope.m15580o(companion3, c3662g, (Function1) objMo12199O6), InterfaceC3070c.INSTANCE.m12799b(), false, 2, null), this.f358194m, interfaceC3048a, 48, 0);
            interfaceC3048a.mo12262r();
            if (this.f358186e.getHelpersHashCode() != i15) {
                this.f358187f.invoke();
            }
        }
    }

    /* compiled from: BagsSteppedContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.presentation.BagsSteppedContainerKt$BagsSteppedSuccess$1$1", m123675f = "BagsSteppedContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: z32.z0$o */
    public static final class o extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f358199d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC78809a f358200e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f358201f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC86722e f358202g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(AbstractC78809a abstractC78809a, InterfaceC74590v interfaceC74590v, AbstractC86722e abstractC86722e, Continuation<? super o> continuation) {
            super(2, continuation);
            this.f358200e = abstractC78809a;
            this.f358201f = interfaceC74590v;
            this.f358202g = abstractC86722e;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new o(this.f358200e, this.f358201f, this.f358202g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f358199d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List listS0 = CollectionsKt.m123355s0(((AbstractC78809a.BagDetailFailure) this.f358200e).getErrorMessaging().m93413a());
            InterfaceC74590v interfaceC74590v = this.f358201f;
            AbstractC86722e abstractC86722e = this.f358202g;
            Iterator it = listS0.iterator();
            while (it.hasNext()) {
                C78811c.m247478c(interfaceC74590v, abstractC86722e.getTripType(), (FlightsClickStreamAnalyticsFragment) it.next());
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((o) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BagsSteppedContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.presentation.BagsSteppedContainerKt$BagsSteppedToastMessages$1$1", m123675f = "BagsSteppedContainer.kt", m123676l = {673}, m123677m = "invokeSuspend")
    /* renamed from: z32.z0$p */
    public static final class p extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f358203d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC86722e f358204e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC84103o0 f358205f;

        /* renamed from: g */
        public final /* synthetic */ C2749h3 f358206g;

        /* compiled from: BagsSteppedContainer.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: z32.z0$p$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC84103o0 f358207d;

            /* renamed from: e */
            public final /* synthetic */ C2749h3 f358208e;

            /* compiled from: BagsSteppedContainer.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.presentation.BagsSteppedContainerKt$BagsSteppedToastMessages$1$1$1$1", m123675f = "BagsSteppedContainer.kt", m123676l = {677}, m123677m = "invokeSuspend")
            /* renamed from: z32.z0$p$a$a, reason: collision with other inner class name */
            public static final class C90355a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f358209d;

                /* renamed from: e */
                public final /* synthetic */ C2749h3 f358210e;

                /* renamed from: f */
                public final /* synthetic */ String f358211f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C90355a(C2749h3 c2749h3, String str, Continuation<? super C90355a> continuation) {
                    super(2, continuation);
                    this.f358210e = c2749h3;
                    this.f358211f = str;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C90355a(this.f358210e, this.f358211f, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f358209d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        InterfaceC2728d3 interfaceC2728d3M10860b = this.f358210e.m10860b();
                        if (interfaceC2728d3M10860b != null) {
                            interfaceC2728d3M10860b.dismiss();
                        }
                        C2749h3 c2749h3 = this.f358210e;
                        String str = this.f358211f;
                        this.f358209d = 1;
                        if (C2749h3.m10859e(c2749h3, str, null, null, this, 6, null) == objM68194g) {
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
                    return ((C90355a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            public a(InterfaceC84103o0 interfaceC84103o0, C2749h3 c2749h3) {
                this.f358207d = interfaceC84103o0;
                this.f358208e = c2749h3;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(String str, Continuation<? super Unit> continuation) {
                if (str != null && str.length() != 0) {
                    C84086k.m264625d(this.f358207d, null, null, new C90355a(this.f358208e, str, null), 3, null);
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(AbstractC86722e abstractC86722e, InterfaceC84103o0 interfaceC84103o0, C2749h3 c2749h3, Continuation<? super p> continuation) {
            super(2, continuation);
            this.f358204e = abstractC86722e;
            this.f358205f = interfaceC84103o0;
            this.f358206g = c2749h3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new p(this.f358204e, this.f358205f, this.f358206g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f358203d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<String> interfaceC5605i0Mo272217r3 = this.f358204e.mo272217r3();
                a aVar = new a(this.f358205f, this.f358206g);
                this.f358203d = 1;
                if (interfaceC5605i0Mo272217r3.collect(aVar, this) == objM68194g) {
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
            return ((p) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BagsSteppedContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.presentation.BagsSteppedContainerKt$toggleBottomSheet$1", m123675f = "BagsSteppedContainer.kt", m123676l = {395, 397}, m123677m = "invokeSuspend")
    /* renamed from: z32.z0$q */
    public static final class q extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f358212d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f358213e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(C2738f2 c2738f2, Continuation<? super q> continuation) {
            super(2, continuation);
            this.f358213e = c2738f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new q(this.f358213e, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x002e, code lost:
        
            if (r5.m10810j(r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0039, code lost:
        
            if (r5.m10814n(r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r4.f358212d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                kotlin.ResultKt.m122984b(r5)
                goto L3c
            L1b:
                kotlin.ResultKt.m122984b(r5)
                androidx.compose.material.f2 r5 = r4.f358213e
                boolean r5 = r5.m10812l()
                if (r5 == 0) goto L31
                androidx.compose.material.f2 r5 = r4.f358213e
                r4.f358212d = r3
                java.lang.Object r4 = r5.m10810j(r4)
                if (r4 != r0) goto L3c
                goto L3b
            L31:
                androidx.compose.material.f2 r5 = r4.f358213e
                r4.f358212d = r2
                java.lang.Object r4 = r5.m10814n(r4)
                if (r4 != r0) goto L3c
            L3b:
                return r0
            L3c:
                kotlin.Unit r4 = kotlin.Unit.f159932a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: z32.C86765z0.q.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((q) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: B */
    public static final void m272318B(@NotNull final String tripType, @NotNull final AbstractC78809a.BagDetailsModel bagDetailsResult, @NotNull final InterfaceC53449i1<Integer> selectedPillIndex, @NotNull final C2738f2 modalBottomSheetState, @NotNull final C20475j bottomSheetDialogHelper, @NotNull final InterfaceC84103o0 scope, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String str;
        List<FlightsClickStreamAnalyticsFragment> listM680b;
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        Intrinsics.checkNotNullParameter(bagDetailsResult, "bagDetailsResult");
        Intrinsics.checkNotNullParameter(selectedPillIndex, "selectedPillIndex");
        Intrinsics.checkNotNullParameter(modalBottomSheetState, "modalBottomSheetState");
        Intrinsics.checkNotNullParameter(bottomSheetDialogHelper, "bottomSheetDialogHelper");
        Intrinsics.checkNotNullParameter(scope, "scope");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1595081523);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(tripType) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(bagDetailsResult) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(selectedPillIndex) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(modalBottomSheetState) : interfaceC3048aMo12172C.mo12203Q(modalBottomSheetState) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= (i14 & 32768) == 0 ? interfaceC3048aMo12172C.mo12268t(bottomSheetDialogHelper) : interfaceC3048aMo12172C.mo12203Q(bottomSheetDialogHelper) ? 16384 : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(scope) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str = tripType;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1595081523, i15, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.presentation.BagsSizeAndWeightBottomSheet (BagsSteppedContainer.kt:353)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            if (modalBottomSheetState.m10812l()) {
                interfaceC3048aMo12172C.mo12271u(-731445385);
                boolean z14 = false;
                boolean zMo12203Q = ((i15 & 14) == 4) | interfaceC3048aMo12172C.mo12203Q(scope) | interfaceC3048aMo12172C.mo12203Q(bagDetailsResult) | ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(tracking);
                if ((57344 & i15) == 16384 || ((i15 & 32768) != 0 && interfaceC3048aMo12172C.mo12203Q(bottomSheetDialogHelper))) {
                    z14 = true;
                }
                boolean z15 = zMo12203Q | z14;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    Function0 function0 = new Function0() { // from class: z32.z
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C86765z0.m272319C(scope, bagDetailsResult, selectedPillIndex, bottomSheetDialogHelper, tracking, tripType);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(function0);
                    objMo12199O = function0;
                }
                interfaceC3048aMo12172C.mo12262r();
                str = tripType;
                C20475j.m59705i(bottomSheetDialogHelper, new BottomSheetDialogData((Function0) objMo12199O, C76975c.m241308e(-1609624685, true, new b(tripType, modalBottomSheetState, bottomSheetDialogHelper, bagDetailsResult, selectedPillIndex), interfaceC3048aMo12172C, 54), 0, 4, null), false, false, 6, null);
            } else {
                str = tripType;
                FlightsBagSizeAndWeightLimitSheetData sizeAndWeightLimitSheetData = bagDetailsResult.m247472f().get(selectedPillIndex.getValue().intValue()).getSizeAndWeightLimitSheetData();
                if (sizeAndWeightLimitSheetData != null && (listM680b = sizeAndWeightLimitSheetData.m680b()) != null) {
                    List<FlightsClickStreamAnalyticsFragment> list = listM680b;
                    ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        C78811c.m247482g(tracking, (FlightsClickStreamAnalyticsFragment) it.next(), str);
                        arrayList.add(Unit.f159932a);
                    }
                }
                bottomSheetDialogHelper.m59708g();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final String str2 = str;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: z32.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86765z0.m272320D(str2, bagDetailsResult, selectedPillIndex, modalBottomSheetState, bottomSheetDialogHelper, scope, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m272319C(InterfaceC84103o0 interfaceC84103o0, AbstractC78809a.BagDetailsModel bagDetailsModel, InterfaceC53449i1 interfaceC53449i1, C20475j c20475j, InterfaceC74590v interfaceC74590v, String str) {
        C84086k.m264625d(interfaceC84103o0, null, null, new a(bagDetailsModel, interfaceC53449i1, c20475j, interfaceC74590v, str, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m272320D(String str, AbstractC78809a.BagDetailsModel bagDetailsModel, InterfaceC53449i1 interfaceC53449i1, C2738f2 c2738f2, C20475j c20475j, InterfaceC84103o0 interfaceC84103o0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m272318B(str, bagDetailsModel, interfaceC53449i1, c2738f2, c20475j, interfaceC84103o0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final void m272321E(@NotNull final FlightsBagsSizeAndWeightInfoLink link, @NotNull final String tripType, @NotNull final Function0<Unit> onLinkClicked, @NotNull final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        AbstractC72106j cVar;
        Intrinsics.checkNotNullParameter(link, "link");
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        Intrinsics.checkNotNullParameter(onLinkClicked, "onLinkClicked");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1987805943);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(link) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(tripType) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onLinkClicked) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1987805943, i15, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.presentation.BagsSizeAndWeightLimitInfoLink (BagsSteppedContainer.kt:494)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Integer numM195972m = C62963h.m195972m(link.getLinkIconToken(), null, interfaceC3048aMo12172C, 0, 1);
            if (numM195972m != null) {
                cVar = new AbstractC72106j.d(link.getLinkText(), EnumC72105i.f289076g, false, true, numM195972m.intValue(), link.getAccessibility(), EnumC72099c.f289050d, 4, null);
            } else {
                cVar = new AbstractC72106j.c(link.getLinkText(), EnumC72105i.f289076g, false, true, 0.0f, 1, link.getAccessibility(), EnumC72099c.f289050d, 20, null);
            }
            List<FlightsClickStreamAnalyticsFragment> listM683b = link.m683b();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM683b, 10));
            Iterator<T> it = listM683b.iterator();
            while (it.hasNext()) {
                C78811c.m247481f(tracking, (FlightsClickStreamAnalyticsFragment) it.next(), tripType);
                arrayList.add(Unit.f159932a);
            }
            interfaceC3048aMo12172C.mo12271u(-629454504);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(link) | interfaceC3048aMo12172C.mo12203Q(tracking) | ((i15 & 112) == 32) | ((i15 & 896) == 256);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: z32.h0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C86765z0.m272322F(link, onLinkClicked, tracking, tripType);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18409b0.m45711a(cVar, modifier, (Function0) objMo12199O, false, interfaceC3048aMo12172C, AbstractC72106j.f289082j | ((i15 >> 6) & 112), 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: z32.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86765z0.m272323G(link, tripType, onLinkClicked, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F */
    public static final Unit m272322F(FlightsBagsSizeAndWeightInfoLink flightsBagsSizeAndWeightInfoLink, Function0 function0, InterfaceC74590v interfaceC74590v, String str) {
        List<FlightsClickStreamAnalyticsFragment> listM684c = flightsBagsSizeAndWeightInfoLink.m684c();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM684c, 10));
        Iterator<T> it = listM684c.iterator();
        while (it.hasNext()) {
            C78811c.m247482g(interfaceC74590v, (FlightsClickStreamAnalyticsFragment) it.next(), str);
            arrayList.add(Unit.f159932a);
        }
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m272323G(FlightsBagsSizeAndWeightInfoLink flightsBagsSizeAndWeightInfoLink, String str, Function0 function0, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m272321E(flightsBagsSizeAndWeightInfoLink, str, function0, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:176:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0118  */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m272324H(final boolean r27, @org.jetbrains.annotations.NotNull final mp.FlightsBaggagePerTravelerFragment r28, @org.jetbrains.annotations.NotNull final java.util.Map<java.lang.Integer, ? extends java.util.List<w32.TravelerData>> r29, final int r30, final boolean r31, @org.jetbrains.annotations.NotNull final java.lang.String r32, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super w32.AbstractC78815g, kotlin.Unit> r33, androidx.compose.p019ui.Modifier r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 752
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z32.C86765z0.m272324H(boolean, mp.j3, java.util.Map, int, boolean, java.lang.String, kotlin.jvm.functions.Function2, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: I */
    public static final Unit m272325I(Function2 function2, FlightsBaggagePerTravelerFragment flightsBaggagePerTravelerFragment, AbstractC78815g onBaggageSteppedAncillaryAction) {
        Intrinsics.checkNotNullParameter(onBaggageSteppedAncillaryAction, "onBaggageSteppedAncillaryAction");
        function2.invoke(Integer.valueOf(flightsBaggagePerTravelerFragment.getTravelerIndex()), onBaggageSteppedAncillaryAction);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m272326J(boolean z14, FlightsBaggagePerTravelerFragment flightsBaggagePerTravelerFragment, Map map, int i14, boolean z15, String str, Function2 function2, Modifier modifier, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m272324H(z14, flightsBaggagePerTravelerFragment, map, i14, z15, str, function2, modifier, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0196  */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m272327K(@org.jetbrains.annotations.NotNull final java.lang.String r24, final java.lang.String r25, @org.jetbrains.annotations.NotNull final java.lang.String r26, @org.jetbrains.annotations.NotNull final androidx.view.C4098h1 r27, androidx.compose.p019ui.Modifier r28, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super x42.AbstractC81561a, kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 787
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z32.C86765z0.m272327K(java.lang.String, java.lang.String, java.lang.String, androidx.lifecycle.h1, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: L */
    public static final Unit m272328L(InterfaceC74590v interfaceC74590v, AbstractC86722e abstractC86722e) {
        C78811c.m247480e(interfaceC74590v, abstractC86722e.getTripType());
        abstractC86722e.mo272224y3();
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m272329M(InterfaceC74590v interfaceC74590v, AbstractC86722e abstractC86722e) {
        C78811c.m247480e(interfaceC74590v, abstractC86722e.getTripType());
        abstractC86722e.mo272224y3();
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m272330N(String str, String str2, String str3, C4098h1 c4098h1, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m272327K(str, str2, str3, c4098h1, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0410 A[PHI: r5
  0x0410: PHI (r5v5 androidx.compose.runtime.a) = (r5v4 androidx.compose.runtime.a), (r5v8 androidx.compose.runtime.a) binds: [B:166:0x0347, B:176:0x03ae] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:211:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0127  */
    /* renamed from: O */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m272331O(@org.jetbrains.annotations.NotNull final w32.JourneyAncillaryDetails r30, final int r31, final boolean r32, @org.jetbrains.annotations.NotNull final java.util.Map<java.lang.Integer, ? extends java.util.List<w32.TravelerData>> r33, @org.jetbrains.annotations.NotNull final java.lang.String r34, androidx.compose.p019ui.Modifier r35, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super w32.AbstractC78815g, kotlin.Unit> r36, kotlin.jvm.functions.Function0<kotlin.Unit> r37, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r38, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r39, androidx.compose.runtime.InterfaceC3048a r40, final int r41, final int r42) {
        /*
            Method dump skipped, instructions count: 1236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z32.C86765z0.m272331O(w32.m, int, boolean, java.util.Map, java.lang.String, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: P */
    public static final Unit m272332P() {
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m272333Q(Function1 function1, View view, FlightsStandardSwitchFragment flightsStandardSwitchFragment, boolean z14) {
        function1.invoke(Boolean.valueOf(z14));
        view.announceForAccessibility(m272378r0(flightsStandardSwitchFragment.getSwitch().getEgdsStandardSwitch(), z14));
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m272334R(JourneyAncillaryDetails journeyAncillaryDetails, int i14, boolean z14, Map map, String str, Modifier modifier, Function2 function2, Function0 function0, Function0 function02, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m272331O(journeyAncillaryDetails, i14, z14, map, str, modifier, function2, function0, function02, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0172  */
    /* JADX WARN: Type inference failed for: r13v0, types: [androidx.compose.runtime.a] */
    /* JADX WARN: Type inference failed for: r16v5, types: [j93.c] */
    /* renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m272335S(@org.jetbrains.annotations.NotNull final java.util.List<w32.JourneyPill> r26, @org.jetbrains.annotations.NotNull final java.lang.String r27, androidx.compose.p019ui.Modifier r28, int r29, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z32.C86765z0.m272335S(java.util.List, java.lang.String, androidx.compose.ui.Modifier, int, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: T */
    public static final Unit m272336T(List list, Function1 function1, InterfaceC74590v interfaceC74590v, String str, int i14) {
        FlightsClickStreamAnalyticsFragment actionAnalytics;
        JourneyPill journeyPill = (JourneyPill) CollectionsKt.m123365x0(list, i14);
        if (journeyPill != null && (actionAnalytics = journeyPill.getActionAnalytics()) != null) {
            C78811c.m247482g(interfaceC74590v, actionAnalytics, str);
        }
        function1.invoke(Integer.valueOf(i14));
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m272337U(List list, String str, Modifier modifier, int i14, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m272335S(list, str, modifier, i14, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02a2  */
    /* renamed from: V */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m272338V(@org.jetbrains.annotations.NotNull final z32.AbstractC86722e r32, @org.jetbrains.annotations.NotNull final w32.AbstractC78809a.BagDetailsModel r33, androidx.compose.p019ui.Modifier r34, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super x42.AbstractC81561a, kotlin.Unit> r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38) {
        /*
            Method dump skipped, instructions count: 924
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z32.C86765z0.m272338V(z32.e, w32.a$b, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: W */
    public static final Map<Integer, List<TravelerData>> m272339W(InterfaceC53426d3<? extends Map<Integer, ? extends List<TravelerData>>> interfaceC53426d3) {
        return (Map) interfaceC53426d3.getValue();
    }

    /* renamed from: X */
    public static final List<Boolean> m272340X(InterfaceC53426d3<? extends List<Boolean>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: Y */
    public static final InterfaceC53449i1 m272341Y() {
        return C53513x2.m167685f(0, null, 2, null);
    }

    /* renamed from: Z */
    public static final Unit m272342Z(InterfaceC53449i1 interfaceC53449i1, AbstractC86722e abstractC86722e, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
        abstractC86722e.mo272221v3(i14);
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final Unit m272344a0(AbstractC86722e abstractC86722e, AbstractC78809a.BagDetailsModel bagDetailsModel, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m272338V(abstractC86722e, bagDetailsModel, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /* renamed from: b0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m272346b0(@org.jetbrains.annotations.NotNull final mp.FlightsBagExperienceActionButtonFragment r23, androidx.compose.p019ui.Modifier r24, kotlin.jvm.functions.Function0<kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z32.C86765z0.m272346b0(mp.x0, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c0 */
    public static final Unit m272348c0() {
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final Unit m272350d0(FlightsBagExperienceActionButtonFragment flightsBagExperienceActionButtonFragment, Modifier modifier, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m272346b0(flightsBagExperienceActionButtonFragment, modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    /* renamed from: e0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m272352e0(@org.jetbrains.annotations.NotNull final w32.AbstractC78809a r14, @org.jetbrains.annotations.NotNull final z32.AbstractC86722e r15, androidx.compose.p019ui.Modifier r16, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super x42.AbstractC81561a, kotlin.Unit> r17, androidx.compose.runtime.InterfaceC3048a r18, final int r19, final int r20) {
        /*
            Method dump skipped, instructions count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z32.C86765z0.m272352e0(w32.a, z32.e, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f0 */
    public static final Unit m272354f0(InterfaceC74590v interfaceC74590v, AbstractC86722e abstractC86722e) {
        C78811c.m247480e(interfaceC74590v, abstractC86722e.getTripType());
        abstractC86722e.mo272224y3();
        return Unit.f159932a;
    }

    /* renamed from: g0 */
    public static final Unit m272356g0(AbstractC78809a abstractC78809a, AbstractC86722e abstractC86722e, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m272352e0(abstractC78809a, abstractC86722e, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: h0 */
    public static final void m272358h0(@NotNull final AbstractC86722e viewModel, @NotNull final C2749h3 state, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1672184930);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(viewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(state) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1672184930, i15, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.presentation.BagsSteppedToastMessages (BagsSteppedContainer.kt:669)");
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(206615428);
            boolean zMo12203Q = ((i15 & 14) == 4) | interfaceC3048aMo12172C.mo12203Q(coroutineScope) | ((i15 & 112) == 32);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new p(viewModel, coroutineScope, state, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O2, interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: z32.y0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86765z0.m272360i0(viewModel, state, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i0 */
    public static final Unit m272360i0(AbstractC86722e abstractC86722e, C2749h3 c2749h3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m272358h0(abstractC86722e, c2749h3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /* renamed from: j0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m272362j0(@org.jetbrains.annotations.NotNull final mp.FlightsStandardSwitchFragment r14, final boolean r15, androidx.compose.p019ui.Modifier r16, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r17, androidx.compose.runtime.InterfaceC3048a r18, final int r19, final int r20) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z32.C86765z0.m272362j0(mp.h6, boolean, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k0 */
    public static final Unit m272364k0(boolean z14) {
        return Unit.f159932a;
    }

    /* renamed from: l0 */
    public static final Unit m272366l0(Function1 function1, boolean z14) {
        function1.invoke(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* renamed from: m0 */
    public static final Unit m272368m0(FlightsStandardSwitchFragment flightsStandardSwitchFragment, boolean z14, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m272362j0(flightsStandardSwitchFragment, z14, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n0 */
    public static final void m272370n0(Modifier modifier, @NotNull final C2749h3 snackBarHostState, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        final Modifier modifier2;
        int i16;
        Intrinsics.checkNotNullParameter(snackBarHostState, "snackBarHostState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-419733367);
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
            i16 |= interfaceC3048aMo12172C.mo12268t(snackBarHostState) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-419733367, i16, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.presentation.FlightsBagsSelectionToast (BagsSteppedContainer.kt:687)");
            }
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier3);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C18467w0.m46480b(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), snackBarHostState, EnumC68193r.f272842d, interfaceC3048aMo12172C, (i16 & 112) | 384, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: z32.g0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86765z0.m272372o0(modifier2, snackBarHostState, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o0 */
    public static final Unit m272372o0(Modifier modifier, C2749h3 c2749h3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m272370n0(modifier, c2749h3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: r0 */
    public static final CharSequence m272378r0(EgdsStandardSwitch egdsStandardSwitch, boolean z14) {
        return z14 ? egdsStandardSwitch.getUncheckedDescription() : egdsStandardSwitch.getCheckedDescription();
    }

    /* renamed from: s0 */
    public static final AbstractC86722e m272380s0(C4098h1 c4098h1, InterfaceC3048a interfaceC3048a, int i14) {
        AbstractC86722e abstractC86722e;
        InterfaceC3048a interfaceC3048a2;
        interfaceC3048a.mo12271u(1107879826);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1107879826, i14, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.presentation.initializeBagDetailsViewModel (BagsSteppedContainer.kt:160)");
        }
        Set<String> setM18705c = c4098h1.m18705c();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = setM18705c.iterator();
        while (true) {
            abstractC86722e = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String name = AbstractC86722e.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (StringsKt.m130301U((String) next, name, false, 2, null)) {
                arrayList.add(next);
            }
        }
        String str = (String) CollectionsKt.firstOrNull(arrayList);
        if (str != null) {
            AbstractC4086d1 abstractC4086d1M18704b = c4098h1.m18704b(str);
            Intrinsics.m123813h(abstractC4086d1M18704b, "null cannot be cast to non-null type com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.presentation.BagDetailsViewModel");
            abstractC86722e = (AbstractC86722e) abstractC4086d1M18704b;
        }
        if (abstractC86722e == null) {
            final InterfaceC76873n interfaceC76873nMo184982c = ((InterfaceC59117a.a) interfaceC3048a.mo12231e(C66903q.m209711J())).create().mo184982c();
            final InterfaceC74575g interfaceC74575gContextInputProvider = ((InterfaceC59117a.a) interfaceC3048a.mo12231e(C66903q.m209711J())).create().contextInputProvider();
            interfaceC3048a.mo12271u(-1438811714);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC76873nMo184982c) | interfaceC3048a.mo12203Q(interfaceC74575gContextInputProvider);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: z32.u0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C86765z0.m272382t0(interfaceC76873nMo184982c, interfaceC74575gContextInputProvider);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C7471f c7471f = new C7471f(AbstractC86722e.class, (Function0) objMo12199O);
            String name2 = AbstractC86722e.class.getName();
            interfaceC3048a.mo12197N(1729797275);
            InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, 6);
            if (interfaceC4101i1M258235a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            interfaceC3048a2 = interfaceC3048a;
            AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(AbstractC86722e.class), interfaceC4101i1M258235a, name2, c7471f, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a2, 0, 0);
            interfaceC3048a2.mo12221Z();
            abstractC86722e = (AbstractC86722e) abstractC4086d1M258242e;
        } else {
            interfaceC3048a2 = interfaceC3048a;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a2.mo12262r();
        return abstractC86722e;
    }

    /* renamed from: t0 */
    public static final AbstractC86722e m272382t0(InterfaceC76873n interfaceC76873n, InterfaceC74575g interfaceC74575g) {
        return new C86724f(new C84760a(new C78818j(interfaceC76873n, interfaceC74575g)));
    }

    /* renamed from: u0 */
    public static final void m272384u0(@NotNull InterfaceC84103o0 coroutineScope, @NotNull C2738f2 bottomSheetDialogState) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(bottomSheetDialogState, "bottomSheetDialogState");
        C84086k.m264625d(coroutineScope, null, null, new q(bottomSheetDialogState, null), 3, null);
    }
}
