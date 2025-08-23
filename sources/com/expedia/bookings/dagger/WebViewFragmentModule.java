package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationLauncher;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationLauncherImpl;
import com.expedia.bookings.webview.WebViewClientViewModelFactory;
import com.expedia.bookings.webview.WebViewClientViewModelFactoryImpl;
import com.expedia.p148vm.WebViewConfirmationUtils;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: WebViewFragmentModule.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\bH'J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u000bH'¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/dagger/WebViewFragmentModule;", "", "bindsItinConfirmationLauncher", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationLauncher;", "impl", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationLauncherImpl;", "bindsWebViewClientViewModelFactory", "Lcom/expedia/bookings/webview/WebViewClientViewModelFactory;", "Lcom/expedia/bookings/webview/WebViewClientViewModelFactoryImpl;", "bindWebViewConfirmationUtils", "Lcom/expedia/bookings/androidcommon/utils/WebViewConfirmationUtilsSource;", "Lcom/expedia/vm/WebViewConfirmationUtils;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface WebViewFragmentModule {
    @NotNull
    WebViewConfirmationUtilsSource bindWebViewConfirmationUtils(@NotNull WebViewConfirmationUtils impl);

    @NotNull
    ItinConfirmationLauncher bindsItinConfirmationLauncher(@NotNull ItinConfirmationLauncherImpl impl);

    @NotNull
    WebViewClientViewModelFactory bindsWebViewClientViewModelFactory(@NotNull WebViewClientViewModelFactoryImpl impl);
}
