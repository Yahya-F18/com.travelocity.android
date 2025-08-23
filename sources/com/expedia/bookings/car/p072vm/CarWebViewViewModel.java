package com.expedia.bookings.car.p072vm;

import com.expedia.bookings.androidcommon.checkout.WebViewViewModel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarWebViewViewModel.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0010\u001a\u00020\u0003H&J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0003H&J\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0003H&J\u0010\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0003H&J\u0010\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0003H&J\u0010\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0003H&J\u0010\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0003H&J\u0010\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0003H&J\u001a\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\u001e\u001a\u00020\u001bH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0012\u0010\n\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005R\u0018\u0010\f\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u0005\"\u0004\b\u000e\u0010\u000f¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/car/vm/CarWebViewViewModel;", "Lcom/expedia/bookings/androidcommon/checkout/WebViewViewModel;", "nativeAppDownloadScript", "", "getNativeAppDownloadScript", "()Ljava/lang/String;", "storefrontNavigationHeaderScript", "getStorefrontNavigationHeaderScript", "hidePrintButtonScript", "getHidePrintButtonScript", "hideCloseButtonScript", "getHideCloseButtonScript", "createTripUrl", "getCreateTripUrl", "setCreateTripUrl", "(Ljava/lang/String;)V", "getUrl", "isConfirmationPage", "", "url", "shouldShowNativeConfirmation", "isItinPageUrl", "isErrorPageUrl", "isRulesAndRestrictionPage", "isCheckoutPage", "isCarCreateTrip", "goToNativeConfirmation", "", "tripId", "errorId", "onDestroy", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface CarWebViewViewModel extends WebViewViewModel {

    /* compiled from: CarWebViewViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static boolean showToolbar(@NotNull CarWebViewViewModel carWebViewViewModel) {
            return WebViewViewModel.DefaultImpls.showToolbar(carWebViewViewModel);
        }
    }

    @NotNull
    String getCreateTripUrl();

    @NotNull
    String getHideCloseButtonScript();

    @NotNull
    String getHidePrintButtonScript();

    @NotNull
    String getNativeAppDownloadScript();

    @NotNull
    String getStorefrontNavigationHeaderScript();

    @NotNull
    String getUrl();

    void goToNativeConfirmation(@NotNull String tripId, String errorId);

    boolean isCarCreateTrip(@NotNull String url);

    boolean isCheckoutPage(@NotNull String url);

    boolean isConfirmationPage(@NotNull String url);

    boolean isErrorPageUrl(@NotNull String url);

    boolean isItinPageUrl(@NotNull String url);

    boolean isRulesAndRestrictionPage(@NotNull String url);

    void onDestroy();

    void setCreateTripUrl(@NotNull String str);

    boolean shouldShowNativeConfirmation(@NotNull String url);
}
