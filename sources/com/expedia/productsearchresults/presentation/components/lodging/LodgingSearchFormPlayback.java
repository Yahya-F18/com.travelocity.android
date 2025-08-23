package com.expedia.productsearchresults.presentation.components.lodging;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.data.hotels.SearchFormHelperAdapter;
import com.expedia.data.UniversalSearchParams;
import com.expedia.data.lodging.LodgingSearchParams;
import com.expedia.data.mappers.UniversalParamsMapperKt;
import com.expedia.data.mappers.productsearch.LodgingSearchParamsTransformerKt;
import com.expedia.productsearchresults.data.UniversalPropertiesInputState;
import com.expedia.productsearchresults.presentation.ProductSearchResultsAction;
import com.expedia.productsearchresults.template.ProductSearchResultsParams;
import com.expedia.productsearchresults.template.SearchResultsComponent;
import com.expedia.productsearchresults.template.SearchResultsComponentId;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.p063eg.shareduicomponents.searchtools.forms.lodging.p066v2.state.LodgingPlaybackMode;
import hq2.InterfaceC32732k;
import hq2.LodgingSupportFallbackConfig;
import iq2.C35367n1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.PropertySearchCriteriaInput;
import md0.zl2;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74589u;

/* compiled from: LodgingSearchFormPlayback.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ;\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010H\u0017¢\u0006\u0004\b\u0014\u0010\u0015J3\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010H\u0001¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001fR\u0014\u0010#\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Lcom/expedia/productsearchresults/presentation/components/lodging/LodgingSearchFormPlayback;", "Lcom/expedia/productsearchresults/template/SearchResultsComponent;", "Ltz2/u;", "telemetryProvider", "Lcom/expedia/bookings/data/hotels/SearchFormHelperAdapter;", "searchFormAdapter", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "flavourFeatureConfig", "<init>", "(Ltz2/u;Lcom/expedia/bookings/data/hotels/SearchFormHelperAdapter;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;)V", "Landroidx/compose/ui/Modifier;", "modifier", "Lcom/expedia/productsearchresults/template/ProductSearchResultsParams;", "stateParams", "", "choreographyEnabled", "Lkotlin/Function1;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction;", "", "onAction", "ComponentView", "(Landroidx/compose/ui/Modifier;Lcom/expedia/productsearchresults/template/ProductSearchResultsParams;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lhq2/k;", "action", "Lcom/expedia/data/UniversalSearchParams;", "currentSearchParams", "handleLodgingSearchFormPlaybackAction$product_search_results_release", "(Lhq2/k;Lcom/expedia/data/UniversalSearchParams;Lkotlin/jvm/functions/Function1;)V", "handleLodgingSearchFormPlaybackAction", "Ltz2/u;", "Lcom/expedia/bookings/data/hotels/SearchFormHelperAdapter;", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "Lcom/expedia/productsearchresults/template/SearchResultsComponentId;", "getIdentifier", "()Lcom/expedia/productsearchresults/template/SearchResultsComponentId;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "isEnabled", "()Z", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class LodgingSearchFormPlayback extends SearchResultsComponent {
    public static final int $stable = 8;

    @NotNull
    private final ProductFlavourFeatureConfig flavourFeatureConfig;

    @NotNull
    private final SearchFormHelperAdapter searchFormAdapter;

    @NotNull
    private final InterfaceC74589u telemetryProvider;

    public LodgingSearchFormPlayback(@NotNull InterfaceC74589u telemetryProvider, @NotNull SearchFormHelperAdapter searchFormAdapter, @NotNull ProductFlavourFeatureConfig flavourFeatureConfig) {
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        Intrinsics.checkNotNullParameter(searchFormAdapter, "searchFormAdapter");
        Intrinsics.checkNotNullParameter(flavourFeatureConfig, "flavourFeatureConfig");
        this.telemetryProvider = telemetryProvider;
        this.searchFormAdapter = searchFormAdapter;
        this.flavourFeatureConfig = flavourFeatureConfig;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComponentView$lambda$3$lambda$2$lambda$1(LodgingSearchFormPlayback lodgingSearchFormPlayback, ProductSearchResultsParams productSearchResultsParams, Function1 function1, InterfaceC32732k action) {
        Intrinsics.checkNotNullParameter(action, "action");
        lodgingSearchFormPlayback.m45032xab8838ea(action, productSearchResultsParams.getSearchParamsState().getValue().getSearchParams(), function1);
        return Unit.f159932a;
    }

    @Override // com.expedia.productsearchresults.template.SearchResultsComponent
    public void ComponentView(@NotNull Modifier modifier, @NotNull final ProductSearchResultsParams stateParams, boolean z14, @NotNull final Function1<? super ProductSearchResultsAction, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(stateParams, "stateParams");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(-563951431);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-563951431, i14, -1, "com.expedia.productsearchresults.presentation.components.lodging.LodgingSearchFormPlayback.ComponentView (LodgingSearchFormPlayback.kt:44)");
        }
        UniversalPropertiesInputState value = stateParams.getSearchParamsState().getValue();
        PropertySearchCriteriaInput propertySearchCriteriaInputM146515a = UniversalParamsMapperKt.getPropertySearchCriteriaInput(value.getSearchParams(), value.getSearchParams().getFilterParams()).m146515a();
        if (propertySearchCriteriaInputM146515a != null) {
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7348k(modifier, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b)), LodgingSearchFormPlaybackKt.LODGING_SEARCH_FORM_PLAYBACK_TEST_TAG);
            List<String> availableFeatures = this.searchFormAdapter.getAvailableFeatures();
            InterfaceC74589u interfaceC74589u = this.telemetryProvider;
            LodgingSupportFallbackConfig lodgingSupportFallbackConfig = new LodgingSupportFallbackConfig(this.flavourFeatureConfig.isVrBrand(), !this.flavourFeatureConfig.isVrBrand(), false, 4, null);
            LodgingPlaybackMode lodgingPlaybackModel = stateParams.getPropertiesState().getValue().getLodgingPlaybackModel();
            boolean zShouldUseAutoCompletion = this.searchFormAdapter.shouldUseAutoCompletion();
            boolean zIsRecentSearchesWithNightsEnabled = this.searchFormAdapter.isRecentSearchesWithNightsEnabled();
            zl2 zl2Var = zl2.f207722r;
            interfaceC3048a.mo12271u(1183705011);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this) | interfaceC3048a.mo12203Q(stateParams) | ((((i14 & 7168) ^ 3072) > 2048 && interfaceC3048a.mo12268t(onAction)) || (i14 & 3072) == 2048);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.productsearchresults.presentation.components.lodging.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LodgingSearchFormPlayback.ComponentView$lambda$3$lambda$2$lambda$1(this.f54637d, stateParams, onAction, (InterfaceC32732k) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C35367n1.m105659t(modifierM15206a, propertySearchCriteriaInputM146515a, availableFeatures, null, false, true, lodgingPlaybackModel, false, true, lodgingSupportFallbackConfig, true, interfaceC74589u, null, zShouldUseAutoCompletion, false, zIsRecentSearchesWithNightsEnabled, null, (Function1) objMo12199O, 0, zl2Var, null, interfaceC3048a, (LodgingSupportFallbackConfig.f123196d << 27) | 100884480, 805306374, 0, 1396872);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // com.expedia.productsearchresults.template.SearchResultsComponent
    @NotNull
    public SearchResultsComponentId getIdentifier() {
        return SearchResultsComponentId.LODGING_SEARCH_FORM_PLAYBACK;
    }

    /* renamed from: handleLodgingSearchFormPlaybackAction$product_search_results_release */
    public final void m45032xab8838ea(@NotNull InterfaceC32732k action, @NotNull UniversalSearchParams currentSearchParams, @NotNull Function1<? super ProductSearchResultsAction, Unit> onAction) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(currentSearchParams, "currentSearchParams");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        if (action instanceof InterfaceC32732k.OnSearch) {
            LodgingSearchParams lodgingSearchParamsWithMergedFiltersFrom = LodgingSearchParamsTransformerKt.withMergedFiltersFrom(LodgingSearchParamsTransformerKt.toLodgingSearchParams(((InterfaceC32732k.OnSearch) action).getSearchParams()), currentSearchParams instanceof LodgingSearchParams ? (LodgingSearchParams) currentSearchParams : null);
            onAction.invoke(new ProductSearchResultsAction.CollapsePlayback(true));
            onAction.invoke(new ProductSearchResultsAction.UpdateSearchParameters(lodgingSearchParamsWithMergedFiltersFrom));
        }
    }

    @Override // com.expedia.productsearchresults.template.SearchResultsComponent
    public boolean isEnabled() {
        return true;
    }
}
