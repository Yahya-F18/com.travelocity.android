package com.expedia.bookings.androidcommon.checkout;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import android.view.Window;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.JavascriptInterface;
import android.webkit.WebBackForwardList;
import android.webkit.WebChromeClient;
import android.webkit.WebHistoryItem;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.android.foundation.remotelogger.model.Log;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.checkout.BaseWebViewWidget;
import com.expedia.bookings.androidcommon.checkout.CheckoutLoggingEvent;
import com.expedia.bookings.androidcommon.checkout.WebCheckoutView;
import com.expedia.bookings.androidcommon.checkout.WebViewViewModel;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.loading.LoadingOverlayWidget;
import com.expedia.bookings.androidcommon.screenshotdetector.ScreenshotSharingProviderConfirmation;
import com.expedia.bookings.androidcommon.socialshare.ShareBannerComponentKt;
import com.expedia.bookings.androidcommon.socialshare.ShareBannerProvider;
import com.expedia.bookings.androidcommon.socialshare.ShareBannerViewModel;
import com.expedia.bookings.androidcommon.socialshare.ShareParams;
import com.expedia.bookings.androidcommon.utils.AccessibilityUtil;
import com.expedia.bookings.androidcommon.utils.DeviceUtils;
import com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource;
import com.expedia.bookings.androidcommon.utils.WebViewUtils;
import com.expedia.bookings.deeplink.VrboTripsDeepLinkParserHelperImpl;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.launch.referral.landing.IdentifiersLandingPage;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.utils.graphics.ArrowXDrawableUtil;
import com.expedia.bookings.webview.WebViewConstants;
import com.expedia.cars.utils.CarSearchUrlQueryParams;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.cars.utils.Navigation;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.flights.pricedrop.dialog.PriceDropProtectionTermsFragment;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.util.NotNullObservableProperty;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlin.text.C41405k;
import kotlin.text.MatchGroup;
import kotlin.text.MatchGroupCollection;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import okio.Segment;
import oq2.ShareBannerData;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import vt3.C78332b;
import ws3.AbstractC80849q;
import wt2.C80866a;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: WebCheckoutView.kt */
@Metadata(m122959d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u009e\u00012\u00020\u0001:\u0004\u009e\u0001\u009f\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u000eJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010\u0014J\u000f\u0010!\u001a\u00020\u0012H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\fH\u0002¢\u0006\u0004\b#\u0010\u001dJ\u000f\u0010$\u001a\u00020\fH\u0002¢\u0006\u0004\b$\u0010\u001dJ\u0017\u0010%\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b%\u0010\u0014J\u0017\u0010&\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b&\u0010\u0014J\u0017\u0010'\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b'\u0010\u0014J\u0017\u0010(\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b(\u0010\u0014J\u0017\u0010)\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b)\u0010\u0014J\u0017\u0010*\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b*\u0010\u0014J\u0017\u0010+\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b+\u0010\u0014J\u000f\u0010,\u001a\u00020\u0012H\u0002¢\u0006\u0004\b,\u0010\"J\u000f\u0010-\u001a\u00020\u0012H\u0002¢\u0006\u0004\b-\u0010\"J\u000f\u0010.\u001a\u00020\fH\u0002¢\u0006\u0004\b.\u0010\u001dJ\u000f\u0010/\u001a\u00020\fH\u0002¢\u0006\u0004\b/\u0010\u001dJ\u000f\u00100\u001a\u00020\fH\u0002¢\u0006\u0004\b0\u0010\u001dJ\u000f\u00101\u001a\u00020\fH\u0016¢\u0006\u0004\b1\u0010\u001dJ\u000f\u00102\u001a\u00020\fH\u0016¢\u0006\u0004\b2\u0010\u001dJ\u000f\u00104\u001a\u000203H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\fH\u0014¢\u0006\u0004\b6\u0010\u001dJ\u0017\u00108\u001a\u00020\f2\u0006\u00107\u001a\u00020\u0012H\u0016¢\u0006\u0004\b8\u00109J\u001f\u0010:\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b<\u0010\u0014J\u0017\u0010=\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b=\u0010\u0014J)\u0010@\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010?\u001a\u0004\u0018\u00010>H\u0016¢\u0006\u0004\b@\u0010AJ%\u0010H\u001a\u00020\f2\u0006\u0010C\u001a\u00020B2\u0006\u0010E\u001a\u00020D2\u0006\u0010G\u001a\u00020F¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\u0012H\u0007¢\u0006\u0004\bJ\u0010\"J\u0017\u0010M\u001a\u00020\f2\u0006\u0010L\u001a\u00020KH\u0016¢\u0006\u0004\bM\u0010NJ'\u0010S\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010P\u001a\u00020O2\u0006\u0010R\u001a\u00020QH\u0016¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bU\u0010\u001fJ\u000f\u0010V\u001a\u00020\fH\u0007¢\u0006\u0004\bV\u0010\u001dJ!\u0010Y\u001a\u0004\u0018\u00010\n2\u0006\u0010W\u001a\u00020\n2\u0006\u0010X\u001a\u00020\nH\u0007¢\u0006\u0004\bY\u0010ZJ\u0017\u0010\\\u001a\u00020\f2\u0006\u0010[\u001a\u00020\bH\u0017¢\u0006\u0004\b\\\u0010]J\u000f\u0010^\u001a\u00020\u0012H\u0016¢\u0006\u0004\b^\u0010\"J\r\u0010_\u001a\u00020\f¢\u0006\u0004\b_\u0010\u001dJ\u000f\u0010`\u001a\u00020\u0012H\u0007¢\u0006\u0004\b`\u0010\"J\u000f\u0010a\u001a\u00020\fH\u0007¢\u0006\u0004\ba\u0010\u001dJ\r\u0010b\u001a\u00020\f¢\u0006\u0004\bb\u0010\u001dR\u001b\u0010h\u001a\u00020c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR\u001b\u0010m\u001a\u00020i8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bj\u0010e\u001a\u0004\bk\u0010lR%\u0010p\u001a\u0010\u0012\f\u0012\n o*\u0004\u0018\u00010\u00120\u00120n8\u0006¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\br\u0010sR\"\u0010b\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010t\u001a\u0004\bu\u0010\"\"\u0004\bv\u00109R\"\u0010w\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bw\u0010t\u001a\u0004\bx\u0010\"\"\u0004\by\u00109R\"\u0010z\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bz\u0010t\u001a\u0004\b{\u0010\"\"\u0004\b|\u00109R\"\u0010}\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b}\u0010t\u001a\u0004\b~\u0010\"\"\u0004\b\u007f\u00109R*\u0010\u0080\u0001\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0005\b\u0084\u0001\u0010\u001fR&\u0010\u0085\u0001\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0085\u0001\u0010t\u001a\u0005\b\u0086\u0001\u0010\"\"\u0005\b\u0087\u0001\u00109R*\u0010\u0088\u0001\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0088\u0001\u0010\u0081\u0001\u001a\u0006\b\u0089\u0001\u0010\u0083\u0001\"\u0005\b\u008a\u0001\u0010\u001fR\u0018\u0010\u008c\u0001\u001a\u00030\u008b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R(\u0010\u0094\u0001\u001a\u00030\u008e\u00018FX\u0087\u0084\u0002¢\u0006\u0017\n\u0006\b\u008f\u0001\u0010\u0090\u0001\u0012\u0005\b\u0093\u0001\u0010\u001d\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001R5\u0010\u009d\u0001\u001a\u00030\u0095\u00012\b\u0010\u0096\u0001\u001a\u00030\u0095\u00018V@VX\u0096\u008e\u0002¢\u0006\u0018\n\u0006\b\u0097\u0001\u0010\u0098\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001\"\u0006\b\u009b\u0001\u0010\u009c\u0001¨\u0006 \u0001"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutView;", "Lcom/expedia/bookings/androidcommon/checkout/BaseWebViewWidget;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/webkit/WebView;", "view", "", "url", "", "handleTripsRedirect", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "handleInboxRedirect", "handleHotelsRedirect", "handleHotelsSearchDeeplinkRedirect", "", "isNaverPayCancelRedirect", "(Ljava/lang/String;)Z", "handleTDPRedirection", "(Ljava/lang/String;Landroid/webkit/WebView;)V", "getCheckoutSessionIdIfHybridCheckout", "(Ljava/lang/String;)Ljava/lang/String;", "isLoadedInNative", "logRedirectUrlLoadEvent", "(Ljava/lang/String;Z)V", "resetSecureFlagAndClearResources", "()V", "setupConfirmationPageBackNavigationButton", "(Ljava/lang/String;)V", FlightsConstants.SHOW_CLOSE_BUTTON, "isHcom", "()Z", "addBookButtonInterception", "addVrboConfiguration", "isNotVrboCheckoutFirstPage", "isClassicCheckoutPage", "isHCOMCheckoutUrl", "isVRBOCheckoutUrl", "isErrorPage", "isHybridOrClassicCheckoutUrl", "isHybridConfirmationUrl", "previousURLIsAboutBlank", "isOneKeyCreditCardModalOpened", "goToHomePageTripsAndClearWebView", "enableSecureFlag", "disableSecureFlag", "onAttachedToWindow", "onDetachedFromWindow", "Landroid/webkit/WebChromeClient;", "chromeClient", "()Landroid/webkit/WebChromeClient;", "onFinishInflate", IdentifiersLandingPage.TEST_TAG_LOADING, "toggleLoading", "(Z)V", "shouldOverrideUrlLoad", "(Ljava/lang/String;Landroid/webkit/WebView;)Z", "isWebHotelDetailsURL", "isConfirmationPageSearchAgainURL", "Landroid/graphics/Bitmap;", "favicon", "onWebPageStarted", "(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V", "Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerProvider;", "shareBannerProvider", "Lcom/expedia/bookings/androidcommon/screenshotdetector/ScreenshotSharingProviderConfirmation;", "screenshotSharingProviderConfirmation", "Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;", Navigation.CAR_SEARCH_PARAMS, "setVisibleShareBanner", "(Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerProvider;Lcom/expedia/bookings/androidcommon/screenshotdetector/ScreenshotSharingProviderConfirmation;Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;)V", "isVrbo", "Landroid/view/View$OnClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setExitButtonOnClickListener", "(Landroid/view/View$OnClickListener;)V", "Landroid/webkit/WebResourceResponse;", "errorResponse", "Landroid/webkit/WebResourceRequest;", ReqResponseLog.KEY_REQUEST, "onReceivedHttpError", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceResponse;Landroid/webkit/WebResourceRequest;)V", "onPageFinished", "setAnalyticsDataLayer", "allCookies", Element.JSON_PROPERTY_KEY, "getCookieValue", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", CarsTestingTags.WEB_VIEW, "enableWebViewSettings", "(Landroid/webkit/WebView;)V", PriceDropProtectionTermsFragment.KEY_EXIT_FULLY_ON_BACK, "onDestroy", "canGoBack", "goToSearchAndClearWebView", "clearHistory", "Lcom/expedia/bookings/androidcommon/loading/LoadingOverlayWidget;", "loadingOverlay$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getLoadingOverlay", "()Lcom/expedia/bookings/androidcommon/loading/LoadingOverlayWidget;", "loadingOverlay", "Landroid/widget/LinearLayout;", "progressIndicatorLayout$delegate", "getProgressIndicatorLayout", "()Landroid/widget/LinearLayout;", "progressIndicatorLayout", "Lvt3/b;", "kotlin.jvm.PlatformType", "showLoadingIndicator", "Lvt3/b;", "getShowLoadingIndicator", "()Lvt3/b;", "Z", "getClearHistory", "setClearHistory", "checkoutErrorState", "getCheckoutErrorState", "setCheckoutErrorState", "masterPassState", "getMasterPassState", "setMasterPassState", "finishActivityOnBackPress", "getFinishActivityOnBackPress", "setFinishActivityOnBackPress", "checkoutSessionId", "Ljava/lang/String;", "getCheckoutSessionId", "()Ljava/lang/String;", "setCheckoutSessionId", "webPageHasError", "getWebPageHasError", "setWebPageHasError", "tripId", "getTripId", "setTripId", "Lkotlin/text/Regex;", "naverPayCancelPattern", "Lkotlin/text/Regex;", "Landroid/webkit/CookieManager;", "cookieManager$delegate", "Lkotlin/Lazy;", "getCookieManager", "()Landroid/webkit/CookieManager;", "getCookieManager$annotations", "cookieManager", "Lcom/expedia/bookings/androidcommon/checkout/WebViewViewModel;", "<set-?>", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getViewModel", "()Lcom/expedia/bookings/androidcommon/checkout/WebViewViewModel;", "setViewModel", "(Lcom/expedia/bookings/androidcommon/checkout/WebViewViewModel;)V", "viewModel", "Companion", "WebViewJavaScriptInterface", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class WebCheckoutView extends BaseWebViewWidget {

    @NotNull
    private static final String VRBO_CHECKOUT_PATH = "td/tc/checkout";

    @NotNull
    private static final String VRBO_FIRST_PAGE = "contact-details";
    private boolean checkoutErrorState;
    private String checkoutSessionId;
    private boolean clearHistory;

    /* renamed from: cookieManager$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy cookieManager;
    private boolean finishActivityOnBackPress;

    /* renamed from: loadingOverlay$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty loadingOverlay;
    private boolean masterPassState;

    @NotNull
    private final Regex naverPayCancelPattern;

    /* renamed from: progressIndicatorLayout$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty progressIndicatorLayout;

    @NotNull
    private final C78332b<Boolean> showLoadingIndicator;
    private String tripId;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;
    private boolean webPageHasError;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(WebCheckoutView.class, "loadingOverlay", "getLoadingOverlay()Lcom/expedia/bookings/androidcommon/loading/LoadingOverlayWidget;", 0)), Reflection.m123848l(new PropertyReference1Impl(WebCheckoutView.class, "progressIndicatorLayout", "getProgressIndicatorLayout()Landroid/widget/LinearLayout;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(WebCheckoutView.class, "viewModel", "getViewModel()Lcom/expedia/bookings/androidcommon/checkout/WebViewViewModel;", 0))};
    public static final int $stable = 8;

    /* compiled from: WebCheckoutView.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\u0004H\u0007R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutView$WebViewJavaScriptInterface;", "", "onBookButtonClicked", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "logBookButtonClicked", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class WebViewJavaScriptInterface {
        public static final int $stable = 0;

        @NotNull
        private final Function0<Unit> onBookButtonClicked;

        public WebViewJavaScriptInterface(@NotNull Function0<Unit> onBookButtonClicked) {
            Intrinsics.checkNotNullParameter(onBookButtonClicked, "onBookButtonClicked");
            this.onBookButtonClicked = onBookButtonClicked;
        }

        @JavascriptInterface
        public final void logBookButtonClicked() {
            this.onBookButtonClicked.invoke();
        }
    }

    /* compiled from: WebCheckoutView.kt */
    @Metadata(m122959d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016J\u001a\u0010\n\u001a\u00020\u000b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\rH\u0016¨\u0006\u000e"}, m122960d2 = {"com/expedia/bookings/androidcommon/checkout/WebCheckoutView$chromeClient$1", "Landroid/webkit/WebChromeClient;", "onCreateWindow", "", "view", "Landroid/webkit/WebView;", "isDialog", "isUserGesture", "resultMsg", "Landroid/os/Message;", "onProgressChanged", "", "loadProgress", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.bookings.androidcommon.checkout.WebCheckoutView$chromeClient$1 */
    public static final class C100661 extends WebChromeClient {
        public C100661() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onCreateWindow$lambda$1$lambda$0(WebView webView, WebCheckoutView webCheckoutView, String str, String str2, String str3, String str4, long j14) {
            webView.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
            webCheckoutView.hideWebViewPopUp();
        }

        @Override // android.webkit.WebChromeClient
        public boolean onCreateWindow(WebView view, boolean isDialog, boolean isUserGesture, Message resultMsg) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(resultMsg, "resultMsg");
            WebCheckoutView.this.setWebViewPopUp(new WebView(WebCheckoutView.this.getContext()));
            final WebView webViewPopUp = WebCheckoutView.this.getWebViewPopUp();
            Intrinsics.m123812g(webViewPopUp);
            final WebCheckoutView webCheckoutView = WebCheckoutView.this;
            webViewPopUp.setVerticalScrollBarEnabled(false);
            webViewPopUp.setHorizontalScrollBarEnabled(false);
            webViewPopUp.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
            webViewPopUp.setWebViewClient(new BaseWebViewWidget.DefaultWebClient());
            webViewPopUp.getSettings().setJavaScriptEnabled(true);
            webViewPopUp.getSettings().setSavePassword(false);
            webViewPopUp.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            webViewPopUp.setVisibility(8);
            webViewPopUp.setDownloadListener(new DownloadListener() { // from class: com.expedia.bookings.androidcommon.checkout.p
                @Override // android.webkit.DownloadListener
                public final void onDownloadStart(String str, String str2, String str3, String str4, long j14) {
                    WebCheckoutView.C100661.onCreateWindow$lambda$1$lambda$0(webViewPopUp, webCheckoutView, str, str2, str3, str4, j14);
                }
            });
            WebCheckoutView.this.getContainer().addView(WebCheckoutView.this.getWebViewPopUp(), 0);
            Object obj = resultMsg.obj;
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type android.webkit.WebView.WebViewTransport");
            ((WebView.WebViewTransport) obj).setWebView(WebCheckoutView.this.getWebViewPopUp());
            resultMsg.sendToTarget();
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView view, int loadProgress) {
            super.onProgressChanged(view, loadProgress);
            if (loadProgress == 100) {
                WebCheckoutView.this.toggleLoading(false);
                WebCheckoutView.this.redirectSigninClick();
            }
        }
    }

    /* compiled from: WebCheckoutView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.androidcommon.checkout.WebCheckoutView$setVisibleShareBanner$1 */
    public static final class C100681 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ ShareParams $params;
        final /* synthetic */ ScreenshotSharingProviderConfirmation $screenshotSharingProviderConfirmation;
        final /* synthetic */ ShareBannerProvider $shareBannerProvider;
        final /* synthetic */ WebCheckoutView this$0;

        public C100681(ShareBannerProvider shareBannerProvider, ScreenshotSharingProviderConfirmation screenshotSharingProviderConfirmation, WebCheckoutView webCheckoutView, ShareParams shareParams) {
            this.$shareBannerProvider = shareBannerProvider;
            this.$screenshotSharingProviderConfirmation = screenshotSharingProviderConfirmation;
            this.this$0 = webCheckoutView;
            this.$params = shareParams;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(ScreenshotSharingProviderConfirmation screenshotSharingProviderConfirmation, WebCheckoutView webCheckoutView, ShareParams shareParams) {
            Context context = webCheckoutView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            screenshotSharingProviderConfirmation.showIntentWithText(context, shareParams, Constants.ITIN_CONFIRMATION_HOTEL_LOB);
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
                C3049b.m12472S(1311632939, i14, -1, "com.expedia.bookings.androidcommon.checkout.WebCheckoutView.setVisibleShareBanner.<anonymous> (WebCheckoutView.kt:553)");
            }
            ShareBannerData shareBannerData = this.$shareBannerProvider.getShareBannerData();
            ShareBannerViewModel shareBannerViewModel = this.$shareBannerProvider.getShareBannerViewModel();
            interfaceC3048a.mo12271u(-1528678750);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$screenshotSharingProviderConfirmation) | interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12203Q(this.$params);
            final ScreenshotSharingProviderConfirmation screenshotSharingProviderConfirmation = this.$screenshotSharingProviderConfirmation;
            final WebCheckoutView webCheckoutView = this.this$0;
            final ShareParams shareParams = this.$params;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.bookings.androidcommon.checkout.q
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WebCheckoutView.C100681.invoke$lambda$1$lambda$0(screenshotSharingProviderConfirmation, webCheckoutView, shareParams);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            ShareBannerComponentKt.ShareBannerComponent(shareBannerData, shareBannerViewModel, Constants.PAGE_NAME_ITIN_CONFIRMATION, null, null, null, Constants.ITIN_CONFIRMATION_HOTEL_LOB, null, (Function0) objMo12199O, interfaceC3048a, ShareBannerData.f231588e | 1573248, 184);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebCheckoutView(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.loadingOverlay = KotterKnifeKt.bindView(this, C10001R.id.web_details_loading_overlay);
        this.progressIndicatorLayout = KotterKnifeKt.bindView(this, C10001R.id.webview_loading_screen);
        C78332b<Boolean> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.showLoadingIndicator = c78332bM246056c;
        this.naverPayCancelPattern = new Regex("naverPay(Card|Point)Response.*?UserCancel", RegexOption.f164490f);
        this.cookieManager = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.androidcommon.checkout.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CookieManager.getInstance();
            }
        });
        this.viewModel = new NotNullObservableProperty<WebViewViewModel>() { // from class: com.expedia.bookings.androidcommon.checkout.WebCheckoutView$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(WebViewViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                final WebViewViewModel webViewViewModel = newValue;
                super/*com.expedia.bookings.androidcommon.checkout.BaseWebViewWidget*/.setViewModel(webViewViewModel);
                AbstractC80849q<String> webViewURLObservable = webViewViewModel.getWebViewURLObservable();
                final WebCheckoutView webCheckoutView = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe = webViewURLObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.checkout.WebCheckoutView$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String url) {
                        Intrinsics.checkNotNullParameter(url, "url");
                        WebCheckoutView webCheckoutView2 = webCheckoutView;
                        webCheckoutView2.setCheckoutSessionId(webCheckoutView2.getCheckoutSessionIdIfHybridCheckout(url));
                        WebCheckoutView webCheckoutView3 = webCheckoutView;
                        HttpUrl httpUrl = HttpUrl.INSTANCE.parse(url);
                        String strQueryParameter = httpUrl != null ? httpUrl.queryParameter("tripid") : null;
                        if (strQueryParameter == null) {
                            strQueryParameter = "";
                        }
                        webCheckoutView3.setTripId(strQueryParameter);
                        WebViewViewModel webViewViewModel2 = webViewViewModel;
                        Log.Level level = Log.Level.INFO;
                        String checkoutSessionId = webCheckoutView.getCheckoutSessionId();
                        webViewViewModel2.log(level, new CheckoutLoggingEvent.CheckoutUrlLoadEvent(!(checkoutSessionId == null || checkoutSessionId.length() == 0), true, String.valueOf(webCheckoutView.getCheckoutSessionId()), webViewViewModel.getLOBString(), webCheckoutView.getTripId(), url, false));
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.this$0.getCompositeDisposable());
                C78332b<Unit> showLoadingObservable = webViewViewModel.getShowLoadingObservable();
                final WebCheckoutView webCheckoutView2 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe2 = showLoadingObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.checkout.WebCheckoutView$viewModel$2$2
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        webCheckoutView2.toggleLoading(true);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, this.this$0.getCompositeDisposable());
                this.this$0.setExitButtonOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.androidcommon.checkout.WebCheckoutView$viewModel$2$3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                    }
                });
                C78332b<String> reloadUrlObservable = webViewViewModel.getReloadUrlObservable();
                final WebCheckoutView webCheckoutView3 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe3 = reloadUrlObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.checkout.WebCheckoutView$viewModel$2$4
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String str) {
                        WebViewViewModel webViewViewModel2 = webViewViewModel;
                        Log.Level level = Log.Level.INFO;
                        String checkoutSessionId = webCheckoutView3.getCheckoutSessionId();
                        boolean z14 = !(checkoutSessionId == null || checkoutSessionId.length() == 0);
                        String strValueOf = String.valueOf(webCheckoutView3.getCheckoutSessionId());
                        Intrinsics.m123812g(str);
                        webViewViewModel2.log(level, new CheckoutLoggingEvent.AuthenticationEvent(z14, true, strValueOf, webViewViewModel.getLOBString(), webCheckoutView3.getTripId(), str));
                        webCheckoutView3.getWebView().reload();
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe3, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe3, this.this$0.getCompositeDisposable());
            }
        };
    }

    private final void addBookButtonInterception() {
        getWebView().evaluateJavascript("\n            element = document.querySelector('#complete-booking')\n            var listener\n            if (!listener) {\n                listener = function(event) {\n                    Android.logBookButtonClicked()\n                }\n            }\n            element.removeEventListener(\"click\", listener)\n            element.addEventListener(\"click\", listener)\n            ", null);
    }

    private final void addVrboConfiguration() {
        if (isVrbo()) {
            setAnalyticsDataLayer();
        }
    }

    private final void disableSecureFlag() {
        Window window;
        Context context = getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        window.clearFlags(Segment.SIZE);
    }

    private final void enableSecureFlag() {
        Window window;
        Context context = getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        window.addFlags(Segment.SIZE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit enableWebViewSettings$lambda$8(WebCheckoutView webCheckoutView) {
        WebViewViewModel viewModel = webCheckoutView.getViewModel();
        Log.Level level = Log.Level.INFO;
        String str = webCheckoutView.checkoutSessionId;
        viewModel.log(level, new CheckoutLoggingEvent.BookButtonClicked(!(str == null || str.length() == 0), true, String.valueOf(webCheckoutView.checkoutSessionId), webCheckoutView.getViewModel().getLOBString(), webCheckoutView.tripId, null, 32, null));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getCheckoutSessionIdIfHybridCheckout(String url) {
        List<String> listM123527n = C41063f.m123527n();
        if (C41405k.m130413P(url, "http", false, 2, null) || C41405k.m130413P(url, CarSearchUrlQueryParams.SCHEME_HTTPS, false, 2, null)) {
            listM123527n = HttpUrl.INSTANCE.get(url).pathSegments();
        }
        if (listM123527n.size() <= 2 || !Intrinsics.m123810e(listM123527n.get(1), "session")) {
            return null;
        }
        return listM123527n.get(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void goToHomePageTripsAndClearWebView() {
        WebViewConfirmationUtilsSource webViewConfirmUtils = getViewModel().getWebViewConfirmUtils();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        webViewConfirmUtils.navigateToItin(context);
        resetSecureFlagAndClearResources();
        getViewModel().getFinishActivitySubject().onNext(Unit.f159932a);
    }

    private final void handleHotelsRedirect(WebView view, String url) {
        if (new Regex(".+/([Hh])otels$").m130253h(url)) {
            view.stopLoading();
            goToSearchAndClearWebView();
        }
    }

    private final void handleHotelsSearchDeeplinkRedirect(WebView view, String url) {
        if (new Regex(".+/([Hh])otels?\\b.*").m130253h(url)) {
            view.stopLoading();
            C80866a c80866a = C80866a.f334067a;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String string = Uri.parse(url).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C80866a.m255859d(c80866a, context, string, false, false, false, false, 32, null);
        }
    }

    private final void handleInboxRedirect(WebView view, String url) {
        view.stopLoading();
        C80866a c80866a = C80866a.f334067a;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C80866a.m255859d(c80866a, context, url, false, false, false, false, 32, null);
    }

    private final void handleTDPRedirection(String url, WebView view) {
        view.stopLoading();
        URL url2 = new URL(url);
        HashMap<String, String> tripViewIdItemId = new VrboTripsDeepLinkParserHelperImpl().getTripViewIdItemId(url2);
        C80866a c80866a = C80866a.f334067a;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String string = Uri.parse(Constants.HTTPS_PREFIX + url2.getHost() + WebViewConstants.ITIN_URL + ((Object) tripViewIdItemId.get("tripViewId")) + "/details/" + ((Object) tripViewIdItemId.get("tripItemId"))).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C80866a.m255859d(c80866a, context, string, false, false, false, false, 32, null);
    }

    private final void handleTripsRedirect(WebView view, String url) {
        List<String> listPathSegments = HttpUrl.INSTANCE.get(url).pathSegments();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listPathSegments) {
            if (!StringsKt.m130339n0((String) obj)) {
                arrayList.add(obj);
            }
        }
        if (new Regex(".+/trips($|/\\d+)").m130253h(url)) {
            String string = getContext().getString(C10001R.string.deeplink_all_brand_trips_TEMPLATE);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            stopPageLoadClearWebHistoryAndGoToNativeURI(view, string, false);
        } else if (arrayList.size() >= 2) {
            C80866a c80866a = C80866a.f334067a;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String string2 = Uri.parse(url).toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            C80866a.m255859d(c80866a, context, string2, false, false, false, false, 32, null);
            closeConfirmationPage(view);
        }
    }

    private final boolean isClassicCheckoutPage(String url) {
        return StringsKt.m130301U(url, "Checkout?tripid=", false, 2, null);
    }

    private final boolean isErrorPage(String url) {
        return StringsKt.m130301U(url, "CheckoutError", false, 2, null) || StringsKt.m130301U(url, "/Checkout/error", false, 2, null);
    }

    private final boolean isHCOMCheckoutUrl(String url) {
        return StringsKt.m130301U(url, "booking/details.html", false, 2, null);
    }

    private final boolean isHcom() {
        Object applicationContext = getContext().getApplicationContext();
        Intrinsics.m123813h(applicationContext, "null cannot be cast to non-null type com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider");
        return Intrinsics.m123810e(((BuildConfigProvider) applicationContext).getFlavor(), "hcom");
    }

    private final boolean isHybridConfirmationUrl(String url) {
        return StringsKt.m130301U(url, "/confirmation", false, 2, null);
    }

    private final boolean isHybridOrClassicCheckoutUrl(String url) {
        return StringsKt.m130301U(url, "/checkout/session", false, 2, null) || isClassicCheckoutPage(url) || isHCOMCheckoutUrl(url) || isVRBOCheckoutUrl(url);
    }

    private final boolean isNaverPayCancelRedirect(String url) {
        return this.naverPayCancelPattern.m130249b(url);
    }

    private final boolean isNotVrboCheckoutFirstPage(String url) {
        return (StringsKt.m130301U(url, VRBO_CHECKOUT_PATH, false, 2, null) && StringsKt.m130301U(url, VRBO_FIRST_PAGE, false, 2, null)) ? false : true;
    }

    private final boolean isOneKeyCreditCardModalOpened() {
        String url;
        WebHistoryItem currentItem = getWebView().copyBackForwardList().getCurrentItem();
        if (currentItem == null || (url = currentItem.getUrl()) == null) {
            return false;
        }
        return StringsKt.m130301U(url, "oneKeyCreditCardModalOpen", false, 2, null);
    }

    private final boolean isVRBOCheckoutUrl(String url) {
        return StringsKt.m130301U(url, VRBO_CHECKOUT_PATH, false, 2, null);
    }

    private final void logRedirectUrlLoadEvent(String url, boolean isLoadedInNative) {
        String strQueryParameter;
        HttpUrl.Companion companion = HttpUrl.INSTANCE;
        HttpUrl httpUrl = companion.parse(url);
        if (httpUrl == null || (strQueryParameter = httpUrl.queryParameter("tripid")) == null) {
            HttpUrl httpUrl2 = companion.parse(url);
            strQueryParameter = httpUrl2 != null ? httpUrl2.queryParameter("tripId") : null;
            if (strQueryParameter == null) {
                strQueryParameter = "";
            }
        }
        String str = strQueryParameter;
        WebViewViewModel viewModel = getViewModel();
        Log.Level level = Log.Level.INFO;
        String str2 = this.checkoutSessionId;
        viewModel.log(level, new CheckoutLoggingEvent.RedirectUrlLoadEvent(true ^ (str2 == null || str2.length() == 0), true, String.valueOf(this.checkoutSessionId), getViewModel().getLOBString(), str, url, isLoadedInNative));
    }

    private final boolean previousURLIsAboutBlank() {
        WebHistoryItem itemAtIndex;
        String url;
        WebBackForwardList webBackForwardListCopyBackForwardList = getWebView().copyBackForwardList();
        int currentIndex = webBackForwardListCopyBackForwardList.getCurrentIndex();
        if (currentIndex <= 0 || (itemAtIndex = webBackForwardListCopyBackForwardList.getItemAtIndex(currentIndex - 1)) == null || (url = itemAtIndex.getUrl()) == null) {
            return false;
        }
        return StringsKt.m130301U(url, "about:blank", false, 2, null);
    }

    private final void resetSecureFlagAndClearResources() {
        getViewModel().clearResources();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setExitButtonOnClickListener$lambda$6(WebCheckoutView webCheckoutView, View view) {
        webCheckoutView.getViewModel().getBackObservable().onNext(Unit.f159932a);
    }

    private final void setupConfirmationPageBackNavigationButton(String url) {
        if (showCloseButton(url)) {
            getToolbar().setNavigationOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.androidcommon.checkout.n
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f47445d.goToHomePageTripsAndClearWebView();
                }
            });
            getToolbar().setNavIcon(ArrowXDrawableUtil.getNavigationIconDrawable(getContext(), ArrowXDrawableUtil.ArrowDrawableType.CLOSE));
            this.finishActivityOnBackPress = true;
        }
    }

    private final boolean showCloseButton(String url) {
        if (StringsKt.m130301U(url, "confirmation.html", false, 2, null) && isHcom()) {
            return true;
        }
        if (StringsKt.m130301U(url, "traveler/th/confirmation", false, 2, null) && isVrbo()) {
            return true;
        }
        return (!isHybridConfirmationUrl(url) || isHcom() || isVrbo()) ? false : true;
    }

    @Override // com.expedia.bookings.androidcommon.presenter.Presenter
    public boolean back() {
        if (this.finishActivityOnBackPress) {
            goToHomePageTripsAndClearWebView();
            return false;
        }
        if (getWebViewPopUp() != null) {
            hideWebViewPopUp();
            return true;
        }
        if (this.checkoutErrorState) {
            goToSearchAndClearWebView();
            return true;
        }
        if (getViewModel().getWebViewConfirmUtils().getWebConfirmationShown()) {
            goToHomePageTripsAndClearWebView();
            return false;
        }
        if (!previousURLIsAboutBlank() && canGoBack()) {
            getWebView().goBack();
            return true;
        }
        if (isOneKeyCreditCardModalOpened() && getWebView().canGoBack()) {
            getWebView().goBack();
            return true;
        }
        if (getViewModel().getIsWebViewToNativeCookieSyncEnabled()) {
            WebViewViewModel.DefaultImpls.syncWebCookiesWithNative$default(getViewModel(), null, 1, null);
        }
        getViewModel().getCloseView().onNext(Unit.f159932a);
        return false;
    }

    public final boolean canGoBack() {
        Boolean boolValueOf;
        String url;
        if (getWebView().canGoBack()) {
            WebHistoryItem currentItem = getWebView().copyBackForwardList().getCurrentItem();
            if (currentItem == null || (url = currentItem.getUrl()) == null) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(isNotVrboCheckoutFirstPage(url) && !isClassicCheckoutPage(url));
            }
            if (boolValueOf != null ? boolValueOf.booleanValue() : true) {
                return true;
            }
        }
        return false;
    }

    @Override // com.expedia.bookings.androidcommon.checkout.BaseWebViewWidget
    @NotNull
    public WebChromeClient chromeClient() {
        return new C100661();
    }

    public final void clearHistory() {
        this.clearHistory = true;
    }

    @Override // com.expedia.bookings.androidcommon.checkout.BaseWebViewWidget
    @SuppressLint({"SetJavaScriptEnabled"})
    public void enableWebViewSettings(@NotNull WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.getSettings().setSupportMultipleWindows(true);
        WebSettings settings = webView.getSettings();
        WebViewUtils.Companion companion = WebViewUtils.INSTANCE;
        String userAgentString = webView.getSettings().getUserAgentString();
        Intrinsics.checkNotNullExpressionValue(userAgentString, "getUserAgentString(...)");
        settings.setUserAgentString(companion.generateUserAgentStringWithDeviceType(userAgentString, DeviceUtils.isTablet(getContext())));
        webView.addJavascriptInterface(new WebViewJavaScriptInterface(new Function0() { // from class: com.expedia.bookings.androidcommon.checkout.o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WebCheckoutView.enableWebViewSettings$lambda$8(this.f47446d);
            }
        }), "Android");
    }

    public final boolean getCheckoutErrorState() {
        return this.checkoutErrorState;
    }

    public final String getCheckoutSessionId() {
        return this.checkoutSessionId;
    }

    public final boolean getClearHistory() {
        return this.clearHistory;
    }

    @NotNull
    public final CookieManager getCookieManager() {
        Object value = this.cookieManager.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (CookieManager) value;
    }

    public final String getCookieValue(@NotNull String allCookies, @NotNull String key) {
        MatchGroupCollection matchGroupCollectionMo130232b;
        MatchGroup matchGroup;
        Intrinsics.checkNotNullParameter(allCookies, "allCookies");
        Intrinsics.checkNotNullParameter(key, "key");
        MatchResult matchResultM130247d = Regex.m130247d(new Regex(key + "=(.*?)(;|$)"), allCookies, 0, 2, null);
        if (matchResultM130247d == null || (matchGroupCollectionMo130232b = matchResultM130247d.getGroups()) == null || (matchGroup = matchGroupCollectionMo130232b.get(1)) == null) {
            return null;
        }
        return matchGroup.getValue();
    }

    public final boolean getFinishActivityOnBackPress() {
        return this.finishActivityOnBackPress;
    }

    @NotNull
    public final LoadingOverlayWidget getLoadingOverlay() {
        return (LoadingOverlayWidget) this.loadingOverlay.getValue(this, $$delegatedProperties[0]);
    }

    public final boolean getMasterPassState() {
        return this.masterPassState;
    }

    @NotNull
    public final LinearLayout getProgressIndicatorLayout() {
        return (LinearLayout) this.progressIndicatorLayout.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final C78332b<Boolean> getShowLoadingIndicator() {
        return this.showLoadingIndicator;
    }

    public final String getTripId() {
        return this.tripId;
    }

    @Override // com.expedia.bookings.androidcommon.checkout.BaseWebViewWidget
    @NotNull
    public WebViewViewModel getViewModel() {
        return (WebViewViewModel) this.viewModel.getValue(this, $$delegatedProperties[2]);
    }

    public final boolean getWebPageHasError() {
        return this.webPageHasError;
    }

    public final void goToSearchAndClearWebView() {
        this.checkoutErrorState = false;
        getViewModel().getShowNativeSearchObservable().onNext(Unit.f159932a);
        getViewModel().postUrl("about:blank");
        getWebView().clearHistory();
    }

    public final boolean isConfirmationPageSearchAgainURL(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return StringsKt.m130301U(url, "/?intlid=ConfPageSearchAgain", false, 2, null);
    }

    public final boolean isVrbo() {
        Object applicationContext = getContext().getApplicationContext();
        Intrinsics.m123813h(applicationContext, "null cannot be cast to non-null type com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider");
        BuildConfigProvider buildConfigProvider = (BuildConfigProvider) applicationContext;
        return Intrinsics.m123810e(buildConfigProvider.getFlavor(), "vrbo") || Intrinsics.m123810e(buildConfigProvider.getFlavor(), Constants.HOMEAWAY_FLAVOR);
    }

    public final boolean isWebHotelDetailsURL(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return new Regex(".*\\/ho(\\d+)\\/.*").m130253h(url);
    }

    @Override // com.expedia.bookings.androidcommon.presenter.Presenter, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws IllegalAccessException, IllegalArgumentException {
        super.onAttachedToWindow();
        enableSecureFlag();
    }

    public final void onDestroy() {
        getCompositeDisposable().dispose();
    }

    @Override // com.expedia.bookings.androidcommon.presenter.Presenter, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        disableSecureFlag();
    }

    @Override // com.expedia.bookings.androidcommon.checkout.BaseWebViewWidget, android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        getToolbar().setVisibility(8);
        getToolbar().setToolbarTitle(getContext().getString(C10001R.string.secure_booking));
        getToolbar().setNavIcon(getContext().getDrawable(C18515R.drawable.icon__arrow_back));
        InterfaceC83962c interfaceC83962cSubscribe = this.showLoadingIndicator.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.checkout.WebCheckoutView.onFinishInflate.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean bool) {
                ViewExtensionsKt.setVisibility(WebCheckoutView.this.getToolbar(), !bool.booleanValue() && WebCheckoutView.this.getViewModel().showToolbar());
                LinearLayout progressIndicatorLayout = WebCheckoutView.this.getProgressIndicatorLayout();
                Intrinsics.m123812g(bool);
                ViewExtensionsKt.setVisibility(progressIndicatorLayout, bool.booleanValue());
                ViewExtensionsKt.setVisibility(WebCheckoutView.this.getLoadingOverlay(), bool.booleanValue());
                if (bool.booleanValue() || !WebCheckoutView.this.getViewModel().showToolbar()) {
                    return;
                }
                AccessibilityUtil.setFocusToToolbarNavigationIcon(WebCheckoutView.this.getToolbar());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getCompositeDisposable());
    }

    @Override // com.expedia.bookings.androidcommon.checkout.BaseWebViewWidget
    public void onPageFinished(@NotNull String url) {
        boolean z14;
        Intrinsics.checkNotNullParameter(url, "url");
        this.showLoadingIndicator.onNext(Boolean.FALSE);
        if (this.webPageHasError || !((getViewModel().getWebViewConfirmUtils().isUrlForConfirmation(url) || isHybridConfirmationUrl(url)) && getWebView().getProgress() == 100)) {
            if (!this.webPageHasError && isHybridOrClassicCheckoutUrl(url) && getWebView().getProgress() == 100) {
                WebViewViewModel viewModel = getViewModel();
                Log.Level level = Log.Level.INFO;
                String str = this.checkoutSessionId;
                boolean z15 = true ^ (str == null || str.length() == 0);
                String strValueOf = String.valueOf(this.checkoutSessionId);
                String lOBString = getViewModel().getLOBString();
                HttpUrl httpUrl = HttpUrl.INSTANCE.parse(url);
                String strQueryParameter = httpUrl != null ? httpUrl.queryParameter("tripid") : null;
                viewModel.log(level, new CheckoutLoggingEvent.CheckoutPresented(z15, true, strValueOf, lOBString, strQueryParameter != null ? strQueryParameter : "", url, 0L, false, false, 448, null));
            } else if (isErrorPage(url) && getWebView().getProgress() == 100) {
                WebViewViewModel viewModel2 = getViewModel();
                Log.Level level2 = Log.Level.INFO;
                String str2 = this.checkoutSessionId;
                boolean z16 = !(str2 == null || str2.length() == 0);
                String strValueOf2 = String.valueOf(this.checkoutSessionId);
                String lOBString2 = getViewModel().getLOBString();
                HttpUrl httpUrl2 = HttpUrl.INSTANCE.parse(url);
                String strQueryParameter2 = httpUrl2 != null ? httpUrl2.queryParameter("tripid") : null;
                viewModel2.log(level2, new CheckoutLoggingEvent.ErrorPresented(z16, true, strValueOf2, lOBString2, strQueryParameter2 == null ? "" : strQueryParameter2, url));
            }
        } else {
            WebViewViewModel viewModel3 = getViewModel();
            Log.Level level3 = Log.Level.INFO;
            String str3 = this.checkoutSessionId;
            viewModel3.log(level3, new CheckoutLoggingEvent.BookingPresented(!(str3 == null || str3.length() == 0), true, String.valueOf(this.checkoutSessionId), getViewModel().getLOBString(), getViewModel().getWebViewConfirmUtils().getConfirmationTripId(), url));
        }
        getViewModel().getWebViewPageLoaded().onNext(url);
        super.onPageFinished(url);
        if (this.clearHistory) {
            getWebView().clearHistory();
            z14 = false;
            this.clearHistory = false;
        } else {
            z14 = false;
        }
        if (StringsKt.m130301U(url, "about:blank", z14, 2, null) && !this.masterPassState) {
            getViewModel().getBlankViewObservable().onNext(Unit.f159932a);
        }
        addVrboConfiguration();
        if (isHybridOrClassicCheckoutUrl(url)) {
            addBookButtonInterception();
        }
    }

    @Override // com.expedia.bookings.androidcommon.checkout.BaseWebViewWidget
    public void onReceivedHttpError(@NotNull WebView view, @NotNull WebResourceResponse errorResponse, @NotNull WebResourceRequest request) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(errorResponse, "errorResponse");
        Intrinsics.checkNotNullParameter(request, "request");
        super.onReceivedHttpError(view, errorResponse, request);
        String url = view.getUrl();
        if (url != null && url.equals(request.getUrl())) {
            this.webPageHasError = true;
        }
        WebViewViewModel viewModel = getViewModel();
        Log.Level level = Log.Level.ERROR;
        String str = this.checkoutSessionId;
        boolean z14 = str == null || str.length() == 0;
        String strValueOf = String.valueOf(this.checkoutSessionId);
        String string = request.getUrl().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        boolean zIsForMainFrame = request.isForMainFrame();
        boolean zIsRedirect = request.isRedirect();
        int statusCode = errorResponse.getStatusCode();
        String reasonPhrase = errorResponse.getReasonPhrase();
        Intrinsics.checkNotNullExpressionValue(reasonPhrase, "getReasonPhrase(...)");
        viewModel.log(level, new CheckoutLoggingEvent.HttpErrorEvent(!z14, true, strValueOf, getViewModel().getLOBString(), string, zIsForMainFrame, zIsRedirect, statusCode, reasonPhrase, this.tripId));
        toggleLoading(false);
    }

    @Override // com.expedia.bookings.androidcommon.checkout.BaseWebViewWidget
    public void onWebPageStarted(@NotNull WebView view, @NotNull String url, Bitmap favicon) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        this.webPageHasError = false;
        this.showLoadingIndicator.onNext(Boolean.TRUE);
        if (this.checkoutErrorState && getVisibility() == 0) {
            view.stopLoading();
            goToSearchAndClearWebView();
        }
        if (isErrorPage(url)) {
            WebViewViewModel viewModel = getViewModel();
            Log.Level level = Log.Level.INFO;
            String str = this.checkoutSessionId;
            boolean z14 = !(str == null || str.length() == 0);
            String strValueOf = String.valueOf(this.checkoutSessionId);
            String lOBString = getViewModel().getLOBString();
            HttpUrl httpUrl = HttpUrl.INSTANCE.parse(url);
            String strQueryParameter = httpUrl != null ? httpUrl.queryParameter("tripid") : null;
            if (strQueryParameter == null) {
                strQueryParameter = "";
            }
            viewModel.log(level, new CheckoutLoggingEvent.ErrorInitiated(z14, true, strValueOf, lOBString, strQueryParameter, CheckoutFlow.PAGE_LOAD, url, null, false, 384, null));
            this.checkoutErrorState = true;
        }
        setupConfirmationPageBackNavigationButton(url);
        getViewModel().isItinConfirmationUrl(url);
        if (getWebViewPopUp() == null) {
            getWebView().setVisibility(0);
            return;
        }
        getWebView().setVisibility(8);
        WebView webViewPopUp = getWebViewPopUp();
        Intrinsics.m123812g(webViewPopUp);
        webViewPopUp.setVisibility(0);
    }

    public final void setAnalyticsDataLayer() {
        String cookie = getCookieManager().getCookie(getWebView().getUrl());
        if (cookie != null) {
            String cookieValue = getCookieValue(cookie, Constants.APP_ADVERTISER_ID_COOKIE);
            String cookieValue2 = getCookieValue(cookie, Constants.FIREBASE_APPINSTANCE_COOKIE);
            String cookieValue3 = getCookieValue(cookie, Constants.APP_VERSION_COOKIE);
            String cookieValue4 = getCookieValue(cookie, Constants.APP_VENDOR_ID_COOKIE);
            if (cookieValue == null) {
                cookieValue = "";
            }
            if (cookieValue4 == null) {
                cookieValue4 = "";
            }
            if (cookieValue2 == null) {
                cookieValue2 = "";
            }
            if (cookieValue3 == null) {
                cookieValue3 = "";
            }
            getWebView().loadUrl("\n                javascript:(\n                    function() {\n                        window.analyticsdatalayer = window.analyticsdatalayer || {};\n                        window.analyticsdatalayer.advertising_id = " + cookieValue + ";\n                        window.analyticsdatalayer.advertising_id_vendor = " + cookieValue4 + ";\n                        window.analyticsdatalayer.app_instance_id = " + cookieValue2 + ";\n                        window.analyticsdatalayer.appversion = " + cookieValue3 + ";\n                        window.analyticsdatalayer.vrbex = 'true';\n                    }\n                )();\n            ");
        }
    }

    public final void setCheckoutErrorState(boolean z14) {
        this.checkoutErrorState = z14;
    }

    public final void setCheckoutSessionId(String str) {
        this.checkoutSessionId = str;
    }

    public final void setClearHistory(boolean z14) {
        this.clearHistory = z14;
    }

    @Override // com.expedia.bookings.androidcommon.checkout.BaseWebViewWidget
    public void setExitButtonOnClickListener(@NotNull View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getToolbar().setNavigationOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.androidcommon.checkout.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WebCheckoutView.setExitButtonOnClickListener$lambda$6(this.f47444d, view);
            }
        });
    }

    public final void setFinishActivityOnBackPress(boolean z14) {
        this.finishActivityOnBackPress = z14;
    }

    public final void setMasterPassState(boolean z14) {
        this.masterPassState = z14;
    }

    public final void setTripId(String str) {
        this.tripId = str;
    }

    @Override // com.expedia.bookings.androidcommon.checkout.BaseWebViewWidget
    public void setViewModel(@NotNull WebViewViewModel webViewViewModel) {
        Intrinsics.checkNotNullParameter(webViewViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[2], webViewViewModel);
    }

    public final void setVisibleShareBanner(@NotNull ShareBannerProvider shareBannerProvider, @NotNull ScreenshotSharingProviderConfirmation screenshotSharingProviderConfirmation, @NotNull ShareParams params) {
        Intrinsics.checkNotNullParameter(shareBannerProvider, "shareBannerProvider");
        Intrinsics.checkNotNullParameter(screenshotSharingProviderConfirmation, "screenshotSharingProviderConfirmation");
        Intrinsics.checkNotNullParameter(params, "params");
        getShareBanner().setVisibility(0);
        shareBannerProvider.getShareBannerViewModel().setShowValue(true);
        ShareBannerViewModel.DefaultImpls.trackImpressionEvent$default(shareBannerProvider.getShareBannerViewModel(), Constants.PAGE_NAME_ITIN_CONFIRMATION, Constants.ITIN_CONFIRMATION_HOTEL_LOB, null, 4, null);
        getShareBanner().setContent(C76975c.m241306c(1311632939, true, new C100681(shareBannerProvider, screenshotSharingProviderConfirmation, this, params)));
    }

    public final void setWebPageHasError(boolean z14) {
        this.webPageHasError = z14;
    }

    @Override // com.expedia.bookings.androidcommon.checkout.BaseWebViewWidget
    public boolean shouldOverrideUrlLoad(@NotNull String url, @NotNull WebView view) {
        boolean z14;
        HttpUrl.Companion companion;
        HttpUrl httpUrl;
        String strQuery;
        HttpUrl httpUrl2;
        String strQuery2;
        List listSplit$default;
        String str;
        List listSplit$default2;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(view, "view");
        if (getViewModel().getWebViewConfirmUtils().shouldShowNativeConfirmation(url)) {
            String queryParameter = Uri.parse(url).getQueryParameter("eid");
            String queryParameter2 = Uri.parse(url).getQueryParameter("tripid");
            String str2 = (queryParameter2 == null && (queryParameter2 = Uri.parse(url).getQueryParameter("tripId")) == null) ? "" : queryParameter2;
            logRedirectUrlLoadEvent(url, true);
            getViewModel().setTripErrorId(queryParameter);
            getViewModel().getBookedTripIDObservable().onNext(str2);
            resetSecureFlagAndClearResources();
            this.masterPassState = false;
            WebViewViewModel viewModel = getViewModel();
            Log.Level level = Log.Level.INFO;
            String str3 = this.checkoutSessionId;
            viewModel.log(level, new CheckoutLoggingEvent.BookingSuccess(!(str3 == null || str3.length() == 0), true, String.valueOf(this.checkoutSessionId), getViewModel().getLOBString(), str2, url, "WEB_BOOKING", null, null, null, 896, null));
            return true;
        }
        if (isNaverPayCancelRedirect(url)) {
            while (!previousURLIsAboutBlank() && canGoBack()) {
                getWebView().goBack();
            }
            return true;
        }
        if (getViewModel().getWebViewConfirmUtils().isUrlForConfirmation(url)) {
            getViewModel().getWebViewConfirmUtils().parseConfirmation(HttpUrl.INSTANCE.get(url));
            String confirmationErrorId = getViewModel().getWebViewConfirmUtils().getConfirmationErrorId();
            String confirmationTripId = getViewModel().getWebViewConfirmUtils().getConfirmationTripId();
            String str4 = confirmationTripId == null ? "" : confirmationTripId;
            logRedirectUrlLoadEvent(url, false);
            getViewModel().setTripErrorId(confirmationErrorId);
            getViewModel().getBookedTripIDObservable().onNext(str4);
            this.masterPassState = false;
            WebViewViewModel viewModel2 = getViewModel();
            Log.Level level2 = Log.Level.INFO;
            String str5 = this.checkoutSessionId;
            viewModel2.log(level2, new CheckoutLoggingEvent.BookingSuccess(!(str5 == null || str5.length() == 0), true, String.valueOf(this.checkoutSessionId), getViewModel().getLOBString(), str4, url, "WEB_BOOKING", null, null, null, 896, null));
            return false;
        }
        if (isHcom() && isWebHotelDetailsURL(url)) {
            logRedirectUrlLoadEvent(url, true);
            goBackToPDP(view);
            this.masterPassState = false;
            return true;
        }
        if (isHcom() && isConfirmationPageSearchAgainURL(url)) {
            logRedirectUrlLoadEvent(url, true);
            closeConfirmationPage(view);
            this.masterPassState = false;
            return true;
        }
        if (!StringsKt.m130301U(url, "naver", false, 2, null) && (StringsKt.m130301U(url, "/signin", false, 2, null) || StringsKt.m130301U(url, "/login", false, 2, null))) {
            logRedirectUrlLoadEvent(url, true);
            String string = getContext().getString(C10001R.string.deeplink_all_brand_sign_in_TEMPLATE);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            BaseWebViewWidget.stopPageLoadClearWebHistoryAndGoToNativeURI$default(this, view, string, false, 4, null);
            this.masterPassState = false;
            return false;
        }
        if (StringsKt.m130301U(url, "/signup", false, 2, null) && (httpUrl = (companion = HttpUrl.INSTANCE).parse(url)) != null && (strQuery = httpUrl.query()) != null && StringsKt.m130297S(strQuery, "service", false) && (httpUrl2 = companion.parse(url)) != null && (strQuery2 = httpUrl2.query()) != null && (listSplit$default = StringsKt.split$default(strQuery2, new String[]{"service="}, false, 0, 6, null)) != null && (str = (String) listSplit$default.get(1)) != null && StringsKt.m130301U(str, "traveler/th/inbox", false, 2, null) && StringsKt.m130301U(url, "conversation", false, 2, null)) {
            logRedirectUrlLoadEvent(url, true);
            String strQuery3 = companion.get(url).query();
            if (strQuery3 != null && (listSplit$default2 = StringsKt.split$default(strQuery3, new String[]{"service="}, false, 0, 6, null)) != null) {
                strQueryParameter = (String) listSplit$default2.get(1);
            }
            handleTDPRedirection(String.valueOf(strQueryParameter), view);
            this.masterPassState = false;
            return false;
        }
        if (StringsKt.m130297S(url, "/hotels", true)) {
            logRedirectUrlLoadEvent(url, true);
            handleHotelsRedirect(view, url);
            this.masterPassState = false;
            return false;
        }
        if (StringsKt.m130297S(url, WebViewConstants.PHS_URL, true)) {
            logRedirectUrlLoadEvent(url, true);
            handleHotelsSearchDeeplinkRedirect(view, url);
            this.masterPassState = false;
            return false;
        }
        if (StringsKt.m130301U(url, "/trips", false, 2, null)) {
            logRedirectUrlLoadEvent(url, true);
            handleTripsRedirect(view, url);
            this.masterPassState = false;
            return false;
        }
        if (StringsKt.m130301U(url, "/signup", false, 2, null)) {
            logRedirectUrlLoadEvent(url, true);
            String string2 = getContext().getString(C10001R.string.deeplink_all_brand_sign_up_TEMPLATE);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            BaseWebViewWidget.stopPageLoadClearWebHistoryAndGoToNativeURI$default(this, view, string2, false, 4, null);
            this.masterPassState = false;
            return false;
        }
        if (StringsKt.m130301U(url, "src.mastercard.com", false, 2, null) || (StringsKt.m130301U(url, "checkout.visa.com", false, 2, null) && this.masterPassState)) {
            logRedirectUrlLoadEvent(url, false);
            this.masterPassState = true;
            return false;
        }
        if (StringsKt.m130301U(url, "traveler/th/inbox", false, 2, null) && StringsKt.m130301U(url, "conversation", false, 2, null)) {
            logRedirectUrlLoadEvent(url, true);
            handleTDPRedirection(url, view);
            this.masterPassState = false;
            return false;
        }
        if (StringsKt.m130301U(url, "traveler/th/inbox", false, 2, null)) {
            logRedirectUrlLoadEvent(url, true);
            handleInboxRedirect(view, url);
            this.masterPassState = false;
            return false;
        }
        if (!C41405k.m130413P(url, Constants.HTTPS_PREFIX, false, 2, null) && !C41405k.m130413P(url, "http://", false, 2, null)) {
            logRedirectUrlLoadEvent(url, true);
            BaseWebViewWidget.stopPageLoadClearWebHistoryAndGoToNativeURI$default(this, view, url, false, 4, null);
            return true;
        }
        if (isClassicCheckoutPage(url)) {
            HttpUrl httpUrl3 = HttpUrl.INSTANCE.parse(url);
            String strQueryParameter = httpUrl3 != null ? httpUrl3.queryParameter("tripid") : null;
            if (strQueryParameter == null) {
                strQueryParameter = "";
            }
            this.tripId = strQueryParameter;
            WebViewViewModel viewModel3 = getViewModel();
            Log.Level level3 = Log.Level.INFO;
            String str6 = this.checkoutSessionId;
            viewModel3.log(level3, new CheckoutLoggingEvent.RedirectToClassicCheckoutEvent(false, true, str6 == null ? "" : str6, getViewModel().getLOBString(), this.tripId, url, 1, null));
            this.checkoutSessionId = null;
            return false;
        }
        logRedirectUrlLoadEvent(url, false);
        if (isHybridConfirmationUrl(url)) {
            HttpUrl httpUrl4 = HttpUrl.INSTANCE.parse(url);
            strQueryParameter = httpUrl4 != null ? httpUrl4.queryParameter("tripid") : null;
            String str7 = strQueryParameter == null ? "" : strQueryParameter;
            WebViewViewModel viewModel4 = getViewModel();
            Log.Level level4 = Log.Level.INFO;
            String str8 = this.checkoutSessionId;
            viewModel4.log(level4, new CheckoutLoggingEvent.BookingSuccess(!(str8 == null || str8.length() == 0), true, String.valueOf(this.checkoutSessionId), getViewModel().getLOBString(), str7, url, "WEB_BOOKING", null, null, null, 896, null));
            z14 = false;
        } else {
            z14 = false;
        }
        this.masterPassState = z14;
        return z14;
    }

    @Override // com.expedia.bookings.androidcommon.checkout.BaseWebViewWidget
    public void toggleLoading(boolean loading) {
        if (getViewModel().getAppTestingStateSource().isInstrumentation()) {
            return;
        }
        this.showLoadingIndicator.onNext(Boolean.valueOf(loading));
    }

    public static /* synthetic */ void getCookieManager$annotations() {
    }
}
