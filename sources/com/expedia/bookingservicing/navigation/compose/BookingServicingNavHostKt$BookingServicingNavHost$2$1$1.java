package com.expedia.bookingservicing.navigation.compose;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookingservicing.common.action.BookingServicingAction;
import com.expedia.bookingservicing.common.views.BaseScreenKt;
import kotlin.C33744n;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BookingServicingNavHost.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class BookingServicingNavHostKt$BookingServicingNavHost$2$1$1 implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ Function1<BookingServicingAction, Unit> $onAction;

    /* JADX WARN: Multi-variable type inference failed */
    public BookingServicingNavHostKt$BookingServicingNavHost$2$1$1(Function1<? super BookingServicingAction, Unit> function1) {
        this.$onAction = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Function1 function1) {
        function1.invoke(new BookingServicingAction.NavBackAction(null));
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
        invoke(c33744n, interfaceC3048a, num.intValue());
        return Unit.f159932a;
    }

    public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (C3049b.m12463J()) {
            C3049b.m12472S(-868531062, i14, -1, "com.expedia.bookingservicing.navigation.compose.BookingServicingNavHost.<anonymous>.<anonymous>.<anonymous> (BookingServicingNavHost.kt:70)");
        }
        interfaceC3048a.mo12271u(252511999);
        boolean zMo12268t = interfaceC3048a.mo12268t(this.$onAction);
        final Function1<BookingServicingAction, Unit> function1 = this.$onAction;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: com.expedia.bookingservicing.navigation.compose.a0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BookingServicingNavHostKt$BookingServicingNavHost$2$1$1.invoke$lambda$1$lambda$0(function1);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        BaseScreenKt.BaseScreen(null, (Function0) objMo12199O, null, ComposableSingletons$BookingServicingNavHostKt.INSTANCE.m279942getLambda1$BookingServicing_release(), interfaceC3048a, 3072, 5);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
