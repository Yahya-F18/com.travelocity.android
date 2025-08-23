package com.expedia.productsearchresults.presentation.components.car;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.data.UniversalSearchParams;
import com.expedia.data.cars.CarUniversalSearchParams;
import com.expedia.data.mappers.productsearch.CarSearchParamsMapperKt;
import com.expedia.productsearchresults.presentation.ProductSearchResultsAction;
import com.expedia.productsearchresults.template.ProductSearchResultsParams;
import com.expedia.productsearchresults.template.SearchResultsComponent;
import com.expedia.productsearchresults.template.SearchResultsComponentId;
import com.expedia.productsearchresults.utils.ProductSearchResultsIdentifiers;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.CarSearchCriteriaInput;
import md0.zl2;
import oo2.AbstractC58143i;
import oo2.C58144i0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarsSearchFormPlayback.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0017¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/productsearchresults/presentation/components/car/CarsSearchFormPlayback;", "Lcom/expedia/productsearchresults/template/SearchResultsComponent;", "<init>", "()V", "Landroidx/compose/ui/Modifier;", "modifier", "Lcom/expedia/productsearchresults/template/ProductSearchResultsParams;", "stateParams", "", "choreographyEnabled", "Lkotlin/Function1;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction;", "", "onAction", "ComponentView", "(Landroidx/compose/ui/Modifier;Lcom/expedia/productsearchresults/template/ProductSearchResultsParams;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/productsearchresults/template/SearchResultsComponentId;", "getIdentifier", "()Lcom/expedia/productsearchresults/template/SearchResultsComponentId;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "isEnabled", "()Z", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class CarsSearchFormPlayback extends SearchResultsComponent {
    public static final int $stable = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit ComponentView$lambda$4$lambda$3(Function1 function1, AbstractC58143i action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof AbstractC58143i.a) {
            UniversalSearchParams universalSearchParams = CarSearchParamsMapperKt.toUniversalSearchParams(((AbstractC58143i.a) action).getCarsSearchParams());
            if (universalSearchParams != null) {
                function1.invoke(new ProductSearchResultsAction.UpdateSearchParameters(universalSearchParams));
            }
        } else if (action instanceof AbstractC58143i.b) {
            function1.invoke(new ProductSearchResultsAction.ErrorEvent(new Throwable(), null, 2, 0 == true ? 1 : 0));
        }
        return Unit.f159932a;
    }

    @Override // com.expedia.productsearchresults.template.SearchResultsComponent
    public void ComponentView(@NotNull Modifier modifier, @NotNull ProductSearchResultsParams stateParams, boolean z14, @NotNull final Function1<? super ProductSearchResultsAction, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(stateParams, "stateParams");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(1293025859);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1293025859, i14, -1, "com.expedia.productsearchresults.presentation.components.car.CarsSearchFormPlayback.ComponentView (CarsSearchFormPlayback.kt:35)");
        }
        boolean zBooleanValue = stateParams.getCollapsePlaybackState().getValue().booleanValue();
        interfaceC3048a.mo12271u(955568845);
        boolean zMo12274v = interfaceC3048a.mo12274v(zBooleanValue);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12274v || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = C53513x2.m167685f(stateParams.getCollapsePlaybackState().getValue(), null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048a.mo12262r();
        Object value = interfaceC53449i1.getValue();
        interfaceC3048a.mo12271u(955574166);
        int i15 = (i14 & 7168) ^ 3072;
        boolean zMo12203Q = interfaceC3048a.mo12203Q(stateParams) | interfaceC3048a.mo12268t(interfaceC53449i1) | ((i15 > 2048 && interfaceC3048a.mo12268t(onAction)) || (i14 & 3072) == 2048);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new CarsSearchFormPlayback$ComponentView$1$1(stateParams, interfaceC53449i1, onAction, null);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167427g(value, (Function2) objMo12199O2, interfaceC3048a, 0);
        if (stateParams.getSearchParamsState().getValue().getSearchParams() instanceof CarUniversalSearchParams) {
            Modifier modifierM7348k = C1998d1.m7348k(C3519q2.m15206a(C2043r1.m7573h(modifier, 0.0f, 1, null), ProductSearchResultsIdentifiers.TEST_TAG_SEARCH_FORM_PLAYBACK), C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b));
            UniversalSearchParams searchParams = stateParams.getSearchParamsState().getValue().getSearchParams();
            Intrinsics.m123813h(searchParams, "null cannot be cast to non-null type com.expedia.data.cars.CarUniversalSearchParams");
            CarSearchCriteriaInput carSearchCriteriaInput$default = CarSearchParamsMapperKt.toCarSearchCriteriaInput$default((CarUniversalSearchParams) searchParams, null, 1, null);
            zl2 zl2Var = zl2.f207722r;
            interfaceC3048a.mo12271u(955601162);
            boolean z15 = (i15 > 2048 && interfaceC3048a.mo12268t(onAction)) || (i14 & 3072) == 2048;
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (z15 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: com.expedia.productsearchresults.presentation.components.car.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarsSearchFormPlayback.ComponentView$lambda$4$lambda$3(onAction, (AbstractC58143i) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            C58144i0.m181940z(modifierM7348k, carSearchCriteriaInput$default, null, null, false, true, interfaceC53449i1, zl2Var, null, null, (Function1) objMo12199O3, interfaceC3048a, 12804096, 0, 780);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // com.expedia.productsearchresults.template.SearchResultsComponent
    @NotNull
    public SearchResultsComponentId getIdentifier() {
        return SearchResultsComponentId.CAR_SEARCH_FORM_PLAYBACK;
    }

    @Override // com.expedia.productsearchresults.template.SearchResultsComponent
    public boolean isEnabled() {
        return true;
    }
}
