package com.expedia.bookings.androidcommon.banner.notificationsPopup;

import androidx.fragment.app.FragmentActivity;
import com.expedia.bookings.androidcommon.banner.travelAlerts.TravelAlertViewModel;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory;
import com.expedia.bookings.tracking.ShoppingCustomerNotificationTracking;
import com.google.gson.C19427e;
import com.google.gson.JsonSyntaxException;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import kotlin.Metadata;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import om.CustomerNotification;
import om.CustomerNotificationPhrase;
import org.jetbrains.annotations.NotNull;
import xt3.InterfaceC83974a;

/* compiled from: NotificationsPopupModule.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000eJM\u0010\u0016\u001a(\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0004\u0012\u00020\u00150\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u001d\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/banner/notificationsPopup/NotificationsPopupModule;", "", "<init>", "()V", "Lcom/expedia/bookings/androidcommon/banner/notificationsPopup/NotificationsPopupActivity;", "activity", "", "provideNotificationsPartsJson", "(Lcom/expedia/bookings/androidcommon/banner/notificationsPopup/NotificationsPopupActivity;)Ljava/lang/String;", "Lcom/google/gson/e;", "gson", TypeaheadConstants.RESPONSE_FORMAT, "Lom/a;", "provideNotificationParts", "(Lcom/google/gson/e;Ljava/lang/String;)Lom/a;", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "webViewLauncher", "Lcom/expedia/bookings/tracking/ShoppingCustomerNotificationTracking;", "tracking", "Lkotlin/Function5;", "Lom/r$a;", "Lcom/expedia/bookings/androidcommon/banner/travelAlerts/TravelAlertViewModel;", "provideNotificationsPopupTravelAlertViewModelFactory", "(Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;Lcom/expedia/bookings/tracking/ShoppingCustomerNotificationTracking;Lcom/expedia/bookings/androidcommon/banner/notificationsPopup/NotificationsPopupActivity;)Lkotlin/jvm/functions/Function5;", "Lxt3/a;", "Lcom/expedia/bookings/androidcommon/banner/notificationsPopup/NotificationsPopupActivityViewModel;", "viewModelProvider", "Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "viewModelFactory", "provideNotificationsPopupActivityViewModel", "(Lxt3/a;Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;Lcom/expedia/bookings/androidcommon/banner/notificationsPopup/NotificationsPopupActivity;)Lcom/expedia/bookings/androidcommon/banner/notificationsPopup/NotificationsPopupActivityViewModel;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class NotificationsPopupModule {
    public static final int $stable = 0;

    /* JADX INFO: Access modifiers changed from: private */
    public static final NotificationsPopupTravelAlertViewModel provideNotificationsPopupTravelAlertViewModelFactory$lambda$0(EGWebViewLauncher eGWebViewLauncher, NotificationsPopupActivity notificationsPopupActivity, ShoppingCustomerNotificationTracking shoppingCustomerNotificationTracking, String heading, String description, String linkText, String url, CustomerNotificationPhrase.Action action) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(linkText, "linkText");
        Intrinsics.checkNotNullParameter(url, "url");
        return new NotificationsPopupTravelAlertViewModel(heading, description, linkText, url, action, eGWebViewLauncher, notificationsPopupActivity, shoppingCustomerNotificationTracking);
    }

    @NotificationsPopupScope
    @NotNull
    public final CustomerNotification provideNotificationParts(@NotNull C19427e gson, String json) throws JsonSyntaxException {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Object objM53906l = gson.m53906l(json, CustomerNotification.class);
        Intrinsics.checkNotNullExpressionValue(objM53906l, "fromJson(...)");
        return (CustomerNotification) objM53906l;
    }

    @NotificationsPopupScope
    public final String provideNotificationsPartsJson(@NotNull NotificationsPopupActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return activity.getIntent().getStringExtra(NotificationsPopupActivity.NOTIFICATION_PARTS);
    }

    @NotificationsPopupScope
    @NotNull
    public final NotificationsPopupActivityViewModel provideNotificationsPopupActivityViewModel(@NotNull InterfaceC83974a<NotificationsPopupActivityViewModel> viewModelProvider, @NotNull ViewModelFactory viewModelFactory, @NotNull NotificationsPopupActivity activity) {
        Intrinsics.checkNotNullParameter(viewModelProvider, "viewModelProvider");
        Intrinsics.checkNotNullParameter(viewModelFactory, "viewModelFactory");
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (NotificationsPopupActivityViewModel) viewModelFactory.newViewModel((FragmentActivity) activity, (InterfaceC83974a) viewModelProvider);
    }

    @NotificationsPopupScope
    @NotNull
    public final Function5<String, String, String, String, CustomerNotificationPhrase.Action, TravelAlertViewModel> provideNotificationsPopupTravelAlertViewModelFactory(@NotNull final EGWebViewLauncher webViewLauncher, @NotNull final ShoppingCustomerNotificationTracking tracking, @NotNull final NotificationsPopupActivity activity) {
        Intrinsics.checkNotNullParameter(webViewLauncher, "webViewLauncher");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(activity, "activity");
        return new Function5() { // from class: com.expedia.bookings.androidcommon.banner.notificationsPopup.a
            @Override // kotlin.jvm.functions.Function5
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                return NotificationsPopupModule.provideNotificationsPopupTravelAlertViewModelFactory$lambda$0(webViewLauncher, activity, tracking, (String) obj, (String) obj2, (String) obj3, (String) obj4, (CustomerNotificationPhrase.Action) obj5);
            }
        };
    }
}
