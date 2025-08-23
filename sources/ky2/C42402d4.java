package ky2;

import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.lazy.C2079a0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import ma3.C46540c;
import org.jetbrains.annotations.NotNull;
import p618te.VacDynamicCardCarouselFragment;
import p618te.VirtualAgentControlActionableFragment;
import p618te.VirtualAgentControlDynamicCardFragment;
import p618te.VirtualAgentControlDynamicCardItemFragment;
import p658v0.C76975c;

/* compiled from: VacDynamicCardCarousel.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aB\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lte/h2;", "data", "Lkotlin/Function1;", "Lte/e5;", "Lkotlin/ParameterName;", "name", "actionFrag", "", "actionClick", "b", "(Landroidx/compose/ui/Modifier;Lte/h2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ky2.d4 */
/* loaded from: classes2.dex */
public final class C42402d4 {

    /* compiled from: VacDynamicCardCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ky2.d4$a */
    public static final class a implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ VacDynamicCardCarouselFragment f168194d;

        /* renamed from: e */
        public final /* synthetic */ Function1<VirtualAgentControlActionableFragment, Unit> f168195e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(VacDynamicCardCarouselFragment vacDynamicCardCarouselFragment, Function1<? super VirtualAgentControlActionableFragment, Unit> function1) {
            this.f168194d = vacDynamicCardCarouselFragment;
            this.f168195e = function1;
        }

        /* renamed from: a */
        public final void m133541a(InterfaceC2021k EGDSCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            VirtualAgentControlDynamicCardItemFragment.Card card;
            Intrinsics.checkNotNullParameter(EGDSCarousel, "$this$EGDSCarousel");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1603315351, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.VacDynamicCardCarousel.<anonymous> (VacDynamicCardCarousel.kt:22)");
            }
            VirtualAgentControlDynamicCardItemFragment virtualAgentControlDynamicCardItemFragment = this.f168194d.m225633a().get(i14).getVirtualAgentControlDynamicCardItemFragment();
            VirtualAgentControlDynamicCardFragment virtualAgentControlDynamicCardFragment = (virtualAgentControlDynamicCardItemFragment == null || (card = virtualAgentControlDynamicCardItemFragment.getCard()) == null) ? null : card.getVirtualAgentControlDynamicCardFragment();
            if (virtualAgentControlDynamicCardFragment != null) {
                C42456m4.m133679n(Modifier.INSTANCE, virtualAgentControlDynamicCardFragment, this.f168195e, interfaceC3048a, 6);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m133541a(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: b */
    public static final void m133539b(@NotNull final Modifier modifier, @NotNull final VacDynamicCardCarouselFragment data, @NotNull final Function1<? super VirtualAgentControlActionableFragment, Unit> actionClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(actionClick, "actionClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2088772096);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(actionClick) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2088772096, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.VacDynamicCardCarousel (VacDynamicCardCarousel.kt:14)");
            }
            C46540c.m146582g(data.m225633a().size(), modifier, C2079a0.m7737c(0, 0, interfaceC3048aMo12172C, 6, 2), null, null, null, null, null, false, false, null, null, null, null, C76975c.m241308e(1603315351, true, new a(data, actionClick), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i15 << 3) & 112, 24576, 16376);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ky2.c4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C42402d4.m133540c(modifier, data, actionClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m133540c(Modifier modifier, VacDynamicCardCarouselFragment vacDynamicCardCarouselFragment, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m133539b(modifier, vacDynamicCardCarouselFragment, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
