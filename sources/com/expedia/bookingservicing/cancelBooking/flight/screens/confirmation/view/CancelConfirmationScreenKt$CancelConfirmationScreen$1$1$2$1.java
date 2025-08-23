package com.expedia.bookingservicing.cancelBooking.flight.screens.confirmation.view;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookingservicing.common.action.BookingServicingAction;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import re.BookingServicingToolbarFragment;
import sl1.C69219w;

/* compiled from: CancelConfirmationScreen.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CancelConfirmationScreenKt$CancelConfirmationScreen$1$1$2$1 implements Function2<InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ BookingServicingToolbarFragment $it;
    final /* synthetic */ Function1<BookingServicingAction, Unit> $onAction;

    /* JADX WARN: Multi-variable type inference failed */
    public CancelConfirmationScreenKt$CancelConfirmationScreen$1$1$2$1(BookingServicingToolbarFragment bookingServicingToolbarFragment, Function1<? super BookingServicingAction, Unit> function1) {
        this.$it = bookingServicingToolbarFragment;
        this.$onAction = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Function1 function1) {
        function1.invoke(new BookingServicingAction.NavBackAction(null));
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
            C3049b.m12472S(-1291633117, i14, -1, "com.expedia.bookingservicing.cancelBooking.flight.screens.confirmation.view.CancelConfirmationScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CancelConfirmationScreen.kt:45)");
        }
        BookingServicingToolbarFragment bookingServicingToolbarFragment = this.$it;
        interfaceC3048a.mo12271u(39002211);
        boolean zMo12268t = interfaceC3048a.mo12268t(this.$onAction);
        final Function1<BookingServicingAction, Unit> function1 = this.$onAction;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: com.expedia.bookingservicing.cancelBooking.flight.screens.confirmation.view.c
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CancelConfirmationScreenKt$CancelConfirmationScreen$1$1$2$1.invoke$lambda$1$lambda$0(function1);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C69219w.m216314i(bookingServicingToolbarFragment, null, null, (Function0) objMo12199O, false, interfaceC3048a, BookingServicingToolbarFragment.f259198i, 22);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
