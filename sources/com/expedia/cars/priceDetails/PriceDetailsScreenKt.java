package com.expedia.cars.priceDetails;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material.C2821u2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.dialog.DialogFactory;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.C13193R;
import com.expedia.cars.components.CarsCustomDialogKt;
import com.expedia.cars.components.ToolBarKt;
import com.expedia.cars.components.mockData.CarDetailsMock;
import com.expedia.cars.data.details.Action;
import com.expedia.cars.data.details.BreakupSection;
import com.expedia.cars.data.details.CarActionableItem;
import com.expedia.cars.data.details.CarDetails;
import com.expedia.cars.data.details.DialogContent;
import com.expedia.cars.data.details.LineItem;
import com.expedia.cars.data.details.PriceDetails;
import com.expedia.cars.data.details.Url;
import com.expedia.cars.detail.DetailViewState;
import com.expedia.cars.jacoco.NoTestCoverageGenerated;
import com.expedia.cars.priceDetails.PriceDetailsScreenKt;
import com.expedia.cars.priceDetails.PriceDetailsViewEvents;
import com.expedia.cars.telemetry.CarsReserveButtonClickedEvent;
import com.expedia.cars.telemetry.CarsTelemetryLogger;
import com.expedia.cars.telemetry.CarsTelemetryLoggerKt;
import com.expedia.cars.utils.Logger;
import com.expedia.cars.utils.PriceDetailsTestingTags;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import nd3.EnumC54971t;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import sb3.AbstractC68185j;
import tl.CarAnalytics;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: PriceDetailsScreen.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u001aC\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a+\u0010\u0010\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\u0007H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a9\u0010\u0013\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a]\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\u0007H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a7\u0010\u001f\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\u0007H\u0007¢\u0006\u0004\b\u001f\u0010 \u001a+\u0010#\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\u0007H\u0007¢\u0006\u0004\b#\u0010$\u001a5\u0010(\u001a\u00020\u00052\u0006\u0010&\u001a\u00020%2\b\b\u0002\u0010'\u001a\u00020\u00152\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\u0007H\u0007¢\u0006\u0004\b(\u0010)\u001a9\u0010-\u001a\u00020\u00052\u0006\u0010+\u001a\u00020*2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\u00072\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b-\u0010.\u001a\u000f\u0010/\u001a\u00020\u0005H\u0007¢\u0006\u0004\b/\u00100¨\u00062²\u0006\f\u0010\u0018\u001a\u00020\u00178\nX\u008a\u0084\u0002²\u0006\u000e\u00101\u001a\u00020\u00158\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcom/expedia/cars/priceDetails/PriceDetailsViewModel;", "viewModel", "Lcom/expedia/cars/data/details/CarDetails;", "carDetails", "Lkotlin/Function0;", "", "onBackPressed", "Lkotlin/Function1;", "", "openWeb", "CarPriceDetailsScreen", "(Lcom/expedia/cars/priceDetails/PriceDetailsViewModel;Lcom/expedia/cars/data/details/CarDetails;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Landroid/content/Context;", "context", "Lcom/expedia/cars/priceDetails/PriceDetailsViewEvents;", "action", "HandleErrorDialogue", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "onRetryClick", "handleNoInternet", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "", "shouldUsePrepareCheckoutMutation", "Lcom/expedia/cars/detail/DetailViewState;", "state", "PriceDetailsScreen", "(ZLcom/expedia/cars/detail/DetailViewState;Lcom/expedia/cars/data/details/CarDetails;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/cars/data/details/PriceDetails;", "priceDetails", "Landroidx/compose/ui/Modifier;", "modifier", "PriceDetails", "(Lcom/expedia/cars/data/details/PriceDetails;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lcom/expedia/cars/data/details/BreakupSection;", "breakupSection", "BreakupComponent", "(Lcom/expedia/cars/data/details/BreakupSection;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/cars/data/details/LineItem;", "lineItem", "isDialog", "PriceBreakup", "(Lcom/expedia/cars/data/details/LineItem;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lcom/expedia/cars/data/details/DialogContent;", "dialogContent", "dismiss", "PriceBreakUpDialog", "(Lcom/expedia/cars/data/details/DialogContent;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "PriceDetailsPreview", "(Landroidx/compose/runtime/a;I)V", "showDialog", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class PriceDetailsScreenKt {

    /* compiled from: PriceDetailsScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.cars.priceDetails.PriceDetailsScreenKt$PriceDetailsScreen$1 */
    public static final class C138591 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ CarDetails $carDetails;
        final /* synthetic */ Function0<Unit> $onBackPressed;

        public C138591(CarDetails carDetails, Function0<Unit> function0) {
            this.$carDetails = carDetails;
            this.$onBackPressed = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function0 function0) {
            function0.invoke();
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
                C3049b.m12472S(1144399029, i14, -1, "com.expedia.cars.priceDetails.PriceDetailsScreen.<anonymous> (PriceDetailsScreen.kt:177)");
            }
            PriceDetails priceDetails = this.$carDetails.getPriceDetails();
            String title = priceDetails != null ? priceDetails.getTitle() : null;
            if (title == null) {
                title = "";
            }
            String str = title;
            EnumC54971t enumC54971t = EnumC54971t.f217476f;
            String strM223057b = C71330i.m223057b(C13193R.string.car_accessibility_cont_desc_pd_back_button, interfaceC3048a, 0);
            interfaceC3048a.mo12271u(-865673152);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.$onBackPressed);
            final Function0<Unit> function0 = this.$onBackPressed;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.cars.priceDetails.w
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PriceDetailsScreenKt.C138591.invoke$lambda$1$lambda$0(function0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            ToolBarKt.ToolbarComponent(null, str, enumC54971t, strM223057b, (Function0) objMo12199O, interfaceC3048a, 384, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: PriceDetailsScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.cars.priceDetails.PriceDetailsScreenKt$PriceDetailsScreen$2 */
    public static final class C138602 implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Function1<PriceDetailsViewEvents, Unit> $action;
        final /* synthetic */ CarDetails $carDetails;
        final /* synthetic */ CarsTelemetryLogger $logger;
        final /* synthetic */ Function1<String, Unit> $openWeb;
        final /* synthetic */ boolean $shouldUsePrepareCheckoutMutation;
        final /* synthetic */ DetailViewState $state;

        /* JADX WARN: Multi-variable type inference failed */
        public C138602(CarDetails carDetails, Function1<? super PriceDetailsViewEvents, Unit> function1, boolean z14, CarsTelemetryLogger carsTelemetryLogger, Function1<? super String, Unit> function12, DetailViewState detailViewState) {
            this.$carDetails = carDetails;
            this.$action = function1;
            this.$shouldUsePrepareCheckoutMutation = z14;
            this.$logger = carsTelemetryLogger;
            this.$openWeb = function12;
            this.$state = detailViewState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$1$lambda$0(CarDetails carDetails, InterfaceC77038w semantics) {
            Action action;
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            CarActionableItem reserveAction = carDetails.getReserveAction();
            if (reserveAction != null && (action = reserveAction.getAction()) != null) {
                action.getAccessibility();
            }
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5$lambda$4(CarDetails carDetails, boolean z14, CarsTelemetryLogger carsTelemetryLogger, Function1 function1, Function1 function12) {
            Url url;
            Action action;
            CarAnalytics analytics;
            CarActionableItem reserveAction = carDetails.getReserveAction();
            if (reserveAction != null && (action = reserveAction.getAction()) != null && (analytics = action.getAnalytics()) != null) {
                function1.invoke(new PriceDetailsViewEvents.SendAnalytics(analytics));
            }
            if (z14) {
                carsTelemetryLogger.log(new CarsReserveButtonClickedEvent(), C41076s.m123584f(new Pair(Logger.CARS_PREPARE_CHECKOUT_MUTATION_TNL_IS_VARIANT, String.valueOf(z14))));
                function1.invoke(new PriceDetailsViewEvents.FirePrepareCheckoutMutation(carDetails.getCarOfferToken(), carDetails.getPriceSummary(), carDetails.getReserveAction()));
            } else {
                carsTelemetryLogger.log(new CarsReserveButtonClickedEvent(), C41076s.m123584f(new Pair(Logger.CARS_PREPARE_CHECKOUT_MUTATION_TNL_IS_VARIANT, String.valueOf(z14))));
                CarActionableItem reserveAction2 = carDetails.getReserveAction();
                if (reserveAction2 != null && (url = reserveAction2.getUrl()) != null) {
                    function12.invoke(url.getValue());
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC2006f1 padding, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            int i15;
            Intrinsics.checkNotNullParameter(padding, "padding");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(padding) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1496679506, i15, -1, "com.expedia.cars.priceDetails.PriceDetailsScreen.<anonymous> (PriceDetailsScreen.kt:186)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7347j = C1998d1.m7347j(companion, padding);
            final CarDetails carDetails = this.$carDetails;
            final Function1<PriceDetailsViewEvents, Unit> function1 = this.$action;
            final boolean z14 = this.$shouldUsePrepareCheckoutMutation;
            final CarsTelemetryLogger carsTelemetryLogger = this.$logger;
            final Function1<String, Unit> function12 = this.$openWeb;
            DetailViewState detailViewState = this.$state;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7347j);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            PriceDetailsScreenKt.PriceDetails(carDetails.getPriceDetails(), null, function1, interfaceC3048a, 0, 2);
            AbstractC82441k.Primary primary = new AbstractC82441k.Primary(EnumC82438h.f340253g);
            AbstractC82436f.d dVar = AbstractC82436f.d.f340245d;
            CarActionableItem reserveAction = carDetails.getReserveAction();
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(primary, dVar, reserveAction != null ? reserveAction.getText() : null, false, false, false, null, Constants.SWIPE_MIN_DISTANCE, null);
            Modifier modifierM7573h = C2043r1.m7573h(c2024l.mo7508d(companion, companion2.m12799b()), 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(modifierM7573h, c18518c.m48128C5(interfaceC3048a, i16));
            interfaceC3048a.mo12271u(-582716957);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(carDetails);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.priceDetails.x
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PriceDetailsScreenKt.C138602.invoke$lambda$6$lambda$1$lambda$0(carDetails, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241498f(modifierM7348k, false, (Function1) objMo12199O, 1, null), PriceDetailsTestingTags.PRICE_DETAILS_RESERVE_BUTTON);
            interfaceC3048a.mo12271u(-582709911);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(carDetails) | interfaceC3048a.mo12268t(function1) | interfaceC3048a.mo12274v(z14) | interfaceC3048a.mo12203Q(carsTelemetryLogger) | interfaceC3048a.mo12268t(function12);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                Object obj = new Function0() { // from class: com.expedia.cars.priceDetails.y
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PriceDetailsScreenKt.C138602.invoke$lambda$6$lambda$5$lambda$4(carDetails, z14, carsTelemetryLogger, function1, function12);
                    }
                };
                interfaceC3048a.mo12187I(obj);
                objMo12199O2 = obj;
            }
            interfaceC3048a.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O2, modifierM15206a, null, interfaceC3048a, 0, 8);
            interfaceC3048a.mo12271u(-582657067);
            if (detailViewState.getShowLoader()) {
                C18422e0.m45866b(AbstractC68185j.b.f272771i, C1998d1.m7352o(c2024l.mo7508d(companion, companion2.m12802e()), 0.0f, 0.0f, 0.0f, c18518c.m48120B5(interfaceC3048a, i16), 7, null), null, interfaceC3048a, AbstractC68185j.b.f272776n | 384, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public static final void BreakupComponent(@NotNull final BreakupSection breakupSection, @NotNull Function1<? super PriceDetailsViewEvents, Unit> action, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        final Function1<? super PriceDetailsViewEvents, Unit> function1;
        Intrinsics.checkNotNullParameter(breakupSection, "breakupSection");
        Intrinsics.checkNotNullParameter(action, "action");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(925608705);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(breakupSection) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(action) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function1 = action;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(925608705, i15, -1, "com.expedia.cars.priceDetails.BreakupComponent (PriceDetailsScreen.kt:302)");
            }
            String title = breakupSection.getTitle();
            AbstractC52073a.c cVar = new AbstractC52073a.c(EnumC52076d.f208149f, null, 0, null, 14, null);
            Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
            interfaceC3048aMo12172C.mo12271u(1318609149);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.priceDetails.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PriceDetailsScreenKt.BreakupComponent$lambda$21$lambda$20((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18465v0.m46468a(title, cVar, C3519q2.m15206a(C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O, 1, null), PriceDetailsTestingTags.PRICE_DETAILS_TITLE), 0, 0, null, interfaceC3048a2, AbstractC52073a.c.f208127f << 3, 56);
            Iterator<T> it = breakupSection.getLineItems().iterator();
            while (it.hasNext()) {
                PriceBreakup((LineItem) it.next(), false, action, interfaceC3048a2, (i15 << 3) & 896, 2);
            }
            function1 = action;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.priceDetails.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PriceDetailsScreenKt.BreakupComponent$lambda$23(breakupSection, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BreakupComponent$lambda$21$lambda$20(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BreakupComponent$lambda$23(BreakupSection breakupSection, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        BreakupComponent(breakupSection, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x017b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void CarPriceDetailsScreen(com.expedia.cars.priceDetails.PriceDetailsViewModel r22, @org.jetbrains.annotations.NotNull final com.expedia.cars.data.details.CarDetails r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 647
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.priceDetails.PriceDetailsScreenKt.CarPriceDetailsScreen(com.expedia.cars.priceDetails.PriceDetailsViewModel, com.expedia.cars.data.details.CarDetails, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    private static final DetailViewState CarPriceDetailsScreen$lambda$2(InterfaceC53426d3<DetailViewState> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarPriceDetailsScreen$lambda$4$lambda$3(PriceDetailsViewModel priceDetailsViewModel, CarDetails carDetails) {
        priceDetailsViewModel.getAction().invoke(new PriceDetailsViewEvents.HideNoInternetDialogue(false, 1, null));
        priceDetailsViewModel.getAction().invoke(new PriceDetailsViewEvents.FirePrepareCheckoutMutation(carDetails.getCarOfferToken(), carDetails.getPriceSummary(), carDetails.getReserveAction()));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarPriceDetailsScreen$lambda$6(PriceDetailsViewModel priceDetailsViewModel, CarDetails carDetails, Function0 function0, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        CarPriceDetailsScreen(priceDetailsViewModel, carDetails, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    private static final void HandleErrorDialogue(final Context context, final Function1<? super PriceDetailsViewEvents, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1990591152);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(context) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1990591152, i15, -1, "com.expedia.cars.priceDetails.HandleErrorDialogue (PriceDetailsScreen.kt:138)");
            }
            DialogFactory.Companion companion = DialogFactory.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(2076031477);
            boolean z14 = (i15 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.cars.priceDetails.h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PriceDetailsScreenKt.HandleErrorDialogue$lambda$8$lambda$7(function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            companion.createErrorDialog(context, (Function0) objMo12199O, C71330i.m223057b(C13193R.string.failure_generic_error_message, interfaceC3048aMo12172C, 0)).show();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.priceDetails.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PriceDetailsScreenKt.HandleErrorDialogue$lambda$9(context, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HandleErrorDialogue$lambda$8$lambda$7(Function1 function1) {
        function1.invoke(new PriceDetailsViewEvents.HideErrorDialogue(false, 1, null));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HandleErrorDialogue$lambda$9(Context context, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        HandleErrorDialogue(context, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void PriceBreakUpDialog(@NotNull final DialogContent dialogContent, @NotNull final Function1<? super PriceDetailsViewEvents, Unit> action, @NotNull final Function0<Unit> dismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(dialogContent, "dialogContent");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(dismiss, "dismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-436902597);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(dialogContent) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(action) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(dismiss) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-436902597, i15, -1, "com.expedia.cars.priceDetails.PriceBreakUpDialog (PriceDetailsScreen.kt:428)");
            }
            String title = dialogContent.getCommonDialog().getTitle();
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(1657186261, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.priceDetails.PriceDetailsScreenKt.PriceBreakUpDialog.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i16) {
                    if ((i16 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1657186261, i16, -1, "com.expedia.cars.priceDetails.PriceBreakUpDialog.<anonymous> (PriceDetailsScreen.kt:432)");
                    }
                    interfaceC3048a2.mo12271u(-860000723);
                    List<String> text = dialogContent.getCommonDialog().getText();
                    if (text != null && !text.isEmpty()) {
                        C18465v0.m46468a(CollectionsKt.m123302E0(dialogContent.getCommonDialog().getText(), "\n", null, null, 0, null, null, 62, null), new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048a2, AbstractC52073a.c.f208127f << 3, 60);
                    }
                    interfaceC3048a2.mo12262r();
                    List<LineItem> breakupContent = dialogContent.getBreakupContent();
                    if (breakupContent != null) {
                        Function1<PriceDetailsViewEvents, Unit> function1 = action;
                        Iterator<T> it = breakupContent.iterator();
                        while (it.hasNext()) {
                            PriceDetailsScreenKt.PriceBreakup((LineItem) it.next(), true, function1, interfaceC3048a2, 48, 0);
                        }
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54);
            EnumC46643c enumC46643c = EnumC46643c.f187444e;
            String buttonText = dialogContent.getCommonDialog().getButtonText();
            interfaceC3048aMo12172C.mo12271u(2139868275);
            int i16 = i15 & 896;
            boolean z14 = i16 == 256;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.cars.priceDetails.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PriceDetailsScreenKt.PriceBreakUpDialog$lambda$47$lambda$46(dismiss);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = {new EGDSDialogButtonAttributes(buttonText, false, (Function0) objMo12199O)};
            interfaceC3048aMo12172C.mo12271u(2139869747);
            boolean z15 = i16 == 256;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.cars.priceDetails.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PriceDetailsScreenKt.PriceBreakUpDialog$lambda$49$lambda$48(dismiss);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            CarsCustomDialogKt.CarsCustomDialog(title, interfaceC76973aM241308e, enumC46643c, eGDSDialogButtonAttributesArr, (Function0<Unit>) objMo12199O2, interfaceC3048aMo12172C, (EGDSDialogButtonAttributes.f187439d << 9) | 432, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.priceDetails.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PriceDetailsScreenKt.PriceBreakUpDialog$lambda$50(dialogContent, action, dismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceBreakUpDialog$lambda$47$lambda$46(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceBreakUpDialog$lambda$49$lambda$48(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceBreakUpDialog$lambda$50(DialogContent dialogContent, Function1 function1, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        PriceBreakUpDialog(dialogContent, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0511  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0232  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void PriceBreakup(@org.jetbrains.annotations.NotNull final com.expedia.cars.data.details.LineItem r35, boolean r36, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super com.expedia.cars.priceDetails.PriceDetailsViewEvents, kotlin.Unit> r37, androidx.compose.runtime.InterfaceC3048a r38, final int r39, final int r40) {
        /*
            Method dump skipped, instructions count: 1353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.priceDetails.PriceDetailsScreenKt.PriceBreakup(com.expedia.cars.data.details.LineItem, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    private static final boolean PriceBreakup$lambda$25(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    private static final void PriceBreakup$lambda$26(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceBreakup$lambda$28$lambda$27(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceBreakup$lambda$41$lambda$30$lambda$29(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: PriceBreakup$lambda$41$lambda$38$lambda$37$lambda$35$lambda$34$lambda$33 */
    public static final Unit m42717x7be80b30(Function1 function1, Action action, InterfaceC53449i1 interfaceC53449i1) {
        function1.invoke(new PriceDetailsViewEvents.SendAnalytics(action.getAnalytics()));
        PriceBreakup$lambda$26(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceBreakup$lambda$44$lambda$43$lambda$42(InterfaceC53449i1 interfaceC53449i1) {
        PriceBreakup$lambda$26(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceBreakup$lambda$45(LineItem lineItem, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        PriceBreakup(lineItem, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:154:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0212  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void PriceDetails(final com.expedia.cars.data.details.PriceDetails r25, androidx.compose.p019ui.Modifier r26, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super com.expedia.cars.priceDetails.PriceDetailsViewEvents, kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 824
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.priceDetails.PriceDetailsScreenKt.PriceDetails(com.expedia.cars.data.details.PriceDetails, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceDetails$lambda$18$lambda$14$lambda$13(String str, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, str);
        C77035t.m241667v(clearAndSetSemantics);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceDetails$lambda$19(PriceDetails priceDetails, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        PriceDetails(priceDetails, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NoTestCoverageGenerated
    public static final void PriceDetailsPreview(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(338585849);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(338585849, i14, -1, "com.expedia.cars.priceDetails.PriceDetailsPreview (PriceDetailsScreen.kt:457)");
            }
            DetailViewState detailViewState = new DetailViewState(false, null, null, null, false, null, null, false, null, false, null, null, null, false, false, false, false, false, null, 524287, null);
            CarDetails carDetailsCarDetails$default = CarDetailsMock.carDetails$default(CarDetailsMock.INSTANCE, false, false, false, 7, null);
            interfaceC3048aMo12172C.mo12271u(-1940003324);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.priceDetails.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PriceDetailsScreenKt.PriceDetailsPreview$lambda$52$lambda$51((String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function1 function1 = (Function1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1940004028);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.cars.priceDetails.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.f159932a;
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function0 function0 = (Function0) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1940002652);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: com.expedia.cars.priceDetails.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PriceDetailsScreenKt.PriceDetailsPreview$lambda$56$lambda$55((PriceDetailsViewEvents) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            PriceDetailsScreen(true, detailViewState, carDetailsCarDetails$default, function1, function0, (Function1) objMo12199O3, interfaceC3048aMo12172C, 224310);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.priceDetails.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PriceDetailsScreenKt.PriceDetailsPreview$lambda$57(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceDetailsPreview$lambda$52$lambda$51(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceDetailsPreview$lambda$56$lambda$55(PriceDetailsViewEvents it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceDetailsPreview$lambda$57(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        PriceDetailsPreview(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void PriceDetailsScreen(final boolean z14, @NotNull final DetailViewState state, @NotNull final CarDetails carDetails, @NotNull final Function1<? super String, Unit> openWeb, @NotNull final Function0<Unit> onBackPressed, @NotNull final Function1<? super PriceDetailsViewEvents, Unit> action, InterfaceC3048a interfaceC3048a, final int i14) {
        boolean z15;
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(carDetails, "carDetails");
        Intrinsics.checkNotNullParameter(openWeb, "openWeb");
        Intrinsics.checkNotNullParameter(onBackPressed, "onBackPressed");
        Intrinsics.checkNotNullParameter(action, "action");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(303939824);
        if ((i14 & 6) == 0) {
            z15 = z14;
            i15 = (interfaceC3048aMo12172C.mo12274v(z15) ? 4 : 2) | i14;
        } else {
            z15 = z14;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(state) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(carDetails) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(openWeb) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onBackPressed) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(action) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(303939824, i15, -1, "com.expedia.cars.priceDetails.PriceDetailsScreen (PriceDetailsScreen.kt:171)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2821u2.m11207a(null, C2821u2.m11213g(null, null, interfaceC3048aMo12172C, 0, 3), C76975c.m241308e(1144399029, true, new C138591(carDetails, onBackPressed), interfaceC3048aMo12172C, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, C76975c.m241308e(-1496679506, true, new C138602(carDetails, action, z15, (CarsTelemetryLogger) interfaceC3048aMo12172C.mo12231e(CarsTelemetryLoggerKt.getLocalCarsLogger()), openWeb, state), interfaceC3048aMo12172C, 54), interfaceC3048a2, 384, 12582912, 131065);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.priceDetails.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PriceDetailsScreenKt.PriceDetailsScreen$lambda$11(z14, state, carDetails, openWeb, onBackPressed, action, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceDetailsScreen$lambda$11(boolean z14, DetailViewState detailViewState, CarDetails carDetails, Function1 function1, Function0 function0, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        PriceDetailsScreen(z14, detailViewState, carDetails, function1, function0, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleNoInternet(Context context, Function0<Unit> function0, final Function1<? super PriceDetailsViewEvents, Unit> function1) throws Resources.NotFoundException {
        DialogFactory.INSTANCE.showNoInternetRetryDialog(context, function0, new Function0() { // from class: com.expedia.cars.priceDetails.v
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PriceDetailsScreenKt.handleNoInternet$lambda$10(function1);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleNoInternet$lambda$10(Function1 function1) {
        function1.invoke(new PriceDetailsViewEvents.HideNoInternetDialogue(false, 1, null));
        return Unit.f159932a;
    }
}
