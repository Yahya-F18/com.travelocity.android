package com.expedia.bookings.webview;

import android.content.Context;
import android.webkit.CookieManager;
import androidx.webkit.C4870a;
import androidx.webkit.C4874e;
import androidx.webkit.InterfaceC4871b;
import com.expedia.bookings.androidcommon.cookiemanagement.CookieManagementRefactorFeatureController;
import com.expedia.bookings.androidcommon.cookiemanagement.WebviewToNativeCookieHandler;
import com.expedia.bookings.androidcommon.cookiemanagement.webview.EGWebViewFeature;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Cookie;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGWebViewProvider.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\b\b\u0001\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/webview/EGWebViewProvider;", "", "Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieManagementRefactorFeatureController;", "cookieFeatureController", "Lcom/expedia/bookings/webview/EGWebViewProfileManager;", "egWebViewProfileManager", "Lcom/expedia/bookings/androidcommon/cookiemanagement/WebviewToNativeCookieHandler;", "nativeCookieHandler", "Lcom/expedia/bookings/androidcommon/cookiemanagement/webview/EGWebViewFeature;", "webViewFeature", "<init>", "(Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieManagementRefactorFeatureController;Lcom/expedia/bookings/webview/EGWebViewProfileManager;Lcom/expedia/bookings/androidcommon/cookiemanagement/WebviewToNativeCookieHandler;Lcom/expedia/bookings/androidcommon/cookiemanagement/webview/EGWebViewFeature;)V", "Landroid/content/Context;", "context", "Lcom/expedia/bookings/webview/EGWebView;", "getInstance", "(Landroid/content/Context;)Lcom/expedia/bookings/webview/EGWebView;", "Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieManagementRefactorFeatureController;", "Lcom/expedia/bookings/webview/EGWebViewProfileManager;", "Lcom/expedia/bookings/androidcommon/cookiemanagement/WebviewToNativeCookieHandler;", "Lcom/expedia/bookings/androidcommon/cookiemanagement/webview/EGWebViewFeature;", "Landroidx/webkit/b;", "currentProfile", "Landroidx/webkit/b;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class EGWebViewProvider {
    public static final int $stable = 8;

    @NotNull
    private final CookieManagementRefactorFeatureController cookieFeatureController;
    private InterfaceC4871b currentProfile;

    @NotNull
    private final EGWebViewProfileManager egWebViewProfileManager;

    @NotNull
    private final WebviewToNativeCookieHandler nativeCookieHandler;

    @NotNull
    private final EGWebViewFeature webViewFeature;

    public EGWebViewProvider(@NotNull CookieManagementRefactorFeatureController cookieFeatureController, @NotNull EGWebViewProfileManager egWebViewProfileManager, @NotNull WebviewToNativeCookieHandler nativeCookieHandler, @NotNull EGWebViewFeature webViewFeature) {
        Intrinsics.checkNotNullParameter(cookieFeatureController, "cookieFeatureController");
        Intrinsics.checkNotNullParameter(egWebViewProfileManager, "egWebViewProfileManager");
        Intrinsics.checkNotNullParameter(nativeCookieHandler, "nativeCookieHandler");
        Intrinsics.checkNotNullParameter(webViewFeature, "webViewFeature");
        this.cookieFeatureController = cookieFeatureController;
        this.egWebViewProfileManager = egWebViewProfileManager;
        this.nativeCookieHandler = nativeCookieHandler;
        this.webViewFeature = webViewFeature;
    }

    @NotNull
    public final EGWebView getInstance(@NotNull final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        final boolean zIsMultiProfileWebviewEnabled = this.cookieFeatureController.isMultiProfileWebviewEnabled();
        EGWebView eGWebView = new EGWebView(context) { // from class: com.expedia.bookings.webview.EGWebViewProvider$getInstance$webView$1
            @Override // com.expedia.bookings.webview.EGWebView
            public CookieManager getCookieManager() {
                try {
                    CookieManager cookieManager = CookieManager.getInstance();
                    if (!zIsMultiProfileWebviewEnabled || !this.webViewFeature.isMultiProfileSupported()) {
                        return cookieManager;
                    }
                    InterfaceC4871b interfaceC4871b = this.currentProfile;
                    if (interfaceC4871b == null) {
                        Intrinsics.m123828w("currentProfile");
                        interfaceC4871b = null;
                    }
                    return interfaceC4871b.getCookieManager();
                } catch (Exception unused) {
                    return null;
                }
            }

            @Override // com.expedia.bookings.webview.EGWebView
            public void populateCookies() {
                String url;
                HttpUrl httpUrl;
                if (!zIsMultiProfileWebviewEnabled || !this.webViewFeature.isMultiProfileSupported() || (url = getUrl()) == null || (httpUrl = HttpUrl.INSTANCE.parse(url)) == null) {
                    return;
                }
                EGWebViewProvider eGWebViewProvider = this;
                for (Cookie cookie : eGWebViewProvider.nativeCookieHandler.getCookies(httpUrl)) {
                    InterfaceC4871b interfaceC4871b = eGWebViewProvider.currentProfile;
                    if (interfaceC4871b == null) {
                        Intrinsics.m123828w("currentProfile");
                        interfaceC4871b = null;
                    }
                    interfaceC4871b.getCookieManager().setCookie(getUrl(), cookie.toString());
                }
            }

            @Override // com.expedia.bookings.webview.EGWebView
            public void retrieveCookies() {
                String url;
                HttpUrl httpUrl;
                if (zIsMultiProfileWebviewEnabled && this.webViewFeature.isMultiProfileSupported() && this.webViewFeature.isGetCookieInfoSupported() && (url = getUrl()) != null && (httpUrl = HttpUrl.INSTANCE.parse(url)) != null) {
                    EGWebViewProvider eGWebViewProvider = this;
                    InterfaceC4871b interfaceC4871b = eGWebViewProvider.currentProfile;
                    if (interfaceC4871b == null) {
                        Intrinsics.m123828w("currentProfile");
                        interfaceC4871b = null;
                    }
                    List<String> listM23255b = C4870a.m23255b(interfaceC4871b.getCookieManager(), httpUrl.getUrl());
                    Intrinsics.checkNotNullExpressionValue(listM23255b, "getCookieInfo(...)");
                    eGWebViewProvider.nativeCookieHandler.setCookieHeaders(httpUrl, listM23255b);
                }
            }
        };
        if (zIsMultiProfileWebviewEnabled && this.webViewFeature.isMultiProfileSupported()) {
            InterfaceC4871b interfaceC4871bCreateUniqueProfile = this.egWebViewProfileManager.createUniqueProfile();
            this.currentProfile = interfaceC4871bCreateUniqueProfile;
            if (interfaceC4871bCreateUniqueProfile == null) {
                Intrinsics.m123828w("currentProfile");
                interfaceC4871bCreateUniqueProfile = null;
            }
            C4874e.m23267h(eGWebView, interfaceC4871bCreateUniqueProfile.getName());
        }
        return eGWebView;
    }
}
