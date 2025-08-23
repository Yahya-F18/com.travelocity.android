package com.expedia.shoppingnavigation.presentation;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.data.SnackbarModel;
import com.expedia.productsearchforms.navigation.ProductSearchFormNavigationKt;
import com.expedia.shoppingnavigation.navigation.ShoppingNavHostKt;
import com.expedia.shoppingnavigation.presentation.ShoppingAppKt;
import com.expedia.utils.NavBackStackEntryExtensionsKt;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;

/* compiled from: ShoppingApp.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/shoppingnavigation/presentation/ShoppingUIState;", "shoppingUIState", "", "startGraphDestination", "startScreen", "", "ShoppingApp", "(Lcom/expedia/shoppingnavigation/presentation/ShoppingUIState;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "shopping-navigation_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ShoppingAppKt {

    /* compiled from: ShoppingApp.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.shoppingnavigation.presentation.ShoppingAppKt$ShoppingApp$1 */
    public static final class C179901 implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ ShoppingAppState $appState;
        final /* synthetic */ ShoppingUIState $shoppingUIState;
        final /* synthetic */ String $startGraphDestination;
        final /* synthetic */ String $startScreen;

        public C179901(ShoppingUIState shoppingUIState, String str, String str2, ShoppingAppState shoppingAppState) {
            this.$shoppingUIState = shoppingUIState;
            this.$startGraphDestination = str;
            this.$startScreen = str2;
            this.$appState = shoppingAppState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(ShoppingAppState shoppingAppState, SnackbarModel snackbar, C42759h c42759h) {
            Intrinsics.checkNotNullParameter(snackbar, "snackbar");
            shoppingAppState.m280068showSnackbar3ABfNKs(snackbar, c42759h.m134769v());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC2006f1 padding, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(padding, "padding");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(padding) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1507608261, i14, -1, "com.expedia.shoppingnavigation.presentation.ShoppingApp.<anonymous> (ShoppingApp.kt:18)");
            }
            Modifier modifierM7347j = C1998d1.m7347j(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), padding);
            ShoppingUIState shoppingUIState = this.$shoppingUIState;
            String str = this.$startGraphDestination;
            String str2 = this.$startScreen;
            interfaceC3048a.mo12271u(-1445816842);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$appState);
            final ShoppingAppState shoppingAppState = this.$appState;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function2() { // from class: com.expedia.shoppingnavigation.presentation.b
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ShoppingAppKt.C179901.invoke$lambda$1$lambda$0(shoppingAppState, (SnackbarModel) obj, (C42759h) obj2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            ShoppingNavHostKt.ShoppingNavHost(shoppingUIState, modifierM7347j, str, str2, (Function2) objMo12199O, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public static final void ShoppingApp(@NotNull final ShoppingUIState shoppingUIState, String str, String str2, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(shoppingUIState, "shoppingUIState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1058081558);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(shoppingUIState) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str2) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                str = NavBackStackEntryExtensionsKt.PRODUCT_GRAPH_SHOPPING;
            }
            if (i18 != 0) {
                str2 = ProductSearchFormNavigationKt.PRODUCT_SEARCH_FORMS_ROUTE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1058081558, i16, -1, "com.expedia.shoppingnavigation.presentation.ShoppingApp (ShoppingApp.kt:15)");
            }
            ShoppingAppState shoppingAppStateRememberShoppingAppState = ShoppingAppStateKt.rememberShoppingAppState(interfaceC3048aMo12172C, 0);
            ShoppingScaffoldKt.ShoppingScaffold(shoppingAppStateRememberShoppingAppState, C76975c.m241308e(-1507608261, true, new C179901(shoppingUIState, str, str2, shoppingAppStateRememberShoppingAppState), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final String str3 = str;
        final String str4 = str2;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.shoppingnavigation.presentation.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ShoppingAppKt.ShoppingApp$lambda$0(shoppingUIState, str3, str4, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShoppingApp$lambda$0(ShoppingUIState shoppingUIState, String str, String str2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        ShoppingApp(shoppingUIState, str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
