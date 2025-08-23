package com.expedia.productsearchresults.presentation.components;

import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import br2.InterfaceC6925j;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.cars.utils.Navigation;
import com.expedia.productsearchresults.presentation.ProductSearchResultsAction;
import com.expedia.productsearchresults.presentation.components.CommonComponentsKt;
import com.expedia.productsearchresults.template.ProductSearchResultsParams;
import com.expediagroup.egds.components.core.composables.C18467w0;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21575f;
import kotlin.C53512x1;
import kotlin.C90455b;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.DestinationInput;
import md0.PrimaryPropertyCriteriaInput;
import md0.PropertySearchCriteriaInput;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p254fz.PropertySearchResultCountQuery;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77022g;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p813zj.ShoppingSortAndFilterFooter;
import sb3.EnumC68193r;
import td2.LodgingPropertiesInputState;

/* compiled from: CommonComponents.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0004\u001a\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\b\u0010\t\u001a\u001b\u0010\u000e\u001a\u00020\r*\u00020\n2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lkotlin/Function1;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction;", "", "onAction", "NetworkConnectionErrorDialog", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/productsearchresults/template/ProductSearchResultsParams;", Navigation.CAR_SEARCH_PARAMS, "ProductSearchResultsSnackbar", "(Lcom/expedia/productsearchresults/template/ProductSearchResultsParams;Landroidx/compose/runtime/a;I)V", "Ltd2/b;", "Lmd0/u40;", "contextInput", "Lbr2/j;", "getFooterProvider", "(Ltd2/b;Lmd0/u40;)Lbr2/j;", "product-search-results_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class CommonComponentsKt {

    /* compiled from: CommonComponents.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.productsearchresults.presentation.components.CommonComponentsKt$ProductSearchResultsSnackbar$1 */
    public static final class C174441 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ ProductSearchResultsParams $params;

        public C174441(ProductSearchResultsParams productSearchResultsParams) {
            this.$params = productSearchResultsParams;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241644j0(semantics, C77022g.INSTANCE.m241424a());
            C77035t.m241600E0(semantics, -1.0f);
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
                C3049b.m12472S(-1975685848, i14, -1, "com.expedia.productsearchresults.presentation.components.ProductSearchResultsSnackbar.<anonymous> (CommonComponents.kt:43)");
            }
            Modifier modifierM7644e = C2066z0.m7644e(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), 1, null);
            interfaceC3048a.mo12271u(481359365);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.productsearchresults.presentation.components.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CommonComponentsKt.C174441.invoke$lambda$1$lambda$0((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18467w0.m46480b(C77028m.m241498f(modifierM7644e, false, (Function1) objMo12199O, 1, null), this.$params.getSnackbarHostState(), EnumC68193r.f272843e, interfaceC3048a, 384, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public static final void NetworkConnectionErrorDialog(@NotNull final Function1<? super ProductSearchResultsAction, Unit> onAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-333752404);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(onAction) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-333752404, i15, -1, "com.expedia.productsearchresults.presentation.components.NetworkConnectionErrorDialog (CommonComponents.kt:29)");
            }
            interfaceC3048aMo12172C.mo12271u(157012453);
            int i16 = i15 & 14;
            boolean z14 = i16 == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.productsearchresults.presentation.components.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CommonComponentsKt.NetworkConnectionErrorDialog$lambda$1$lambda$0(onAction);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(157014853);
            boolean z15 = i16 == 4;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.productsearchresults.presentation.components.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CommonComponentsKt.NetworkConnectionErrorDialog$lambda$3$lambda$2(onAction);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90455b.m236536b(function0, (Function0) objMo12199O2, C71330i.m223057b(C10001R.string.cancel_button_text, interfaceC3048aMo12172C, 0), C71330i.m223057b(C10001R.string.retry, interfaceC3048aMo12172C, 0), null, interfaceC3048aMo12172C, 0, 16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.productsearchresults.presentation.components.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CommonComponentsKt.NetworkConnectionErrorDialog$lambda$4(onAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NetworkConnectionErrorDialog$lambda$1$lambda$0(Function1 function1) {
        function1.invoke(ProductSearchResultsAction.RetryQueries.INSTANCE);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NetworkConnectionErrorDialog$lambda$3$lambda$2(Function1 function1) {
        function1.invoke(ProductSearchResultsAction.NavigateBack.INSTANCE);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NetworkConnectionErrorDialog$lambda$4(Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        NetworkConnectionErrorDialog(function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void ProductSearchResultsSnackbar(@NotNull final ProductSearchResultsParams params, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(788297844);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(params) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(788297844, i15, -1, "com.expedia.productsearchresults.presentation.components.ProductSearchResultsSnackbar (CommonComponents.kt:41)");
            }
            C21575f.m63405d(null, C76975c.m241308e(-1975685848, true, new C174441(params), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.productsearchresults.presentation.components.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CommonComponentsKt.ProductSearchResultsSnackbar$lambda$5(params, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductSearchResultsSnackbar$lambda$5(ProductSearchResultsParams productSearchResultsParams, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ProductSearchResultsSnackbar(productSearchResultsParams, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    public static final InterfaceC6925j getFooterProvider(@NotNull final LodgingPropertiesInputState lodgingPropertiesInputState, @NotNull final ContextInput contextInput) {
        Intrinsics.checkNotNullParameter(lodgingPropertiesInputState, "<this>");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        return new InterfaceC6925j() { // from class: com.expedia.productsearchresults.presentation.components.CommonComponentsKt.getFooterProvider.1
            @Override // br2.InterfaceC6925j
            public <D extends InterfaceC46510y0.a> PropertySearchResultCountQuery.Data extractSortAndFilter(D data) {
                if (data instanceof PropertySearchResultCountQuery.Data) {
                    return (PropertySearchResultCountQuery.Data) data;
                }
                return null;
            }

            @Override // br2.InterfaceC6925j
            public <D extends InterfaceC46510y0.a> ShoppingSortAndFilterFooter extractSortAndFilterFooter(D data) {
                PropertySearchResultCountQuery.PropertySearch propertySearch;
                PropertySearchResultCountQuery.UniversalSortAndFilter universalSortAndFilter;
                PropertySearchResultCountQuery.Data data2 = data instanceof PropertySearchResultCountQuery.Data ? (PropertySearchResultCountQuery.Data) data : null;
                if (data2 == null || (propertySearch = data2.getPropertySearch()) == null || (universalSortAndFilter = propertySearch.getUniversalSortAndFilter()) == null) {
                    return null;
                }
                return universalSortAndFilter.getShoppingSortAndFilterFooter();
            }

            @Override // br2.InterfaceC6925j
            public <D extends InterfaceC46510y0.a> InterfaceC46510y0<D> updateQuery(ShoppingSearchCriteriaInput shoppingSearchCriteriaInput) {
                PrimaryPropertyCriteriaInput primary;
                DestinationInput destination;
                Intrinsics.checkNotNullParameter(shoppingSearchCriteriaInput, "shoppingSearchCriteriaInput");
                PropertySearchCriteriaInput propertySearchCriteria = lodgingPropertiesInputState.getPropertySearchCriteria();
                DestinationInput destinationInput = (propertySearchCriteria == null || (primary = propertySearchCriteria.getPrimary()) == null || (destination = primary.getDestination()) == null) ? new DestinationInput(null, null, null, null, null, null, null, 127, null) : destination;
                AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(lodgingPropertiesInputState.getShoppingContext());
                PropertySearchCriteriaInput propertySearchCriteria2 = lodgingPropertiesInputState.getPropertySearchCriteria();
                return new PropertySearchResultCountQuery(contextInput, companion.m146519c(propertySearchCriteria2 != null ? PropertySearchCriteriaInput.m161534b(propertySearchCriteria2, null, companion.m146519c(shoppingSearchCriteriaInput), 1, null) : null), abstractC46506w0M146519c, destinationInput, null, null, 48, null);
            }
        };
    }
}
