package com.expedia.cars.recommendation;

import android.content.res.Resources;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.C13193R;
import com.expedia.cars.analytics.CarsTracking;
import com.expedia.cars.common.FlowWithLifecycleKt;
import com.expedia.cars.components.ToolBarKt;
import com.expedia.cars.components.mockData.MockCustomerRecommendation;
import com.expedia.cars.data.details.Action;
import com.expedia.cars.data.details.CarActionableItem;
import com.expedia.cars.data.details.CarReviewDialogContent;
import com.expedia.cars.data.details.Icon;
import com.expedia.cars.data.details.ReviewBreakdown;
import com.expedia.cars.data.details.ReviewsSummary;
import com.expedia.cars.data.details.Url;
import com.expedia.cars.jacoco.NoTestCoverageGenerated;
import com.expedia.cars.recommendation.CustomerRecommendationScreenKt;
import com.expedia.cars.recommendation.CustomerRecommendationViewEffect;
import com.expedia.cars.recommendation.CustomerRecommendationViewEvent;
import com.expedia.cars.shared.SharedDetailViewState;
import com.expedia.cars.utils.CustomerRecommendationTestingTags;
import com.expedia.cars.utils.ResourceExtensionsKt;
import com.expedia.productdetails.template.ProductDetailsComponentIdKt;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18441l0;
import com.expediagroup.egds.components.core.composables.C18454s;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import nd3.EnumC54971t;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tl.CarAnalytics;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: CustomerRecommendationScreen.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aC\u0010\n\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a~\u0010\n\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e27\u0010\u0015\u001a3\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00060\u00102\u0006\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\n\u0010\u001a\u001a+\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001b2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001d\u0010\"\u001a\u00020\u00062\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0007¢\u0006\u0004\b\"\u0010#\u001a+\u0010&\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0002¢\u0006\u0004\b&\u0010'\u001a\u000f\u0010(\u001a\u00020\u0006H\u0007¢\u0006\u0004\b(\u0010)¨\u0006,²\u0006\f\u0010\r\u001a\u00020\f8\nX\u008a\u0084\u0002²\u0006\u000e\u0010+\u001a\u00020*8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcom/expedia/cars/data/details/ReviewsSummary;", "reviewSummary", "Lcom/expedia/cars/recommendation/CustomerRecommendationViewModel;", "viewModel", "Lkotlin/Function1;", "", "", "openWeb", "Lkotlin/Function0;", "onBackPressed", "CustomerRecommendationScreen", "(Lcom/expedia/cars/data/details/ReviewsSummary;Lcom/expedia/cars/recommendation/CustomerRecommendationViewModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lcom/expedia/cars/shared/SharedDetailViewState;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function4;", "Ltl/j;", "Lkotlin/ParameterName;", "name", "analytics", "onSubmit", "Lcom/expedia/cars/analytics/CarsTracking;", "tracking", "Lcom/expedia/cars/recommendation/CustomerRecommendationViewEvent;", "action", "(Lcom/expedia/cars/data/details/ReviewsSummary;Lcom/expedia/cars/shared/SharedDetailViewState;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function4;Lcom/expedia/cars/analytics/CarsTracking;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lcom/expedia/cars/data/details/CarReviewDialogContent;", "dialogContent", "RecommendationHeader", "(Lcom/expedia/cars/data/details/CarReviewDialogContent;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "Lcom/expedia/cars/data/details/ReviewBreakdown;", ProductDetailsComponentIdKt.REVIEWS_TEMPLATE_ID, "ReviewBreakdown", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/cars/recommendation/CustomerRecommendationViewEffect;", "effect", "observeDetailEffect", "(Lcom/expedia/cars/recommendation/CustomerRecommendationViewEffect;Lkotlin/jvm/functions/Function1;)V", "CustomerRecommendationPreview", "(Landroidx/compose/runtime/a;I)V", "", "expanded", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CustomerRecommendationScreenKt {

    /* compiled from: CustomerRecommendationScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.cars.recommendation.CustomerRecommendationScreenKt$CustomerRecommendationScreen$2 */
    public static final class C138972 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ InterfaceC84103o0 $coroutineScope;
        final /* synthetic */ Function0<Unit> $onBackPressed;
        final /* synthetic */ ReviewsSummary $reviewSummary;
        final /* synthetic */ CustomerRecommendationViewModel $viewModel;

        public C138972(ReviewsSummary reviewsSummary, InterfaceC84103o0 interfaceC84103o0, CustomerRecommendationViewModel customerRecommendationViewModel, Function0<Unit> function0) {
            this.$reviewSummary = reviewsSummary;
            this.$coroutineScope = interfaceC84103o0;
            this.$viewModel = customerRecommendationViewModel;
            this.$onBackPressed = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(InterfaceC84103o0 interfaceC84103o0, Function0 function0, CustomerRecommendationViewModel customerRecommendationViewModel) {
            C84086k.m264625d(interfaceC84103o0, null, null, new C13898x2fd2e3d0(customerRecommendationViewModel, null), 3, null);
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
                C3049b.m12472S(1805585845, i14, -1, "com.expedia.cars.recommendation.CustomerRecommendationScreen.<anonymous> (CustomerRecommendationScreen.kt:74)");
            }
            String title = this.$reviewSummary.getTitle();
            String strM223057b = C71330i.m223057b(C13193R.string.car_accessibility_cont_desc_cr_back_button, interfaceC3048a, 0);
            EnumC54971t enumC54971t = EnumC54971t.f217476f;
            interfaceC3048a.mo12271u(-34142533);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$coroutineScope) | interfaceC3048a.mo12203Q(this.$viewModel) | interfaceC3048a.mo12268t(this.$onBackPressed);
            final InterfaceC84103o0 interfaceC84103o0 = this.$coroutineScope;
            final Function0<Unit> function0 = this.$onBackPressed;
            final CustomerRecommendationViewModel customerRecommendationViewModel = this.$viewModel;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.cars.recommendation.o
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CustomerRecommendationScreenKt.C138972.invoke$lambda$1$lambda$0(interfaceC84103o0, function0, customerRecommendationViewModel);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            ToolBarKt.ToolbarComponent(null, title, enumC54971t, strM223057b, (Function0) objMo12199O, interfaceC3048a, 384, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: CustomerRecommendationScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.cars.recommendation.CustomerRecommendationScreenKt$CustomerRecommendationScreen$3 */
    public static final class C138993 implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ ReviewsSummary $reviewSummary;
        final /* synthetic */ CustomerRecommendationViewModel $viewModel;

        public C138993(CustomerRecommendationViewModel customerRecommendationViewModel, ReviewsSummary reviewsSummary) {
            this.$viewModel = customerRecommendationViewModel;
            this.$reviewSummary = reviewsSummary;
        }

        private static final SharedDetailViewState invoke$lambda$0(InterfaceC53426d3<SharedDetailViewState> interfaceC53426d3) {
            return interfaceC53426d3.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(CustomerRecommendationViewModel customerRecommendationViewModel, String url, String feedback, String str, CarAnalytics carAnalytics) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(feedback, "feedback");
            customerRecommendationViewModel.submitFeedback(url, feedback, str, carAnalytics);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC2006f1 padding, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(padding, "padding");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(padding) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(520898990, i14, -1, "com.expedia.cars.recommendation.CustomerRecommendationScreen.<anonymous> (CustomerRecommendationScreen.kt:93)");
            }
            SharedDetailViewState sharedDetailViewStateInvoke$lambda$0 = invoke$lambda$0(FlowWithLifecycleKt.rememberStateWithLifecycle(this.$viewModel.getState(), null, null, interfaceC3048a, 0, 6));
            CarsTracking carsTracking = this.$viewModel.getCarsTracking();
            Modifier modifierM7347j = C1998d1.m7347j(Modifier.INSTANCE, padding);
            Function1<CustomerRecommendationViewEvent, Unit> action = this.$viewModel.getAction();
            ReviewsSummary reviewsSummary = this.$reviewSummary;
            interfaceC3048a.mo12271u(-34120449);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$viewModel);
            final CustomerRecommendationViewModel customerRecommendationViewModel = this.$viewModel;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function4() { // from class: com.expedia.cars.recommendation.p
                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        return CustomerRecommendationScreenKt.C138993.invoke$lambda$2$lambda$1(customerRecommendationViewModel, (String) obj, (String) obj2, (String) obj3, (CarAnalytics) obj4);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            CustomerRecommendationScreenKt.CustomerRecommendationScreen(reviewsSummary, sharedDetailViewStateInvoke$lambda$0, modifierM7347j, (Function4) objMo12199O, carsTracking, action, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    @NoTestCoverageGenerated
    public static final void CustomerRecommendationPreview(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1565459847);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1565459847, i14, -1, "com.expedia.cars.recommendation.CustomerRecommendationPreview (CustomerRecommendationScreen.kt:259)");
            }
            ReviewsSummary reviewsSummaryReviewSummary$default = MockCustomerRecommendation.reviewSummary$default(MockCustomerRecommendation.INSTANCE, false, 1, null);
            interfaceC3048aMo12172C.mo12271u(-2057341594);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.recommendation.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CustomerRecommendationScreenKt.CustomerRecommendationPreview$lambda$30$lambda$29((String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function1 function1 = (Function1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-2057342298);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.cars.recommendation.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.f159932a;
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            CustomerRecommendationScreen(reviewsSummaryReviewSummary$default, null, function1, (Function0) objMo12199O2, interfaceC3048aMo12172C, 3456, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.recommendation.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CustomerRecommendationScreenKt.CustomerRecommendationPreview$lambda$33(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CustomerRecommendationPreview$lambda$30$lambda$29(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CustomerRecommendationPreview$lambda$33(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        CustomerRecommendationPreview(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void CustomerRecommendationScreen(@org.jetbrains.annotations.NotNull final com.expedia.cars.data.details.ReviewsSummary r33, com.expedia.cars.recommendation.CustomerRecommendationViewModel r34, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r35, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r36, androidx.compose.runtime.InterfaceC3048a r37, final int r38, final int r39) {
        /*
            Method dump skipped, instructions count: 477
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.recommendation.CustomerRecommendationScreenKt.CustomerRecommendationScreen(com.expedia.cars.data.details.ReviewsSummary, com.expedia.cars.recommendation.CustomerRecommendationViewModel, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CustomerRecommendationScreen$lambda$1(ReviewsSummary reviewsSummary, CustomerRecommendationViewModel customerRecommendationViewModel, Function1 function1, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        CustomerRecommendationScreen(reviewsSummary, customerRecommendationViewModel, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: CustomerRecommendationScreen$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9 */
    public static final Unit m42751x306478d7(ReviewsSummary reviewsSummary, Function4 function4, String feedback) {
        String value;
        Intrinsics.checkNotNullParameter(feedback, "feedback");
        Url url = reviewsSummary.getDialogContent().getUserFeedback().getSubmit().getUrl();
        if (url != null && (value = url.getValue()) != null) {
            function4.invoke(value, feedback, reviewsSummary.getReferrer(), reviewsSummary.getDialogContent().getUserFeedback().getSubmit().getAction().getAnalytics());
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: CustomerRecommendationScreen$lambda$13$lambda$12$lambda$11$lambda$7$lambda$6 */
    public static final Unit m42752x7ace7c50(InterfaceC84103o0 interfaceC84103o0, ScrollState scrollState) {
        C84086k.m264625d(interfaceC84103o0, null, null, new C13900x9a69bef(scrollState, null), 3, null);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: CustomerRecommendationScreen$lambda$13$lambda$12$lambda$5$lambda$4 */
    public static final Unit m42753x69c13bd7(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CustomerRecommendationScreen$lambda$14(ReviewsSummary reviewsSummary, SharedDetailViewState sharedDetailViewState, Modifier modifier, Function4 function4, CarsTracking carsTracking, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        CustomerRecommendationScreen(reviewsSummary, sharedDetailViewState, modifier, function4, carsTracking, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CustomerRecommendationScreen$lambda$3$lambda$2(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    public static final void RecommendationHeader(@NotNull final CarReviewDialogContent dialogContent, @NotNull final Function1<? super CustomerRecommendationViewEvent, Unit> action, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(dialogContent, "dialogContent");
        Intrinsics.checkNotNullParameter(action, "action");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1742432186);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(dialogContent) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(action) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1742432186, i16, -1, "com.expedia.cars.recommendation.RecommendationHeader (CustomerRecommendationScreen.kt:167)");
            }
            String description = dialogContent.getDescription();
            AbstractC52073a.c cVar = new AbstractC52073a.c(null, null, 0, null, 15, null);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, CustomerRecommendationTestingTags.CUSTOMER_RECOMMENDATION_REVIEWS);
            int i17 = AbstractC52073a.c.f208127f;
            C18465v0.m46468a(description, cVar, modifierM15206a, 0, 0, null, interfaceC3048aMo12172C, (i17 << 3) | 384, 56);
            C18465v0.m46468a(dialogContent.getTotalRatings(), new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, i17 << 3, 60);
            if (dialogContent.getDisclaimerUrlAction() != null) {
                interfaceC3048aMo12172C.mo12271u(-2067299379);
                Modifier modifierM7350m = C1998d1.m7350m(companion, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 1, null);
                String text = dialogContent.getDisclaimerUrlAction().getText();
                EnumC72105i enumC72105i = EnumC72105i.f289076g;
                Icon icon = dialogContent.getDisclaimerUrlAction().getIcon();
                AbstractC72106j.d dVar = new AbstractC72106j.d(text, enumC72105i, false, false, ResourceExtensionsKt.toLocalResId(icon != null ? icon.getToken() : null, null, C18515R.drawable.icon__open_in_new, interfaceC3048aMo12172C, 0, 1), null, 44, null);
                interfaceC3048aMo12172C.mo12271u(1872991243);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(dialogContent) | ((i16 & 112) == 32);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: com.expedia.cars.recommendation.h
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CustomerRecommendationScreenKt.RecommendationHeader$lambda$16$lambda$15(action, dialogContent);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18409b0.m45711a(dVar, modifierM7350m, (Function0) objMo12199O, false, interfaceC3048aMo12172C, AbstractC72106j.d.f289106l, 8);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-2066492945);
                interfaceC3048aMo12172C.mo12271u(1873001493);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
                if (objMo12199O2 == companion2.m12453a()) {
                    objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
                interfaceC3048aMo12172C.mo12262r();
                final List<String> disclaimerTextList = dialogContent.getDisclaimerTextList();
                if (disclaimerTextList != null) {
                    Modifier modifierM15206a2 = C3519q2.m15206a(C1998d1.m7350m(companion, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 1, null), CustomerRecommendationTestingTags.CUSTOMER_RECOMMENDATION_LINK);
                    String disclaimerTitle = dialogContent.getDisclaimerTitle();
                    String disclaimerTitle2 = dialogContent.getDisclaimerTitle();
                    EnumC72105i enumC72105i2 = EnumC72105i.f289076g;
                    boolean zRecommendationHeader$lambda$18 = RecommendationHeader$lambda$18(interfaceC53449i1);
                    interfaceC3048aMo12172C.mo12271u(-1173238221);
                    boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(dialogContent) | ((i16 & 112) == 32);
                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q2 || objMo12199O3 == companion2.m12453a()) {
                        objMo12199O3 = new Function1() { // from class: com.expedia.cars.recommendation.i
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CustomerRecommendationScreenKt.RecommendationHeader$lambda$23$lambda$22$lambda$21(dialogContent, interfaceC53449i1, action, ((Boolean) obj).booleanValue());
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C18454s.m46351b(disclaimerTitle, disclaimerTitle2, enumC72105i2, modifierM15206a2, false, zRecommendationHeader$lambda$18, (Function1) objMo12199O3, C76975c.m241308e(-1333894273, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.recommendation.CustomerRecommendationScreenKt$RecommendationHeader$2$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                            invoke(interfaceC3048a2, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a2, int i18) {
                            if ((i18 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                                interfaceC3048a2.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(-1333894273, i18, -1, "com.expedia.cars.recommendation.RecommendationHeader.<anonymous>.<anonymous> (CustomerRecommendationScreen.kt:213)");
                            }
                            C18465v0.m46468a(CollectionsKt.m123302E0(disclaimerTextList, null, null, null, 0, null, null, 63, null), new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048a2, AbstractC52073a.c.f208127f << 3, 60);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 12583296, 16);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.recommendation.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CustomerRecommendationScreenKt.RecommendationHeader$lambda$24(dialogContent, action, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommendationHeader$lambda$16$lambda$15(Function1 function1, CarReviewDialogContent carReviewDialogContent) {
        Action action = carReviewDialogContent.getDisclaimerUrlAction().getAction();
        Url url = carReviewDialogContent.getDisclaimerUrlAction().getUrl();
        function1.invoke(new CustomerRecommendationViewEvent.HandleAction(action, url != null ? url.getValue() : null));
        return Unit.f159932a;
    }

    private static final boolean RecommendationHeader$lambda$18(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    private static final void RecommendationHeader$lambda$19(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommendationHeader$lambda$23$lambda$22$lambda$21(CarReviewDialogContent carReviewDialogContent, InterfaceC53449i1 interfaceC53449i1, Function1 function1, boolean z14) {
        RecommendationHeader$lambda$19(interfaceC53449i1, z14);
        CarActionableItem disclaimerTitleAction = carReviewDialogContent.getDisclaimerTitleAction();
        if (disclaimerTitleAction != null) {
            function1.invoke(new CustomerRecommendationViewEvent.SendAnalytics(disclaimerTitleAction.getAction().getAnalytics()));
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommendationHeader$lambda$24(CarReviewDialogContent carReviewDialogContent, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        RecommendationHeader(carReviewDialogContent, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void ReviewBreakdown(@NotNull final List<ReviewBreakdown> reviews, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(reviews, "reviews");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1442754401);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(reviews) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1442754401, i15, -1, "com.expedia.cars.recommendation.ReviewBreakdown (CustomerRecommendationScreen.kt:221)");
            }
            Iterator it = reviews.iterator();
            while (it.hasNext()) {
                ReviewBreakdown reviewBreakdown = (ReviewBreakdown) it.next();
                final String strM223058c = C71330i.m223058c(C13193R.string.car_accessibility_cont_desc_past_recommendation_template, new Object[]{Integer.valueOf(reviewBreakdown.getPercentage()), reviewBreakdown.getHeading()}, interfaceC3048aMo12172C, 0);
                String heading = reviewBreakdown.getHeading();
                AbstractC52073a.c cVar = new AbstractC52073a.c(EnumC52076d.f208150g, null, 0, null, 14, null);
                Modifier.Companion companion = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM7350m = C1998d1.m7350m(companion, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i16), 1, null);
                interfaceC3048aMo12172C.mo12271u(-1843270643);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(strM223058c);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.cars.recommendation.a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CustomerRecommendationScreenKt.ReviewBreakdown$lambda$27$lambda$26$lambda$25(strM223058c, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Iterator it4 = it;
                C18465v0.m46468a(heading, cVar, C77028m.m241498f(modifierM7350m, false, (Function1) objMo12199O, 1, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
                String description = reviewBreakdown.getDescription();
                String score = reviewBreakdown.getScore();
                if (score == null) {
                    score = reviewBreakdown.getPercentage() + "%";
                }
                C18441l0.m46064a(C3519q2.m15206a(companion, CustomerRecommendationTestingTags.CUSTOMER_RECOMMENDATION_REVIEW_BREAKDOWN), description, score, reviewBreakdown.getPercentage() / 100.0f, null, reviewBreakdown.getDescription() + strM223058c, interfaceC3048aMo12172C, 6, 16);
                C2049t1.m7612a(C2043r1.m7587v(companion, c18518c.m48152F5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
                it = it4;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.recommendation.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CustomerRecommendationScreenKt.ReviewBreakdown$lambda$28(reviews, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReviewBreakdown$lambda$27$lambda$26$lambda$25(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReviewBreakdown$lambda$28(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        ReviewBreakdown(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeDetailEffect(CustomerRecommendationViewEffect customerRecommendationViewEffect, Function1<? super String, Unit> function1) {
        if (!(customerRecommendationViewEffect instanceof CustomerRecommendationViewEffect.Navigate)) {
            throw new NoWhenBranchMatchedException();
        }
        function1.invoke(String.valueOf(((CustomerRecommendationViewEffect.Navigate) customerRecommendationViewEffect).getArgs()));
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void CustomerRecommendationScreen(@org.jetbrains.annotations.NotNull final com.expedia.cars.data.details.ReviewsSummary r33, @org.jetbrains.annotations.NotNull final com.expedia.cars.shared.SharedDetailViewState r34, androidx.compose.p019ui.Modifier r35, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function4<? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super tl.CarAnalytics, kotlin.Unit> r36, @org.jetbrains.annotations.NotNull final com.expedia.cars.analytics.CarsTracking r37, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super com.expedia.cars.recommendation.CustomerRecommendationViewEvent, kotlin.Unit> r38, androidx.compose.runtime.InterfaceC3048a r39, final int r40, final int r41) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 919
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.recommendation.CustomerRecommendationScreenKt.CustomerRecommendationScreen(com.expedia.cars.data.details.ReviewsSummary, com.expedia.cars.shared.SharedDetailViewState, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function4, com.expedia.cars.analytics.CarsTracking, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }
}
