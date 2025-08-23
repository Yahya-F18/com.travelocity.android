package com.expedia.shoppingnavigation.navigation;

import com.expedia.navigation.ShoppingNavAction;
import com.expedia.productcompare.navigation.PropertyCompareNavigationKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expedia.productsearchforms.navigation.ProductSearchFormNavigationKt;
import com.expedia.productsearchresults.navigation.ProductSearchResultsNavigationKt;
import com.expedia.shoppingnavigation.navigation.ShoppingNavGraphKt;
import com.expedia.shoppingnavigation.presentation.ShoppingUIState;
import kotlin.C33721b0;
import kotlin.C33756y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingNavGraph.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a7\u0010\t\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Li7/y;", "Li7/b0;", "navController", "Lcom/expedia/shoppingnavigation/presentation/ShoppingUIState;", "shoppingUIState", "Lkotlin/Function1;", "Lcom/expedia/navigation/ShoppingNavAction;", "", "onNavAction", "shoppingNavGraph", "(Li7/y;Li7/b0;Lcom/expedia/shoppingnavigation/presentation/ShoppingUIState;Lkotlin/jvm/functions/Function1;)V", "shopping-navigation_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ShoppingNavGraphKt {
    public static final void shoppingNavGraph(@NotNull C33756y c33756y, @NotNull C33721b0 navController, @NotNull ShoppingUIState shoppingUIState, @NotNull Function1<? super ShoppingNavAction, Unit> onNavAction) {
        Intrinsics.checkNotNullParameter(c33756y, "<this>");
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(shoppingUIState, "shoppingUIState");
        Intrinsics.checkNotNullParameter(onNavAction, "onNavAction");
        ProductSearchFormNavigationKt.productSearchFormsRoute(c33756y, navController, onNavAction);
        ProductSearchResultsNavigationKt.productSearchResultsGraph(c33756y, navController, shoppingUIState.getDeepLink(), shoppingUIState.getIsInternalDeepLink(), onNavAction);
        ProductDetailsNavigationKt.productDetailsRoute(c33756y, navController, shoppingUIState.getDeepLink(), shoppingUIState.getImageUrl(), onNavAction);
        PropertyCompareNavigationKt.productCompareTableRoute(c33756y, navController, shoppingUIState.getDeepLink(), onNavAction);
    }

    public static /* synthetic */ void shoppingNavGraph$default(C33756y c33756y, C33721b0 c33721b0, ShoppingUIState shoppingUIState, Function1 function1, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            function1 = new Function1() { // from class: d93.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ShoppingNavGraphKt.shoppingNavGraph$lambda$0((ShoppingNavAction) obj2);
                }
            };
        }
        shoppingNavGraph(c33756y, c33721b0, shoppingUIState, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit shoppingNavGraph$lambda$0(ShoppingNavAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }
}
