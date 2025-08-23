package com.expedia.productsearchresults.presentation.filters;

import androidx.compose.foundation.layout.C1995c2;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.data.CountValue;
import com.expedia.data.UniversalFilterParams;
import com.expedia.data.UniversalFilterParamsKt;
import com.expedia.data.UniversalSearchParams;
import com.expedia.navigation.ShoppingNavAction;
import com.expedia.productsearchresults.data.UniversalPropertiesInputState;
import com.expedia.productsearchresults.data.UniversalPropertiesInputStateKt;
import com.expedia.productsearchresults.presentation.ProductSearchResultsAction;
import com.expedia.productsearchresults.presentation.ProductSearchResultsViewModel;
import dr2.AbstractC23031e;
import dr2.C23028b;
import dr2.C23041o;
import dr2.OnDoneClick;
import dr2.OnFilterPill;
import java.util.List;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.DestinationInput;
import md0.ProductShoppingCriteriaInput;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p163d.C21020d;
import p662v4.C77246a;
import td2.LodgingPropertiesInputState;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;

/* compiled from: ProductSearchResultsFiltersScreen.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001aO\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0001¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/productsearchresults/presentation/ProductSearchResultsViewModel;", "viewModel", "Lkotlin/Function1;", "Lcom/expedia/navigation/ShoppingNavAction;", "", "onNavAction", "ProductSearchFiltersRoute", "(Lcom/expedia/productsearchresults/presentation/ProductSearchResultsViewModel;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/Modifier;", "modifier", "Ln0/d3;", "Lcom/expedia/productsearchresults/data/UniversalPropertiesInputState;", "searchParamsState", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction;", "onAction", "ProductSearchResultsFiltersScreen", "(Landroidx/compose/ui/Modifier;Ln0/d3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "product-search-results_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ProductSearchResultsFiltersScreenKt {
    public static final void ProductSearchFiltersRoute(@NotNull final ProductSearchResultsViewModel viewModel, final Function1<? super ShoppingNavAction, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1764032284);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(-349381144);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.productsearchresults.presentation.filters.a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ProductSearchResultsFiltersScreenKt.ProductSearchFiltersRoute$lambda$1$lambda$0((ShoppingNavAction) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1764032284, i16, -1, "com.expedia.productsearchresults.presentation.filters.ProductSearchFiltersRoute (ProductSearchResultsFiltersScreen.kt:32)");
            }
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(viewModel.getInputParams(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            interfaceC3048aMo12172C.mo12271u(-349377739);
            int i18 = i16 & 112;
            boolean z14 = i18 == 32;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.productsearchresults.presentation.filters.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ProductSearchResultsFiltersScreenKt.ProductSearchFiltersRoute$lambda$3$lambda$2(function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C21020d.m61607a(false, (Function0) objMo12199O2, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12271u(-349372779);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(viewModel) | (i18 == 32);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: com.expedia.productsearchresults.presentation.filters.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ProductSearchResultsFiltersScreenKt.ProductSearchFiltersRoute$lambda$5$lambda$4(function1, viewModel, (ProductSearchResultsAction) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Function1<? super ShoppingNavAction, Unit> function12 = function1;
            ProductSearchResultsFiltersScreen(null, interfaceC53426d3M242495c, (Function1) objMo12199O3, function12, interfaceC3048aMo12172C, (i16 << 6) & 7168, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            function1 = function12;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.productsearchresults.presentation.filters.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ProductSearchResultsFiltersScreenKt.ProductSearchFiltersRoute$lambda$6(viewModel, function1, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductSearchFiltersRoute$lambda$1$lambda$0(ShoppingNavAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductSearchFiltersRoute$lambda$3$lambda$2(Function1 function1) {
        function1.invoke(ShoppingNavAction.NavigateBack.INSTANCE);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductSearchFiltersRoute$lambda$5$lambda$4(Function1 function1, ProductSearchResultsViewModel productSearchResultsViewModel, ProductSearchResultsAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(productSearchResultsViewModel.onProductSearchResultsAction(it));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductSearchFiltersRoute$lambda$6(ProductSearchResultsViewModel productSearchResultsViewModel, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        ProductSearchFiltersRoute(productSearchResultsViewModel, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    public static final void ProductSearchResultsFiltersScreen(Modifier modifier, @NotNull final InterfaceC53426d3<UniversalPropertiesInputState> searchParamsState, @NotNull final Function1<? super ProductSearchResultsAction, Unit> onAction, @NotNull final Function1<? super ShoppingNavAction, Unit> onNavAction, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier3;
        AbstractC46506w0<ShoppingSearchCriteriaInput> abstractC46506w0M158845d;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a;
        Intrinsics.checkNotNullParameter(searchParamsState, "searchParamsState");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        Intrinsics.checkNotNullParameter(onNavAction, "onNavAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(480669785);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(searchParamsState) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onAction) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onNavAction) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(480669785, i16, -1, "com.expedia.productsearchresults.presentation.filters.ProductSearchResultsFiltersScreen (ProductSearchResultsFiltersScreen.kt:52)");
            }
            UniversalSearchParams searchParams = searchParamsState.getValue().getSearchParams();
            List<CountValue> paginationParams = searchParamsState.getValue().getPaginationParams();
            AbstractC78634e batching = searchParamsState.getValue().getBatching();
            interfaceC3048aMo12172C.mo12271u(-1367556938);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(searchParams) | interfaceC3048aMo12172C.mo12268t(paginationParams) | interfaceC3048aMo12172C.mo12268t(batching);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(UniversalPropertiesInputStateKt.getLodgingPropertiesInputState(searchParams, paginationParams, batching), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            ProductShoppingCriteriaInput productShoppingCriteriaInput = ((LodgingPropertiesInputState) interfaceC53449i1.getValue()).getProductShoppingCriteriaInput();
            Modifier modifierM7308f = C1995c2.m7308f(modifier4);
            DestinationInput destinationInput = new DestinationInput(null, null, null, null, null, null, null, 127, null);
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(((LodgingPropertiesInputState) interfaceC53449i1.getValue()).getPropertySearchCriteria());
            AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(productShoppingCriteriaInput);
            AbstractC46506w0 abstractC46506w0M146519c3 = companion.m146519c(((LodgingPropertiesInputState) interfaceC53449i1.getValue()).getPropertyShopOptions());
            AbstractC46506w0 abstractC46506w0M146519c4 = companion.m146519c(((LodgingPropertiesInputState) interfaceC53449i1.getValue()).getShoppingContext());
            ShoppingSearchCriteriaInput shoppingSearchCriteriaInput = (productShoppingCriteriaInput == null || (abstractC46506w0M158845d = productShoppingCriteriaInput.m158845d()) == null || (shoppingSearchCriteriaInputM146515a = abstractC46506w0M158845d.m146515a()) == null) ? new ShoppingSearchCriteriaInput(null, null, null, null, null, 31, null) : shoppingSearchCriteriaInputM146515a;
            EnumC81214a enumC81214a = EnumC81214a.f335355e;
            EnumC76865f enumC76865f = EnumC76865f.f311914f;
            AbstractC78634e.b bVar = AbstractC78634e.b.f322201b;
            Function3<Throwable, InterfaceC3048a, Integer, Unit> function3M280061getLambda1$product_search_results_release = ComposableSingletons$ProductSearchResultsFiltersScreenKt.INSTANCE.m280061getLambda1$product_search_results_release();
            interfaceC3048aMo12172C.mo12271u(-1367517520);
            boolean z14 = ((i16 & 7168) == 2048) | ((i16 & 896) == 256);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.productsearchresults.presentation.filters.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ProductSearchResultsFiltersScreenKt.ProductSearchResultsFiltersScreen$lambda$10$lambda$9(onNavAction, onAction, (AbstractC23031e) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C23041o.m67462b(null, destinationInput, null, abstractC46506w0M146519c2, abstractC46506w0M146519c3, abstractC46506w0M146519c4, abstractC46506w0M146519c, null, null, null, null, enumC81214a, enumC76865f, bVar, false, function3M280061getLambda1$product_search_results_release, null, null, modifierM7308f, shoppingSearchCriteriaInput, false, false, (Function1) objMo12199O2, interfaceC3048a2, 0, (AbstractC78634e.b.f322202c << 9) | 197040, 54, 214917);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.productsearchresults.presentation.filters.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ProductSearchResultsFiltersScreenKt.ProductSearchResultsFiltersScreen$lambda$11(modifier3, searchParamsState, onAction, onNavAction, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductSearchResultsFiltersScreen$lambda$10$lambda$9(Function1 function1, Function1 function12, AbstractC23031e action) {
        UniversalFilterParams universalFilterParams;
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof C23028b) {
            function1.invoke(ShoppingNavAction.NavigateBack.INSTANCE);
        } else if (action instanceof OnDoneClick) {
            ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a = ((OnDoneClick) action).m67440a().m146515a();
            if (shoppingSearchCriteriaInputM146515a != null && (universalFilterParams = UniversalFilterParamsKt.toUniversalFilterParams(shoppingSearchCriteriaInputM146515a)) != null) {
                function12.invoke(new ProductSearchResultsAction.UpdateFilterParameters(universalFilterParams));
            }
            function1.invoke(ShoppingNavAction.NavigateBack.INSTANCE);
        } else if (action instanceof AbstractC23031e.a) {
            function12.invoke(new ProductSearchResultsAction.ErrorEvent(((AbstractC23031e.a) action).getThrowable(), null, 2, null));
        } else {
            if (!(action instanceof OnFilterPill)) {
                throw new NoWhenBranchMatchedException();
            }
            function12.invoke(new ProductSearchResultsAction.UpdateFilterPill((OnFilterPill) action));
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductSearchResultsFiltersScreen$lambda$11(Modifier modifier, InterfaceC53426d3 interfaceC53426d3, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        ProductSearchResultsFiltersScreen(modifier, interfaceC53426d3, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
