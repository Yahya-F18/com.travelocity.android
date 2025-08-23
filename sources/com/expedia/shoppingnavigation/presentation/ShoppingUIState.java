package com.expedia.shoppingnavigation.presentation;

import androidx.view.C1525t;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.shoppingnavigation.navigation.ShoppingActionRouter;
import kotlin.C33721b0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingUIState.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR$\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010#\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010*\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,\"\u0004\b-\u0010.¨\u0006/"}, m122960d2 = {"Lcom/expedia/shoppingnavigation/presentation/ShoppingUIState;", "", "Li7/b0;", "navController", "Lcom/expedia/shoppingnavigation/navigation/ShoppingActionRouter;", "shoppingActionRouter", "Landroidx/activity/t;", "onBackPressedDispatcher", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "signInLauncher", "<init>", "(Li7/b0;Lcom/expedia/shoppingnavigation/navigation/ShoppingActionRouter;Landroidx/activity/t;Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;)V", "", "navigateBack", "()V", "Li7/b0;", "getNavController", "()Li7/b0;", "Lcom/expedia/shoppingnavigation/navigation/ShoppingActionRouter;", "getShoppingActionRouter", "()Lcom/expedia/shoppingnavigation/navigation/ShoppingActionRouter;", "Landroidx/activity/t;", "getOnBackPressedDispatcher", "()Landroidx/activity/t;", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "getSignInLauncher", "()Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "Lokhttp3/HttpUrl;", "deepLink", "Lokhttp3/HttpUrl;", "getDeepLink", "()Lokhttp3/HttpUrl;", "setDeepLink", "(Lokhttp3/HttpUrl;)V", "", "imageUrl", "Ljava/lang/String;", "getImageUrl", "()Ljava/lang/String;", "setImageUrl", "(Ljava/lang/String;)V", "", "isInternalDeepLink", "Z", "()Z", "setInternalDeepLink", "(Z)V", "shopping-navigation_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ShoppingUIState {
    public static final int $stable = 0;
    private HttpUrl deepLink;
    private String imageUrl;
    private boolean isInternalDeepLink;

    @NotNull
    private final C33721b0 navController;

    @NotNull
    private final C1525t onBackPressedDispatcher;

    @NotNull
    private final ShoppingActionRouter shoppingActionRouter;

    @NotNull
    private final SignInLauncher signInLauncher;

    public ShoppingUIState(@NotNull C33721b0 navController, @NotNull ShoppingActionRouter shoppingActionRouter, @NotNull C1525t onBackPressedDispatcher, @NotNull SignInLauncher signInLauncher) {
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(shoppingActionRouter, "shoppingActionRouter");
        Intrinsics.checkNotNullParameter(onBackPressedDispatcher, "onBackPressedDispatcher");
        Intrinsics.checkNotNullParameter(signInLauncher, "signInLauncher");
        this.navController = navController;
        this.shoppingActionRouter = shoppingActionRouter;
        this.onBackPressedDispatcher = onBackPressedDispatcher;
        this.signInLauncher = signInLauncher;
    }

    public final HttpUrl getDeepLink() {
        return this.deepLink;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    public final C33721b0 getNavController() {
        return this.navController;
    }

    @NotNull
    public final C1525t getOnBackPressedDispatcher() {
        return this.onBackPressedDispatcher;
    }

    @NotNull
    public final ShoppingActionRouter getShoppingActionRouter() {
        return this.shoppingActionRouter;
    }

    @NotNull
    public final SignInLauncher getSignInLauncher() {
        return this.signInLauncher;
    }

    /* renamed from: isInternalDeepLink, reason: from getter */
    public final boolean getIsInternalDeepLink() {
        return this.isInternalDeepLink;
    }

    public final void navigateBack() {
        if (this.navController.m100283f0()) {
            return;
        }
        this.onBackPressedDispatcher.m4808l();
    }

    public final void setDeepLink(HttpUrl httpUrl) {
        this.deepLink = httpUrl;
    }

    public final void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public final void setInternalDeepLink(boolean z14) {
        this.isInternalDeepLink = z14;
    }
}
