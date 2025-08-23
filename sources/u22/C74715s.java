package u22;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expediagroup.egds.components.core.composables.C18448p;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import cr.BaggageAncillaryDetailsLoadedQuery;
import dm0.PaidBaggageServiceFeePresented;
import du3.C23268a;
import er.FlightsAncillarySelectFragment;
import er.FlightsBaggageAvailableFlightLegSelectionFragment;
import io.ably.lib.transport.Defaults;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import m22.C46007f;
import md0.ContextInput;
import md3.AbstractC52073a;
import o22.AbstractC56850a;
import p22.C59373c;
import p415lq.ClientActionFragment;
import p415lq.EGDSTextFragment;
import p415lq.FlightsDialogFragment;
import p662v4.C77246a;
import p689w1.EnumC78664a;
import p692w4.AbstractC78835a;
import p714wr.EGDSStylizedTextFragment;
import p724x1.C81400d;
import p727x4.C81550a;
import p727x4.C81552c;
import p760y0.SnapshotStateMap;
import q22.FlightsCategorizedListSection;
import r22.C63597h;
import rz2.C66892f0;
import rz2.C66903q;
import s72.C68037m;
import s72.C68038n;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import v22.AncillaryPerTravellerListData;
import v22.ApplySameAncillaryCheckBox;
import v22.BagSelection;
import v22.BaggageDetailsData;
import v22.C77197g;
import v22.FlightsBaggageAncillaryDetailsContentData;
import v22.FlightsCategorizedListData;
import v22.JourneyAncillaryContentData;
import xv3.InterfaceC84103o0;

/* compiled from: BaggageAncillaryDetails.kt */
@Metadata(m122959d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u000f\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u0019\u0010\r\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a+\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a!\u0010\u001b\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a!\u0010\u001f\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001a\u001a\u00020\u0019H\u0003¢\u0006\u0004\b\u001f\u0010 \u001a\u0019\u0010#\u001a\u00020\u00062\b\u0010\"\u001a\u0004\u0018\u00010!H\u0001¢\u0006\u0004\b#\u0010$\u001a7\u0010+\u001a\u00020\u00062\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,\u001a\u0019\u0010.\u001a\u00020\u00062\b\u0010-\u001a\u0004\u0018\u00010\u001dH\u0003¢\u0006\u0004\b.\u0010/\u001aC\u00106\u001a\u00020\u00062\b\u00101\u001a\u0004\u0018\u0001002\u0006\u0010\u0003\u001a\u00020\u00022\f\u00103\u001a\b\u0012\u0004\u0012\u00020'022\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u000604H\u0003¢\u0006\u0004\b6\u00107\u001a!\u00109\u001a\u00020\u00062\b\u00108\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b9\u0010:\u001a\u001f\u0010>\u001a\u00020\u00062\u000e\u0010=\u001a\n\u0012\u0004\u0012\u00020<\u0018\u00010;H\u0003¢\u0006\u0004\b>\u0010?\u001a\u0017\u0010A\u001a\u00020\u00062\u0006\u0010@\u001a\u00020<H\u0003¢\u0006\u0004\bA\u0010B¨\u0006F²\u0006\f\u0010\u001a\u001a\u00020\u00198\nX\u008a\u0084\u0002²\u0006\u0014\u0010E\u001a\n\u0012\u0004\u0012\u00020D\u0018\u00010C8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lv22/h;", "flightsAncillary", "Landroidx/compose/ui/Modifier;", "modifier", "Lu22/o0;", "viewModel", "", "q", "(Lv22/h;Landroidx/compose/ui/Modifier;Lu22/o0;Landroidx/compose/runtime/a;II)V", "N", "(Landroidx/compose/runtime/a;I)V", "Lcr/b$g;", "fragments", "y", "(Lcr/b$g;Landroidx/compose/runtime/a;I)V", "Llq/a5;", "dialogData", "Ly0/x;", "", "", "dialogState", Defaults.ABLY_VERSION_PARAM, "(Llq/a5;Ly0/x;Landroidx/compose/runtime/a;I)V", "Lv22/i;", "section", "Lv22/f;", "bagSelection", "A", "(Lv22/i;Lv22/f;Landroidx/compose/runtime/a;I)V", "Lv22/m;", "journeyAncillaryData", "P", "(Lv22/m;Lv22/f;Landroidx/compose/runtime/a;I)V", "Lx1/d;", "weightConceptMessage", "L", "(Lx1/d;Landroidx/compose/runtime/a;I)V", "Lmd0/u40;", "contextInput", "Lw1/a;", "toggleableState", "Ltz2/v;", "tracking", "U", "(Lmd0/u40;Lw1/a;Lv22/m;Lu22/o0;Ltz2/v;)V", "journeyAncillaryContentData", "S", "(Lv22/m;Landroidx/compose/runtime/a;I)V", "Lv22/e;", "applySameAncillaryCheckBox", "Ln0/i1;", "toggleMutableState", "Lkotlin/Function1;", "onCheckChanged", "F", "(Lv22/e;Landroidx/compose/ui/Modifier;Ln0/i1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "additionalInfoText", "D", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "", "Lv22/l;", "listItem", "H", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "flightsCategorizedListData", "J", "(Lv22/l;Landroidx/compose/runtime/a;I)V", "Luz2/d;", "Lo22/a;", "currentFooterState", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: u22.s */
/* loaded from: classes19.dex */
public final class C74715s {

    /* compiled from: BaggageAncillaryDetails.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.ancillary.paidbags.BaggageAncillaryDetailsKt$JourneyAncillaryContentSuccess$1$1$1", m123675f = "BaggageAncillaryDetails.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: u22.s$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f302096d;

        /* renamed from: e */
        public final /* synthetic */ JourneyAncillaryContentData f302097e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f302098f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(JourneyAncillaryContentData journeyAncillaryContentData, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f302097e = journeyAncillaryContentData;
            this.f302098f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f302097e, this.f302098f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f302096d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<FlightsBaggageAvailableFlightLegSelectionFragment.EgcsDisplayAnalytic> listM242397d = this.f302097e.m242397d();
            InterfaceC74590v interfaceC74590v = this.f302098f;
            for (FlightsBaggageAvailableFlightLegSelectionFragment.EgcsDisplayAnalytic egcsDisplayAnalytic : listM242397d) {
                interfaceC74590v.track(new PaidBaggageServiceFeePresented(C77197g.m242379i(egcsDisplayAnalytic)), egcsDisplayAnalytic.getFlightsClickStreamAnalyticsFragment().getPayload());
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final void m234937A(final FlightsBaggageAncillaryDetailsContentData flightsBaggageAncillaryDetailsContentData, final BagSelection bagSelection, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        List<JourneyAncillaryContentData> listM242388b;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(465624461);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(flightsBaggageAncillaryDetailsContentData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(bagSelection) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(465624461, i16, -1, "com.eg.shareduicomponents.flights.ancillary.paidbags.BaggageJourneySections (BaggageAncillaryDetails.kt:178)");
            }
            interfaceC3048aMo12172C.mo12197N(1729797275);
            InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, 6);
            if (interfaceC4101i1M258235a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C74708o0.class), interfaceC4101i1M258235a, null, null, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a2, 0, 0);
            interfaceC3048a2.mo12221Z();
            final C74708o0 c74708o0 = (C74708o0) abstractC4086d1M258242e;
            final ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048a2, 0);
            FlightsAncillarySelectFragment journeySelect = flightsBaggageAncillaryDetailsContentData != null ? flightsBaggageAncillaryDetailsContentData.getJourneySelect() : null;
            interfaceC3048a2.mo12271u(-157981473);
            if (journeySelect != null) {
                Modifier modifierM7350m = C1998d1.m7350m(Modifier.INSTANCE, C18518c.f60317a.m48128C5(interfaceC3048a2, C18518c.f60318b), 0.0f, 2, null);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a2, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7350m);
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
                if (interfaceC3048a2.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a2.mo12250n();
                if (interfaceC3048a2.getInserting()) {
                    interfaceC3048a2.mo12213V(function0M14357a);
                } else {
                    interfaceC3048a2.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2044s c2044s = C2044s.f10280a;
                FlightsAncillarySelectFragment flightsAncillarySelectFragment = journeySelect;
                int selectedJourney = bagSelection.getSelectedJourney();
                interfaceC3048a2.mo12271u(939034425);
                boolean zMo12203Q = interfaceC3048a2.mo12203Q(c74708o0) | interfaceC3048a2.mo12203Q(contextInputM209675E);
                Object objMo12199O = interfaceC3048a2.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: u22.n
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C74715s.m234938B(c74708o0, contextInputM209675E, ((Integer) obj).intValue());
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                interfaceC3048a2.mo12262r();
                C59373c.m185779c(flightsAncillarySelectFragment, selectedJourney, (Function1) objMo12199O, interfaceC3048a2, 0, 0);
                interfaceC3048a2 = interfaceC3048a2;
                interfaceC3048a2.mo12244l();
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48128C5(interfaceC3048a2, C18518c.f60318b)), interfaceC3048a2, 0);
            JourneyAncillaryContentData journeyAncillaryContentData = (flightsBaggageAncillaryDetailsContentData == null || (listM242388b = flightsBaggageAncillaryDetailsContentData.m242388b()) == null) ? null : listM242388b.get(bagSelection.getSelectedJourney());
            if ((journeyAncillaryContentData != null ? journeyAncillaryContentData.getErrorMessage() : null) != null) {
                interfaceC3048a2.mo12271u(-601839574);
                m234955S(journeyAncillaryContentData, interfaceC3048a2, 0);
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048a2.mo12271u(-601714644);
                m234952P(journeyAncillaryContentData, bagSelection, interfaceC3048a2, i16 & 112);
                interfaceC3048a2.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: u22.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74715s.m234939C(flightsBaggageAncillaryDetailsContentData, bagSelection, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m234938B(C74708o0 c74708o0, ContextInput contextInput, int i14) {
        c74708o0.m234924W3(i14, contextInput);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m234939C(FlightsBaggageAncillaryDetailsContentData flightsBaggageAncillaryDetailsContentData, BagSelection bagSelection, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m234937A(flightsBaggageAncillaryDetailsContentData, bagSelection, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m234940D(final String str, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1368292288);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1368292288, i15, -1, "com.eg.shareduicomponents.flights.ancillary.paidbags.FlightsAdditionInfoText (BaggageAncillaryDetails.kt:343)");
            }
            if (str != null) {
                AbstractC52073a.c cVar = new AbstractC52073a.c(null, null, 0, null, 15, null);
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                C18465v0.m46468a(str, cVar, C1998d1.m7350m(modifier, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 2, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, c18518c.m48128C5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: u22.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74715s.m234941E(str, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m234941E(String str, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m234940D(str, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m234942F(final ApplySameAncillaryCheckBox applySameAncillaryCheckBox, final Modifier modifier, final InterfaceC53449i1<EnumC78664a> interfaceC53449i1, final Function1<? super EnumC78664a, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(125284062);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(applySameAncillaryCheckBox) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(125284062, i15, -1, "com.eg.shareduicomponents.flights.ancillary.paidbags.FlightsApplySameAncillaryCheckBox (BaggageAncillaryDetails.kt:328)");
            }
            if (applySameAncillaryCheckBox == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                String checkboxText = applySameAncillaryCheckBox.getCheckboxText();
                interfaceC3048aMo12172C.mo12271u(-569789619);
                if (checkboxText == null) {
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                } else {
                    C18448p.m46205g(checkboxText, C1998d1.m7350m(modifier, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null), interfaceC53449i1, false, false, null, null, null, function1, null, interfaceC3048aMo12172C, (i15 & 896) | ((i15 << 15) & 234881024), 760);
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                }
                interfaceC3048a2.mo12262r();
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48144E5(interfaceC3048a2, C18518c.f60318b)), interfaceC3048a2, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: u22.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74715s.m234943G(applySameAncillaryCheckBox, modifier, interfaceC53449i1, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final Unit m234943G(ApplySameAncillaryCheckBox applySameAncillaryCheckBox, Modifier modifier, InterfaceC53449i1 interfaceC53449i1, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m234942F(applySameAncillaryCheckBox, modifier, interfaceC53449i1, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m234944H(final List<FlightsCategorizedListData> list, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(261615020);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(261615020, i15, -1, "com.eg.shareduicomponents.flights.ancillary.paidbags.FlightsCategorizedListFragment (BaggageAncillaryDetails.kt:357)");
            }
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    m234946J((FlightsCategorizedListData) it.next(), interfaceC3048aMo12172C, 0);
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: u22.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74715s.m234945I(list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final Unit m234945I(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m234944H(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final void m234946J(final FlightsCategorizedListData flightsCategorizedListData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(592012187);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(flightsCategorizedListData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(592012187, i15, -1, "com.eg.shareduicomponents.flights.ancillary.paidbags.FlightsCategorizedListItem (BaggageAncillaryDetails.kt:364)");
            }
            Iterator<T> it = flightsCategorizedListData.m242393a().iterator();
            while (it.hasNext()) {
                C46007f.m144901k((FlightsCategorizedListSection) it.next(), C1998d1.m7350m(Modifier.INSTANCE, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null), interfaceC3048aMo12172C, 0, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: u22.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74715s.m234947K(flightsCategorizedListData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: K */
    public static final Unit m234947K(FlightsCategorizedListData flightsCategorizedListData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m234946J(flightsCategorizedListData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final void m234948L(final C81400d c81400d, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1247493933);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(c81400d) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1247493933, i15, -1, "com.eg.shareduicomponents.flights.ancillary.paidbags.FlightsWeightConceptText (BaggageAncillaryDetails.kt:270)");
            }
            if (c81400d != null) {
                Modifier.Companion companion = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48128C5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
                C18465v0.m46469b(c81400d, new AbstractC52073a.c(null, null, 0, null, 15, null), C1998d1.m7350m(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 2, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: u22.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74715s.m234949M(c81400d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: M */
    public static final Unit m234949M(C81400d c81400d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m234948L(c81400d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final void m234950N(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1982599881);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1982599881, i14, -1, "com.eg.shareduicomponents.flights.ancillary.paidbags.FooterShadow (BaggageAncillaryDetails.kt:111)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            AbstractC3154b0.Companion companion2 = AbstractC3154b0.INSTANCE;
            C18516a c18516a = C18516a.f60310a;
            int i15 = C18516a.f60311b;
            BoxKt.m7200a(C2043r1.m7574i(C2043r1.m7573h(C1882e.m6776b(companion, AbstractC3154b0.Companion.m13221m(companion2, C41063f.m123530q(Color.m13116j(c18516a.m47433am(interfaceC3048aMo12172C, i15)), Color.m13116j(c18516a.m47276Ul(interfaceC3048aMo12172C, i15))), 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), 0.0f, 1, null), C18518c.f60317a.m48469t5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: u22.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74715s.m234951O(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: O */
    public static final Unit m234951O(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m234950N(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final void m234952P(final JourneyAncillaryContentData journeyAncillaryContentData, final BagSelection bagSelection, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(853219399);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(journeyAncillaryContentData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(bagSelection) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(853219399, i15, -1, "com.eg.shareduicomponents.flights.ancillary.paidbags.JourneyAncillaryContentSuccess (BaggageAncillaryDetails.kt:218)");
            }
            final ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12197N(1729797275);
            InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, 6);
            if (interfaceC4101i1M258235a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C74708o0.class), interfaceC4101i1M258235a, null, null, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048aMo12172C, 0, 0);
            interfaceC3048aMo12172C.mo12221Z();
            final C74708o0 c74708o0 = (C74708o0) abstractC4086d1M258242e;
            InterfaceC53449i1<EnumC78664a> interfaceC53449i1M242402b = bagSelection.m242369a().get(bagSelection.getSelectedJourney()).m242402b();
            if (journeyAncillaryContentData != null) {
                Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
                if (objMo12231e == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                final InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
                Boolean bool = Boolean.TRUE;
                interfaceC3048aMo12172C.mo12271u(1434199715);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(journeyAncillaryContentData) | interfaceC3048aMo12172C.mo12203Q(tracking);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new a(journeyAncillaryContentData, tracking, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(bool, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
                String additionalInfoText = journeyAncillaryContentData.getAdditionalInfoText();
                Modifier.Companion companion = Modifier.INSTANCE;
                m234940D(additionalInfoText, companion, interfaceC3048aMo12172C, 48);
                ApplySameAncillaryCheckBox applySameAncillaryCheckBox = journeyAncillaryContentData.getApplySameAncillaryCheckBox();
                interfaceC3048aMo12172C.mo12271u(1434221762);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(contextInputM209675E) | interfaceC3048aMo12172C.mo12203Q(journeyAncillaryContentData) | interfaceC3048aMo12172C.mo12203Q(c74708o0) | interfaceC3048aMo12172C.mo12203Q(tracking);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: u22.d
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C74715s.m234953Q(contextInputM209675E, journeyAncillaryContentData, c74708o0, tracking, (EnumC78664a) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                m234942F(applySameAncillaryCheckBox, companion, interfaceC53449i1M242402b, (Function1) objMo12199O2, interfaceC3048aMo12172C, 48);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                m234944H(journeyAncillaryContentData.m242399f(), interfaceC3048aMo12172C, 0);
                m234948L(journeyAncillaryContentData.getWeightConceptMessage(), interfaceC3048aMo12172C, 0);
                C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                List<AncillaryPerTravellerListData> listM242395b = journeyAncillaryContentData.m242395b();
                if (listM242395b == null) {
                    listM242395b = C41063f.m123527n();
                }
                C74700k0.m234890f(listM242395b, bagSelection.getSelectedJourney(), bagSelection.m242369a().get(bagSelection.getSelectedJourney()), companion, interfaceC53449i1M242402b, interfaceC3048aMo12172C, 3072);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: u22.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74715s.m234954R(journeyAncillaryContentData, bagSelection, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Q */
    public static final Unit m234953Q(ContextInput contextInput, JourneyAncillaryContentData journeyAncillaryContentData, C74708o0 c74708o0, InterfaceC74590v interfaceC74590v, EnumC78664a toggleableState) {
        Intrinsics.checkNotNullParameter(toggleableState, "toggleableState");
        m234957U(contextInput, toggleableState, journeyAncillaryContentData, c74708o0, interfaceC74590v);
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m234954R(JourneyAncillaryContentData journeyAncillaryContentData, BagSelection bagSelection, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m234952P(journeyAncillaryContentData, bagSelection, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final void m234955S(final JourneyAncillaryContentData journeyAncillaryContentData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EGDSTextFragment errorMessage;
        EGDSStylizedTextFragment eGDSStylizedTextFragment;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1834498432);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(journeyAncillaryContentData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1834498432, i15, -1, "com.eg.shareduicomponents.flights.ancillary.paidbags.JourneyAncillaryDetailsFailureView (BaggageAncillaryDetails.kt:303)");
            }
            String text = null;
            m234944H(journeyAncillaryContentData != null ? journeyAncillaryContentData.m242399f() : null, interfaceC3048aMo12172C, 0);
            if (journeyAncillaryContentData != null && (errorMessage = journeyAncillaryContentData.getErrorMessage()) != null && (eGDSStylizedTextFragment = errorMessage.getEGDSStylizedTextFragment()) != null) {
                text = eGDSStylizedTextFragment.getText();
            }
            String str = text;
            if (str != null) {
                AbstractC52073a.c cVar = new AbstractC52073a.c(C68038n.m213519a(journeyAncillaryContentData.getErrorMessage().getEGDSStylizedTextFragment().getWeight()), C68037m.m213518a(journeyAncillaryContentData.getErrorMessage().getEGDSStylizedTextFragment().getTheme()), 0, null, 12, null);
                Modifier.Companion companion = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                C18465v0.m46468a(str, cVar, C1998d1.m7349l(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48128C5(interfaceC3048aMo12172C, i16)), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: u22.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74715s.m234956T(journeyAncillaryContentData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: T */
    public static final Unit m234956T(JourneyAncillaryContentData journeyAncillaryContentData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m234955S(journeyAncillaryContentData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final void m234957U(ContextInput contextInput, EnumC78664a enumC78664a, JourneyAncillaryContentData journeyAncillaryContentData, C74708o0 c74708o0, InterfaceC74590v interfaceC74590v) {
        List<ClientActionFragment.AnalyticsList> listM140951b;
        c74708o0.m234920S3(enumC78664a, contextInput);
        ApplySameAncillaryCheckBox applySameAncillaryCheckBox = journeyAncillaryContentData.getApplySameAncillaryCheckBox();
        ClientActionFragment clientAction = applySameAncillaryCheckBox != null ? applySameAncillaryCheckBox.getClientAction() : null;
        if (clientAction == null || (listM140951b = clientAction.m140951b()) == null) {
            return;
        }
        Iterator<T> it = listM140951b.iterator();
        while (it.hasNext()) {
            ClientSideAnalytics clientSideAnalytics = ((ClientActionFragment.AnalyticsList) it.next()).getClientSideAnalytics();
            InterfaceC74590v.a.m234672f(interfaceC74590v, C41405k.m130407J(clientSideAnalytics.getReferrerId(), "${selection}", enumC78664a == EnumC78664a.On ? "Checked" : "Unchecked", false, 4, null), clientSideAnalytics.getLinkName(), null, null, 12, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ed  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m234974q(@org.jetbrains.annotations.NotNull final v22.BaggageDetailsData r34, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r35, u22.C74708o0 r36, androidx.compose.runtime.InterfaceC3048a r37, final int r38, final int r39) {
        /*
            Method dump skipped, instructions count: 753
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u22.C74715s.m234974q(v22.h, androidx.compose.ui.Modifier, u22.o0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: r */
    public static final BagSelection m234975r(InterfaceC53426d3<BagSelection> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: s */
    public static final AbstractC76863d<AbstractC56850a> m234976s(InterfaceC53426d3<? extends AbstractC76863d<? extends AbstractC56850a>> interfaceC53426d3) {
        return (AbstractC76863d) interfaceC53426d3.getValue();
    }

    /* renamed from: t */
    public static final Unit m234977t(C74708o0 c74708o0, ContextInput contextInput) {
        c74708o0.m234913L3(contextInput);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m234978u(BaggageDetailsData baggageDetailsData, Modifier modifier, C74708o0 c74708o0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m234974q(baggageDetailsData, modifier, c74708o0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m234979v(FlightsDialogFragment flightsDialogFragment, SnapshotStateMap<String, Boolean> snapshotStateMap, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final FlightsDialogFragment flightsDialogFragment2;
        final SnapshotStateMap<String, Boolean> snapshotStateMap2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(983836632);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(flightsDialogFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(snapshotStateMap) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            flightsDialogFragment2 = flightsDialogFragment;
            snapshotStateMap2 = snapshotStateMap;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(983836632, i15, -1, "com.eg.shareduicomponents.flights.ancillary.paidbags.BaggageDialog (BaggageAncillaryDetails.kt:161)");
            }
            final ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12197N(1729797275);
            InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, 6);
            if (interfaceC4101i1M258235a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C74708o0.class), interfaceC4101i1M258235a, null, null, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048aMo12172C, 0, 0);
            interfaceC3048aMo12172C.mo12221Z();
            final C74708o0 c74708o0 = (C74708o0) abstractC4086d1M258242e;
            interfaceC3048aMo12172C.mo12271u(-1658722409);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c74708o0) | interfaceC3048aMo12172C.mo12203Q(contextInputM209675E);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: u22.p
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C74715s.m234980w(c74708o0, contextInputM209675E);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            flightsDialogFragment2 = flightsDialogFragment;
            snapshotStateMap2 = snapshotStateMap;
            C63597h.m198028k(flightsDialogFragment2, snapshotStateMap2, false, null, (Function0) objMo12199O, interfaceC3048aMo12172C, (i15 & 14) | 3072 | (i15 & 112), 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: u22.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74715s.m234981x(flightsDialogFragment2, snapshotStateMap2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m234980w(C74708o0 c74708o0, ContextInput contextInput) {
        c74708o0.m234925t3(contextInput);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m234981x(FlightsDialogFragment flightsDialogFragment, SnapshotStateMap snapshotStateMap, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m234979v(flightsDialogFragment, snapshotStateMap, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m234982y(final BaggageAncillaryDetailsLoadedQuery.FlightsAncillaryDialog flightsAncillaryDialog, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-784247661);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(flightsAncillaryDialog) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-784247661, i15, -1, "com.eg.shareduicomponents.flights.ancillary.paidbags.BaggageDialogWrapper (BaggageAncillaryDetails.kt:133)");
            }
            interfaceC3048aMo12172C.mo12197N(1729797275);
            InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, 6);
            if (interfaceC4101i1M258235a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C74708o0.class), interfaceC4101i1M258235a, null, null, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048aMo12172C, 0, 0);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12221Z();
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(((C74708o0) abstractC4086d1M258242e).m234904C3(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            FlightsDialogFragment flightsDialogFragmentM242377g = flightsAncillaryDialog != null ? C77197g.m242377g(flightsAncillaryDialog) : null;
            interfaceC3048aMo12172C.mo12271u(-900912417);
            if (flightsDialogFragmentM242377g != null) {
                m234979v(flightsDialogFragmentM242377g, (SnapshotStateMap) interfaceC53426d3M242495c.getValue(), interfaceC3048aMo12172C, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            FlightsDialogFragment flightsDialogFragmentM242382l = flightsAncillaryDialog != null ? C77197g.m242382l(flightsAncillaryDialog) : null;
            interfaceC3048aMo12172C.mo12271u(-900905601);
            if (flightsDialogFragmentM242382l != null) {
                m234979v(flightsDialogFragmentM242382l, (SnapshotStateMap) interfaceC53426d3M242495c.getValue(), interfaceC3048aMo12172C, 0);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            FlightsDialogFragment flightsDialogFragmentM242378h = flightsAncillaryDialog != null ? C77197g.m242378h(flightsAncillaryDialog) : null;
            if (flightsDialogFragmentM242378h != null) {
                m234979v(flightsDialogFragmentM242378h, (SnapshotStateMap) interfaceC53426d3M242495c.getValue(), interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: u22.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74715s.m234983z(flightsAncillaryDialog, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m234983z(BaggageAncillaryDetailsLoadedQuery.FlightsAncillaryDialog flightsAncillaryDialog, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m234982y(flightsAncillaryDialog, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
