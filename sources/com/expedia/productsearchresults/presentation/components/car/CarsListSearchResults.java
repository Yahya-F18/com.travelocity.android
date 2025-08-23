package com.expedia.productsearchresults.presentation.components.car;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd2.AbstractC7918j1;
import cd2.C7960t0;
import cd2.InterfaceC7947q;
import com.expedia.data.CountValue;
import com.expedia.data.UniversalSearchParams;
import com.expedia.productsearchresults.data.UniversalPropertiesInputStateKt;
import com.expedia.productsearchresults.presentation.ProductSearchResultsAction;
import com.expedia.productsearchresults.presentation.components.ProductEmptySearchResultsKt;
import com.expedia.productsearchresults.presentation.components.car.CarsListSearchResults;
import com.expedia.productsearchresults.template.ProductSearchResultsParams;
import com.expedia.productsearchresults.template.SearchResultsComponent;
import com.expedia.productsearchresults.template.SearchResultsComponentId;
import com.expedia.productsearchresults.utils.ProductSearchResultsIdentifiers;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import java.util.List;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.OneKeyLoyaltyBannerInput;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import rz2.C66903q;
import td2.LodgingPropertiesInputState;
import tz2.AbstractC74583o;
import vz2.AbstractC78634e;

/* compiled from: CarsListSearchResults.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0017¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/productsearchresults/presentation/components/car/CarsListSearchResults;", "Lcom/expedia/productsearchresults/template/SearchResultsComponent;", "<init>", "()V", "Landroidx/compose/ui/Modifier;", "modifier", "Lcom/expedia/productsearchresults/template/ProductSearchResultsParams;", "stateParams", "", "choreographyEnabled", "Lkotlin/Function1;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction;", "", "onAction", "ComponentView", "(Landroidx/compose/ui/Modifier;Lcom/expedia/productsearchresults/template/ProductSearchResultsParams;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/productsearchresults/template/SearchResultsComponentId;", "getIdentifier", "()Lcom/expedia/productsearchresults/template/SearchResultsComponentId;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "isEnabled", "()Z", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class CarsListSearchResults extends SearchResultsComponent {
    public static final int $stable = 0;

    /* compiled from: CarsListSearchResults.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.productsearchresults.presentation.components.car.CarsListSearchResults$ComponentView$1 */
    public static final class C174521 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Modifier $modifier;
        final /* synthetic */ Function1<ProductSearchResultsAction, Unit> $onAction;
        final /* synthetic */ InterfaceC53449i1<LodgingPropertiesInputState> $resultInputParamsState;
        final /* synthetic */ ProductSearchResultsParams $stateParams;

        /* JADX WARN: Multi-variable type inference failed */
        public C174521(ProductSearchResultsParams productSearchResultsParams, Function1<? super ProductSearchResultsAction, Unit> function1, Modifier modifier, InterfaceC53449i1<LodgingPropertiesInputState> interfaceC53449i1) {
            this.$stateParams = productSearchResultsParams;
            this.$onAction = function1;
            this.$modifier = modifier;
            this.$resultInputParamsState = interfaceC53449i1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function1 function1) {
            function1.invoke(ProductSearchResultsAction.NavigateBack.INSTANCE);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(Function1 function1, AbstractC7918j1 interaction) {
            Intrinsics.checkNotNullParameter(interaction, "interaction");
            if (interaction instanceof AbstractC7918j1.l) {
                AbstractC7918j1.l lVar = (AbstractC7918j1.l) interaction;
                function1.invoke(new ProductSearchResultsAction.ErrorEvent(lVar.getThrowable(), lVar.m32503a()));
            } else if (interaction instanceof AbstractC7918j1.m) {
                function1.invoke(new ProductSearchResultsAction.CollapsePlayback(false));
            } else if (interaction instanceof AbstractC7918j1.k0) {
                function1.invoke(new ProductSearchResultsAction.SaveTripLoading(((AbstractC7918j1.k0) interaction).getIsLoading()));
            } else if (interaction instanceof AbstractC7918j1.l0) {
                function1.invoke(new ProductSearchResultsAction.SaveTripResponse(((AbstractC7918j1.l0) interaction).getTripsViewData()));
            } else {
                function1.invoke(new ProductSearchResultsAction.ProductSearchAction(interaction));
            }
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
                C3049b.m12472S(471961813, i14, -1, "com.expedia.productsearchresults.presentation.components.car.CarsListSearchResults.ComponentView.<anonymous> (CarsListSearchResults.kt:52)");
            }
            if (this.$stateParams.getPropertiesState().getValue().isEmptySearchResults()) {
                interfaceC3048a.mo12271u(-1089922628);
                interfaceC3048a.mo12271u(519031667);
                boolean zMo12268t = interfaceC3048a.mo12268t(this.$onAction);
                final Function1<ProductSearchResultsAction, Unit> function1 = this.$onAction;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: com.expedia.productsearchresults.presentation.components.car.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CarsListSearchResults.C174521.invoke$lambda$1$lambda$0(function1);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                ProductEmptySearchResultsKt.EmptyResultsScreen((Function0) objMo12199O, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1089757088);
                Modifier modifierM15206a = C3519q2.m15206a(this.$modifier, ProductSearchResultsIdentifiers.TEST_TAG_PROPERTY_LISTING);
                InterfaceC7947q universalShopConfig = CarsListSearchResultsKt.getUniversalShopConfig(this.$stateParams.isOneKeyActive());
                OneKeyLoyaltyBannerInput oneKeyInputConfig = this.$stateParams.getOneKeyInputConfig();
                InterfaceC53449i1<LodgingPropertiesInputState> interfaceC53449i1 = this.$resultInputParamsState;
                interfaceC3048a.mo12271u(519048025);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(this.$onAction);
                final Function1<ProductSearchResultsAction, Unit> function12 = this.$onAction;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: com.expedia.productsearchresults.presentation.components.car.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CarsListSearchResults.C174521.invoke$lambda$3$lambda$2(function12, (AbstractC7918j1) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C7960t0.m32753y(modifierM15206a, null, interfaceC53449i1, null, null, null, null, false, oneKeyInputConfig, universalShopConfig, (Function1) objMo12199O2, null, null, null, null, null, null, null, interfaceC3048a, 0, 0, 260346);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    @Override // com.expedia.productsearchresults.template.SearchResultsComponent
    public void ComponentView(@NotNull Modifier modifier, @NotNull ProductSearchResultsParams stateParams, boolean z14, @NotNull Function1<? super ProductSearchResultsAction, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(stateParams, "stateParams");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(-56497131);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-56497131, i14, -1, "com.expedia.productsearchresults.presentation.components.car.CarsListSearchResults.ComponentView (CarsListSearchResults.kt:35)");
        }
        UniversalSearchParams searchParams = stateParams.getSearchParamsState().getValue().getSearchParams();
        List<CountValue> paginationParams = stateParams.getSearchParamsState().getValue().getPaginationParams();
        AbstractC78634e batching = stateParams.getSearchParamsState().getValue().getBatching();
        interfaceC3048a.mo12271u(-963933346);
        boolean zMo12268t = interfaceC3048a.mo12268t(searchParams) | interfaceC3048a.mo12268t(paginationParams) | interfaceC3048a.mo12268t(batching);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = C53513x2.m167685f(UniversalPropertiesInputStateKt.getLodgingPropertiesInputState(searchParams, paginationParams, batching), null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C53482q.m167585a(C66903q.m209716O().m167645d(Boolean.valueOf(((AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M())).resolveExperiment("APP_SHELL_LODGING_SRP").isVariant1())), C76975c.m241308e(471961813, true, new C174521(stateParams, onAction, modifier, (InterfaceC53449i1) objMo12199O), interfaceC3048a, 54), interfaceC3048a, C53504v1.f214261i | 48);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // com.expedia.productsearchresults.template.SearchResultsComponent
    @NotNull
    public SearchResultsComponentId getIdentifier() {
        return SearchResultsComponentId.CARS_LIST_VIEW;
    }

    @Override // com.expedia.productsearchresults.template.SearchResultsComponent
    public boolean isEnabled() {
        return true;
    }
}
