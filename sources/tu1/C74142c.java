package tu1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import ge.EgdsIconText;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import lt1.C45278k;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import qq1.C62934o;

/* compiled from: InactivityWarningCountDownTimerText.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"", "timer", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "", "b", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;Landroidx/compose/runtime/a;I)V", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tu1.c */
/* loaded from: classes18.dex */
public final class C74142c {
    /* renamed from: b */
    public static final void m233775b(@NotNull final String timer, @NotNull final Icon icon, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(timer, "timer");
        Intrinsics.checkNotNullParameter(icon, "icon");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-312906723);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(timer) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(icon) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-312906723, i15, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.common.sessiontimeout.InactivityWarningCountDownTimerText (InactivityWarningCountDownTimerText.kt:18)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "inactivityWarningScreenCountDownTimerText");
            StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
            C62934o.m195910c(modifierM15206a, new EgdsIconText(new EgdsIconText.Icon(C45278k.m142997a(stringCompanionObject), icon), timer, C45278k.m142997a(stringCompanionObject)), C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), new AbstractC52073a.e(EnumC52076d.f208150g, null, 0, null, 14, null), interfaceC3048aMo12172C, (AbstractC52073a.e.f208129f << 9) | 6, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tu1.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74142c.m233776c(timer, icon, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m233776c(String str, Icon icon, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m233775b(str, icon, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
