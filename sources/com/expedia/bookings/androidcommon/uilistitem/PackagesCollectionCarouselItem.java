package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesCollectionCarouselItem.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003JE\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0013\u0010 \u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020\u0006HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u0016X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006%"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/PackagesCollectionCarouselItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "id", "", "collectionId", "collectionGroupsPageSize", "", "collectionItemsPerGroupPageSize", "hideCollectionHeaderSubTitle", "", "isFnFVersion", "<init>", "(Ljava/lang/String;Ljava/lang/String;IIZZ)V", "getId", "()Ljava/lang/String;", "getCollectionId", "getCollectionGroupsPageSize", "()I", "getCollectionItemsPerGroupPageSize", "getHideCollectionHeaderSubTitle", "()Z", "blockViewType", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "getBlockViewType", "()Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PackagesCollectionCarouselItem implements StorefrontItem {
    public static final int $stable = 0;

    @NotNull
    private final BlockViewType blockViewType;
    private final int collectionGroupsPageSize;

    @NotNull
    private final String collectionId;
    private final int collectionItemsPerGroupPageSize;
    private final boolean hideCollectionHeaderSubTitle;

    @NotNull
    private final String id;
    private final boolean isFnFVersion;

    public PackagesCollectionCarouselItem(@NotNull String id4, @NotNull String collectionId, int i14, int i15, boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(collectionId, "collectionId");
        this.id = id4;
        this.collectionId = collectionId;
        this.collectionGroupsPageSize = i14;
        this.collectionItemsPerGroupPageSize = i15;
        this.hideCollectionHeaderSubTitle = z14;
        this.isFnFVersion = z15;
        this.blockViewType = BlockViewType.PACKAGES_COLLECTION_CAROUSEL;
    }

    public static /* synthetic */ PackagesCollectionCarouselItem copy$default(PackagesCollectionCarouselItem packagesCollectionCarouselItem, String str, String str2, int i14, int i15, boolean z14, boolean z15, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = packagesCollectionCarouselItem.id;
        }
        if ((i16 & 2) != 0) {
            str2 = packagesCollectionCarouselItem.collectionId;
        }
        if ((i16 & 4) != 0) {
            i14 = packagesCollectionCarouselItem.collectionGroupsPageSize;
        }
        if ((i16 & 8) != 0) {
            i15 = packagesCollectionCarouselItem.collectionItemsPerGroupPageSize;
        }
        if ((i16 & 16) != 0) {
            z14 = packagesCollectionCarouselItem.hideCollectionHeaderSubTitle;
        }
        if ((i16 & 32) != 0) {
            z15 = packagesCollectionCarouselItem.isFnFVersion;
        }
        boolean z16 = z14;
        boolean z17 = z15;
        return packagesCollectionCarouselItem.copy(str, str2, i14, i15, z16, z17);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getCollectionId() {
        return this.collectionId;
    }

    /* renamed from: component3, reason: from getter */
    public final int getCollectionGroupsPageSize() {
        return this.collectionGroupsPageSize;
    }

    /* renamed from: component4, reason: from getter */
    public final int getCollectionItemsPerGroupPageSize() {
        return this.collectionItemsPerGroupPageSize;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getHideCollectionHeaderSubTitle() {
        return this.hideCollectionHeaderSubTitle;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getIsFnFVersion() {
        return this.isFnFVersion;
    }

    @NotNull
    public final PackagesCollectionCarouselItem copy(@NotNull String id4, @NotNull String collectionId, int collectionGroupsPageSize, int collectionItemsPerGroupPageSize, boolean hideCollectionHeaderSubTitle, boolean isFnFVersion) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(collectionId, "collectionId");
        return new PackagesCollectionCarouselItem(id4, collectionId, collectionGroupsPageSize, collectionItemsPerGroupPageSize, hideCollectionHeaderSubTitle, isFnFVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackagesCollectionCarouselItem)) {
            return false;
        }
        PackagesCollectionCarouselItem packagesCollectionCarouselItem = (PackagesCollectionCarouselItem) other;
        return Intrinsics.m123810e(this.id, packagesCollectionCarouselItem.id) && Intrinsics.m123810e(this.collectionId, packagesCollectionCarouselItem.collectionId) && this.collectionGroupsPageSize == packagesCollectionCarouselItem.collectionGroupsPageSize && this.collectionItemsPerGroupPageSize == packagesCollectionCarouselItem.collectionItemsPerGroupPageSize && this.hideCollectionHeaderSubTitle == packagesCollectionCarouselItem.hideCollectionHeaderSubTitle && this.isFnFVersion == packagesCollectionCarouselItem.isFnFVersion;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public BlockViewType getBlockViewType() {
        return this.blockViewType;
    }

    public final int getCollectionGroupsPageSize() {
        return this.collectionGroupsPageSize;
    }

    @NotNull
    public final String getCollectionId() {
        return this.collectionId;
    }

    public final int getCollectionItemsPerGroupPageSize() {
        return this.collectionItemsPerGroupPageSize;
    }

    public final boolean getHideCollectionHeaderSubTitle() {
        return this.hideCollectionHeaderSubTitle;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public String getId() {
        return this.id;
    }

    public int hashCode() {
        return (((((((((this.id.hashCode() * 31) + this.collectionId.hashCode()) * 31) + Integer.hashCode(this.collectionGroupsPageSize)) * 31) + Integer.hashCode(this.collectionItemsPerGroupPageSize)) * 31) + Boolean.hashCode(this.hideCollectionHeaderSubTitle)) * 31) + Boolean.hashCode(this.isFnFVersion);
    }

    public final boolean isFnFVersion() {
        return this.isFnFVersion;
    }

    @NotNull
    public String toString() {
        return "PackagesCollectionCarouselItem(id=" + this.id + ", collectionId=" + this.collectionId + ", collectionGroupsPageSize=" + this.collectionGroupsPageSize + ", collectionItemsPerGroupPageSize=" + this.collectionItemsPerGroupPageSize + ", hideCollectionHeaderSubTitle=" + this.hideCollectionHeaderSubTitle + ", isFnFVersion=" + this.isFnFVersion + ")";
    }

    public /* synthetic */ PackagesCollectionCarouselItem(String str, String str2, int i14, int i15, boolean z14, boolean z15, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this((i16 & 1) != 0 ? UIListItemIds.PACKAGES_COLLECTION_CAROUSEL : str, str2, i14, i15, z14, (i16 & 32) != 0 ? false : z15);
    }
}
