package com.expedia.cars.components;

import android.content.res.Configuration;
import android.content.res.Resources;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.C13193R;
import com.expedia.cars.analytics.LinkName;
import com.expedia.cars.analytics.RefererId;
import com.expedia.cars.components.PriceSummaryComponentKt;
import com.expedia.cars.components.mockData.CarDetailsMock;
import com.expedia.cars.components.mockData.MockPriceDetails;
import com.expedia.cars.components.mockData.MockPriceSummary;
import com.expedia.cars.data.details.Action;
import com.expedia.cars.data.details.CarActionableItem;
import com.expedia.cars.data.details.Price;
import com.expedia.cars.data.details.PriceDetails;
import com.expedia.cars.data.details.PriceSubInfo;
import com.expedia.cars.data.details.PriceSummary;
import com.expedia.cars.data.details.Reference;
import com.expedia.cars.data.details.Url;
import com.expedia.cars.detail.CarDetailEvents;
import com.expedia.cars.jacoco.NoTestCoverageGenerated;
import com.expedia.cars.telemetry.CarsReserveButtonClickedEvent;
import com.expedia.cars.telemetry.CarsTelemetryLogger;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.cars.utils.Logger;
import com.expedia.cars.utils.PriceSummaryTestingTags;
import com.expediagroup.egds.components.core.composables.C18449p0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import dd3.EnumC21639b;
import dd3.EnumC21643f;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33520k;
import p396l2.C42759h;
import p396l2.C42769r;
import p579rl.CarDetailQuery;
import p607t1.C71330i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import tl.CarAnalytics;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: PriceSummaryComponent.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u001a\u009f\u0001\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\r\u001a\u00020\u00002\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b0\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000b0\u000eH\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a9\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\n2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000b0\u000eH\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0093\u0001\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000b0\u000e2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b0\u000eH\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a+\u0010%\u001a\u00020\u000b2\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\"\u001a\u00020 2\b\u0010$\u001a\u0004\u0018\u00010#H\u0007¢\u0006\u0004\b%\u0010&\u001a\u000f\u0010'\u001a\u00020\u000bH\u0007¢\u0006\u0004\b'\u0010(\u001a\u000f\u0010)\u001a\u00020\u000bH\u0007¢\u0006\u0004\b)\u0010(\u001a\u000f\u0010*\u001a\u00020\u000bH\u0007¢\u0006\u0004\b*\u0010(\u001a3\u0010,\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020 2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b0\u000eH\u0007¢\u0006\u0004\b,\u0010-¨\u00060²\u0006\u000e\u0010\u001a\u001a\u00020\u00198\n@\nX\u008a\u008e\u0002²\u0006\f\u0010.\u001a\u00020\u00008\nX\u008a\u0084\u0002²\u0006\u000e\u0010/\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "shouldUsePrepareCheckoutMutation", "", "carDetailsOfferToken", "Lcom/expedia/cars/data/details/PriceSummary;", "priceSummary", "Lcom/expedia/cars/data/details/PriceDetails;", "priceDetails", "Lcom/expedia/cars/data/details/CarActionableItem;", "reserveAction", "Lkotlin/Function0;", "", "showPriceDetails", "isLoading", "Lkotlin/Function1;", "Lcom/expedia/cars/detail/CarDetailEvents;", "action", "Landroidx/compose/foundation/ScrollState;", "scrollState", "showReassurance", "Lrl/a$n1;", "paymentReassuranceMessage", "animateSheet", "PriceSummaryComponent", "(ZLjava/lang/String;Lcom/expedia/cars/data/details/PriceSummary;Lcom/expedia/cars/data/details/PriceDetails;Lcom/expedia/cars/data/details/CarActionableItem;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function1;Landroidx/compose/foundation/ScrollState;ZLrl/a$n1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "", "priceComponentHeight", "AnimatePriceSheet", "(Landroidx/compose/foundation/ScrollState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "onHeightChanged", PriceSummaryTestingTags.PRICE_SUMMARY_CONTENT, "(ZLjava/lang/String;Lcom/expedia/cars/data/details/PriceSummary;Lcom/expedia/cars/data/details/PriceDetails;Lcom/expedia/cars/data/details/CarActionableItem;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;ZZLrl/a$n1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "Lcom/expedia/cars/data/details/PriceSubInfo;", AppsFlyerConstants.PRICE, "total", "Lcom/expedia/cars/data/details/Reference;", "reference", "PriceBreakup", "(Lcom/expedia/cars/data/details/PriceSubInfo;Lcom/expedia/cars/data/details/PriceSubInfo;Lcom/expedia/cars/data/details/Reference;Landroidx/compose/runtime/a;I)V", "PriceLoader", "(Landroidx/compose/runtime/a;I)V", "PriceSummaryPreview", "PriceSummaryLoaderPreview", "onClick", "PriceFooter", "(ZLcom/expedia/cars/data/details/PriceSubInfo;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "endReached", "lastPressedButton", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class PriceSummaryComponentKt {

    /* compiled from: PriceSummaryComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.cars.components.PriceSummaryComponentKt$PriceSummaryComponent$3 */
    public static final class C132353 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Function1<CarDetailEvents, Unit> $action;
        final /* synthetic */ String $carDetailsOfferToken;
        final /* synthetic */ boolean $isLoading;
        final /* synthetic */ CarDetailQuery.PaymentReassuranceMessage $paymentReassuranceMessage;
        final /* synthetic */ InterfaceC53449i1<Integer> $priceComponentHeight$delegate;
        final /* synthetic */ PriceDetails $priceDetails;
        final /* synthetic */ PriceSummary $priceSummary;
        final /* synthetic */ CarActionableItem $reserveAction;
        final /* synthetic */ boolean $shouldUsePrepareCheckoutMutation;
        final /* synthetic */ Function0<Unit> $showPriceDetails;
        final /* synthetic */ boolean $showReassurance;

        /* JADX WARN: Multi-variable type inference failed */
        public C132353(boolean z14, String str, PriceSummary priceSummary, PriceDetails priceDetails, CarActionableItem carActionableItem, Function0<Unit> function0, boolean z15, boolean z16, CarDetailQuery.PaymentReassuranceMessage paymentReassuranceMessage, Function1<? super CarDetailEvents, Unit> function1, InterfaceC53449i1<Integer> interfaceC53449i1) {
            this.$shouldUsePrepareCheckoutMutation = z14;
            this.$carDetailsOfferToken = str;
            this.$priceSummary = priceSummary;
            this.$priceDetails = priceDetails;
            this.$reserveAction = carActionableItem;
            this.$showPriceDetails = function0;
            this.$isLoading = z15;
            this.$showReassurance = z16;
            this.$paymentReassuranceMessage = paymentReassuranceMessage;
            this.$action = function1;
            this.$priceComponentHeight$delegate = interfaceC53449i1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(InterfaceC53449i1 interfaceC53449i1, int i14) {
            PriceSummaryComponentKt.PriceSummaryComponent$lambda$4(interfaceC53449i1, i14);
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
                C3049b.m12472S(-1155577559, i14, -1, "com.expedia.cars.components.PriceSummaryComponent.<anonymous> (PriceSummaryComponent.kt:106)");
            }
            boolean z14 = this.$shouldUsePrepareCheckoutMutation;
            String str = this.$carDetailsOfferToken;
            PriceSummary priceSummary = this.$priceSummary;
            PriceDetails priceDetails = this.$priceDetails;
            CarActionableItem carActionableItem = this.$reserveAction;
            interfaceC3048a.mo12271u(2036960960);
            final InterfaceC53449i1<Integer> interfaceC53449i1 = this.$priceComponentHeight$delegate;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.components.kd
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PriceSummaryComponentKt.C132353.invoke$lambda$1$lambda$0(interfaceC53449i1, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            PriceSummaryComponentKt.PriceSummaryContent(z14, str, priceSummary, priceDetails, carActionableItem, (Function1) objMo12199O, this.$showPriceDetails, this.$isLoading, this.$showReassurance, this.$paymentReassuranceMessage, this.$action, interfaceC3048a, (CarDetailQuery.PaymentReassuranceMessage.f263160b << 27) | 196608, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    private static final void AnimatePriceSheet(final ScrollState scrollState, final Function0<Integer> function0, final Function1<? super Boolean, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(573058422);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(scrollState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(573058422, i15, -1, "com.expedia.cars.components.AnimatePriceSheet (PriceSummaryComponent.kt:136)");
            }
            interfaceC3048aMo12172C.mo12271u(-2052246325);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53493s2.m167617d(new Function0() { // from class: com.expedia.cars.components.mc
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(PriceSummaryComponentKt.AnimatePriceSheet$lambda$9$lambda$8(scrollState, function0));
                    }
                });
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            if (AnimatePriceSheet$lambda$10((InterfaceC53426d3) objMo12199O)) {
                function1.invoke(Boolean.FALSE);
            } else {
                function1.invoke(Boolean.TRUE);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.nc
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PriceSummaryComponentKt.AnimatePriceSheet$lambda$11(scrollState, function0, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean AnimatePriceSheet$lambda$10(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AnimatePriceSheet$lambda$11(ScrollState scrollState, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        AnimatePriceSheet(scrollState, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AnimatePriceSheet$lambda$9$lambda$8(ScrollState scrollState, Function0 function0) {
        return scrollState.m6678j() >= scrollState.m6677i() - ((Number) function0.invoke()).intValue();
    }

    public static final void PriceBreakup(final PriceSubInfo priceSubInfo, @NotNull final PriceSubInfo total, final Reference reference, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Modifier.Companion companion;
        Price price;
        Price price2;
        Intrinsics.checkNotNullParameter(total, "total");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-177076526);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(priceSubInfo) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(total) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(reference) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-177076526, i15, -1, "com.expedia.cars.components.PriceBreakup (PriceSummaryComponent.kt:304)");
            }
            interfaceC3048aMo12172C.mo12271u(-1869810121);
            String formatted = null;
            if (priceSubInfo != null) {
                String str = priceSubInfo.getPrice().getFormatted() + " " + priceSubInfo.getQualifier();
                final String strM223058c = C71330i.m223058c(C13193R.string.car_accessibility_cont_desc_per_day_price_template, new Object[]{str}, interfaceC3048aMo12172C, 0);
                AbstractC52073a.b bVar = new AbstractC52073a.b(null, null, 0, null, 15, null);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                interfaceC3048aMo12172C.mo12271u(-619675153);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(strM223058c);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.cars.components.sc
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PriceSummaryComponentKt.PriceBreakup$lambda$41$lambda$40$lambda$39(strM223058c, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18465v0.m46468a(str, bVar, C3519q2.m15206a(FocusableKt.m6657c(C77028m.m241498f(companion2, false, (Function1) objMo12199O, 1, null), false, null, 3, null), PriceSummaryTestingTags.PRICE_SUMMARY_PRICE_PER_DAY), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            String formatted2 = (reference == null || (price2 = reference.getPrice()) == null) ? null : price2.getFormatted();
            String formatted3 = total.getPrice().getFormatted();
            interfaceC3048aMo12172C.mo12271u(-1869786486);
            final String strM223058c2 = formatted2 == null ? null : C71330i.m223058c(C13193R.string.car_accessibility_cont_desc_fp_with_strike_throw_price_template, new Object[]{formatted3, formatted2}, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1869786977);
            if (strM223058c2 == null) {
                strM223058c2 = C71330i.m223058c(C13193R.string.car_accessibility_cont_desc_fp_template, new Object[]{formatted3}, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion3 = Modifier.INSTANCE;
            Modifier modifierM6657c = FocusableKt.m6657c(C3519q2.m15206a(companion3, PriceSummaryTestingTags.PRICE_SUMMARY_TOTAL_PRICE), false, null, 3, null);
            interfaceC3048aMo12172C.mo12271u(-1869770645);
            boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(strM223058c2);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.cars.components.tc
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PriceSummaryComponentKt.PriceBreakup$lambda$44$lambda$43(strM223058c2, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM6657c, (Function1) objMo12199O2);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241495c);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            if (reference != null && (price = reference.getPrice()) != null) {
                formatted = price.getFormatted();
            }
            String str2 = formatted;
            interfaceC3048aMo12172C.mo12271u(-619644706);
            if (str2 == null) {
                companion = companion3;
            } else {
                companion = companion3;
                C18465v0.m46468a(str2, new AbstractC52073a.b(null, null, 0, C33520k.INSTANCE.m99539b(), 7, null), c2038p1.mo7514d(C1998d1.m7352o(companion, 0.0f, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 11, null)), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(total.getPrice().getFormatted(), new AbstractC52073a.e(EnumC52076d.f208150g, null, 0, null, 14, null), c2038p1.mo7514d(C1998d1.m7352o(companion, 0.0f, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 11, null)), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.e.f208129f << 3, 56);
            C18465v0.m46468a(total.getQualifier(), new AbstractC52073a.b(null, null, 0, null, 15, null), c2038p1.mo7514d(companion), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.vc
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PriceSummaryComponentKt.PriceBreakup$lambda$47(priceSubInfo, total, reference, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceBreakup$lambda$41$lambda$40$lambda$39(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceBreakup$lambda$44$lambda$43(String str, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, str);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceBreakup$lambda$47(PriceSubInfo priceSubInfo, PriceSubInfo priceSubInfo2, Reference reference, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        PriceBreakup(priceSubInfo, priceSubInfo2, reference, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void PriceFooter(final boolean z14, @NotNull final PriceSubInfo total, @NotNull final Function1<? super CarDetailEvents, Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        int i17;
        Modifier.Companion companion;
        Intrinsics.checkNotNullParameter(total, "total");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(804973452);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(total) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 256 : 128;
        }
        int i18 = i15;
        if ((i18 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(804973452, i18, -1, "com.expedia.cars.components.PriceFooter (PriceSummaryComponent.kt:413)");
            }
            Configuration configuration = (Configuration) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14819f());
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-1404940874);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion3.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.components.oc
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PriceSummaryComponentKt.PriceFooter$lambda$60$lambda$59((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM6657c = FocusableKt.m6657c(C2043r1.m7573h(C77028m.m241497e(companion2, true, (Function1) objMo12199O), 0.0f, 1, null), false, null, 3, null);
            C18518c c18518c = C18518c.f60317a;
            int i19 = C18518c.f60318b;
            Modifier modifierM7576k = C2043r1.m7576k(C3519q2.m15206a(C1998d1.m7349l(modifierM6657c, c18518c.m48128C5(interfaceC3048aMo12172C, i19), c18518c.m48112A5(interfaceC3048aMo12172C, i19)), PriceSummaryTestingTags.PRICE_SUMMARY_BOTTOM_FOOTER), 0.0f, C42759h.m134762p(configuration.screenHeightDp / 2), 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7576k);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(1671059490);
                i16 = 0;
                C18449p0.m46231a(EnumC21643f.f74847e, EnumC21639b.f74831e, null, interfaceC3048aMo12172C, 54, 4);
                interfaceC3048aMo12172C.mo12262r();
                companion = companion2;
                i17 = 1;
            } else {
                i16 = 0;
                interfaceC3048aMo12172C.mo12271u(263402676);
                String formatted = total.getPrice().getFormatted();
                AbstractC52073a.e eVar = new AbstractC52073a.e(EnumC52076d.f208150g, null, 0, null, 14, null);
                Modifier modifierM7352o = C1998d1.m7352o(C3519q2.m15206a(companion2, CarsTestingTags.CARS_TOTAL_PRICE), 0.0f, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i19), 0.0f, 11, null);
                interfaceC3048aMo12172C.mo12271u(1671075338);
                boolean z15 = (i18 & 112) == 32;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O2 == companion3.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: com.expedia.cars.components.pc
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PriceSummaryComponentKt.PriceFooter$lambda$65$lambda$62$lambda$61(total, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                i17 = 1;
                companion = companion2;
                C18465v0.m46468a(formatted, eVar, C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O2, 1, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.e.f208129f << 3, 56);
                C18465v0.m46468a(total.getQualifier(), new AbstractC52073a.b(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 60);
                interfaceC3048aMo12172C.mo12262r();
            }
            C2049t1.m7612a(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), interfaceC3048aMo12172C, i16);
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340253g), AbstractC82436f.d.f340245d, C71330i.m223057b(C13193R.string.details_price_footer_button, interfaceC3048aMo12172C, i16), false, false, false, null, Constants.SWIPE_MIN_DISTANCE, null);
            Modifier modifierM15206a = C3519q2.m15206a(companion, CarsTestingTags.CONTINUE_BUTTON);
            interfaceC3048aMo12172C.mo12271u(1671093015);
            int i24 = (i18 & 896) == 256 ? i17 : i16;
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (i24 != 0 || objMo12199O3 == companion3.m12453a()) {
                objMo12199O3 = new Function0() { // from class: com.expedia.cars.components.qc
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PriceSummaryComponentKt.PriceFooter$lambda$65$lambda$64$lambda$63(onClick);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O3, modifierM15206a, null, interfaceC3048aMo12172C, 384, 8);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.rc
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PriceSummaryComponentKt.PriceFooter$lambda$66(z14, total, onClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceFooter$lambda$60$lambda$59(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceFooter$lambda$65$lambda$62$lambda$61(PriceSubInfo priceSubInfo, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        priceSubInfo.getAccessibility();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceFooter$lambda$65$lambda$64$lambda$63(Function1 function1) {
        function1.invoke(new CarDetailEvents.SendAnalytics(new CarAnalytics("", LinkName.CONTINUE_BUTTON_CLICKED, RefererId.CONTINUE_BUTTON_CLICKED)));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceFooter$lambda$66(boolean z14, PriceSubInfo priceSubInfo, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        PriceFooter(z14, priceSubInfo, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void PriceLoader(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2121192538);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2121192538, i14, -1, "com.expedia.cars.components.PriceLoader (PriceSummaryComponent.kt:364)");
            }
            EnumC21643f enumC21643f = EnumC21643f.f74847e;
            EnumC21639b enumC21639b = EnumC21639b.f74831e;
            C18449p0.m46231a(enumC21643f, enumC21639b, null, interfaceC3048aMo12172C, 54, 4);
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7587v(companion, c18518c.m48517z5(interfaceC3048aMo12172C, i15)), interfaceC3048aMo12172C, 0);
            C18449p0.m46231a(EnumC21643f.f74846d, enumC21639b, null, interfaceC3048aMo12172C, 54, 4);
            C2049t1.m7612a(C2043r1.m7587v(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i15)), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.dd
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PriceSummaryComponentKt.PriceLoader$lambda$48(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceLoader$lambda$48(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        PriceLoader(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:186:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void PriceSummaryComponent(final boolean r29, final java.lang.String r30, @org.jetbrains.annotations.NotNull final com.expedia.cars.data.details.PriceSummary r31, final com.expedia.cars.data.details.PriceDetails r32, final com.expedia.cars.data.details.CarActionableItem r33, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r34, boolean r35, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super com.expedia.cars.detail.CarDetailEvents, kotlin.Unit> r36, androidx.compose.foundation.ScrollState r37, boolean r38, p579rl.CarDetailQuery.PaymentReassuranceMessage r39, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r40, androidx.compose.runtime.InterfaceC3048a r41, final int r42, final int r43, final int r44) {
        /*
            Method dump skipped, instructions count: 798
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.components.PriceSummaryComponentKt.PriceSummaryComponent(boolean, java.lang.String, com.expedia.cars.data.details.PriceSummary, com.expedia.cars.data.details.PriceDetails, com.expedia.cars.data.details.CarActionableItem, kotlin.jvm.functions.Function0, boolean, kotlin.jvm.functions.Function1, androidx.compose.foundation.ScrollState, boolean, rl.a$n1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceSummaryComponent$lambda$1$lambda$0(boolean z14) {
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int PriceSummaryComponent$lambda$3(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PriceSummaryComponent$lambda$4(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceSummaryComponent$lambda$7(boolean z14, String str, PriceSummary priceSummary, PriceDetails priceDetails, CarActionableItem carActionableItem, Function0 function0, boolean z15, Function1 function1, ScrollState scrollState, boolean z16, CarDetailQuery.PaymentReassuranceMessage paymentReassuranceMessage, Function1 function12, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        PriceSummaryComponent(z14, str, priceSummary, priceDetails, carActionableItem, function0, z15, function1, scrollState, z16, paymentReassuranceMessage, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x04f4  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0521  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x060e  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x061a  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x061e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0628  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0682  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0693  */
    /* JADX WARN: Removed duplicated region for block: B:284:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0123 A[PHI: r17
  0x0123: PHI (r17v38 int) = (r17v14 int), (r17v20 int), (r17v21 int) binds: [B:95:0x0121, B:105:0x013e, B:104:0x013b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void PriceSummaryContent(final boolean r42, final java.lang.String r43, @org.jetbrains.annotations.NotNull final com.expedia.cars.data.details.PriceSummary r44, final com.expedia.cars.data.details.PriceDetails r45, final com.expedia.cars.data.details.CarActionableItem r46, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r47, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r48, boolean r49, boolean r50, p579rl.CarDetailQuery.PaymentReassuranceMessage r51, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super com.expedia.cars.detail.CarDetailEvents, kotlin.Unit> r52, androidx.compose.runtime.InterfaceC3048a r53, final int r54, final int r55, final int r56) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1711
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.components.PriceSummaryComponentKt.PriceSummaryContent(boolean, java.lang.String, com.expedia.cars.data.details.PriceSummary, com.expedia.cars.data.details.PriceDetails, com.expedia.cars.data.details.CarActionableItem, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, boolean, boolean, rl.a$n1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC53449i1 PriceSummaryContent$lambda$14$lambda$13() {
        return C53513x2.m167685f("", null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceSummaryContent$lambda$18$lambda$17(Function1 function1, InterfaceC3348w coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        function1.invoke(Integer.valueOf(C42769r.m134845f(coordinates.mo14052b())));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceSummaryContent$lambda$20$lambda$19(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: PriceSummaryContent$lambda$37$lambda$28$lambda$27$lambda$24$lambda$23 */
    public static final Unit m42492x4dec51ab(PriceDetails priceDetails, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        priceDetails.getPriceDetailsButton().getAction().getAccessibility();
        C77035t.m241600E0(semantics, 0.0f);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: PriceSummaryContent$lambda$37$lambda$28$lambda$27$lambda$26$lambda$25 */
    public static final Unit m42493x77b5b72f(Function0 function0, InterfaceC53449i1 interfaceC53449i1) {
        function0.invoke();
        interfaceC53449i1.setValue(PriceSummaryTestingTags.PRICE_SUMMARY_DETAILS_BUTTON);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: PriceSummaryContent$lambda$37$lambda$36$lambda$33$lambda$30$lambda$29 */
    public static final Unit m42494xb48bc004(CarActionableItem carActionableItem, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        carActionableItem.getAction().getAccessibility();
        C77035t.m241600E0(semantics, 1.0f);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: PriceSummaryContent$lambda$37$lambda$36$lambda$33$lambda$32$lambda$31 */
    public static final Unit m42495xde55259d(boolean z14, CarsTelemetryLogger carsTelemetryLogger, Function1 function1, String str, PriceSummary priceSummary, CarActionableItem carActionableItem) {
        if (z14) {
            carsTelemetryLogger.log(new CarsReserveButtonClickedEvent(), C41076s.m123584f(new Pair(Logger.CARS_PREPARE_CHECKOUT_MUTATION_TNL_IS_VARIANT, String.valueOf(z14))));
            function1.invoke(new CarDetailEvents.FirePrepareCheckoutMutation(str, priceSummary, carActionableItem));
        } else {
            carsTelemetryLogger.log(new CarsReserveButtonClickedEvent(), C41076s.m123584f(new Pair(Logger.CARS_PREPARE_CHECKOUT_MUTATION_TNL_IS_VARIANT, String.valueOf(z14))));
            Action action = carActionableItem.getAction();
            Url url = carActionableItem.getUrl();
            function1.invoke(new CarDetailEvents.HandleAction(action, url != null ? url.getRelativePath() : null));
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceSummaryContent$lambda$38(boolean z14, String str, PriceSummary priceSummary, PriceDetails priceDetails, CarActionableItem carActionableItem, Function1 function1, Function0 function0, boolean z15, boolean z16, CarDetailQuery.PaymentReassuranceMessage paymentReassuranceMessage, Function1 function12, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) throws Resources.NotFoundException {
        PriceSummaryContent(z14, str, priceSummary, priceDetails, carActionableItem, function1, function0, z15, z16, paymentReassuranceMessage, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    @NoTestCoverageGenerated
    public static final void PriceSummaryLoaderPreview(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2029684426);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2029684426, i14, -1, "com.expedia.cars.components.PriceSummaryLoaderPreview (PriceSummaryComponent.kt:395)");
            }
            PriceSummary priceSummary = MockPriceSummary.INSTANCE.priceSummary();
            PriceDetails priceDetailsPriceDetails$default = MockPriceDetails.priceDetails$default(MockPriceDetails.INSTANCE, false, false, false, 7, null);
            CarActionableItem reserveAction = CarDetailsMock.carDetails$default(CarDetailsMock.INSTANCE, false, false, false, 7, null).getReserveAction();
            interfaceC3048aMo12172C.mo12271u(1027221290);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.cars.components.jc
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.f159932a;
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1027222794);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.cars.components.uc
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PriceSummaryComponentKt.PriceSummaryLoaderPreview$lambda$57$lambda$56((CarDetailEvents) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            PriceSummaryComponent(true, null, priceSummary, priceDetailsPriceDetails$default, reserveAction, function0, true, (Function1) objMo12199O2, null, false, null, null, interfaceC3048aMo12172C, 14352438, 0, 3840);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.cd
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PriceSummaryComponentKt.PriceSummaryLoaderPreview$lambda$58(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceSummaryLoaderPreview$lambda$57$lambda$56(CarDetailEvents it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceSummaryLoaderPreview$lambda$58(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        PriceSummaryLoaderPreview(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NoTestCoverageGenerated
    public static final void PriceSummaryPreview(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1542414583);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1542414583, i14, -1, "com.expedia.cars.components.PriceSummaryPreview (PriceSummaryComponent.kt:380)");
            }
            PriceSummary priceSummary = MockPriceSummary.INSTANCE.priceSummary();
            PriceDetails priceDetailsPriceDetails$default = MockPriceDetails.priceDetails$default(MockPriceDetails.INSTANCE, false, false, false, 7, null);
            CarActionableItem reserveAction = CarDetailsMock.carDetails$default(CarDetailsMock.INSTANCE, false, false, false, 7, null).getReserveAction();
            interfaceC3048aMo12172C.mo12271u(730924573);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.cars.components.wc
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.f159932a;
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(730925245);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.cars.components.xc
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PriceSummaryComponentKt.PriceSummaryPreview$lambda$52$lambda$51((CarDetailEvents) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            PriceSummaryComponent(true, null, priceSummary, priceDetailsPriceDetails$default, reserveAction, function0, false, (Function1) objMo12199O2, null, false, null, null, interfaceC3048aMo12172C, 12779574, 0, 3904);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.yc
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PriceSummaryComponentKt.PriceSummaryPreview$lambda$53(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceSummaryPreview$lambda$52$lambda$51(CarDetailEvents it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceSummaryPreview$lambda$53(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        PriceSummaryPreview(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
