package com.expedia.cars.detail;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.material.C2749h3;
import androidx.compose.material.C2770l;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5604i;
import com.expedia.android.design.C9671R;
import com.expedia.bookings.androidcommon.dialog.DialogFactory;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.cars.C13193R;
import com.expedia.cars.analytics.LinkName;
import com.expedia.cars.analytics.RefererId;
import com.expedia.cars.common.CarsInteraction;
import com.expedia.cars.components.DetailErrorComponentKt;
import com.expedia.cars.components.PriceSummaryComponentKt;
import com.expedia.cars.components.ToolBarKt;
import com.expedia.cars.components.carDetails.CISLoadingScreenKt;
import com.expedia.cars.components.oneKey.OneKeyEvents;
import com.expedia.cars.data.DataMapperUtilityKt;
import com.expedia.cars.data.details.Action;
import com.expedia.cars.data.details.CarActionableItem;
import com.expedia.cars.data.details.CarDetails;
import com.expedia.cars.data.details.PriceDetails;
import com.expedia.cars.data.details.PriceSubInfo;
import com.expedia.cars.data.details.RentalProtectionCard;
import com.expedia.cars.data.details.ReviewsSummary;
import com.expedia.cars.data.details.ShareFeedbackAction;
import com.expedia.cars.data.details.TripsSaveItemWrapper;
import com.expedia.cars.data.details.Url;
import com.expedia.cars.detail.CarDetailEvents;
import com.expedia.cars.detail.CarDetailScreenKt;
import com.expedia.cars.detail.CarDetailViewEffect;
import com.expedia.cars.navigation.Screen;
import com.expedia.cars.search.SearchResultsScreenKt;
import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.CarsKeyRentalPolicy;
import com.expedia.cars.utils.CarsMapOnPdp;
import com.expedia.cars.utils.GsonExtensionsKt;
import com.expedia.cars.utils.StringExtensionsKt;
import com.expedia.flights.shared.FlightsConstants;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nd3.EnumC54971t;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import s72.UISPrimePageIdentity;
import tl.CarAction;
import tl.CarAnalytics;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: CarDetailScreen.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a[\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u001e\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001aÉ\u0001\u0010\u001f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u001e\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\b2\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0017\u001a\u00020\t2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\t2\b\b\u0002\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001f\u0010 \u001a3\u0010#\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020!2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00040\u0002H\u0002¢\u0006\u0004\b#\u0010$\u001a+\u0010%\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00040\u0002H\u0003¢\u0006\u0004\b%\u0010&\u001a«\u0001\u0010,\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020'2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00040\u00022\b\u0010+\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\t2\b\b\u0002\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b,\u0010-\u001am\u00102\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u0002002\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00040\u00022\u001e\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0004\b2\u00103¨\u00064²\u0006\f\u0010\u000f\u001a\u00020\u000e8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lcom/expedia/cars/detail/CarDetailViewModel;", "viewModel", "Lkotlin/Function1;", "", "", "onNavigate", "Lkotlin/Function0;", "onBackPressed", "Lkotlin/Function3;", "", "openWeb", "CarDetailScreen", "(Lcom/expedia/cars/detail/CarDetailViewModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "shouldUsePrepareCheckoutMutation", "Lcom/expedia/cars/detail/DetailViewState;", "state", "Law3/i;", "Lcom/expedia/cars/detail/CarDetailViewEffect;", "effect", "Lcom/expedia/cars/detail/CarDetailEvents;", "action", "Lcom/expedia/cars/common/CarsInteraction;", "interaction", FlightsConstants.SHOW_CLOSE_BUTTON, "Ls72/s;", CarConstants.KEY_PAGE_IDENTITY, "Lcom/expedia/cars/utils/CarsKeyRentalPolicy;", "carsKeyRentalPolicy", "showReassurance", "Lcom/expedia/cars/utils/CarsMapOnPdp;", "showMapsOnPdp", "DetailsScreen", "(ZLcom/expedia/cars/detail/DetailViewState;Law3/i;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;ZLs72/s;Lcom/expedia/cars/utils/CarsKeyRentalPolicy;ZLcom/expedia/cars/utils/CarsMapOnPdp;Landroidx/compose/runtime/a;III)V", "Landroid/content/Context;", "context", "handleNoInternetDialogue", "(Lcom/expedia/cars/detail/DetailViewState;Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V", "HandleErrorDialogue", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/foundation/ScrollState;", "scrollState", "animateSheet", "Lcom/expedia/cars/data/details/TripsSaveItemWrapper;", "tripsSaveItemWrapper", "DetailsContent", "(ZLcom/expedia/cars/detail/DetailViewState;Landroidx/compose/foundation/ScrollState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/expedia/cars/data/details/TripsSaveItemWrapper;Ls72/s;Lcom/expedia/cars/utils/CarsKeyRentalPolicy;ZLcom/expedia/cars/utils/CarsMapOnPdp;Landroidx/compose/runtime/a;III)V", "Landroidx/compose/material/h3;", "snackBarHostState", "Lxv3/o0;", "coroutineScope", "observeDetailEffect", "(Lcom/expedia/cars/detail/CarDetailViewEffect;Lkotlin/jvm/functions/Function1;Landroidx/compose/material/h3;Lxv3/o0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)V", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CarDetailScreenKt {

    /* compiled from: CarDetailScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.cars.detail.CarDetailScreenKt$CarDetailScreen$3 */
    public static final class C137223 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ CarsKeyRentalPolicy $carsKeyRentalPolicy;
        final /* synthetic */ View $context;
        final /* synthetic */ Function0<Unit> $onBackPressed;
        final /* synthetic */ Function1<String, Unit> $onNavigate;
        final /* synthetic */ Function3<String, Boolean, Boolean, Unit> $openWeb;
        final /* synthetic */ boolean $shouldUsePrepareCheckoutMutation;
        final /* synthetic */ CarsMapOnPdp $showMapsOnPdp;
        final /* synthetic */ boolean $showReassurance;
        final /* synthetic */ InterfaceC53426d3<DetailViewState> $state$delegate;
        final /* synthetic */ CarDetailViewModel $viewModel;

        /* JADX WARN: Multi-variable type inference failed */
        public C137223(boolean z14, CarDetailViewModel carDetailViewModel, Function1<? super String, Unit> function1, Function0<Unit> function0, Function3<? super String, ? super Boolean, ? super Boolean, Unit> function3, View view, CarsKeyRentalPolicy carsKeyRentalPolicy, boolean z15, CarsMapOnPdp carsMapOnPdp, InterfaceC53426d3<DetailViewState> interfaceC53426d3) {
            this.$shouldUsePrepareCheckoutMutation = z14;
            this.$viewModel = carDetailViewModel;
            this.$onNavigate = function1;
            this.$onBackPressed = function0;
            this.$openWeb = function3;
            this.$context = view;
            this.$carsKeyRentalPolicy = carsKeyRentalPolicy;
            this.$showReassurance = z15;
            this.$showMapsOnPdp = carsMapOnPdp;
            this.$state$delegate = interfaceC53426d3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(CarDetailViewModel carDetailViewModel, View view, CarsInteraction it) {
            Intrinsics.checkNotNullParameter(it, "it");
            Intrinsics.m123813h(carDetailViewModel, "null cannot be cast to non-null type com.expedia.cars.detail.CarDetailViewModelImpl");
            ((CarDetailViewModelImpl) carDetailViewModel).initiateSaveOnCarsEffect(view, it);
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
                C3049b.m12472S(84778226, i14, -1, "com.expedia.cars.detail.CarDetailScreen.<anonymous> (CarDetailScreen.kt:149)");
            }
            boolean z14 = this.$shouldUsePrepareCheckoutMutation;
            DetailViewState detailViewStateCarDetailScreen$lambda$0 = CarDetailScreenKt.CarDetailScreen$lambda$0(this.$state$delegate);
            InterfaceC5604i<CarDetailViewEffect> effect = this.$viewModel.getEffect();
            Function1<CarDetailEvents, Unit> action = this.$viewModel.getAction();
            Function1<String, Unit> function1 = this.$onNavigate;
            Function0<Unit> function0 = this.$onBackPressed;
            Function3<String, Boolean, Boolean, Unit> function3 = this.$openWeb;
            interfaceC3048a.mo12271u(138785148);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$viewModel) | interfaceC3048a.mo12203Q(this.$context);
            final CarDetailViewModel carDetailViewModel = this.$viewModel;
            final View view = this.$context;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.detail.d0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarDetailScreenKt.C137223.invoke$lambda$1$lambda$0(carDetailViewModel, view, (CarsInteraction) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            CarDetailScreenKt.DetailsScreen(z14, detailViewStateCarDetailScreen$lambda$0, effect, action, function1, function0, function3, (Function1) objMo12199O, CarDetailScreenKt.CarDetailScreen$lambda$0(this.$state$delegate).getShowCloseButton(), this.$viewModel.getPageIdentity(), this.$carsKeyRentalPolicy, this.$showReassurance, this.$showMapsOnPdp, interfaceC3048a, (UISPrimePageIdentity.f272094d << 27) | 6, 438, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: CarDetailScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.cars.detail.CarDetailScreenKt$DetailsScreen$3 */
    public static final class C137243 implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Function1<CarDetailEvents, Unit> $action;
        final /* synthetic */ InterfaceC84103o0 $coroutineScope;
        final /* synthetic */ ScrollState $scrollState;
        final /* synthetic */ DetailViewState $state;

        /* JADX WARN: Multi-variable type inference failed */
        public C137243(DetailViewState detailViewState, Function1<? super CarDetailEvents, Unit> function1, InterfaceC84103o0 interfaceC84103o0, ScrollState scrollState) {
            this.$state = detailViewState;
            this.$action = function1;
            this.$coroutineScope = interfaceC84103o0;
            this.$scrollState = scrollState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, InterfaceC84103o0 interfaceC84103o0, ScrollState scrollState, CarDetailEvents carDetailEvent) {
            Intrinsics.checkNotNullParameter(carDetailEvent, "carDetailEvent");
            function1.invoke(carDetailEvent);
            C84086k.m264625d(interfaceC84103o0, null, null, new CarDetailScreenKt$DetailsScreen$3$1$1$1$1(scrollState, null), 3, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC2039q, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC2039q BottomSheetScaffold, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(BottomSheetScaffold, "$this$BottomSheetScaffold");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(BottomSheetScaffold) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1875737705, i14, -1, "com.expedia.cars.detail.DetailsScreen.<anonymous> (CarDetailScreen.kt:242)");
            }
            boolean showLoader = this.$state.getShowLoader();
            interfaceC3048a.mo12271u(-736696216);
            if (showLoader) {
                SearchResultsScreenKt.ShowLoader(BottomSheetScaffold.mo7548c(Modifier.INSTANCE, InterfaceC3070c.INSTANCE.m12804g()), true, interfaceC3048a, 48);
            } else if (showLoader) {
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12262r();
            C2049t1.m7612a(C2043r1.m7587v(Modifier.INSTANCE, C18518c.f60317a.m48388j4(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
            CarDetails carDetails = this.$state.getCarDetails();
            if (carDetails != null) {
                DetailViewState detailViewState = this.$state;
                final Function1<CarDetailEvents, Unit> function1 = this.$action;
                final InterfaceC84103o0 interfaceC84103o0 = this.$coroutineScope;
                final ScrollState scrollState = this.$scrollState;
                PriceSubInfo total = carDetails.getPriceSummary().getTotal();
                ExtrasUpdate extrasUpdate = detailViewState.getExtrasUpdate();
                boolean z14 = extrasUpdate != null && extrasUpdate.isPriceLoading();
                interfaceC3048a.mo12271u(445622675);
                boolean zMo12268t = interfaceC3048a.mo12268t(function1) | interfaceC3048a.mo12203Q(interfaceC84103o0) | interfaceC3048a.mo12268t(scrollState);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.cars.detail.h0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CarDetailScreenKt.C137243.invoke$lambda$2$lambda$1$lambda$0(function1, interfaceC84103o0, scrollState, (CarDetailEvents) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                PriceSummaryComponentKt.PriceFooter(z14, total, (Function1) objMo12199O, interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: CarDetailScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.cars.detail.CarDetailScreenKt$DetailsScreen$4 */
    public static final class C137254 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Function1<CarDetailEvents, Unit> $action;
        final /* synthetic */ Function0<Unit> $onBackPressed;
        final /* synthetic */ boolean $showCloseButton;

        /* JADX WARN: Multi-variable type inference failed */
        public C137254(boolean z14, Function1<? super CarDetailEvents, Unit> function1, Function0<Unit> function0) {
            this.$showCloseButton = z14;
            this.$action = function1;
            this.$onBackPressed = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function1 function1, Function0 function0) {
            function1.invoke(new CarDetailEvents.SendAnalytics(new CarAnalytics("", LinkName.CIS_BACK_CLICKED, RefererId.CIS_BACK_CLICKED)));
            function0.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            String strM223057b;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-473788796, i14, -1, "com.expedia.cars.detail.DetailsScreen.<anonymous> (CarDetailScreen.kt:210)");
            }
            String strM223057b2 = C71330i.m223057b(C13193R.string.car_cis_toolbar_title, interfaceC3048a, 0);
            if (this.$showCloseButton) {
                interfaceC3048a.mo12271u(-1364010053);
                strM223057b = C71330i.m223057b(C9671R.string.toolbar_nav_icon_close_cont_desc, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1363830997);
                strM223057b = C71330i.m223057b(C13193R.string.car_accessibility_cont_desc_cis_back_button, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            }
            String str = strM223057b;
            EnumC54971t enumC54971t = this.$showCloseButton ? EnumC54971t.f217476f : EnumC54971t.f217475e;
            interfaceC3048a.mo12271u(-736721459);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.$action) | interfaceC3048a.mo12268t(this.$onBackPressed);
            final Function1<CarDetailEvents, Unit> function1 = this.$action;
            final Function0<Unit> function0 = this.$onBackPressed;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.cars.detail.i0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CarDetailScreenKt.C137254.invoke$lambda$1$lambda$0(function1, function0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            ToolBarKt.ToolbarComponent(null, strM223057b2, enumC54971t, str, (Function0) objMo12199O, interfaceC3048a, 0, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: CarDetailScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.cars.detail.CarDetailScreenKt$DetailsScreen$5 */
    public static final class C137265 implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Function1<CarDetailEvents, Unit> $action;
        final /* synthetic */ CarsKeyRentalPolicy $carsKeyRentalPolicy;
        final /* synthetic */ InterfaceC84103o0 $coroutineScope;
        final /* synthetic */ Function1<CarsInteraction, Unit> $interaction;
        final /* synthetic */ Function1<String, Unit> $onNavigate;
        final /* synthetic */ UISPrimePageIdentity $pageIdentity;
        final /* synthetic */ C2770l $scaffoldState;
        final /* synthetic */ ScrollState $scrollState;
        final /* synthetic */ boolean $shouldUsePrepareCheckoutMutation;
        final /* synthetic */ CarsMapOnPdp $showMapsOnPdp;
        final /* synthetic */ boolean $showReassurance;
        final /* synthetic */ DetailViewState $state;

        /* JADX WARN: Multi-variable type inference failed */
        public C137265(DetailViewState detailViewState, boolean z14, ScrollState scrollState, InterfaceC84103o0 interfaceC84103o0, C2770l c2770l, Function1<? super CarDetailEvents, Unit> function1, Function1<? super String, Unit> function12, Function1<? super CarsInteraction, Unit> function13, UISPrimePageIdentity uISPrimePageIdentity, CarsKeyRentalPolicy carsKeyRentalPolicy, boolean z15, CarsMapOnPdp carsMapOnPdp) {
            this.$state = detailViewState;
            this.$shouldUsePrepareCheckoutMutation = z14;
            this.$scrollState = scrollState;
            this.$coroutineScope = interfaceC84103o0;
            this.$scaffoldState = c2770l;
            this.$action = function1;
            this.$onNavigate = function12;
            this.$interaction = function13;
            this.$pageIdentity = uISPrimePageIdentity;
            this.$carsKeyRentalPolicy = carsKeyRentalPolicy;
            this.$showReassurance = z15;
            this.$showMapsOnPdp = carsMapOnPdp;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$2$lambda$1$lambda$0(Function1 function1, CarDetailEvents carDetailEvent) {
            Intrinsics.checkNotNullParameter(carDetailEvent, "carDetailEvent");
            function1.invoke(new CarDetailEvents.SendAnalytics(new CarAnalytics("", "CAR.CIS.NoInternetError.ReloadButtonClicked", "CAR.CIS.NoInternetError.ReloadButtonClicked")));
            function1.invoke(carDetailEvent);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4$lambda$3(InterfaceC84103o0 interfaceC84103o0, C2770l c2770l, boolean z14) {
            C84086k.m264625d(interfaceC84103o0, null, null, new CarDetailScreenKt$DetailsScreen$5$1$2$1$1(z14, c2770l, null), 3, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC2006f1 padding, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Function1<String, Unit> function1;
            InterfaceC3048a interfaceC3048a2;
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
                C3049b.m12472S(-1784011954, i15, -1, "com.expedia.cars.detail.DetailsScreen.<anonymous> (CarDetailScreen.kt:259)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7347j = C1998d1.m7347j(C2043r1.m7573h(companion, 0.0f, 1, null), padding);
            DetailViewState detailViewState = this.$state;
            boolean z14 = this.$shouldUsePrepareCheckoutMutation;
            ScrollState scrollState = this.$scrollState;
            final InterfaceC84103o0 interfaceC84103o0 = this.$coroutineScope;
            final C2770l c2770l = this.$scaffoldState;
            final Function1<CarDetailEvents, Unit> function12 = this.$action;
            Function1<String, Unit> function13 = this.$onNavigate;
            Function1<CarsInteraction, Unit> function14 = this.$interaction;
            UISPrimePageIdentity uISPrimePageIdentity = this.$pageIdentity;
            CarsKeyRentalPolicy carsKeyRentalPolicy = this.$carsKeyRentalPolicy;
            boolean z15 = this.$showReassurance;
            CarsMapOnPdp carsMapOnPdp = this.$showMapsOnPdp;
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
            interfaceC3048a.mo12271u(445638514);
            if (detailViewState.isLoading()) {
                CISLoadingScreenKt.CISLoadingScreen(interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            DetailError detailError = detailViewState.getDetailError();
            interfaceC3048a.mo12271u(445642230);
            if (detailError == null) {
                interfaceC3048a2 = interfaceC3048a;
                function1 = function13;
            } else {
                interfaceC3048a.mo12271u(740330267);
                boolean zMo12268t = interfaceC3048a.mo12268t(function12);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.cars.detail.j0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CarDetailScreenKt.C137265.invoke$lambda$5$lambda$2$lambda$1$lambda$0(function12, (CarDetailEvents) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                Function1 function15 = (Function1) objMo12199O;
                interfaceC3048a.mo12262r();
                function1 = function13;
                interfaceC3048a2 = interfaceC3048a;
                DetailErrorComponentKt.DetailErrorComponent(detailError, null, function15, interfaceC3048a2, 0, 2);
            }
            interfaceC3048a2.mo12262r();
            CarDetails carDetails = detailViewState.getCarDetails();
            TripsSaveItemWrapper tripsSaveItemWrapper = carDetails != null ? carDetails.getTripsSaveItemWrapper() : null;
            interfaceC3048a2.mo12271u(445674137);
            boolean zMo12203Q = interfaceC3048a2.mo12203Q(interfaceC84103o0) | interfaceC3048a2.mo12268t(c2770l);
            Object objMo12199O2 = interfaceC3048a2.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.cars.detail.k0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarDetailScreenKt.C137265.invoke$lambda$5$lambda$4$lambda$3(interfaceC84103o0, c2770l, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O2);
            }
            interfaceC3048a2.mo12262r();
            InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
            CarDetailScreenKt.DetailsContent(z14, detailViewState, scrollState, (Function1) objMo12199O2, function12, function1, function14, tripsSaveItemWrapper, uISPrimePageIdentity, carsKeyRentalPolicy, z15, carsMapOnPdp, interfaceC3048a3, UISPrimePageIdentity.f272094d << 24, 0, 0);
            boolean showLoader = detailViewState.getShowLoader();
            interfaceC3048a3.mo12271u(445696046);
            if (showLoader) {
                SearchResultsScreenKt.ShowLoader(c2024l.mo7508d(companion, companion2.m12799b()), true, interfaceC3048a3, 48);
            } else if (showLoader) {
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a3.mo12262r();
            interfaceC3048a3.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: CarDetailScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.cars.detail.CarDetailScreenKt$observeDetailEffect$1", m123675f = "CarDetailScreen.kt", m123676l = {665}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.cars.detail.CarDetailScreenKt$observeDetailEffect$1 */
    public static final class C137271 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CarDetailViewEffect $effect;
        final /* synthetic */ C2749h3 $snackBarHostState;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C137271(C2749h3 c2749h3, CarDetailViewEffect carDetailViewEffect, Continuation<? super C137271> continuation) {
            super(2, continuation);
            this.$snackBarHostState = c2749h3;
            this.$effect = carDetailViewEffect;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C137271(this.$snackBarHostState, this.$effect, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2749h3 c2749h3 = this.$snackBarHostState;
                String message = ((CarDetailViewEffect.ExtrasErrorToast) this.$effect).getMessage();
                this.label = 1;
                if (C2749h3.m10859e(c2749h3, message, null, null, this, 6, null) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C137271) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void CarDetailScreen(com.expedia.cars.detail.CarDetailViewModel r20, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r21, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r22, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function3<? super java.lang.String, ? super java.lang.Boolean, ? super java.lang.Boolean, kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 698
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.detail.CarDetailScreenKt.CarDetailScreen(com.expedia.cars.detail.CarDetailViewModel, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DetailViewState CarDetailScreen$lambda$0(InterfaceC53426d3<DetailViewState> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarDetailScreen$lambda$7(CarDetailViewModel carDetailViewModel, Function1 function1, Function0 function0, Function3 function3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        CarDetailScreen(carDetailViewModel, function1, function0, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x05b2  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x05bd  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x05c3  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x05cc  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x05d1  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x062f  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0634  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x063e  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0675  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x067a  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0684  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x06bb  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x06c0  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x06ca  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0701  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0706  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x0710  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x0765  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0780  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x078c  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0791  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x079a  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x079c  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x07ad  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x07b2  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x07bc  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x07cc  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x07d1  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x07db  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x0838  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x083d  */
    /* JADX WARN: Removed duplicated region for block: B:456:0x0847  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x0856  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x085b  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x0864  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x0867  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x08ab  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x08b2  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x08be  */
    /* JADX WARN: Removed duplicated region for block: B:508:0x092e  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x0933  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x093d  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x0968  */
    /* JADX WARN: Removed duplicated region for block: B:554:0x0a2e  */
    /* JADX WARN: Removed duplicated region for block: B:557:0x0a41  */
    /* JADX WARN: Removed duplicated region for block: B:558:0x0a51  */
    /* JADX WARN: Removed duplicated region for block: B:596:0x0b67  */
    /* JADX WARN: Removed duplicated region for block: B:599:0x0b73  */
    /* JADX WARN: Removed duplicated region for block: B:600:0x0b77  */
    /* JADX WARN: Removed duplicated region for block: B:605:0x0ba4  */
    /* JADX WARN: Removed duplicated region for block: B:609:0x0bc6  */
    /* JADX WARN: Removed duplicated region for block: B:612:0x0bf4  */
    /* JADX WARN: Removed duplicated region for block: B:613:0x0bf9  */
    /* JADX WARN: Removed duplicated region for block: B:616:0x0c03  */
    /* JADX WARN: Removed duplicated region for block: B:617:0x0c05  */
    /* JADX WARN: Removed duplicated region for block: B:620:0x0c43  */
    /* JADX WARN: Removed duplicated region for block: B:621:0x0c49  */
    /* JADX WARN: Removed duplicated region for block: B:625:0x0c54  */
    /* JADX WARN: Removed duplicated region for block: B:636:0x0c93  */
    /* JADX WARN: Removed duplicated region for block: B:640:0x0ca3  */
    /* JADX WARN: Removed duplicated region for block: B:642:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0111 A[PHI: r22
  0x0111: PHI (r22v12 int) = (r22v0 int), (r22v6 int), (r22v7 int) binds: [B:85:0x010f, B:95:0x012c, B:94:0x0129] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0135  */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r8v101 */
    /* JADX WARN: Type inference failed for: r8v78 */
    /* JADX WARN: Type inference failed for: r8v79, types: [androidx.compose.ui.Modifier] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void DetailsContent(final boolean r43, @org.jetbrains.annotations.NotNull final com.expedia.cars.detail.DetailViewState r44, @org.jetbrains.annotations.NotNull final androidx.compose.foundation.ScrollState r45, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r46, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super com.expedia.cars.detail.CarDetailEvents, kotlin.Unit> r47, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r48, kotlin.jvm.functions.Function1<? super com.expedia.cars.common.CarsInteraction, kotlin.Unit> r49, final com.expedia.cars.data.details.TripsSaveItemWrapper r50, s72.UISPrimePageIdentity r51, @org.jetbrains.annotations.NotNull final com.expedia.cars.utils.CarsKeyRentalPolicy r52, boolean r53, com.expedia.cars.utils.CarsMapOnPdp r54, androidx.compose.runtime.InterfaceC3048a r55, final int r56, final int r57, final int r58) {
        /*
            Method dump skipped, instructions count: 3270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.detail.CarDetailScreenKt.DetailsContent(boolean, com.expedia.cars.detail.DetailViewState, androidx.compose.foundation.ScrollState, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, com.expedia.cars.data.details.TripsSaveItemWrapper, s72.s, com.expedia.cars.utils.CarsKeyRentalPolicy, boolean, com.expedia.cars.utils.CarsMapOnPdp, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailsContent$lambda$19$lambda$18(CarsInteraction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailsContent$lambda$90$lambda$24$lambda$23$lambda$22(Function1 function1, CarDetailEvents handleAction) {
        Intrinsics.checkNotNullParameter(handleAction, "handleAction");
        function1.invoke(handleAction);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailsContent$lambda$90$lambda$27$lambda$26$lambda$25(Function1 function1, CarDetailEvents handleAction) {
        Intrinsics.checkNotNullParameter(handleAction, "handleAction");
        function1.invoke(handleAction);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailsContent$lambda$90$lambda$29$lambda$28(Function1 function1, CarAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        function1.invoke(new CarDetailEvents.HandleAction(DataMapperUtilityKt.toAction(action), null, 2, null));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailsContent$lambda$90$lambda$32$lambda$31$lambda$30(Function1 function1, CarDetailEvents event) {
        Intrinsics.checkNotNullParameter(event, "event");
        function1.invoke(event);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailsContent$lambda$90$lambda$36$lambda$35$lambda$34$lambda$33(Function1 function1, CarDetailEvents carDetailEvent) {
        Intrinsics.checkNotNullParameter(carDetailEvent, "carDetailEvent");
        function1.invoke(carDetailEvent);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailsContent$lambda$90$lambda$38$lambda$37(Function1 function1, OneKeyEvents event) {
        Intrinsics.checkNotNullParameter(event, "event");
        function1.invoke(new CarDetailEvents.OneKey(event));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailsContent$lambda$90$lambda$43$lambda$42$lambda$41(ReviewsSummary reviewsSummary, Function1 function1, DetailViewState detailViewState, Function1 function12) {
        Action action;
        CarAnalytics analytics;
        CarActionableItem dialogTrigger = reviewsSummary.getDialogTrigger();
        if (dialogTrigger != null && (action = dialogTrigger.getAction()) != null && (analytics = action.getAnalytics()) != null) {
            function12.invoke(new CarDetailEvents.SendAnalytics(analytics));
        }
        Screen.CustomerRecommendation customerRecommendation = Screen.CustomerRecommendation.INSTANCE;
        ReviewsSummary reviewsSummary2 = detailViewState.getCarDetails().getReviewsSummary();
        reviewsSummary2.setReferrer(detailViewState.getUrl());
        Unit unit = Unit.f159932a;
        function1.invoke(customerRecommendation.createRoute(StringExtensionsKt.encode(GsonExtensionsKt.toJsonString(reviewsSummary2))));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailsContent$lambda$90$lambda$46$lambda$45$lambda$44(Function1 function1, CarDetailEvents handleAction) {
        Intrinsics.checkNotNullParameter(handleAction, "handleAction");
        function1.invoke(handleAction);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailsContent$lambda$90$lambda$49$lambda$48$lambda$47(Function1 function1, CarDetailEvents handleAction) {
        Intrinsics.checkNotNullParameter(handleAction, "handleAction");
        function1.invoke(handleAction);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailsContent$lambda$90$lambda$52$lambda$51$lambda$50(Function1 function1, CarDetailEvents handleAction) {
        Intrinsics.checkNotNullParameter(handleAction, "handleAction");
        function1.invoke(handleAction);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailsContent$lambda$90$lambda$55$lambda$54$lambda$53(Function1 function1, CarDetailEvents action) {
        Intrinsics.checkNotNullParameter(action, "action");
        function1.invoke(action);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailsContent$lambda$90$lambda$61$lambda$60$lambda$59(Function1 function1, RentalProtectionCard rentalProtectionCard) {
        Intrinsics.checkNotNullParameter(rentalProtectionCard, "rentalProtectionCard");
        CarAnalytics analytics = rentalProtectionCard.getSeeDetailsAction().getAction().getAnalytics();
        if (analytics != null) {
            function1.invoke(new CarDetailEvents.SendAnalytics(analytics));
        }
        function1.invoke(new CarDetailEvents.ShowRentalProtectionInfo(true, rentalProtectionCard.getDialog()));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailsContent$lambda$90$lambda$66$lambda$65$lambda$64(Function1 function1, CarDetailEvents action) {
        Intrinsics.checkNotNullParameter(action, "action");
        function1.invoke(action);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailsContent$lambda$90$lambda$69$lambda$68$lambda$67(Function1 function1, CarDetailEvents handleAction) {
        Intrinsics.checkNotNullParameter(handleAction, "handleAction");
        function1.invoke(handleAction);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailsContent$lambda$90$lambda$75$lambda$72$lambda$71(Function1 function1, CarAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        function1.invoke(new CarDetailEvents.HandleAction(DataMapperUtilityKt.toAction(action), Boolean.TRUE));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailsContent$lambda$90$lambda$75$lambda$74$lambda$73(Function1 function1, OneKeyEvents action) {
        Intrinsics.checkNotNullParameter(action, "action");
        function1.invoke(new CarDetailEvents.OneKey(action));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailsContent$lambda$90$lambda$83$lambda$78$lambda$77(CarDetails carDetails, Function1 function1, Function1 function12) {
        CarActionableItem priceDetailsButton;
        Action action;
        CarAnalytics analytics;
        PriceDetails priceDetails = carDetails.getPriceDetails();
        if (priceDetails != null && (priceDetailsButton = priceDetails.getPriceDetailsButton()) != null && (action = priceDetailsButton.getAction()) != null && (analytics = action.getAnalytics()) != null) {
            function12.invoke(new CarDetailEvents.SendAnalytics(analytics));
        }
        function1.invoke(Screen.PriceDetails.INSTANCE.createRoute(StringExtensionsKt.encode(GsonExtensionsKt.toJsonString(carDetails))));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailsContent$lambda$90$lambda$83$lambda$80$lambda$79(Function1 function1, CarDetailEvents handleAction) {
        Intrinsics.checkNotNullParameter(handleAction, "handleAction");
        function1.invoke(handleAction);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailsContent$lambda$90$lambda$83$lambda$82$lambda$81(Function1 function1, boolean z14) {
        function1.invoke(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailsContent$lambda$90$lambda$89$lambda$88$lambda$87$lambda$86(Function1 function1, ShareFeedbackAction shareFeedbackAction) {
        Intrinsics.checkNotNullParameter(shareFeedbackAction, "shareFeedbackAction");
        Action action = shareFeedbackAction.getButton().getAction();
        Url url = shareFeedbackAction.getButton().getUrl();
        function1.invoke(new CarDetailEvents.HandleAction(action, url != null ? url.getValue() : null));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailsContent$lambda$91(boolean z14, DetailViewState detailViewState, ScrollState scrollState, Function1 function1, Function1 function12, Function1 function13, Function1 function14, TripsSaveItemWrapper tripsSaveItemWrapper, UISPrimePageIdentity uISPrimePageIdentity, CarsKeyRentalPolicy carsKeyRentalPolicy, boolean z15, CarsMapOnPdp carsMapOnPdp, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        DetailsContent(z14, detailViewState, scrollState, function1, function12, function13, function14, tripsSaveItemWrapper, uISPrimePageIdentity, carsKeyRentalPolicy, z15, carsMapOnPdp, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:200:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x014a A[PHI: r26
  0x014a: PHI (r26v23 int) = (r26v4 int), (r26v10 int), (r26v11 int) binds: [B:96:0x0148, B:106:0x0165, B:105:0x0162] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x014d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void DetailsScreen(final boolean r41, @org.jetbrains.annotations.NotNull final com.expedia.cars.detail.DetailViewState r42, @org.jetbrains.annotations.NotNull final aw3.InterfaceC5604i<? extends com.expedia.cars.detail.CarDetailViewEffect> r43, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super com.expedia.cars.detail.CarDetailEvents, kotlin.Unit> r44, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r45, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r46, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function3<? super java.lang.String, ? super java.lang.Boolean, ? super java.lang.Boolean, kotlin.Unit> r47, kotlin.jvm.functions.Function1<? super com.expedia.cars.common.CarsInteraction, kotlin.Unit> r48, final boolean r49, s72.UISPrimePageIdentity r50, @org.jetbrains.annotations.NotNull final com.expedia.cars.utils.CarsKeyRentalPolicy r51, boolean r52, com.expedia.cars.utils.CarsMapOnPdp r53, androidx.compose.runtime.InterfaceC3048a r54, final int r55, final int r56, final int r57) {
        /*
            Method dump skipped, instructions count: 974
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.detail.CarDetailScreenKt.DetailsScreen(boolean, com.expedia.cars.detail.DetailViewState, aw3.i, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function1, boolean, s72.s, com.expedia.cars.utils.CarsKeyRentalPolicy, boolean, com.expedia.cars.utils.CarsMapOnPdp, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailsScreen$lambda$11(boolean z14, DetailViewState detailViewState, InterfaceC5604i interfaceC5604i, Function1 function1, Function1 function12, Function0 function0, Function3 function3, Function1 function13, boolean z15, UISPrimePageIdentity uISPrimePageIdentity, CarsKeyRentalPolicy carsKeyRentalPolicy, boolean z16, CarsMapOnPdp carsMapOnPdp, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        DetailsScreen(z14, detailViewState, interfaceC5604i, function1, function12, function0, function3, function13, z15, uISPrimePageIdentity, carsKeyRentalPolicy, z16, carsMapOnPdp, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailsScreen$lambda$9$lambda$8(CarsInteraction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    private static final void HandleErrorDialogue(final Context context, final Function1<? super CarDetailEvents, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(23419936);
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
                C3049b.m12472S(23419936, i15, -1, "com.expedia.cars.detail.HandleErrorDialogue (CarDetailScreen.kt:347)");
            }
            DialogFactory.Companion companion = DialogFactory.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(1087211268);
            boolean z14 = (i15 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.cars.detail.t
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CarDetailScreenKt.HandleErrorDialogue$lambda$16$lambda$15(function1);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.detail.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CarDetailScreenKt.HandleErrorDialogue$lambda$17(context, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HandleErrorDialogue$lambda$16$lambda$15(Function1 function1) {
        function1.invoke(new CarDetailEvents.HideErrorDialogue(false, 1, null));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HandleErrorDialogue$lambda$17(Context context, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        HandleErrorDialogue(context, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleNoInternetDialogue(final DetailViewState detailViewState, Context context, final Function1<? super CarDetailEvents, Unit> function1) throws Resources.NotFoundException {
        DialogFactory.INSTANCE.showNoInternetRetryDialog(context, new Function0() { // from class: com.expedia.cars.detail.p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CarDetailScreenKt.handleNoInternetDialogue$lambda$13(function1, detailViewState);
            }
        }, new Function0() { // from class: com.expedia.cars.detail.q
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CarDetailScreenKt.handleNoInternetDialogue$lambda$14(function1);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleNoInternetDialogue$lambda$13(Function1 function1, DetailViewState detailViewState) {
        function1.invoke(new CarDetailEvents.HideNoInternetDialogue(false, 1, null));
        CarDetails carDetails = detailViewState.getCarDetails();
        if (carDetails != null) {
            function1.invoke(new CarDetailEvents.FirePrepareCheckoutMutation(detailViewState.getCarDetails().getCarOfferToken(), carDetails.getPriceSummary(), detailViewState.getCarDetails().getReserveAction()));
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleNoInternetDialogue$lambda$14(Function1 function1) {
        function1.invoke(new CarDetailEvents.HideNoInternetDialogue(false, 1, null));
        return Unit.f159932a;
    }

    public static final void observeDetailEffect(@NotNull CarDetailViewEffect effect, @NotNull Function1<? super String, Unit> onNavigate, @NotNull C2749h3 snackBarHostState, @NotNull InterfaceC84103o0 coroutineScope, @NotNull Function1<? super CarDetailEvents, Unit> action, @NotNull Function3<? super String, ? super Boolean, ? super Boolean, Unit> openWeb) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(onNavigate, "onNavigate");
        Intrinsics.checkNotNullParameter(snackBarHostState, "snackBarHostState");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(openWeb, "openWeb");
        Log.m40551d(effect + " " + onNavigate + " " + snackBarHostState + " " + coroutineScope + " " + action + " " + openWeb);
        if (effect instanceof CarDetailViewEffect.OpenWeb) {
            CarDetailViewEffect.OpenWeb openWeb2 = (CarDetailViewEffect.OpenWeb) effect;
            openWeb.invoke(openWeb2.getUrl(), Boolean.valueOf(openWeb2.getClearStack()), Boolean.valueOf(openWeb2.getHasError()));
        } else if (effect instanceof CarDetailViewEffect.ExtrasErrorToast) {
            C84086k.m264625d(coroutineScope, null, null, new C137271(snackBarHostState, effect, null), 3, null);
        } else {
            if (!(effect instanceof CarDetailViewEffect.Navigate)) {
                throw new NoWhenBranchMatchedException();
            }
            onNavigate.invoke(Screen.CarMapsOnPdp.INSTANCE.createRoute(StringExtensionsKt.encode(GsonExtensionsKt.toJsonString(((CarDetailViewEffect.Navigate) effect).getArgs()))));
        }
    }
}
