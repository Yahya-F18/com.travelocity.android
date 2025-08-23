package com.expedia.bookings.androidcommon.banner.notificationsPopup;

import android.content.Context;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.banner.travelAlerts.TravelAlertViewModel;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.tracking.ShoppingCustomerNotificationTracking;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import om.CustomerNotificationAction;
import om.CustomerNotificationPhrase;
import org.jetbrains.annotations.NotNull;

/* compiled from: NotificationsPopupTravelAlertViewModel.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0014R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0019R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001aR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001bR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/banner/notificationsPopup/NotificationsPopupTravelAlertViewModel;", "Lcom/expedia/bookings/androidcommon/banner/travelAlerts/TravelAlertViewModel;", "", "alertHeadingText", "alertDescriptionText", "alertButtonText", "url", "Lom/r$a;", "buttonClickAction", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "webViewLauncher", "Landroid/content/Context;", "context", "Lcom/expedia/bookings/tracking/ShoppingCustomerNotificationTracking;", "tracking", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lom/r$a;Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;Landroid/content/Context;Lcom/expedia/bookings/tracking/ShoppingCustomerNotificationTracking;)V", "", "onButtonClick", "()V", "Ljava/lang/String;", "getAlertHeadingText", "()Ljava/lang/String;", "getAlertDescriptionText", "getAlertButtonText", "Lom/r$a;", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "Landroid/content/Context;", "Lcom/expedia/bookings/tracking/ShoppingCustomerNotificationTracking;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class NotificationsPopupTravelAlertViewModel implements TravelAlertViewModel {
    public static final int $stable = 8;

    @NotNull
    private final String alertButtonText;

    @NotNull
    private final String alertDescriptionText;

    @NotNull
    private final String alertHeadingText;
    private final CustomerNotificationPhrase.Action buttonClickAction;

    @NotNull
    private final Context context;

    @NotNull
    private final ShoppingCustomerNotificationTracking tracking;

    @NotNull
    private final String url;

    @NotNull
    private final EGWebViewLauncher webViewLauncher;

    public NotificationsPopupTravelAlertViewModel(@NotNull String alertHeadingText, @NotNull String alertDescriptionText, @NotNull String alertButtonText, @NotNull String url, CustomerNotificationPhrase.Action action, @NotNull EGWebViewLauncher webViewLauncher, @NotNull Context context, @NotNull ShoppingCustomerNotificationTracking tracking) {
        Intrinsics.checkNotNullParameter(alertHeadingText, "alertHeadingText");
        Intrinsics.checkNotNullParameter(alertDescriptionText, "alertDescriptionText");
        Intrinsics.checkNotNullParameter(alertButtonText, "alertButtonText");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(webViewLauncher, "webViewLauncher");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        this.alertHeadingText = alertHeadingText;
        this.alertDescriptionText = alertDescriptionText;
        this.alertButtonText = alertButtonText;
        this.url = url;
        this.buttonClickAction = action;
        this.webViewLauncher = webViewLauncher;
        this.context = context;
        this.tracking = tracking;
    }

    @Override // com.expedia.bookings.androidcommon.banner.travelAlerts.TravelAlertViewModel
    @NotNull
    public String getAlertButtonText() {
        return this.alertButtonText;
    }

    @Override // com.expedia.bookings.androidcommon.banner.travelAlerts.TravelAlertViewModel
    @NotNull
    public String getAlertDescriptionText() {
        return this.alertDescriptionText;
    }

    @Override // com.expedia.bookings.androidcommon.banner.travelAlerts.TravelAlertViewModel
    @NotNull
    public String getAlertHeadingText() {
        return this.alertHeadingText;
    }

    @Override // com.expedia.bookings.androidcommon.banner.travelAlerts.TravelAlertViewModel
    public void onButtonClick() {
        CustomerNotificationPhrase.Action action = this.buttonClickAction;
        if (action != null) {
            EGWebViewLauncher.DefaultImpls.launchWebViewActivity$default(this.webViewLauncher, this.context, C10001R.string.travel_restrictions, this.url, null, false, false, false, false, 240, null);
            CustomerNotificationAction.OnCustomerNotificationAnalytics onCustomerNotificationAnalytics = action.getCustomerNotificationAction().getOnCustomerNotificationAnalytics();
            if (onCustomerNotificationAnalytics != null) {
                this.tracking.trackReferrerId(onCustomerNotificationAnalytics.getReferrerId());
            }
        }
    }
}
