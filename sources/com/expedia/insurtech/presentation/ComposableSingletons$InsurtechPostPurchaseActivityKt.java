package com.expedia.insurtech.presentation;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: InsurtechPostPurchaseActivity.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ComposableSingletons$InsurtechPostPurchaseActivityKt {

    @NotNull
    public static final ComposableSingletons$InsurtechPostPurchaseActivityKt INSTANCE = new ComposableSingletons$InsurtechPostPurchaseActivityKt();

    /* renamed from: lambda-1, reason: not valid java name */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f368231lambda1 = C76975c.m241306c(-2134369018, false, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.insurtech.presentation.ComposableSingletons$InsurtechPostPurchaseActivityKt$lambda-1$1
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
                C3049b.m12472S(-2134369018, i14, -1, "com.expedia.insurtech.presentation.ComposableSingletons$InsurtechPostPurchaseActivityKt.lambda-1.<anonymous> (InsurtechPostPurchaseActivity.kt:160)");
            }
            BoxKt.m7200a(Modifier.INSTANCE, interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    });

    @NotNull
    /* renamed from: getLambda-1$insurtech_release, reason: not valid java name */
    public final Function2<InterfaceC3048a, Integer, Unit> m280012getLambda1$insurtech_release() {
        return f368231lambda1;
    }
}
