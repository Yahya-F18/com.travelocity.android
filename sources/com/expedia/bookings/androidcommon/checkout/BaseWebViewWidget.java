package com.expedia.bookings.androidcommon.checkout;

import android.annotation.SuppressLint;
import android.app.DownloadManager;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Environment;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.DownloadListener;
import android.webkit.SslErrorHandler;
import android.webkit.URLUtil;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.fragment.app.FragmentActivity;
import androidx.view.C1525t;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSLoader;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.presenter.Presenter;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.ContextExtensionsKt;
import com.expedia.bookings.androidcommon.utils.DeviceUtils;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.androidcommon.utils.SettingUtils;
import com.expedia.bookings.androidcommon.utils.UserAgentStringProviderImpl;
import com.expedia.bookings.androidcommon.utils.WebViewUtils;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.launch.referral.landing.IdentifiersLandingPage;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.util.NotNullObservableProperty;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: BaseWebViewWidget.kt */
@Metadata(m122959d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0017\u0018\u0000 |2\u00020\u0001:\u0002|}B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\u001eH\u0017¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000fH\u0004¢\u0006\u0004\b$\u0010\u0013J)\u0010&\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u001e2\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0004¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u001eH\u0004¢\u0006\u0004\b(\u0010#J\u0017\u0010)\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u001eH\u0004¢\u0006\u0004\b)\u0010#J\u001f\u0010*\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010%\u001a\u00020\u001eH\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b,\u0010\u0011J\u000f\u0010-\u001a\u00020\u000fH\u0004¢\u0006\u0004\b-\u0010\u0013J)\u00100\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u001e2\u0006\u0010\u0014\u001a\u00020\b2\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020\u000f2\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J\u001f\u00108\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u001e2\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109J'\u0010>\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u001e2\u0006\u0010;\u001a\u00020:2\u0006\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u00020\u000f2\u0006\u0010@\u001a\u00020\nH\u0016¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\u000fH\u0014¢\u0006\u0004\bC\u0010\u0013J-\u0010E\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010D\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\b¢\u0006\u0004\bE\u0010FR\u001b\u0010L\u001a\u00020G8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u001b\u0010R\u001a\u00020M8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u001b\u0010W\u001a\u00020S8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bT\u0010O\u001a\u0004\bU\u0010VR$\u0010X\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010#R\u001b\u0010a\u001a\u00020]8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b^\u0010O\u001a\u0004\b_\u0010`R\"\u0010!\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010Y\u001a\u0004\bb\u0010[\"\u0004\bc\u0010#R\u0017\u0010e\u001a\u00020d8\u0006¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\bg\u0010hR\u001b\u0010m\u001a\u00020i8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bj\u0010O\u001a\u0004\bk\u0010lR\u001b\u0010r\u001a\u00020n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bo\u0010I\u001a\u0004\bp\u0010qR+\u0010{\u001a\u00020s2\u0006\u0010t\u001a\u00020s8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010z¨\u0006~"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/checkout/BaseWebViewWidget;", "Lcom/expedia/bookings/androidcommon/presenter/Presenter;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "uri", "", "isAuthUrl", "goToNativeURI", "(Ljava/lang/String;Z)Z", "signInButtonClass", "", "evaluateSignInButtonClickJavascript", "(Ljava/lang/String;)V", "setToolbarMargin", "()V", "url", "userAgent", "mimeType", "contentDisposition", "Landroid/app/DownloadManager$Request;", "constructRequest", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/app/DownloadManager$Request;", "Landroid/webkit/WebChromeClient;", "chromeClient", "()Landroid/webkit/WebChromeClient;", "Landroid/webkit/WebView;", "addNewWebViewToWidget", "(Landroid/content/Context;)Landroid/webkit/WebView;", CarsTestingTags.WEB_VIEW, "enableWebViewSettings", "(Landroid/webkit/WebView;)V", "hideWebViewPopUp", "view", "stopPageLoadClearWebHistoryAndGoToNativeURI", "(Landroid/webkit/WebView;Ljava/lang/String;Z)V", "closeConfirmationPage", "goBackToPDP", "shouldOverrideUrlLoad", "(Ljava/lang/String;Landroid/webkit/WebView;)Z", "onPageFinished", "redirectSigninClick", "Landroid/graphics/Bitmap;", "favicon", "onWebPageStarted", "(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V", "Landroid/view/View$OnClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setExitButtonOnClickListener", "(Landroid/view/View$OnClickListener;)V", "Landroid/webkit/WebResourceError;", "error", "onReceivedError", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceError;)V", "Landroid/webkit/WebResourceResponse;", "errorResponse", "Landroid/webkit/WebResourceRequest;", ReqResponseLog.KEY_REQUEST, "onReceivedHttpError", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceResponse;Landroid/webkit/WebResourceRequest;)V", IdentifiersLandingPage.TEST_TAG_LOADING, "toggleLoading", "(Z)V", "onFinishInflate", "mimetype", "performDownload", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/app/DownloadManager;", "downloadManager$delegate", "Lkotlin/Lazy;", "getDownloadManager", "()Landroid/app/DownloadManager;", "downloadManager", "Lcom/expedia/android/design/component/UDSToolbar;", "toolbar$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getToolbar", "()Lcom/expedia/android/design/component/UDSToolbar;", "toolbar", "Landroidx/compose/ui/platform/ComposeView;", "shareBanner$delegate", "getShareBanner", "()Landroidx/compose/ui/platform/ComposeView;", "shareBanner", "webViewPopUp", "Landroid/webkit/WebView;", "getWebViewPopUp", "()Landroid/webkit/WebView;", "setWebViewPopUp", "Landroid/widget/FrameLayout;", "container$delegate", "getContainer", "()Landroid/widget/FrameLayout;", "container", "getWebView", "setWebView", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "Lcom/expedia/android/design/component/UDSLoader;", "progressView$delegate", "getProgressView", "()Lcom/expedia/android/design/component/UDSLoader;", "progressView", "", "statusBarHeight$delegate", "getStatusBarHeight", "()I", "statusBarHeight", "Lcom/expedia/bookings/androidcommon/checkout/WebViewViewModel;", "<set-?>", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getViewModel", "()Lcom/expedia/bookings/androidcommon/checkout/WebViewViewModel;", "setViewModel", "(Lcom/expedia/bookings/androidcommon/checkout/WebViewViewModel;)V", "viewModel", "Companion", "DefaultWebClient", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public class BaseWebViewWidget extends Presenter {
    private static String webViewLoadedUrl;

    @NotNull
    private final C83961b compositeDisposable;

    /* renamed from: container$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty container;

    /* renamed from: downloadManager$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy downloadManager;

    /* renamed from: progressView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty progressView;

    /* renamed from: shareBanner$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty shareBanner;

    /* renamed from: statusBarHeight$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy statusBarHeight;

    /* renamed from: toolbar$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty toolbar;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    @NotNull
    private WebView webView;
    private WebView webViewPopUp;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(BaseWebViewWidget.class, "toolbar", "getToolbar()Lcom/expedia/android/design/component/UDSToolbar;", 0)), Reflection.m123848l(new PropertyReference1Impl(BaseWebViewWidget.class, "shareBanner", "getShareBanner()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(BaseWebViewWidget.class, "container", "getContainer()Landroid/widget/FrameLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(BaseWebViewWidget.class, "progressView", "getProgressView()Lcom/expedia/android/design/component/UDSLoader;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(BaseWebViewWidget.class, "viewModel", "getViewModel()Lcom/expedia/bookings/androidcommon/checkout/WebViewViewModel;", 0))};

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: BaseWebViewWidget.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/checkout/BaseWebViewWidget$Companion;", "", "<init>", "()V", "webViewLoadedUrl", "", "getWebViewLoadedUrl$annotations", "getWebViewLoadedUrl", "()Ljava/lang/String;", "setWebViewLoadedUrl", "(Ljava/lang/String;)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getWebViewLoadedUrl() {
            return BaseWebViewWidget.webViewLoadedUrl;
        }

        public final void setWebViewLoadedUrl(String str) {
            BaseWebViewWidget.webViewLoadedUrl = str;
        }

        private Companion() {
        }

        public static /* synthetic */ void getWebViewLoadedUrl$annotations() {
        }
    }

    /* compiled from: BaseWebViewWidget.kt */
    @Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0096\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH\u0016J\"\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J&\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J \u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0017H\u0016J \u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/checkout/BaseWebViewWidget$DefaultWebClient;", "Landroid/webkit/WebViewClient;", "<init>", "(Lcom/expedia/bookings/androidcommon/checkout/BaseWebViewWidget;)V", "shouldOverrideUrlLoading", "", "view", "Landroid/webkit/WebView;", ReqResponseLog.KEY_REQUEST, "Landroid/webkit/WebResourceRequest;", "onPageFinished", "", "url", "", "onPageStarted", "favicon", "Landroid/graphics/Bitmap;", "onReceivedSslError", "handler", "Landroid/webkit/SslErrorHandler;", "error", "Landroid/net/http/SslError;", "onReceivedError", "Landroid/webkit/WebResourceError;", "onReceivedHttpError", "errorResponse", "Landroid/webkit/WebResourceResponse;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public class DefaultWebClient extends WebViewClient {
        public DefaultWebClient() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(@NotNull WebView view, @NotNull String url) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            super.onPageFinished(view, url);
            BaseWebViewWidget.this.onPageFinished(url);
            if (C41405k.m130413P(url, "http", false, 2, null)) {
                BaseWebViewWidget.INSTANCE.setWebViewLoadedUrl(url);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(@NotNull WebView view, @NotNull String url, Bitmap favicon) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            if (!C41405k.m130413P(url, "http", false, 2, null)) {
                String string = BaseWebViewWidget.this.getContext().getString(C10001R.string.clear_webview_url);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                if (!C41405k.m130413P(url, string, false, 2, null)) {
                    view.stopLoading();
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url));
                    try {
                        if (intent.resolveActivity(BaseWebViewWidget.this.getContext().getPackageManager()) != null) {
                            BaseWebViewWidget.this.getContext().startActivity(intent);
                            Unit unit = Unit.f159932a;
                            return;
                        }
                        return;
                    } catch (Exception unused) {
                        Log.m40555e("Unable to found any app to handle url: " + url);
                        return;
                    }
                }
            }
            BaseWebViewWidget.this.onWebPageStarted(view, url, favicon);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(@NotNull WebView view, @NotNull WebResourceRequest request, @NotNull WebResourceError error) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(error, "error");
            super.onReceivedError(view, request, error);
            BaseWebViewWidget.this.toggleLoading(false);
            BaseWebViewWidget.this.onReceivedError(view, error);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(@NotNull WebView view, @NotNull WebResourceRequest request, @NotNull WebResourceResponse errorResponse) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(errorResponse, "errorResponse");
            super.onReceivedHttpError(view, request, errorResponse);
            BaseWebViewWidget.this.onReceivedHttpError(view, errorResponse, request);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
            SettingUtils.get(BaseWebViewWidget.this.getContext(), BaseWebViewWidget.this.getContext().getString(C10001R.string.preference_disable_modern_https_security), false);
            super.onReceivedSslError(view, handler, error);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(@NotNull WebView view, @NotNull WebResourceRequest request) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(request, "request");
            BaseWebViewWidget baseWebViewWidget = BaseWebViewWidget.this;
            String string = request.getUrl().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return baseWebViewWidget.shouldOverrideUrlLoad(string, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseWebViewWidget(@NotNull final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.downloadManager = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.androidcommon.checkout.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseWebViewWidget.downloadManager_delegate$lambda$0(context);
            }
        });
        this.toolbar = KotterKnifeKt.bindView(this, C10001R.id.web_view_toolbar);
        this.shareBanner = KotterKnifeKt.bindView(this, C10001R.id.share_banner_container_hotel_pdp);
        this.container = KotterKnifeKt.bindView(this, C10001R.id.web_container);
        this.webView = new WebView(context);
        this.compositeDisposable = new C83961b();
        this.progressView = KotterKnifeKt.bindView(this, C10001R.id.webview_progress_view);
        this.statusBarHeight = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.androidcommon.checkout.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(C10637Ui.getStatusBarHeight(context));
            }
        });
        View.inflate(context, C10001R.layout.widget_web_view, this);
        getToolbar().setNavigationContentDescription(C9671R.string.toolbar_nav_icon_cont_desc);
        setToolbarMargin();
        this.viewModel = new NotNullObservableProperty<WebViewViewModel>() { // from class: com.expedia.bookings.androidcommon.checkout.BaseWebViewWidget$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(WebViewViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                final WebViewViewModel webViewViewModel = newValue;
                AbstractC80849q<String> webViewURLObservable = webViewViewModel.getWebViewURLObservable();
                final BaseWebViewWidget baseWebViewWidget = this.this$0;
                final Context context2 = context;
                InterfaceC83962c interfaceC83962cSubscribe = webViewURLObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.checkout.BaseWebViewWidget$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String url) {
                        Intrinsics.checkNotNullParameter(url, "url");
                        BaseWebViewWidget baseWebViewWidget2 = baseWebViewWidget;
                        baseWebViewWidget2.setWebView(baseWebViewWidget2.addNewWebViewToWidget(context2));
                        baseWebViewWidget.getWebView().loadUrl(url, webViewViewModel.getWebViewHeaderProvider().headers());
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.this$0.getCompositeDisposable());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addNewWebViewToWidget$lambda$1(Context context, String str, String str2, String str3, String str4, long j14) {
        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
    }

    private final DownloadManager.Request constructRequest(String url, String userAgent, String mimeType, String contentDisposition) {
        String strEncodedPath;
        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(url));
        request.addRequestHeader("User-Agent", userAgent);
        request.setMimeType(mimeType);
        request.setNotificationVisibility(1);
        String strGuessFileName = URLUtil.guessFileName(url, contentDisposition, mimeType);
        HttpUrl httpUrl = HttpUrl.INSTANCE.parse(url);
        if (httpUrl != null && (strEncodedPath = httpUrl.encodedPath()) != null && C41405k.m130413P(strEncodedPath, "/trips/egti-", false, 2, null)) {
            strGuessFileName = contentDisposition.substring(StringsKt.m130335l0(contentDisposition, "filename=", 0, false, 6, null) + 9);
            Intrinsics.checkNotNullExpressionValue(strGuessFileName, "substring(...)");
        }
        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, strGuessFileName);
        return request;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DownloadManager downloadManager_delegate$lambda$0(Context context) {
        Object systemService = context.getSystemService("download");
        Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.app.DownloadManager");
        return (DownloadManager) systemService;
    }

    private final void evaluateSignInButtonClickJavascript(String signInButtonClass) {
        this.webView.evaluateJavascript("\n            document.querySelectorAll('" + signInButtonClass + "').forEach((element) => {\n            var new_element = element.cloneNode(true)\n            element.parentNode.replaceChild(new_element, element);\n            new_element.addEventListener(\"click\", function(event) {\n            event.stopPropagation()\n            document.location.href = '/user/signin'\n            })\n            })", null);
    }

    private final DownloadManager getDownloadManager() {
        return (DownloadManager) this.downloadManager.getValue();
    }

    private final boolean goToNativeURI(String uri, boolean isAuthUrl) {
        try {
            String strReplaceWithBrandName = getViewModel().replaceWithBrandName(uri);
            Intent intent = new Intent();
            if (isAuthUrl) {
                strReplaceWithBrandName = strReplaceWithBrandName + "?launchScreenOnBack=0&pageLocation=CHECKOUT";
            }
            intent.setData(Uri.parse(strReplaceWithBrandName));
            intent.setAction("android.intent.action.VIEW");
            getContext().startActivity(intent);
            return true;
        } catch (ActivityNotFoundException unused) {
            Toast.makeText(getContext(), getContext().getString(C10001R.string.no_app_found_to_handle_link), 1).show();
            return false;
        }
    }

    public static /* synthetic */ boolean goToNativeURI$default(BaseWebViewWidget baseWebViewWidget, String str, boolean z14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: goToNativeURI");
        }
        if ((i14 & 2) != 0) {
            z14 = true;
        }
        return baseWebViewWidget.goToNativeURI(str, z14);
    }

    private final void setToolbarMargin() {
        if (getStatusBarHeight() > 0) {
            ViewGroup.LayoutParams layoutParams = getToolbar().getLayoutParams();
            Intrinsics.m123813h(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = getStatusBarHeight();
            getToolbar().setLayoutParams(marginLayoutParams);
        }
    }

    public static /* synthetic */ void stopPageLoadClearWebHistoryAndGoToNativeURI$default(BaseWebViewWidget baseWebViewWidget, WebView webView, String str, boolean z14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stopPageLoadClearWebHistoryAndGoToNativeURI");
        }
        if ((i14 & 4) != 0) {
            z14 = true;
        }
        baseWebViewWidget.stopPageLoadClearWebHistoryAndGoToNativeURI(webView, str, z14);
    }

    @NotNull
    public final WebView addNewWebViewToWidget(@NotNull final Context context) {
        Window window;
        Intrinsics.checkNotNullParameter(context, "context");
        this.webView.setVisibility(8);
        getContainer().removeView(this.webView);
        WebView webView = new WebView(context);
        webView.setWebViewClient(new DefaultWebClient());
        webView.setWebChromeClient(chromeClient());
        enableWebViewSettings(webView);
        webView.setDownloadListener(new DownloadListener() { // from class: com.expedia.bookings.androidcommon.checkout.a
            @Override // android.webkit.DownloadListener
            public final void onDownloadStart(String str, String str2, String str3, String str4, long j14) {
                BaseWebViewWidget.addNewWebViewToWidget$lambda$1(context, str, str2, str3, str4, j14);
            }
        });
        getToolbar().setOnScrollChangeElevationListener(webView);
        getContainer().addView(webView, 0);
        AppCompatActivity appCompatActivityFindActivity = ContextExtensionsKt.findActivity(context);
        if (appCompatActivityFindActivity != null && (window = appCompatActivityFindActivity.getWindow()) != null) {
            window.setSoftInputMode(16);
        }
        return webView;
    }

    @NotNull
    public WebChromeClient chromeClient() {
        return new WebChromeClient();
    }

    public final void closeConfirmationPage(@NotNull WebView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.stopLoading();
        this.webView.clearHistory();
        FragmentActivity parentActivity = ViewExtensionsKt.getParentActivity(this);
        if (parentActivity != null) {
            parentActivity.finish();
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public void enableWebViewSettings(@NotNull WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.getSettings().setSupportMultipleWindows(true);
        Object applicationContext = getContext().getApplicationContext();
        Intrinsics.m123813h(applicationContext, "null cannot be cast to non-null type com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider");
        webView.getSettings().setUserAgentString(WebViewUtils.INSTANCE.generateUserAgentStringWithDeviceType(new UserAgentStringProviderImpl((BuildConfigProvider) applicationContext).userAgentString(), DeviceUtils.isTablet(getContext())));
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @NotNull
    public final FrameLayout getContainer() {
        return (FrameLayout) this.container.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final UDSLoader getProgressView() {
        return (UDSLoader) this.progressView.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final ComposeView getShareBanner() {
        return (ComposeView) this.shareBanner.getValue(this, $$delegatedProperties[1]);
    }

    public final int getStatusBarHeight() {
        return ((Number) this.statusBarHeight.getValue()).intValue();
    }

    @NotNull
    public final UDSToolbar getToolbar() {
        return (UDSToolbar) this.toolbar.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public WebViewViewModel getViewModel() {
        return (WebViewViewModel) this.viewModel.getValue(this, $$delegatedProperties[4]);
    }

    @NotNull
    public final WebView getWebView() {
        return this.webView;
    }

    public final WebView getWebViewPopUp() {
        return this.webViewPopUp;
    }

    public final void goBackToPDP(@NotNull WebView view) {
        C1525t onBackPressedDispatcher;
        Intrinsics.checkNotNullParameter(view, "view");
        view.stopLoading();
        this.webView.clearHistory();
        FragmentActivity parentActivity = ViewExtensionsKt.getParentActivity(this);
        if (parentActivity == null || (onBackPressedDispatcher = parentActivity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.m4808l();
    }

    public final void hideWebViewPopUp() {
        WebView webView = this.webViewPopUp;
        if (webView != null) {
            Intrinsics.m123812g(webView);
            webView.setVisibility(8);
            this.webView.setVisibility(0);
            getContainer().removeView(this.webViewPopUp);
            this.webViewPopUp = null;
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.webView = addNewWebViewToWidget(context);
    }

    public void onPageFinished(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        redirectSigninClick();
        toggleLoading(false);
    }

    public void onReceivedError(@NotNull WebView view, @NotNull WebResourceError error) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(error, "error");
    }

    public void onReceivedHttpError(@NotNull WebView view, @NotNull WebResourceResponse errorResponse, @NotNull WebResourceRequest request) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(errorResponse, "errorResponse");
        Intrinsics.checkNotNullParameter(request, "request");
    }

    public void onWebPageStarted(@NotNull WebView view, @NotNull String url, Bitmap favicon) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        toggleLoading(true);
    }

    public final void performDownload(@NotNull String url, @NotNull String userAgent, @NotNull String mimetype, @NotNull String contentDisposition) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(userAgent, "userAgent");
        Intrinsics.checkNotNullParameter(mimetype, "mimetype");
        Intrinsics.checkNotNullParameter(contentDisposition, "contentDisposition");
        getDownloadManager().enqueue(constructRequest(url, userAgent, mimetype, contentDisposition));
        Toast.makeText(getContext(), C10001R.string.file_downloading, 1).show();
    }

    public final void redirectSigninClick() {
        evaluateSignInButtonClickJavascript(".login-module");
        evaluateSignInButtonClickJavascript(".sica-sign-in-control-btn");
    }

    public void setExitButtonOnClickListener(@NotNull View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getToolbar().setNavigationOnClickListener(listener);
    }

    public void setViewModel(@NotNull WebViewViewModel webViewViewModel) {
        Intrinsics.checkNotNullParameter(webViewViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[4], webViewViewModel);
    }

    public final void setWebView(@NotNull WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "<set-?>");
        this.webView = webView;
    }

    public final void setWebViewPopUp(WebView webView) {
        this.webViewPopUp = webView;
    }

    public boolean shouldOverrideUrlLoad(@NotNull String url, @NotNull WebView view) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(view, "view");
        if (StringsKt.m130301U(url, "/user/signin", false, 2, null)) {
            String string = getContext().getString(C10001R.string.deeplink_all_brand_sign_in_TEMPLATE);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            stopPageLoadClearWebHistoryAndGoToNativeURI$default(this, view, string, false, 4, null);
        } else {
            hideWebViewPopUp();
            this.webView.loadUrl(url);
        }
        return false;
    }

    public final void stopPageLoadClearWebHistoryAndGoToNativeURI(@NotNull WebView view, @NotNull String uri, boolean isAuthUrl) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(uri, "uri");
        view.stopLoading();
        if (!goToNativeURI(uri, isAuthUrl) || isAuthUrl) {
            return;
        }
        getViewModel().postUrl("about:blank");
    }

    public void toggleLoading(boolean loading) {
        if (getViewModel().getAppTestingStateSource().isAutomation()) {
            return;
        }
        if (loading) {
            getProgressView().setVisibility(0);
        } else {
            getProgressView().setVisibility(8);
        }
    }
}
