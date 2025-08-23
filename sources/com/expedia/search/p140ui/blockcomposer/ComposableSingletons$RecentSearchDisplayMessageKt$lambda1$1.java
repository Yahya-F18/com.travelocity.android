package com.expedia.search.p140ui.blockcomposer;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RecentSearchDisplayMessage.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expedia.search.ui.blockcomposer.ComposableSingletons$RecentSearchDisplayMessageKt$lambda-1$1, reason: invalid class name */
/* loaded from: classes6.dex */
public final class ComposableSingletons$RecentSearchDisplayMessageKt$lambda1$1 implements Function2<InterfaceC3048a, Integer, Unit> {
    public static final ComposableSingletons$RecentSearchDisplayMessageKt$lambda1$1 INSTANCE = new ComposableSingletons$RecentSearchDisplayMessageKt$lambda1$1();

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
            C3049b.m12472S(-684294615, i14, -1, "com.expedia.search.ui.blockcomposer.ComposableSingletons$RecentSearchDisplayMessageKt.lambda-1.<anonymous> (RecentSearchDisplayMessage.kt:66)");
        }
        interfaceC3048a.mo12271u(812338134);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: com.expedia.search.ui.blockcomposer.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.f159932a;
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        RecentSearchDisplayMessageKt.RecentSearchDisplayMessage("Where are you going next?", "To start building your trip, select an item above.", null, 0, "Try again", (Function0) objMo12199O, interfaceC3048a, 221238, 12);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
