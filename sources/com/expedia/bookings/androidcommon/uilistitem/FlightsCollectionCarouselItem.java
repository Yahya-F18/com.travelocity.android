package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import com.expedia.bookings.jacoco.NoTestCoverageGenerated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsCollectionCarouselItem.kt */
@NoTestCoverageGenerated
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J;\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020\u0006HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\""}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/FlightsCollectionCarouselItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "id", "", "collectionId", "collectionGroupsPageSize", "", "collectionItemsPerGroupPageSize", "isFnFVersion", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;IIZ)V", "getId", "()Ljava/lang/String;", "getCollectionId", "getCollectionGroupsPageSize", "()I", "getCollectionItemsPerGroupPageSize", "()Z", "blockViewType", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "getBlockViewType", "()Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class FlightsCollectionCarouselItem implements StorefrontItem {
    public static final int $stable = 0;

    @NotNull
    private final BlockViewType blockViewType;
    private final int collectionGroupsPageSize;

    @NotNull
    private final String collectionId;
    private final int collectionItemsPerGroupPageSize;

    @NotNull
    private final String id;
    private final boolean isFnFVersion;

    public FlightsCollectionCarouselItem(@NotNull String id4, @NotNull String collectionId, int i14, int i15, boolean z14) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(collectionId, "collectionId");
        this.id = id4;
        this.collectionId = collectionId;
        this.collectionGroupsPageSize = i14;
        this.collectionItemsPerGroupPageSize = i15;
        this.isFnFVersion = z14;
        this.blockViewType = BlockViewType.FLIGHTS_COLLECTION_CAROUSEL;
    }

    public static /* synthetic */ FlightsCollectionCarouselItem copy$default(FlightsCollectionCarouselItem flightsCollectionCarouselItem, String str, String str2, int i14, int i15, boolean z14, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = flightsCollectionCarouselItem.id;
        }
        if ((i16 & 2) != 0) {
            str2 = flightsCollectionCarouselItem.collectionId;
        }
        if ((i16 & 4) != 0) {
            i14 = flightsCollectionCarouselItem.collectionGroupsPageSize;
        }
        if ((i16 & 8) != 0) {
            i15 = flightsCollectionCarouselItem.collectionItemsPerGroupPageSize;
        }
        if ((i16 & 16) != 0) {
            z14 = flightsCollectionCarouselItem.isFnFVersion;
        }
        boolean z15 = z14;
        int i17 = i14;
        return flightsCollectionCarouselItem.copy(str, str2, i17, i15, z15);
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
    public final boolean getIsFnFVersion() {
        return this.isFnFVersion;
    }

    @NotNull
    public final FlightsCollectionCarouselItem copy(@NotNull String id4, @NotNull String collectionId, int collectionGroupsPageSize, int collectionItemsPerGroupPageSize, boolean isFnFVersion) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(collectionId, "collectionId");
        return new FlightsCollectionCarouselItem(id4, collectionId, collectionGroupsPageSize, collectionItemsPerGroupPageSize, isFnFVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsCollectionCarouselItem)) {
            return false;
        }
        FlightsCollectionCarouselItem flightsCollectionCarouselItem = (FlightsCollectionCarouselItem) other;
        return Intrinsics.m123810e(this.id, flightsCollectionCarouselItem.id) && Intrinsics.m123810e(this.collectionId, flightsCollectionCarouselItem.collectionId) && this.collectionGroupsPageSize == flightsCollectionCarouselItem.collectionGroupsPageSize && this.collectionItemsPerGroupPageSize == flightsCollectionCarouselItem.collectionItemsPerGroupPageSize && this.isFnFVersion == flightsCollectionCarouselItem.isFnFVersion;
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

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public String getId() {
        return this.id;
    }

    public int hashCode() {
        return (((((((this.id.hashCode() * 31) + this.collectionId.hashCode()) * 31) + Integer.hashCode(this.collectionGroupsPageSize)) * 31) + Integer.hashCode(this.collectionItemsPerGroupPageSize)) * 31) + Boolean.hashCode(this.isFnFVersion);
    }

    public final boolean isFnFVersion() {
        return this.isFnFVersion;
    }

    @NotNull
    public String toString() {
        return "FlightsCollectionCarouselItem(id=" + this.id + ", collectionId=" + this.collectionId + ", collectionGroupsPageSize=" + this.collectionGroupsPageSize + ", collectionItemsPerGroupPageSize=" + this.collectionItemsPerGroupPageSize + ", isFnFVersion=" + this.isFnFVersion + ")";
    }

    public /* synthetic */ FlightsCollectionCarouselItem(String str, String str2, int i14, int i15, boolean z14, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this((i16 & 1) != 0 ? UIListItemIds.FLIGHTS_COLLECTION_CAROUSEL : str, str2, i14, i15, (i16 & 16) != 0 ? false : z14);
    }
}
