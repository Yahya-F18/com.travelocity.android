package com.expedia.bookings.launch;

import com.expedia.bookings.androidcommon.uilistitem.DiscoveryCollectionCarouselItem;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CollectionsCarouselItemFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007H&J\n\u0010\t\u001a\u0004\u0018\u00010\u0003H&¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/launch/CollectionsCarouselItemFactory;", "", "createOneDLCollectionsCarouselItem", "Lcom/expedia/bookings/androidcommon/uilistitem/DiscoveryCollectionCarouselItem;", "oneDLSupportedFeature", "Lcom/expedia/bookings/launch/OneDLSupportedFeature;", "isContextualised", "", "isFnFVersion", "createCollectionsCarouselItem", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface CollectionsCarouselItemFactory {

    /* compiled from: CollectionsCarouselItemFactory.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ DiscoveryCollectionCarouselItem createOneDLCollectionsCarouselItem$default(CollectionsCarouselItemFactory collectionsCarouselItemFactory, OneDLSupportedFeature oneDLSupportedFeature, boolean z14, boolean z15, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createOneDLCollectionsCarouselItem");
            }
            if ((i14 & 2) != 0) {
                z14 = false;
            }
            if ((i14 & 4) != 0) {
                z15 = false;
            }
            return collectionsCarouselItemFactory.createOneDLCollectionsCarouselItem(oneDLSupportedFeature, z14, z15);
        }
    }

    DiscoveryCollectionCarouselItem createCollectionsCarouselItem();

    DiscoveryCollectionCarouselItem createOneDLCollectionsCarouselItem(@NotNull OneDLSupportedFeature oneDLSupportedFeature, boolean isContextualised, boolean isFnFVersion);
}
