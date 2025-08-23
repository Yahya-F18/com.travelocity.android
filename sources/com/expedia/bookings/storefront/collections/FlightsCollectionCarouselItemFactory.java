package com.expedia.bookings.storefront.collections;

import com.expedia.bookings.androidcommon.uilistitem.FlightsCollectionCarouselItem;
import com.expedia.bookings.androidcommon.uilistitem.StorefrontItem;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsCollectionCarouselItemFactory.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H&J(\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\u0004\u001a\u00020\u0005H&¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/storefront/collections/FlightsCollectionCarouselItemFactory;", "", "createFlightsCollectionCarouselItem", "Lcom/expedia/bookings/androidcommon/uilistitem/FlightsCollectionCarouselItem;", "isFnFVersion", "", "addFlightsCollection", "", "isUpperPosition", "res", "", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlightsCollectionCarouselItemFactory {

    /* compiled from: FlightsCollectionCarouselItemFactory.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void addFlightsCollection$default(FlightsCollectionCarouselItemFactory flightsCollectionCarouselItemFactory, boolean z14, List list, boolean z15, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addFlightsCollection");
            }
            if ((i14 & 4) != 0) {
                z15 = false;
            }
            flightsCollectionCarouselItemFactory.addFlightsCollection(z14, list, z15);
        }

        public static /* synthetic */ FlightsCollectionCarouselItem createFlightsCollectionCarouselItem$default(FlightsCollectionCarouselItemFactory flightsCollectionCarouselItemFactory, boolean z14, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createFlightsCollectionCarouselItem");
            }
            if ((i14 & 1) != 0) {
                z14 = false;
            }
            return flightsCollectionCarouselItemFactory.createFlightsCollectionCarouselItem(z14);
        }
    }

    void addFlightsCollection(boolean isUpperPosition, @NotNull List<StorefrontItem> res, boolean isFnFVersion);

    FlightsCollectionCarouselItem createFlightsCollectionCarouselItem(boolean isFnFVersion);
}
