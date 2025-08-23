package com.expedia.bookings.androidcommon.banner;

import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.xx1;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: UDSBannerWidgetWithChromeTabsSupportViewModel.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/banner/UDSBannerWidgetWithChromeTabsSupportViewModel;", "Lcom/expedia/bookings/androidcommon/banner/UDSBannerWidgetViewModel;", "<init>", "()V", "Lcom/expedia/bookings/androidcommon/banner/CoVidDataItem;", "getCovidData", "()Lcom/expedia/bookings/androidcommon/banner/CoVidDataItem;", "", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "", "trackReferrerId", "(Ljava/lang/String;)V", "fetchPopupCustomerNotification", "Lmd0/xx1;", "lob", "setLOB", "(Lmd0/xx1;)V", "Lvt3/b;", "notificationPartsJsonSubject", "Lvt3/b;", "getNotificationPartsJsonSubject", "()Lvt3/b;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UDSBannerWidgetWithChromeTabsSupportViewModel implements UDSBannerWidgetViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<String> notificationPartsJsonSubject;

    public UDSBannerWidgetWithChromeTabsSupportViewModel() {
        C78332b<String> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.notificationPartsJsonSubject = c78332bM246056c;
    }

    @Override // com.expedia.bookings.androidcommon.banner.UDSBannerWidgetViewModel
    public CoVidDataItem getCovidData() {
        return null;
    }

    @Override // com.expedia.bookings.androidcommon.banner.UDSBannerWidgetViewModel
    @NotNull
    public C78332b<String> getNotificationPartsJsonSubject() {
        return this.notificationPartsJsonSubject;
    }

    @Override // com.expedia.bookings.androidcommon.banner.UDSBannerWidgetViewModel
    public void setLOB(@NotNull xx1 lob) {
        Intrinsics.checkNotNullParameter(lob, "lob");
    }

    @Override // com.expedia.bookings.androidcommon.banner.UDSBannerWidgetViewModel
    public void trackReferrerId(@NotNull String referrerId) {
        Intrinsics.checkNotNullParameter(referrerId, "referrerId");
    }

    @Override // com.expedia.bookings.androidcommon.banner.UDSBannerWidgetViewModel
    public void fetchPopupCustomerNotification() {
    }
}
