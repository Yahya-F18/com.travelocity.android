package com.expedia.shoppingnavigation.presentation;

import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ShoppingUIState.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a9\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Landroid/content/Intent;", CancelUrlParams.intent, "Li7/b0;", "navController", "Lcom/expedia/shoppingnavigation/navigation/ShoppingActionRouter;", "shoppingActionRouter", "Landroidx/activity/t;", "onBackPressedDispatcher", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "signInLauncher", "Lcom/expedia/shoppingnavigation/presentation/ShoppingUIState;", "rememberShoppingAppState", "(Landroid/content/Intent;Li7/b0;Lcom/expedia/shoppingnavigation/navigation/ShoppingActionRouter;Landroidx/activity/t;Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;Landroidx/compose/runtime/a;II)Lcom/expedia/shoppingnavigation/presentation/ShoppingUIState;", "shopping-navigation_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ShoppingUIStateKt {
    /* JADX WARN: Removed duplicated region for block: B:12:0x004e  */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.expedia.shoppingnavigation.presentation.ShoppingUIState rememberShoppingAppState(@org.jetbrains.annotations.NotNull android.content.Intent r2, kotlin.C33721b0 r3, @org.jetbrains.annotations.NotNull com.expedia.shoppingnavigation.navigation.ShoppingActionRouter r4, @org.jetbrains.annotations.NotNull androidx.view.C1525t r5, @org.jetbrains.annotations.NotNull com.expedia.bookings.androidcommon.signin.SignInLauncher r6, androidx.compose.runtime.InterfaceC3048a r7, int r8, int r9) {
        /*
            java.lang.String r0 = "intent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "shoppingActionRouter"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "onBackPressedDispatcher"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "signInLauncher"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r0 = -141271435(0xfffffffff7945e75, float:-6.0185606E33)
            r7.mo12271u(r0)
            r9 = r9 & 2
            if (r9 == 0) goto L25
            r3 = 0
            i7.j0[] r9 = new kotlin.AbstractC33737j0[r3]
            i7.b0 r3 = p338j7.C36208j.m108295e(r9, r7, r3)
        L25:
            boolean r9 = androidx.compose.runtime.C3049b.m12463J()
            if (r9 == 0) goto L31
            r9 = -1
            java.lang.String r1 = "com.expedia.shoppingnavigation.presentation.rememberShoppingAppState (ShoppingUIState.kt:24)"
            androidx.compose.runtime.C3049b.m12472S(r0, r8, r9, r1)
        L31:
            r8 = 1668055048(0x636c8008, float:4.3626572E21)
            r7.mo12271u(r8)
            boolean r8 = r7.mo12268t(r3)
            boolean r9 = r7.mo12268t(r5)
            r8 = r8 | r9
            java.lang.Object r9 = r7.mo12199O()
            if (r8 != 0) goto L4e
            androidx.compose.runtime.a$a r8 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
            java.lang.Object r8 = r8.m12453a()
            if (r9 != r8) goto L6d
        L4e:
            com.expedia.shoppingnavigation.presentation.ShoppingUIState r9 = new com.expedia.shoppingnavigation.presentation.ShoppingUIState
            r9.<init>(r3, r4, r5, r6)
            com.expedia.shoppingnavigation.ShoppingNavigationActivity$Companion r3 = com.expedia.shoppingnavigation.ShoppingNavigationActivity.INSTANCE
            okhttp3.HttpUrl r4 = r3.getShoppingActivityDeepLink(r2)
            r9.setDeepLink(r4)
            java.lang.String r4 = r3.getShoppingActivityImageUrl(r2)
            r9.setImageUrl(r4)
            boolean r2 = r3.getShoppingActivityIsInternalDeepLink(r2)
            r9.setInternalDeepLink(r2)
            r7.mo12187I(r9)
        L6d:
            com.expedia.shoppingnavigation.presentation.ShoppingUIState r9 = (com.expedia.shoppingnavigation.presentation.ShoppingUIState) r9
            r7.mo12262r()
            boolean r2 = androidx.compose.runtime.C3049b.m12463J()
            if (r2 == 0) goto L7b
            androidx.compose.runtime.C3049b.m12471R()
        L7b:
            r7.mo12262r()
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.shoppingnavigation.presentation.ShoppingUIStateKt.rememberShoppingAppState(android.content.Intent, i7.b0, com.expedia.shoppingnavigation.navigation.ShoppingActionRouter, androidx.activity.t, com.expedia.bookings.androidcommon.signin.SignInLauncher, androidx.compose.runtime.a, int, int):com.expedia.shoppingnavigation.presentation.ShoppingUIState");
    }
}
