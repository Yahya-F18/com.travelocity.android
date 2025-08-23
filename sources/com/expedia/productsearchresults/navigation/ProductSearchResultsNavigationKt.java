package com.expedia.productsearchresults.navigation;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.navigation.ShoppingNavAction;
import com.expedia.utils.NavBackStackEntryExtensionsKt;
import kotlin.AbstractC33731g0;
import kotlin.C33721b0;
import kotlin.C33725d0;
import kotlin.C33730g;
import kotlin.C33742m;
import kotlin.C33744n;
import kotlin.C33747p;
import kotlin.C33756y;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import p338j7.C36207i;
import p658v0.C76975c;

/* compiled from: ProductSearchResultsNavigation.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0011\u0010\u0006\u001a\u00020\u0003*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001aE\u0010\u0012\u001a\u00020\u0003*\u00020\b2\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00030\u000f¢\u0006\u0004\b\u0012\u0010\u0013\u001a?\u0010\u0016\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00030\u000fH\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a5\u0010\u0018\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00030\u000fH\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0015\u0010\u001a\u001a\u0004\u0018\u00010\u000b*\u00020\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\"\u0014\u0010\u001d\u001a\u00020\u001c8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e\"\u0014\u0010\u001f\u001a\u00020\u001c8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u001e\"\u0014\u0010 \u001a\u00020\u001c8\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u001e¨\u0006!"}, m122960d2 = {"Li7/p;", "Li7/d0;", "navOptions", "", "navigateToProductSearchResults", "(Li7/p;Li7/d0;)V", "navigateToSearchFilters", "(Li7/p;)V", "Li7/y;", "Li7/b0;", "navController", "Lokhttp3/HttpUrl;", "deepLink", "", "isInternalDeepLink", "Lkotlin/Function1;", "Lcom/expedia/navigation/ShoppingNavAction;", "onNavAction", "productSearchResultsGraph", "(Li7/y;Li7/b0;Lokhttp3/HttpUrl;ZLkotlin/jvm/functions/Function1;)V", "Li7/n;", "backStackEntry", "SearchResultRoute", "(Li7/b0;Li7/n;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "SortAndFilterRoute", "(Li7/p;Li7/n;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "getDeepLink", "(Li7/n;)Lokhttp3/HttpUrl;", "", "PRODUCT_SEARCH_RESULTS_DEEPLINK_ARG", "Ljava/lang/String;", "PRODUCT_SEARCH_RESULTS_ROUTE", "PRODUCT_SEARCH_FILTERS_ROUTE", "product-search-results_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ProductSearchResultsNavigationKt {

    @NotNull
    public static final String PRODUCT_SEARCH_FILTERS_ROUTE = "product_search_filters_route";

    @NotNull
    public static final String PRODUCT_SEARCH_RESULTS_DEEPLINK_ARG = "deeplink";

    @NotNull
    public static final String PRODUCT_SEARCH_RESULTS_ROUTE = "product_search_results_route?deeplink={deeplink}";

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SearchResultRoute(final kotlin.C33721b0 r21, final kotlin.C33744n r22, boolean r23, kotlin.jvm.functions.Function1<? super com.expedia.navigation.ShoppingNavAction, kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 473
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.productsearchresults.navigation.ProductSearchResultsNavigationKt.SearchResultRoute(i7.b0, i7.n, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchResultRoute$lambda$4$lambda$3(ShoppingNavAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchResultRoute$lambda$6(C33721b0 c33721b0, C33744n c33744n, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        SearchResultRoute(c33721b0, c33744n, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SortAndFilterRoute(final kotlin.C33747p r18, final kotlin.C33744n r19, kotlin.jvm.functions.Function1<? super com.expedia.navigation.ShoppingNavAction, kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 385
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.productsearchresults.navigation.ProductSearchResultsNavigationKt.SortAndFilterRoute(i7.p, i7.n, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SortAndFilterRoute$lambda$8$lambda$7(ShoppingNavAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SortAndFilterRoute$lambda$9(C33747p c33747p, C33744n c33744n, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        SortAndFilterRoute(c33747p, c33744n, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    private static final HttpUrl getDeepLink(C33744n c33744n) {
        String strStringArgOrNull = NavBackStackEntryExtensionsKt.stringArgOrNull(c33744n, "deeplink");
        if (strStringArgOrNull != null) {
            return HttpUrl.INSTANCE.parse(strStringArgOrNull);
        }
        return null;
    }

    public static final void navigateToProductSearchResults(@NotNull C33747p c33747p, C33725d0 c33725d0) {
        Intrinsics.checkNotNullParameter(c33747p, "<this>");
        C33747p.m100233b0(c33747p, C41405k.m130407J(PRODUCT_SEARCH_RESULTS_ROUTE, "{deeplink}", "", false, 4, null), c33725d0, null, 4, null);
    }

    public static /* synthetic */ void navigateToProductSearchResults$default(C33747p c33747p, C33725d0 c33725d0, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            c33725d0 = null;
        }
        navigateToProductSearchResults(c33747p, c33725d0);
    }

    public static final void navigateToSearchFilters(@NotNull C33747p c33747p) {
        Intrinsics.checkNotNullParameter(c33747p, "<this>");
        C33747p.m100233b0(c33747p, PRODUCT_SEARCH_FILTERS_ROUTE, null, null, 6, null);
    }

    public static final void productSearchResultsGraph(@NotNull C33756y c33756y, @NotNull final C33721b0 navController, final HttpUrl httpUrl, final boolean z14, @NotNull final Function1<? super ShoppingNavAction, Unit> onNavAction) {
        Intrinsics.checkNotNullParameter(c33756y, "<this>");
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(onNavAction, "onNavAction");
        C33756y c33756y2 = new C33756y(c33756y.getProvider(), PRODUCT_SEARCH_RESULTS_ROUTE, NavBackStackEntryExtensionsKt.PRODUCT_SEARCH_RESULTS_GRAPH_ROUTE);
        C36207i.m108290b(c33756y2, PRODUCT_SEARCH_RESULTS_ROUTE, C41062e.m123518e(C33730g.m100094a("deeplink", new Function1() { // from class: com.expedia.productsearchresults.navigation.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProductSearchResultsNavigationKt.productSearchResultsGraph$lambda$2$lambda$1(httpUrl, (C33742m) obj);
            }
        })), null, C76975c.m241306c(-951336205, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.productsearchresults.navigation.ProductSearchResultsNavigationKt$productSearchResultsGraph$2$2
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n backStackEntry, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-951336205, i14, -1, "com.expedia.productsearchresults.navigation.productSearchResultsGraph.<anonymous>.<anonymous> (ProductSearchResultsNavigation.kt:67)");
                }
                ProductSearchResultsNavigationKt.SearchResultRoute(navController, backStackEntry, z14, onNavAction, interfaceC3048a, (i14 << 3) & 112, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 4, null);
        C36207i.m108290b(c33756y2, PRODUCT_SEARCH_FILTERS_ROUTE, null, null, C76975c.m241306c(1587049194, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.productsearchresults.navigation.ProductSearchResultsNavigationKt$productSearchResultsGraph$2$3
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n backStackEntry, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1587049194, i14, -1, "com.expedia.productsearchresults.navigation.productSearchResultsGraph.<anonymous>.<anonymous> (ProductSearchResultsNavigation.kt:78)");
                }
                ProductSearchResultsNavigationKt.SortAndFilterRoute(navController, backStackEntry, onNavAction, interfaceC3048a, (i14 << 3) & 112, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 6, null);
        c33756y.m100427e(c33756y2);
    }

    public static /* synthetic */ void productSearchResultsGraph$default(C33756y c33756y, C33721b0 c33721b0, HttpUrl httpUrl, boolean z14, Function1 function1, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            httpUrl = null;
        }
        if ((i14 & 4) != 0) {
            z14 = false;
        }
        if ((i14 & 8) != 0) {
            function1 = new Function1() { // from class: com.expedia.productsearchresults.navigation.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ProductSearchResultsNavigationKt.productSearchResultsGraph$lambda$0((ShoppingNavAction) obj2);
                }
            };
        }
        productSearchResultsGraph(c33756y, c33721b0, httpUrl, z14, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit productSearchResultsGraph$lambda$0(ShoppingNavAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit productSearchResultsGraph$lambda$2$lambda$1(HttpUrl httpUrl, C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127391m);
        navArgument.m100204c(true);
        navArgument.m100203b(httpUrl != null ? httpUrl.getUrl() : null);
        return Unit.f159932a;
    }
}
