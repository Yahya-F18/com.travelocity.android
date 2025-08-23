package z42;

import android.content.res.Resources;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material.C2736f0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3073a;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import c52.C7528h;
import c52.FlightDetailsLinkData;
import c52.FlightDetailsSheetData;
import c52.FlightsChangeFlightData;
import c52.FlightsJourneySummaryHeadingData;
import c52.FlightsJourneySummaryLoadedData;
import c52.FlightsSustainabilityBadge;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18449p0;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.components.core.composables.C18454s;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import d42.C21259g;
import d52.C21270a;
import dd3.EnumC21639b;
import dd3.EnumC21643f;
import du3.C23268a;
import e52.AbstractC24049c;
import e52.C24064h;
import e52.FlightsActionAnalytics;
import ge.EgdsHeading;
import ge.EgdsStandardBadge;
import iq1.C35325f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C20513v1;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.um0;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52075c;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAction;
import p415lq.FlightsAnalytics;
import p415lq.FlightsJourneyAmenities;
import p517pq.FlightsStandardFareFragment;
import p517pq.JourneySummaryLoadedFragment;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p714wr.FlightExperienceActionLinkFragment;
import p714wr.FlightResourceLinkActionFragment;
import p714wr.FlightsAdditionalInfoFragment;
import p714wr.FlightsJourneySectionsFragment;
import p714wr.FlightsToggle;
import p714wr.JourneyConnectionFragment;
import p714wr.JourneyDetailsExpandableFragment;
import qq1.C62931l;
import qr1.C62959d;
import qr1.C62963h;
import rz2.C66903q;
import s72.C68042r;
import tc3.AbstractC72106j;
import tc3.EnumC72099c;
import tc3.EnumC72105i;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import w12.EnumC78671a;
import xv3.InterfaceC84103o0;
import z42.C86806h0;

/* compiled from: FlightsJourneySummaryLoadedContainer.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\u001aW\u0010\r\u001a\u00020\u000b2\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001aa\u0010\u0014\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a%\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0017\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0017\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0003H\u0001¢\u0006\u0004\b \u0010!\u001a?\u0010&\u001a\u00020\u000b2\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\u00002\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b&\u0010'\u001aM\u0010.\u001a\u00020\u000b2\b\u0010)\u001a\u0004\u0018\u00010(2\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010+\u001a\u0004\u0018\u00010*2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,H\u0007¢\u0006\u0004\b.\u0010/\u001a'\u00102\u001a\u00020\u000b2\f\u00101\u001a\b\u0012\u0004\u0012\u0002000\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0003¢\u0006\u0004\b2\u00103\u001a\u0017\u00105\u001a\u00020\u000b2\u0006\u00104\u001a\u00020*H\u0003¢\u0006\u0004\b5\u00106\u001a\u0017\u00107\u001a\u00020\u000b2\u0006\u00104\u001a\u00020,H\u0003¢\u0006\u0004\b7\u00108\u001a\u0019\u00109\u001a\u00020\u000b2\b\u0010)\u001a\u0004\u0018\u00010(H\u0007¢\u0006\u0004\b9\u0010:\u001a\u0017\u0010;\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020(H\u0003¢\u0006\u0004\b;\u0010:\u001a#\u0010=\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020$2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0003¢\u0006\u0004\b=\u0010>¨\u0006A²\u0006\u000e\u0010?\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010@\u001a\u0004\u0018\u00010\u00038\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "Lc52/g;", "loadedList", "", "tripType", "Le52/h;", "actionHandler", "", "isExpanded", "Lkotlin/Function1;", "Lc52/b;", "", "onFlightDetailsLinkClick", "d0", "(Ljava/util/List;Ljava/lang/String;Le52/h;Ljava/lang/Boolean;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "legData", "", "legIndex", "Lc52/d;", "preloadCacheData", "T", "(Lc52/g;Le52/h;Ljava/lang/Boolean;ILjava/lang/String;Lkotlin/jvm/functions/Function1;Lc52/d;Landroidx/compose/runtime/a;II)V", "Lc52/a;", "flightDetailsLinkData", "Lkotlin/Function0;", "onClick", "y", "(Lc52/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "collapsedLabel", "Y", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "id", "o0", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)Z", "Lwr/w2$e;", "journeyParts", "Lc52/i;", "sustainabilityBadge", "g0", "(Ljava/util/List;Lc52/i;Ljava/lang/String;Le52/h;Landroidx/compose/runtime/a;II)V", "Lwr/gh$d;", "flightsConnection", "Lwr/p9$a;", "layoverInformation", "Lwr/j3;", "additionalInfo", "L", "(Lwr/gh$d;Lc52/i;Le52/h;Lwr/p9$a;Ljava/lang/String;Lwr/j3;Landroidx/compose/runtime/a;II)V", "Lwr/gh$c;", "flightInfoLinkList", "D", "(Ljava/util/List;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "information", "i0", "(Lwr/p9$a;Landroidx/compose/runtime/a;I)V", "B", "(Lwr/j3;Landroidx/compose/runtime/a;I)V", "P", "(Lwr/gh$d;Landroidx/compose/runtime/a;I)V", "a0", "data", "k0", "(Lc52/i;Le52/h;Landroidx/compose/runtime/a;II)V", "showExpanded", "url", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: z42.h0 */
/* loaded from: classes19.dex */
public final class C86806h0 {

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z42.h0$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f358376d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3673l0 c3673l0) {
            super(1);
            this.f358376d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f358376d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: z42.h0$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f358377d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f358378e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f358379f;

        /* renamed from: g */
        public final /* synthetic */ FlightsJourneySummaryLoadedData f358380g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f358381h;

        /* renamed from: i */
        public final /* synthetic */ int f358382i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53449i1 f358383j;

        /* renamed from: k */
        public final /* synthetic */ String f358384k;

        /* renamed from: l */
        public final /* synthetic */ C24064h f358385l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, FlightsJourneySummaryLoadedData flightsJourneySummaryLoadedData, Function1 function1, int i15, InterfaceC53449i1 interfaceC53449i1, String str, C24064h c24064h) {
            super(2);
            this.f358378e = constraintLayoutScope;
            this.f358379f = function0;
            this.f358380g = flightsJourneySummaryLoadedData;
            this.f358381h = function1;
            this.f358382i = i15;
            this.f358383j = interfaceC53449i1;
            this.f358384k = str;
            this.f358385l = c24064h;
            this.f358377d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            int i15;
            C3662g c3662g;
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            int helpersHashCode = this.f358378e.getHelpersHashCode();
            this.f358378e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f358378e;
            interfaceC3048a2.mo12271u(-1765575741);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            FlightsStandardFareFragment flightsStandardFareFragment = this.f358380g.getFlightsStandardFareFragment();
            FlightDetailsLinkData flightDetailsLinkDataM31496e = flightsStandardFareFragment != null ? C7528h.m31496e(flightsStandardFareFragment) : null;
            interfaceC3048a2.mo12271u(220141899);
            if (flightDetailsLinkDataM31496e != null) {
                interfaceC3048a2.mo12271u(1026015907);
                boolean zMo12268t = interfaceC3048a2.mo12268t(this.f358381h) | interfaceC3048a2.mo12203Q(flightsStandardFareFragment) | interfaceC3048a2.mo12283y(this.f358382i);
                Object objMo12199O = interfaceC3048a2.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new d(this.f358381h, flightsStandardFareFragment, this.f358382i);
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                interfaceC3048a2.mo12262r();
                C86806h0.m272513y(flightDetailsLinkDataM31496e, (Function0) objMo12199O, interfaceC3048a2, 0);
            }
            interfaceC3048a2.mo12262r();
            FlightsToggle flightsToggleM31499h = flightsStandardFareFragment != null ? C7528h.m31499h(flightsStandardFareFragment) : null;
            interfaceC3048a2.mo12271u(220151288);
            if (flightsToggleM31499h == null) {
                i15 = helpersHashCode;
                c3662g = c3662gM15584b;
            } else {
                String action = flightsToggleM31499h.getExpandActionable().getAction();
                String action2 = flightsToggleM31499h.getCollapseActionable().getAction();
                String accessibilityMessage = flightsToggleM31499h.getExpandActionable().getAccessibilityMessage();
                String accessibilityMessage2 = flightsToggleM31499h.getCollapseActionable().getAccessibilityMessage();
                EnumC72105i enumC72105i = EnumC72105i.f289076g;
                boolean zM272470W = C86806h0.m272470W(this.f358383j);
                if (C86806h0.m272470W(this.f358383j)) {
                    accessibilityMessage = accessibilityMessage2;
                }
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048a2.mo12271u(1026052442);
                Object objMo12199O2 = interfaceC3048a2.mo12199O();
                InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
                if (objMo12199O2 == companion2.m12453a()) {
                    objMo12199O2 = e.f358392d;
                    interfaceC3048a2.mo12187I(objMo12199O2);
                }
                interfaceC3048a2.mo12262r();
                Modifier modifierM15206a = C3519q2.m15206a(constraintLayoutScope.m15580o(companion, c3662gM15583a, (Function1) objMo12199O2), "FlightsJourneySummaryEGDSExpandoLink");
                interfaceC3048a2.mo12271u(1026061032);
                Object objMo12199O3 = interfaceC3048a2.mo12199O();
                if (objMo12199O3 == companion2.m12453a()) {
                    objMo12199O3 = new f(this.f358383j);
                    interfaceC3048a2.mo12187I(objMo12199O3);
                }
                interfaceC3048a2.mo12262r();
                i15 = helpersHashCode;
                c3662g = c3662gM15584b;
                C18454s.m46350a(action, action2, enumC72105i, modifierM15206a, false, zM272470W, accessibilityMessage, (Function1) objMo12199O3, C76975c.m241308e(1483613873, true, new g(this.f358380g, this.f358384k, this.f358385l), interfaceC3048a2, 54), interfaceC3048a, 113246592, 16);
                interfaceC3048a2 = interfaceC3048a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(220210544);
            FlightsChangeFlightData flightsChangeFlightDataM31493b = C7528h.m31493b(this.f358380g);
            FlightsAction action3 = flightsChangeFlightDataM31493b != null ? flightsChangeFlightDataM31493b.getAction() : null;
            interfaceC3048a2.mo12271u(220212758);
            if (action3 != null) {
                AbstractC72106j.c cVar = new AbstractC72106j.c(action3.getDisplayAction(), EnumC72105i.f289076g, false, false, 0.0f, 0, null, EnumC72099c.f289051e, 124, null);
                Modifier.Companion companion3 = Modifier.INSTANCE;
                interfaceC3048a2.mo12271u(533860188);
                boolean zMo12268t2 = interfaceC3048a2.mo12268t(c3662gM15583a) | interfaceC3048a2.mo12203Q(this.f358380g);
                Object objMo12199O4 = interfaceC3048a2.mo12199O();
                if (zMo12268t2 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new h(c3662gM15583a, this.f358380g);
                    interfaceC3048a2.mo12187I(objMo12199O4);
                }
                interfaceC3048a2.mo12262r();
                Modifier modifierM7352o = C1998d1.m7352o(C3519q2.m15206a(constraintLayoutScope.m15580o(companion3, c3662g, (Function1) objMo12199O4), "FlightsJourneySummaryChangeFlight"), 0.0f, C18518c.f60317a.m48156G1(interfaceC3048a2, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                interfaceC3048a2.mo12271u(533882478);
                boolean zMo12203Q = interfaceC3048a2.mo12203Q(action3);
                Object objMo12199O5 = interfaceC3048a2.mo12199O();
                if (zMo12203Q || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O5 = new i(action3);
                    interfaceC3048a2.mo12187I(objMo12199O5);
                }
                interfaceC3048a2.mo12262r();
                Modifier modifierM241498f = C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O5, 1, null);
                interfaceC3048a2.mo12271u(533900720);
                boolean zMo12203Q2 = interfaceC3048a2.mo12203Q(this.f358385l) | interfaceC3048a2.mo12203Q(action3) | interfaceC3048a2.mo12203Q(this.f358380g) | interfaceC3048a2.mo12283y(this.f358382i);
                Object objMo12199O6 = interfaceC3048a2.mo12199O();
                if (zMo12203Q2 || objMo12199O6 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O6 = new j(this.f358385l, action3, this.f358380g, this.f358382i);
                    interfaceC3048a2.mo12187I(objMo12199O6);
                }
                interfaceC3048a2.mo12262r();
                C18409b0.m45711a(cVar, modifierM241498f, (Function0) objMo12199O6, false, interfaceC3048a2, AbstractC72106j.c.f289105k, 8);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12262r();
            if (this.f358378e.getHelpersHashCode() != i15) {
                this.f358379f.invoke();
            }
        }
    }

    /* compiled from: FlightsJourneySummaryLoadedContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightsinfosite.journeysummary.FlightsJourneySummaryLoadedContainerKt$FlightsJourneySummaryExpandableContainer$2$1", m123675f = "FlightsJourneySummaryLoadedContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: z42.h0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f358386d;

        /* renamed from: e */
        public final /* synthetic */ FlightsJourneySummaryLoadedData f358387e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f358388f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(FlightsJourneySummaryLoadedData flightsJourneySummaryLoadedData, InterfaceC74590v interfaceC74590v, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f358387e = flightsJourneySummaryLoadedData;
            this.f358388f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f358387e, this.f358388f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<JourneySummaryLoadedFragment.OnViewedAnalyticsList> listM31491e;
            C23268a.m68194g();
            if (this.f358386d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            FlightsJourneySummaryLoadedData flightsJourneySummaryLoadedData = this.f358387e;
            if (flightsJourneySummaryLoadedData != null && (listM31491e = flightsJourneySummaryLoadedData.m31491e()) != null) {
                InterfaceC74590v interfaceC74590v = this.f358388f;
                Iterator<T> it = listM31491e.iterator();
                while (it.hasNext()) {
                    C68042r.m213549l(interfaceC74590v, C21270a.m62459b(((JourneySummaryLoadedFragment.OnViewedAnalyticsList) it.next()).getFlightsClientSideAnalyticsFragment()));
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsJourneySummaryLoadedContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z42.h0$d */
    public static final class d implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<FlightDetailsSheetData, Unit> f358389d;

        /* renamed from: e */
        public final /* synthetic */ FlightsStandardFareFragment f358390e;

        /* renamed from: f */
        public final /* synthetic */ int f358391f;

        /* JADX WARN: Multi-variable type inference failed */
        public d(Function1<? super FlightDetailsSheetData, Unit> function1, FlightsStandardFareFragment flightsStandardFareFragment, int i14) {
            this.f358389d = function1;
            this.f358390e = flightsStandardFareFragment;
            this.f358391f = i14;
        }

        /* renamed from: a */
        public final void m272515a() {
            this.f358389d.invoke(C7528h.m31497f(this.f358390e, this.f358391f));
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m272515a();
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightsJourneySummaryLoadedContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z42.h0$e */
    public static final class e implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final e f358392d = new e();

        /* renamed from: a */
        public final void m272516a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m272516a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightsJourneySummaryLoadedContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z42.h0$f */
    public static final class f implements Function1<Boolean, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f358393d;

        public f(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f358393d = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m272517a(boolean z14) {
            C86806h0.m272471X(this.f358393d, z14);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m272517a(bool.booleanValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightsJourneySummaryLoadedContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z42.h0$g */
    public static final class g implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ FlightsJourneySummaryLoadedData f358394d;

        /* renamed from: e */
        public final /* synthetic */ String f358395e;

        /* renamed from: f */
        public final /* synthetic */ C24064h f358396f;

        public g(FlightsJourneySummaryLoadedData flightsJourneySummaryLoadedData, String str, C24064h c24064h) {
            this.f358394d = flightsJourneySummaryLoadedData;
            this.f358395e = str;
            this.f358396f = c24064h;
        }

        /* renamed from: a */
        public final void m272518a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1483613873, i14, -1, "com.eg.shareduicomponents.flights.flightsinfosite.journeysummary.FlightsJourneySummaryExpandableContainer.<anonymous>.<anonymous>.<anonymous> (FlightsJourneySummaryLoadedContainer.kt:231)");
            }
            C86806h0.m272487g0(C7528h.m31500i(this.f358394d.getFlightsStandardFareFragment()), C7528h.m31503l(this.f358394d.getFlightsStandardFareFragment()), this.f358395e, this.f358396f, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m272518a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightsJourneySummaryLoadedContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z42.h0$h */
    public static final class h implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f358397d;

        /* renamed from: e */
        public final /* synthetic */ FlightsJourneySummaryLoadedData f358398e;

        public h(C3662g c3662g, FlightsJourneySummaryLoadedData flightsJourneySummaryLoadedData) {
            this.f358397d = c3662g;
            this.f358398e = flightsJourneySummaryLoadedData;
        }

        /* renamed from: a */
        public final void m272519a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f358397d.getTop(), 0.0f, 0.0f, 6, null);
            if (this.f358398e.getFlightsStandardFareFragment() != null) {
                InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            } else {
                InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m272519a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightsJourneySummaryLoadedContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z42.h0$i */
    public static final class i implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ FlightsAction f358399d;

        public i(FlightsAction flightsAction) {
            this.f358399d = flightsAction;
        }

        /* renamed from: a */
        public final void m272520a(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            String accessibilityMessage = this.f358399d.getAccessibilityMessage();
            if (accessibilityMessage != null) {
                C77035t.m241632d0(semantics, accessibilityMessage);
            }
            C77035t.m241640h0(semantics, true);
            C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            m272520a(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightsJourneySummaryLoadedContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z42.h0$j */
    public static final class j implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C24064h f358400d;

        /* renamed from: e */
        public final /* synthetic */ FlightsAction f358401e;

        /* renamed from: f */
        public final /* synthetic */ FlightsJourneySummaryLoadedData f358402f;

        /* renamed from: g */
        public final /* synthetic */ int f358403g;

        public j(C24064h c24064h, FlightsAction flightsAction, FlightsJourneySummaryLoadedData flightsJourneySummaryLoadedData, int i14) {
            this.f358400d = c24064h;
            this.f358401e = flightsAction;
            this.f358402f = flightsJourneySummaryLoadedData;
            this.f358403g = i14;
        }

        /* renamed from: a */
        public final void m272521a() {
            FlightsAnalytics flightsAnalytics;
            C24064h c24064h = this.f358400d;
            if (c24064h != null) {
                FlightsAction.DisplayAnalytics displayAnalytics = this.f358401e.getDisplayAnalytics();
                c24064h.mo70884b(new AbstractC24049c.FlightsNavigateToSearchResults(new FlightsActionAnalytics(null, (displayAnalytics == null || (flightsAnalytics = displayAnalytics.getFlightsAnalytics()) == null) ? null : C21270a.m62458a(flightsAnalytics), null, 5, null), this.f358401e, this.f358402f.getFlightsBargainFareFragment() != null ? 0 : this.f358403g));
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m272521a();
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z42.h0$k */
    public static final class k extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f358404d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(C3673l0 c3673l0) {
            super(1);
            this.f358404d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f358404d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: z42.h0$l */
    public static final class l extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f358405d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f358406e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f358407f;

        /* renamed from: g */
        public final /* synthetic */ String f358408g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, String str) {
            super(2);
            this.f358406e = constraintLayoutScope;
            this.f358407f = function0;
            this.f358408g = str;
            this.f358405d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* JADX WARN: Type inference failed for: r12v1 */
        /* JADX WARN: Type inference failed for: r12v2, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r12v3 */
        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            ?? r122;
            InterfaceC3048a interfaceC3048a2;
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f358406e.getHelpersHashCode();
            this.f358406e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f358406e;
            interfaceC3048a.mo12271u(592959485);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            if (C86806h0.m272503o0(EnumC78671a.f322510e3.getId(), interfaceC3048a, 0)) {
                interfaceC3048a.mo12271u(593072820);
                AbstractC72106j.c cVar = new AbstractC72106j.c(this.f358408g, EnumC72105i.f289076g, false, false, 0.0f, 0, null, 116, null);
                Modifier modifierM7350m = C1998d1.m7350m(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b), 1, null);
                interfaceC3048a.mo12271u(850425394);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = m.f358409d;
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C18409b0.m45711a(cVar, modifierM7350m, (Function0) objMo12199O, false, interfaceC3048a, AbstractC72106j.c.f289105k | 384, 8);
                interfaceC3048a2 = interfaceC3048a;
                interfaceC3048a2.mo12262r();
                i15 = helpersHashCode;
                r122 = 0;
            } else {
                interfaceC3048a.mo12271u(593433939);
                EnumC72105i enumC72105i = EnumC72105i.f289076g;
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048a.mo12271u(850436041);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
                if (objMo12199O2 == companion2.m12453a()) {
                    objMo12199O2 = n.f358410d;
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM12816a = C3073a.m12816a(C3519q2.m15206a(constraintLayoutScope.m15580o(companion, c3662gM15583a, (Function1) objMo12199O2), "FlightsJourneySummaryEGDSExpandoLink"), C2736f0.f14579a.m10792b(interfaceC3048a, C2736f0.f14580b));
                String str = this.f358408g;
                interfaceC3048a.mo12271u(850444883);
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (objMo12199O3 == companion2.m12453a()) {
                    objMo12199O3 = o.f358411d;
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                interfaceC3048a.mo12262r();
                i15 = helpersHashCode;
                r122 = 0;
                C18454s.m46351b(str, str, enumC72105i, modifierM12816a, false, false, (Function1) objMo12199O3, C86791a.f358336a.m272443a(), interfaceC3048a, 14352768, 16);
                interfaceC3048a2 = interfaceC3048a;
                interfaceC3048a2.mo12262r();
            }
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48156G1(interfaceC3048a2, C18518c.f60318b), 0.0f, 0.0f, 13, null), "FlightsJourneySummaryLoadingSkeleton");
            interfaceC3048a2.mo12271u(850453731);
            boolean zMo12268t = interfaceC3048a2.mo12268t(c3662gM15583a);
            Object objMo12199O4 = interfaceC3048a2.mo12199O();
            if (zMo12268t || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new p(c3662gM15583a);
                interfaceC3048a2.mo12187I(objMo12199O4);
            }
            interfaceC3048a2.mo12262r();
            Modifier modifierM15580o = constraintLayoutScope.m15580o(modifierM15206a, c3662gM15584b, (Function1) objMo12199O4);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), r122);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, r122);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM15580o);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C18449p0.m46231a(EnumC21643f.f74847e, EnumC21639b.f74831e, null, interfaceC3048a2, 54, 4);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12262r();
            if (this.f358406e.getHelpersHashCode() != i15) {
                this.f358407f.invoke();
            }
        }
    }

    /* compiled from: FlightsJourneySummaryLoadedContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z42.h0$n */
    public static final class n implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final n f358410d = new n();

        /* renamed from: a */
        public final void m272523a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m272523a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightsJourneySummaryLoadedContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z42.h0$p */
    public static final class p implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f358412d;

        public p(C3662g c3662g) {
            this.f358412d = c3662g;
        }

        /* renamed from: a */
        public final void m272525a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f358412d.getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m272525a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightsJourneySummaryLoadedContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightsinfosite.journeysummary.FlightsJourneySummaryLoadedContainerKt$FlightsJourneySummaryInformation$1$1", m123675f = "FlightsJourneySummaryLoadedContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: z42.h0$q */
    public static final class q extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f358413d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f358414e;

        /* renamed from: f */
        public final /* synthetic */ JourneyConnectionFragment.FlightsConnection f358415f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(InterfaceC74590v interfaceC74590v, JourneyConnectionFragment.FlightsConnection flightsConnection, Continuation<? super q> continuation) {
            super(2, continuation);
            this.f358414e = interfaceC74590v;
            this.f358415f = flightsConnection;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new q(this.f358414e, this.f358415f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlightsJourneyAmenities flightsJourneyAmenities;
            FlightsJourneyAmenities.Analytics analytics;
            FlightsAnalytics flightsAnalytics;
            C23268a.m68194g();
            if (this.f358413d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC74590v interfaceC74590v = this.f358414e;
            JourneyConnectionFragment.JourneyAmenities journeyAmenities = this.f358415f.getJourneyAmenities();
            C68042r.m213549l(interfaceC74590v, (journeyAmenities == null || (flightsJourneyAmenities = journeyAmenities.getFlightsJourneyAmenities()) == null || (analytics = flightsJourneyAmenities.getAnalytics()) == null || (flightsAnalytics = analytics.getFlightsAnalytics()) == null) ? null : C21270a.m62458a(flightsAnalytics));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((q) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsJourneySummaryLoadedContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: z42.h0$r */
    public static final class r implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<FlightsJourneySummaryLoadedData> f358416d;

        /* renamed from: e */
        public final /* synthetic */ String f358417e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f358418f;

        /* renamed from: g */
        public final /* synthetic */ C24064h f358419g;

        /* renamed from: h */
        public final /* synthetic */ Boolean f358420h;

        /* renamed from: i */
        public final /* synthetic */ Function1<FlightDetailsSheetData, Unit> f358421i;

        /* compiled from: FlightsJourneySummaryLoadedContainer.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightsinfosite.journeysummary.FlightsJourneySummaryLoadedContainerKt$FlightsJourneySummaryLoadedContainer$3$1$1$1$2$1", m123675f = "FlightsJourneySummaryLoadedContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: z42.h0$r$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f358422d;

            /* renamed from: e */
            public final /* synthetic */ String f358423e;

            /* renamed from: f */
            public final /* synthetic */ FlightsJourneySummaryLoadedData f358424f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC74590v f358425g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, FlightsJourneySummaryLoadedData flightsJourneySummaryLoadedData, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f358423e = str;
                this.f358424f = flightsJourneySummaryLoadedData;
                this.f358425g = interfaceC74590v;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f358423e, this.f358424f, this.f358425g, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                List<JourneySummaryLoadedFragment.EgcsDisplayAnalytic> listM31487a;
                C23268a.m68194g();
                if (this.f358422d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                String str = this.f358423e;
                if (str != null) {
                    FlightsJourneySummaryLoadedData flightsJourneySummaryLoadedData = this.f358424f;
                    InterfaceC74590v interfaceC74590v = this.f358425g;
                    if (flightsJourneySummaryLoadedData != null && (listM31487a = flightsJourneySummaryLoadedData.m31487a()) != null) {
                        C21259g.m62426n(listM31487a, interfaceC74590v, str);
                    }
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public r(List<FlightsJourneySummaryLoadedData> list, String str, InterfaceC74590v interfaceC74590v, C24064h c24064h, Boolean bool, Function1<? super FlightDetailsSheetData, Unit> function1) {
            this.f358416d = list;
            this.f358417e = str;
            this.f358418f = interfaceC74590v;
            this.f358419g = c24064h;
            this.f358420h = bool;
            this.f358421i = function1;
        }

        /* renamed from: i */
        public static final Unit m272528i(EgdsStandardBadge egdsStandardBadge, InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            String accessibility = egdsStandardBadge.getAccessibility();
            if (accessibility == null) {
                accessibility = "";
            }
            C77035t.m241632d0(clearAndSetSemantics, accessibility);
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m272529k(EgdsStandardBadge egdsStandardBadge, InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            String accessibility = egdsStandardBadge.getAccessibility();
            if (accessibility == null) {
                accessibility = "";
            }
            C77035t.m241632d0(clearAndSetSemantics, accessibility);
            return Unit.f159932a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v20 */
        /* JADX WARN: Type inference failed for: r1v21, types: [java.lang.Iterable] */
        /* JADX WARN: Type inference failed for: r1v25, types: [java.util.ArrayList, java.util.Collection] */
        /* renamed from: h */
        public final void m272530h(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            FlightsStandardFareFragment flightsStandardFareFragment;
            ?? arrayList;
            boolean z14;
            float fM48128C5;
            FlightsStandardFareFragment flightsStandardFareFragment2;
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-411039427, i14, -1, "com.eg.shareduicomponents.flights.flightsinfosite.journeysummary.FlightsJourneySummaryLoadedContainer.<anonymous>.<anonymous> (FlightsJourneySummaryLoadedContainer.kt:100)");
            }
            Modifier modifierM7348k = C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48144E5(interfaceC3048a2, C18518c.f60318b));
            List<FlightsJourneySummaryLoadedData> list = this.f358416d;
            String str = this.f358417e;
            InterfaceC74590v interfaceC74590v = this.f358418f;
            C24064h c24064h = this.f358419g;
            Boolean bool = this.f358420h;
            Function1<FlightDetailsSheetData, Unit> function1 = this.f358421i;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a2, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7348k);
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
            interfaceC3048a2.mo12271u(-82027986);
            int i15 = 0;
            for (Object obj : list) {
                int i16 = i15 + 1;
                if (i15 < 0) {
                    C41063f.m123537x();
                }
                FlightsJourneySummaryLoadedData flightsJourneySummaryLoadedData = (FlightsJourneySummaryLoadedData) obj;
                List<FlightsStandardFareFragment.Badge> listM190029a = (flightsJourneySummaryLoadedData == null || (flightsStandardFareFragment2 = flightsJourneySummaryLoadedData.getFlightsStandardFareFragment()) == null) ? null : flightsStandardFareFragment2.m190029a();
                interfaceC3048a2.mo12271u(-82027171);
                int i17 = 10;
                if (listM190029a != null) {
                    List<FlightsStandardFareFragment.Badge> list2 = listM190029a;
                    ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
                    for (FlightsStandardFareFragment.Badge badge : list2) {
                        interfaceC3048a2.mo12271u(-194084483);
                        final EgdsStandardBadge egdsStandardBadgeM31504m = C7528h.m31504m(badge.getFlightsStandardBadgeFragment());
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        C18518c c18518c = C18518c.f60317a;
                        int i18 = C18518c.f60318b;
                        Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion2, 0.0f, c18518c.m48517z5(interfaceC3048a2, i18), c18518c.m48112A5(interfaceC3048a2, i18), 0.0f, 9, null), "FlightsJourneySummaryNEW_FLIGHT_RESHOP");
                        interfaceC3048a2.mo12271u(696904654);
                        boolean zMo12203Q = interfaceC3048a2.mo12203Q(egdsStandardBadgeM31504m);
                        Object objMo12199O = interfaceC3048a2.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function1() { // from class: z42.i0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return C86806h0.r.m272528i(egdsStandardBadgeM31504m, (InterfaceC77038w) obj2);
                                }
                            };
                            interfaceC3048a2.mo12187I(objMo12199O);
                        }
                        interfaceC3048a2.mo12262r();
                        Modifier modifierM241495c = C77028m.m241495c(modifierM15206a, (Function1) objMo12199O);
                        ArrayList arrayList3 = arrayList2;
                        C35325f.m105605c(modifierM241495c, egdsStandardBadgeM31504m, null, interfaceC3048a2, 0, 4);
                        interfaceC3048a2.mo12262r();
                        arrayList3.add(Unit.f159932a);
                        arrayList2 = arrayList3;
                        i17 = 10;
                        flightsJourneySummaryLoadedData = flightsJourneySummaryLoadedData;
                        c24064h = c24064h;
                        bool = bool;
                    }
                }
                FlightsJourneySummaryLoadedData flightsJourneySummaryLoadedData2 = flightsJourneySummaryLoadedData;
                C24064h c24064h2 = c24064h;
                Boolean bool2 = bool;
                int i19 = i17;
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12271u(-194054134);
                boolean zMo12268t = interfaceC3048a2.mo12268t(str) | interfaceC3048a2.mo12203Q(flightsJourneySummaryLoadedData2) | interfaceC3048a2.mo12203Q(interfaceC74590v);
                Object objMo12199O2 = interfaceC3048a2.mo12199O();
                if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    flightsStandardFareFragment = null;
                    objMo12199O2 = new a(str, flightsJourneySummaryLoadedData2, interfaceC74590v, null);
                    interfaceC3048a2.mo12187I(objMo12199O2);
                } else {
                    flightsStandardFareFragment = null;
                }
                interfaceC3048a2.mo12262r();
                C90423g0.m167427g(str, (Function2) objMo12199O2, interfaceC3048a2, 0);
                C86807i.m272541k(flightsJourneySummaryLoadedData2 != null ? flightsJourneySummaryLoadedData2.getHeadingData() : flightsStandardFareFragment, interfaceC3048a2, 0);
                List<JourneyDetailsExpandableFragment.Badge> listM31492a = C7528h.m31492a(flightsJourneySummaryLoadedData2 != null ? flightsJourneySummaryLoadedData2.getFlightsStandardFareFragment() : flightsStandardFareFragment);
                if (listM31492a != null) {
                    List<JourneyDetailsExpandableFragment.Badge> list3 = listM31492a;
                    arrayList = new ArrayList(C41064g.m123540y(list3, i19));
                    Iterator it4 = list3.iterator();
                    while (it4.hasNext()) {
                        arrayList.add(C7528h.m31504m(((JourneyDetailsExpandableFragment.Badge) it4.next()).getFlightsStandardBadgeFragment()));
                    }
                } else {
                    arrayList = flightsStandardFareFragment;
                }
                interfaceC3048a2.mo12271u(-81978689);
                if (arrayList != 0) {
                    for (final EgdsStandardBadge egdsStandardBadge : arrayList) {
                        Modifier.Companion companion3 = Modifier.INSTANCE;
                        C18518c c18518c2 = C18518c.f60317a;
                        int i24 = C18518c.f60318b;
                        Modifier modifierM15206a2 = C3519q2.m15206a(C1998d1.m7352o(companion3, 0.0f, c18518c2.m48517z5(interfaceC3048a2, i24), c18518c2.m48112A5(interfaceC3048a2, i24), 0.0f, 9, null), "Sustainability-Badge");
                        interfaceC3048a2.mo12271u(-1688780873);
                        boolean zMo12203Q2 = interfaceC3048a2.mo12203Q(egdsStandardBadge);
                        Object objMo12199O3 = interfaceC3048a2.mo12199O();
                        if (zMo12203Q2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O3 = new Function1() { // from class: z42.j0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return C86806h0.r.m272529k(egdsStandardBadge, (InterfaceC77038w) obj2);
                                }
                            };
                            interfaceC3048a2.mo12187I(objMo12199O3);
                        }
                        interfaceC3048a2.mo12262r();
                        C35325f.m105605c(C77028m.m241495c(modifierM15206a2, (Function1) objMo12199O3), egdsStandardBadge, null, interfaceC3048a2, 0, 4);
                        interfaceC3048a2 = interfaceC3048a;
                    }
                }
                interfaceC3048a.mo12262r();
                Function1<FlightDetailsSheetData, Unit> function12 = function1;
                String str2 = str;
                int i25 = i15;
                FlightsStandardFareFragment flightsStandardFareFragment3 = flightsStandardFareFragment;
                C86806h0.m272467T(flightsJourneySummaryLoadedData2, c24064h2, bool2, i25, str2, function12, null, interfaceC3048a, 0, 64);
                interfaceC3048a2 = interfaceC3048a;
                interfaceC3048a2.mo12271u(-81945327);
                if (list.size() <= 1 || i25 >= list.size() - 1) {
                    z14 = false;
                } else {
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    if (flightsJourneySummaryLoadedData2 != null) {
                        flightsStandardFareFragment3 = flightsJourneySummaryLoadedData2.getFlightsStandardFareFragment();
                    }
                    if (flightsStandardFareFragment3 != null) {
                        interfaceC3048a2.mo12271u(-1718910872);
                        fM48128C5 = C18518c.f60317a.m48517z5(interfaceC3048a2, C18518c.f60318b);
                        interfaceC3048a2.mo12262r();
                    } else {
                        interfaceC3048a2.mo12271u(-1718805720);
                        fM48128C5 = C18518c.f60317a.m48128C5(interfaceC3048a2, C18518c.f60318b);
                        interfaceC3048a2.mo12262r();
                    }
                    z14 = false;
                    C18452r.m46347a(C3519q2.m15206a(C1998d1.m7352o(companion4, 0.0f, fM48128C5, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048a2, C18518c.f60318b), 5, null), "FlightsJourneySummaryEGDSDivider"), interfaceC3048a2, 0);
                }
                interfaceC3048a2.mo12262r();
                c24064h = c24064h2;
                bool = bool2;
                function1 = function12;
                i15 = i16;
                str = str2;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m272530h(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightsJourneySummaryLoadedContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightsinfosite.journeysummary.FlightsJourneySummaryLoadedContainerKt$FlightsSustainabilityInfo$1$1", m123675f = "FlightsJourneySummaryLoadedContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: z42.h0$s */
    public static final class s extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f358426d;

        /* renamed from: e */
        public final /* synthetic */ FlightsSustainabilityBadge f358427e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f358428f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(FlightsSustainabilityBadge flightsSustainabilityBadge, InterfaceC74590v interfaceC74590v, Continuation<? super s> continuation) {
            super(2, continuation);
            this.f358427e = flightsSustainabilityBadge;
            this.f358428f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new s(this.f358427e, this.f358428f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f358426d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<JourneyDetailsExpandableFragment.DisplayAnalytic> listM31508b = this.f358427e.m31508b();
            if (listM31508b != null) {
                InterfaceC74590v interfaceC74590v = this.f358428f;
                Iterator<T> it = listM31508b.iterator();
                while (it.hasNext()) {
                    C68042r.m213549l(interfaceC74590v, C21270a.m62459b(((JourneyDetailsExpandableFragment.DisplayAnalytic) it.next()).getFlightsClientSideAnalyticsFragment()));
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((s) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final Unit m272448A(FlightDetailsLinkData flightDetailsLinkData, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m272513y(flightDetailsLinkData, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m272449B(final FlightsAdditionalInfoFragment flightsAdditionalInfoFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-543713343);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(flightsAdditionalInfoFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-543713343, i15, -1, "com.eg.shareduicomponents.flights.flightsinfosite.journeysummary.FlightsAdditionalInfoContainer (FlightsJourneySummaryLoadedContainer.kt:552)");
            }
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
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier.Companion companion3 = companion;
            C18452r.m46347a(C1998d1.m7352o(companion, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 5, null), interfaceC3048aMo12172C, 0);
            String durationAndStop = flightsAdditionalInfoFragment.getDurationAndStop();
            AbstractC52073a.c cVar = new AbstractC52073a.c(null, null, 0, null, 15, null);
            int i17 = AbstractC52073a.c.f208127f;
            int i18 = 0;
            int i19 = i16;
            C18465v0.m46468a(durationAndStop, cVar, null, 0, 0, null, interfaceC3048aMo12172C, i17 << 3, 60);
            String nextFlightOriginAirport = flightsAdditionalInfoFragment.getNextFlightOriginAirport();
            interfaceC3048aMo12172C.mo12271u(-1492852532);
            if (nextFlightOriginAirport != null) {
                AbstractC52073a.c cVar2 = new AbstractC52073a.c(null, EnumC52075c.f208137h, 0, null, 13, null);
                Modifier modifierM7352o = C1998d1.m7352o(companion3, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i19), 0.0f, 0.0f, 13, null);
                companion3 = companion3;
                i19 = i19;
                i18 = 0;
                C18465v0.m46468a(nextFlightOriginAirport, cVar2, modifierM7352o, 0, 0, null, interfaceC3048aMo12172C, i17 << 3, 56);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18452r.m46347a(C1998d1.m7352o(companion3, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i19), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, i18);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: z42.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86806h0.m272450C(flightsAdditionalInfoFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m272450C(FlightsAdditionalInfoFragment flightsAdditionalInfoFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m272449B(flightsAdditionalInfoFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m272451D(final List<JourneyConnectionFragment.FlightInfoLink> list, final String str, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        final InterfaceC53449i1 interfaceC53449i1;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(211657031);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(211657031, i15, -1, "com.eg.shareduicomponents.flights.flightsinfosite.journeysummary.FlightsInfoLinkAndLabel (FlightsJourneySummaryLoadedContainer.kt:467)");
            }
            final InterfaceC74591w interfaceC74591w = (InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (list.isEmpty()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: z42.p
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C86806h0.m272452E(list, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            interfaceC3048aMo12172C.mo12271u(-1369188094);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1369184359);
            for (JourneyConnectionFragment.FlightInfoLink flightInfoLink : list) {
                Modifier.Companion companion = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null);
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12798a(), interfaceC3048aMo12172C, 48);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                interfaceC3048aMo12172C.mo12271u(1618873050);
                int i17 = i15;
                InterfaceC53449i1 interfaceC53449i13 = interfaceC53449i12;
                C18400a1.m45686b(flightInfoLink.getFlightsLabelAndLinkFragment().getLabel().getEgdsSpannableText().getText(), AbstractC52077e.i.f208233b, C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, 11, null), "FlightsJourneySummaryTRAVELER_ASSISTANCE_TEXT"), null, false, null, null, 0, interfaceC3048aMo12172C, AbstractC52077e.i.f208242k << 3, 248);
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(1618888922);
                final FlightExperienceActionLinkFragment flightExperienceActionLinkFragment = flightInfoLink.getFlightsLabelAndLinkFragment().getLinkInfo().getFlightExperienceActionLinkFragment();
                C86830t0.m272564b(flightExperienceActionLinkFragment.m254983d(), interfaceC74591w, str);
                String primary = flightExperienceActionLinkFragment.getPrimary();
                if (primary == null) {
                    primary = "";
                }
                AbstractC72106j.c cVar = new AbstractC72106j.c(primary, EnumC72105i.f289076g, false, !flightExperienceActionLinkFragment.getDisabled(), 0.0f, 0, null, 112, null);
                interfaceC3048aMo12172C.mo12271u(139961767);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(flightExperienceActionLinkFragment);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: z42.q
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C86806h0.m272455H(flightExperienceActionLinkFragment, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241498f(companion, false, (Function1) objMo12199O2, 1, null), "FlightsJourneySummaryTRAVELER_ASSISTANCE_TEXT");
                interfaceC3048aMo12172C.mo12271u(139969290);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(flightExperienceActionLinkFragment) | interfaceC3048aMo12172C.mo12203Q(interfaceC74591w) | ((i17 & 112) == 32);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    interfaceC53449i1 = interfaceC53449i13;
                    objMo12199O3 = new Function0() { // from class: z42.r
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C86806h0.m272456I(flightExperienceActionLinkFragment, interfaceC74591w, str, interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                } else {
                    interfaceC53449i1 = interfaceC53449i13;
                }
                interfaceC3048aMo12172C.mo12262r();
                C18409b0.m45711a(cVar, modifierM15206a, (Function0) objMo12199O3, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k, 8);
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
                interfaceC53449i12 = interfaceC53449i1;
                i15 = i17;
            }
            final InterfaceC53449i1 interfaceC53449i14 = interfaceC53449i12;
            interfaceC3048aMo12172C.mo12262r();
            String strM272453F = m272453F(interfaceC53449i14);
            if (strM272453F != null) {
                interfaceC3048aMo12172C.mo12271u(713017930);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: z42.s
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C86806h0.m272457J(interfaceC53449i14);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                C20513v1.m59823i(true, strM272453F, (Function0) objMo12199O4, interfaceC3048aMo12172C, 390);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: z42.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86806h0.m272458K(list, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m272452E(List list, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m272451D(list, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final String m272453F(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: G */
    public static final void m272454G(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: H */
    public static final Unit m272455H(FlightExperienceActionLinkFragment flightExperienceActionLinkFragment, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = flightExperienceActionLinkFragment.getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(semantics, accessibility);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m272456I(FlightExperienceActionLinkFragment flightExperienceActionLinkFragment, InterfaceC74591w interfaceC74591w, String str, InterfaceC53449i1 interfaceC53449i1) {
        FlightResourceLinkActionFragment.Resource resource;
        List<FlightResourceLinkActionFragment.EgcsAnalytic> listM254135b;
        FlightResourceLinkActionFragment flightResourceLinkActionFragment = flightExperienceActionLinkFragment.getClientAction().getFlightResourceLinkActionFragment();
        if (flightResourceLinkActionFragment != null && (listM254135b = flightResourceLinkActionFragment.m254135b()) != null) {
            C86830t0.m272563a(listM254135b, interfaceC74591w, str);
        }
        FlightResourceLinkActionFragment flightResourceLinkActionFragment2 = flightExperienceActionLinkFragment.getClientAction().getFlightResourceLinkActionFragment();
        m272454G(interfaceC53449i1, (flightResourceLinkActionFragment2 == null || (resource = flightResourceLinkActionFragment2.getResource()) == null) ? null : resource.getValue());
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m272457J(InterfaceC53449i1 interfaceC53449i1) {
        m272454G(interfaceC53449i1, null);
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m272458K(List list, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m272451D(list, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d6  */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m272459L(final p714wr.JourneyConnectionFragment.FlightsConnection r27, final c52.FlightsSustainabilityBadge r28, final e52.C24064h r29, final p714wr.FlightsJourneySectionsFragment.ConnectionAdditionalInformation r30, final java.lang.String r31, p714wr.FlightsAdditionalInfoFragment r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 931
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z42.C86806h0.m272459L(wr.gh$d, c52.i, e52.h, wr.p9$a, java.lang.String, wr.j3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: M */
    public static final Unit m272460M(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241675z(clearAndSetSemantics);
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m272461N(JourneyConnectionFragment.ConnectionArrival connectionArrival, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, connectionArrival.getTitleAndAccessibilityMessage().getAccessibilityMessage());
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m272462O(JourneyConnectionFragment.FlightsConnection flightsConnection, FlightsSustainabilityBadge flightsSustainabilityBadge, C24064h c24064h, FlightsJourneySectionsFragment.ConnectionAdditionalInformation connectionAdditionalInformation, String str, FlightsAdditionalInfoFragment flightsAdditionalInfoFragment, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m272459L(flightsConnection, flightsSustainabilityBadge, c24064h, connectionAdditionalInformation, str, flightsAdditionalInfoFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final void m272463P(final JourneyConnectionFragment.FlightsConnection flightsConnection, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(175238566);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(flightsConnection) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(175238566, i15, -1, "com.eg.shareduicomponents.flights.flightsinfosite.journeysummary.FlightsJourneySummaryDeparture (FlightsJourneySummaryLoadedContainer.kt:577)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "FlightsJourneySummaryDepartureContainer");
            C2008g c2008g = C2008g.f10113a;
            C2008g.e eVarM7426g = c2008g.m7426g();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion2.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            JourneyConnectionFragment.ConnectionDeparture connectionDeparture = flightsConnection != null ? flightsConnection.getConnectionDeparture() : null;
            interfaceC3048aMo12172C.mo12271u(1302115702);
            if (connectionDeparture != null) {
                interfaceC3048aMo12172C.mo12271u(1302116254);
                C62959d c62959dM195969j = C62963h.m195969j(connectionDeparture.getIcon().getIcon(), null, null, 3, null);
                Modifier modifierM15206a2 = C3519q2.m15206a(companion, "FlightsJourneySummaryDepartureIcon");
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM7352o = C1998d1.m7352o(modifierM15206a2, 0.0f, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i16), 0.0f, 11, null);
                interfaceC3048aMo12172C.mo12271u(-1854801980);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion4 = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion4.m12453a()) {
                    objMo12199O = new Function1() { // from class: z42.l
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C86806h0.m272464Q((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                final JourneyConnectionFragment.ConnectionDeparture connectionDeparture2 = connectionDeparture;
                int i17 = i15;
                C62963h.m195963d(C77028m.m241495c(modifierM7352o, (Function1) objMo12199O), c62959dM195969j, null, null, null, null, interfaceC3048aMo12172C, C62959d.f251130g << 3, 60);
                interfaceC3048aMo12172C.mo12262r();
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7434o(c18518c.m48517z5(interfaceC3048aMo12172C, i16)), companion2.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                C2044s c2044s = C2044s.f10280a;
                EgdsHeading egdsHeading = new EgdsHeading(connectionDeparture2.getTitleAndAccessibilityMessage().getText(), um0.f202305l);
                Modifier modifierM15206a3 = C3519q2.m15206a(companion, "FlightsJourneySummaryDEPARTURE_TITLE");
                interfaceC3048aMo12172C.mo12271u(-1854784137);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(connectionDeparture2);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion4.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: z42.m
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C86806h0.m272465R(connectionDeparture2, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C62931l.m195906b(C77028m.m241498f(modifierM15206a3, false, (Function1) objMo12199O2, 1, null), egdsHeading, null, null, 0, interfaceC3048aMo12172C, 0, 28);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                C18465v0.m46468a(connectionDeparture2.getSubtitle(), new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(companion, "FlightsJourneySummaryDEPARTURE_SUBTITLE"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 384, 56);
                m272475a0(flightsConnection, interfaceC3048aMo12172C, i17 & 14);
                interfaceC3048aMo12172C.mo12244l();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: z42.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86806h0.m272466S(flightsConnection, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Q */
    public static final Unit m272464Q(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241675z(clearAndSetSemantics);
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m272465R(JourneyConnectionFragment.ConnectionDeparture connectionDeparture, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, connectionDeparture.getTitleAndAccessibilityMessage().getAccessibilityMessage());
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m272466S(JourneyConnectionFragment.FlightsConnection flightsConnection, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m272463P(flightsConnection, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0123  */
    /* renamed from: T */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m272467T(final c52.FlightsJourneySummaryLoadedData r18, final e52.C24064h r19, final java.lang.Boolean r20, final int r21, final java.lang.String r22, kotlin.jvm.functions.Function1<? super c52.FlightDetailsSheetData, kotlin.Unit> r23, c52.FlightsJourneySummaryHeadingData r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 666
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z42.C86806h0.m272467T(c52.g, e52.h, java.lang.Boolean, int, java.lang.String, kotlin.jvm.functions.Function1, c52.d, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: U */
    public static final Unit m272468U(FlightsJourneySummaryLoadedData flightsJourneySummaryLoadedData, C24064h c24064h, Boolean bool, int i14, String str, Function1 function1, FlightsJourneySummaryHeadingData flightsJourneySummaryHeadingData, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m272467T(flightsJourneySummaryLoadedData, c24064h, bool, i14, str, function1, flightsJourneySummaryHeadingData, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m272469V(FlightDetailsSheetData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final boolean m272470W(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: X */
    public static final void m272471X(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: Y */
    public static final void m272472Y(@NotNull final String collapsedLabel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(collapsedLabel, "collapsedLabel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1606737865);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(collapsedLabel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1606737865, i15, -1, "com.eg.shareduicomponents.flights.flightsinfosite.journeysummary.FlightsJourneySummaryExpandableContainerLoading (FlightsJourneySummaryLoadedContainer.kt:314)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12197N(-270267587);
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3673l0();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new ConstraintLayoutScope();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O2;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O3, c3673l0, interfaceC3048aMo12172C, 4544);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            C3297c0.m13978a(C77028m.m241498f(modifierM7573h, false, new k(c3673l0), 1, null), C76975c.m241305b(interfaceC3048aMo12172C, -819894182, true, new l(constraintLayoutScope, 6, pairM15574j.m122968b(), collapsedLabel)), pairM15574j.m122967a(), interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: z42.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86806h0.m272473Z(collapsedLabel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Z */
    public static final Unit m272473Z(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m272472Y(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final void m272475a0(final JourneyConnectionFragment.FlightsConnection flightsConnection, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        Modifier.Companion companion;
        FlightsJourneyAmenities flightsJourneyAmenities;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-852220498);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(flightsConnection) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-852220498, i15, -1, "com.eg.shareduicomponents.flights.flightsinfosite.journeysummary.FlightsJourneySummaryInformation (FlightsJourneySummaryLoadedContainer.kt:621)");
            }
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            Boolean bool = Boolean.TRUE;
            interfaceC3048aMo12172C.mo12271u(285318498);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(flightsConnection);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new q(tracking, flightsConnection, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(bool, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48517z5(interfaceC3048aMo12172C, i17));
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7352o = C1998d1.m7352o(companion2, 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i17), 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i17), 5, null);
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, companion3.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            String duration = flightsConnection.getDuration();
            if (duration.length() <= 0) {
                duration = null;
            }
            interfaceC3048aMo12172C.mo12271u(-1295681044);
            if (duration == null) {
                i16 = 3;
                companion = companion2;
            } else {
                i16 = 3;
                companion = companion2;
                C18465v0.m46468a(duration, new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(companion2, "FlightsJourneySummaryJOURNEY_DURATION"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 384, 56);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            String airlineInfo = flightsConnection.getAirlineInfo();
            if (airlineInfo.length() <= 0) {
                airlineInfo = null;
            }
            interfaceC3048aMo12172C.mo12271u(-1295671600);
            if (airlineInfo != null) {
                C18465v0.m46468a(airlineInfo, new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(companion, "FlightsJourneySummaryJOURNEY_AIRLINE_INFO"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << i16) | 384, 56);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            String aircraftModel = flightsConnection.getAircraftModel();
            if (aircraftModel == null || aircraftModel.length() <= 0) {
                aircraftModel = null;
            }
            interfaceC3048aMo12172C.mo12271u(-1295661935);
            if (aircraftModel != null) {
                C18465v0.m46468a(aircraftModel, new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(companion, "FlightsJourneySummaryJOURNEY_AIRLINE_MODEL"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << i16) | 384, 56);
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion3.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            String cabinClassAndBookingCode = flightsConnection.getCabinClassAndBookingCode();
            if (cabinClassAndBookingCode.length() <= 0) {
                cabinClassAndBookingCode = null;
            }
            interfaceC3048aMo12172C.mo12271u(1185549549);
            if (cabinClassAndBookingCode != null) {
                C18465v0.m46468a(cabinClassAndBookingCode, new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(companion, "FlightsJourneySummaryJOURNEY_SEAT"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << i16) | 384, 56);
                Unit unit4 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7352o2 = C1998d1.m7352o(companion, c18518c.m48469t5(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 0.0f, 14, null);
            interfaceC3048aMo12172C.mo12271u(1185566053);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(flightsConnection);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: z42.v
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C86806h0.m272477b0(flightsConnection, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM7352o2, false, (Function1) objMo12199O2, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(c2008g.m7426g(), companion3.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241498f);
            Function0<InterfaceC3377c> function0M14357a3 = companion4.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a3);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7537b2, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion4.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion4.m14362f());
            JourneyConnectionFragment.JourneyAmenities journeyAmenities = flightsConnection.getJourneyAmenities();
            List<FlightsJourneyAmenities.Amenity> listM141054b = (journeyAmenities == null || (flightsJourneyAmenities = journeyAmenities.getFlightsJourneyAmenities()) == null) ? null : flightsJourneyAmenities.m141054b();
            interfaceC3048aMo12172C.mo12271u(-867906382);
            if (listM141054b != null) {
                Iterator<T> it = listM141054b.iterator();
                while (it.hasNext()) {
                    C62963h.m195963d(C3519q2.m15206a(C1998d1.m7350m(Modifier.INSTANCE, C18518c.f60317a.m48469t5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null), "FlightsJourneySummaryJOURNEY_AMENITIES"), C62963h.m195969j(((FlightsJourneyAmenities.Amenity) it.next()).getFlightsIconAndLabel().getIcon().getIcon(), null, null, i16, null), null, null, null, null, interfaceC3048aMo12172C, C62959d.f251130g << 3, 60);
                }
                Unit unit5 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: z42.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86806h0.m272479c0(flightsConnection, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: b0 */
    public static final Unit m272477b0(JourneyConnectionFragment.FlightsConnection flightsConnection, InterfaceC77038w semantics) {
        FlightsJourneyAmenities flightsJourneyAmenities;
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        JourneyConnectionFragment.JourneyAmenities journeyAmenities = flightsConnection.getJourneyAmenities();
        String accessibilityMessage = (journeyAmenities == null || (flightsJourneyAmenities = journeyAmenities.getFlightsJourneyAmenities()) == null) ? null : flightsJourneyAmenities.getAccessibilityMessage();
        if (accessibilityMessage == null) {
            accessibilityMessage = "";
        }
        C77035t.m241632d0(semantics, accessibilityMessage);
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final Unit m272479c0(JourneyConnectionFragment.FlightsConnection flightsConnection, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m272475a0(flightsConnection, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /* renamed from: d0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m272481d0(@org.jetbrains.annotations.NotNull final java.util.List<c52.FlightsJourneySummaryLoadedData> r23, final java.lang.String r24, e52.C24064h r25, java.lang.Boolean r26, kotlin.jvm.functions.Function1<? super c52.FlightDetailsSheetData, kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z42.C86806h0.m272481d0(java.util.List, java.lang.String, e52.h, java.lang.Boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e0 */
    public static final Unit m272483e0(FlightDetailsSheetData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final Unit m272485f0(List list, String str, C24064h c24064h, Boolean bool, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m272481d0(list, str, c24064h, bool, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /* renamed from: g0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m272487g0(final java.util.List<p714wr.FlightJourneyDetailsFragment.JourneyPart> r18, c52.FlightsSustainabilityBadge r19, final java.lang.String r20, e52.C24064h r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z42.C86806h0.m272487g0(java.util.List, c52.i, java.lang.String, e52.h, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h0 */
    public static final Unit m272489h0(List list, FlightsSustainabilityBadge flightsSustainabilityBadge, String str, C24064h c24064h, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m272487g0(list, flightsSustainabilityBadge, str, c24064h, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i0 */
    public static final void m272491i0(final FlightsJourneySectionsFragment.ConnectionAdditionalInformation connectionAdditionalInformation, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1286708699);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(connectionAdditionalInformation) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1286708699, i15, -1, "com.eg.shareduicomponents.flights.flightsinfosite.journeysummary.FlightsLayoverContainer (FlightsJourneySummaryLoadedContainer.kt:528)");
            }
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
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier.Companion companion3 = companion;
            C18452r.m46347a(C1998d1.m7352o(companion, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 5, null), interfaceC3048aMo12172C, 0);
            String durationAndStop = connectionAdditionalInformation.getDurationAndStop();
            AbstractC52073a.c cVar = new AbstractC52073a.c(null, null, 0, null, 15, null);
            int i17 = AbstractC52073a.c.f208127f;
            int i18 = 0;
            int i19 = i16;
            C18465v0.m46468a(durationAndStop, cVar, null, 0, 0, null, interfaceC3048aMo12172C, i17 << 3, 60);
            String nextFlightOriginAirport = connectionAdditionalInformation.getNextFlightOriginAirport();
            interfaceC3048aMo12172C.mo12271u(351319137);
            if (nextFlightOriginAirport != null) {
                AbstractC52073a.c cVar2 = new AbstractC52073a.c(null, EnumC52075c.f208137h, 0, null, 13, null);
                Modifier modifierM7352o = C1998d1.m7352o(companion3, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i19), 0.0f, 0.0f, 13, null);
                companion3 = companion3;
                i19 = i19;
                i18 = 0;
                C18465v0.m46468a(nextFlightOriginAirport, cVar2, modifierM7352o, 0, 0, null, interfaceC3048aMo12172C, i17 << 3, 56);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18452r.m46347a(C1998d1.m7352o(companion3, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i19), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, i18);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: z42.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86806h0.m272493j0(connectionAdditionalInformation, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j0 */
    public static final Unit m272493j0(FlightsJourneySectionsFragment.ConnectionAdditionalInformation connectionAdditionalInformation, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m272491i0(connectionAdditionalInformation, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /* renamed from: k0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m272495k0(final c52.FlightsSustainabilityBadge r20, e52.C24064h r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z42.C86806h0.m272495k0(c52.i, e52.h, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l0 */
    public static final Unit m272497l0(FlightsSustainabilityBadge flightsSustainabilityBadge, C24064h c24064h, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m272495k0(flightsSustainabilityBadge, c24064h, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o0 */
    public static final boolean m272503o0(@NotNull String id4, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(id4, "id");
        interfaceC3048a.mo12271u(859547250);
        if (C3049b.m12463J()) {
            C3049b.m12472S(859547250, i14, -1, "com.eg.shareduicomponents.flights.flightsinfosite.journeysummary.isExperimentOnVariant (FlightsJourneySummaryLoadedContainer.kt:361)");
        }
        boolean zIsVariant1 = ((AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M())).resolveExperiment(id4).isVariant1();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return zIsVariant1;
    }

    /* renamed from: y */
    public static final void m272513y(@NotNull final FlightDetailsLinkData flightDetailsLinkData, @NotNull final Function0<Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(flightDetailsLinkData, "flightDetailsLinkData");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-88016823);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(flightDetailsLinkData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-88016823, i15, -1, "com.eg.shareduicomponents.flights.flightsinfosite.journeysummary.FlightDetailsSheetLink (FlightsJourneySummaryLoadedContainer.kt:294)");
            }
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            AbstractC72106j.c cVar = new AbstractC72106j.c(flightDetailsLinkData.getPrimary(), EnumC72105i.f289076g, false, false, 0.0f, 0, null, 124, null);
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7350m(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 1, null), "FlightsJourneySummaryDetailsLink");
            interfaceC3048aMo12172C.mo12271u(-486696867);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(flightDetailsLinkData) | interfaceC3048aMo12172C.mo12203Q(tracking) | ((i15 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: z42.d0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C86806h0.m272514z(flightDetailsLinkData, onClick, tracking);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18409b0.m45711a(cVar, modifierM15206a, (Function0) objMo12199O, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: z42.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86806h0.m272448A(flightDetailsLinkData, onClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m272514z(FlightDetailsLinkData flightDetailsLinkData, Function0 function0, InterfaceC74590v interfaceC74590v) {
        ClientSideAnalytics clientSideAnalytics = flightDetailsLinkData.getClientSideAnalytics();
        if (clientSideAnalytics != null) {
            C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        }
        function0.invoke();
        return Unit.f159932a;
    }

    /* compiled from: FlightsJourneySummaryLoadedContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z42.h0$m */
    public static final class m implements Function0<Unit> {

        /* renamed from: d */
        public static final m f358409d = new m();

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m272522a();
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m272522a() {
        }
    }

    /* compiled from: FlightsJourneySummaryLoadedContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z42.h0$o */
    public static final class o implements Function1<Boolean, Unit> {

        /* renamed from: d */
        public static final o f358411d = new o();

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m272524a(bool.booleanValue());
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m272524a(boolean z14) {
        }
    }
}
