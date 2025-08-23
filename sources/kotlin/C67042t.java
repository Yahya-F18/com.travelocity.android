package kotlin;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p353jl.TriviaSubmitMutation;
import q12.C61843l;
import uz2.AbstractC76863d;

/* compiled from: TravelTriviaCompletionNavHandler.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a?\u0010\b\u001a\u00020\u00052\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Ljl/j$d;", "state", "Lkotlin/Function0;", "", "onClose", "reloadGameplayCompletion", "b", "(Ln0/d3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "engagement_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s12.t */
/* loaded from: classes19.dex */
public final class C67042t {
    /* renamed from: b */
    public static final void m210192b(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<TriviaSubmitMutation.Data>> state, @NotNull final Function0<Unit> onClose, @NotNull final Function0<Unit> reloadGameplayCompletion, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Intrinsics.checkNotNullParameter(reloadGameplayCompletion, "reloadGameplayCompletion");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-775250245);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClose) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(reloadGameplayCompletion) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-775250245, i15, -1, "com.eg.shareduicomponents.engagement.sweepstakes.navigation.TravelTriviaCompletionNavHandler (TravelTriviaCompletionNavHandler.kt:13)");
            }
            C61843l.m192960r(state.getValue(), onClose, reloadGameplayCompletion, interfaceC3048aMo12172C, (i15 & 896) | AbstractC76863d.f311893d | (i15 & 112));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: s12.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C67042t.m210193c(state, onClose, reloadGameplayCompletion, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m210193c(InterfaceC53426d3 interfaceC53426d3, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m210192b(interfaceC53426d3, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
