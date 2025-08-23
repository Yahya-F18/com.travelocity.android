package com.expedia.bookings.fragment;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.expedia.bookings.dagger.NoopFragmentLifecycleCallbacks;
import com.expedia.bookings.dagger.WebViewFragmentComponent;
import com.expedia.bookings.inbox.InboxVrboFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: WebFragmentLifecycleCallbacks.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/fragment/WebFragmentLifecycleCallbacks;", "Lcom/expedia/bookings/dagger/NoopFragmentLifecycleCallbacks;", "webViewFragmentComponent", "Lcom/expedia/bookings/dagger/WebViewFragmentComponent;", "<init>", "(Lcom/expedia/bookings/dagger/WebViewFragmentComponent;)V", "onFragmentPreAttached", "", "fm", "Landroidx/fragment/app/FragmentManager;", "fragment", "Landroidx/fragment/app/Fragment;", "context", "Landroid/content/Context;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class WebFragmentLifecycleCallbacks extends NoopFragmentLifecycleCallbacks {
    public static final int $stable = 8;

    @NotNull
    private final WebViewFragmentComponent webViewFragmentComponent;

    public WebFragmentLifecycleCallbacks(@NotNull WebViewFragmentComponent webViewFragmentComponent) {
        Intrinsics.checkNotNullParameter(webViewFragmentComponent, "webViewFragmentComponent");
        this.webViewFragmentComponent = webViewFragmentComponent;
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
    public void onFragmentPreAttached(@NotNull FragmentManager fm4, @NotNull Fragment fragment, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(fm4, "fm");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(context, "context");
        super.onFragmentPreAttached(fm4, fragment, context);
        if (fragment instanceof WebViewFragment) {
            WebViewFragment webViewFragment = (WebViewFragment) fragment;
            webViewFragment.userAgentStringProvider = this.webViewFragmentComponent.userAgentStringProvider();
            webViewFragment.viewModel = this.webViewFragmentComponent.webViewFragmentViewModel();
            webViewFragment.webViewClientViewModelFactory = this.webViewFragmentComponent.webViewClientViewModelFactory();
            return;
        }
        if (fragment instanceof InboxVrboFragment) {
            InboxVrboFragment inboxVrboFragment = (InboxVrboFragment) fragment;
            inboxVrboFragment.setViewModel(this.webViewFragmentComponent.webViewFragmentViewModel());
            inboxVrboFragment.setWebViewClientViewModelFactory(this.webViewFragmentComponent.webViewClientViewModelFactory());
        }
    }
}
