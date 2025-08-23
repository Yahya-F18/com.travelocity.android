package com.expedia.bookings.tripplanning.wishlist;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.expedia.bookings.androidcommon.navigation.DeepLinkIntentFactory;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.jacoco.NoTestCoverageGenerated;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.sdui.wishlist.WishlistRouter;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.l45;
import org.jetbrains.annotations.NotNull;
import p183dn.DestinationWishListResponse;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: WishlistRouterImpl.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001BD\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0012H\u0017¢\u0006\u0004\b\u001e\u0010\u001dJ\u001f\u0010!\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001fH\u0017¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010%R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010&R%\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010'R\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010,\u001a\u00020+8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006."}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/wishlist/WishlistRouterImpl;", "Lcom/expedia/bookings/sdui/wishlist/WishlistRouter;", "Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;", "deepLink", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "userStateManager", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "navUtilsWrapper", "Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lmd0/l45;", "Ldn/v4;", "Lkotlin/jvm/JvmSuppressWildcards;", "wishlistEntryPointRepo", "<init>", "(Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;)V", "Lkotlin/Function0;", "", "completion", "onLoginAttemptComplete", "(Lkotlin/jvm/functions/Function0;)V", "Landroid/content/Intent;", "linkIntent", "Landroid/content/Context;", "context", "navigate", "(Landroid/content/Intent;Landroid/content/Context;)V", "onDestroy", "()V", "onRefresh", "", "deeplink", "launchDestinationPage", "(Landroid/content/Context;Ljava/lang/String;)V", "Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "", "isUserAuthenticated", "()Z", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class WishlistRouterImpl implements WishlistRouter {
    public static final int $stable = 8;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final DeepLinkIntentFactory deepLink;

    @NotNull
    private final INavUtilsWrapper navUtilsWrapper;

    @NotNull
    private final UserLoginStateChangeListener userLoginStateChangeListener;

    @NotNull
    private final IBaseUserStateManager userStateManager;

    @NotNull
    private final RefreshableEGResultRepo<l45, DestinationWishListResponse> wishlistEntryPointRepo;

    public WishlistRouterImpl(@NotNull DeepLinkIntentFactory deepLink, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull IBaseUserStateManager userStateManager, @NotNull INavUtilsWrapper navUtilsWrapper, @NotNull RefreshableEGResultRepo<l45, DestinationWishListResponse> wishlistEntryPointRepo) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(navUtilsWrapper, "navUtilsWrapper");
        Intrinsics.checkNotNullParameter(wishlistEntryPointRepo, "wishlistEntryPointRepo");
        this.deepLink = deepLink;
        this.userLoginStateChangeListener = userLoginStateChangeListener;
        this.userStateManager = userStateManager;
        this.navUtilsWrapper = navUtilsWrapper;
        this.wishlistEntryPointRepo = wishlistEntryPointRepo;
        userLoginStateChangeListener.getUserLoginStateChanged().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.tripplanning.wishlist.WishlistRouterImpl.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean isUserAuthenticated) {
                Intrinsics.checkNotNullParameter(isUserAuthenticated, "isUserAuthenticated");
                WishlistRouterImpl.this.wishlistEntryPointRepo.refresh(l45.f194821i, true);
            }
        });
        this.compositeDisposable = new C83961b();
    }

    private final boolean isUserAuthenticated() {
        return this.userStateManager.isUserAuthenticated();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit launchDestinationPage$lambda$0(WishlistRouterImpl wishlistRouterImpl, Intent intent, Context context) {
        wishlistRouterImpl.navigate(intent, context);
        return Unit.f159932a;
    }

    private final void navigate(Intent linkIntent, Context context) {
        if (linkIntent.resolveActivity(context.getPackageManager()) != null) {
            linkIntent.setFlags(268435456);
            context.startActivity(linkIntent);
        }
    }

    private final void onLoginAttemptComplete(final Function0<Unit> completion) {
        InterfaceC83962c interfaceC83962cSubscribe = this.userLoginStateChangeListener.getUserLoginStateChanged().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.tripplanning.wishlist.WishlistRouterImpl.onLoginAttemptComplete.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean isUserAuthenticated) {
                Intrinsics.checkNotNullParameter(isUserAuthenticated, "isUserAuthenticated");
                if (isUserAuthenticated.booleanValue()) {
                    completion.invoke();
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    @Override // com.expedia.bookings.sdui.wishlist.WishlistRouter
    @NoTestCoverageGenerated
    public void launchDestinationPage(@NotNull final Context context, @NotNull String deeplink) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        if (deeplink.length() == 0) {
            return;
        }
        final Intent intentCreate$default = DeepLinkIntentFactory.DefaultImpls.create$default(this.deepLink, context, Uri.parse(deeplink), false, false, false, false, 56, null);
        if (isUserAuthenticated()) {
            navigate(intentCreate$default, context);
        } else {
            onLoginAttemptComplete(new Function0() { // from class: com.expedia.bookings.tripplanning.wishlist.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return WishlistRouterImpl.launchDestinationPage$lambda$0(this.f49426d, intentCreate$default, context);
                }
            });
            this.navUtilsWrapper.showAccountSignIn(context);
        }
    }

    @Override // com.expedia.bookings.sdui.wishlist.WishlistRouter
    public void onDestroy() {
        this.compositeDisposable.m264282e();
    }

    @Override // com.expedia.bookings.sdui.wishlist.WishlistRouter
    @NoTestCoverageGenerated
    public void onRefresh() {
        this.wishlistEntryPointRepo.refresh(l45.f194821i, true);
        this.wishlistEntryPointRepo.refresh(l45.f194819g, true);
    }
}
