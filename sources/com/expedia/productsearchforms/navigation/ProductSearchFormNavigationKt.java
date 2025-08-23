package com.expedia.productsearchforms.navigation;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.C1995c2;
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
import com.expedia.data.UniversalSearchParams;
import com.expedia.navigation.ShoppingNavAction;
import com.expedia.productsearchforms.navigation.ProductSearchFormNavigationKt;
import com.expedia.productsearchforms.presentation.ProductSearchFormScreenKt;
import com.expedia.productsearchforms.presentation.ProductSearchFormViewModel;
import com.expedia.utils.NavBackStackEntryExtensionsKt;
import com.expediagroup.egds.tokens.C18516a;
import kotlin.C33721b0;
import kotlin.C33744n;
import kotlin.C33756y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p338j7.C36207i;
import p595s4.C67895a;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;

/* compiled from: ProductSearchFormNavigation.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a/\u0010\u0007\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\b\"\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Li7/y;", "Li7/b0;", "navController", "Lkotlin/Function1;", "Lcom/expedia/navigation/ShoppingNavAction;", "", "onNavAction", "productSearchFormsRoute", "(Li7/y;Li7/b0;Lkotlin/jvm/functions/Function1;)V", "", "PRODUCT_SEARCH_FORMS_ROUTE", "Ljava/lang/String;", "product-search-forms_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ProductSearchFormNavigationKt {

    @NotNull
    public static final String PRODUCT_SEARCH_FORMS_ROUTE = "product_search_form_route";

    /* compiled from: ProductSearchFormNavigation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.productsearchforms.navigation.ProductSearchFormNavigationKt$productSearchFormsRoute$2 */
    public static final class C174152 implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ C33721b0 $navController;
        final /* synthetic */ Function1<ShoppingNavAction, Unit> $onNavAction;

        /* JADX WARN: Multi-variable type inference failed */
        public C174152(C33721b0 c33721b0, Function1<? super ShoppingNavAction, Unit> function1) {
            this.$navController = c33721b0;
            this.$onNavAction = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(ShoppingStore shoppingStore, Function1 function1, ShoppingNavAction action) {
            Intrinsics.checkNotNullParameter(action, "action");
            if (action instanceof ShoppingNavAction.NavigateToProductSearchResults) {
                shoppingStore.updateSearchParams(((ShoppingNavAction.NavigateToProductSearchResults) action).getUniversalSearchParams());
            }
            function1.invoke(action);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(c33744n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(C33744n backStackEntry, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
            if (C3049b.m12463J()) {
                C3049b.m12472S(364552026, i14, -1, "com.expedia.productsearchforms.navigation.productSearchFormsRoute.<anonymous> (ProductSearchFormNavigation.kt:24)");
            }
            C33721b0 c33721b0 = this.$navController;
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
            final ShoppingStore shoppingStore = (ShoppingStore) abstractC4086d1M258241d;
            UniversalSearchParams defaultUniversalSearchParams = shoppingStore.setDefaultUniversalSearchParams((LineOfBusiness) interfaceC3048a.mo12231e(UniversalLocalProviderKt.getLocalLobProvider()));
            interfaceC3048a.mo12197N(1890788296);
            InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, C81550a.f337112c);
            if (interfaceC4101i1M258235a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            C4095g1.c cVarM213168a2 = C67895a.m213168a(interfaceC4101i1M258235a, interfaceC3048a, 8);
            interfaceC3048a.mo12197N(1729797275);
            AbstractC4086d1 abstractC4086d1M258241d2 = C81552c.m258241d(ProductSearchFormViewModel.class, interfaceC4101i1M258235a, null, cVarM213168a2, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 36936, 0);
            interfaceC3048a.mo12221Z();
            interfaceC3048a.mo12221Z();
            ProductSearchFormViewModel productSearchFormViewModel = (ProductSearchFormViewModel) abstractC4086d1M258241d2;
            interfaceC3048a.mo12271u(712413507);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(shoppingStore) | interfaceC3048a.mo12268t(this.$onNavAction);
            final Function1<ShoppingNavAction, Unit> function1 = this.$onNavAction;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.productsearchforms.navigation.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ProductSearchFormNavigationKt.C174152.invoke$lambda$1$lambda$0(shoppingStore, function1, (ShoppingNavAction) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            ProductSearchFormScreenKt.ProductSearchFormRoute(productSearchFormViewModel, defaultUniversalSearchParams, C1995c2.m7308f(C1882e.m6778d(Modifier.INSTANCE, C18516a.f60310a.m46865F0(interfaceC3048a, C18516a.f60311b), null, 2, null)), (Function1) objMo12199O2, interfaceC3048a, UniversalSearchParams.$stable << 3, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public static final void productSearchFormsRoute(@NotNull C33756y c33756y, @NotNull C33721b0 navController, @NotNull Function1<? super ShoppingNavAction, Unit> onNavAction) {
        Intrinsics.checkNotNullParameter(c33756y, "<this>");
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(onNavAction, "onNavAction");
        C36207i.m108290b(c33756y, PRODUCT_SEARCH_FORMS_ROUTE, null, null, C76975c.m241306c(364552026, true, new C174152(navController, onNavAction)), 6, null);
    }

    public static /* synthetic */ void productSearchFormsRoute$default(C33756y c33756y, C33721b0 c33721b0, Function1 function1, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            function1 = new Function1() { // from class: com.expedia.productsearchforms.navigation.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ProductSearchFormNavigationKt.productSearchFormsRoute$lambda$0((ShoppingNavAction) obj2);
                }
            };
        }
        productSearchFormsRoute(c33756y, c33721b0, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit productSearchFormsRoute$lambda$0(ShoppingNavAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }
}
