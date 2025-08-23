package com.expedia.productcompare.navigation;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.navigation.ShoppingNavAction;
import com.expedia.productcompare.presentation.ProductCompareTableScreenKt;
import com.expedia.productcompare.presentation.ProductCompareTableViewModel;
import com.expedia.utils.NavBackStackEntryExtensionsKt;
import kotlin.AbstractC33731g0;
import kotlin.C33721b0;
import kotlin.C33730g;
import kotlin.C33742m;
import kotlin.C33744n;
import kotlin.C33756y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import p338j7.C36207i;
import p595s4.C67895a;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;

/* compiled from: PropertyCompareNavigation.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a;\u0010\t\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\n\u001a\u0015\u0010\f\u001a\u0004\u0018\u00010\u0003*\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\r\"\u0014\u0010\u000f\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0011\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Li7/y;", "Li7/b0;", "navController", "Lokhttp3/HttpUrl;", "deepLink", "Lkotlin/Function1;", "Lcom/expedia/navigation/ShoppingNavAction;", "", "onNavAction", "productCompareTableRoute", "(Li7/y;Li7/b0;Lokhttp3/HttpUrl;Lkotlin/jvm/functions/Function1;)V", "Li7/n;", "getDeepLink", "(Li7/n;)Lokhttp3/HttpUrl;", "", "PRODUCT_COMPARE_DEEPLINK_ARG", "Ljava/lang/String;", "PRODUCT_COMPARE_ROUTE", "product-compare_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PropertyCompareNavigationKt {

    @NotNull
    public static final String PRODUCT_COMPARE_DEEPLINK_ARG = "deeplink";

    @NotNull
    public static final String PRODUCT_COMPARE_ROUTE = "product_compare_route?deeplink={deeplink}";

    /* JADX INFO: Access modifiers changed from: private */
    public static final HttpUrl getDeepLink(C33744n c33744n) {
        String strStringArgOrNull = NavBackStackEntryExtensionsKt.stringArgOrNull(c33744n, "deeplink");
        if (strStringArgOrNull != null) {
            return HttpUrl.INSTANCE.parse(strStringArgOrNull);
        }
        return null;
    }

    public static final void productCompareTableRoute(@NotNull C33756y c33756y, @NotNull C33721b0 navController, final HttpUrl httpUrl, @NotNull final Function1<? super ShoppingNavAction, Unit> onNavAction) {
        Intrinsics.checkNotNullParameter(c33756y, "<this>");
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(onNavAction, "onNavAction");
        C36207i.m108290b(c33756y, PRODUCT_COMPARE_ROUTE, C41062e.m123518e(C33730g.m100094a("deeplink", new Function1() { // from class: com.expedia.productcompare.navigation.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PropertyCompareNavigationKt.productCompareTableRoute$lambda$1(httpUrl, (C33742m) obj);
            }
        })), null, C76975c.m241306c(-579544366, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.productcompare.navigation.PropertyCompareNavigationKt.productCompareTableRoute.3
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n backStackEntry, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-579544366, i14, -1, "com.expedia.productcompare.navigation.productCompareTableRoute.<anonymous> (PropertyCompareNavigation.kt:38)");
                }
                interfaceC3048a.mo12197N(1890788296);
                InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, C81550a.f337112c);
                if (interfaceC4101i1M258235a == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                C4095g1.c cVarM213168a = C67895a.m213168a(interfaceC4101i1M258235a, interfaceC3048a, 8);
                interfaceC3048a.mo12197N(1729797275);
                AbstractC4086d1 abstractC4086d1M258241d = C81552c.m258241d(ProductCompareTableViewModel.class, interfaceC4101i1M258235a, null, cVarM213168a, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 36936, 0);
                interfaceC3048a.mo12221Z();
                interfaceC3048a.mo12221Z();
                ProductCompareTableViewModel productCompareTableViewModel = (ProductCompareTableViewModel) abstractC4086d1M258241d;
                HttpUrl deepLink = PropertyCompareNavigationKt.getDeepLink(backStackEntry);
                if (deepLink != null) {
                    productCompareTableViewModel.extractAndStoreParamsFromUrl$product_compare_release(deepLink);
                }
                ProductCompareTableScreenKt.ProductCompareTableRoute(productCompareTableViewModel, onNavAction, interfaceC3048a, 0, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 4, null);
    }

    public static /* synthetic */ void productCompareTableRoute$default(C33756y c33756y, C33721b0 c33721b0, HttpUrl httpUrl, Function1 function1, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            httpUrl = null;
        }
        if ((i14 & 4) != 0) {
            function1 = new Function1() { // from class: com.expedia.productcompare.navigation.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return PropertyCompareNavigationKt.productCompareTableRoute$lambda$0((ShoppingNavAction) obj2);
                }
            };
        }
        productCompareTableRoute(c33756y, c33721b0, httpUrl, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit productCompareTableRoute$lambda$0(ShoppingNavAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit productCompareTableRoute$lambda$1(HttpUrl httpUrl, C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127391m);
        navArgument.m100204c(true);
        navArgument.m100203b(httpUrl != null ? httpUrl.getUrl() : null);
        return Unit.f159932a;
    }
}
