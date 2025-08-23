package kotlin;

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
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ca3.C7810a;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18522g;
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
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p607t1.C71326e;
import pc3.EnumC59867a;
import qr1.C62963h;
import qs1.AbstractC63015x;
import vb3.AbstractC77607a;
import vb3.AbstractC77610d;
import vb3.AbstractC77612f;

/* compiled from: NotificationBadgeAndIcon.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lqs1/x;", "card", "Landroidx/compose/ui/Modifier;", "modifier", "", "b", "(Lqs1/x;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xr1.r2 */
/* loaded from: classes18.dex */
public final class C83822r2 {
    /* renamed from: b */
    public static final void m263913b(@NotNull final AbstractC63015x card, @NotNull final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        C18518c c18518c;
        int i16;
        AbstractC31158c abstractC31158cM223049c;
        float fM48461s5;
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(826861915);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(card) ? 4 : 2) | i14;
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
                C3049b.m12472S(826861915, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.NotificationBadgeAndIcon (NotificationBadgeAndIcon.kt:28)");
            }
            C18518c c18518c2 = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7574i = C2043r1.m7574i(C1998d1.m7352o(modifier, 0.0f, 0.0f, c18518c2.m48120B5(interfaceC3048aMo12172C, i17), 0.0f, 11, null), c18518c2.m48247R4(interfaceC3048aMo12172C, i17));
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7574i);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(1999027748);
            if (card.m196151l()) {
                c18518c = c18518c2;
                i16 = i17;
                C7810a.m32195a(new AbstractC77610d.Notification(AbstractC77612f.a.f316525a, AbstractC77607a.b.f316455a), null, null, null, "Unread Notification", interfaceC3048aMo12172C, AbstractC77610d.Notification.f316504e | 24576, 14);
            } else {
                c18518c = c18518c2;
                i16 = i17;
            }
            interfaceC3048aMo12172C.mo12262r();
            if (StringsKt.m130339n0(card.getCardId())) {
                interfaceC3048aMo12172C.mo12271u(1840654582);
                abstractC31158cM223049c = C18522g.f60324a.m48537F(interfaceC3048aMo12172C, C18522g.f60325b);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1840713296);
                Integer numM195972m = C62963h.m195972m(card.getCom.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt.SHARE_TRIP_ICON_ID java.lang.String(), "icon__", interfaceC3048aMo12172C, 48, 0);
                interfaceC3048aMo12172C.mo12271u(1999042100);
                abstractC31158cM223049c = numM195972m == null ? null : C71326e.m223049c(numM195972m.intValue(), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
                if (abstractC31158cM223049c == null) {
                    abstractC31158cM223049c = C18522g.f60324a.m48537F(interfaceC3048aMo12172C, C18522g.f60325b);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            AbstractC31158c abstractC31158c = abstractC31158cM223049c;
            EnumC59867a enumC59867a = EnumC59867a.f237977h;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            if (card.m196151l()) {
                interfaceC3048aMo12172C.mo12271u(1999050082);
                fM48461s5 = c18518c.m48120B5(interfaceC3048aMo12172C, i16);
            } else {
                interfaceC3048aMo12172C.mo12271u(1999050914);
                fM48461s5 = c18518c.m48461s5(interfaceC3048aMo12172C, i16);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18470y.m46501b(abstractC31158c, enumC59867a, C1998d1.m7352o(companion2, fM48461s5, 0.0f, 0.0f, 0.0f, 14, null), null, null, interfaceC3048aMo12172C, 48, 24);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xr1.q2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83822r2.m263914c(card, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m263914c(AbstractC63015x abstractC63015x, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263913b(abstractC63015x, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
