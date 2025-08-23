package com.expedia.productdetails.navigation;

import android.net.Uri;
import androidx.compose.foundation.C1882e;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.data.ShoppingStore;
import com.expedia.data.UniversalLocalProviderKt;
import com.expedia.navigation.ShoppingNavAction;
import com.expedia.productdetails.presentation.ProductDetailsScreenKt;
import com.expedia.productdetails.presentation.ProductDetailsViewModel;
import com.expedia.utils.NavBackStackEntryExtensionsKt;
import com.expediagroup.egds.tokens.C18516a;
import kotlin.AbstractC33731g0;
import kotlin.C33721b0;
import kotlin.C33725d0;
import kotlin.C33730g;
import kotlin.C33742m;
import kotlin.C33744n;
import kotlin.C33747p;
import kotlin.C33756y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import p338j7.C36207i;
import p595s4.C67895a;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;

/* compiled from: ProductDetailsNavigation.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u001a1\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b\u001aG\u0010\u0011\u001a\u00020\u0006*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00012\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00060\u000e¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0015\u0010\u0014\u001a\u0004\u0018\u00010\f*\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0001*\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\"\u0014\u0010\u0018\u001a\u00020\u00018\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019\"\u0014\u0010\u001a\u001a\u00020\u00018\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019\"\u0014\u0010\u001b\u001a\u00020\u00018\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019¨\u0006\u001c"}, m122960d2 = {"Li7/p;", "", "uri", "imageUrl", "Li7/d0;", "navOptions", "", "navigateToProductDetails", "(Li7/p;Ljava/lang/String;Ljava/lang/String;Li7/d0;)V", "Li7/y;", "Li7/b0;", "navController", "Lokhttp3/HttpUrl;", "deepLink", "Lkotlin/Function1;", "Lcom/expedia/navigation/ShoppingNavAction;", "onNavAction", "productDetailsRoute", "(Li7/y;Li7/b0;Lokhttp3/HttpUrl;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Li7/n;", "getDeepLink", "(Li7/n;)Lokhttp3/HttpUrl;", "getDetailsImage", "(Li7/n;)Ljava/lang/String;", "PRODUCT_DETAILS_DEEPLINK_ARG", "Ljava/lang/String;", "PRODUCT_DETAILS_IMAGE_ARG", "PRODUCT_DETAILS_ROUTE", "product-details_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ProductDetailsNavigationKt {

    @NotNull
    public static final String PRODUCT_DETAILS_DEEPLINK_ARG = "deeplink";

    @NotNull
    public static final String PRODUCT_DETAILS_IMAGE_ARG = "image";

    @NotNull
    public static final String PRODUCT_DETAILS_ROUTE = "product_details_route?deeplink={deeplink}&image={image}";

    /* JADX INFO: Access modifiers changed from: private */
    public static final HttpUrl getDeepLink(C33744n c33744n) {
        String strStringArgOrNull = NavBackStackEntryExtensionsKt.stringArgOrNull(c33744n, "deeplink");
        if (strStringArgOrNull != null) {
            return HttpUrl.INSTANCE.parse(strStringArgOrNull);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getDetailsImage(C33744n c33744n) {
        String strStringArgOrNull = NavBackStackEntryExtensionsKt.stringArgOrNull(c33744n, PRODUCT_DETAILS_IMAGE_ARG);
        if (strStringArgOrNull == null || strStringArgOrNull.length() <= 0) {
            return null;
        }
        return strStringArgOrNull;
    }

    public static final void navigateToProductDetails(@NotNull C33747p c33747p, @NotNull String uri, String str, C33725d0 c33725d0) {
        Intrinsics.checkNotNullParameter(c33747p, "<this>");
        Intrinsics.checkNotNullParameter(uri, "uri");
        String strEncode = Uri.encode(uri);
        if (strEncode != null) {
            String strM130407J = C41405k.m130407J(PRODUCT_DETAILS_ROUTE, "{deeplink}", strEncode, false, 4, null);
            String strEncode2 = Uri.encode(str);
            if (strEncode2 == null) {
                strEncode2 = "";
            }
            C33747p.m100233b0(c33747p, C41405k.m130407J(strM130407J, "{image}", strEncode2, false, 4, null), c33725d0, null, 4, null);
        }
    }

    public static /* synthetic */ void navigateToProductDetails$default(C33747p c33747p, String str, String str2, C33725d0 c33725d0, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str2 = null;
        }
        if ((i14 & 4) != 0) {
            c33725d0 = null;
        }
        navigateToProductDetails(c33747p, str, str2, c33725d0);
    }

    public static final void productDetailsRoute(@NotNull C33756y c33756y, @NotNull final C33721b0 navController, final HttpUrl httpUrl, final String str, @NotNull final Function1<? super ShoppingNavAction, Unit> onNavAction) {
        Intrinsics.checkNotNullParameter(c33756y, "<this>");
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(onNavAction, "onNavAction");
        C36207i.m108290b(c33756y, PRODUCT_DETAILS_ROUTE, C41063f.m123530q(C33730g.m100094a("deeplink", new Function1() { // from class: com.expedia.productdetails.navigation.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProductDetailsNavigationKt.productDetailsRoute$lambda$2(httpUrl, (C33742m) obj);
            }
        }), C33730g.m100094a(PRODUCT_DETAILS_IMAGE_ARG, new Function1() { // from class: com.expedia.productdetails.navigation.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProductDetailsNavigationKt.productDetailsRoute$lambda$3(str, (C33742m) obj);
            }
        })), null, C76975c.m241306c(576497392, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.productdetails.navigation.ProductDetailsNavigationKt.productDetailsRoute.4
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n backStackEntry, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(576497392, i14, -1, "com.expedia.productdetails.navigation.productDetailsRoute.<anonymous> (ProductDetailsNavigation.kt:71)");
                }
                C33721b0 c33721b0 = navController;
                interfaceC3048a.mo12271u(-1607265371);
                interfaceC3048a.mo12271u(1011071048);
                boolean zMo12268t = interfaceC3048a.mo12268t(backStackEntry);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = c33721b0.m100308y(NavBackStackEntryExtensionsKt.PRODUCT_GRAPH_SHOPPING);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                C33744n c33744n = (C33744n) objMo12199O;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12197N(1890788296);
                C4095g1.c cVarM213168a = C67895a.m213168a(c33744n, interfaceC3048a, 8);
                interfaceC3048a.mo12197N(1729797275);
                AbstractC4086d1 abstractC4086d1M258241d = C81552c.m258241d(ShoppingStore.class, c33744n, null, cVarM213168a, c33744n != null ? c33744n.getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 36936, 0);
                interfaceC3048a.mo12221Z();
                interfaceC3048a.mo12221Z();
                interfaceC3048a.mo12262r();
                ShoppingStore shoppingStore = (ShoppingStore) abstractC4086d1M258241d;
                interfaceC3048a.mo12197N(1890788296);
                InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, C81550a.f337112c);
                if (interfaceC4101i1M258235a == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                C4095g1.c cVarM213168a2 = C67895a.m213168a(interfaceC4101i1M258235a, interfaceC3048a, 8);
                interfaceC3048a.mo12197N(1729797275);
                AbstractC4086d1 abstractC4086d1M258241d2 = C81552c.m258241d(ProductDetailsViewModel.class, interfaceC4101i1M258235a, null, cVarM213168a2, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 36936, 0);
                interfaceC3048a.mo12221Z();
                interfaceC3048a.mo12221Z();
                ProductDetailsViewModel productDetailsViewModel = (ProductDetailsViewModel) abstractC4086d1M258241d2;
                productDetailsViewModel.setUp(shoppingStore, (LineOfBusiness) interfaceC3048a.mo12231e(UniversalLocalProviderKt.getLocalLobProvider()));
                HttpUrl deepLink = ProductDetailsNavigationKt.getDeepLink(backStackEntry);
                if (deepLink != null) {
                    productDetailsViewModel.extractAndStoreParamsFromUrl(deepLink);
                    NavBackStackEntryExtensionsKt.removeArg(backStackEntry, "deeplink");
                }
                String detailsImage = ProductDetailsNavigationKt.getDetailsImage(backStackEntry);
                if (detailsImage != null) {
                    productDetailsViewModel.setDetailsImage(detailsImage);
                    NavBackStackEntryExtensionsKt.removeArg(backStackEntry, ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
                }
                productDetailsViewModel.fetchProductTemplate();
                ProductDetailsScreenKt.ProductDetailsRoute(productDetailsViewModel, C1882e.m6778d(Modifier.INSTANCE, C18516a.f60310a.m46865F0(interfaceC3048a, C18516a.f60311b), null, 2, null), onNavAction, interfaceC3048a, 0, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 4, null);
    }

    public static /* synthetic */ void productDetailsRoute$default(C33756y c33756y, C33721b0 c33721b0, HttpUrl httpUrl, String str, Function1 function1, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            httpUrl = null;
        }
        if ((i14 & 4) != 0) {
            str = null;
        }
        if ((i14 & 8) != 0) {
            function1 = new Function1() { // from class: com.expedia.productdetails.navigation.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ProductDetailsNavigationKt.productDetailsRoute$lambda$1((ShoppingNavAction) obj2);
                }
            };
        }
        productDetailsRoute(c33756y, c33721b0, httpUrl, str, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit productDetailsRoute$lambda$1(ShoppingNavAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit productDetailsRoute$lambda$2(HttpUrl httpUrl, C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127391m);
        navArgument.m100204c(true);
        navArgument.m100203b(httpUrl != null ? httpUrl.getUrl() : null);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit productDetailsRoute$lambda$3(String str, C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127391m);
        navArgument.m100204c(true);
        navArgument.m100203b(str);
        return Unit.f159932a;
    }
}
