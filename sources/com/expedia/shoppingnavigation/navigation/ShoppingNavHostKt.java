package com.expedia.shoppingnavigation.navigation;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.ComponentActivity;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.data.SnackbarModel;
import com.expedia.navigation.ShoppingNavAction;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expedia.productsearchresults.navigation.ProductSearchResultsNavigationKt;
import com.expedia.shoppingnavigation.navigation.ShoppingNavHostKt;
import com.expedia.shoppingnavigation.presentation.ShoppingUIState;
import com.expedia.utils.NavBackStackEntryExtensionsKt;
import kotlin.C33721b0;
import kotlin.C33756y;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: ShoppingNavHost.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aO\u0010\f\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007H\u0007¢\u0006\u0004\b\f\u0010\r\u001a[\u0010\u0018\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u001a\b\u0002\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a'\u0010\u001d\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a/\u0010!\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u0012H\u0002¢\u0006\u0004\b!\u0010\"\u001a'\u0010$\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020#2\u0006\u0010 \u001a\u00020\u0012H\u0002¢\u0006\u0004\b$\u0010%\u001a'\u0010'\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020&2\u0006\u0010 \u001a\u00020\u0012H\u0002¢\u0006\u0004\b'\u0010(\u001a'\u0010*\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020)2\u0006\u0010 \u001a\u00020\u0012H\u0002¢\u0006\u0004\b*\u0010+\u001a\u0017\u0010-\u001a\u00020,2\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b-\u0010.\"\u0014\u0010/\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b/\u00100\"\u0014\u00101\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b1\u00100¨\u00062"}, m122960d2 = {"Lcom/expedia/shoppingnavigation/presentation/ShoppingUIState;", "shoppingUIState", "Landroidx/compose/ui/Modifier;", "modifier", "", "startGraphDestination", "startScreen", "Lkotlin/Function2;", "Lcom/expedia/data/SnackbarModel;", "Ll2/h;", "", "onShowSnackbar", "ShoppingNavHost", "(Lcom/expedia/shoppingnavigation/presentation/ShoppingUIState;Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Landroid/content/Context;", "context", "Lcom/expedia/navigation/ShoppingNavAction;", "shoppingNavAction", "Lcom/expedia/shoppingnavigation/navigation/ShoppingActionRouter;", "shoppingActionRouter", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "signInLauncher", "Li7/b0;", "navController", "handleShoppingNavAction", "(Landroid/content/Context;Lcom/expedia/navigation/ShoppingNavAction;Lcom/expedia/shoppingnavigation/navigation/ShoppingActionRouter;Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;Lcom/expedia/shoppingnavigation/presentation/ShoppingUIState;Li7/b0;Lkotlin/jvm/functions/Function2;)V", "Lcom/expedia/navigation/ShoppingNavAction$NavigateBackToLegacySRP;", "action", "uiState", "handleNavigateBackToLegacySRP", "(Landroid/content/Context;Lcom/expedia/navigation/ShoppingNavAction$NavigateBackToLegacySRP;Lcom/expedia/shoppingnavigation/presentation/ShoppingUIState;)V", "Lcom/expedia/navigation/ShoppingNavAction$NavigateToProductDetails;", "router", "handleNavigateToProductDetails", "(Landroid/content/Context;Lcom/expedia/navigation/ShoppingNavAction$NavigateToProductDetails;Li7/b0;Lcom/expedia/shoppingnavigation/navigation/ShoppingActionRouter;)V", "Lcom/expedia/navigation/ShoppingNavAction$NavigateToDeeplink;", "handleDeeplink", "(Landroid/content/Context;Lcom/expedia/navigation/ShoppingNavAction$NavigateToDeeplink;Lcom/expedia/shoppingnavigation/navigation/ShoppingActionRouter;)V", "Lcom/expedia/navigation/ShoppingNavAction$NavigateToMerchWebView;", "handleNavigateToMerchWebView", "(Landroid/content/Context;Lcom/expedia/navigation/ShoppingNavAction$NavigateToMerchWebView;Lcom/expedia/shoppingnavigation/navigation/ShoppingActionRouter;)V", "Lcom/expedia/navigation/ShoppingNavAction$NavigateToWebViewWithStringTitle;", "handleNavigateToWebViewWithStringTitle", "(Landroid/content/Context;Lcom/expedia/navigation/ShoppingNavAction$NavigateToWebViewWithStringTitle;Lcom/expedia/shoppingnavigation/navigation/ShoppingActionRouter;)V", "Landroid/content/Intent;", "createNavIntentToLegacySRP", "(Lcom/expedia/navigation/ShoppingNavAction$NavigateBackToLegacySRP;)Landroid/content/Intent;", "SEARCH_PARAMS_FROM_PDP_CONTAINER", "Ljava/lang/String;", "FILTER_PARAMS_FROM_PDP_CONTAINER", "shopping-navigation_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ShoppingNavHostKt {

    @NotNull
    public static final String FILTER_PARAMS_FROM_PDP_CONTAINER = "filterParamsPDPContainer";

    @NotNull
    public static final String SEARCH_PARAMS_FROM_PDP_CONTAINER = "searchParamsPDPContainer";

    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ShoppingNavHost(@org.jetbrains.annotations.NotNull final com.expedia.shoppingnavigation.presentation.ShoppingUIState r17, androidx.compose.p019ui.Modifier r18, java.lang.String r19, java.lang.String r20, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super com.expedia.data.SnackbarModel, ? super p396l2.C42759h, kotlin.Unit> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.shoppingnavigation.navigation.ShoppingNavHostKt.ShoppingNavHost(com.expedia.shoppingnavigation.presentation.ShoppingUIState, androidx.compose.ui.Modifier, java.lang.String, java.lang.String, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShoppingNavHost$lambda$3$lambda$2(String str, final C33721b0 c33721b0, final ShoppingUIState shoppingUIState, final Context context, final ShoppingActionRouter shoppingActionRouter, final SignInLauncher signInLauncher, final Function2 function2, C33756y NavHost) {
        Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
        C33756y c33756y = new C33756y(NavHost.getProvider(), str, NavBackStackEntryExtensionsKt.PRODUCT_GRAPH_SHOPPING);
        ShoppingNavGraphKt.shoppingNavGraph(c33756y, c33721b0, shoppingUIState, new Function1() { // from class: d93.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ShoppingNavHostKt.ShoppingNavHost$lambda$3$lambda$2$lambda$1$lambda$0(context, shoppingActionRouter, signInLauncher, shoppingUIState, c33721b0, function2, (ShoppingNavAction) obj);
            }
        });
        NavHost.m100427e(c33756y);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShoppingNavHost$lambda$3$lambda$2$lambda$1$lambda$0(Context context, ShoppingActionRouter shoppingActionRouter, SignInLauncher signInLauncher, ShoppingUIState shoppingUIState, C33721b0 c33721b0, Function2 function2, ShoppingNavAction shoppingNavAction) {
        Intrinsics.checkNotNullParameter(shoppingNavAction, "shoppingNavAction");
        handleShoppingNavAction(context, shoppingNavAction, shoppingActionRouter, signInLauncher, shoppingUIState, c33721b0, function2);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShoppingNavHost$lambda$4(ShoppingUIState shoppingUIState, Modifier modifier, String str, String str2, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        ShoppingNavHost(shoppingUIState, modifier, str, str2, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    public static final Intent createNavIntentToLegacySRP(@NotNull ShoppingNavAction.NavigateBackToLegacySRP action) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intent intent = new Intent();
        intent.putExtra(SEARCH_PARAMS_FROM_PDP_CONTAINER, action.getLodgingSearchParams());
        intent.putExtra(FILTER_PARAMS_FROM_PDP_CONTAINER, action.getUniversalFilterParams());
        return intent;
    }

    private static final void handleDeeplink(Context context, ShoppingNavAction.NavigateToDeeplink navigateToDeeplink, ShoppingActionRouter shoppingActionRouter) {
        shoppingActionRouter.handleNavigationToDeeplink(context, Uri.parse(navigateToDeeplink.getUrl()), navigateToDeeplink.getShouldPlayAnimation(), navigateToDeeplink.getOpenLaunchScreenOnBack(), navigateToDeeplink.getSavePreviousHotelPage(), navigateToDeeplink.isInternalDeepLink());
    }

    private static final void handleNavigateBackToLegacySRP(Context context, ShoppingNavAction.NavigateBackToLegacySRP navigateBackToLegacySRP, ShoppingUIState shoppingUIState) {
        ComponentActivity componentActivity = context instanceof ComponentActivity ? (ComponentActivity) context : null;
        if (componentActivity != null) {
            componentActivity.setResult(-1, createNavIntentToLegacySRP(navigateBackToLegacySRP));
        }
        shoppingUIState.navigateBack();
    }

    private static final void handleNavigateToMerchWebView(Context context, ShoppingNavAction.NavigateToMerchWebView navigateToMerchWebView, ShoppingActionRouter shoppingActionRouter) {
        shoppingActionRouter.handleNavigationToMerchWebView(context, navigateToMerchWebView.getTitle(), navigateToMerchWebView.getUrl());
    }

    private static final void handleNavigateToProductDetails(Context context, ShoppingNavAction.NavigateToProductDetails navigateToProductDetails, C33721b0 c33721b0, ShoppingActionRouter shoppingActionRouter) {
        if (navigateToProductDetails.getTnlIsNativePDP()) {
            ProductDetailsNavigationKt.navigateToProductDetails$default(c33721b0, navigateToProductDetails.getUrl(), navigateToProductDetails.getImageUrl(), null, 4, null);
        } else {
            shoppingActionRouter.handleLinkAction(context, navigateToProductDetails.getUrl());
        }
    }

    private static final void handleNavigateToWebViewWithStringTitle(Context context, ShoppingNavAction.NavigateToWebViewWithStringTitle navigateToWebViewWithStringTitle, ShoppingActionRouter shoppingActionRouter) {
        shoppingActionRouter.handleNavigationToWebViewWithStringTitle(context, navigateToWebViewWithStringTitle.getTitle(), navigateToWebViewWithStringTitle.getUrl());
    }

    public static final void handleShoppingNavAction(@NotNull Context context, @NotNull ShoppingNavAction shoppingNavAction, @NotNull ShoppingActionRouter shoppingActionRouter, @NotNull SignInLauncher signInLauncher, @NotNull ShoppingUIState shoppingUIState, @NotNull C33721b0 navController, @NotNull Function2<? super SnackbarModel, ? super C42759h, Unit> onShowSnackbar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shoppingNavAction, "shoppingNavAction");
        Intrinsics.checkNotNullParameter(shoppingActionRouter, "shoppingActionRouter");
        Intrinsics.checkNotNullParameter(signInLauncher, "signInLauncher");
        Intrinsics.checkNotNullParameter(shoppingUIState, "shoppingUIState");
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(onShowSnackbar, "onShowSnackbar");
        if (shoppingNavAction instanceof ShoppingNavAction.NavigateBack) {
            shoppingUIState.navigateBack();
            return;
        }
        if (shoppingNavAction instanceof ShoppingNavAction.NavigateBackToLegacySRP) {
            handleNavigateBackToLegacySRP(context, (ShoppingNavAction.NavigateBackToLegacySRP) shoppingNavAction, shoppingUIState);
            return;
        }
        if (shoppingNavAction instanceof ShoppingNavAction.NavigateToProductSearchResults) {
            ProductSearchResultsNavigationKt.navigateToProductSearchResults$default(navController, null, 1, null);
            return;
        }
        if (shoppingNavAction instanceof ShoppingNavAction.NavigateToProductSearchFilters) {
            ProductSearchResultsNavigationKt.navigateToSearchFilters(navController);
            return;
        }
        if (shoppingNavAction instanceof ShoppingNavAction.NavigateToProductDetails) {
            handleNavigateToProductDetails(context, (ShoppingNavAction.NavigateToProductDetails) shoppingNavAction, navController, shoppingActionRouter);
            return;
        }
        if (shoppingNavAction instanceof ShoppingNavAction.NavigateToLink) {
            shoppingActionRouter.handleLinkAction(context, ((ShoppingNavAction.NavigateToLink) shoppingNavAction).getUrl());
            return;
        }
        if (shoppingNavAction instanceof ShoppingNavAction.NavigateToSignInSignUp) {
            shoppingActionRouter.handleNavigationToSignIn((ShoppingNavAction.NavigateToSignInSignUp) shoppingNavAction, signInLauncher, context);
            return;
        }
        if (shoppingNavAction instanceof ShoppingNavAction.NavigateToDeeplink) {
            handleDeeplink(context, (ShoppingNavAction.NavigateToDeeplink) shoppingNavAction, shoppingActionRouter);
            return;
        }
        if (shoppingNavAction instanceof ShoppingNavAction.NavigateToMerchWebView) {
            handleNavigateToMerchWebView(context, (ShoppingNavAction.NavigateToMerchWebView) shoppingNavAction, shoppingActionRouter);
            return;
        }
        if (shoppingNavAction instanceof ShoppingNavAction.NavigateToWebViewWithStringTitle) {
            handleNavigateToWebViewWithStringTitle(context, (ShoppingNavAction.NavigateToWebViewWithStringTitle) shoppingNavAction, shoppingActionRouter);
            return;
        }
        if (shoppingNavAction instanceof ShoppingNavAction.ShowSnackbar) {
            ShoppingNavAction.ShowSnackbar showSnackbar = (ShoppingNavAction.ShowSnackbar) shoppingNavAction;
            onShowSnackbar.invoke(showSnackbar.getSnackbarModel(), C42759h.m134760k(showSnackbar.m280020getBottomMarginD9Ej5fM()));
        } else if (shoppingNavAction instanceof ShoppingNavAction.NavigateToProductDetailsFromPDP) {
            shoppingActionRouter.handleNavigateToProductDetailsFromPDP(context, (ShoppingNavAction.NavigateToProductDetailsFromPDP) shoppingNavAction);
        } else if (shoppingNavAction instanceof ShoppingNavAction.NavigateToCheckout) {
            shoppingActionRouter.handleNavigateToCheckout(context, (ShoppingNavAction.NavigateToCheckout) shoppingNavAction);
        } else if (!(shoppingNavAction instanceof ShoppingNavAction.NavigateNoAction)) {
            throw new NoWhenBranchMatchedException();
        }
    }

    public static /* synthetic */ void handleShoppingNavAction$default(Context context, ShoppingNavAction shoppingNavAction, ShoppingActionRouter shoppingActionRouter, SignInLauncher signInLauncher, ShoppingUIState shoppingUIState, C33721b0 c33721b0, Function2 function2, int i14, Object obj) {
        if ((i14 & 64) != 0) {
            function2 = new Function2() { // from class: d93.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return ShoppingNavHostKt.handleShoppingNavAction$lambda$5((SnackbarModel) obj2, (C42759h) obj3);
                }
            };
        }
        handleShoppingNavAction(context, shoppingNavAction, shoppingActionRouter, signInLauncher, shoppingUIState, c33721b0, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleShoppingNavAction$lambda$5(SnackbarModel snackbarModel, C42759h c42759h) {
        Intrinsics.checkNotNullParameter(snackbarModel, "<unused var>");
        return Unit.f159932a;
    }
}
