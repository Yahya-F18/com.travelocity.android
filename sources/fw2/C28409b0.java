package fw2;

import android.content.Context;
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
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import du2.C23265o;
import k50.TripsUIClickstreamAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mb0.TripsUIItemCardLinkContextualContent;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import ot2.C58350p;
import p415lq.UIGraphicFragment;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import rz2.C66903q;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import t50.TripsUiLinkAction;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import wt2.C80871f;
import wt2.InterfaceC80867b;
import wt2.InterfaceC80868c;

/* compiled from: ContextualCardLinkContent.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u001f\u0010\n\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\n\u0010\u000b\"\u001a\u0010\u000f\u001a\u0004\u0018\u00010\f*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\"\u0018\u0010\u0013\u001a\u00020\u0010*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Lmb0/t;", "tripsUIItemCardLinkContextualContent", "", "g", "(Lmb0/t;Landroidx/compose/runtime/a;I)V", "k", "Landroidx/compose/ui/Modifier;", "modifier", "", "primary", "m", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Llq/fi$b;", "q", "(Lmb0/t;)Llq/fi$b;", "illustrationGraphic", "Lt50/h5;", "r", "(Lmb0/t;)Lt50/h5;", "tripsUiLinkAction", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fw2.b0 */
/* loaded from: classes2.dex */
public final class C28409b0 {

    /* compiled from: ContextualCardLinkContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fw2.b0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsUIItemCardLinkContextualContent f105431d;

        public a(TripsUIItemCardLinkContextualContent tripsUIItemCardLinkContextualContent) {
            this.f105431d = tripsUIItemCardLinkContextualContent;
        }

        /* renamed from: a */
        public final void m84659a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1319265885, i14, -1, "com.eg.shareduicomponents.trips.tripItems.contextualContent.ContextualCardLinkContent.<anonymous> (ContextualCardLinkContent.kt:74)");
            }
            C28409b0.m84651k(this.f105431d, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m84659a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: g */
    public static final void m84647g(@NotNull final TripsUIItemCardLinkContextualContent tripsUIItemCardLinkContextualContent, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(tripsUIItemCardLinkContextualContent, "tripsUIItemCardLinkContextualContent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1836371116);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIItemCardLinkContextualContent) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1836371116, i15, -1, "com.eg.shareduicomponents.trips.tripItems.contextualContent.ContextualCardLinkContent (ContextualCardLinkContent.kt:48)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            final InterfaceC80867b interfaceC80867b = (InterfaceC80867b) interfaceC3048aMo12172C.mo12231e(C80871f.m255875f());
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            interfaceC3048aMo12172C.mo12271u(-731201224);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = Boolean.valueOf(C58350p.m182604c(context));
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Boolean bool = (Boolean) objMo12199O;
            final boolean zBooleanValue = bool.booleanValue();
            interfaceC3048aMo12172C.mo12262r();
            TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics = tripsUIItemCardLinkContextualContent.getClickstreamAnalytics().getTripsUIClickstreamAnalytics();
            tracking.track(C23265o.m68182b(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent(), bool), tripsUIClickstreamAnalytics.getPayload());
            Modifier modifierM7573h = C2043r1.m7573h(C3519q2.m15206a(Modifier.INSTANCE, "ItemCardLinkContextualContentView"), 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(-731184412);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tripsUIItemCardLinkContextualContent);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: fw2.v
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C28409b0.m84648h(tripsUIItemCardLinkContextualContent, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM7573h, false, (Function1) objMo12199O2, 1, null);
            EGDSCardAttributes eGDSCardAttributes = new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(1319265885, true, new a(tripsUIItemCardLinkContextualContent), interfaceC3048aMo12172C, 54), 2, null), EnumC68177b.f272714f, null, null, EnumC68178c.f272727d, false, false, 76, null);
            interfaceC3048aMo12172C.mo12271u(-731162708);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(tripsUIItemCardLinkContextualContent) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(interfaceC80867b);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: fw2.w
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C28409b0.m84649i(tripsUIItemCardLinkContextualContent, tracking, zBooleanValue, interfaceC80867b);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18436j.m46018h(eGDSCardAttributes, modifierM241498f, (Function0) objMo12199O3, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fw2.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28409b0.m84650j(tripsUIItemCardLinkContextualContent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m84648h(TripsUIItemCardLinkContextualContent tripsUIItemCardLinkContextualContent, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = tripsUIItemCardLinkContextualContent.getLinkAction().getTripsUiLinkAction().getAccessibility();
        if (accessibility != null) {
            C77035t.m241632d0(semantics, accessibility);
        }
        C77035t.m241598D0(semantics, true);
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m84649i(TripsUIItemCardLinkContextualContent tripsUIItemCardLinkContextualContent, InterfaceC74590v interfaceC74590v, boolean z14, InterfaceC80867b interfaceC80867b) {
        TripsUiLinkAction tripsUiLinkActionM84658r = m84658r(tripsUIItemCardLinkContextualContent);
        interfaceC74590v.track(C23265o.m68184d(tripsUiLinkActionM84658r.getAnalytics().getTripsUIClickstreamAnalytics().getClickstreamEvent().getTripsUIEGClickstreamEvent(), Boolean.valueOf(z14)), tripsUiLinkActionM84658r.getAnalytics().getTripsUIClickstreamAnalytics().getPayload());
        interfaceC80867b.navigate(new InterfaceC80868c.e(tripsUiLinkActionM84658r.getResource().getUri().getValue(), C80871f.m255876g(tripsUiLinkActionM84658r.getTarget()), false, true, false, 20, null));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m84650j(TripsUIItemCardLinkContextualContent tripsUIItemCardLinkContextualContent, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m84647g(tripsUIItemCardLinkContextualContent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m84651k(final TripsUIItemCardLinkContextualContent tripsUIItemCardLinkContextualContent, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Modifier.Companion companion;
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1818388277);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIItemCardLinkContextualContent) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1818388277, i15, -1, "com.eg.shareduicomponents.trips.tripItems.contextualContent.ItemCardLinkContextualContentCardBody (ContextualCardLinkContent.kt:103)");
            }
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion2, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(modifierM7573h, c18518c.m48112A5(interfaceC3048aMo12172C, i17));
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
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
            UIGraphicFragment.OnIllustration onIllustrationM84657q = m84657q(tripsUIItemCardLinkContextualContent);
            interfaceC3048aMo12172C.mo12271u(1837918104);
            if (onIllustrationM84657q == null) {
                companion = companion2;
                i16 = 0;
            } else {
                companion = companion2;
                i16 = 0;
                C18399a0.m45666b(new AbstractC62206h.Remote(onIllustrationM84657q.getLink(), false, null, false, 14, null), C1998d1.m7352o(C3519q2.m15206a(companion2, "IllustrationGraphic"), 0.0f, 0.0f, c18518c.m48469t5(interfaceC3048aMo12172C, i17), 0.0f, 11, null), onIllustrationM84657q.getDescription(), new AbstractC62205g.SizeValue(c18518c.m48306Z1(interfaceC3048aMo12172C, i17), c18518c.m48306Z1(interfaceC3048aMo12172C, i17), null), null, null, null, 0, false, null, null, null, null, interfaceC3048aMo12172C, 0, 0, 8176);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion4 = companion;
            m84653m(InterfaceC2035o1.m7538e(c2038p1, companion4, 1.0f, false, 2, null), tripsUIItemCardLinkContextualContent.getPrimary(), interfaceC3048aMo12172C, i16);
            TripsUIItemCardLinkContextualContent.TrailingIcon trailingIcon = tripsUIItemCardLinkContextualContent.getTrailingIcon();
            interfaceC3048aMo12172C.mo12271u(1837937223);
            if (trailingIcon != null) {
                C28410b1.m84691w(C3519q2.m15206a(companion4, "TrailingIcon"), trailingIcon.getIconFragment(), interfaceC3048aMo12172C, 6);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fw2.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28409b0.m84652l(tripsUIItemCardLinkContextualContent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m84652l(TripsUIItemCardLinkContextualContent tripsUIItemCardLinkContextualContent, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m84651k(tripsUIItemCardLinkContextualContent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m84653m(Modifier modifier, final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Modifier modifier2;
        InterfaceC3048a interfaceC3048a2;
        final String str2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1172630795);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            str2 = str;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1172630795, i16, -1, "com.eg.shareduicomponents.trips.tripItems.contextualContent.LinkCardContentSection (ContextualCardLinkContent.kt:136)");
            }
            modifier2 = modifier;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(modifier, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null), "ContentSection");
            interfaceC3048aMo12172C.mo12271u(1467864751);
            boolean z14 = (i16 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: fw2.z
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C28409b0.m84654n(str, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            str2 = str;
            C18465v0.m46468a(str2, new AbstractC52073a.b(EnumC52076d.f208149f, null, 0, null, 14, null), modifierM241498f, 0, 0, null, interfaceC3048a2, ((i16 >> 3) & 14) | (AbstractC52073a.b.f208126f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fw2.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28409b0.m84655o(modifier2, str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m84654n(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, 2.0f);
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m84655o(Modifier modifier, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m84653m(modifier, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final UIGraphicFragment.OnIllustration m84657q(TripsUIItemCardLinkContextualContent tripsUIItemCardLinkContextualContent) {
        UIGraphicFragment uIGraphicFragment;
        TripsUIItemCardLinkContextualContent.LeadingGraphic leadingGraphic = tripsUIItemCardLinkContextualContent.getLeadingGraphic();
        if (leadingGraphic == null || (uIGraphicFragment = leadingGraphic.getUIGraphicFragment()) == null) {
            return null;
        }
        return uIGraphicFragment.getOnIllustration();
    }

    /* renamed from: r */
    public static final TripsUiLinkAction m84658r(TripsUIItemCardLinkContextualContent tripsUIItemCardLinkContextualContent) {
        return tripsUIItemCardLinkContextualContent.getLinkAction().getTripsUiLinkAction();
    }
}
