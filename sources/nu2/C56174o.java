package nu2;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c70.TripsUIAcceptInvitePrimer;
import c70.TripsUIInviteLandingSuccessResponse;
import c70.TripsUIInviteLandingTripCard;
import com.expedia.cars.utils.ReqResponseLog;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21585p;
import db3.EGDSColorTheme;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52075c;
import p307i2.C33519j;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import rz2.C66903q;
import t50.TripsUIButton;
import t50.TripsUIPrimaryButton;
import tv2.AbstractC74249l0;
import tv2.C74238g;
import tv2.C74273y;
import tv2.InterfaceC74271w0;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import va2.C77517d;
import vj0.InterfaceC77835d;
import vu2.InterfaceC78415a;
import wu2.C80949b;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv2.C84037a;

/* compiled from: InviteLandingSuccessView.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0006\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0007\u0010\u0004\u001a\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\b\u0010\u0004\u001a\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\u000b\u0010\f\"\u001a\u0010\u0010\u001a\u0004\u0018\u00010\r*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\"\u0018\u0010\u0014\u001a\u00020\u0011*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\"\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u0015*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019²\u0006\u000e\u0010\u0005\u001a\u0004\u0018\u00010\u00008\nX\u008a\u0084\u0002"}, m122960d2 = {"Lc70/o;", ReqResponseLog.KEY_RESPONSE, "", "x", "(Lc70/o;Landroidx/compose/runtime/a;I)V", "data", "k", "q", "s", "Lc70/x;", "card", "u", "(Lc70/x;Landroidx/compose/runtime/a;I)V", "Lt50/c1;", "A", "(Lc70/o;)Lt50/c1;", "acceptButton", "Lc70/a;", "C", "(Lc70/o;)Lc70/a;", "acceptInvitePrimer", "Lt50/c1$a;", "B", "(Lc70/o;)Lt50/c1$a;", "acceptInviteEvent", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nu2.o */
/* loaded from: classes2.dex */
public final class C56174o {
    /* renamed from: A */
    public static final TripsUIButton m175332A(TripsUIInviteLandingSuccessResponse tripsUIInviteLandingSuccessResponse) {
        TripsUIPrimaryButton tripsUIPrimaryButton = tripsUIInviteLandingSuccessResponse.getAcceptInviteButton().getButton().getTripsUIPrimaryButton();
        if (tripsUIPrimaryButton != null) {
            return tripsUIPrimaryButton.getTripsUIButton();
        }
        return null;
    }

    /* renamed from: B */
    public static final TripsUIButton.ClickAnalytics m175333B(TripsUIInviteLandingSuccessResponse tripsUIInviteLandingSuccessResponse) {
        TripsUIButton tripsUIButton;
        TripsUIPrimaryButton tripsUIPrimaryButton = tripsUIInviteLandingSuccessResponse.getAcceptInviteButton().getButton().getTripsUIPrimaryButton();
        if (tripsUIPrimaryButton == null || (tripsUIButton = tripsUIPrimaryButton.getTripsUIButton()) == null) {
            return null;
        }
        return tripsUIButton.getClickAnalytics();
    }

    /* renamed from: C */
    public static final TripsUIAcceptInvitePrimer m175334C(TripsUIInviteLandingSuccessResponse tripsUIInviteLandingSuccessResponse) {
        return tripsUIInviteLandingSuccessResponse.getAcceptInviteButton().getPrimer().getTripsUIAcceptInvitePrimer();
    }

    /* renamed from: k */
    public static final void m175345k(final TripsUIInviteLandingSuccessResponse tripsUIInviteLandingSuccessResponse, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1763114193);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIInviteLandingSuccessResponse) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1763114193, i15, -1, "com.eg.shareduicomponents.trips.inviteLanding.AcceptInviteButton (InviteLandingSuccessView.kt:76)");
            }
            final InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(-855386460);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            KClass[] kClassArr = {Reflection.m123839c(C74273y.class)};
            interfaceC3048aMo12172C.mo12271u(-855383568);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: nu2.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C56174o.m175350p(interfaceC53449i1, (AbstractC74249l0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C74238g.m233964b(kClassArr, null, null, null, (Function1) objMo12199O2, interfaceC3048aMo12172C, 24576, 14);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12271u(-855376408);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC77835d);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: nu2.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C56174o.m175346l(interfaceC77835d, (List) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC78415a interfaceC78415aM256110a = C80949b.m256110a(m175334C(tripsUIInviteLandingSuccessResponse), "InviteLandingSuccessView", null, (Function1) objMo12199O3, interfaceC3048aMo12172C, 48, 4);
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(-855362286);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(tripsUIInviteLandingSuccessResponse);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: nu2.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C56174o.m175347m(tripsUIInviteLandingSuccessResponse, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241498f(modifierM7573h, false, (Function1) objMo12199O4, 1, null), "InviteLandingSuccessView_AcceptInviteButton");
            boolean zBooleanValue = ((Boolean) interfaceC53449i1.getValue()).booleanValue();
            AbstractC82441k.Primary primary = new AbstractC82441k.Primary(EnumC82438h.f340253g);
            TripsUIButton tripsUIButtonM175332A = m175332A(tripsUIInviteLandingSuccessResponse);
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(primary, null, tripsUIButtonM175332A != null ? tripsUIButtonM175332A.getPrimary() : null, false, zBooleanValue, false, null, 106, null);
            interfaceC3048aMo12172C.mo12271u(-855346604);
            boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(tripsUIInviteLandingSuccessResponse) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(interfaceC78415aM256110a);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function0() { // from class: nu2.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C56174o.m175348n(interfaceC53449i1, tripsUIInviteLandingSuccessResponse, interfaceC78415aM256110a, tracking);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O5, modifierM15206a, null, interfaceC3048aMo12172C, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nu2.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56174o.m175349o(tripsUIInviteLandingSuccessResponse, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m175346l(InterfaceC77835d interfaceC77835d, List signals) {
        Intrinsics.checkNotNullParameter(signals, "signals");
        Iterator it = signals.iterator();
        while (it.hasNext()) {
            interfaceC77835d.publish((AbstractC74249l0) it.next());
        }
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m175347m(TripsUIInviteLandingSuccessResponse tripsUIInviteLandingSuccessResponse, InterfaceC77038w semantics) {
        String accessibility;
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        TripsUIButton tripsUIButtonM175332A = m175332A(tripsUIInviteLandingSuccessResponse);
        if (tripsUIButtonM175332A != null && (accessibility = tripsUIButtonM175332A.getAccessibility()) != null) {
            C77035t.m241632d0(semantics, accessibility);
        }
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m175348n(InterfaceC53449i1 interfaceC53449i1, TripsUIInviteLandingSuccessResponse tripsUIInviteLandingSuccessResponse, InterfaceC78415a interfaceC78415a, InterfaceC74590v interfaceC74590v) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        TripsUIButton.ClickAnalytics clickAnalyticsM175333B = m175333B(tripsUIInviteLandingSuccessResponse);
        if (clickAnalyticsM175333B != null) {
            C84037a.m264407d(interfaceC74590v, clickAnalyticsM175333B.getUisPrimeClientSideAnalytics(), null, null, 6, null);
        }
        interfaceC78415a.execute();
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m175349o(TripsUIInviteLandingSuccessResponse tripsUIInviteLandingSuccessResponse, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m175345k(tripsUIInviteLandingSuccessResponse, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m175350p(InterfaceC53449i1 interfaceC53449i1, AbstractC74249l0 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        Payload payload = signal.getPayload();
        interfaceC53449i1.setValue(Boolean.valueOf((Intrinsics.m123810e(payload, InterfaceC74271w0.c.f300125a) || Intrinsics.m123810e(payload, InterfaceC74271w0.a.f300123a)) ? false : true));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m175351q(final TripsUIInviteLandingSuccessResponse tripsUIInviteLandingSuccessResponse, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(308747246);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(tripsUIInviteLandingSuccessResponse) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(308747246, i15, -1, "com.eg.shareduicomponents.trips.inviteLanding.Description (InviteLandingSuccessView.kt:128)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "InviteLandingSuccessView_Description");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(791624533);
            int i16 = 0;
            for (Object obj : tripsUIInviteLandingSuccessResponse.m31652f()) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    C41063f.m123537x();
                }
                C18465v0.m46468a((String) obj, new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 60);
                interfaceC3048aMo12172C.mo12271u(791629638);
                if (i16 == C41063f.m123529p(tripsUIInviteLandingSuccessResponse.m31652f())) {
                    C2049t1.m7612a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                i16 = i17;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nu2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C56174o.m175352r(tripsUIInviteLandingSuccessResponse, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m175352r(TripsUIInviteLandingSuccessResponse tripsUIInviteLandingSuccessResponse, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m175351q(tripsUIInviteLandingSuccessResponse, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m175353s(final TripsUIInviteLandingSuccessResponse tripsUIInviteLandingSuccessResponse, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(129778164);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIInviteLandingSuccessResponse) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(129778164, i15, -1, "com.eg.shareduicomponents.trips.inviteLanding.Heading (InviteLandingSuccessView.kt:145)");
            }
            C18400a1.m45685a(C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), "InviteLandingSuccessView_Heading"), new EGDSTypographyAttributes(tripsUIInviteLandingSuccessResponse.getPrimary(), null, false, null, null, C33519j.INSTANCE.m99530f(), 30, null), AbstractC52077e.f.f208203b, interfaceC3048aMo12172C, (AbstractC52077e.f.f208212k << 6) | (EGDSTypographyAttributes.f58720g << 3), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nu2.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56174o.m175354t(tripsUIInviteLandingSuccessResponse, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m175354t(TripsUIInviteLandingSuccessResponse tripsUIInviteLandingSuccessResponse, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m175353s(tripsUIInviteLandingSuccessResponse, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m175355u(final TripsUIInviteLandingTripCard tripsUIInviteLandingTripCard, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-672900100);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12203Q(tripsUIInviteLandingTripCard) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-672900100, i15, -1, "com.eg.shareduicomponents.trips.inviteLanding.ImageCard (InviteLandingSuccessView.kt:159)");
            }
            EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048aMo12172C.mo12231e(C21585p.m63423d());
            List listM123530q = C41063f.m123530q(Color.m13116j(eGDSColorTheme.getScrimOpacityNone()), Color.m13116j(eGDSColorTheme.getScrimOpacityXxLow()), Color.m13116j(eGDSColorTheme.getScrimOpacityLow()), Color.m13116j(eGDSColorTheme.getScrimOpacityHigh()));
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C3080h.m12843a(C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 7, null), C2329e.m8720d(c18518c.m48511z(interfaceC3048aMo12172C, i16))), "InviteLandingSuccessView_ImageCard");
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12801d(), false);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C18399a0.m45666b(new AbstractC62206h.Remote(tripsUIInviteLandingTripCard.getImage().getUrl(), false, null, false, 14, null), C77517d.m243247d(companion, AbstractC3154b0.Companion.m13221m(AbstractC3154b0.INSTANCE, listM123530q, 0.0f, 0.0f, 0, 14, null), 0.5f, 0, 4, null), tripsUIInviteLandingTripCard.getImage().getDescription(), new AbstractC62205g.FillMaxWidth(0.0f, 1, null), EnumC62199a.f247569f, null, null, 0, false, null, null, null, null, interfaceC3048aMo12172C, 24576, 0, 8160);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            Modifier modifierM7352o = C1998d1.m7352o(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 6, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            interfaceC3048aMo12172C.mo12271u(1464904826);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: nu2.l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C56174o.m175356v((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(tripsUIInviteLandingTripCard.getTripName(), new AbstractC52073a.g(null, EnumC52075c.f208141l, 0, null, 13, null), C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.g.f208131f << 3, 56);
            interfaceC3048aMo12172C.mo12271u(1464913335);
            Iterator<T> it = tripsUIInviteLandingTripCard.m31684c().iterator();
            while (it.hasNext()) {
                C18465v0.m46468a((String) it.next(), new AbstractC52073a.c(null, EnumC52075c.f208141l, 0, null, 13, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 60);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nu2.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56174o.m175357w(tripsUIInviteLandingTripCard, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m175356v(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m175357w(TripsUIInviteLandingTripCard tripsUIInviteLandingTripCard, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m175355u(tripsUIInviteLandingTripCard, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m175358x(final TripsUIInviteLandingSuccessResponse tripsUIInviteLandingSuccessResponse, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-790119768);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIInviteLandingSuccessResponse) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-790119768, i15, -1, "com.eg.shareduicomponents.trips.inviteLanding.InviteLandingSuccessView (InviteLandingSuccessView.kt:54)");
            }
            interfaceC3048aMo12172C.mo12271u(-1567666241);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(tripsUIInviteLandingSuccessResponse, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            TripsUIInviteLandingSuccessResponse tripsUIInviteLandingSuccessResponseM175359y = m175359y((InterfaceC53449i1) objMo12199O);
            if (tripsUIInviteLandingSuccessResponseM175359y != null) {
                Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7350m(Modifier.INSTANCE, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null), 0.0f, 1, null);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2044s c2044s = C2044s.f10280a;
                m175353s(tripsUIInviteLandingSuccessResponseM175359y, interfaceC3048aMo12172C, 0);
                TripsUIInviteLandingSuccessResponse.Card card = tripsUIInviteLandingSuccessResponseM175359y.getCard();
                interfaceC3048aMo12172C.mo12271u(-1369620752);
                if (card != null) {
                    m175355u(card.getTripsUIInviteLandingTripCard(), interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                m175351q(tripsUIInviteLandingSuccessResponseM175359y, interfaceC3048aMo12172C, 0);
                m175345k(tripsUIInviteLandingSuccessResponseM175359y, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nu2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56174o.m175360z(tripsUIInviteLandingSuccessResponse, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final TripsUIInviteLandingSuccessResponse m175359y(InterfaceC53449i1<TripsUIInviteLandingSuccessResponse> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: z */
    public static final Unit m175360z(TripsUIInviteLandingSuccessResponse tripsUIInviteLandingSuccessResponse, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m175358x(tripsUIInviteLandingSuccessResponse, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
