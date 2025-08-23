package com.expedia.bookings.androidcommon.filters.viewmodel;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingRangeFilterOption;

/* compiled from: FilterSectionViewModel.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/viewmodel/ShoppingRangeFilterValue;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/OptionValue;", "", "id", "Lzj/e6$e;", "option", "<init>", "(Ljava/lang/String;Lzj/e6$e;)V", "component1", "()Ljava/lang/String;", "component2", "()Lzj/e6$e;", "copy", "(Ljava/lang/String;Lzj/e6$e;)Lcom/expedia/bookings/androidcommon/filters/viewmodel/ShoppingRangeFilterValue;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "Lzj/e6$e;", "getOption", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class ShoppingRangeFilterValue implements OptionValue {
    public static final int $stable = 8;

    @NotNull
    private final String id;

    @NotNull
    private final ShoppingRangeFilterOption.Selected option;

    public ShoppingRangeFilterValue(@NotNull String id4, @NotNull ShoppingRangeFilterOption.Selected option) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(option, "option");
        this.id = id4;
        this.option = option;
    }

    public static /* synthetic */ ShoppingRangeFilterValue copy$default(ShoppingRangeFilterValue shoppingRangeFilterValue, String str, ShoppingRangeFilterOption.Selected selected, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = shoppingRangeFilterValue.id;
        }
        if ((i14 & 2) != 0) {
            selected = shoppingRangeFilterValue.option;
        }
        return shoppingRangeFilterValue.copy(str, selected);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final ShoppingRangeFilterOption.Selected getOption() {
        return this.option;
    }

    @NotNull
    public final ShoppingRangeFilterValue copy(@NotNull String id4, @NotNull ShoppingRangeFilterOption.Selected option) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(option, "option");
        return new ShoppingRangeFilterValue(id4, option);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShoppingRangeFilterValue)) {
            return false;
        }
        ShoppingRangeFilterValue shoppingRangeFilterValue = (ShoppingRangeFilterValue) other;
        return Intrinsics.m123810e(this.id, shoppingRangeFilterValue.id) && Intrinsics.m123810e(this.option, shoppingRangeFilterValue.option);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final ShoppingRangeFilterOption.Selected getOption() {
        return this.option;
    }

    public int hashCode() {
        return (this.id.hashCode() * 31) + this.option.hashCode();
    }

    @NotNull
    public String toString() {
        return "ShoppingRangeFilterValue(id=" + this.id + ", option=" + this.option + ")";
    }
}
