package com.expedia.bookings.engagement;

import com.expedia.bookings.androidcommon.uilistitem.DestinationTravelShopItem;
import com.expedia.bookings.services.lastActivitySignal.LastActivitySignalDataKt;
import kotlin.Metadata;

/* compiled from: TravelShopFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/engagement/TravelShopFactory;", "", "getTravelShopItem", "Lcom/expedia/bookings/androidcommon/uilistitem/DestinationTravelShopItem;", "variant", "", "data", LastActivitySignalDataKt.LAST_ACTIVITY_SIGNAL_KEY, "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface TravelShopFactory {

    /* compiled from: TravelShopFactory.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ DestinationTravelShopItem getTravelShopItem$default(TravelShopFactory travelShopFactory, int i14, DestinationTravelShopItem destinationTravelShopItem, boolean z14, int i15, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTravelShopItem");
            }
            if ((i15 & 4) != 0) {
                z14 = false;
            }
            return travelShopFactory.getTravelShopItem(i14, destinationTravelShopItem, z14);
        }
    }

    DestinationTravelShopItem getTravelShopItem(int variant, DestinationTravelShopItem data, boolean lastActivitySignal);
}
