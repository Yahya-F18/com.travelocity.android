package com.expedia.bookings.webview;

import com.expedia.bookings.fragment.WebViewFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: WebViewClientViewModelFactory.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/webview/WebViewClientViewModelFactory;", "", "getWebViewClientViewModel", "Lcom/expedia/bookings/webview/BaseWebViewClientViewModel;", "trackingName", "Lcom/expedia/bookings/fragment/WebViewFragment$TrackingName;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface WebViewClientViewModelFactory {
    @NotNull
    BaseWebViewClientViewModel getWebViewClientViewModel(WebViewFragment.TrackingName trackingName);
}
