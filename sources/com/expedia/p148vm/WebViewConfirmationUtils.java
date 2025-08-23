package com.expedia.p148vm;

import android.app.Activity;
import android.content.Context;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.inappreview.InAppReviewFactory;
import com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.navigation.NavUtilsWrapper;
import com.expedia.bookings.webview.WebViewConstants;
import com.google.android.play.core.review.InterfaceC19173a;
import com.google.android.play.core.review.ReviewInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: WebViewConfirmationUtils.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u0013H\u0016J\u0010\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u0013H\u0016J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0016J\u0010\u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020$H\u0016J\u0010\u0010%\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u0013H\u0002J\u0010\u0010&\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u0013H\u0002J\u0010\u0010'\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u0013H\u0002J\b\u0010(\u001a\u00020\rH\u0002J\b\u0010)\u001a\u00020\rH\u0002J\u0010\u0010*\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u0013H\u0002J\u0010\u0010+\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u0013H\u0002J\u0010\u0010,\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\rX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0013X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017¨\u0006-"}, m122960d2 = {"Lcom/expedia/vm/WebViewConfirmationUtils;", "Lcom/expedia/bookings/androidcommon/utils/WebViewConfirmationUtilsSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "navUtils", "Lcom/expedia/bookings/utils/navigation/NavUtilsWrapper;", "inAppReviewFactory", "Lcom/expedia/bookings/androidcommon/inappreview/InAppReviewFactory;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/utils/navigation/NavUtilsWrapper;Lcom/expedia/bookings/androidcommon/inappreview/InAppReviewFactory;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "webConfirmationShown", "", "getWebConfirmationShown", "()Z", "setWebConfirmationShown", "(Z)V", "confirmationTripId", "", "getConfirmationTripId", "()Ljava/lang/String;", "setConfirmationTripId", "(Ljava/lang/String;)V", "confirmationErrorId", "getConfirmationErrorId", "setConfirmationErrorId", "shouldShowNativeConfirmation", "url", "isUrlForConfirmation", "parseConfirmation", "", "httpUrl", "Lokhttp3/HttpUrl;", "navigateToItin", "context", "Landroid/content/Context;", "isCarOrPackageConfirmation", "isPackageOrLxConfirmation", "isHotelConfirmation", "shouldShowWebviewConfirmationForVrbo", "shouldShowWebConfirmation", "isVrbo", "isFlightConfirmation", "isFlightServicingConfirmation", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class WebViewConfirmationUtils implements WebViewConfirmationUtilsSource {
    public static final int $stable = 8;
    private String confirmationErrorId;
    private String confirmationTripId;

    @NotNull
    private final InAppReviewFactory inAppReviewFactory;

    @NotNull
    private final NavUtilsWrapper navUtils;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final TnLEvaluator tnLEvaluator;
    private boolean webConfirmationShown;

    public WebViewConfirmationUtils(@NotNull StringSource stringSource, @NotNull NavUtilsWrapper navUtils, @NotNull InAppReviewFactory inAppReviewFactory, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(navUtils, "navUtils");
        Intrinsics.checkNotNullParameter(inAppReviewFactory, "inAppReviewFactory");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.stringSource = stringSource;
        this.navUtils = navUtils;
        this.inAppReviewFactory = inAppReviewFactory;
        this.tnLEvaluator = tnLEvaluator;
    }

    private final boolean isCarOrPackageConfirmation(String url) {
        return StringsKt.m130301U(url, WebViewConstants.CONFIRMATION_URL, false, 2, null) || StringsKt.m130301U(url, WebViewConstants.SKINNY_CONFIRMATION_URL, false, 2, null);
    }

    private final boolean isFlightConfirmation(String url) {
        return StringsKt.m130301U(url, this.stringSource.fetch(C9869R.string.flight_confirmation_url_tag), false, 2, null);
    }

    private final boolean isFlightServicingConfirmation(String url) {
        return StringsKt.m130301U(url, this.stringSource.fetch(C9869R.string.flight_servicing_confirmation_url_tag), false, 2, null);
    }

    private final boolean isHotelConfirmation(String url) {
        return StringsKt.m130301U(url, this.stringSource.fetch(C9869R.string.hotel_confirmation_url_tag), false, 2, null);
    }

    private final boolean isPackageOrLxConfirmation(String url) {
        return StringsKt.m130301U(url, this.stringSource.fetch(C9869R.string.mid_confirmation_url_tag), false, 2, null);
    }

    private final boolean isVrbo(String url) {
        return StringsKt.m130301U(url, "www.vrbo.com", false, 2, null) || StringsKt.m130301U(url, "www.homeaway.com", false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit navigateToItin$lambda$0(Context context, InterfaceC19173a reviewManager, ReviewInfo reviewInfo) {
        Intrinsics.checkNotNullParameter(reviewManager, "reviewManager");
        Intrinsics.checkNotNullParameter(reviewInfo, "reviewInfo");
        Intrinsics.m123813h(context, "null cannot be cast to non-null type android.app.Activity");
        reviewManager.mo52212b((Activity) context, reviewInfo);
        return Unit.f159932a;
    }

    private final boolean shouldShowWebConfirmation() {
        return this.tnLEvaluator.isVariant(TnLMVTValue.CHECKOUT_SHOW_WEB_CONFIRMATION_PAGE, true);
    }

    private final boolean shouldShowWebviewConfirmationForVrbo() {
        return !TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.VRBO_MUVR_NATIVE_CONFIRMATION, false, 2, null);
    }

    @Override // com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource
    public String getConfirmationErrorId() {
        return this.confirmationErrorId;
    }

    @Override // com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource
    public String getConfirmationTripId() {
        return this.confirmationTripId;
    }

    @Override // com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource
    public boolean getWebConfirmationShown() {
        return this.webConfirmationShown;
    }

    @Override // com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource
    public boolean isUrlForConfirmation(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return isPackageOrLxConfirmation(url) || isHotelConfirmation(url) || isFlightConfirmation(url) || isFlightServicingConfirmation(url) || isCarOrPackageConfirmation(url);
    }

    @Override // com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource
    public void navigateToItin(@NotNull final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.VRBO_IN_APP_REVIEW_PROMPT_FEATURE_GATE, false, 2, null) || TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.VRBO_HERITAGE_IN_APP_REVIEW_PROMPT_FEATURE_GATE, false, 2, null)) {
            this.inAppReviewFactory.create(new Function2() { // from class: com.expedia.vm.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WebViewConfirmationUtils.navigateToItin$lambda$0(context, (InterfaceC19173a) obj, (ReviewInfo) obj2);
                }
            });
        }
        this.navUtils.goToItinFromConfirmation(context, getConfirmationTripId(), getConfirmationTripId());
    }

    @Override // com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource
    public void parseConfirmation(@NotNull HttpUrl httpUrl) {
        Intrinsics.checkNotNullParameter(httpUrl, "httpUrl");
        if (isUrlForConfirmation(httpUrl.getUrl())) {
            setWebConfirmationShown(true);
            String strQueryParameter = httpUrl.queryParameter("tripid");
            if (strQueryParameter == null) {
                strQueryParameter = httpUrl.queryParameter("tripId");
            }
            setConfirmationTripId(strQueryParameter);
            setConfirmationErrorId(httpUrl.queryParameter("eid"));
        }
    }

    @Override // com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource
    public void setConfirmationErrorId(String str) {
        this.confirmationErrorId = str;
    }

    @Override // com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource
    public void setConfirmationTripId(String str) {
        this.confirmationTripId = str;
    }

    @Override // com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource
    public void setWebConfirmationShown(boolean z14) {
        this.webConfirmationShown = z14;
    }

    @Override // com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource
    public boolean shouldShowNativeConfirmation(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        boolean zIsUrlForConfirmation = isUrlForConfirmation(url);
        if (zIsUrlForConfirmation && isVrbo(url) && shouldShowWebviewConfirmationForVrbo()) {
            return false;
        }
        if (zIsUrlForConfirmation && shouldShowWebConfirmation()) {
            return false;
        }
        return zIsUrlForConfirmation;
    }
}
