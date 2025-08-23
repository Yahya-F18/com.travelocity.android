package com.expedia.bookings.storefront.collections;

import com.expedia.bookings.androidcommon.uilistitem.PackagesCollectionCarouselItem;
import com.expedia.bookings.androidcommon.uilistitem.UIListItemIds;
import com.expedia.bookings.storefront.common.Brand;
import com.expedia.bookings.utils.BrandNameProvider;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesCollectionCarouselItemFactory.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/storefront/collections/PackagesCollectionCarouselItemFactoryImpl;", "Lcom/expedia/bookings/storefront/collections/PackagesCollectionCarouselItemFactory;", "brandNameProvider", "Lcom/expedia/bookings/utils/BrandNameProvider;", "<init>", "(Lcom/expedia/bookings/utils/BrandNameProvider;)V", "currentBrand", "Lcom/expedia/bookings/storefront/common/Brand;", "createPackagesCollectionCarouselItem", "Lcom/expedia/bookings/androidcommon/uilistitem/PackagesCollectionCarouselItem;", "isTemplate", "", "isFnFVersion", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PackagesCollectionCarouselItemFactoryImpl implements PackagesCollectionCarouselItemFactory {
    public static final int $stable = 0;

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final int PACKAGES_COLLECTION_GROUP_PAGE_SIZE = 6;

    @Deprecated
    @NotNull
    public static final String PACKAGES_COLLECTION_ID = "oUtxmxi";

    @Deprecated
    public static final int PACKAGES_COLLECTION_ITEMS_PER_GROUP_PAGE_SIZE = 5;
    private final Brand currentBrand;

    /* compiled from: PackagesCollectionCarouselItemFactory.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/storefront/collections/PackagesCollectionCarouselItemFactoryImpl$Companion;", "", "<init>", "()V", "PACKAGES_COLLECTION_ID", "", "PACKAGES_COLLECTION_GROUP_PAGE_SIZE", "", "PACKAGES_COLLECTION_ITEMS_PER_GROUP_PAGE_SIZE", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public PackagesCollectionCarouselItemFactoryImpl(@NotNull BrandNameProvider brandNameProvider) {
        Intrinsics.checkNotNullParameter(brandNameProvider, "brandNameProvider");
        this.currentBrand = Brand.INSTANCE.getCurrentBrandFromName(brandNameProvider.getBrandConfigFlavor());
    }

    @Override // com.expedia.bookings.storefront.collections.PackagesCollectionCarouselItemFactory
    public PackagesCollectionCarouselItem createPackagesCollectionCarouselItem(boolean isTemplate, boolean isFnFVersion) {
        if (CollectionsKt.m123339k0(C41062e.m123518e(Brand.EXPEDIA), this.currentBrand)) {
            return new PackagesCollectionCarouselItem(UIListItemIds.PACKAGES_COLLECTION_CAROUSEL, PACKAGES_COLLECTION_ID, 6, 5, true, isFnFVersion);
        }
        return null;
    }
}
