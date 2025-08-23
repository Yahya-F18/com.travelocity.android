package com.expedia.flights.details.splitTicketBanner;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.flights.rateDetails.template.AbstractBlockComposer;
import com.expedia.flights.rateDetails.template.Block;
import hz2.C33416e;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import z42.C86834v0;

/* compiled from: FlightsSplitTicketBannerComposer.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004JG\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\fH\u0015¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/flights/details/splitTicketBanner/FlightsSplitTicketBannerComposer;", "Lcom/expedia/flights/rateDetails/template/AbstractBlockComposer;", "Lcom/expedia/flights/details/splitTicketBanner/FlightsSplitTicketBannerCardItem;", "<init>", "()V", "block", "Landroidx/compose/ui/Modifier;", "modifier", "", "", "", "additionalContextArgs", "Lkotlin/Function1;", "", "onAction", "Content", "(Lcom/expedia/flights/details/splitTicketBanner/FlightsSplitTicketBannerCardItem;Landroidx/compose/ui/Modifier;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsSplitTicketBannerComposer extends AbstractBlockComposer<FlightsSplitTicketBannerCardItem> {
    public static final int $stable = 0;

    @Override // com.expedia.flights.rateDetails.template.AbstractBlockComposer
    public /* bridge */ /* synthetic */ void Content(Block block, Modifier modifier, Map map, Function1 function1, InterfaceC3048a interfaceC3048a, int i14) {
        Content((FlightsSplitTicketBannerCardItem) block, modifier, (Map<String, ? extends Object>) map, (Function1<Object, Unit>) function1, interfaceC3048a, i14);
    }

    public void Content(@NotNull final FlightsSplitTicketBannerCardItem block, @NotNull Modifier modifier, @NotNull Map<String, ? extends Object> additionalContextArgs, @NotNull Function1<Object, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(additionalContextArgs, "additionalContextArgs");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(-1416120021);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1416120021, i14, -1, "com.expedia.flights.details.splitTicketBanner.FlightsSplitTicketBannerComposer.Content (FlightsSplitTicketBannerComposer.kt:17)");
        }
        AppThemeKt.AppTheme(C76975c.m241308e(-794162602, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.details.splitTicketBanner.FlightsSplitTicketBannerComposer.Content.1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                invoke(interfaceC3048a2, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                    interfaceC3048a2.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-794162602, i15, -1, "com.expedia.flights.details.splitTicketBanner.FlightsSplitTicketBannerComposer.Content.<anonymous> (FlightsSplitTicketBannerComposer.kt:19)");
                }
                C33416e c33416e = C33416e.f126056a;
                final FlightsSplitTicketBannerCardItem flightsSplitTicketBannerCardItem = block;
                c33416e.m99020b(C76975c.m241308e(1870820862, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.details.splitTicketBanner.FlightsSplitTicketBannerComposer.Content.1.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                        invoke(interfaceC3048a3, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a3, int i16) {
                        if ((i16 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                            interfaceC3048a3.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(1870820862, i16, -1, "com.expedia.flights.details.splitTicketBanner.FlightsSplitTicketBannerComposer.Content.<anonymous>.<anonymous> (FlightsSplitTicketBannerComposer.kt:20)");
                        }
                        C86834v0.m272566b(null, flightsSplitTicketBannerCardItem.getModel().m136016i(), flightsSplitTicketBannerCardItem.getModel().m136017j(), flightsSplitTicketBannerCardItem.getModel().m136023p(), null, null, null, false, null, null, null, flightsSplitTicketBannerCardItem.getModel().m136015h(), interfaceC3048a3, 0, 0, 2033);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }, interfaceC3048a, 54), interfaceC3048a, 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
