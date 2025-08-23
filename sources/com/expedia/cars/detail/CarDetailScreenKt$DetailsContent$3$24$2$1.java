package com.expedia.cars.detail;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.data.details.Action;
import com.expedia.cars.detail.CarDetailEvents;
import com.expedia.cars.utils.CarUtilsKt;
import jz1.C38502x;
import ke.HttpURI;
import ke.UiLinkAction;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p579rl.CarDetailQuery;
import p813zj.DirectFeedbackCallToAction;

/* compiled from: CarDetailScreen.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CarDetailScreenKt$DetailsContent$3$24$2$1 implements Function2<InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ Function1<CarDetailEvents, Unit> $action;
    final /* synthetic */ CarDetailQuery.DirectFeedbackListing $directFeedback;

    /* JADX WARN: Multi-variable type inference failed */
    public CarDetailScreenKt$DetailsContent$3$24$2$1(CarDetailQuery.DirectFeedbackListing directFeedbackListing, Function1<? super CarDetailEvents, Unit> function1) {
        this.$directFeedback = directFeedbackListing;
        this.$action = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Function1 function1, UiLinkAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Action action = CarUtilsKt.toAction(it);
        HttpURI httpURI = it.getResource().getUri().getHttpURI();
        String relativePath = httpURI != null ? httpURI.getRelativePath() : null;
        if (relativePath == null) {
            relativePath = "";
        }
        function1.invoke(new CarDetailEvents.HandleAction(action, relativePath));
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
            C3049b.m12472S(1544370084, i14, -1, "com.expedia.cars.detail.DetailsContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CarDetailScreen.kt:623)");
        }
        DirectFeedbackCallToAction directFeedbackCallToAction = this.$directFeedback.getCallToAction().getDirectFeedbackCallToAction();
        Modifier.Companion companion = Modifier.INSTANCE;
        interfaceC3048a.mo12271u(-1704195413);
        boolean zMo12268t = interfaceC3048a.mo12268t(this.$action);
        final Function1<CarDetailEvents, Unit> function1 = this.$action;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: com.expedia.cars.detail.g0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CarDetailScreenKt$DetailsContent$3$24$2$1.invoke$lambda$1$lambda$0(function1, (UiLinkAction) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C38502x.m115123G(directFeedbackCallToAction, companion, null, (Function1) objMo12199O, true, interfaceC3048a, 24624, 4);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
