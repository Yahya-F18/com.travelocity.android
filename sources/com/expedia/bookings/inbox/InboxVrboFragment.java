package com.expedia.bookings.inbox;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.expedia.account.user.IUserStateManager;
import com.expedia.android.design.component.UDSLoader;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.androidcommon.signin.SignInOptions;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.DeviceUtils;
import com.expedia.bookings.androidcommon.utils.WebViewUtils;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.databinding.FragmentInboxBinding;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.fragment.FragmentDependencyInjector;
import com.expedia.bookings.fragment.WebViewFragment;
import com.expedia.bookings.fragment.WebViewFragmentViewModel;
import com.expedia.bookings.inbox.InboxWebChromeClient;
import com.expedia.bookings.inbox.InboxWebViewClient;
import com.expedia.bookings.platformfeatures.user.IUserAccountRefreshListener;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.C12889Ui;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.UiUtils;
import com.expedia.bookings.utils.UserAccountRefresher;
import com.expedia.bookings.utils.navigation.NavUtilsWrapper;
import com.expedia.bookings.webview.BaseWebViewClientViewModel;
import com.expedia.bookings.webview.WebViewClientViewModelFactory;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.communications.tracking.CommunicationCenterTracking;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import java.io.File;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: InboxVrboFragment.kt */
@Metadata(m122959d1 = {"\u0000\u0094\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0004Ã\u0001Ä\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0006J\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u0006J\u000f\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0006J\u000f\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0006J/\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u001d\u0010\u0019\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0004\u0012\u00020\u00070\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J+\u0010(\u001a\u00020'2\u0006\u0010\"\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010#2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0007H\u0016¢\u0006\u0004\b*\u0010\u0006J!\u0010,\u001a\u00020\u00072\u0006\u0010+\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0007H\u0016¢\u0006\u0004\b.\u0010\u0006J\u000f\u0010/\u001a\u00020\u0007H\u0016¢\u0006\u0004\b/\u0010\u0006J\u000f\u00100\u001a\u00020\u0007H\u0016¢\u0006\u0004\b0\u0010\u0006J\u0017\u00103\u001a\u00020\u00072\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0007H\u0016¢\u0006\u0004\b5\u0010\u0006J\u0017\u00106\u001a\u00020\n2\u0006\u00102\u001a\u000201H\u0007¢\u0006\u0004\b6\u00107J)\u0010<\u001a\u00020\u00072\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u0002082\b\u0010;\u001a\u0004\u0018\u00010\u0018H\u0017¢\u0006\u0004\b<\u0010=J\r\u0010?\u001a\u00020>¢\u0006\u0004\b?\u0010@J/\u0010E\u001a\u00020\u00072\u0006\u00109\u001a\u0002082\u000e\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0A2\u0006\u0010D\u001a\u00020CH\u0017¢\u0006\u0004\bE\u0010FJ\r\u0010H\u001a\u00020G¢\u0006\u0004\bH\u0010IJ\r\u0010J\u001a\u00020\u0007¢\u0006\u0004\bJ\u0010\u0006J\u000f\u0010K\u001a\u00020\u0007H\u0007¢\u0006\u0004\bK\u0010\u0006J9\u0010S\u001a\u00020G2\b\u0010M\u001a\u0004\u0018\u00010L2\u0014\u0010P\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020O0A\u0018\u00010N2\b\u0010R\u001a\u0004\u0018\u00010QH\u0016¢\u0006\u0004\bS\u0010TJ#\u0010W\u001a\u00020G2\b\u0010+\u001a\u0004\u0018\u00010L2\b\u0010V\u001a\u0004\u0018\u00010UH\u0016¢\u0006\u0004\bW\u0010XJ#\u0010Y\u001a\u00020\u00072\b\u0010+\u001a\u0004\u0018\u00010L2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\bY\u0010ZJ-\u0010]\u001a\u00020\u00072\b\u0010+\u001a\u0004\u0018\u00010L2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\\\u001a\u0004\u0018\u00010[H\u0016¢\u0006\u0004\b]\u0010^R\u0017\u0010_\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010bR\u001a\u0010c\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\bc\u0010`\u001a\u0004\bd\u0010bR$\u0010f\u001a\u0004\u0018\u00010e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR$\u0010l\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bl\u0010`\u001a\u0004\bm\u0010b\"\u0004\bn\u0010\rR$\u0010p\u001a\u0004\u0018\u00010o8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR$\u0010w\u001a\u0004\u0018\u00010v8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R(\u0010~\u001a\u0004\u0018\u00010}8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R$\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086.¢\u0006\u0014\n\u0004\b\u000b\u0010`\u001a\u0005\b\u0084\u0001\u0010b\"\u0005\b\u0085\u0001\u0010\rR$\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086.¢\u0006\u0014\n\u0004\b\u0011\u0010`\u001a\u0005\b\u0086\u0001\u0010b\"\u0005\b\u0087\u0001\u0010\rR$\u0010\u0012\u001a\u00020\n8\u0006@\u0006X\u0086.¢\u0006\u0014\n\u0004\b\u0012\u0010`\u001a\u0005\b\u0088\u0001\u0010b\"\u0005\b\u0089\u0001\u0010\rR$\u0010\u0013\u001a\u00020\n8\u0006@\u0006X\u0086.¢\u0006\u0014\n\u0004\b\u0013\u0010`\u001a\u0005\b\u008a\u0001\u0010b\"\u0005\b\u008b\u0001\u0010\rR3\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008c\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u001f\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u0012\u0005\b\u0093\u0001\u0010\u0006\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R\u001a\u0010\u0094\u0001\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0094\u0001\u0010`R!\u0010\u0095\u0001\u001a\n\u0012\u0004\u0012\u00020O\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R'\u0010\u0097\u0001\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020O0A\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0096\u0001R\u001c\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u0098\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R*\u0010\u009c\u0001\u001a\u00030\u009b\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009c\u0001\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0006\b \u0001\u0010¡\u0001R*\u0010£\u0001\u001a\u00030¢\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b£\u0001\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001\"\u0006\b§\u0001\u0010¨\u0001R*\u0010ª\u0001\u001a\u00030©\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bª\u0001\u0010«\u0001\u001a\u0006\b¬\u0001\u0010\u00ad\u0001\"\u0006\b®\u0001\u0010¯\u0001R\u001d\u0010±\u0001\u001a\u00030°\u00018\u0006¢\u0006\u0010\n\u0006\b±\u0001\u0010²\u0001\u001a\u0006\b³\u0001\u0010´\u0001R*\u0010¶\u0001\u001a\u00030µ\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¶\u0001\u0010·\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001\"\u0006\bº\u0001\u0010»\u0001R*\u0010½\u0001\u001a\u00030¼\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b½\u0001\u0010¾\u0001\u001a\u0006\b¿\u0001\u0010À\u0001\"\u0006\bÁ\u0001\u0010Â\u0001¨\u0006Å\u0001"}, m122960d2 = {"Lcom/expedia/bookings/inbox/InboxVrboFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/expedia/bookings/platformfeatures/user/IUserAccountRefreshListener;", "Lcom/expedia/bookings/inbox/InboxWebChromeClient$InboxWebChromeClientCallback;", "Lcom/expedia/bookings/inbox/InboxWebViewClient$InboxWebViewClientCallback;", "<init>", "()V", "", "logCommCenterImpression", "adjustLoggedInViews", "", "url", "bind", "(Ljava/lang/String;)V", "reloadWebPage", "actOnState", "loadWebView", "userAgent", "contentDisposition", "mimetype", "handlePdfDownload", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "setPdfDownloadRelatedParameters", "Lkotlin/Function1;", "Landroid/content/Intent;", "downloadStateReceiveCallback", "()Lkotlin/jvm/functions/Function1;", "Lkotlin/Function0;", "showPermissionDialog", "()Lkotlin/jvm/functions/Function0;", "Lcom/expedia/bookings/webview/BaseWebViewClientViewModel;", "getBaseWebViewClientViewModel", "()Lcom/expedia/bookings/webview/BaseWebViewClientViewModel;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onResume", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "onUserAccountRefreshed", "onUserAccountRefreshFailed", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "onDetach", "getWebViewUrl", "(Landroid/content/Context;)Ljava/lang/String;", "", "requestCode", "resultCode", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Landroid/webkit/DownloadListener;", "setDownloadListener", "()Landroid/webkit/DownloadListener;", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "", "canGoBack", "()Z", "goBack", "handleSignInSignOut", "Landroid/webkit/WebView;", CarsTestingTags.WEB_VIEW, "Landroid/webkit/ValueCallback;", "Landroid/net/Uri;", "filePathCallback", "Landroid/webkit/WebChromeClient$FileChooserParams;", "fileChooserParams", "onFileSelectedCallback", "(Landroid/webkit/WebView;Landroid/webkit/ValueCallback;Landroid/webkit/WebChromeClient$FileChooserParams;)Z", "Landroid/webkit/WebResourceRequest;", ReqResponseLog.KEY_REQUEST, "shouldOverrideUrlLoading", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z", "onPageFinished", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "Landroid/graphics/Bitmap;", "favicon", "onPageStarted", "(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V", "TAG", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", Constants.ARG_URL, "getARG_URL", "Lcom/expedia/bookings/fragment/WebViewFragment$WebViewFragmentListener;", "mListener", "Lcom/expedia/bookings/fragment/WebViewFragment$WebViewFragmentListener;", "getMListener", "()Lcom/expedia/bookings/fragment/WebViewFragment$WebViewFragmentListener;", "setMListener", "(Lcom/expedia/bookings/fragment/WebViewFragment$WebViewFragmentListener;)V", "mUrl", "getMUrl", "setMUrl", "Lcom/expedia/bookings/fragment/WebViewFragmentViewModel;", "viewModel", "Lcom/expedia/bookings/fragment/WebViewFragmentViewModel;", "getViewModel", "()Lcom/expedia/bookings/fragment/WebViewFragmentViewModel;", "setViewModel", "(Lcom/expedia/bookings/fragment/WebViewFragmentViewModel;)V", "Lcom/expedia/bookings/webview/WebViewClientViewModelFactory;", "webViewClientViewModelFactory", "Lcom/expedia/bookings/webview/WebViewClientViewModelFactory;", "getWebViewClientViewModelFactory", "()Lcom/expedia/bookings/webview/WebViewClientViewModelFactory;", "setWebViewClientViewModelFactory", "(Lcom/expedia/bookings/webview/WebViewClientViewModelFactory;)V", "Lcom/expedia/bookings/inbox/InboxVrboViewModel;", "webViewClientViewModel", "Lcom/expedia/bookings/inbox/InboxVrboViewModel;", "getWebViewClientViewModel", "()Lcom/expedia/bookings/inbox/InboxVrboViewModel;", "setWebViewClientViewModel", "(Lcom/expedia/bookings/inbox/InboxVrboViewModel;)V", "getUrl", "setUrl", "getUserAgent", "setUserAgent", "getContentDisposition", "setContentDisposition", "getMimetype", "setMimetype", "Lcom/expedia/bookings/databinding/FragmentInboxBinding;", "binding", "Lcom/expedia/bookings/databinding/FragmentInboxBinding;", "getBinding", "()Lcom/expedia/bookings/databinding/FragmentInboxBinding;", "setBinding", "(Lcom/expedia/bookings/databinding/FragmentInboxBinding;)V", "getBinding$annotations", "mCM", "mUM", "Landroid/webkit/ValueCallback;", "mUMA", "Lcom/expedia/bookings/inbox/InboxWebViewClient;", "inboxWebViewClient", "Lcom/expedia/bookings/inbox/InboxWebViewClient;", "Lcom/expedia/bookings/utils/navigation/NavUtilsWrapper;", "navUtilsWrapper", "Lcom/expedia/bookings/utils/navigation/NavUtilsWrapper;", "getNavUtilsWrapper", "()Lcom/expedia/bookings/utils/navigation/NavUtilsWrapper;", "setNavUtilsWrapper", "(Lcom/expedia/bookings/utils/navigation/NavUtilsWrapper;)V", "Lcom/expedia/bookings/inbox/InboxVrboFragment$Dependencies;", "dependencies", "Lcom/expedia/bookings/inbox/InboxVrboFragment$Dependencies;", "getDependencies", "()Lcom/expedia/bookings/inbox/InboxVrboFragment$Dependencies;", "setDependencies", "(Lcom/expedia/bookings/inbox/InboxVrboFragment$Dependencies;)V", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "getUserLoginStateChangeListener", "()Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "setUserLoginStateChangeListener", "(Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;)V", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "setTnLEvaluator", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Lcom/expedia/communications/tracking/CommunicationCenterTracking;", "communicationCenterTracking", "Lcom/expedia/communications/tracking/CommunicationCenterTracking;", "getCommunicationCenterTracking", "()Lcom/expedia/communications/tracking/CommunicationCenterTracking;", "setCommunicationCenterTracking", "(Lcom/expedia/communications/tracking/CommunicationCenterTracking;)V", "Dependencies", "Injector", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class InboxVrboFragment extends Fragment implements IUserAccountRefreshListener, InboxWebChromeClient.InboxWebChromeClientCallback, InboxWebViewClient.InboxWebViewClientCallback {
    public static final int $stable = 8;

    @NotNull
    private final String ARG_URL;

    @NotNull
    private final String TAG;
    private FragmentInboxBinding binding;
    public CommunicationCenterTracking communicationCenterTracking;

    @NotNull
    private final C83961b compositeDisposable;
    public String contentDisposition;
    public Dependencies dependencies;
    private InboxWebViewClient inboxWebViewClient;
    private String mCM;
    private WebViewFragment.WebViewFragmentListener mListener;
    private ValueCallback<Uri> mUM;
    private ValueCallback<Uri[]> mUMA;
    private String mUrl;
    public String mimetype;
    public NavUtilsWrapper navUtilsWrapper;
    public TnLEvaluator tnLEvaluator;
    public String url;
    public String userAgent;
    public UserLoginStateChangeListener userLoginStateChangeListener;
    private WebViewFragmentViewModel viewModel;
    private InboxVrboViewModel webViewClientViewModel;
    private WebViewClientViewModelFactory webViewClientViewModelFactory;

    /* compiled from: InboxVrboFragment.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/inbox/InboxVrboFragment$Dependencies;", "", "userStateManager", "Lcom/expedia/account/user/IUserStateManager;", "userAccountRefresher", "Lcom/expedia/bookings/utils/UserAccountRefresher;", "<init>", "(Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/utils/UserAccountRefresher;)V", "getUserStateManager", "()Lcom/expedia/account/user/IUserStateManager;", "getUserAccountRefresher", "()Lcom/expedia/bookings/utils/UserAccountRefresher;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Dependencies {
        public static final int $stable = 8;

        @NotNull
        private final UserAccountRefresher userAccountRefresher;

        @NotNull
        private final IUserStateManager userStateManager;

        public Dependencies(@NotNull IUserStateManager userStateManager, @NotNull UserAccountRefresher userAccountRefresher) {
            Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
            Intrinsics.checkNotNullParameter(userAccountRefresher, "userAccountRefresher");
            this.userStateManager = userStateManager;
            this.userAccountRefresher = userAccountRefresher;
        }

        @NotNull
        public final UserAccountRefresher getUserAccountRefresher() {
            return this.userAccountRefresher;
        }

        @NotNull
        public final IUserStateManager getUserStateManager() {
            return this.userStateManager;
        }
    }

    /* compiled from: InboxVrboFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0002H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/inbox/InboxVrboFragment$Injector;", "Lcom/expedia/bookings/fragment/FragmentDependencyInjector;", "Lcom/expedia/bookings/inbox/InboxVrboFragment;", "dependencies", "Lcom/expedia/bookings/inbox/InboxVrboFragment$Dependencies;", "<init>", "(Lcom/expedia/bookings/inbox/InboxVrboFragment$Dependencies;)V", "getDependencies", "()Lcom/expedia/bookings/inbox/InboxVrboFragment$Dependencies;", "fragmentClass", "Ljava/lang/Class;", "getFragmentClass", "()Ljava/lang/Class;", "inject", "", "fragment", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Injector extends FragmentDependencyInjector<InboxVrboFragment> {
        public static final int $stable = 8;

        @NotNull
        private final Dependencies dependencies;

        @NotNull
        private final Class<InboxVrboFragment> fragmentClass;

        public Injector(@NotNull Dependencies dependencies) {
            Intrinsics.checkNotNullParameter(dependencies, "dependencies");
            this.dependencies = dependencies;
            this.fragmentClass = InboxVrboFragment.class;
        }

        @NotNull
        public final Dependencies getDependencies() {
            return this.dependencies;
        }

        @Override // com.expedia.bookings.fragment.FragmentDependencyInjector
        @NotNull
        public Class<InboxVrboFragment> getFragmentClass() {
            return this.fragmentClass;
        }

        @Override // com.expedia.bookings.fragment.FragmentDependencyInjector
        public void inject(@NotNull InboxVrboFragment fragment) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            fragment.setDependencies(this.dependencies);
        }
    }

    public InboxVrboFragment() {
        String string = InboxVrboFragment.class.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.TAG = string;
        this.ARG_URL = Constants.ARG_URL;
        this.compositeDisposable = new C83961b();
    }

    private final void actOnState() {
        FragmentInboxBinding fragmentInboxBinding;
        WebView webView;
        String str = this.mUrl;
        if (str == null || (fragmentInboxBinding = this.binding) == null || (webView = fragmentInboxBinding.webView) == null) {
            return;
        }
        webView.loadUrl(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void adjustLoggedInViews() {
        ComposeView composeView;
        ConstraintLayout constraintLayout;
        ComposeView composeView2;
        ConstraintLayout constraintLayout2;
        UDSLoader uDSLoader;
        if (!getDependencies().getUserStateManager().isUserAuthenticated()) {
            FragmentInboxBinding fragmentInboxBinding = this.binding;
            if (fragmentInboxBinding != null && (constraintLayout = fragmentInboxBinding.loggedInView) != null) {
                constraintLayout.setVisibility(8);
            }
            FragmentInboxBinding fragmentInboxBinding2 = this.binding;
            if (fragmentInboxBinding2 == null || (composeView = fragmentInboxBinding2.inboxAccountSignIn) == null) {
                return;
            }
            composeView.setVisibility(0);
            return;
        }
        if (canGoBack()) {
            return;
        }
        FragmentInboxBinding fragmentInboxBinding3 = this.binding;
        if (fragmentInboxBinding3 != null && (uDSLoader = fragmentInboxBinding3.webviewProgressView) != null) {
            uDSLoader.setVisibility(0);
        }
        FragmentInboxBinding fragmentInboxBinding4 = this.binding;
        if (fragmentInboxBinding4 != null && (constraintLayout2 = fragmentInboxBinding4.loggedInView) != null) {
            constraintLayout2.setVisibility(0);
        }
        FragmentInboxBinding fragmentInboxBinding5 = this.binding;
        if (fragmentInboxBinding5 != null && (composeView2 = fragmentInboxBinding5.inboxAccountSignIn) != null) {
            composeView2.setVisibility(8);
        }
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        bind(getWebViewUrl(fragmentActivityRequireActivity));
    }

    private final void bind(String url) {
        UDSToolbar uDSToolbar;
        this.mUrl = url;
        loadWebView();
        actOnState();
        FragmentInboxBinding fragmentInboxBinding = this.binding;
        if (fragmentInboxBinding == null || (uDSToolbar = fragmentInboxBinding.toolbar) == null) {
            return;
        }
        uDSToolbar.setNavIcon(null);
        uDSToolbar.setToolbarTitle(uDSToolbar.getContext().getString(C9869R.string.inbox_tab));
        uDSToolbar.setRightActionEnable(true);
        uDSToolbar.setRightActionIcon(Integer.valueOf(C9869R.drawable.itin_refresh_icon));
        uDSToolbar.setRightActionClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.inbox.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f48450d.reloadWebPage();
            }
        });
        String string = uDSToolbar.getContext().getString(C9869R.string.toolbar_right_action_refresh_cont_desc);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        uDSToolbar.setRightActionAccessibilityText(string);
    }

    private final Function1<Intent, Unit> downloadStateReceiveCallback() {
        return new Function1() { // from class: com.expedia.bookings.inbox.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return InboxVrboFragment.downloadStateReceiveCallback$lambda$6(this.f48449d, (Intent) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit downloadStateReceiveCallback$lambda$6(InboxVrboFragment inboxVrboFragment, Intent intent) {
        FragmentInboxBinding fragmentInboxBinding;
        WebView webView;
        Context context;
        if (intent != null && (fragmentInboxBinding = inboxVrboFragment.binding) != null && (webView = fragmentInboxBinding.webView) != null && (context = webView.getContext()) != null) {
            context.startActivity(intent);
        }
        return Unit.f159932a;
    }

    private final BaseWebViewClientViewModel getBaseWebViewClientViewModel() {
        WebViewClientViewModelFactory webViewClientViewModelFactory = this.webViewClientViewModelFactory;
        Intrinsics.m123812g(webViewClientViewModelFactory);
        return webViewClientViewModelFactory.getWebViewClientViewModel(WebViewFragment.TrackingName.InboxVrboWebView);
    }

    private final void handlePdfDownload(String url, String userAgent, String contentDisposition, String mimetype) {
        setPdfDownloadRelatedParameters(url, userAgent, contentDisposition, mimetype);
        WebViewFragmentViewModel webViewFragmentViewModel = this.viewModel;
        if (webViewFragmentViewModel != null) {
            webViewFragmentViewModel.showPermissionDialog = showPermissionDialog();
        }
        WebViewFragmentViewModel webViewFragmentViewModel2 = this.viewModel;
        if (webViewFragmentViewModel2 != null) {
            webViewFragmentViewModel2.downloadStateReceived = downloadStateReceiveCallback();
        }
        WebViewFragmentViewModel webViewFragmentViewModel3 = this.viewModel;
        if (webViewFragmentViewModel3 != null) {
            webViewFragmentViewModel3.performPdfDownload(url, userAgent, contentDisposition, mimetype);
        }
    }

    private final void loadWebView() {
        WebView webView;
        InboxWebChromeClient inboxWebChromeClient = new InboxWebChromeClient(this);
        this.inboxWebViewClient = new InboxWebViewClient(this);
        FragmentInboxBinding fragmentInboxBinding = this.binding;
        if (fragmentInboxBinding == null || (webView = fragmentInboxBinding.webView) == null) {
            return;
        }
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setLoadWithOverviewMode(true);
        webView.setDownloadListener(setDownloadListener());
        webView.getSettings().setDomStorageEnabled(true);
        WebSettings settings = webView.getSettings();
        WebViewUtils.Companion companion = WebViewUtils.INSTANCE;
        String userAgentString = webView.getSettings().getUserAgentString();
        Intrinsics.checkNotNullExpressionValue(userAgentString, "getUserAgentString(...)");
        settings.setUserAgentString(companion.generateUserAgentStringWithDeviceType(userAgentString, DeviceUtils.isTablet(webView.getContext())));
        webView.getSettings().setUseWideViewPort(true);
        webView.getSettings().setDisplayZoomControls(false);
        webView.getSettings().setBuiltInZoomControls(false);
        BaseWebViewClientViewModel baseWebViewClientViewModel = getBaseWebViewClientViewModel();
        Intrinsics.m123813h(baseWebViewClientViewModel, "null cannot be cast to non-null type com.expedia.bookings.inbox.InboxVrboViewModel");
        InboxVrboViewModel inboxVrboViewModel = (InboxVrboViewModel) baseWebViewClientViewModel;
        this.webViewClientViewModel = inboxVrboViewModel;
        if (inboxVrboViewModel != null) {
            inboxVrboViewModel.setListener(this.mListener);
        }
        InboxWebViewClient inboxWebViewClient = this.inboxWebViewClient;
        Intrinsics.m123813h(inboxWebViewClient, "null cannot be cast to non-null type com.expedia.bookings.inbox.InboxWebViewClient");
        webView.setWebViewClient(inboxWebViewClient);
        webView.setWebChromeClient(inboxWebChromeClient);
    }

    private final void logCommCenterImpression() {
        getCommunicationCenterTracking().getTracking().trackEvent("CommunicationCenter empty state unauthenticated sign in impression tracking", "CommunicationCenter empty state unauthenticated sign in impression tracking", MJExtensionShareKt.SHARE_TRIP_EVENT_IMPRESSION, C41077t.m123595o(new Pair(UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "CommunicationCenter.Empty.Unauthenticated.SignIn.Impression")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reloadWebPage() {
        WebView webView;
        FragmentInboxBinding fragmentInboxBinding = this.binding;
        if (fragmentInboxBinding == null || (webView = fragmentInboxBinding.webView) == null) {
            return;
        }
        webView.reload();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setDownloadListener$lambda$5(InboxVrboFragment inboxVrboFragment, String str, String str2, String str3, String mimetype, long j14) {
        WebView webView;
        Context context;
        Intrinsics.checkNotNullParameter(mimetype, "mimetype");
        if (Intrinsics.m123810e(mimetype, "application/pdf")) {
            WebViewFragmentViewModel webViewFragmentViewModel = inboxVrboFragment.viewModel;
            Intrinsics.m123812g(webViewFragmentViewModel);
            webViewFragmentViewModel.addListener();
            Intrinsics.m123812g(str);
            Intrinsics.m123812g(str2);
            Intrinsics.m123812g(str3);
            inboxVrboFragment.handlePdfDownload(str, str2, str3, mimetype);
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        FragmentInboxBinding fragmentInboxBinding = inboxVrboFragment.binding;
        if (fragmentInboxBinding == null || (webView = fragmentInboxBinding.webView) == null || (context = webView.getContext()) == null) {
            return;
        }
        context.startActivity(intent);
    }

    private final void setPdfDownloadRelatedParameters(String url, String userAgent, String contentDisposition, String mimetype) {
        setUrl(url);
        setUserAgent(userAgent);
        setContentDisposition(contentDisposition);
        setMimetype(mimetype);
    }

    private final Function0<Unit> showPermissionDialog() {
        return new Function0() { // from class: com.expedia.bookings.inbox.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InboxVrboFragment.showPermissionDialog$lambda$7(this.f48448d);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showPermissionDialog$lambda$7(InboxVrboFragment inboxVrboFragment) {
        if (inboxVrboFragment.getActivity() != null && inboxVrboFragment.isAdded()) {
            WebViewFragmentViewModel webViewFragmentViewModel = inboxVrboFragment.viewModel;
            Intrinsics.m123812g(webViewFragmentViewModel);
            inboxVrboFragment.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, webViewFragmentViewModel.downloadResultCode);
        }
        return Unit.f159932a;
    }

    public final boolean canGoBack() {
        WebView webView;
        FragmentInboxBinding fragmentInboxBinding = this.binding;
        return (fragmentInboxBinding == null || (webView = fragmentInboxBinding.webView) == null || !webView.canGoBack()) ? false : true;
    }

    @NotNull
    public final String getARG_URL() {
        return this.ARG_URL;
    }

    public final FragmentInboxBinding getBinding() {
        return this.binding;
    }

    @NotNull
    public final CommunicationCenterTracking getCommunicationCenterTracking() {
        CommunicationCenterTracking communicationCenterTracking = this.communicationCenterTracking;
        if (communicationCenterTracking != null) {
            return communicationCenterTracking;
        }
        Intrinsics.m123828w("communicationCenterTracking");
        return null;
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @NotNull
    public final String getContentDisposition() {
        String str = this.contentDisposition;
        if (str != null) {
            return str;
        }
        Intrinsics.m123828w("contentDisposition");
        return null;
    }

    @NotNull
    public final Dependencies getDependencies() {
        Dependencies dependencies = this.dependencies;
        if (dependencies != null) {
            return dependencies;
        }
        Intrinsics.m123828w("dependencies");
        return null;
    }

    public final WebViewFragment.WebViewFragmentListener getMListener() {
        return this.mListener;
    }

    public final String getMUrl() {
        return this.mUrl;
    }

    @NotNull
    public final String getMimetype() {
        String str = this.mimetype;
        if (str != null) {
            return str;
        }
        Intrinsics.m123828w("mimetype");
        return null;
    }

    @NotNull
    public final NavUtilsWrapper getNavUtilsWrapper() {
        NavUtilsWrapper navUtilsWrapper = this.navUtilsWrapper;
        if (navUtilsWrapper != null) {
            return navUtilsWrapper;
        }
        Intrinsics.m123828w("navUtilsWrapper");
        return null;
    }

    @NotNull
    public final String getTAG() {
        return this.TAG;
    }

    @NotNull
    public final TnLEvaluator getTnLEvaluator() {
        TnLEvaluator tnLEvaluator = this.tnLEvaluator;
        if (tnLEvaluator != null) {
            return tnLEvaluator;
        }
        Intrinsics.m123828w("tnLEvaluator");
        return null;
    }

    @NotNull
    public final String getUrl() {
        String str = this.url;
        if (str != null) {
            return str;
        }
        Intrinsics.m123828w("url");
        return null;
    }

    @NotNull
    public final String getUserAgent() {
        String str = this.userAgent;
        if (str != null) {
            return str;
        }
        Intrinsics.m123828w("userAgent");
        return null;
    }

    @NotNull
    public final UserLoginStateChangeListener getUserLoginStateChangeListener() {
        UserLoginStateChangeListener userLoginStateChangeListener = this.userLoginStateChangeListener;
        if (userLoginStateChangeListener != null) {
            return userLoginStateChangeListener;
        }
        Intrinsics.m123828w("userLoginStateChangeListener");
        return null;
    }

    public final WebViewFragmentViewModel getViewModel() {
        return this.viewModel;
    }

    public final InboxVrboViewModel getWebViewClientViewModel() {
        return this.webViewClientViewModel;
    }

    public final WebViewClientViewModelFactory getWebViewClientViewModelFactory() {
        return this.webViewClientViewModelFactory;
    }

    @NotNull
    public final String getWebViewUrl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        EndpointProviderInterface endpointProviderInterfaceEndpointProvider = C12889Ui.getApplication(context).appComponent().endpointProvider();
        Intrinsics.checkNotNullExpressionValue(endpointProviderInterfaceEndpointProvider, "endpointProvider(...)");
        return endpointProviderInterfaceEndpointProvider.getVrboBaseUrl() + "traveler/th/inbox?vrbex=true&native=true";
    }

    public final void goBack() {
        WebView webView;
        FragmentInboxBinding fragmentInboxBinding = this.binding;
        if (fragmentInboxBinding == null || (webView = fragmentInboxBinding.webView) == null) {
            return;
        }
        webView.goBack();
    }

    public final void handleSignInSignOut() {
        InterfaceC83962c interfaceC83962cSubscribe = getUserLoginStateChangeListener().getUserLoginStateChanged().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.inbox.InboxVrboFragment.handleSignInSignOut.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                InboxVrboFragment.this.adjustLoggedInViews();
            }
        }, new InterfaceC88517g() { // from class: com.expedia.bookings.inbox.InboxVrboFragment.handleSignInSignOut.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
                InboxVrboFragment.this.adjustLoggedInViews();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    @Override // androidx.fragment.app.Fragment
    @kotlin.Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onActivityResult(int r3, int r4, android.content.Intent r5) {
        /*
            r2 = this;
            super.onActivityResult(r3, r4, r5)
            r0 = -1
            r1 = 0
            if (r4 != r0) goto L2e
            r4 = 1
            if (r3 != r4) goto L2e
            android.webkit.ValueCallback<android.net.Uri[]> r3 = r2.mUMA
            if (r3 != 0) goto Lf
            return
        Lf:
            r3 = 0
            if (r5 != 0) goto L1f
            java.lang.String r5 = r2.mCM
            if (r5 == 0) goto L2e
            android.net.Uri[] r4 = new android.net.Uri[r4]
            android.net.Uri r5 = android.net.Uri.parse(r5)
            r4[r3] = r5
            goto L2f
        L1f:
            java.lang.String r5 = r5.getDataString()
            if (r5 == 0) goto L2e
            android.net.Uri[] r4 = new android.net.Uri[r4]
            android.net.Uri r5 = android.net.Uri.parse(r5)
            r4[r3] = r5
            goto L2f
        L2e:
            r4 = r1
        L2f:
            android.webkit.ValueCallback<android.net.Uri[]> r3 = r2.mUMA
            if (r3 == 0) goto L36
            r3.onReceiveValue(r4)
        L36:
            r2.mUMA = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.inbox.InboxVrboFragment.onActivityResult(int, int, android.content.Intent):void");
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        getDependencies().getUserAccountRefresher().addUserAccountRefreshListener(this);
        this.mListener = (WebViewFragment.WebViewFragmentListener) C10637Ui.findFragmentListener(this, WebViewFragment.WebViewFragmentListener.class, false);
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentInboxBinding fragmentInboxBindingInflate = FragmentInboxBinding.inflate(inflater, container, false);
        this.binding = fragmentInboxBindingInflate;
        Intrinsics.m123812g(fragmentInboxBindingInflate);
        FrameLayout root = fragmentInboxBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.binding = null;
        this.compositeDisposable.dispose();
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        WebViewFragmentViewModel webViewFragmentViewModel = this.viewModel;
        if (webViewFragmentViewModel != null) {
            webViewFragmentViewModel.removeListener();
        }
        getDependencies().getUserAccountRefresher().removeUserAccountRefreshListener(this);
        InboxVrboViewModel inboxVrboViewModel = this.webViewClientViewModel;
        if (inboxVrboViewModel == null || inboxVrboViewModel == null) {
            return;
        }
        inboxVrboViewModel.setListener(null);
    }

    @Override // com.expedia.bookings.inbox.InboxWebChromeClient.InboxWebChromeClientCallback
    public boolean onFileSelectedCallback(WebView webView, ValueCallback<Uri[]> filePathCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        ValueCallback<Uri[]> valueCallback = this.mUMA;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(null);
        }
        this.mUMA = filePathCallback;
        UiUtils uiUtils = UiUtils.INSTANCE;
        File fileData = uiUtils.getFileData();
        if (fileData != null) {
            this.mCM = "file:" + fileData.getAbsolutePath();
        }
        startActivityForResult(uiUtils.generateFileOpenerIntent(this.mCM, fileData), 1);
        return true;
    }

    @Override // com.expedia.bookings.inbox.InboxWebViewClient.InboxWebViewClientCallback
    public void onPageFinished(WebView view, String url) {
        UDSLoader uDSLoader;
        FragmentInboxBinding fragmentInboxBinding = this.binding;
        if (fragmentInboxBinding == null || (uDSLoader = fragmentInboxBinding.webviewProgressView) == null) {
            return;
        }
        uDSLoader.setVisibility(8);
    }

    @Override // com.expedia.bookings.inbox.InboxWebViewClient.InboxWebViewClientCallback
    public void onPageStarted(WebView view, String url, Bitmap favicon) {
        UDSLoader uDSLoader;
        FragmentInboxBinding fragmentInboxBinding = this.binding;
        if (fragmentInboxBinding == null || (uDSLoader = fragmentInboxBinding.webviewProgressView) == null) {
            return;
        }
        uDSLoader.setVisibility(0);
    }

    @Override // androidx.fragment.app.Fragment
    @Deprecated
    public void onRequestPermissionsResult(int requestCode, @NotNull String[] permissions, @NotNull int[] grantResults) {
        WebViewFragmentViewModel webViewFragmentViewModel;
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        WebViewFragmentViewModel webViewFragmentViewModel2 = this.viewModel;
        if (webViewFragmentViewModel2 == null || !webViewFragmentViewModel2.checkPermissionGranted(requestCode, grantResults) || (webViewFragmentViewModel = this.viewModel) == null) {
            return;
        }
        webViewFragmentViewModel.performPdfDownload(getUrl(), getUserAgent(), getContentDisposition(), getMimetype());
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (getDependencies().getUserStateManager().isUserAuthenticated()) {
            getTnLEvaluator().report(TnLMVTValue.COMMUNICATION_CENTER_INBOX);
        } else {
            logCommCenterImpression();
        }
    }

    @Override // com.expedia.bookings.platformfeatures.user.IUserAccountRefreshListener
    public void onUserAccountRefreshFailed() {
        adjustLoggedInViews();
    }

    @Override // com.expedia.bookings.platformfeatures.user.IUserAccountRefreshListener
    public void onUserAccountRefreshed() {
        adjustLoggedInViews();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        ComposeView composeView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        handleSignInSignOut();
        FragmentInboxBinding fragmentInboxBinding = this.binding;
        if (fragmentInboxBinding != null && (composeView = fragmentInboxBinding.inboxAccountSignIn) != null) {
            composeView.setViewCompositionStrategy(InterfaceC3552y2.d.f19893b);
            composeView.setContent(C76975c.m241306c(1002614313, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.inbox.InboxVrboFragment$onViewCreated$1$1

                /* compiled from: InboxVrboFragment.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @SourceDebugExtension
                /* renamed from: com.expedia.bookings.inbox.InboxVrboFragment$onViewCreated$1$1$1 */
                public static final class C113231 implements Function2<InterfaceC3048a, Integer, Unit> {
                    final /* synthetic */ InboxVrboFragment this$0;

                    public C113231(InboxVrboFragment inboxVrboFragment) {
                        this.this$0 = inboxVrboFragment;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(InboxVrboFragment inboxVrboFragment) {
                        NavUtilsWrapper navUtilsWrapper = inboxVrboFragment.getNavUtilsWrapper();
                        Context contextRequireContext = inboxVrboFragment.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                        navUtilsWrapper.goToSignIn(contextRequireContext, inboxVrboFragment.getDependencies().getUserStateManager(), new SignInOptions(false, false, null, false, null, null, 54, null));
                        inboxVrboFragment.getCommunicationCenterTracking().getTracking().trackEvent("CommunicationCenter empty state unauthenticated sign in click tracking", "CommunicationCenter empty state unauthenticated sign in click tracking", MJExtensionShareKt.SHARE_TRIP_EVENT_CLICK, C41077t.m123595o(new Pair(UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "CommunicationCenter.Empty.Unauthenticated.SignIn.Click")));
                        return Unit.f159932a;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                        invoke(interfaceC3048a, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                            interfaceC3048a.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(1960913556, i14, -1, "com.expedia.bookings.inbox.InboxVrboFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous> (InboxVrboFragment.kt:125)");
                        }
                        interfaceC3048a.mo12271u(-1505606826);
                        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
                        final InboxVrboFragment inboxVrboFragment = this.this$0;
                        Object objMo12199O = interfaceC3048a.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = 
                            /*  JADX ERROR: Method code generation error
                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x003d: CONSTRUCTOR (r0v3 'objMo12199O' java.lang.Object) = (r3v1 'inboxVrboFragment' com.expedia.bookings.inbox.InboxVrboFragment A[DONT_INLINE]) A[MD:(com.expedia.bookings.inbox.InboxVrboFragment):void (m)] (LINE:8) call: com.expedia.bookings.inbox.h.<init>(com.expedia.bookings.inbox.InboxVrboFragment):void type: CONSTRUCTOR in method: com.expedia.bookings.inbox.InboxVrboFragment$onViewCreated$1$1.1.invoke(androidx.compose.runtime.a, int):void, file: classes4.dex
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:298)
                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:277)
                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.expedia.bookings.inbox.h, state: NOT_LOADED
                                	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                	... 25 more
                                */
                            /*
                                this = this;
                                r0 = r5 & 3
                                r1 = 2
                                if (r0 != r1) goto L10
                                boolean r0 = r4.mo12229d()
                                if (r0 != 0) goto Lc
                                goto L10
                            Lc:
                                r4.mo12256p()
                                return
                            L10:
                                boolean r0 = androidx.compose.runtime.C3049b.m12463J()
                                if (r0 == 0) goto L1f
                                r0 = -1
                                java.lang.String r1 = "com.expedia.bookings.inbox.InboxVrboFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous> (InboxVrboFragment.kt:125)"
                                r2 = 1960913556(0x74e12a94, float:1.4271611E32)
                                androidx.compose.runtime.C3049b.m12472S(r2, r5, r0, r1)
                            L1f:
                                r5 = -1505606826(0xffffffffa6424356, float:-6.739853E-16)
                                r4.mo12271u(r5)
                                com.expedia.bookings.inbox.InboxVrboFragment r5 = r3.this$0
                                boolean r5 = r4.mo12203Q(r5)
                                com.expedia.bookings.inbox.InboxVrboFragment r3 = r3.this$0
                                java.lang.Object r0 = r4.mo12199O()
                                if (r5 != 0) goto L3b
                                androidx.compose.runtime.a$a r5 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
                                java.lang.Object r5 = r5.m12453a()
                                if (r0 != r5) goto L43
                            L3b:
                                com.expedia.bookings.inbox.h r0 = new com.expedia.bookings.inbox.h
                                r0.<init>(r3)
                                r4.mo12187I(r0)
                            L43:
                                kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
                                r4.mo12262r()
                                r3 = 0
                                r5 = 1
                                r1 = 0
                                com.expedia.bookings.inbox.InboxSignInViewKt.InboxSignInView(r1, r0, r4, r3, r5)
                                boolean r3 = androidx.compose.runtime.C3049b.m12463J()
                                if (r3 == 0) goto L57
                                androidx.compose.runtime.C3049b.m12471R()
                            L57:
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.inbox.InboxVrboFragment$onViewCreated$1$1.C113231.invoke(androidx.compose.runtime.a, int):void");
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                        invoke(interfaceC3048a, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                            interfaceC3048a.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(1002614313, i14, -1, "com.expedia.bookings.inbox.InboxVrboFragment.onViewCreated.<anonymous>.<anonymous> (InboxVrboFragment.kt:124)");
                        }
                        kotlin.Function0.m31514c(C76975c.m241308e(1960913556, true, new C113231(this.this$0), interfaceC3048a, 54), interfaceC3048a, 6);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }));
            }
            adjustLoggedInViews();
        }

        public final void setBinding(FragmentInboxBinding fragmentInboxBinding) {
            this.binding = fragmentInboxBinding;
        }

        public final void setCommunicationCenterTracking(@NotNull CommunicationCenterTracking communicationCenterTracking) {
            Intrinsics.checkNotNullParameter(communicationCenterTracking, "<set-?>");
            this.communicationCenterTracking = communicationCenterTracking;
        }

        public final void setContentDisposition(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.contentDisposition = str;
        }

        public final void setDependencies(@NotNull Dependencies dependencies) {
            Intrinsics.checkNotNullParameter(dependencies, "<set-?>");
            this.dependencies = dependencies;
        }

        @NotNull
        public final DownloadListener setDownloadListener() {
            return new DownloadListener() { // from class: com.expedia.bookings.inbox.d
                @Override // android.webkit.DownloadListener
                public final void onDownloadStart(String str, String str2, String str3, String str4, long j14) {
                    InboxVrboFragment.setDownloadListener$lambda$5(this.f48447a, str, str2, str3, str4, j14);
                }
            };
        }

        public final void setMListener(WebViewFragment.WebViewFragmentListener webViewFragmentListener) {
            this.mListener = webViewFragmentListener;
        }

        public final void setMUrl(String str) {
            this.mUrl = str;
        }

        public final void setMimetype(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.mimetype = str;
        }

        public final void setNavUtilsWrapper(@NotNull NavUtilsWrapper navUtilsWrapper) {
            Intrinsics.checkNotNullParameter(navUtilsWrapper, "<set-?>");
            this.navUtilsWrapper = navUtilsWrapper;
        }

        public final void setTnLEvaluator(@NotNull TnLEvaluator tnLEvaluator) {
            Intrinsics.checkNotNullParameter(tnLEvaluator, "<set-?>");
            this.tnLEvaluator = tnLEvaluator;
        }

        public final void setUrl(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.url = str;
        }

        public final void setUserAgent(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.userAgent = str;
        }

        public final void setUserLoginStateChangeListener(@NotNull UserLoginStateChangeListener userLoginStateChangeListener) {
            Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "<set-?>");
            this.userLoginStateChangeListener = userLoginStateChangeListener;
        }

        public final void setViewModel(WebViewFragmentViewModel webViewFragmentViewModel) {
            this.viewModel = webViewFragmentViewModel;
        }

        public final void setWebViewClientViewModel(InboxVrboViewModel inboxVrboViewModel) {
            this.webViewClientViewModel = inboxVrboViewModel;
        }

        public final void setWebViewClientViewModelFactory(WebViewClientViewModelFactory webViewClientViewModelFactory) {
            this.webViewClientViewModelFactory = webViewClientViewModelFactory;
        }

        @Override // com.expedia.bookings.inbox.InboxWebViewClient.InboxWebViewClientCallback
        public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
            InboxWebViewClient inboxWebViewClient = this.inboxWebViewClient;
            if (inboxWebViewClient == null) {
                return false;
            }
            Context context = getContext();
            InboxVrboViewModel inboxVrboViewModel = this.webViewClientViewModel;
            Intrinsics.m123813h(inboxVrboViewModel, "null cannot be cast to non-null type com.expedia.bookings.webview.BaseWebViewClientViewModel");
            return inboxWebViewClient.checkUrlVrbo(request, context, inboxVrboViewModel);
        }

        public static /* synthetic */ void getBinding$annotations() {
        }
    }
