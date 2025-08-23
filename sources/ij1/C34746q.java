package ij1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ca3.C7810a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsStandardBadge;
import ke.Mark;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qr1.C62963h;
import s72.C68039o;
import vb3.AbstractC77610d;
import vb3.EnumC77608b;
import wc3.AbstractC79166b;

/* compiled from: ActivitySlimCardBadge.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lge/r7;", "badge", "Landroidx/compose/ui/Modifier;", "modifier", "", "b", "(Lge/r7;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ij1.q */
/* loaded from: classes18.dex */
public final class C34746q {
    /* renamed from: b */
    public static final void m103530b(final EgdsStandardBadge egdsStandardBadge, @NotNull final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        AbstractC79166b bVar;
        Icon icon;
        Mark mark;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1458183323);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(egdsStandardBadge) ? 4 : 2) | i14;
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
                C3049b.m12472S(-1458183323, i15, -1, "com.eg.shareduicomponents.activities.lx.srp.searchresults.presentation.card.ActivityBadge (ActivitySlimCardBadge.kt:19)");
            }
            if (egdsStandardBadge != null) {
                AbstractC77610d abstractC77610dM213522b = C68039o.m213522b(egdsStandardBadge.getTheme(), EnumC77608b.f316456j);
                EgdsStandardBadge.Graphic graphic = egdsStandardBadge.getGraphic();
                interfaceC3048aMo12172C.mo12271u(-2072383544);
                if (graphic == null) {
                    bVar = null;
                } else if (graphic.getOnMark() != null) {
                    interfaceC3048aMo12172C.mo12271u(-937656784);
                    EgdsStandardBadge.OnMark onMark = graphic.getOnMark();
                    String token = (onMark == null || (mark = onMark.getMark()) == null) ? null : mark.getToken();
                    Integer numM195972m = token == null ? null : C62963h.m195972m(token, null, interfaceC3048aMo12172C, 0, 1);
                    bVar = new AbstractC79166b.b(numM195972m != null ? numM195972m.intValue() : C18376R.drawable.mark__mod__low_tier, null, 2, null);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-937485509);
                    EgdsStandardBadge.OnIcon onIcon = graphic.getOnIcon();
                    String token2 = (onIcon == null || (icon = onIcon.getIcon()) == null) ? null : icon.getToken();
                    Integer numM195972m2 = token2 == null ? null : C62963h.m195972m(token2, null, interfaceC3048aMo12172C, 0, 1);
                    AbstractC79166b.a aVar = new AbstractC79166b.a(numM195972m2 != null ? numM195972m2.intValue() : C18376R.drawable.mark__mod__low_tier, null, null, 6, null);
                    interfaceC3048aMo12172C.mo12262r();
                    bVar = aVar;
                }
                interfaceC3048aMo12172C.mo12262r();
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM15206a = C3519q2.m15206a(C3080h.m12843a(C1998d1.m7348k(modifier, c18518c.m48120B5(interfaceC3048aMo12172C, i16)), C2329e.m8720d(c18518c.m48407m(interfaceC3048aMo12172C, i16))), "ActivityBadge");
                String text = egdsStandardBadge.getText();
                if (egdsStandardBadge.getGraphic() == null) {
                    bVar = null;
                }
                C7810a.m32195a(abstractC77610dM213522b, modifierM15206a, text, bVar, null, interfaceC3048aMo12172C, AbstractC77610d.f316499b | (AbstractC79166b.f326105c << 9), 16);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ij1.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34746q.m103531c(egdsStandardBadge, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m103531c(EgdsStandardBadge egdsStandardBadge, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m103530b(egdsStandardBadge, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
