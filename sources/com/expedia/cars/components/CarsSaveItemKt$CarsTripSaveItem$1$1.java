package com.expedia.cars.components;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.common.CarsInteraction;
import com.expedia.cars.utils.CarsTripSaveItemTestingTags;
import hb2.C31739k2;
import kb2.TripsSaveItemVM;
import kb2.TripsViewData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CarsSaveItem.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CarsSaveItemKt$CarsTripSaveItem$1$1 implements Function2<InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ Function1<CarsInteraction, Unit> $interaction;
    final /* synthetic */ Modifier $modifier;
    final /* synthetic */ TripsSaveItemVM $tripsSaveItem;

    /* JADX WARN: Multi-variable type inference failed */
    public CarsSaveItemKt$CarsTripSaveItem$1$1(Modifier modifier, TripsSaveItemVM tripsSaveItemVM, Function1<? super CarsInteraction, Unit> function1) {
        this.$modifier = modifier;
        this.$tripsSaveItem = tripsSaveItemVM;
        this.$interaction = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Function1 function1, TripsViewData tripsViewData) {
        Intrinsics.checkNotNullParameter(tripsViewData, "tripsViewData");
        function1.invoke(new CarsInteraction.SaveTripItemLoadingState(false));
        function1.invoke(new CarsInteraction.SaveTripItemResponse(tripsViewData));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(Function1 function1) {
        function1.invoke(new CarsInteraction.SaveTripItemLoadingState(true));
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
            C3049b.m12472S(-1930639158, i14, -1, "com.expedia.cars.components.CarsTripSaveItem.<anonymous>.<anonymous> (CarsSaveItem.kt:22)");
        }
        Modifier modifierM15206a = C3519q2.m15206a(this.$modifier, CarsTripSaveItemTestingTags.CARS_FAVOURITE_TAG);
        TripsSaveItemVM tripsSaveItemVM = this.$tripsSaveItem;
        interfaceC3048a.mo12271u(-1282130120);
        boolean zMo12268t = interfaceC3048a.mo12268t(this.$interaction);
        final Function1<CarsInteraction, Unit> function1 = this.$interaction;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: com.expedia.cars.components.a5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CarsSaveItemKt$CarsTripSaveItem$1$1.invoke$lambda$1$lambda$0(function1, (TripsViewData) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        Function1 function12 = (Function1) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-1282134175);
        boolean zMo12268t2 = interfaceC3048a.mo12268t(this.$interaction);
        final Function1<CarsInteraction, Unit> function13 = this.$interaction;
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new Function0() { // from class: com.expedia.cars.components.b5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CarsSaveItemKt$CarsTripSaveItem$1$1.invoke$lambda$3$lambda$2(function13);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C31739k2.m94229R(modifierM15206a, tripsSaveItemVM, false, function12, null, null, (Function0) objMo12199O2, null, interfaceC3048a, TripsSaveItemVM.f151658p << 3, 180);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
