package com.expedia.packages.psr.detailsPage.compose.priceSummary;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: PriceSummaryComponent.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ComposableSingletons$PriceSummaryComponentKt {

    @NotNull
    public static final ComposableSingletons$PriceSummaryComponentKt INSTANCE = new ComposableSingletons$PriceSummaryComponentKt();

    /* renamed from: lambda-1, reason: not valid java name */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f368243lambda1 = C76975c.m241306c(-339829310, false, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.psr.detailsPage.compose.priceSummary.ComposableSingletons$PriceSummaryComponentKt$lambda-1$1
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
                C3049b.m12472S(-339829310, i14, -1, "com.expedia.packages.psr.detailsPage.compose.priceSummary.ComposableSingletons$PriceSummaryComponentKt.lambda-1.<anonymous> (PriceSummaryComponent.kt:87)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    });

    @NotNull
    /* renamed from: getLambda-1$packages_release, reason: not valid java name */
    public final Function2<InterfaceC3048a, Integer, Unit> m280031getLambda1$packages_release() {
        return f368243lambda1;
    }
}
