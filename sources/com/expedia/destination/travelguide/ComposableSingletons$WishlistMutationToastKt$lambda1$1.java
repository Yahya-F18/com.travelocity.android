package com.expedia.destination.travelguide;

import androidx.compose.material.InterfaceC2728d3;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18467w0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p396l2.C42759h;
import sb3.EnumC68193r;

/* compiled from: WishlistMutationToast.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expedia.destination.travelguide.ComposableSingletons$WishlistMutationToastKt$lambda-1$1, reason: invalid class name */
/* loaded from: classes5.dex */
public final class ComposableSingletons$WishlistMutationToastKt$lambda1$1 implements Function3<InterfaceC2728d3, InterfaceC3048a, Integer, Unit> {
    public static final ComposableSingletons$WishlistMutationToastKt$lambda1$1 INSTANCE = new ComposableSingletons$WishlistMutationToastKt$lambda1$1();

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(InterfaceC2728d3 interfaceC2728d3) {
        interfaceC2728d3.performAction();
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2728d3 interfaceC2728d3, InterfaceC3048a interfaceC3048a, Integer num) {
        invoke(interfaceC2728d3, interfaceC3048a, num.intValue());
        return Unit.f159932a;
    }

    public final void invoke(final InterfaceC2728d3 it, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (C3049b.m12463J()) {
            C3049b.m12472S(-532337153, i14, -1, "com.expedia.destination.travelguide.ComposableSingletons$WishlistMutationToastKt.lambda-1.<anonymous> (WishlistMutationToast.kt:95)");
        }
        EnumC68193r enumC68193r = EnumC68193r.f272843e;
        float fM134762p = C42759h.m134762p(0);
        interfaceC3048a.mo12271u(-2074984068);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(it);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: com.expedia.destination.travelguide.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ComposableSingletons$WishlistMutationToastKt$lambda1$1.invoke$lambda$1$lambda$0(it);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C18467w0.m46479a(it, enumC68193r, fM134762p, (Function0) objMo12199O, interfaceC3048a, (i14 & 14) | 432);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
