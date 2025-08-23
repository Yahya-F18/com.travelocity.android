package com.expedia.productdetails.presentation;

import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18422e0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import sb3.AbstractC68185j;

/* compiled from: ProductDetailsScreen.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ComposableSingletons$ProductDetailsScreenKt {

    @NotNull
    public static final ComposableSingletons$ProductDetailsScreenKt INSTANCE = new ComposableSingletons$ProductDetailsScreenKt();

    /* renamed from: lambda-1, reason: not valid java name */
    @NotNull
    public static Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> f368250lambda1 = C76975c.m241306c(1527129977, false, new Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.productdetails.presentation.ComposableSingletons$ProductDetailsScreenKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC1813g, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1527129977, i14, -1, "com.expedia.productdetails.presentation.ComposableSingletons$ProductDetailsScreenKt.lambda-1.<anonymous> (ProductDetailsScreen.kt:428)");
            }
            C18422e0.m45866b(AbstractC68185j.b.f272771i, null, null, interfaceC3048a, AbstractC68185j.b.f272776n, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    });

    @NotNull
    /* renamed from: getLambda-1$product_details_release, reason: not valid java name */
    public final Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> m280038getLambda1$product_details_release() {
        return f368250lambda1;
    }
}
