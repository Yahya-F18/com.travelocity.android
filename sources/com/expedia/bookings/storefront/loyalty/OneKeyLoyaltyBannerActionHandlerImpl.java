package com.expedia.bookings.storefront.loyalty;

import android.content.Context;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.signin.SignInOptions;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.utils.intent.EGIntentFactory;
import com.expedia.profile.rewards.RewardsBasePageActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: OneKeyLoyaltyBannerActionHandler.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/storefront/loyalty/OneKeyLoyaltyBannerActionHandlerImpl;", "Lcom/expedia/bookings/storefront/loyalty/OneKeyLoyaltyBannerActionHandler;", "launcher", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "egWebViewLauncher", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "intentFactory", "Lcom/expedia/bookings/utils/intent/EGIntentFactory;", "<init>", "(Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;Lcom/expedia/bookings/utils/intent/EGIntentFactory;)V", "onButtonClicked", "", "link", "", "context", "Landroid/content/Context;", "onLinkClicked", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class OneKeyLoyaltyBannerActionHandlerImpl implements OneKeyLoyaltyBannerActionHandler {

    @NotNull
    public static final String REWARDS = "/account/rewards";

    @NotNull
    private final EGWebViewLauncher egWebViewLauncher;

    @NotNull
    private final EGIntentFactory intentFactory;

    @NotNull
    private final SignInLauncher launcher;
    public static final int $stable = 8;

    public OneKeyLoyaltyBannerActionHandlerImpl(@NotNull SignInLauncher launcher, @NotNull EGWebViewLauncher egWebViewLauncher, @NotNull EGIntentFactory intentFactory) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(egWebViewLauncher, "egWebViewLauncher");
        Intrinsics.checkNotNullParameter(intentFactory, "intentFactory");
        this.launcher = launcher;
        this.egWebViewLauncher = egWebViewLauncher;
        this.intentFactory = intentFactory;
    }

    @Override // com.expedia.bookings.storefront.loyalty.OneKeyLoyaltyBannerActionHandler
    public void onButtonClicked(String link, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.launcher.goToSignIn(context, new SignInOptions(false, false, null, false, null, null, 54, null));
    }

    @Override // com.expedia.bookings.storefront.loyalty.OneKeyLoyaltyBannerActionHandler
    public void onLinkClicked(@NotNull String link, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(link, "link");
        Intrinsics.checkNotNullParameter(context, "context");
        if (StringsKt.m130301U(link, REWARDS, false, 2, null)) {
            context.startActivity(this.intentFactory.create(context, RewardsBasePageActivity.class));
            return;
        }
        EGWebViewLauncher eGWebViewLauncher = this.egWebViewLauncher;
        String string = context.getString(C9869R.string.brand_name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        eGWebViewLauncher.launchMerchWebViewWithInterceptor(context, string, link);
    }
}
