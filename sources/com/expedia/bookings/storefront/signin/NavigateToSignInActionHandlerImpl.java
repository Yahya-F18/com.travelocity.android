package com.expedia.bookings.storefront.signin;

import android.content.Context;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.signin.SignInOptions;
import com.expedia.bookings.launch.signin.SignInCardTracking;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavigateToSignInActionHandlerImpl.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/storefront/signin/NavigateToSignInActionHandlerImpl;", "Lcom/expedia/bookings/storefront/signin/NavigateToSignInActionHandler;", "tracking", "Lcom/expedia/bookings/launch/signin/SignInCardTracking;", "launcher", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "<init>", "(Lcom/expedia/bookings/launch/signin/SignInCardTracking;Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;)V", "handleNavigateToSignInAction", "", "context", "Landroid/content/Context;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class NavigateToSignInActionHandlerImpl implements NavigateToSignInActionHandler {
    public static final int $stable = 8;

    @NotNull
    private final SignInLauncher launcher;

    @NotNull
    private final SignInCardTracking tracking;

    public NavigateToSignInActionHandlerImpl(@NotNull SignInCardTracking tracking, @NotNull SignInLauncher launcher) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        this.tracking = tracking;
        this.launcher = launcher;
    }

    @Override // com.expedia.bookings.storefront.signin.NavigateToSignInActionHandler
    public void handleNavigateToSignInAction(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.launcher.goToSignIn(context, new SignInOptions(false, false, null, false, null, null, 54, null));
        this.tracking.trackSignIn(SignInCardTracking.ValueProp.SAVE_MORE);
    }
}
