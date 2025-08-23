package com.expedia.flights.rateDetails.messagingcard.ckoreassurance;

import a52.C0263j;
import a52.C0270q;
import a52.FlightsBadgePlacardModel;
import a52.FlightsGraphicPlacardModel;
import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.flights.rateDetails.messagingcard.ckoreassurance.CkoReassuranceModel;
import com.expedia.flights.rateDetails.template.AbstractBlockComposer;
import com.expedia.flights.rateDetails.template.Block;
import hz2.C33416e;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: CkoReassuranceCardComposer.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004JG\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\fH\u0015¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/messagingcard/ckoreassurance/CkoReassuranceCardComposer;", "Lcom/expedia/flights/rateDetails/template/AbstractBlockComposer;", "Lcom/expedia/flights/rateDetails/messagingcard/ckoreassurance/CkoMessagingCardItem;", "<init>", "()V", "block", "Landroidx/compose/ui/Modifier;", "modifier", "", "", "", "additionalContextArgs", "Lkotlin/Function1;", "", "onAction", "Content", "(Lcom/expedia/flights/rateDetails/messagingcard/ckoreassurance/CkoMessagingCardItem;Landroidx/compose/ui/Modifier;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CkoReassuranceCardComposer extends AbstractBlockComposer<CkoMessagingCardItem> {
    public static final int $stable = 0;

    @Override // com.expedia.flights.rateDetails.template.AbstractBlockComposer
    public /* bridge */ /* synthetic */ void Content(Block block, Modifier modifier, Map map, Function1 function1, InterfaceC3048a interfaceC3048a, int i14) {
        Content((CkoMessagingCardItem) block, modifier, (Map<String, ? extends Object>) map, (Function1<Object, Unit>) function1, interfaceC3048a, i14);
    }

    public void Content(@NotNull final CkoMessagingCardItem block, @NotNull Modifier modifier, @NotNull Map<String, ? extends Object> additionalContextArgs, @NotNull Function1<Object, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(additionalContextArgs, "additionalContextArgs");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(-1521810092);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1521810092, i14, -1, "com.expedia.flights.rateDetails.messagingcard.ckoreassurance.CkoReassuranceCardComposer.Content (CkoReassuranceCardComposer.kt:18)");
        }
        AppThemeKt.AppTheme(C76975c.m241308e(98543561, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.rateDetails.messagingcard.ckoreassurance.CkoReassuranceCardComposer.Content.1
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
                    C3049b.m12472S(98543561, i15, -1, "com.expedia.flights.rateDetails.messagingcard.ckoreassurance.CkoReassuranceCardComposer.Content.<anonymous> (CkoReassuranceCardComposer.kt:20)");
                }
                C33416e c33416e = C33416e.f126056a;
                final CkoMessagingCardItem ckoMessagingCardItem = block;
                c33416e.m99020b(C76975c.m241308e(146276129, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.rateDetails.messagingcard.ckoreassurance.CkoReassuranceCardComposer.Content.1.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) throws Resources.NotFoundException {
                        invoke(interfaceC3048a3, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a3, int i16) throws Resources.NotFoundException {
                        if ((i16 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                            interfaceC3048a3.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(146276129, i16, -1, "com.expedia.flights.rateDetails.messagingcard.ckoreassurance.CkoReassuranceCardComposer.Content.<anonymous>.<anonymous> (CkoReassuranceCardComposer.kt:21)");
                        }
                        CkoReassuranceModel model = ckoMessagingCardItem.getModel();
                        if (model instanceof CkoReassuranceModel.Badge) {
                            interfaceC3048a3.mo12271u(-1543475926);
                            C0263j.m740m(((CkoReassuranceModel.Badge) ckoMessagingCardItem.getModel()).getData(), null, null, interfaceC3048a3, FlightsBadgePlacardModel.f1240c, 6);
                            interfaceC3048a3.mo12262r();
                        } else {
                            if (!(model instanceof CkoReassuranceModel.Graphic)) {
                                interfaceC3048a3.mo12271u(-1543478022);
                                interfaceC3048a3.mo12262r();
                                throw new NoWhenBranchMatchedException();
                            }
                            interfaceC3048a3.mo12271u(-1543471220);
                            C0270q.m760d(((CkoReassuranceModel.Graphic) ckoMessagingCardItem.getModel()).getData(), null, null, interfaceC3048a3, FlightsGraphicPlacardModel.f1243c, 6);
                            interfaceC3048a3.mo12262r();
                        }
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
