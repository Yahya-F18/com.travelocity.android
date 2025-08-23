package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MarqueeItem.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/MarqueeItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "marqueeQueryParams", "Lcom/expedia/bookings/androidcommon/uilistitem/MarqueeQueryParams;", "id", "", "shouldLazyLoadMarqueeAdView", "", "isWebViewActionFeatureGateEnabled", "isVideoPlacement", "<init>", "(Lcom/expedia/bookings/androidcommon/uilistitem/MarqueeQueryParams;Ljava/lang/String;ZZZ)V", "getMarqueeQueryParams", "()Lcom/expedia/bookings/androidcommon/uilistitem/MarqueeQueryParams;", "getId", "()Ljava/lang/String;", "getShouldLazyLoadMarqueeAdView", "()Z", "blockViewType", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "getBlockViewType", "()Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class MarqueeItem implements StorefrontItem {
    public static final int $stable = 0;

    @NotNull
    private final BlockViewType blockViewType;

    @NotNull
    private final String id;
    private final boolean isVideoPlacement;
    private final boolean isWebViewActionFeatureGateEnabled;

    @NotNull
    private final MarqueeQueryParams marqueeQueryParams;
    private final boolean shouldLazyLoadMarqueeAdView;

    public MarqueeItem(@NotNull MarqueeQueryParams marqueeQueryParams, @NotNull String id4, boolean z14, boolean z15, boolean z16) {
        Intrinsics.checkNotNullParameter(marqueeQueryParams, "marqueeQueryParams");
        Intrinsics.checkNotNullParameter(id4, "id");
        this.marqueeQueryParams = marqueeQueryParams;
        this.id = id4;
        this.shouldLazyLoadMarqueeAdView = z14;
        this.isWebViewActionFeatureGateEnabled = z15;
        this.isVideoPlacement = z16;
        this.blockViewType = BlockViewType.MARQUEE_CARD;
    }

    public static /* synthetic */ MarqueeItem copy$default(MarqueeItem marqueeItem, MarqueeQueryParams marqueeQueryParams, String str, boolean z14, boolean z15, boolean z16, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            marqueeQueryParams = marqueeItem.marqueeQueryParams;
        }
        if ((i14 & 2) != 0) {
            str = marqueeItem.id;
        }
        if ((i14 & 4) != 0) {
            z14 = marqueeItem.shouldLazyLoadMarqueeAdView;
        }
        if ((i14 & 8) != 0) {
            z15 = marqueeItem.isWebViewActionFeatureGateEnabled;
        }
        if ((i14 & 16) != 0) {
            z16 = marqueeItem.isVideoPlacement;
        }
        boolean z17 = z16;
        boolean z18 = z14;
        return marqueeItem.copy(marqueeQueryParams, str, z18, z15, z17);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final MarqueeQueryParams getMarqueeQueryParams() {
        return this.marqueeQueryParams;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getShouldLazyLoadMarqueeAdView() {
        return this.shouldLazyLoadMarqueeAdView;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getIsWebViewActionFeatureGateEnabled() {
        return this.isWebViewActionFeatureGateEnabled;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getIsVideoPlacement() {
        return this.isVideoPlacement;
    }

    @NotNull
    public final MarqueeItem copy(@NotNull MarqueeQueryParams marqueeQueryParams, @NotNull String id4, boolean shouldLazyLoadMarqueeAdView, boolean isWebViewActionFeatureGateEnabled, boolean isVideoPlacement) {
        Intrinsics.checkNotNullParameter(marqueeQueryParams, "marqueeQueryParams");
        Intrinsics.checkNotNullParameter(id4, "id");
        return new MarqueeItem(marqueeQueryParams, id4, shouldLazyLoadMarqueeAdView, isWebViewActionFeatureGateEnabled, isVideoPlacement);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MarqueeItem)) {
            return false;
        }
        MarqueeItem marqueeItem = (MarqueeItem) other;
        return Intrinsics.m123810e(this.marqueeQueryParams, marqueeItem.marqueeQueryParams) && Intrinsics.m123810e(this.id, marqueeItem.id) && this.shouldLazyLoadMarqueeAdView == marqueeItem.shouldLazyLoadMarqueeAdView && this.isWebViewActionFeatureGateEnabled == marqueeItem.isWebViewActionFeatureGateEnabled && this.isVideoPlacement == marqueeItem.isVideoPlacement;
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

    @NotNull
    public final MarqueeQueryParams getMarqueeQueryParams() {
        return this.marqueeQueryParams;
    }

    public final boolean getShouldLazyLoadMarqueeAdView() {
        return this.shouldLazyLoadMarqueeAdView;
    }

    public int hashCode() {
        return (((((((this.marqueeQueryParams.hashCode() * 31) + this.id.hashCode()) * 31) + Boolean.hashCode(this.shouldLazyLoadMarqueeAdView)) * 31) + Boolean.hashCode(this.isWebViewActionFeatureGateEnabled)) * 31) + Boolean.hashCode(this.isVideoPlacement);
    }

    public final boolean isVideoPlacement() {
        return this.isVideoPlacement;
    }

    public final boolean isWebViewActionFeatureGateEnabled() {
        return this.isWebViewActionFeatureGateEnabled;
    }

    @NotNull
    public String toString() {
        return "MarqueeItem(marqueeQueryParams=" + this.marqueeQueryParams + ", id=" + this.id + ", shouldLazyLoadMarqueeAdView=" + this.shouldLazyLoadMarqueeAdView + ", isWebViewActionFeatureGateEnabled=" + this.isWebViewActionFeatureGateEnabled + ", isVideoPlacement=" + this.isVideoPlacement + ")";
    }

    public /* synthetic */ MarqueeItem(MarqueeQueryParams marqueeQueryParams, String str, boolean z14, boolean z15, boolean z16, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(marqueeQueryParams, str, (i14 & 4) != 0 ? false : z14, (i14 & 8) != 0 ? false : z15, (i14 & 16) != 0 ? false : z16);
    }
}
