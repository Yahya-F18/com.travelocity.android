package com.expedia.profile.webview;

import android.content.Intent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: WebviewBuilderSource.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J8\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u0005H&J\u0012\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u000b\u001a\u00020\fH&¨\u0006\r"}, m122960d2 = {"Lcom/expedia/profile/webview/WebviewBuilderSource;", "", "provide", "Landroid/content/Intent;", "url", "", "hideWebviewToolbar", "", "useOriginalWebViewTitle", "customJs", "trackingName", "htmlStringResource", "", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface WebviewBuilderSource {

    /* compiled from: WebviewBuilderSource.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ Intent provide$default(WebviewBuilderSource webviewBuilderSource, String str, boolean z14, boolean z15, String str2, String str3, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: provide");
            }
            if ((i14 & 2) != 0) {
                z14 = false;
            }
            if ((i14 & 4) != 0) {
                z15 = false;
            }
            if ((i14 & 8) != 0) {
                str2 = "";
            }
            if ((i14 & 16) != 0) {
                str3 = "";
            }
            return webviewBuilderSource.provide(str, z14, z15, str2, str3);
        }
    }

    @NotNull
    Intent provide(int htmlStringResource);

    @NotNull
    Intent provide(@NotNull String url, boolean hideWebviewToolbar, boolean useOriginalWebViewTitle, @NotNull String customJs, @NotNull String trackingName);
}
