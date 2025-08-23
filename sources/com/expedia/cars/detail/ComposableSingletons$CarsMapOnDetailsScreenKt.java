package com.expedia.cars.detail;

import androidx.compose.material.C2749h3;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18467w0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import sb3.EnumC68193r;

/* compiled from: CarsMapOnDetailsScreen.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ComposableSingletons$CarsMapOnDetailsScreenKt {

    @NotNull
    public static final ComposableSingletons$CarsMapOnDetailsScreenKt INSTANCE = new ComposableSingletons$CarsMapOnDetailsScreenKt();

    /* renamed from: lambda-1, reason: not valid java name */
    @NotNull
    public static Function3<C2749h3, InterfaceC3048a, Integer, Unit> f368197lambda1 = C76975c.m241306c(-2009627244, false, new Function3<C2749h3, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.detail.ComposableSingletons$CarsMapOnDetailsScreenKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C2749h3 c2749h3, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(c2749h3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(C2749h3 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(it) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2009627244, i14, -1, "com.expedia.cars.detail.ComposableSingletons$CarsMapOnDetailsScreenKt.lambda-1.<anonymous> (CarsMapOnDetailsScreen.kt:50)");
            }
            C18467w0.m46480b(null, it, EnumC68193r.f272842d, interfaceC3048a, ((i14 << 3) & 112) | 384, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    });

    @NotNull
    /* renamed from: getLambda-1$cars_release, reason: not valid java name */
    public final Function3<C2749h3, InterfaceC3048a, Integer, Unit> m279961getLambda1$cars_release() {
        return f368197lambda1;
    }
}
