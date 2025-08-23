package ok2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import g52.C28897b;
import g52.C28902g;
import g52.ChangeFlightDialogData;
import hk2.AbstractC32327f;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vr0;
import mk2.FlightFooterButtonsSection;
import ok2.C57840g;
import p415lq.ChangeFlightDialog;
import p415lq.FlightsAction;
import p415lq.FlightsAnalytics;
import p714wr.FlightsDetailsAndFaresPresentation;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: FlightsFooterContainer.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aR\u0010\r\u001a\u00020\t2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u0015\u0010\u0011\u001a\u00020\u0010*\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0015\u0010\u0014\u001a\u00020\u0010*\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmk2/c;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lhk2/f;", "Lkotlin/ParameterName;", "name", "interaction", "", "flightsProductCardInteractions", "Lwr/k6;", "detailsAndFares", "b", "(Lmk2/c;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lwr/k6;Landroidx/compose/runtime/a;II)V", "Llq/q2;", "Lke/l;", "g", "(Llq/q2;)Lke/l;", "Llq/p1$a;", PhoneLaunchActivity.TAG, "(Llq/p1$a;)Lke/l;", "packages_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ok2.g */
/* loaded from: classes2.dex */
public final class C57840g {

    /* compiled from: FlightsFooterContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ok2.g$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f229998d;

        /* renamed from: e */
        public final /* synthetic */ FlightFooterButtonsSection f229999e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC32327f, Unit> f230000f;

        /* renamed from: g */
        public final /* synthetic */ FlightsDetailsAndFaresPresentation f230001g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Modifier modifier, FlightFooterButtonsSection flightFooterButtonsSection, Function1<? super AbstractC32327f, Unit> function1, FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation) {
            this.f229998d = modifier;
            this.f229999e = flightFooterButtonsSection;
            this.f230000f = function1;
            this.f230001g = flightsDetailsAndFaresPresentation;
        }

        /* renamed from: n */
        public static final Unit m180949n(Function1 function1, FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation) {
            function1.invoke(new AbstractC32327f.ChangeFareInteraction(flightsDetailsAndFaresPresentation));
            return Unit.f159932a;
        }

        /* renamed from: r */
        public static final Unit m180950r(FlightFooterButtonsSection flightFooterButtonsSection, InterfaceC74590v interfaceC74590v, Function1 function1, InterfaceC53449i1 interfaceC53449i1) {
            FlightsAnalytics flightsAnalytics;
            FlightsAction.AnalyticsList analyticsList;
            FlightsAnalytics flightsAnalytics2;
            ClientSideAnalytics clientSideAnalyticsM180943g = null;
            if (flightFooterButtonsSection.getChangeFlightDialog() == null) {
                FlightsAction.DisplayAnalytics displayAnalytics = flightFooterButtonsSection.getChangeFlight().getDisplayAnalytics();
                if (displayAnalytics != null && (flightsAnalytics2 = displayAnalytics.getFlightsAnalytics()) != null) {
                    clientSideAnalyticsM180943g = C57840g.m180943g(flightsAnalytics2);
                }
                C68042r.m213549l(interfaceC74590v, clientSideAnalyticsM180943g);
                function1.invoke(new AbstractC32327f.ChangeFlightInteraction(flightFooterButtonsSection.getChangeFlight(), false));
            } else {
                List<FlightsAction.AnalyticsList> listM141397b = flightFooterButtonsSection.getChangeFlight().m141397b();
                C68042r.m213549l(interfaceC74590v, (listM141397b == null || (analyticsList = (FlightsAction.AnalyticsList) CollectionsKt.firstOrNull(listM141397b)) == null) ? null : C57840g.m180942f(analyticsList));
                ChangeFlightDialog.DisplayedAnalytics displayedAnalytics = flightFooterButtonsSection.getChangeFlightDialog().getDisplayedAnalytics();
                if (displayedAnalytics != null && (flightsAnalytics = displayedAnalytics.getFlightsAnalytics()) != null) {
                    clientSideAnalyticsM180943g = C57840g.m180943g(flightsAnalytics);
                }
                C68042r.m213549l(interfaceC74590v, clientSideAnalyticsM180943g);
                interfaceC53449i1.setValue(Boolean.valueOf(!((Boolean) interfaceC53449i1.getValue()).booleanValue()));
            }
            return Unit.f159932a;
        }

        /* renamed from: v */
        public static final Unit m180951v(InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, FlightFooterButtonsSection flightFooterButtonsSection, Function1 function1, FlightsAction it) {
            FlightsAnalytics flightsAnalytics;
            Intrinsics.checkNotNullParameter(it, "it");
            interfaceC53449i1.setValue(Boolean.valueOf(!((Boolean) interfaceC53449i1.getValue()).booleanValue()));
            FlightsAction.DisplayAnalytics displayAnalytics = flightFooterButtonsSection.getChangeFlight().getDisplayAnalytics();
            C68042r.m213549l(interfaceC74590v, (displayAnalytics == null || (flightsAnalytics = displayAnalytics.getFlightsAnalytics()) == null) ? null : C57840g.m180943g(flightsAnalytics));
            function1.invoke(new AbstractC32327f.ChangeFlightInteraction(flightFooterButtonsSection.getChangeFlight(), true));
            return Unit.f159932a;
        }

        /* renamed from: w */
        public static final Unit m180952w(InterfaceC53449i1 interfaceC53449i1, FlightsAction it) {
            Intrinsics.checkNotNullParameter(it, "it");
            interfaceC53449i1.setValue(Boolean.valueOf(!((Boolean) interfaceC53449i1.getValue()).booleanValue()));
            return Unit.f159932a;
        }

        /* renamed from: x */
        public static final Unit m180953x(InterfaceC53449i1 interfaceC53449i1) {
            interfaceC53449i1.setValue(Boolean.valueOf(!((Boolean) interfaceC53449i1.getValue()).booleanValue()));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m180954m(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: m */
        public final void m180954m(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-323260658, i14, -1, "com.eg.shareduicomponents.packages.udp.flightsProductCard.footer.FlightsFooterContainer.<anonymous> (FlightsFooterContainer.kt:45)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(this.f229998d, "LodgingProductCardChangeActionContainer");
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM15206a, 0.0f, c18518c.m48144E5(interfaceC3048a2, i15), 0.0f, 0.0f, 13, null);
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(c18518c.m48112A5(interfaceC3048a2, i15));
            final FlightFooterButtonsSection flightFooterButtonsSection = this.f229999e;
            final Function1<AbstractC32327f, Unit> function1 = this.f230000f;
            final FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation = this.f230001g;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, cVarM12806i, interfaceC3048a2, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7352o);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a2.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048a2.mo12271u(1687035732);
            if ((flightFooterButtonsSection != null ? flightFooterButtonsSection.getChangeFlight() : null) != null) {
                interfaceC3048a2.mo12271u(1687034774);
                Object objMo12199O = interfaceC3048a2.mo12199O();
                InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion2.m12453a()) {
                    objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
                interfaceC3048a2.mo12262r();
                Modifier.Companion companion3 = Modifier.INSTANCE;
                Modifier modifierM7565I = C2043r1.m7565I(C3519q2.m15206a(companion3, "FlightsChangeFlight"), null, false, 3, null);
                EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Secondary(EnumC82438h.f340252f), null, flightFooterButtonsSection.getChangeFlight().getDisplayAction(), false, true, false, null, 106, null);
                interfaceC3048a2.mo12271u(1687056296);
                boolean zMo12203Q = interfaceC3048a2.mo12203Q(flightFooterButtonsSection) | interfaceC3048a2.mo12203Q(tracking) | interfaceC3048a2.mo12268t(function1);
                Object objMo12199O2 = interfaceC3048a2.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion2.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: ok2.b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C57840g.a.m180950r(flightFooterButtonsSection, tracking, function1, interfaceC53449i1);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O2);
                }
                interfaceC3048a2.mo12262r();
                EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O2, modifierM7565I, null, interfaceC3048a2, 384, 8);
                ChangeFlightDialog changeFlightDialog = flightFooterButtonsSection.getChangeFlightDialog();
                ChangeFlightDialogData changeFlightDialogDataM86052a = changeFlightDialog != null ? C28897b.m86052a(changeFlightDialog) : null;
                if (changeFlightDialogDataM86052a != null) {
                    Modifier modifierM15206a2 = C3519q2.m15206a(companion3, "FlightsFooterChangeFlightDialog");
                    boolean zBooleanValue = ((Boolean) interfaceC53449i1.getValue()).booleanValue();
                    interfaceC3048a2.mo12271u(-2098494392);
                    boolean zMo12203Q2 = interfaceC3048a2.mo12203Q(tracking) | interfaceC3048a2.mo12203Q(flightFooterButtonsSection) | interfaceC3048a2.mo12268t(function1);
                    Object objMo12199O3 = interfaceC3048a2.mo12199O();
                    if (zMo12203Q2 || objMo12199O3 == companion2.m12453a()) {
                        objMo12199O3 = new Function1() { // from class: ok2.c
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C57840g.a.m180951v(interfaceC53449i1, tracking, flightFooterButtonsSection, function1, (FlightsAction) obj);
                            }
                        };
                        interfaceC3048a2.mo12187I(objMo12199O3);
                    }
                    Function1 function12 = (Function1) objMo12199O3;
                    interfaceC3048a2.mo12262r();
                    interfaceC3048a2.mo12271u(-2098473231);
                    Object objMo12199O4 = interfaceC3048a2.mo12199O();
                    if (objMo12199O4 == companion2.m12453a()) {
                        objMo12199O4 = new Function1() { // from class: ok2.d
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C57840g.a.m180952w(interfaceC53449i1, (FlightsAction) obj);
                            }
                        };
                        interfaceC3048a2.mo12187I(objMo12199O4);
                    }
                    Function1 function13 = (Function1) objMo12199O4;
                    interfaceC3048a2.mo12262r();
                    interfaceC3048a2.mo12271u(-2098469335);
                    Object objMo12199O5 = interfaceC3048a2.mo12199O();
                    if (objMo12199O5 == companion2.m12453a()) {
                        objMo12199O5 = new Function0() { // from class: ok2.e
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C57840g.a.m180953x(interfaceC53449i1);
                            }
                        };
                        interfaceC3048a2.mo12187I(objMo12199O5);
                    }
                    interfaceC3048a2.mo12262r();
                    C28902g.m86057e(modifierM15206a2, zBooleanValue, changeFlightDialogDataM86052a, true, function12, function13, (Function0) objMo12199O5, interfaceC3048a, 1772550 | (ChangeFlightDialogData.f107214g << 6), 0);
                    interfaceC3048a2 = interfaceC3048a;
                }
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(1687138405);
            if ((flightFooterButtonsSection != null ? flightFooterButtonsSection.getChangeFare() : null) != null && flightsDetailsAndFaresPresentation != null) {
                String displayAction = flightFooterButtonsSection.getChangeFare().getDisplayAction();
                Modifier modifierM15206a3 = C3519q2.m15206a(C2043r1.m7565I(Modifier.INSTANCE, null, false, 3, null), "FlightsChangeFare");
                EGDSButtonAttributes eGDSButtonAttributes2 = new EGDSButtonAttributes(new AbstractC82441k.Secondary(EnumC82438h.f340252f), null, displayAction, false, true, false, null, 106, null);
                interfaceC3048a2.mo12271u(1687159297);
                boolean zMo12268t = interfaceC3048a2.mo12268t(function1) | interfaceC3048a2.mo12203Q(flightsDetailsAndFaresPresentation);
                Object objMo12199O6 = interfaceC3048a2.mo12199O();
                if (zMo12268t || objMo12199O6 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O6 = new Function0() { // from class: ok2.f
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C57840g.a.m180949n(function1, flightsDetailsAndFaresPresentation);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O6);
                }
                interfaceC3048a2.mo12262r();
                EGDSButtonKt.m45617f(eGDSButtonAttributes2, (Function0) objMo12199O6, modifierM15206a3, null, interfaceC3048a2, 384, 8);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m180938b(final mk2.FlightFooterButtonsSection r13, androidx.compose.p019ui.Modifier r14, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super hk2.AbstractC32327f, kotlin.Unit> r15, p714wr.FlightsDetailsAndFaresPresentation r16, androidx.compose.runtime.InterfaceC3048a r17, final int r18, final int r19) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ok2.C57840g.m180938b(mk2.c, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, wr.k6, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m180939c(FlightFooterButtonsSection flightFooterButtonsSection, Modifier modifier, Function1 function1, FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m180938b(flightFooterButtonsSection, modifier, function1, flightsDetailsAndFaresPresentation, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final ClientSideAnalytics m180942f(FlightsAction.AnalyticsList analyticsList) {
        FlightsAnalytics flightsAnalytics;
        FlightsAnalytics flightsAnalytics2;
        String referrerId = null;
        String strValueOf = String.valueOf((analyticsList == null || (flightsAnalytics2 = analyticsList.getFlightsAnalytics()) == null) ? null : flightsAnalytics2.getLinkName());
        if (analyticsList != null && (flightsAnalytics = analyticsList.getFlightsAnalytics()) != null) {
            referrerId = flightsAnalytics.getReferrerId();
        }
        return new ClientSideAnalytics(strValueOf, String.valueOf(referrerId), vr0.f205000g);
    }

    /* renamed from: g */
    public static final ClientSideAnalytics m180943g(FlightsAnalytics flightsAnalytics) {
        return new ClientSideAnalytics(String.valueOf(flightsAnalytics != null ? flightsAnalytics.getLinkName() : null), String.valueOf(flightsAnalytics != null ? flightsAnalytics.getReferrerId() : null), vr0.f205000g);
    }
}
