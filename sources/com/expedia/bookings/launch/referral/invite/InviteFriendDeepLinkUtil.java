package com.expedia.bookings.launch.referral.invite;

import android.content.Context;
import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.data.abacus.AbacusUtils;
import com.expedia.bookings.launch.referral.FriendReferralLauncher;
import com.expedia.bookings.platformfeatures.abacus.ABTest;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.utils.navigation.NavUtilsWrapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: InviteFriendDeepLinkUtil.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\b\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/launch/referral/invite/InviteFriendDeepLinkUtil;", "", "navUtils", "Lcom/expedia/bookings/utils/navigation/NavUtilsWrapper;", "abTestEvaluator", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "userStateManager", "Lcom/expedia/account/user/IUserStateManager;", "friendReferralLauncher", "Lcom/expedia/bookings/launch/referral/FriendReferralLauncher;", "<init>", "(Lcom/expedia/bookings/utils/navigation/NavUtilsWrapper;Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/launch/referral/FriendReferralLauncher;)V", "handleReferralDeepLink", "", "context", "Landroid/content/Context;", "isUserAuthenticated", "", "isUserLogInAndRefCardABTestEnable", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class InviteFriendDeepLinkUtil {
    public static final int $stable = 8;

    @NotNull
    private final ABTestEvaluator abTestEvaluator;

    @NotNull
    private final FriendReferralLauncher friendReferralLauncher;

    @NotNull
    private final NavUtilsWrapper navUtils;

    @NotNull
    private final IUserStateManager userStateManager;

    public InviteFriendDeepLinkUtil(@NotNull NavUtilsWrapper navUtils, @NotNull ABTestEvaluator abTestEvaluator, @NotNull IUserStateManager userStateManager, @NotNull FriendReferralLauncher friendReferralLauncher) {
        Intrinsics.checkNotNullParameter(navUtils, "navUtils");
        Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(friendReferralLauncher, "friendReferralLauncher");
        this.navUtils = navUtils;
        this.abTestEvaluator = abTestEvaluator;
        this.userStateManager = userStateManager;
        this.friendReferralLauncher = friendReferralLauncher;
    }

    private final boolean isUserAuthenticated() {
        return this.userStateManager.isUserAuthenticated();
    }

    private final boolean isUserLogInAndRefCardABTestEnable() {
        if (!isUserAuthenticated()) {
            return false;
        }
        ABTestEvaluator aBTestEvaluator = this.abTestEvaluator;
        ABTest HomeScreenFriendReferralCard = AbacusUtils.HomeScreenFriendReferralCard;
        Intrinsics.checkNotNullExpressionValue(HomeScreenFriendReferralCard, "HomeScreenFriendReferralCard");
        return aBTestEvaluator.isVariant1(HomeScreenFriendReferralCard);
    }

    public final void handleReferralDeepLink(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (isUserLogInAndRefCardABTestEnable()) {
            FriendReferralLauncher.DefaultImpls.goToInviteActivity$default(this.friendReferralLauncher, context, null, 2, null);
        } else {
            this.navUtils.goToLaunchScreen(context, false);
        }
    }
}
