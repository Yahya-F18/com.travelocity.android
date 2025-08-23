package com.expedia.cars.detail;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.data.details.DetailQuery;
import com.expedia.cars.data.details.DetailQueryKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.InsuranceDetailPrimingForCarInput;
import md0.InsuranceDetailPrimingRequestInput;
import md0.InsuranceLocationInput;
import md0.uq1;
import pa2.C59818v;
import uz2.EnumC76865f;
import wz2.EnumC81214a;

/* compiled from: CarDetailScreen.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CarDetailScreenKt$DetailsContent$3$13 implements Function2<InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ DetailViewState $state;

    public CarDetailScreenKt$DetailsContent$3$13(DetailViewState detailViewState) {
        this.$state = detailViewState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(String str) {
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
            C3049b.m12472S(406303406, i14, -1, "com.expedia.cars.detail.DetailsContent.<anonymous>.<anonymous> (CarDetailScreen.kt:487)");
        }
        String url = this.$state.getUrl();
        DetailQuery dataFromUrl = url != null ? DetailQueryKt.getDataFromUrl(url) : null;
        String carOfferToken = this.$state.getCarDetails().getCarOfferToken();
        if (carOfferToken == null) {
            carOfferToken = this.$state.getDetailRequest().getCarOfferToken();
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0.Present presentM146518b = companion.m146518b(this.$state.getDetailRequest().getContinuationId());
        String drid1 = dataFromUrl != null ? dataFromUrl.getDrid1() : null;
        if (drid1 == null) {
            drid1 = "";
        }
        String loc2 = dataFromUrl != null ? dataFromUrl.getLoc2() : null;
        if (loc2 == null) {
            loc2 = "";
        }
        AbstractC46506w0.Present presentM146518b2 = companion.m146518b(new InsuranceLocationInput(drid1, loc2));
        String dpln = dataFromUrl != null ? dataFromUrl.getDpln() : null;
        if (dpln == null) {
            dpln = "";
        }
        String locn = dataFromUrl != null ? dataFromUrl.getLocn() : null;
        InsuranceDetailPrimingRequestInput insuranceDetailPrimingRequestInput = new InsuranceDetailPrimingRequestInput(new InsuranceDetailPrimingForCarInput(carOfferToken, presentM146518b, presentM146518b2, new InsuranceLocationInput(dpln, locn != null ? locn : ""), companion.m146518b(Intrinsics.m123810e(this.$state.getDetailRequest().getRewardPointSelection(), "APPLY_REWARD_POINTS") ? uq1.f202394g : uq1.f202395h), companion.m146517a()));
        EnumC81214a enumC81214a = EnumC81214a.f335355e;
        EnumC76865f enumC76865f = EnumC76865f.f311914f;
        Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
        interfaceC3048a.mo12271u(-1707956596);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: com.expedia.cars.detail.f0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CarDetailScreenKt$DetailsContent$3$13.invoke$lambda$1$lambda$0((String) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C59818v.m186987b(null, insuranceDetailPrimingRequestInput, enumC81214a, enumC76865f, null, false, null, null, null, modifierM7573h, (Function1) objMo12199O, interfaceC3048a, 805309824, 6, 497);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
