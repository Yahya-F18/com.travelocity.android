package com.expedia.trips.template.block.catalog.layout;

import androidx.compose.material.C2749h3;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: TripSingleColumnLayoutBlock.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ComposableSingletons$TripSingleColumnLayoutBlockKt {

    @NotNull
    public static final ComposableSingletons$TripSingleColumnLayoutBlockKt INSTANCE = new ComposableSingletons$TripSingleColumnLayoutBlockKt();

    /* renamed from: lambda-1, reason: not valid java name */
    @NotNull
    public static Function3<C2749h3, InterfaceC3048a, Integer, Unit> f368259lambda1 = C76975c.m241306c(1014178482, false, new Function3<C2749h3, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.trips.template.block.catalog.layout.ComposableSingletons$TripSingleColumnLayoutBlockKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C2749h3 c2749h3, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(c2749h3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(C2749h3 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1014178482, i14, -1, "com.expedia.trips.template.block.catalog.layout.ComposableSingletons$TripSingleColumnLayoutBlockKt.lambda-1.<anonymous> (TripSingleColumnLayoutBlock.kt:71)");
            }
            TripSingleColumnLayoutBlock.INSTANCE.SnackbarHost(interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    });

    @NotNull
    /* renamed from: getLambda-1$trips_release, reason: not valid java name */
    public final Function3<C2749h3, InterfaceC3048a, Integer, Unit> m280073getLambda1$trips_release() {
        return f368259lambda1;
    }
}
