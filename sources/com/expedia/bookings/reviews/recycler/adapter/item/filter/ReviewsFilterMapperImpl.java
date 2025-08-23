package com.expedia.bookings.reviews.recycler.adapter.item.filter;

import com.expedia.bookings.data.hotels.FilterOption;
import com.expedia.bookings.data.hotels.SortAndFilter;
import com.expedia.cars.utils.ReqResponseLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: ReviewsFilterMapper.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R&\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001b¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/reviews/recycler/adapter/item/filter/ReviewsFilterMapperImpl;", "Lcom/expedia/bookings/reviews/recycler/adapter/item/filter/ReviewsFilterMapper;", "<init>", "()V", "Lcom/expedia/bookings/data/hotels/SortAndFilter;", "data", "", "setFilterResponse", "(Lcom/expedia/bookings/data/hotels/SortAndFilter;)V", "", "", "filters", "setNewFiltersApplied", "(Ljava/util/List;)V", "getFilters", "()Lcom/expedia/bookings/data/hotels/SortAndFilter;", "getNewFiltersApplied", "()Ljava/util/List;", "", "areNewFiltersApplied", "()Z", "Lvt3/b;", "makeFiltersCall", "Lvt3/b;", "getMakeFiltersCall", "()Lvt3/b;", "newFiltersApplied", "Ljava/util/List;", ReqResponseLog.KEY_RESPONSE, "Lcom/expedia/bookings/data/hotels/SortAndFilter;", "filtersAppliedToSearch", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes2.dex */
public final class ReviewsFilterMapperImpl implements ReviewsFilterMapper {
    public static final int $stable = 8;
    private List<String> filtersAppliedToSearch;

    @NotNull
    private final C78332b<List<String>> makeFiltersCall;
    private List<String> newFiltersApplied;
    private SortAndFilter response;

    public ReviewsFilterMapperImpl() {
        C78332b<List<String>> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.makeFiltersCall = c78332bM246056c;
    }

    @Override // com.expedia.bookings.reviews.recycler.adapter.item.filter.ReviewsFilterMapper
    public boolean areNewFiltersApplied() {
        List<String> list = this.newFiltersApplied;
        if (list == null) {
            Intrinsics.m123828w("newFiltersApplied");
            list = null;
        }
        int size = list.size();
        List<String> list2 = this.filtersAppliedToSearch;
        if (list2 == null) {
            Intrinsics.m123828w("filtersAppliedToSearch");
            list2 = null;
        }
        if (size != list2.size()) {
            return true;
        }
        List<String> list3 = this.newFiltersApplied;
        if (list3 == null) {
            Intrinsics.m123828w("newFiltersApplied");
            list3 = null;
        }
        List<String> list4 = list3;
        if ((list4 instanceof Collection) && list4.isEmpty()) {
            return false;
        }
        for (String str : list4) {
            List<String> list5 = this.filtersAppliedToSearch;
            if (list5 == null) {
                Intrinsics.m123828w("filtersAppliedToSearch");
                list5 = null;
            }
            if (!list5.contains(str)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.expedia.bookings.reviews.recycler.adapter.item.filter.ReviewsFilterMapper
    /* renamed from: getFilters, reason: from getter */
    public SortAndFilter getResponse() {
        return this.response;
    }

    @Override // com.expedia.bookings.reviews.recycler.adapter.item.filter.ReviewsFilterMapper
    @NotNull
    public C78332b<List<String>> getMakeFiltersCall() {
        return this.makeFiltersCall;
    }

    @Override // com.expedia.bookings.reviews.recycler.adapter.item.filter.ReviewsFilterMapper
    @NotNull
    public List<String> getNewFiltersApplied() {
        List<String> list = this.newFiltersApplied;
        if (list != null) {
            return list;
        }
        Intrinsics.m123828w("newFiltersApplied");
        return null;
    }

    @Override // com.expedia.bookings.reviews.recycler.adapter.item.filter.ReviewsFilterMapper
    public void setFilterResponse(@NotNull SortAndFilter data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.response = data;
        List<FilterOption> options = data.getOptions();
        ArrayList arrayList = new ArrayList();
        for (Object obj : options) {
            if (((FilterOption) obj).isSelected()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String optionValue = ((FilterOption) it.next()).getOptionValue();
            if (optionValue != null) {
                arrayList2.add(optionValue);
            }
        }
        this.filtersAppliedToSearch = arrayList2;
    }

    @Override // com.expedia.bookings.reviews.recycler.adapter.item.filter.ReviewsFilterMapper
    public void setNewFiltersApplied(@NotNull List<String> filters) {
        Intrinsics.checkNotNullParameter(filters, "filters");
        this.newFiltersApplied = filters;
    }
}
