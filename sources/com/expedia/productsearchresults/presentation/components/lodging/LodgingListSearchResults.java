package com.expedia.productsearchresults.presentation.components.lodging;

import ae2.C0709j1;
import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import br2.InterfaceC6925j;
import cd2.AbstractC7918j1;
import cd2.C7960t0;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.productsearchresults.C17423R;
import com.expedia.productsearchresults.data.UniversalPropertiesInputState;
import com.expedia.productsearchresults.presentation.ProductSearchResultsAction;
import com.expedia.productsearchresults.presentation.components.QuickFiltersBarKt;
import com.expedia.productsearchresults.presentation.components.lodging.LodgingListSearchResults;
import com.expedia.productsearchresults.template.ProductSearchResultsParams;
import com.expedia.productsearchresults.template.SearchResultsComponent;
import com.expedia.productsearchresults.template.SearchResultsComponentId;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import kotlin.C53482q;
import kotlin.C53493s2;
import kotlin.C53504v1;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.OneKeyLoyaltyBannerInput;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.ShoppingSearchCriteriaInput;
import md0.mw2;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p658v0.C76975c;
import rz2.C66892f0;
import rz2.C66903q;
import s30.TripsChangeSaveItemState;
import s72.UISPrimePageIdentity;
import td2.LodgingPropertiesInputState;

/* compiled from: LodgingListSearchResults.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ;\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010H\u0017¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001a¨\u0006 "}, m122960d2 = {"Lcom/expedia/productsearchresults/presentation/components/lodging/LodgingListSearchResults;", "Lcom/expedia/productsearchresults/template/SearchResultsComponent;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/productsearchresults/presentation/components/lodging/LodgingListConfigProvider;", "lodgingListConfigProvider", "Lcom/expedia/productsearchresults/presentation/components/lodging/LodgingListBaseDataProvider;", "lodgingListBaseDataProvider", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/productsearchresults/presentation/components/lodging/LodgingListConfigProvider;Lcom/expedia/productsearchresults/presentation/components/lodging/LodgingListBaseDataProvider;)V", "Landroidx/compose/ui/Modifier;", "modifier", "Lcom/expedia/productsearchresults/template/ProductSearchResultsParams;", "stateParams", "", "choreographyEnabled", "Lkotlin/Function1;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction;", "", "onAction", "ComponentView", "(Landroidx/compose/ui/Modifier;Lcom/expedia/productsearchresults/template/ProductSearchResultsParams;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/productsearchresults/presentation/components/lodging/LodgingListConfigProvider;", "Lcom/expedia/productsearchresults/presentation/components/lodging/LodgingListBaseDataProvider;", "isAppShellEnabled", "()Z", "Lcom/expedia/productsearchresults/template/SearchResultsComponentId;", "getIdentifier", "()Lcom/expedia/productsearchresults/template/SearchResultsComponentId;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "isEnabled", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class LodgingListSearchResults extends SearchResultsComponent {
    public static final int $stable = 8;

    @NotNull
    private final LodgingListBaseDataProvider lodgingListBaseDataProvider;

    @NotNull
    private final LodgingListConfigProvider lodgingListConfigProvider;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    /* compiled from: LodgingListSearchResults.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.productsearchresults.presentation.components.lodging.LodgingListSearchResults$ComponentView$1 */
    public static final class C174671 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ LodgingListingBaseData $baseData;
        final /* synthetic */ ContextInput $context;
        final /* synthetic */ String $loadingDescription;
        final /* synthetic */ InterfaceC53426d3<LodgingPropertiesInputState> $lodgingPropertiesInputState;
        final /* synthetic */ Modifier $modifier;
        final /* synthetic */ Function1<ProductSearchResultsAction, Unit> $onAction;
        final /* synthetic */ ProductSearchResultsParams $stateParams;
        final /* synthetic */ InterfaceC53449i1<TripsChangeSaveItemState> $tripsChangeSaveItemState;
        final /* synthetic */ LodgingListSearchResults this$0;

        /* JADX WARN: Multi-variable type inference failed */
        public C174671(Modifier modifier, LodgingListingBaseData lodgingListingBaseData, ProductSearchResultsParams productSearchResultsParams, LodgingListSearchResults lodgingListSearchResults, ContextInput contextInput, InterfaceC53426d3<LodgingPropertiesInputState> interfaceC53426d3, InterfaceC53449i1<TripsChangeSaveItemState> interfaceC53449i1, String str, Function1<? super ProductSearchResultsAction, Unit> function1) {
            this.$modifier = modifier;
            this.$baseData = lodgingListingBaseData;
            this.$stateParams = productSearchResultsParams;
            this.this$0 = lodgingListSearchResults;
            this.$context = contextInput;
            this.$lodgingPropertiesInputState = interfaceC53426d3;
            this.$tripsChangeSaveItemState = interfaceC53449i1;
            this.$loadingDescription = str;
            this.$onAction = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function1 function1, AbstractC7918j1 it) {
            Intrinsics.checkNotNullParameter(it, "it");
            function1.invoke(new ProductSearchResultsAction.ProductSearchAction(it));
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
                C3049b.m12472S(92626875, i14, -1, "com.expedia.productsearchresults.presentation.components.lodging.LodgingListSearchResults.ComponentView.<anonymous> (LodgingListSearchResults.kt:71)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(this.$modifier, LodgingListSearchResultsKt.LODGING_LIST_SEARCH_RESULTS_TEST_TAG);
            ShoppingSearchCriteriaInput shoppingSearchCriteriaInput = this.$baseData.getShoppingSearchCriteriaInput();
            OneKeyLoyaltyBannerInput oneKeyInputConfig = this.$stateParams.getOneKeyInputConfig();
            boolean showUSFTCLoadingScreen = this.$stateParams.getPropertiesState().getValue().getShowUSFTCLoadingScreen();
            InterfaceC6925j sortAndFilterFooterProvider = this.$baseData.getSortAndFilterFooterProvider();
            LodgingListConfigProvider lodgingListConfigProvider = this.this$0.lodgingListConfigProvider;
            UISPrimePageIdentity uisPrimePageIdentity = this.$baseData.getUisPrimePageIdentity();
            ContextInput contextInput = this.$context;
            InterfaceC53426d3<LodgingPropertiesInputState> interfaceC53426d3 = this.$lodgingPropertiesInputState;
            InterfaceC53449i1<TripsChangeSaveItemState> interfaceC53449i1 = this.$tripsChangeSaveItemState;
            String str = this.$loadingDescription;
            interfaceC3048a.mo12271u(863412343);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.$onAction);
            final Function1<ProductSearchResultsAction, Unit> function1 = this.$onAction;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.productsearchresults.presentation.components.lodging.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LodgingListSearchResults.C174671.invoke$lambda$1$lambda$0(function1, (AbstractC7918j1) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            final LodgingListingBaseData lodgingListingBaseData = this.$baseData;
            final Function1<ProductSearchResultsAction, Unit> function12 = this.$onAction;
            C7960t0.m32753y(modifierM15206a, contextInput, interfaceC53426d3, shoppingSearchCriteriaInput, interfaceC53449i1, null, str, showUSFTCLoadingScreen, oneKeyInputConfig, lodgingListConfigProvider, (Function1) objMo12199O, sortAndFilterFooterProvider, null, null, C76975c.m241308e(-834480075, true, new Function3<C0709j1, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.productsearchresults.presentation.components.lodging.LodgingListSearchResults.ComponentView.1.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(C0709j1 c0709j1, InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(c0709j1, interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(C0709j1 it, InterfaceC3048a interfaceC3048a2, int i15) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    if ((i15 & 17) == 16 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-834480075, i15, -1, "com.expedia.productsearchresults.presentation.components.lodging.LodgingListSearchResults.ComponentView.<anonymous>.<anonymous> (LodgingListSearchResults.kt:89)");
                    }
                    QuickFiltersBarKt.ProductSearchResultsQuickFiltersBar(lodgingListingBaseData.getPropertiesInputState(), false, function12, interfaceC3048a2, LodgingPropertiesInputState.f289511h | 48);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048a, 54), uisPrimePageIdentity, null, null, interfaceC3048a, 0, (UISPrimePageIdentity.f272094d << 15) | 24576, 208928);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public LodgingListSearchResults(@NotNull TnLEvaluator tnLEvaluator, @NotNull LodgingListConfigProvider lodgingListConfigProvider, @NotNull LodgingListBaseDataProvider lodgingListBaseDataProvider) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(lodgingListConfigProvider, "lodgingListConfigProvider");
        Intrinsics.checkNotNullParameter(lodgingListBaseDataProvider, "lodgingListBaseDataProvider");
        this.tnLEvaluator = tnLEvaluator;
        this.lodgingListConfigProvider = lodgingListConfigProvider;
        this.lodgingListBaseDataProvider = lodgingListBaseDataProvider;
    }

    private final boolean isAppShellEnabled() {
        return TnLEvaluator.DefaultImpls.isVariantOne$default(this.tnLEvaluator, TnLMVTValue.APP_SHELL_LODGING_SRP, false, 2, null);
    }

    @Override // com.expedia.productsearchresults.template.SearchResultsComponent
    public void ComponentView(@NotNull Modifier modifier, @NotNull ProductSearchResultsParams stateParams, boolean z14, @NotNull Function1<? super ProductSearchResultsAction, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        LodgingListSearchResults lodgingListSearchResults;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(stateParams, "stateParams");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(-893605125);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-893605125, i14, -1, "com.expedia.productsearchresults.presentation.components.lodging.LodgingListSearchResults.ComponentView (LodgingListSearchResults.kt:46)");
        }
        UniversalPropertiesInputState value = stateParams.getSearchParamsState().getValue();
        interfaceC3048a.mo12271u(-993714094);
        boolean zMo12268t = interfaceC3048a.mo12268t(value);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            lodgingListSearchResults = this;
            objMo12199O = lodgingListSearchResults.lodgingListBaseDataProvider.build(stateParams.getSearchParamsState().getValue());
            interfaceC3048a.mo12187I(objMo12199O);
        } else {
            lodgingListSearchResults = this;
        }
        final LodgingListingBaseData lodgingListingBaseData = (LodgingListingBaseData) objMo12199O;
        interfaceC3048a.mo12262r();
        UniversalPropertiesInputState value2 = stateParams.getSearchParamsState().getValue();
        interfaceC3048a.mo12271u(-993708200);
        boolean zMo12268t2 = interfaceC3048a.mo12268t(value2);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = C53493s2.m167617d(new Function0() { // from class: com.expedia.productsearchresults.presentation.components.lodging.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return lodgingListingBaseData.getPropertiesInputState();
                }
            });
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        InterfaceC53426d3 interfaceC53426d3 = (InterfaceC53426d3) objMo12199O2;
        interfaceC3048a.mo12262r();
        ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048a, 0);
        if (stateParams.getPropertiesState().getValue().isPrivacyTrackingEnable() && Intrinsics.m123810e(contextInputM209675E.getLocale(), "en_US")) {
            contextInputM209675E = ContextInput.m158957b(contextInputM209675E, null, null, null, null, null, null, null, new AbstractC46506w0.Present(mw2.f196037h), 0, null, 895, null);
        }
        ContextInput contextInput = contextInputM209675E;
        TripsChangeSaveItemState tripsChangeSaveItemState = stateParams.getPropertiesState().getValue().getTripsChangeSaveItemState();
        interfaceC3048a.mo12271u(-993693427);
        boolean zMo12268t3 = interfaceC3048a.mo12268t(tripsChangeSaveItemState);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O3 = C53513x2.m167685f(stateParams.getPropertiesState().getValue().getTripsChangeSaveItemState(), null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        interfaceC3048a.mo12262r();
        C53482q.m167585a(C66903q.m209716O().m167645d(Boolean.valueOf(lodgingListSearchResults.isAppShellEnabled())), C76975c.m241308e(92626875, true, new C174671(modifier, lodgingListingBaseData, stateParams, lodgingListSearchResults, contextInput, interfaceC53426d3, (InterfaceC53449i1) objMo12199O3, C71330i.m223057b(C17423R.string.searching_stays, interfaceC3048a, 0), onAction), interfaceC3048a, 54), interfaceC3048a, C53504v1.f214261i | 48);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // com.expedia.productsearchresults.template.SearchResultsComponent
    @NotNull
    public SearchResultsComponentId getIdentifier() {
        return SearchResultsComponentId.LODGING_LIST_VIEW;
    }

    @Override // com.expedia.productsearchresults.template.SearchResultsComponent
    public boolean isEnabled() {
        return true;
    }
}
