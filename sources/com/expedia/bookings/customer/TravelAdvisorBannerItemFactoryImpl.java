package com.expedia.bookings.customer;

import com.expedia.bookings.androidcommon.uilistitem.TravelAdvisorBannerItem;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelAdvisorBannerItemFactory.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/customer/TravelAdvisorBannerItemFactoryImpl;", "Lcom/expedia/bookings/customer/TravelAdvisorBannerItemFactory;", "tnlTestEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "createTravelAdvisorBannerItem", "Lcom/expedia/bookings/androidcommon/uilistitem/TravelAdvisorBannerItem;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TravelAdvisorBannerItemFactoryImpl implements TravelAdvisorBannerItemFactory {
    public static final int $stable = 8;

    @NotNull
    private final TnLEvaluator tnlTestEvaluator;

    public TravelAdvisorBannerItemFactoryImpl(@NotNull TnLEvaluator tnlTestEvaluator) {
        Intrinsics.checkNotNullParameter(tnlTestEvaluator, "tnlTestEvaluator");
        this.tnlTestEvaluator = tnlTestEvaluator;
    }

    @Override // com.expedia.bookings.customer.TravelAdvisorBannerItemFactory
    public TravelAdvisorBannerItem createTravelAdvisorBannerItem() {
        if (this.tnlTestEvaluator.isVariant(TnLMVTValue.TRAVEL_ADVISOR_NOTIFICATION_FEATURE_GATE, true)) {
            return new TravelAdvisorBannerItem(null, 1, null);
        }
        return null;
    }
}
