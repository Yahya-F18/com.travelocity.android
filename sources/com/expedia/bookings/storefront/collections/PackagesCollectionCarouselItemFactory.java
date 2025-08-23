package com.expedia.bookings.storefront.collections;

import com.expedia.bookings.androidcommon.uilistitem.PackagesCollectionCarouselItem;
import kotlin.Metadata;

/* compiled from: PackagesCollectionCarouselItemFactory.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H&¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/storefront/collections/PackagesCollectionCarouselItemFactory;", "", "createPackagesCollectionCarouselItem", "Lcom/expedia/bookings/androidcommon/uilistitem/PackagesCollectionCarouselItem;", "isTemplate", "", "isFnFVersion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface PackagesCollectionCarouselItemFactory {

    /* compiled from: PackagesCollectionCarouselItemFactory.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ PackagesCollectionCarouselItem createPackagesCollectionCarouselItem$default(PackagesCollectionCarouselItemFactory packagesCollectionCarouselItemFactory, boolean z14, boolean z15, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createPackagesCollectionCarouselItem");
            }
            if ((i14 & 1) != 0) {
                z14 = false;
            }
            if ((i14 & 2) != 0) {
                z15 = false;
            }
            return packagesCollectionCarouselItemFactory.createPackagesCollectionCarouselItem(z14, z15);
        }
    }

    PackagesCollectionCarouselItem createPackagesCollectionCarouselItem(boolean isTemplate, boolean isFnFVersion);
}
