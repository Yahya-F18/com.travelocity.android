package cv1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ke.UiLinkAction;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p699wb.CreditCardAwarenessPlacementQuery;
import uz2.AbstractC76863d;

/* compiled from: CreditCardAwarenessPlacement.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aC\u0010\n\u001a\u00020\b2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lwb/t$g;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lke/s3;", "", "onClick", "b", "(Ln0/d3;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cv1.r */
/* loaded from: classes18.dex */
public final class C20720r {
    /* renamed from: b */
    public static final void m60698b(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<CreditCardAwarenessPlacementQuery.Data>> state, Modifier modifier, @NotNull Function1<? super UiLinkAction, Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Function1<? super UiLinkAction, Unit> function1;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2103502218);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function1 = onClick;
            modifier2 = modifier;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(2103502218, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.placement.awareness.CreditCardAwarenessPlacement (CreditCardAwarenessPlacement.kt:24)");
            }
            CreditCardAwarenessPlacementQuery.Data dataMo240752a = state.getValue().mo240752a();
            CreditCardAwarenessPlacementQuery.CreditCardAwarenessPlacement creditCardAwarenessPlacement = dataMo240752a != null ? dataMo240752a.getCreditCardAwarenessPlacement() : null;
            if (creditCardAwarenessPlacement == null) {
                function1 = onClick;
            } else {
                AbstractC76863d<CreditCardAwarenessPlacementQuery.Data> value = state.getValue();
                interfaceC3048aMo12172C.mo12271u(1713397459);
                if (value instanceof AbstractC76863d.Success) {
                    C20717o.m60688e(modifier3, creditCardAwarenessPlacement, onClick, interfaceC3048aMo12172C, ((i16 >> 3) & 14) | (i16 & 896), 0);
                    function1 = onClick;
                } else {
                    function1 = onClick;
                    if (!(value instanceof AbstractC76863d.Loading) && !(value instanceof AbstractC76863d.Error)) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cv1.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C20720r.m60699c(state, modifier2, function1, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m60699c(InterfaceC53426d3 interfaceC53426d3, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m60698b(interfaceC53426d3, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
