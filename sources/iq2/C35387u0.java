package iq2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import hq2.InterfaceC32732k;
import hq2.InterfaceC32733l;
import hq2.LodgingSearchFormUIState;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingSearchFormInternal.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a?\u0010\b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u0002H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lhq2/p;", "state", "Lkotlin/Function1;", "Lhq2/k;", "", "publicAction", "Lhq2/l;", "internalAction", "b", "(Lhq2/p;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: iq2.u0 */
/* loaded from: classes2.dex */
public final class C35387u0 {
    /* renamed from: b */
    public static final void m105741b(@NotNull final LodgingSearchFormUIState state, @NotNull final Function1<? super InterfaceC32732k, Unit> publicAction, @NotNull final Function1<? super InterfaceC32733l, Unit> internalAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(publicAction, "publicAction");
        Intrinsics.checkNotNullParameter(internalAction, "internalAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2134533717);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(publicAction) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(internalAction) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2134533717, i15, -1, "com.eg.shareduicomponents.searchtools.forms.lodging.v2.ui.LodgingSearchFormInternal (LodgingSearchFormInternal.kt:12)");
            }
            if (state.getFormInput().getUsePlayback()) {
                interfaceC3048aMo12172C.mo12271u(1966888731);
                if (state.getPlayback().getCollapsePlayback()) {
                    interfaceC3048aMo12172C.mo12271u(1966930922);
                    C35335d.m105616c(state, internalAction, interfaceC3048aMo12172C, (i15 & 14) | ((i15 >> 3) & 112));
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(1967007709);
                    C35362m.m105632c(state, publicAction, internalAction, interfaceC3048aMo12172C, i15 & 1022);
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1967105297);
                C35402z0.m105768e(state, publicAction, internalAction, interfaceC3048aMo12172C, i15 & 1022);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: iq2.t0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35387u0.m105742c(state, publicAction, internalAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m105742c(LodgingSearchFormUIState lodgingSearchFormUIState, Function1 function1, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m105741b(lodgingSearchFormUIState, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
