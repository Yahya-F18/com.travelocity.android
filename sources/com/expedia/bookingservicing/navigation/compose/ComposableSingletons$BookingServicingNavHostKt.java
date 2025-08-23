package com.expedia.bookingservicing.navigation.compose;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import dl1.C22279j0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: BookingServicingNavHost.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ComposableSingletons$BookingServicingNavHostKt {

    @NotNull
    public static final ComposableSingletons$BookingServicingNavHostKt INSTANCE = new ComposableSingletons$BookingServicingNavHostKt();

    /* renamed from: lambda-1, reason: not valid java name */
    @NotNull
    public static Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> f368191lambda1 = C76975c.m241306c(292497530, false, new Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookingservicing.navigation.compose.ComposableSingletons$BookingServicingNavHostKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(it) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(292497530, i14, -1, "com.expedia.bookingservicing.navigation.compose.ComposableSingletons$BookingServicingNavHostKt.lambda-1.<anonymous> (BookingServicingNavHost.kt:73)");
            }
            C22279j0.m65146f(C1998d1.m7348k(C1998d1.m7347j(Modifier.INSTANCE, it), C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    });

    @NotNull
    /* renamed from: getLambda-1$BookingServicing_release, reason: not valid java name */
    public final Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> m279942getLambda1$BookingServicing_release() {
        return f368191lambda1;
    }
}
