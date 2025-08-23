package com.expedia.cars.components;

import android.content.res.Resources;
import androidx.compose.foundation.C2258n;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18400a1;
import kb3.EnumC39133a;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52077e;

/* compiled from: DetailRentalLocationCard.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class DetailRentalLocationCardKt$ShowPickUpLocationInstructions$2$2 implements Function2<InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ String $description;
    final /* synthetic */ InterfaceC53449i1<Boolean> $expanded$delegate;

    public DetailRentalLocationCardKt$ShowPickUpLocationInstructions$2$2(String str, InterfaceC53449i1<Boolean> interfaceC53449i1) {
        this.$description = str;
        this.$expanded$delegate = interfaceC53449i1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(InterfaceC53449i1 interfaceC53449i1) {
        DetailRentalLocationCardKt.ShowPickUpLocationInstructions$lambda$22$lambda$19(interfaceC53449i1, !DetailRentalLocationCardKt.ShowPickUpLocationInstructions$lambda$22$lambda$18(interfaceC53449i1));
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
        invoke(interfaceC3048a, num.intValue());
        return Unit.f159932a;
    }

    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
            interfaceC3048a.mo12256p();
            return;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1996935535, i14, -1, "com.expedia.cars.components.ShowPickUpLocationInstructions.<anonymous>.<anonymous> (DetailRentalLocationCard.kt:239)");
        }
        AbstractC52077e.s sVar = AbstractC52077e.s.f208330b;
        EnumC39133a enumC39133a = EnumC39133a.f151751i;
        Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "collapsedContent");
        interfaceC3048a.mo12271u(1671290573);
        final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.$expanded$delegate;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: com.expedia.cars.components.q6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return DetailRentalLocationCardKt$ShowPickUpLocationInstructions$2$2.invoke$lambda$1$lambda$0(interfaceC53449i1);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C18400a1.m45686b(this.$description, sVar, C2258n.m8471d(modifierM15206a, false, null, null, (Function0) objMo12199O, 7, null), null, false, enumC39133a, null, 0, interfaceC3048a, (AbstractC52077e.s.f208339k << 3) | 196608, 216);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
