package com.expedia.bookings.androidcommon.checkout;

import aw3.InterfaceC5625s0;
import com.expedia.android.foundation.remotelogger.model.Log;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.utils.BranchConstants;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import vt3.C78332b;
import ws3.AbstractC80849q;
import xs3.C83961b;

/* compiled from: WebViewViewModel.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0002H&¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001a\u001a\u00020\u00042\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u001a\u0010\u0006J\u000f\u0010\u001b\u001a\u00020\u0017H&¢\u0006\u0004\b\u001b\u0010\u0019R\u0014\u0010\u001f\u001a\u00020\u001c8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8&X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8&X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020(8&X¦\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00020,8&X¦\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u0004008&X¦\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020\u0004008&X¦\u0004¢\u0006\u0006\u001a\u0004\b4\u00102R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020\u0004008&X¦\u0004¢\u0006\u0006\u001a\u0004\b6\u00102R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020\u0002008&X¦\u0004¢\u0006\u0006\u001a\u0004\b8\u00102R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00020:8&X¦\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020\u0002008&X¦\u0004¢\u0006\u0006\u001a\u0004\b>\u00102R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u0002008&X¦\u0004¢\u0006\u0006\u001a\u0004\b@\u00102R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020\u0004008&X¦\u0004¢\u0006\u0006\u001a\u0004\bB\u00102R\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020\u0004008&X¦\u0004¢\u0006\u0006\u001a\u0004\bD\u00102R\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020\u0002008&X¦\u0004¢\u0006\u0006\u001a\u0004\bF\u00102R\u0014\u0010K\u001a\u00020H8&X¦\u0004¢\u0006\u0006\u001a\u0004\bI\u0010JR\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020\u0002008&X¦\u0004¢\u0006\u0006\u001a\u0004\bL\u00102R\u001a\u0010O\u001a\b\u0012\u0004\u0012\u00020\u0004008&X¦\u0004¢\u0006\u0006\u001a\u0004\bN\u00102R\u001e\u0010R\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bP\u0010\u0016\"\u0004\bQ\u0010\u0006R\u001c\u0010V\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020S8&X¦\u0004¢\u0006\u0006\u001a\u0004\bT\u0010UR\u001a\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00170S8&X¦\u0004¢\u0006\u0006\u001a\u0004\bW\u0010U¨\u0006X"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/checkout/WebViewViewModel;", "", "", "url", "", "isItinConfirmationUrl", "(Ljava/lang/String;)V", "value", "setTripId", "postUrl", "clearResources", "()V", "uri", "replaceWithBrandName", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/expedia/android/foundation/remotelogger/model/Log$Level;", BranchConstants.BRANCH_EVENT_LEVEL, "Lcom/expedia/bookings/androidcommon/checkout/CheckoutLoggingEvent;", "event", "log", "(Lcom/expedia/android/foundation/remotelogger/model/Log$Level;Lcom/expedia/bookings/androidcommon/checkout/CheckoutLoggingEvent;)V", "getLOBString", "()Ljava/lang/String;", "", "showToolbar", "()Z", "syncWebCookiesWithNative", "isWebViewToNativeCookieSyncEnabled", "Lcom/expedia/bookings/androidcommon/checkout/WebViewHeaderProvider;", "getWebViewHeaderProvider", "()Lcom/expedia/bookings/androidcommon/checkout/WebViewHeaderProvider;", "webViewHeaderProvider", "Lcom/expedia/bookings/androidcommon/utils/WebViewConfirmationUtilsSource;", "getWebViewConfirmUtils", "()Lcom/expedia/bookings/androidcommon/utils/WebViewConfirmationUtilsSource;", "webViewConfirmUtils", "Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;", "getAppTestingStateSource", "()Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;", "appTestingStateSource", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "getEndPointProviderInterface", "()Lcom/expedia/bookings/server/EndpointProviderInterface;", "endPointProviderInterface", "Lws3/q;", "getWebViewURLObservable", "()Lws3/q;", "webViewURLObservable", "Lvt3/b;", "getBlankViewObservable", "()Lvt3/b;", "blankViewObservable", "getBackObservable", "backObservable", "getShowNativeSearchObservable", "showNativeSearchObservable", "getWebViewPageLoaded", "webViewPageLoaded", "Lvt3/a;", "getBookedTripIDObservable", "()Lvt3/a;", "bookedTripIDObservable", "getFetchItinObservable", "fetchItinObservable", "getItinCheckoutObservable", "itinCheckoutObservable", "getCloseView", "closeView", "getShowLoadingObservable", "showLoadingObservable", "getReloadUrlObservable", "reloadUrlObservable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "compositeDisposable", "getConfirmationTripIdObservable", "confirmationTripIdObservable", "getFinishActivitySubject", "finishActivitySubject", "getTripErrorId", "setTripErrorId", "tripErrorId", "Law3/s0;", "getTripIdFromUrl", "()Law3/s0;", "tripIdFromUrl", "isHybridCko", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface WebViewViewModel {

    /* compiled from: WebViewViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static boolean showToolbar(@NotNull WebViewViewModel webViewViewModel) {
            return true;
        }

        public static /* synthetic */ void syncWebCookiesWithNative$default(WebViewViewModel webViewViewModel, String str, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: syncWebCookiesWithNative");
            }
            if ((i14 & 1) != 0) {
                str = null;
            }
            webViewViewModel.syncWebCookiesWithNative(str);
        }
    }

    void clearResources();

    @NotNull
    AppTestingStateSource getAppTestingStateSource();

    @NotNull
    C78332b<Unit> getBackObservable();

    @NotNull
    C78332b<Unit> getBlankViewObservable();

    @NotNull
    C78331a<String> getBookedTripIDObservable();

    @NotNull
    C78332b<Unit> getCloseView();

    @NotNull
    C83961b getCompositeDisposable();

    @NotNull
    C78332b<String> getConfirmationTripIdObservable();

    @NotNull
    EndpointProviderInterface getEndPointProviderInterface();

    @NotNull
    C78332b<String> getFetchItinObservable();

    @NotNull
    C78332b<Unit> getFinishActivitySubject();

    @NotNull
    C78332b<String> getItinCheckoutObservable();

    @NotNull
    String getLOBString();

    @NotNull
    C78332b<String> getReloadUrlObservable();

    @NotNull
    C78332b<Unit> getShowLoadingObservable();

    @NotNull
    C78332b<Unit> getShowNativeSearchObservable();

    String getTripErrorId();

    @NotNull
    InterfaceC5625s0<String> getTripIdFromUrl();

    @NotNull
    WebViewConfirmationUtilsSource getWebViewConfirmUtils();

    @NotNull
    WebViewHeaderProvider getWebViewHeaderProvider();

    @NotNull
    C78332b<String> getWebViewPageLoaded();

    @NotNull
    AbstractC80849q<String> getWebViewURLObservable();

    @NotNull
    InterfaceC5625s0<Boolean> isHybridCko();

    void isItinConfirmationUrl(@NotNull String url);

    boolean isWebViewToNativeCookieSyncEnabled();

    void log(@NotNull Log.Level level, @NotNull CheckoutLoggingEvent event);

    void postUrl(@NotNull String url);

    @NotNull
    String replaceWithBrandName(@NotNull String uri);

    void setTripErrorId(String str);

    void setTripId(String value);

    boolean showToolbar();

    void syncWebCookiesWithNative(String url);
}
