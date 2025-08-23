package kotlin;

import ai.EgLabsTripCollaborationOnboardingScreenQuery;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.C2654u;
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
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import pc3.EnumC59867a;
import qr1.C62963h;
import rz2.C66903q;
import s72.C68042r;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: HeaderOnBoardingScreen.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lkotlin/Function0;", "", "onClose", "Lai/a$g;", "closeButtonIcon", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkotlin/jvm/functions/Function0;Lai/a$g;Landroidx/compose/runtime/a;I)V", "one-graph-experience_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hj2.d, reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C90410d {
    /* renamed from: c */
    public static final void m95483c(@NotNull final Function0<Unit> onClose, final EgLabsTripCollaborationOnboardingScreenQuery.EgLabsTripCollaborationOnboardingScreen egLabsTripCollaborationOnboardingScreen, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        long jM47616hh;
        EgLabsTripCollaborationOnboardingScreenQuery.CloseButtonIcon closeButtonIcon;
        Icon icon;
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1929553406);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(onClose) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(egLabsTripCollaborationOnboardingScreen) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1929553406, i15, -1, "com.eg.shareduicomponents.oneGraphExperience.multiParticipantChat.onboarding.HeaderOnBoardingScreen (HeaderOnBoardingScreen.kt:32)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7574i(companion, c18518c.m48185J6(interfaceC3048aMo12172C, i17)), "headerOnBoardingScreenRow");
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7425f(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            Integer numM195972m = null;
            String token = (egLabsTripCollaborationOnboardingScreen == null || (closeButtonIcon = egLabsTripCollaborationOnboardingScreen.getCloseButtonIcon()) == null || (icon = closeButtonIcon.getIcon()) == null) ? null : icon.getToken();
            interfaceC3048aMo12172C.mo12271u(-1720992897);
            if (token == null) {
                i16 = 0;
            } else {
                i16 = 0;
                numM195972m = C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            int iIntValue = numM195972m != null ? numM195972m.intValue() : C18515R.drawable.icon__chevron_left;
            if (C2654u.m10476a(interfaceC3048aMo12172C, i16)) {
                interfaceC3048aMo12172C.mo12271u(-1720988238);
                jM47616hh = C18516a.f60310a.m47433am(interfaceC3048aMo12172C, C18516a.f60311b);
            } else {
                interfaceC3048aMo12172C.mo12271u(-1720987307);
                jM47616hh = C18516a.f60310a.m47616hh(interfaceC3048aMo12172C, C18516a.f60311b);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a2 = C3519q2.m15206a(companion, "headerOnBoardingScreenBack");
            interfaceC3048aMo12172C.mo12271u(-1720982008);
            if ((i15 & 14) == 4) {
                i16 = 1;
            }
            int i18 = (interfaceC3048aMo12172C.mo12203Q(egLabsTripCollaborationOnboardingScreen) ? 1 : 0) | i16 | (interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) ? 1 : 0);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (i18 != 0 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: hj2.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C90410d.m95484d(onClose, egLabsTripCollaborationOnboardingScreen, interfaceC74590vM234673a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18470y.m46503d(iIntValue, EnumC59867a.f237977h, C1998d1.m7352o(C2258n.m8471d(modifierM15206a2, false, null, null, (Function0) objMo12199O, 7, null), c18518c.m48120B5(interfaceC3048aMo12172C, i17), 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i17), 0.0f, 10, null), null, jM47616hh, interfaceC3048aMo12172C, 48, 8);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hj2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90410d.m95485e(onClose, egLabsTripCollaborationOnboardingScreen, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m95484d(Function0 function0, EgLabsTripCollaborationOnboardingScreenQuery.EgLabsTripCollaborationOnboardingScreen egLabsTripCollaborationOnboardingScreen, InterfaceC74590v interfaceC74590v) {
        function0.invoke();
        EgLabsTripCollaborationOnboardingScreenQuery.CloseButtonAnalytics closeButtonAnalytics = egLabsTripCollaborationOnboardingScreen != null ? egLabsTripCollaborationOnboardingScreen.getCloseButtonAnalytics() : null;
        if (closeButtonAnalytics != null) {
            C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics(closeButtonAnalytics.getLinkName(), closeButtonAnalytics.getReferrerId(), vr0.f205000g));
        }
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m95485e(Function0 function0, EgLabsTripCollaborationOnboardingScreenQuery.EgLabsTripCollaborationOnboardingScreen egLabsTripCollaborationOnboardingScreen, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m95483c(function0, egLabsTripCollaborationOnboardingScreen, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
