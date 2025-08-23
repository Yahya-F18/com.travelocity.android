package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import fo.DiscoveryRecommendationsModuleQuery;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;

/* compiled from: LxActivityRecommendationsItem.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000f\u0010\fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u001a\u0010\u001d\u001a\u00020\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/LxActivityRecommendationsItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "Luz2/d;", "Lfo/d$b;", "result", "", "id", "<init>", "(Luz2/d;Ljava/lang/String;)V", "component1", "()Luz2/d;", "component2", "()Ljava/lang/String;", "copy", "(Luz2/d;Ljava/lang/String;)Lcom/expedia/bookings/androidcommon/uilistitem/LxActivityRecommendationsItem;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Luz2/d;", "getResult", "Ljava/lang/String;", "getId", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "blockViewType", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "getBlockViewType", "()Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class LxActivityRecommendationsItem implements StorefrontItem {
    public static final int $stable = 0;

    @NotNull
    private final BlockViewType blockViewType;

    @NotNull
    private final String id;

    @NotNull
    private final AbstractC76863d<DiscoveryRecommendationsModuleQuery.Data> result;

    /* JADX WARN: Multi-variable type inference failed */
    public LxActivityRecommendationsItem() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LxActivityRecommendationsItem copy$default(LxActivityRecommendationsItem lxActivityRecommendationsItem, AbstractC76863d abstractC76863d, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            abstractC76863d = lxActivityRecommendationsItem.result;
        }
        if ((i14 & 2) != 0) {
            str = lxActivityRecommendationsItem.id;
        }
        return lxActivityRecommendationsItem.copy(abstractC76863d, str);
    }

    @NotNull
    public final AbstractC76863d<DiscoveryRecommendationsModuleQuery.Data> component1() {
        return this.result;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final LxActivityRecommendationsItem copy(@NotNull AbstractC76863d<DiscoveryRecommendationsModuleQuery.Data> result, @NotNull String id4) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(id4, "id");
        return new LxActivityRecommendationsItem(result, id4);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LxActivityRecommendationsItem)) {
            return false;
        }
        LxActivityRecommendationsItem lxActivityRecommendationsItem = (LxActivityRecommendationsItem) other;
        return Intrinsics.m123810e(this.result, lxActivityRecommendationsItem.result) && Intrinsics.m123810e(this.id, lxActivityRecommendationsItem.id);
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
    public final AbstractC76863d<DiscoveryRecommendationsModuleQuery.Data> getResult() {
        return this.result;
    }

    public int hashCode() {
        return (this.result.hashCode() * 31) + this.id.hashCode();
    }

    @NotNull
    public String toString() {
        return "LxActivityRecommendationsItem(result=" + this.result + ", id=" + this.id + ")";
    }

    public LxActivityRecommendationsItem(@NotNull AbstractC76863d<DiscoveryRecommendationsModuleQuery.Data> result, @NotNull String id4) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(id4, "id");
        this.result = result;
        this.id = id4;
        this.blockViewType = BlockViewType.LX_ACTIVITY_RECOMMENDATION;
    }

    public /* synthetic */ LxActivityRecommendationsItem(AbstractC76863d abstractC76863d, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new AbstractC76863d.Loading(null, null, 2, null) : abstractC76863d, (i14 & 2) != 0 ? UIListItemIds.LX_ACTIVITY_RECOMMENDATION : str);
    }
}
