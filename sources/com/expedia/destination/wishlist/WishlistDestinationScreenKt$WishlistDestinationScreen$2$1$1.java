package com.expedia.destination.wishlist;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.C90466x;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WishlistDestinationScreen.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class WishlistDestinationScreenKt$WishlistDestinationScreen$2$1$1 implements Function2<InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ Function0<Unit> $callbackBackButton;

    public WishlistDestinationScreenKt$WishlistDestinationScreen$2$1$1(Function0<Unit> function0) {
        this.$callbackBackButton = function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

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
            C3049b.m12472S(-833199435, i14, -1, "com.expedia.destination.wishlist.WishlistDestinationScreen.<anonymous>.<anonymous>.<anonymous> (WishlistDestinationScreen.kt:94)");
        }
        interfaceC3048a.mo12271u(-1110647941);
        boolean zMo12268t = interfaceC3048a.mo12268t(this.$callbackBackButton);
        final Function0<Unit> function0 = this.$callbackBackButton;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: com.expedia.destination.wishlist.g
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return WishlistDestinationScreenKt$WishlistDestinationScreen$2$1$1.invoke$lambda$1$lambda$0(function0);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C90466x.m279467c((Function0) objMo12199O, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
