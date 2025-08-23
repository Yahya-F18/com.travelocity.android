package com.expedia.trips.template;

import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: LegacyTripsListLoadingSkeleton.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ComposableSingletons$LegacyTripsListLoadingSkeletonKt {

    @NotNull
    public static final ComposableSingletons$LegacyTripsListLoadingSkeletonKt INSTANCE = new ComposableSingletons$LegacyTripsListLoadingSkeletonKt();

    /* renamed from: lambda-1, reason: not valid java name */
    @NotNull
    public static Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> f368257lambda1 = C76975c.m241306c(1341351562, false, new Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.trips.template.ComposableSingletons$LegacyTripsListLoadingSkeletonKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC2021k, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC2021k EGDSSkeleton, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(EGDSSkeleton, "$this$EGDSSkeleton");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1341351562, i14, -1, "com.expedia.trips.template.ComposableSingletons$LegacyTripsListLoadingSkeletonKt.lambda-1.<anonymous> (LegacyTripsListLoadingSkeleton.kt:61)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    });

    @NotNull
    /* renamed from: getLambda-1$trips_release, reason: not valid java name */
    public final Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> m280071getLambda1$trips_release() {
        return f368257lambda1;
    }
}
