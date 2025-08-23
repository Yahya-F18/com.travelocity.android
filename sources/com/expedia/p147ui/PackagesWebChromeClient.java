package com.expedia.p147ui;

import android.webkit.WebChromeClient;
import android.webkit.WebView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesWebChromeClient.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"Lcom/expedia/ui/PackagesWebChromeClient;", "Landroid/webkit/WebChromeClient;", "packagesWebChromeClient", "Lcom/expedia/ui/PackagesWebChromeClient$PackagesWebChromeClientCallback;", "<init>", "(Lcom/expedia/ui/PackagesWebChromeClient$PackagesWebChromeClientCallback;)V", "onReceivedTitle", "", "view", "Landroid/webkit/WebView;", "title", "", "PackagesWebChromeClientCallback", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackagesWebChromeClient extends WebChromeClient {
    public static final int $stable = 8;

    @NotNull
    private final PackagesWebChromeClientCallback packagesWebChromeClient;

    /* compiled from: PackagesWebChromeClient.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/ui/PackagesWebChromeClient$PackagesWebChromeClientCallback;", "", "onReceivedNewTitle", "", "title", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface PackagesWebChromeClientCallback {
        void onReceivedNewTitle(@NotNull String title);
    }

    public PackagesWebChromeClient(@NotNull PackagesWebChromeClientCallback packagesWebChromeClient) {
        Intrinsics.checkNotNullParameter(packagesWebChromeClient, "packagesWebChromeClient");
        this.packagesWebChromeClient = packagesWebChromeClient;
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedTitle(WebView view, String title) {
        super.onReceivedTitle(view, title);
        if (title != null) {
            this.packagesWebChromeClient.onReceivedNewTitle(title);
        }
    }
}
