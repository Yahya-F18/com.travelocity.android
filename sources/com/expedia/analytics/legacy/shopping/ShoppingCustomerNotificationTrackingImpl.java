package com.expedia.analytics.legacy.shopping;

import com.expedia.analytics.tracking.OmnitureTracking;
import com.expedia.bookings.tracking.ShoppingCustomerNotificationTracking;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingCustomerNotificationTrackingImpl.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, m122960d2 = {"Lcom/expedia/analytics/legacy/shopping/ShoppingCustomerNotificationTrackingImpl;", "Lcom/expedia/bookings/tracking/ShoppingCustomerNotificationTracking;", "Lcom/expedia/analytics/tracking/OmnitureTracking;", "<init>", "()V", "trackReferrerId", "", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ShoppingCustomerNotificationTrackingImpl extends OmnitureTracking implements ShoppingCustomerNotificationTracking {

    @NotNull
    public static final ShoppingCustomerNotificationTrackingImpl INSTANCE = new ShoppingCustomerNotificationTrackingImpl();

    private ShoppingCustomerNotificationTrackingImpl() {
    }

    @Override // com.expedia.bookings.tracking.ShoppingCustomerNotificationTracking
    public void trackReferrerId(@NotNull String referrerId) {
        Intrinsics.checkNotNullParameter(referrerId, "referrerId");
        OmnitureTracking.createAndTrackLinkEvent(referrerId, "Travel Advisory Banner");
    }
}
