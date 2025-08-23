package z23;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md0.zu3;
import org.jetbrains.annotations.NotNull;
import p607t1.C71327f;

/* compiled from: EGDividerComposable.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lz23/e;", "viewModel", "", "b", "(Lz23/e;Landroidx/compose/runtime/a;I)V", "egcomponents_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z23.b */
/* loaded from: classes3.dex */
public final class C86694b {
    /* renamed from: b */
    public static final void m272188b(@NotNull final InterfaceC86697e viewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1546417063);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(viewModel) : interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1546417063, i15, -1, "com.egcomponents.divider.EGSectionDivider (EGDividerComposable.kt:13)");
            }
            C18452r.m46347a(C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C71327f.m223050a(viewModel.getDivider() == zu3.f207901h ? C18515R.dimen.spacing__1x : C18515R.dimen.spacing__0x, interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 13, null), "TripsSectionContainerDivider"), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: z23.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86694b.m272189c(viewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m272189c(InterfaceC86697e interfaceC86697e, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m272188b(interfaceC86697e, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
