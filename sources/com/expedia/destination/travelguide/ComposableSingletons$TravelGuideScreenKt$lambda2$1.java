package com.expedia.destination.travelguide;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import hy2.C33366t1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TravelGuideScreen.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expedia.destination.travelguide.ComposableSingletons$TravelGuideScreenKt$lambda-2$1, reason: invalid class name */
/* loaded from: classes5.dex */
public final class ComposableSingletons$TravelGuideScreenKt$lambda2$1 implements Function2<InterfaceC3048a, Integer, Unit> {
    public static final ComposableSingletons$TravelGuideScreenKt$lambda2$1 INSTANCE = new ComposableSingletons$TravelGuideScreenKt$lambda2$1();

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
            C3049b.m12472S(2147481008, i14, -1, "com.expedia.destination.travelguide.ComposableSingletons$TravelGuideScreenKt.lambda-2.<anonymous> (TravelGuideScreen.kt:385)");
        }
        interfaceC3048a.mo12271u(-1251553856);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: com.expedia.destination.travelguide.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.f159932a;
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C33366t1.m98816y("romie_chat_dismissed", (Function0) objMo12199O, interfaceC3048a, 54);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
