package j62;

import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2042r0;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.EnumC2048t0;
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
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsDismissAction;
import j62.C36188l;
import java.util.List;
import java.util.UUID;
import k32.C38660a;
import ke.UITertiaryButton;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import p607t1.C71326e;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81400d;
import p724x1.SpanStyle;
import p819zq.NearbyAirportStandardMessagingCardFragment;
import pc3.EnumC59867a;
import qr1.C62963h;
import re.IconFragment;
import s72.C68031g;
import s72.C68032h;
import s72.C68042r;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import tz2.InterfaceC74590v;
import vq1.C78233p;

/* compiled from: NearbyAirportsCard.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aE\u0010\n\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lj62/a;", "data", "", "visible", "Lkotlin/Function0;", "", "onClickExploreButton", "onDismiss", "Landroidx/compose/ui/Modifier;", "modifier", "b", "(Lj62/a;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: j62.l */
/* loaded from: classes19.dex */
public final class C36188l {

    /* compiled from: NearbyAirportsCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: j62.l$a */
    public static final class a implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f138845d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f138846e;

        /* renamed from: f */
        public final /* synthetic */ NearbyAirportsCardData f138847f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f138848g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f138849h;

        /* compiled from: NearbyAirportsCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: j62.l$a$a, reason: collision with other inner class name */
        public static final class C89830a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ NearbyAirportsCardData f138850d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC74590v f138851e;

            /* renamed from: f */
            public final /* synthetic */ Function0<Unit> f138852f;

            /* renamed from: g */
            public final /* synthetic */ Function0<Unit> f138853g;

            public C89830a(NearbyAirportsCardData nearbyAirportsCardData, InterfaceC74590v interfaceC74590v, Function0<Unit> function0, Function0<Unit> function02) {
                this.f138850d = nearbyAirportsCardData;
                this.f138851e = interfaceC74590v;
                this.f138852f = function0;
                this.f138853g = function02;
            }

            /* renamed from: C */
            public static final Unit m108247C(NearbyAirportsCardData nearbyAirportsCardData, InterfaceC77038w semantics) {
                EgdsDismissAction egdsDismissAction;
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                NearbyAirportStandardMessagingCardFragment.Dismiss dismiss = nearbyAirportsCardData.getStandardMessagingCard().getDismiss();
                String accessibility = (dismiss == null || (egdsDismissAction = dismiss.getEgdsDismissAction()) == null) ? null : egdsDismissAction.getAccessibility();
                if (accessibility == null) {
                    accessibility = "";
                }
                C77035t.m241632d0(semantics, accessibility);
                C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
                C77035t.m241640h0(semantics, true);
                C77035t.m241600E0(semantics, 3.0f);
                return Unit.f159932a;
            }

            /* renamed from: D */
            public static final Unit m108248D(InterfaceC74590v interfaceC74590v, NearbyAirportsCardData nearbyAirportsCardData, Function0 function0) {
                EgdsDismissAction egdsDismissAction;
                EgdsDismissAction.Analytics analytics;
                NearbyAirportStandardMessagingCardFragment.Dismiss dismiss = nearbyAirportsCardData.getStandardMessagingCard().getDismiss();
                C68042r.m213549l(interfaceC74590v, (dismiss == null || (egdsDismissAction = dismiss.getEgdsDismissAction()) == null || (analytics = egdsDismissAction.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics());
                function0.invoke();
                return Unit.f159932a;
            }

            /* renamed from: E */
            public static final Unit m108249E(InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C77035t.m241675z(semantics);
                return Unit.f159932a;
            }

            /* renamed from: v */
            public static final Unit m108257v(InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
                C77035t.m241640h0(semantics, true);
                C77035t.m241600E0(semantics, 2.0f);
                return Unit.f159932a;
            }

            /* renamed from: w */
            public static final Unit m108258w(InterfaceC74590v interfaceC74590v, List list, Function0 function0) {
                NearbyAirportStandardMessagingCardFragment.Button button = (NearbyAirportStandardMessagingCardFragment.Button) CollectionsKt.firstOrNull(list);
                C68042r.m213549l(interfaceC74590v, button != null ? C36178b.m108240b(button) : null);
                function0.invoke();
                return Unit.f159932a;
            }

            /* renamed from: x */
            public static final Unit m108259x(InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C77035t.m241600E0(semantics, 0.0f);
                return Unit.f159932a;
            }

            /* renamed from: y */
            public static final Unit m108260y(InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C77035t.m241600E0(semantics, 1.0f);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m108261r(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            /* JADX WARN: Type inference failed for: r12v12 */
            /* JADX WARN: Type inference failed for: r12v13, types: [boolean, int] */
            /* JADX WARN: Type inference failed for: r12v15 */
            /* renamed from: r */
            public final void m108261r(InterfaceC3048a interfaceC3048a, int i14) {
                final Function0<Unit> function0;
                Function0<Unit> function02;
                InterfaceC3048a interfaceC3048a2;
                C2038p1 c2038p1;
                final InterfaceC74590v interfaceC74590v;
                InterfaceC3048a interfaceC3048a3;
                Function0<Unit> function03;
                ?? r122;
                InterfaceC3048a interfaceC3048a4;
                UITertiaryButton uITertiaryButton;
                IconFragment iconFragment;
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1190569017, i14, -1, "com.eg.shareduicomponents.flights.nearbyAirports.NearbyAirportsCard.<anonymous>.<anonymous> (NearbyAirportsCard.kt:92)");
                }
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM7555a = C2042r0.m7555a(C2043r1.m7573h(companion, 0.0f, 1, null), EnumC2048t0.Max);
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                Modifier modifierM7348k = C1998d1.m7348k(modifierM7555a, c18518c.m48120B5(interfaceC3048a, i15));
                C2008g c2008g = C2008g.f10113a;
                C2008g.f fVarM7424e = c2008g.m7424e();
                final NearbyAirportsCardData nearbyAirportsCardData = this.f138850d;
                InterfaceC74590v interfaceC74590v2 = this.f138851e;
                Function0<Unit> function04 = this.f138852f;
                Function0<Unit> function05 = this.f138853g;
                InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7424e, companion2.m12809l(), interfaceC3048a, 6);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7348k);
                InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
                C2038p1 c2038p12 = C2038p1.f10238a;
                NearbyAirportStandardMessagingCardFragment.Graphic graphic = nearbyAirportsCardData.getStandardMessagingCard().getGraphic();
                String token = (graphic == null || (iconFragment = graphic.getIconFragment()) == null) ? null : iconFragment.getToken();
                interfaceC3048a.mo12271u(874298345);
                Integer numM195972m = token == null ? null : C62963h.m195972m(token, "icon__", interfaceC3048a, 48, 0);
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(874300516);
                if (numM195972m == null) {
                    function02 = function05;
                    function0 = function04;
                    interfaceC3048a2 = interfaceC3048a;
                } else {
                    int iIntValue = numM195972m.intValue();
                    Modifier modifierM7569d = C2043r1.m7569d(companion, 0.0f, 1, null);
                    InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7421b(), companion2.m12804g(), interfaceC3048a, 54);
                    int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
                    InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
                    Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7569d);
                    Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
                    if (interfaceC3048a.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048a.mo12250n();
                    if (interfaceC3048a.getInserting()) {
                        interfaceC3048a.mo12213V(function0M14357a2);
                    } else {
                        interfaceC3048a.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                    if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                        interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                        interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                    C2044s c2044s = C2044s.f10280a;
                    Modifier modifierM7352o = C1998d1.m7352o(C3519q2.m15206a(companion, "NearbyAirportsGraphic"), c18518c.m48120B5(interfaceC3048a, i15), 0.0f, c18518c.m48136D5(interfaceC3048a, i15), 0.0f, 10, null);
                    interfaceC3048a.mo12271u(856740924);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: j62.e
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C36188l.a.C89830a.m108249E((InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    function0 = function04;
                    function02 = function05;
                    C18470y.m46501b(C71326e.m223049c(iIntValue, interfaceC3048a, 0), C68031g.m213507b(nearbyAirportsCardData.getStandardMessagingCard().getGraphic().getIconFragment().getSize()), C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O, 1, null), null, C68032h.m213511b(nearbyAirportsCardData.getStandardMessagingCard().getGraphic().getIconFragment().getTheme()), interfaceC3048a, 0, 8);
                    interfaceC3048a2 = interfaceC3048a;
                    interfaceC3048a2.mo12244l();
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a2.mo12262r();
                Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p12, companion, 0.85f, false, 2, null);
                InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048a2, 0);
                int iM167445a3 = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a2, modifierM7538e);
                Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
                if (interfaceC3048a2.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a2.mo12250n();
                if (interfaceC3048a2.getInserting()) {
                    interfaceC3048a2.mo12213V(function0M14357a3);
                } else {
                    interfaceC3048a2.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a2);
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7537b2, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
                if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                    interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                    interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                }
                C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
                InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a2, 0);
                int iM167445a4 = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048a2, companion);
                Function0<InterfaceC3377c> function0M14357a4 = companion3.m14357a();
                if (interfaceC3048a2.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a2.mo12250n();
                if (interfaceC3048a2.getInserting()) {
                    interfaceC3048a2.mo12213V(function0M14357a4);
                } else {
                    interfaceC3048a2.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048a2);
                C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7539a2, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion3.m14358b();
                if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                    interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                    interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
                }
                C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion3.m14362f());
                C2044s c2044s2 = C2044s.f10280a;
                String heading = nearbyAirportsCardData.getStandardMessagingCard().getHeading();
                interfaceC3048a2.mo12271u(856765136);
                if (heading == null) {
                    interfaceC3048a3 = interfaceC3048a2;
                    c2038p1 = c2038p12;
                    function03 = function02;
                    interfaceC74590v = interfaceC74590v2;
                    r122 = 0;
                } else {
                    Modifier modifierM15206a = C3519q2.m15206a(companion, "NearbyAirportsHeading");
                    interfaceC3048a2.mo12271u(-1142301216);
                    Object objMo12199O2 = interfaceC3048a2.mo12199O();
                    if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: j62.f
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C36188l.a.C89830a.m108259x((InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048a2.mo12187I(objMo12199O2);
                    }
                    interfaceC3048a2.mo12262r();
                    c2038p1 = c2038p12;
                    interfaceC74590v = interfaceC74590v2;
                    interfaceC3048a3 = interfaceC3048a2;
                    function03 = function02;
                    r122 = 0;
                    C18465v0.m46468a(heading, new AbstractC52073a.d(EnumC52076d.f208150g, EnumC52075c.f208142m, 0, null, 12, null), C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O2, 1, null), 0, 0, null, interfaceC3048a3, AbstractC52073a.d.f208128f << 3, 56);
                    C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48517z5(interfaceC3048a3, i15)), interfaceC3048a3, 0);
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048a3.mo12262r();
                Modifier modifierM15206a2 = C3519q2.m15206a(companion, "NearbyAirportsMessage");
                interfaceC3048a3.mo12271u(856799897);
                Object objMo12199O3 = interfaceC3048a3.mo12199O();
                InterfaceC3048a.Companion companion4 = InterfaceC3048a.INSTANCE;
                if (objMo12199O3 == companion4.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: j62.g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C36188l.a.C89830a.m108260y((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a3.mo12187I(objMo12199O3);
                }
                interfaceC3048a3.mo12262r();
                Modifier modifierM241498f = C77028m.m241498f(modifierM15206a2, r122, (Function1) objMo12199O3, 1, null);
                String message = nearbyAirportsCardData.getStandardMessagingCard().getMessage();
                AbstractC52073a.c cVar = new AbstractC52073a.c(null, EnumC52075c.f208142m, 0, null, 13, null);
                int i16 = AbstractC52073a.c.f208127f;
                C18465v0.m46468a(message, cVar, modifierM241498f, 0, 0, null, interfaceC3048a3, i16 << 3, 56);
                final List<NearbyAirportStandardMessagingCardFragment.Button> listM277572b = nearbyAirportsCardData.getStandardMessagingCard().m277572b();
                interfaceC3048a3.mo12271u(856816791);
                if (listM277572b == null) {
                    interfaceC3048a4 = interfaceC3048a3;
                } else {
                    interfaceC3048a3.mo12271u(856818059);
                    if (!listM277572b.isEmpty()) {
                        C2049t1.m7612a(C2043r1.m7587v(companion, c18518c.m48112A5(interfaceC3048a3, i15)), interfaceC3048a3, r122);
                        Modifier modifierM15206a3 = C3519q2.m15206a(companion, "NearbyAirportsActionButton");
                        interfaceC3048a3.mo12271u(-1142244686);
                        Object objMo12199O4 = interfaceC3048a3.mo12199O();
                        if (objMo12199O4 == companion4.m12453a()) {
                            objMo12199O4 = new Function1() { // from class: j62.h
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C36188l.a.C89830a.m108257v((InterfaceC77038w) obj);
                                }
                            };
                            interfaceC3048a3.mo12187I(objMo12199O4);
                        }
                        interfaceC3048a3.mo12262r();
                        Modifier modifierM241498f2 = C77028m.m241498f(modifierM15206a3, r122, (Function1) objMo12199O4, 1, null);
                        interfaceC3048a3.mo12271u(-1142234439);
                        boolean zMo12203Q = interfaceC3048a3.mo12203Q(interfaceC74590v) | interfaceC3048a3.mo12203Q(listM277572b) | interfaceC3048a3.mo12268t(function0);
                        Object objMo12199O5 = interfaceC3048a3.mo12199O();
                        if (zMo12203Q || objMo12199O5 == companion4.m12453a()) {
                            objMo12199O5 = new Function0() { // from class: j62.i
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C36188l.a.C89830a.m108258w(interfaceC74590v, listM277572b, function0);
                                }
                            };
                            interfaceC3048a3.mo12187I(objMo12199O5);
                        }
                        interfaceC3048a3.mo12262r();
                        Modifier modifierM8471d = C2258n.m8471d(modifierM241498f2, false, null, null, (Function0) objMo12199O5, 7, null);
                        interfaceC3048a3.mo12271u(-1142224876);
                        C81400d.a aVar = new C81400d.a(r122, 1, null);
                        int iM257456o = aVar.m257456o(new SpanStyle(C18516a.f60310a.m47616hh(interfaceC3048a3, C18516a.f60311b), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65534, null));
                        try {
                            NearbyAirportStandardMessagingCardFragment.Button button = (NearbyAirportStandardMessagingCardFragment.Button) CollectionsKt.firstOrNull(listM277572b);
                            String primary = (button == null || (uITertiaryButton = button.getUITertiaryButton()) == null) ? null : uITertiaryButton.getPrimary();
                            if (primary == null) {
                                primary = "";
                            }
                            aVar.m257448g(primary);
                            Unit unit3 = Unit.f159932a;
                            aVar.m257453l(iM257456o);
                            C81400d c81400dM257458q = aVar.m257458q();
                            interfaceC3048a3.mo12262r();
                            C18465v0.m46469b(c81400dM257458q, new AbstractC52073a.c(null, null, 0, null, 15, null), modifierM8471d, 0, 0, null, interfaceC3048a3, i16 << 3, 56);
                        } catch (Throwable th4) {
                            aVar.m257453l(iM257456o);
                            throw th4;
                        }
                    }
                    interfaceC3048a4 = interfaceC3048a3;
                    interfaceC3048a4.mo12262r();
                    Unit unit4 = Unit.f159932a;
                }
                interfaceC3048a4.mo12262r();
                interfaceC3048a4.mo12244l();
                interfaceC3048a4.mo12244l();
                final InterfaceC74590v interfaceC74590v3 = interfaceC74590v;
                Modifier modifierM7571f = C2043r1.m7571f(InterfaceC2035o1.m7538e(c2038p1, companion, 0.15f, false, 2, null), 0.0f, 1, null);
                InterfaceC3321k0 interfaceC3321k0M7539a3 = C2036p.m7539a(c2008g.m7427h(), companion2.m12807j(), interfaceC3048a4, 48);
                int iM167445a5 = C53447i.m167445a(interfaceC3048a4, r122);
                InterfaceC53486r interfaceC53486rMo12239i5 = interfaceC3048a4.mo12239i();
                Modifier modifierM12883f5 = C3093f.m12883f(interfaceC3048a4, modifierM7571f);
                Function0<InterfaceC3377c> function0M14357a5 = companion3.m14357a();
                if (interfaceC3048a4.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a4.mo12250n();
                if (interfaceC3048a4.getInserting()) {
                    interfaceC3048a4.mo12213V(function0M14357a5);
                } else {
                    interfaceC3048a4.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a5 = C53451i3.m167455a(interfaceC3048a4);
                C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC3321k0M7539a3, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC53486rMo12239i5, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b5 = companion3.m14358b();
                if (interfaceC3048aM167455a5.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a5.mo12199O(), Integer.valueOf(iM167445a5))) {
                    interfaceC3048aM167455a5.mo12187I(Integer.valueOf(iM167445a5));
                    interfaceC3048aM167455a5.mo12235g(Integer.valueOf(iM167445a5), function2M14358b5);
                }
                C53451i3.m167457c(interfaceC3048aM167455a5, modifierM12883f5, companion3.m14362f());
                Modifier modifierM15206a4 = C3519q2.m15206a(companion, "NearbyAirportsDismissButton");
                interfaceC3048a4.mo12271u(-1583986096);
                boolean zMo12203Q2 = interfaceC3048a4.mo12203Q(nearbyAirportsCardData);
                Object objMo12199O6 = interfaceC3048a4.mo12199O();
                if (zMo12203Q2 || objMo12199O6 == companion4.m12453a()) {
                    objMo12199O6 = new Function1() { // from class: j62.j
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C36188l.a.C89830a.m108247C(nearbyAirportsCardData, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a4.mo12187I(objMo12199O6);
                }
                interfaceC3048a4.mo12262r();
                Modifier modifierM241498f3 = C77028m.m241498f(modifierM15206a4, r122, (Function1) objMo12199O6, 1, null);
                interfaceC3048a4.mo12271u(-1583973384);
                final Function0<Unit> function06 = function03;
                boolean zMo12203Q3 = interfaceC3048a4.mo12203Q(interfaceC74590v3) | interfaceC3048a4.mo12203Q(nearbyAirportsCardData) | interfaceC3048a4.mo12268t(function06);
                Object objMo12199O7 = interfaceC3048a4.mo12199O();
                if (zMo12203Q3 || objMo12199O7 == companion4.m12453a()) {
                    objMo12199O7 = new Function0() { // from class: j62.k
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C36188l.a.C89830a.m108248D(interfaceC74590v3, nearbyAirportsCardData, function06);
                        }
                    };
                    interfaceC3048a4.mo12187I(objMo12199O7);
                }
                interfaceC3048a4.mo12262r();
                C18470y.m46503d(C18515R.drawable.icon__close, EnumC59867a.f237976g, C1998d1.m7352o(C2258n.m8471d(modifierM241498f3, false, null, null, (Function0) objMo12199O7, 7, null), 0.0f, c18518c.m48517z5(interfaceC3048a4, i15), c18518c.m48517z5(interfaceC3048a4, i15), 0.0f, 9, null), null, C18516a.f60310a.m47616hh(interfaceC3048a4, C18516a.f60311b), interfaceC3048a, 48, 8);
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        public a(Modifier modifier, InterfaceC74590v interfaceC74590v, NearbyAirportsCardData nearbyAirportsCardData, Function0<Unit> function0, Function0<Unit> function02) {
            this.f138845d = modifier;
            this.f138846e = interfaceC74590v;
            this.f138847f = nearbyAirportsCardData;
            this.f138848g = function0;
            this.f138849h = function02;
        }

        /* renamed from: h */
        public static final Unit m108245h(InterfaceC74590v interfaceC74590v, NearbyAirportsCardData nearbyAirportsCardData) {
            C68042r.m213549l(interfaceC74590v, C36178b.m108239a(nearbyAirportsCardData));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m108246g(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-524235466, i14, -1, "com.eg.shareduicomponents.flights.nearbyAirports.NearbyAirportsCard.<anonymous> (NearbyAirportsCard.kt:76)");
            }
            Modifier modifierM7571f = C2043r1.m7571f(C3519q2.m15206a(this.f138845d, "NearbyAirportsCard"), 0.0f, 1, null);
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            interfaceC3048a.mo12271u(2060031814);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f138846e) | interfaceC3048a.mo12203Q(this.f138847f);
            final InterfaceC74590v interfaceC74590v = this.f138846e;
            final NearbyAirportsCardData nearbyAirportsCardData = this.f138847f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: j62.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C36188l.a.m108245h(interfaceC74590v, nearbyAirportsCardData);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(-1190569017, true, new C89830a(this.f138847f, this.f138846e, this.f138848g, this.f138849h), interfaceC3048a, 54), 2, null), C38660a.m115583a(this.f138847f.getStandardMessagingCard().getBackground()), null, null, null, false, false, 124, null), C78233p.m245735z(modifierM7571f, string, null, false, false, false, null, (Function0) objMo12199O, 62, null), null, interfaceC3048a, EGDSCardAttributes.f272704i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
            m108246g(interfaceC1813g, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m108242b(@org.jetbrains.annotations.NotNull final j62.NearbyAirportsCardData r16, final boolean r17, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r18, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r19, androidx.compose.p019ui.Modifier r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j62.C36188l.m108242b(j62.a, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m108243c(NearbyAirportsCardData nearbyAirportsCardData, boolean z14, Function0 function0, Function0 function02, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m108242b(nearbyAirportsCardData, z14, function0, function02, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
