package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import com.expedia.bookings.androidcommon.uilistitem.StorefrontItem;
import fo.CategoricalRecommendationsModuleQuery;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;

/* compiled from: CategoricalRecommendationsItem.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\f¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/CategoricalRecommendationsItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "", "id", "Luz2/d;", "Lfo/a$e;", "result", "<init>", "(Ljava/lang/String;Luz2/d;)V", "component1", "()Ljava/lang/String;", "component2", "()Luz2/d;", "copy", "(Ljava/lang/String;Luz2/d;)Lcom/expedia/bookings/androidcommon/uilistitem/CategoricalRecommendationsItem;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "Luz2/d;", "getResult", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CategoricalRecommendationsItem implements StorefrontItem {
    public static final int $stable = 0;

    @NotNull
    private final String id;

    @NotNull
    private final AbstractC76863d<CategoricalRecommendationsModuleQuery.Data> result;

    /* JADX WARN: Multi-variable type inference failed */
    public CategoricalRecommendationsItem() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CategoricalRecommendationsItem copy$default(CategoricalRecommendationsItem categoricalRecommendationsItem, String str, AbstractC76863d abstractC76863d, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = categoricalRecommendationsItem.id;
        }
        if ((i14 & 2) != 0) {
            abstractC76863d = categoricalRecommendationsItem.result;
        }
        return categoricalRecommendationsItem.copy(str, abstractC76863d);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final AbstractC76863d<CategoricalRecommendationsModuleQuery.Data> component2() {
        return this.result;
    }

    @NotNull
    public final CategoricalRecommendationsItem copy(@NotNull String id4, @NotNull AbstractC76863d<CategoricalRecommendationsModuleQuery.Data> result) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(result, "result");
        return new CategoricalRecommendationsItem(id4, result);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CategoricalRecommendationsItem)) {
            return false;
        }
        CategoricalRecommendationsItem categoricalRecommendationsItem = (CategoricalRecommendationsItem) other;
        return Intrinsics.m123810e(this.id, categoricalRecommendationsItem.id) && Intrinsics.m123810e(this.result, categoricalRecommendationsItem.result);
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    public BlockViewType getBlockViewType() {
        return StorefrontItem.DefaultImpls.getBlockViewType(this);
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public String getId() {
        return this.id;
    }

    @NotNull
    public final AbstractC76863d<CategoricalRecommendationsModuleQuery.Data> getResult() {
        return this.result;
    }

    public int hashCode() {
        return (this.id.hashCode() * 31) + this.result.hashCode();
    }

    @NotNull
    public String toString() {
        return "CategoricalRecommendationsItem(id=" + this.id + ", result=" + this.result + ")";
    }

    public CategoricalRecommendationsItem(@NotNull String id4, @NotNull AbstractC76863d<CategoricalRecommendationsModuleQuery.Data> result) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(result, "result");
        this.id = id4;
        this.result = result;
    }

    public /* synthetic */ CategoricalRecommendationsItem(String str, AbstractC76863d abstractC76863d, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "categorical_recommendations" : str, (i14 & 2) != 0 ? new AbstractC76863d.Loading(null, null, 2, null) : abstractC76863d);
    }
}
