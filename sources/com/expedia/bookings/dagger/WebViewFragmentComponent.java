package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.UserAgentStringProvider;
import com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource;
import com.expedia.bookings.dagger.tags.DeepLinkRouterScope;
import com.expedia.bookings.fragment.WebViewFragmentViewModel;
import com.expedia.bookings.utils.navigation.NavUtilsWrapper;
import com.expedia.bookings.webview.WebViewClientViewModelFactory;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: WebViewFragmentComponent.kt */
@DeepLinkRouterScope
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\fJ\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/dagger/WebViewFragmentComponent;", "", "navUtilsWrapper", "Lcom/expedia/bookings/utils/navigation/NavUtilsWrapper;", "webViewFragmentViewModel", "Lcom/expedia/bookings/fragment/WebViewFragmentViewModel;", "webViewClientViewModelFactory", "Lcom/expedia/bookings/webview/WebViewClientViewModelFactory;", "webViewConfirmationUtils", "Lcom/expedia/bookings/androidcommon/utils/WebViewConfirmationUtilsSource;", "userAgentStringProvider", "Lcom/expedia/bookings/androidcommon/utils/UserAgentStringProvider;", "Factory", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface WebViewFragmentComponent {

    /* compiled from: WebViewFragmentComponent.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/bookings/dagger/WebViewFragmentComponent$Factory;", "", "create", "Lcom/expedia/bookings/dagger/WebViewFragmentComponent;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Factory {
        @NotNull
        WebViewFragmentComponent create();
    }

    @NotNull
    NavUtilsWrapper navUtilsWrapper();

    @NotNull
    UserAgentStringProvider userAgentStringProvider();

    @NotNull
    WebViewClientViewModelFactory webViewClientViewModelFactory();

    @NotNull
    WebViewConfirmationUtilsSource webViewConfirmationUtils();

    @NotNull
    WebViewFragmentViewModel webViewFragmentViewModel();
}
