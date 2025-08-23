package com.expedia.destination.travelguide;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import az1.C5749e0;
import bz1.TCEInputEstimatePayload;
import com.expedia.destination.viewmodel.DestinationViewModel;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p709wm.DestinationTripCostEstimatorQuery;
import uz2.AbstractC76863d;

/* compiled from: TravelGuideScreen.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class TravelGuideScreenKt$TravelGuideScreen$2$2$5 implements Function2<InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ float $baseSpaceBetweenComponents;
    final /* synthetic */ DestinationViewModel $viewModel;

    public TravelGuideScreenKt$TravelGuideScreen$2$2$5(DestinationViewModel destinationViewModel, float f14) {
        this.$viewModel = destinationViewModel;
        this.$baseSpaceBetweenComponents = f14;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(DestinationViewModel destinationViewModel, TCEInputEstimatePayload payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        destinationViewModel.refreshTripCostEstimator(payload);
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
        invoke(interfaceC3048a, num.intValue());
        return Unit.f159932a;
    }

    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
            interfaceC3048a.mo12256p();
            return;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(963123806, i14, -1, "com.expedia.destination.travelguide.TravelGuideScreen.<anonymous>.<anonymous>.<anonymous> (TravelGuideScreen.kt:284)");
        }
        Modifier.Companion companion = Modifier.INSTANCE;
        Modifier modifierM7350m = C1998d1.m7350m(companion, C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b), 0.0f, 2, null);
        InterfaceC53426d3<AbstractC76863d<DestinationTripCostEstimatorQuery.Data>> tceState = this.$viewModel.getTceState();
        interfaceC3048a.mo12271u(688694390);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$viewModel);
        final DestinationViewModel destinationViewModel = this.$viewModel;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: com.expedia.destination.travelguide.d0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TravelGuideScreenKt$TravelGuideScreen$2$2$5.invoke$lambda$1$lambda$0(destinationViewModel, (TCEInputEstimatePayload) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C5749e0.m26123c(modifierM7350m, tceState, (Function1) objMo12199O, interfaceC3048a, 0, 0);
        C2049t1.m7612a(C2043r1.m7574i(companion, this.$baseSpaceBetweenComponents), interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
