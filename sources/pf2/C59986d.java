package pf2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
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
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p369k3.C38633b;
import rf3.C65389h;
import sy.CheaperDatesContentFragment;

/* compiled from: CheaperDatesInfoDialog.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lsy/a2$d;", "overlayContent", "", "b", "(Lsy/a2$d;Landroidx/compose/runtime/a;I)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pf2.d */
/* loaded from: classes19.dex */
public final class C59986d {
    /* renamed from: b */
    public static final void m187382b(@NotNull final CheaperDatesContentFragment.OnCheaperDatesDisclaimer overlayContent, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(overlayContent, "overlayContent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1162225881);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(overlayContent) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1162225881, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.cheaperDates.CheaperDatesInfoDialog (CheaperDatesInfoDialog.kt:20)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "CheaperDatesOverlay");
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(modifierM15206a, c18518c.m48144E5(interfaceC3048aMo12172C, i16));
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier modifierM15206a2 = C3519q2.m15206a(companion, "CheaperDatesOverlayDescription");
            String strValueOf = String.valueOf(overlayContent.getDescription());
            AbstractC52073a.c cVar = new AbstractC52073a.c(null, null, 0, null, 15, null);
            int i17 = AbstractC52073a.c.f208127f;
            C18465v0.m46468a(strValueOf, cVar, modifierM15206a2, 0, 0, null, interfaceC3048aMo12172C, (i17 << 3) | 384, 56);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            C65389h.m204566h(C59982b.m187376b(overlayContent), C59982b.m187375a(overlayContent), C1998d1.m7350m(C2043r1.m7573h(C3519q2.m15206a(companion, "CheaperDatesOverlayRangeIndicator"), 0.0f, 1, null), 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 1, null), overlayContent.getRangeIndicator().getAccessibility(), 0.0f, 0.0f, interfaceC3048aMo12172C, 0, 48);
            String footer = overlayContent.getFooter();
            interfaceC3048aMo12172C.mo12271u(-1819264820);
            if (footer != null) {
                C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
                C18465v0.m46468a(C38633b.m115537a(footer, 63).toString(), new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(companion, "CheaperDatesOverlayFooter"), 0, 0, null, interfaceC3048aMo12172C, (i17 << 3) | 384, 56);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pf2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C59986d.m187383c(overlayContent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m187383c(CheaperDatesContentFragment.OnCheaperDatesDisclaimer onCheaperDatesDisclaimer, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m187382b(onCheaperDatesDisclaimer, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
