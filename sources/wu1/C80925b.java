package wu1;

import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.tokens.C18518c;
import ke.Image;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p699wb.CreditCardFAQSectionQuery;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;

/* compiled from: CardIssuerLogo.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lwb/a0$b;", "data", "", "b", "(Lwb/a0$b;Landroidx/compose/runtime/a;I)V", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wu1.b */
/* loaded from: classes18.dex */
public final class C80925b {
    /* renamed from: b */
    public static final void m256062b(final CreditCardFAQSectionQuery.CardIssuerLogo cardIssuerLogo, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1931341364);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(cardIssuerLogo) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1931341364, i15, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.faq.CardIssuerLogo (CardIssuerLogo.kt:18)");
            }
            if (cardIssuerLogo == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                Image image = C2654u.m10476a(interfaceC3048aMo12172C, 0) ? cardIssuerLogo.getDark().getImage() : cardIssuerLogo.getLight().getImage();
                Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18399a0.m45666b(new AbstractC62206h.Remote(image.m120543g(), false, null, false, 12, null), C3519q2.m15206a(C2043r1.m7574i(C1998d1.m7352o(modifierM7573h, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 5, null), c18518c.m48120B5(interfaceC3048aMo12172C, i16)), "pillarPageFAQCardIssuerLogo"), image.m120541e(), null, EnumC62199a.f247576m, null, EnumC62201c.f247586d, 0, false, null, null, null, null, interfaceC3048a2, 1597440, 0, 8104);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wu1.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C80925b.m256063c(cardIssuerLogo, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m256063c(CreditCardFAQSectionQuery.CardIssuerLogo cardIssuerLogo, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256062b(cardIssuerLogo, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
