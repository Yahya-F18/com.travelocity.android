package com.expedia.bookings.tracking;

import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CustomerNotificationTracking.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0003H&J\u0012\u0010\u000b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0003H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/tracking/CustomerNotificationTracking;", "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "", "getLinkName", "()Ljava/lang/String;", "link", "getLink", "clickActionTracking", "", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "impressionTracking", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface CustomerNotificationTracking {
    void clickActionTracking(String referrerId);

    @NotNull
    String getLink();

    @NotNull
    String getLinkName();

    void impressionTracking(String referrerId);
}
