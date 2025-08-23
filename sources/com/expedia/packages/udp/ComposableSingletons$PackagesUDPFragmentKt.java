package com.expedia.packages.udp;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Function0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: PackagesUDPFragment.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ComposableSingletons$PackagesUDPFragmentKt {

    @NotNull
    public static final ComposableSingletons$PackagesUDPFragmentKt INSTANCE = new ComposableSingletons$PackagesUDPFragmentKt();

    /* renamed from: lambda-1, reason: not valid java name */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f368245lambda1 = C76975c.m241306c(-1806546764, false, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.ComposableSingletons$PackagesUDPFragmentKt$lambda-1$1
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
                C3049b.m12472S(-1806546764, i14, -1, "com.expedia.packages.udp.ComposableSingletons$PackagesUDPFragmentKt.lambda-1.<anonymous> (PackagesUDPFragment.kt:680)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    });

    /* renamed from: lambda-2, reason: not valid java name */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f368246lambda2 = C76975c.m241306c(-891375263, false, ComposableSingletons$PackagesUDPFragmentKt$lambda2$1.INSTANCE);

    /* renamed from: lambda-3, reason: not valid java name */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f368247lambda3 = C76975c.m241306c(439891899, false, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.ComposableSingletons$PackagesUDPFragmentKt$lambda-3$1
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
                C3049b.m12472S(439891899, i14, -1, "com.expedia.packages.udp.ComposableSingletons$PackagesUDPFragmentKt.lambda-3.<anonymous> (PackagesUDPFragment.kt:958)");
            }
            Function0.m31516e(ComposableSingletons$PackagesUDPFragmentKt.INSTANCE.m280034getLambda2$packages_release(), interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    });

    @NotNull
    /* renamed from: getLambda-1$packages_release, reason: not valid java name */
    public final Function2<InterfaceC3048a, Integer, Unit> m280033getLambda1$packages_release() {
        return f368245lambda1;
    }

    @NotNull
    /* renamed from: getLambda-2$packages_release, reason: not valid java name */
    public final Function2<InterfaceC3048a, Integer, Unit> m280034getLambda2$packages_release() {
        return f368246lambda2;
    }

    @NotNull
    /* renamed from: getLambda-3$packages_release, reason: not valid java name */
    public final Function2<InterfaceC3048a, Integer, Unit> m280035getLambda3$packages_release() {
        return f368247lambda3;
    }
}
