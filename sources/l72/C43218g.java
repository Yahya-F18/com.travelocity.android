package l72;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qr1.C62963h;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;

/* compiled from: ArticleLink.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a-\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"", TextNodeElement.JSON_PROPERTY_TEXT, "iconToken", "Lkotlin/Function0;", "", "onClick", "b", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "help-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l72.g */
/* loaded from: classes19.dex */
public final class C43218g {
    /* renamed from: b */
    public static final void m136394b(@NotNull final String text, @NotNull final String iconToken, @NotNull Function0<Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function0<Unit> function0;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(iconToken, "iconToken");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-238911103);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(text) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(iconToken) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function0 = onClick;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-238911103, i16, -1, "com.eg.shareduicomponents.helpcenter.helparticles.common.ArticleLink (ArticleLink.kt:16)");
            }
            Integer numM195972m = C62963h.m195972m(iconToken, null, interfaceC3048aMo12172C, (i16 >> 3) & 14, 1);
            if (numM195972m != null) {
                interfaceC3048aMo12172C.mo12271u(-579421324);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18409b0.m45711a(new AbstractC72106j.d(text, EnumC72105i.f289076g, false, false, numM195972m.intValue(), null, 44, null), C3519q2.m15206a(Modifier.INSTANCE, "Help Articles Standard Link"), onClick, false, interfaceC3048a2, AbstractC72106j.d.f289106l | 48 | (i16 & 896), 8);
                interfaceC3048aMo12172C.mo12262r();
                function0 = onClick;
            } else {
                interfaceC3048aMo12172C.mo12271u(-579082928);
                function0 = onClick;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18409b0.m45711a(new AbstractC72106j.c(text, EnumC72105i.f289076g, false, false, 0.0f, 0, null, 124, null), C3519q2.m15206a(Modifier.INSTANCE, "Help Articles Standard Link"), function0, false, interfaceC3048a2, AbstractC72106j.c.f289105k | 48 | (i16 & 896), 8);
                interfaceC3048a2.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: l72.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C43218g.m136395c(text, iconToken, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m136395c(String str, String str2, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m136394b(str, str2, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
