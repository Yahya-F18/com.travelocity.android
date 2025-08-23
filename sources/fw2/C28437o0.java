package fw2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.tokens.C18518c;
import du2.C23265o;
import k50.TripsUIClickstreamAnalytics;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mb0.TripsUIItemCardThirdPartyConsentContextualContent;
import mb0.TripsUIThirdPartyConsentContentAction;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import rz2.C66903q;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import wv2.C80982o;
import wv2.C80987t;

/* compiled from: ContextualCardThirdPartyContent.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0005\u0010\u0004\"\u001a\u0010\t\u001a\u0004\u0018\u00010\u0006*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u0006*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\b¨\u0006\f"}, m122960d2 = {"Lmb0/f0;", "tripsUIItemCardThirdPartyConsentContextualContent", "", "g", "(Lmb0/f0;Landroidx/compose/runtime/a;I)V", "l", "Lk50/c;", "p", "(Lmb0/f0;)Lk50/c;", "impressionAnalytics", "q", "interactionAnalytics", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fw2.o0 */
/* loaded from: classes2.dex */
public final class C28437o0 {

    /* compiled from: ContextualCardThirdPartyContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fw2.o0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsUIItemCardThirdPartyConsentContextualContent f105484d;

        public a(TripsUIItemCardThirdPartyConsentContextualContent tripsUIItemCardThirdPartyConsentContextualContent) {
            this.f105484d = tripsUIItemCardThirdPartyConsentContextualContent;
        }

        /* renamed from: a */
        public final void m84761a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(797385836, i14, -1, "com.eg.shareduicomponents.trips.tripItems.contextualContent.ContextualCardThirdPartyContent.<anonymous> (ContextualCardThirdPartyContent.kt:68)");
            }
            C28437o0.m84755l(this.f105484d, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m84761a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ContextualCardThirdPartyContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fw2.o0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsUIThirdPartyConsentContentAction.Action f105485d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f105486e;

        public b(TripsUIThirdPartyConsentContentAction.Action action, Function0<Unit> function0) {
            this.f105485d = action;
            this.f105486e = function0;
        }

        /* renamed from: a */
        public final void m84762a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-41256895, i14, -1, "com.eg.shareduicomponents.trips.tripItems.contextualContent.ContextualCardThirdPartyContent.<anonymous>.<anonymous> (ContextualCardThirdPartyContent.kt:96)");
            }
            C80982o.m256149A(null, C80987t.m256201a(this.f105485d.getTripsUIThirdPartyConsentSheet()), this.f105486e, null, interfaceC3048a, 0, 9);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m84762a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: g */
    public static final void m84750g(@NotNull final TripsUIItemCardThirdPartyConsentContextualContent tripsUIItemCardThirdPartyConsentContextualContent, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(tripsUIItemCardThirdPartyConsentContextualContent, "tripsUIItemCardThirdPartyConsentContextualContent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1623491875);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIItemCardThirdPartyConsentContextualContent) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1623491875, i15, -1, "com.eg.shareduicomponents.trips.tripItems.contextualContent.ContextualCardThirdPartyContent (ContextualCardThirdPartyContent.kt:36)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            TripsUIClickstreamAnalytics tripsUIClickstreamAnalyticsM84759p = m84759p(tripsUIItemCardThirdPartyConsentContextualContent);
            if (tripsUIClickstreamAnalyticsM84759p != null) {
                tracking.track(C23265o.m68183c(tripsUIClickstreamAnalyticsM84759p.getClickstreamEvent().getTripsUIEGClickstreamEvent(), null, 1, null), tripsUIClickstreamAnalyticsM84759p.getPayload());
            }
            interfaceC3048aMo12172C.mo12271u(1120606210);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            final TripsUIThirdPartyConsentContentAction.Action action = tripsUIItemCardThirdPartyConsentContextualContent.getContentAction().getTripsUIThirdPartyConsentContentAction().getAction();
            interfaceC3048aMo12172C.mo12271u(1120613842);
            final C20475j c20475j = new C20475j();
            c20475j.m59707d(interfaceC3048aMo12172C, C20475j.f70343e);
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7573h = C2043r1.m7573h(C3519q2.m15206a(Modifier.INSTANCE, "ContextualCardThirdPartyContentView"), 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(1120619708);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tripsUIItemCardThirdPartyConsentContextualContent);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: fw2.i0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C28437o0.m84753j(tripsUIItemCardThirdPartyConsentContextualContent, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM7573h, false, (Function1) objMo12199O2, 1, null);
            EGDSCardAttributes eGDSCardAttributes = new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(797385836, true, new a(tripsUIItemCardThirdPartyConsentContextualContent), interfaceC3048aMo12172C, 54), 2, null), EnumC68177b.f272714f, null, null, EnumC68178c.f272727d, false, false, 76, null);
            interfaceC3048aMo12172C.mo12271u(1120644451);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(tripsUIItemCardThirdPartyConsentContextualContent) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(action);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: fw2.j0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C28437o0.m84754k(tripsUIItemCardThirdPartyConsentContextualContent, interfaceC53449i1, action, tracking);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18436j.m46018h(eGDSCardAttributes, modifierM241498f, (Function0) objMo12199O3, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 0);
            interfaceC3048aMo12172C.mo12271u(1120658421);
            boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(c20475j);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: fw2.k0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C28437o0.m84751h(interfaceC53449i1, c20475j);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            Function0 function0 = (Function0) objMo12199O4;
            interfaceC3048aMo12172C.mo12262r();
            if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
                C20475j.m59705i(c20475j, new BottomSheetDialogData(function0, C76975c.m241308e(-41256895, true, new b(action, function0), interfaceC3048aMo12172C, 54), 0, 4, null), false, false, 6, null);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fw2.l0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28437o0.m84752i(tripsUIItemCardThirdPartyConsentContextualContent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m84751h(InterfaceC53449i1 interfaceC53449i1, C20475j c20475j) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        c20475j.m59708g();
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m84752i(TripsUIItemCardThirdPartyConsentContextualContent tripsUIItemCardThirdPartyConsentContextualContent, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m84750g(tripsUIItemCardThirdPartyConsentContextualContent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m84753j(TripsUIItemCardThirdPartyConsentContextualContent tripsUIItemCardThirdPartyConsentContextualContent, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = tripsUIItemCardThirdPartyConsentContextualContent.getContentAction().getTripsUIThirdPartyConsentContentAction().getAccessibility();
        if (accessibility != null) {
            C77035t.m241632d0(semantics, accessibility);
        }
        C77035t.m241598D0(semantics, true);
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m84754k(TripsUIItemCardThirdPartyConsentContextualContent tripsUIItemCardThirdPartyConsentContextualContent, InterfaceC53449i1 interfaceC53449i1, TripsUIThirdPartyConsentContentAction.Action action, InterfaceC74590v interfaceC74590v) {
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalyticsM84760q = m84760q(tripsUIItemCardThirdPartyConsentContextualContent);
        if (tripsUIClickstreamAnalyticsM84760q != null) {
            interfaceC74590v.track(C23265o.m68185e(tripsUIClickstreamAnalyticsM84760q.getClickstreamEvent().getTripsUIEGClickstreamEvent(), null, 1, null), tripsUIClickstreamAnalyticsM84760q.getPayload());
        }
        interfaceC53449i1.setValue(Boolean.TRUE);
        action.getTripsUIThirdPartyConsentSheet();
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m84755l(final TripsUIItemCardThirdPartyConsentContextualContent tripsUIItemCardThirdPartyConsentContextualContent, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-969896467);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIItemCardThirdPartyConsentContextualContent) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-969896467, i15, -1, "com.eg.shareduicomponents.trips.tripItems.contextualContent.ItemCardThirdPartyContentCardBody (ContextualCardThirdPartyContent.kt:111)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7348k = C1998d1.m7348k(C2043r1.m7573h(companion, 0.0f, 1, null), C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b));
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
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
            TripsUIItemCardThirdPartyConsentContextualContent.LeadingIcon leadingIcon = tripsUIItemCardThirdPartyConsentContextualContent.getLeadingIcon();
            interfaceC3048aMo12172C.mo12271u(-2052842638);
            if (leadingIcon != null) {
                interfaceC3048aMo12172C.mo12271u(1611512752);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: fw2.m0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C28437o0.m84756m((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C28410b1.m84689u(C3519q2.m15206a(C77028m.m241495c(companion, (Function1) objMo12199O), "HeadingIcon"), leadingIcon.getIconFragment(), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            C28410b1.m84681m(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), tripsUIItemCardThirdPartyConsentContextualContent.getPrimary(), interfaceC3048aMo12172C, 0);
            TripsUIItemCardThirdPartyConsentContextualContent.TrailingIcon trailingIcon = tripsUIItemCardThirdPartyConsentContextualContent.getTrailingIcon();
            interfaceC3048aMo12172C.mo12271u(-2052827992);
            if (trailingIcon != null) {
                C28410b1.m84691w(C3519q2.m15206a(companion, "TrailingIcon"), trailingIcon.getIconFragment(), interfaceC3048aMo12172C, 6);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fw2.n0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28437o0.m84757n(tripsUIItemCardThirdPartyConsentContextualContent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m84756m(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m84757n(TripsUIItemCardThirdPartyConsentContextualContent tripsUIItemCardThirdPartyConsentContextualContent, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m84755l(tripsUIItemCardThirdPartyConsentContextualContent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final TripsUIClickstreamAnalytics m84759p(TripsUIItemCardThirdPartyConsentContextualContent tripsUIItemCardThirdPartyConsentContextualContent) {
        TripsUIItemCardThirdPartyConsentContextualContent.ClickStreamAnalytics clickStreamAnalytics = tripsUIItemCardThirdPartyConsentContextualContent.getClickStreamAnalytics();
        if (clickStreamAnalytics != null) {
            return clickStreamAnalytics.getTripsUIClickstreamAnalytics();
        }
        return null;
    }

    /* renamed from: q */
    public static final TripsUIClickstreamAnalytics m84760q(TripsUIItemCardThirdPartyConsentContextualContent tripsUIItemCardThirdPartyConsentContextualContent) {
        TripsUIThirdPartyConsentContentAction.ClickStreamAnalytics clickStreamAnalytics = tripsUIItemCardThirdPartyConsentContextualContent.getContentAction().getTripsUIThirdPartyConsentContentAction().getClickStreamAnalytics();
        if (clickStreamAnalytics != null) {
            return clickStreamAnalytics.getTripsUIClickstreamAnalytics();
        }
        return null;
    }
}
