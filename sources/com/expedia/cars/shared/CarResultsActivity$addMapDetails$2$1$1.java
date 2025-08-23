package com.expedia.cars.shared;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.data.details.CarDetailsMap;
import com.expedia.cars.detail.CarsMapOnDetailsScreenKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import tl.CarAnalytics;

/* compiled from: CarResultsActivity.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CarResultsActivity$addMapDetails$2$1$1 implements Function2<InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ CarDetailsMap $locationDetails;
    final /* synthetic */ CarResultsActivity this$0;

    public CarResultsActivity$addMapDetails$2$1$1(CarDetailsMap carDetailsMap, CarResultsActivity carResultsActivity) {
        this.$locationDetails = carDetailsMap;
        this.this$0 = carResultsActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(CarResultsActivity carResultsActivity) {
        carResultsActivity.getOnBackPressedDispatcher().m4808l();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$4$lambda$3(CarResultsActivity carResultsActivity, CarAnalytics carAnalytics) {
        if (carAnalytics != null) {
            carResultsActivity.sendAnalytics(carAnalytics);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$6$lambda$5(CarResultsActivity carResultsActivity, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        carResultsActivity.getMapRouter().get().navigateToGoogleMap(carResultsActivity, url);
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
            C3049b.m12472S(1959889544, i14, -1, "com.expedia.cars.shared.CarResultsActivity.addMapDetails.<anonymous>.<anonymous>.<anonymous> (CarResultsActivity.kt:485)");
        }
        CarDetailsMap carDetailsMap = this.$locationDetails;
        interfaceC3048a.mo12271u(-1998396857);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
        final CarResultsActivity carResultsActivity = this.this$0;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: com.expedia.cars.shared.v
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CarResultsActivity$addMapDetails$2$1$1.invoke$lambda$1$lambda$0(carResultsActivity);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        Function0 function0 = (Function0) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-1998392399);
        boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.this$0);
        final CarResultsActivity carResultsActivity2 = this.this$0;
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new Function1() { // from class: com.expedia.cars.shared.w
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CarResultsActivity$addMapDetails$2$1$1.invoke$lambda$4$lambda$3(carResultsActivity2, (CarAnalytics) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        Function1 function1 = (Function1) objMo12199O2;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-1998387512);
        boolean zMo12203Q3 = interfaceC3048a.mo12203Q(this.this$0);
        final CarResultsActivity carResultsActivity3 = this.this$0;
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O3 = new Function1() { // from class: com.expedia.cars.shared.x
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CarResultsActivity$addMapDetails$2$1$1.invoke$lambda$6$lambda$5(carResultsActivity3, (String) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        interfaceC3048a.mo12262r();
        CarsMapOnDetailsScreenKt.CarsMapOnDetailsScreen(carDetailsMap, function0, function1, (Function1) objMo12199O3, interfaceC3048a, 0, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
