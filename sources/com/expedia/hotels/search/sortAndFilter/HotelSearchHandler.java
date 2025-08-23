package com.expedia.hotels.search.sortAndFilter;

import com.expedia.bookings.androidcommon.filters.viewmodel.ShoppingRangeFilterValue;
import com.expedia.bookings.androidcommon.filters.viewmodel.ShoppingSortAndFilterValue;
import com.expedia.hotels.utils.HotelSortAndFilterManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.RangeValueInput;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingSortAndFilters;
import xs3.C83961b;

/* compiled from: HotelSearchHandler.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0011\u001a\u00020\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\f¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\"\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/hotels/search/sortAndFilter/HotelSearchHandler;", "", "Lcom/expedia/hotels/utils/HotelSortAndFilterManager;", "sortAndFilterManager", "<init>", "(Lcom/expedia/hotels/utils/HotelSortAndFilterManager;)V", "Lzj/cb;", "getUniversalSortAndFilterData", "()Lzj/cb;", "Lmd0/ge3;", "getSortAndFilterSearchCriteria", "()Lmd0/ge3;", "", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/ShoppingSortAndFilterValue;", "valueOptions", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/ShoppingRangeFilterValue;", "rangeOptions", "getShoppingSearchCriteriaInput", "(Ljava/util/List;Ljava/util/List;)Lmd0/ge3;", "Lcom/expedia/hotels/utils/HotelSortAndFilterManager;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "setCompositeDisposable", "(Lxs3/b;)V", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HotelSearchHandler {
    public static final int $stable = 8;
    public C83961b compositeDisposable;

    @NotNull
    private final HotelSortAndFilterManager sortAndFilterManager;

    public HotelSearchHandler(@NotNull HotelSortAndFilterManager sortAndFilterManager) {
        Intrinsics.checkNotNullParameter(sortAndFilterManager, "sortAndFilterManager");
        this.sortAndFilterManager = sortAndFilterManager;
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        C83961b c83961b = this.compositeDisposable;
        if (c83961b != null) {
            return c83961b;
        }
        Intrinsics.m123828w("compositeDisposable");
        return null;
    }

    @NotNull
    public final ShoppingSearchCriteriaInput getShoppingSearchCriteriaInput(@NotNull List<ShoppingSortAndFilterValue> valueOptions, @NotNull List<ShoppingRangeFilterValue> rangeOptions) {
        Intrinsics.checkNotNullParameter(valueOptions, "valueOptions");
        Intrinsics.checkNotNullParameter(rangeOptions, "rangeOptions");
        List<ShoppingSortAndFilterValue> list = valueOptions;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (ShoppingSortAndFilterValue shoppingSortAndFilterValue : list) {
            arrayList.add(new SelectedValueInput(shoppingSortAndFilterValue.getId(), shoppingSortAndFilterValue.getValue()));
        }
        List<ShoppingRangeFilterValue> list2 = rangeOptions;
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
        for (ShoppingRangeFilterValue shoppingRangeFilterValue : list2) {
            arrayList2.add(new RangeValueInput(shoppingRangeFilterValue.getId(), shoppingRangeFilterValue.getOption().getRangeValue().m101694f(), shoppingRangeFilterValue.getOption().getRangeValue().m101695g()));
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new ShoppingSearchCriteriaInput(null, null, null, companion.m146519c(arrayList2), companion.m146519c(arrayList), 7, null);
    }

    public final ShoppingSearchCriteriaInput getSortAndFilterSearchCriteria() {
        return this.sortAndFilterManager.sortAndFilterData().getCriteriaInput();
    }

    public final ShoppingSortAndFilters getUniversalSortAndFilterData() {
        return this.sortAndFilterManager.sortAndFilterData().getSortAndFilter();
    }

    public final void setCompositeDisposable(@NotNull C83961b c83961b) {
        Intrinsics.checkNotNullParameter(c83961b, "<set-?>");
        this.compositeDisposable = c83961b;
    }
}
