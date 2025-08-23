package com.expedia.bookings.androidcommon.banner;

import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import kotlin.Metadata;
import md0.xx1;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: UDSBannerWidgetViewModel.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H&¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/banner/UDSBannerWidgetViewModel;", "", "Lmd0/xx1;", "lob", "", "setLOB", "(Lmd0/xx1;)V", "Lcom/expedia/bookings/androidcommon/banner/CoVidDataItem;", "getCovidData", "()Lcom/expedia/bookings/androidcommon/banner/CoVidDataItem;", "", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "trackReferrerId", "(Ljava/lang/String;)V", "fetchPopupCustomerNotification", "()V", "Lvt3/b;", "getNotificationPartsJsonSubject", "()Lvt3/b;", "notificationPartsJsonSubject", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface UDSBannerWidgetViewModel {
    void fetchPopupCustomerNotification();

    CoVidDataItem getCovidData();

    @NotNull
    C78332b<String> getNotificationPartsJsonSubject();

    void setLOB(@NotNull xx1 lob);

    void trackReferrerId(@NotNull String referrerId);
}
