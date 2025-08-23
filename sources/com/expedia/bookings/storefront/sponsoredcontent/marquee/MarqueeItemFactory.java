package com.expedia.bookings.storefront.sponsoredcontent.marquee;

import com.expedia.bookings.androidcommon.uilistitem.StorefrontItem;
import kotlin.Metadata;

/* compiled from: MarqueeItemFactory.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005H&¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/storefront/sponsoredcontent/marquee/MarqueeItemFactory;", "", "createMarqueeItem", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "addingForOriginalPosition", "", "fromTemplateApi", "isVideoPlacement", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface MarqueeItemFactory {

    /* compiled from: MarqueeItemFactory.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ StorefrontItem createMarqueeItem$default(MarqueeItemFactory marqueeItemFactory, boolean z14, boolean z15, boolean z16, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createMarqueeItem");
            }
            if ((i14 & 1) != 0) {
                z14 = false;
            }
            if ((i14 & 2) != 0) {
                z15 = false;
            }
            if ((i14 & 4) != 0) {
                z16 = false;
            }
            return marqueeItemFactory.createMarqueeItem(z14, z15, z16);
        }
    }

    StorefrontItem createMarqueeItem(boolean addingForOriginalPosition, boolean fromTemplateApi, boolean isVideoPlacement);
}
