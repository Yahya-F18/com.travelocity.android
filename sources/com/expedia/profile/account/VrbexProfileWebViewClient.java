package com.expedia.profile.account;

import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.expedia.cars.utils.ReqResponseLog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: VrbexProfileWebViewClient.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"Lcom/expedia/profile/account/VrbexProfileWebViewClient;", "Landroid/webkit/WebViewClient;", "vrbexProfileWebViewClientCallback", "Lcom/expedia/profile/account/VrbexProfileWebViewClient$VrbexProfileWebViewClientCallback;", "<init>", "(Lcom/expedia/profile/account/VrbexProfileWebViewClient$VrbexProfileWebViewClientCallback;)V", "shouldOverrideUrlLoading", "", "view", "Landroid/webkit/WebView;", ReqResponseLog.KEY_REQUEST, "Landroid/webkit/WebResourceRequest;", "VrbexProfileWebViewClientCallback", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class VrbexProfileWebViewClient extends WebViewClient {
    public static final int $stable = 8;

    @NotNull
    private final VrbexProfileWebViewClientCallback vrbexProfileWebViewClientCallback;

    /* compiled from: VrbexProfileWebViewClient.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\b"}, m122960d2 = {"Lcom/expedia/profile/account/VrbexProfileWebViewClient$VrbexProfileWebViewClientCallback;", "", "shouldOverrideUrlLoading", "", "view", "Landroid/webkit/WebView;", ReqResponseLog.KEY_REQUEST, "Landroid/webkit/WebResourceRequest;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface VrbexProfileWebViewClientCallback {
        boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request);
    }

    public VrbexProfileWebViewClient(@NotNull VrbexProfileWebViewClientCallback vrbexProfileWebViewClientCallback) {
        Intrinsics.checkNotNullParameter(vrbexProfileWebViewClientCallback, "vrbexProfileWebViewClientCallback");
        this.vrbexProfileWebViewClientCallback = vrbexProfileWebViewClientCallback;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
        return this.vrbexProfileWebViewClientCallback.shouldOverrideUrlLoading(view, request);
    }
}
