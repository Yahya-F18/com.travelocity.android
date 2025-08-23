package com.expedia.flights.searchresults.presentation.items.samples;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18465v0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: FlexGridViewFactory.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ComposableSingletons$FlexGridViewFactoryKt {

    @NotNull
    public static final ComposableSingletons$FlexGridViewFactoryKt INSTANCE = new ComposableSingletons$FlexGridViewFactoryKt();

    /* renamed from: lambda-1, reason: not valid java name */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f368221lambda1 = C76975c.m241306c(-1726292569, false, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.searchresults.presentation.items.samples.ComposableSingletons$FlexGridViewFactoryKt$lambda-1$1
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
                C3049b.m12472S(-1726292569, i14, -1, "com.expedia.flights.searchresults.presentation.items.samples.ComposableSingletons$FlexGridViewFactoryKt.lambda-1.<anonymous> (FlexGridViewFactory.kt:40)");
            }
            C18465v0.m46468a("Flex Grid View Item", new AbstractC52073a.d(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048a, (AbstractC52073a.d.f208128f << 3) | 6, 60);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    });

    @NotNull
    /* renamed from: getLambda-1$search_results_release, reason: not valid java name */
    public final Function2<InterfaceC3048a, Integer, Unit> m279985getLambda1$search_results_release() {
        return f368221lambda1;
    }
}
