package com.expedia.packages.cars.results.view;

import androidx.compose.material.C2749h3;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18467w0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import sb3.EnumC68193r;

/* compiled from: PackagesCarResultsScreen.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ComposableSingletons$PackagesCarResultsScreenKt {

    @NotNull
    public static final ComposableSingletons$PackagesCarResultsScreenKt INSTANCE = new ComposableSingletons$PackagesCarResultsScreenKt();

    /* renamed from: lambda-1, reason: not valid java name */
    @NotNull
    public static Function3<C2749h3, InterfaceC3048a, Integer, Unit> f368234lambda1 = C76975c.m241306c(559154246, false, new Function3<C2749h3, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.cars.results.view.ComposableSingletons$PackagesCarResultsScreenKt$lambda-1$1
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
                C3049b.m12472S(559154246, i14, -1, "com.expedia.packages.cars.results.view.ComposableSingletons$PackagesCarResultsScreenKt.lambda-1.<anonymous> (PackagesCarResultsScreen.kt:108)");
            }
            C18467w0.m46480b(null, it, EnumC68193r.f272842d, interfaceC3048a, ((i14 << 3) & 112) | 384, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    });

    /* renamed from: lambda-2, reason: not valid java name */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f368235lambda2 = C76975c.m241306c(2134360433, false, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.cars.results.view.ComposableSingletons$PackagesCarResultsScreenKt$lambda-2$1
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
                C3049b.m12472S(2134360433, i14, -1, "com.expedia.packages.cars.results.view.ComposableSingletons$PackagesCarResultsScreenKt.lambda-2.<anonymous> (PackagesCarResultsScreen.kt:308)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    });

    @NotNull
    /* renamed from: getLambda-1$packages_release, reason: not valid java name */
    public final Function3<C2749h3, InterfaceC3048a, Integer, Unit> m280021getLambda1$packages_release() {
        return f368234lambda1;
    }

    @NotNull
    /* renamed from: getLambda-2$packages_release, reason: not valid java name */
    public final Function2<InterfaceC3048a, Integer, Unit> m280022getLambda2$packages_release() {
        return f368235lambda2;
    }
}
