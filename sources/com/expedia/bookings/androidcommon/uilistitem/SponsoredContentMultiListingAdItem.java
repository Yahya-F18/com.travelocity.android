package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SponsoredContentMultiListingAdItem.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/SponsoredContentMultiListingAdItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "blockViewType", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "getBlockViewType", "()Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class SponsoredContentMultiListingAdItem implements StorefrontItem {
    public static final int $stable = 0;

    @NotNull
    private final BlockViewType blockViewType;

    @NotNull
    private final String id;

    /* JADX WARN: Multi-variable type inference failed */
    public SponsoredContentMultiListingAdItem() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ SponsoredContentMultiListingAdItem copy$default(SponsoredContentMultiListingAdItem sponsoredContentMultiListingAdItem, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sponsoredContentMultiListingAdItem.id;
        }
        return sponsoredContentMultiListingAdItem.copy(str);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final SponsoredContentMultiListingAdItem copy(@NotNull String id4) {
        Intrinsics.checkNotNullParameter(id4, "id");
        return new SponsoredContentMultiListingAdItem(id4);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SponsoredContentMultiListingAdItem) && Intrinsics.m123810e(this.id, ((SponsoredContentMultiListingAdItem) other).id);
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public BlockViewType getBlockViewType() {
        return this.blockViewType;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public String getId() {
        return this.id;
    }

    public int hashCode() {
        return this.id.hashCode();
    }

    @NotNull
    public String toString() {
        return "SponsoredContentMultiListingAdItem(id=" + this.id + ")";
    }

    public SponsoredContentMultiListingAdItem(@NotNull String id4) {
        Intrinsics.checkNotNullParameter(id4, "id");
        this.id = id4;
        this.blockViewType = BlockViewType.SPONSORED_CONTENT_MULTI_LISTING_AD;
    }

    public /* synthetic */ SponsoredContentMultiListingAdItem(String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? UIListItemIds.SPONSORED_CONTENT_MULTI_LISTING_AD : str);
    }
}
