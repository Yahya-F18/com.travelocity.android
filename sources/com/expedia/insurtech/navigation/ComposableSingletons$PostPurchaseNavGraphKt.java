package com.expedia.insurtech.navigation;

import android.os.Bundle;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.insurtech.presentation.composables.InsurtechConfirmationPageKt;
import kotlin.C33744n;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: PostPurchaseNavGraph.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ComposableSingletons$PostPurchaseNavGraphKt {

    @NotNull
    public static final ComposableSingletons$PostPurchaseNavGraphKt INSTANCE = new ComposableSingletons$PostPurchaseNavGraphKt();

    /* renamed from: lambda-1, reason: not valid java name */
    @NotNull
    public static Function3<C33744n, InterfaceC3048a, Integer, Unit> f368230lambda1 = C76975c.m241306c(2032036132, false, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.insurtech.navigation.ComposableSingletons$PostPurchaseNavGraphKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(c33744n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
            String string;
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(2032036132, i14, -1, "com.expedia.insurtech.navigation.ComposableSingletons$PostPurchaseNavGraphKt.lambda-1.<anonymous> (PostPurchaseNavGraph.kt:89)");
            }
            Bundle arguments = it.getArguments();
            Unit unit = null;
            String string2 = arguments != null ? arguments.getString("tripId") : null;
            Bundle arguments2 = it.getArguments();
            if (arguments2 == null || (string = arguments2.getString("lob")) == null) {
                string = "";
            }
            String str = string;
            if (string2 != null) {
                InsurtechConfirmationPageKt.InsurtechConfirmationPage(string2, str, null, interfaceC3048a, 0, 4);
                unit = Unit.f159932a;
            }
            if (unit == null) {
                throw new IllegalStateException();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    });

    @NotNull
    /* renamed from: getLambda-1$insurtech_release, reason: not valid java name */
    public final Function3<C33744n, InterfaceC3048a, Integer, Unit> m280011getLambda1$insurtech_release() {
        return f368230lambda1;
    }
}
