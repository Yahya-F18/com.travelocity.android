package com.expedia.cars.detail;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import iz2.InterfaceC35840b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.CustomerNotificationOptionalContextInput;
import md0.mt0;
import md0.pe1;
import md0.ze2;
import uv1.C76619x0;
import uz2.EnumC76865f;
import wz2.EnumC81214a;

/* compiled from: CarDetailScreen.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CarDetailScreenKt$DetailsContent$3$1 implements Function2<InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ DetailViewState $state;

    public CarDetailScreenKt$DetailsContent$3$1(DetailViewState detailViewState) {
        this.$state = detailViewState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(InterfaceC35840b it) {
        Intrinsics.checkNotNullParameter(it, "it");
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
            C3049b.m12472S(1912846471, i14, -1, "com.expedia.cars.detail.DetailsContent.<anonymous>.<anonymous> (CarDetailScreen.kt:393)");
        }
        pe1 pe1Var = pe1.f197705j;
        mt0 mt0Var = mt0.f195966h;
        ze2 ze2Var = ze2.f207567g;
        AbstractC46506w0<CustomerNotificationOptionalContextInput> customerNotificationOptionalContextInput = this.$state.getCustomerNotificationOptionalContextInput();
        EnumC81214a enumC81214a = EnumC81214a.f335355e;
        EnumC76865f enumC76865f = EnumC76865f.f311914f;
        interfaceC3048a.mo12271u(-1708137716);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: com.expedia.cars.detail.e0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CarDetailScreenKt$DetailsContent$3$1.invoke$lambda$1$lambda$0((InterfaceC35840b) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C76619x0.m240019b(null, pe1Var, mt0Var, ze2Var, customerNotificationOptionalContextInput, enumC81214a, enumC76865f, null, false, null, null, null, (Function1) objMo12199O, interfaceC3048a, 1772976, 384, 3969);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
