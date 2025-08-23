package ii2;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2042r0;
import androidx.compose.foundation.layout.EnumC2048t0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ca3.C7810a;
import com.expediagroup.egds.components.core.composables.C18430g0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsStandardBadge;
import ke.Mark;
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
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p813zj.LoyaltyAccountBadge;
import qr1.C62963h;
import s72.C68039o;
import vb3.AbstractC77610d;
import vb3.EnumC77608b;

/* compiled from: AccountBadge.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lzj/n1;", "badge", "", "b", "(Landroidx/compose/ui/Modifier;Lzj/n1;Landroidx/compose/runtime/a;II)V", "Lge/r7;", "Lvb3/b;", "d", "(Lge/r7;)Lvb3/b;", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ii2.b */
/* loaded from: classes18.dex */
public final class C34635b {
    /* renamed from: b */
    public static final void m103251b(Modifier modifier, @NotNull final LoyaltyAccountBadge badge, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048a2;
        Mark mark;
        Mark mark2;
        Intrinsics.checkNotNullParameter(badge, "badge");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(639428814);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(badge) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(639428814, i16, -1, "com.eg.shareduicomponents.loyaltyaccountsummary.AccountBadge (AccountBadge.kt:27)");
            }
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7434o(C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier3);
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
            interfaceC3048aMo12172C.mo12271u(1825272160);
            EgdsStandardBadge egdsStandardBadge = badge.getTier().getEgdsStandardBadge();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion2, "badgeTravelerComposable");
            String accessibility = egdsStandardBadge.getAccessibility();
            String text = egdsStandardBadge.getText();
            if (text == null) {
                text = "";
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C7810a.m32195a(new AbstractC77610d.Loyalty(C68039o.m213530j(egdsStandardBadge.getTheme()), m103253d(egdsStandardBadge)), modifierM15206a, text, null, accessibility, interfaceC3048a2, AbstractC77610d.Loyalty.f316501e | 48, 8);
            interfaceC3048a2.mo12262r();
            LoyaltyAccountBadge.CreditCardIcon creditCardIcon = badge.getCreditCardIcon();
            String description = null;
            String token = (creditCardIcon == null || (mark2 = creditCardIcon.getMark()) == null) ? null : mark2.getToken();
            interfaceC3048a2.mo12271u(1825286354);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, null, interfaceC3048a2, 0, 1);
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(1825287504);
            if (numM195972m != null) {
                int iIntValue = numM195972m.intValue();
                String separator = badge.getSeparator();
                interfaceC3048a2.mo12271u(1825288741);
                if (separator != null) {
                    C18465v0.m46468a(separator, new AbstractC52073a.b(EnumC52076d.f208149f, null, 0, null, 14, null), C3519q2.m15206a(companion2, "badgeSeparatorTravelerComposable"), 0, 0, null, interfaceC3048a2, (AbstractC52073a.b.f208126f << 3) | 384, 56);
                    interfaceC3048a2 = interfaceC3048a2;
                }
                interfaceC3048a2.mo12262r();
                Modifier modifierM15206a2 = C3519q2.m15206a(C2042r0.m7555a(companion2, EnumC2048t0.Max), "badgeCreditCardTravelerComposable");
                LoyaltyAccountBadge.CreditCardIcon creditCardIcon2 = badge.getCreditCardIcon();
                if (creditCardIcon2 != null && (mark = creditCardIcon2.getMark()) != null) {
                    description = mark.getDescription();
                }
                InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                C18430g0.m45932a(iIntValue, modifierM15206a2, description, interfaceC3048a3, 48, 0);
                interfaceC3048a2 = interfaceC3048a3;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ii2.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34635b.m103252c(modifier3, badge, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m103252c(Modifier modifier, LoyaltyAccountBadge loyaltyAccountBadge, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m103251b(modifier, loyaltyAccountBadge, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: d */
    public static final EnumC77608b m103253d(EgdsStandardBadge egdsStandardBadge) {
        return Intrinsics.m123810e(egdsStandardBadge.getSize(), "large") ? EnumC77608b.f316457k : EnumC77608b.f316456j;
    }
}
