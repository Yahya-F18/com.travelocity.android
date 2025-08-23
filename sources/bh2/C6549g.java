package bh2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18472z;
import gd3.EGDSIconSpotlightAttributes;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pc3.EnumC59868b;
import qr1.C62963h;
import s72.C68032h;

/* compiled from: HighlightIcon.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/bex/graphqlmodels/egds/fragment/Icon;", "Landroidx/compose/ui/Modifier;", "modifier", "", "b", "(Lcom/bex/graphqlmodels/egds/fragment/Icon;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bh2.g */
/* loaded from: classes19.dex */
public final class C6549g {
    /* renamed from: b */
    public static final void m28556b(@NotNull final Icon icon, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(icon, "<this>");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1945486072);
        if ((Integer.MIN_VALUE & i15) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(icon) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1945486072, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.common.component.HighlightSpotlightIcon (HighlightIcon.kt:17)");
            }
            Integer numM195972m = C62963h.m195972m(icon.getId(), "icon__", interfaceC3048aMo12172C, 48, 0);
            if (numM195972m != null) {
                int iIntValue = numM195972m.intValue();
                Modifier modifierM15206a = C3519q2.m15206a(modifier, "HighlightIcon");
                EnumC59868b enumC59868bM213510a = C68032h.m213510a(icon.getSpotLight());
                if (enumC59868bM213510a == null) {
                    enumC59868bM213510a = EnumC59868b.f237984f;
                }
                C18472z.m46564b(new EGDSIconSpotlightAttributes(iIntValue, false, null, enumC59868bM213510a, 6, null), modifierM15206a, interfaceC3048aMo12172C, 0, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: bh2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C6549g.m28557c(icon, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m28557c(Icon icon, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m28556b(icon, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
