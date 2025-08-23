package com.expedia.cars.dropoff;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.components.CISShareFeedBackComponentKt;
import com.expedia.cars.data.details.Action;
import com.expedia.cars.data.details.ShareFeedbackAction;
import com.expedia.cars.data.details.Url;
import com.expedia.cars.data.dropoff.DropOffSelection;
import com.expedia.cars.dropoff.DropOffSelectionViewEvents;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DropOffSelectionScreen.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class DropOffSelectionScreenKt$LazyColumnContent$1$1$3 implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ Function1<DropOffSelectionViewEvents, Unit> $action;
    final /* synthetic */ DropOffSelection $dropOffSelection;

    /* JADX WARN: Multi-variable type inference failed */
    public DropOffSelectionScreenKt$LazyColumnContent$1$1$3(DropOffSelection dropOffSelection, Function1<? super DropOffSelectionViewEvents, Unit> function1) {
        this.$dropOffSelection = dropOffSelection;
        this.$action = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, ShareFeedbackAction shareFeedbackAction) {
        Intrinsics.checkNotNullParameter(shareFeedbackAction, "shareFeedbackAction");
        Action action = shareFeedbackAction.getButton().getAction();
        Url url = shareFeedbackAction.getButton().getUrl();
        function1.invoke(new DropOffSelectionViewEvents.HandleAction(action, url != null ? url.getValue() : null));
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
        invoke(interfaceC2082c, interfaceC3048a, num.intValue());
        return Unit.f159932a;
    }

    public final void invoke(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
            interfaceC3048a.mo12256p();
            return;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-590283955, i14, -1, "com.expedia.cars.dropoff.LazyColumnContent.<anonymous>.<anonymous>.<anonymous> (DropOffSelectionScreen.kt:178)");
        }
        ShareFeedbackAction shareFeedbackAction = this.$dropOffSelection.getShareFeedbackAction();
        if (shareFeedbackAction != null) {
            final Function1<DropOffSelectionViewEvents, Unit> function1 = this.$action;
            Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48501x5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null);
            interfaceC3048a.mo12271u(-934057979);
            boolean zMo12268t = interfaceC3048a.mo12268t(function1);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.dropoff.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DropOffSelectionScreenKt$LazyColumnContent$1$1$3.invoke$lambda$2$lambda$1$lambda$0(function1, (ShareFeedbackAction) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            CISShareFeedBackComponentKt.CISShareFeedbackComponent(modifierM7352o, shareFeedbackAction, (Function1) objMo12199O, interfaceC3048a, 0, 0);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
