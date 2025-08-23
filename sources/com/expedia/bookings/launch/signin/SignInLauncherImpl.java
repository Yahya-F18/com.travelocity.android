package com.expedia.bookings.launch.signin;

import android.content.Context;
import android.os.Bundle;
import com.expedia.account.user.IUserStateManager;
import com.expedia.android.design.extensions.ContextExtensionsKt;
import com.expedia.bookings.activity.AccountLibActivity;
import com.expedia.bookings.activity.UniversalLoginActivity;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.signin.SignInOptions;
import com.expedia.bookings.platformfeatures.Log;
import com.expedia.bookings.utils.navigation.NavUtils;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SignInLauncherImpl.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/launch/signin/SignInLauncherImpl;", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "userStateManager", "Lcom/expedia/account/user/IUserStateManager;", "<init>", "(Lcom/expedia/account/user/IUserStateManager;)V", "goToSignIn", "", "context", "Landroid/content/Context;", UrlParamsAndKeys.optionsParam, "Lcom/expedia/bookings/androidcommon/signin/SignInOptions;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SignInLauncherImpl implements SignInLauncher {
    public static final int $stable = 8;

    @NotNull
    private final IUserStateManager userStateManager;

    public SignInLauncherImpl(@NotNull IUserStateManager userStateManager) {
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        this.userStateManager = userStateManager;
    }

    @Override // com.expedia.bookings.androidcommon.signin.SignInLauncher
    public void goToSignIn(@NotNull Context context, @NotNull SignInOptions options) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(options, "options");
        if (options.getOpenLaunchScreenOnBack()) {
            NavUtils.startActivityForAccount(context, options.getShowAccount());
            boolean showAccount = options.getShowAccount();
            StringBuilder sb4 = new StringBuilder();
            sb4.append(showAccount);
            Log.m41489e(sb4.toString());
        }
        Bundle bundleCreateArgumentsBundle = AccountLibActivity.createArgumentsBundle(options.getInitialTab());
        bundleCreateArgumentsBundle.putBoolean("IS_FROM_APP_LAUNCH", options.isFromAppLaunch());
        bundleCreateArgumentsBundle.putString("source", options.getSource());
        String redirectUrl = options.getRedirectUrl();
        if (redirectUrl != null) {
            bundleCreateArgumentsBundle.putString(UniversalLoginActivity.REDIRECT_URL, redirectUrl);
        }
        this.userStateManager.signIn(ContextExtensionsKt.getParentActivity(context), bundleCreateArgumentsBundle);
    }
}
