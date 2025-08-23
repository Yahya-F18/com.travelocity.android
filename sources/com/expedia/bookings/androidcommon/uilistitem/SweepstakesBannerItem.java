package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import com.expedia.bookings.jacoco.NoTestCoverageGenerated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import l12.SweepstakesBannerData;
import org.jetbrains.annotations.NotNull;

/* compiled from: SweepstakesBannerItem.kt */
@NoTestCoverageGenerated
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001a\u0010\u001c\u001a\u00020\u001b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/SweepstakesBannerItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "", "id", "Ll12/c;", "bannerData", "<init>", "(Ljava/lang/String;Ll12/c;)V", "component1", "()Ljava/lang/String;", "component2", "()Ll12/c;", "copy", "(Ljava/lang/String;Ll12/c;)Lcom/expedia/bookings/androidcommon/uilistitem/SweepstakesBannerItem;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "Ll12/c;", "getBannerData", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "blockViewType", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "getBlockViewType", "()Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class SweepstakesBannerItem implements StorefrontItem {
    public static final int $stable = 0;

    @NotNull
    private final SweepstakesBannerData bannerData;

    @NotNull
    private final BlockViewType blockViewType;

    @NotNull
    private final String id;

    public SweepstakesBannerItem(@NotNull String id4, @NotNull SweepstakesBannerData bannerData) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(bannerData, "bannerData");
        this.id = id4;
        this.bannerData = bannerData;
        this.blockViewType = BlockViewType.SWEEPSTAKES_BANNER;
    }

    public static /* synthetic */ SweepstakesBannerItem copy$default(SweepstakesBannerItem sweepstakesBannerItem, String str, SweepstakesBannerData c42732c, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sweepstakesBannerItem.id;
        }
        if ((i14 & 2) != 0) {
            c42732c = sweepstakesBannerItem.bannerData;
        }
        return sweepstakesBannerItem.copy(str, c42732c);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final SweepstakesBannerData getBannerData() {
        return this.bannerData;
    }

    @NotNull
    public final SweepstakesBannerItem copy(@NotNull String id4, @NotNull SweepstakesBannerData bannerData) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(bannerData, "bannerData");
        return new SweepstakesBannerItem(id4, bannerData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SweepstakesBannerItem)) {
            return false;
        }
        SweepstakesBannerItem sweepstakesBannerItem = (SweepstakesBannerItem) other;
        return Intrinsics.m123810e(this.id, sweepstakesBannerItem.id) && Intrinsics.m123810e(this.bannerData, sweepstakesBannerItem.bannerData);
    }

    @NotNull
    public final SweepstakesBannerData getBannerData() {
        return this.bannerData;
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
        return (this.id.hashCode() * 31) + this.bannerData.hashCode();
    }

    @NotNull
    public String toString() {
        return "SweepstakesBannerItem(id=" + this.id + ", bannerData=" + this.bannerData + ")";
    }

    public /* synthetic */ SweepstakesBannerItem(String str, SweepstakesBannerData c42732c, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? UIListItemIds.SWEEPSTAKES_BANNER : str, c42732c);
    }
}
