package com.expedia.p125lx.infosite.reviews.filter;

import com.expedia.bookings.data.p075lx.LXReviewsSortAndFilter;
import com.expedia.bookings.data.p075lx.LXReviewsSortOption;
import com.expedia.cars.utils.ReqResponseLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: LXReviewsFilterMapper.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R4\u0010\u0017\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\n \u0016*\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t0\t0\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001b\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001c\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010\u001e¨\u0006 "}, m122960d2 = {"Lcom/expedia/lx/infosite/reviews/filter/LXReviewsFilterMapperImpl;", "Lcom/expedia/lx/infosite/reviews/filter/LXReviewsFilterMapper;", "<init>", "()V", "Lcom/expedia/bookings/data/lx/LXReviewsSortAndFilter;", "data", "", "setFilterResponse", "(Lcom/expedia/bookings/data/lx/LXReviewsSortAndFilter;)V", "", "Lcom/expedia/lx/infosite/reviews/filter/LXReviewOptionValue;", "filters", "setNewFiltersApplied", "(Ljava/util/List;)V", "getFilters", "()Lcom/expedia/bookings/data/lx/LXReviewsSortAndFilter;", "getNewFiltersApplied", "()Ljava/util/List;", "", "areNewFiltersApplied", "()Z", "Lvt3/b;", "kotlin.jvm.PlatformType", "makeFiltersCall", "Lvt3/b;", "getMakeFiltersCall", "()Lvt3/b;", ReqResponseLog.KEY_RESPONSE, "Lcom/expedia/bookings/data/lx/LXReviewsSortAndFilter;", "filtersAppliedToSearch", "Ljava/util/List;", "newFiltersApplied", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class LXReviewsFilterMapperImpl implements LXReviewsFilterMapper {
    public static final int $stable = 8;
    private List<LXReviewOptionValue> filtersAppliedToSearch;

    @NotNull
    private final C78332b<List<LXReviewOptionValue>> makeFiltersCall;
    private List<LXReviewOptionValue> newFiltersApplied;
    private LXReviewsSortAndFilter response;

    public LXReviewsFilterMapperImpl() {
        C78332b<List<LXReviewOptionValue>> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.makeFiltersCall = c78332bM246056c;
    }

    @Override // com.expedia.p125lx.infosite.reviews.filter.LXReviewsFilterMapper
    public boolean areNewFiltersApplied() {
        List<LXReviewOptionValue> list = this.newFiltersApplied;
        if (list == null) {
            Intrinsics.m123828w("newFiltersApplied");
            list = null;
        }
        int size = list.size();
        List<LXReviewOptionValue> list2 = this.filtersAppliedToSearch;
        if (list2 == null) {
            Intrinsics.m123828w("filtersAppliedToSearch");
            list2 = null;
        }
        if (size != list2.size()) {
            return true;
        }
        List<LXReviewOptionValue> list3 = this.newFiltersApplied;
        if (list3 == null) {
            Intrinsics.m123828w("newFiltersApplied");
            list3 = null;
        }
        List<LXReviewOptionValue> list4 = list3;
        if ((list4 instanceof Collection) && list4.isEmpty()) {
            return false;
        }
        for (LXReviewOptionValue lXReviewOptionValue : list4) {
            List<LXReviewOptionValue> list5 = this.filtersAppliedToSearch;
            if (list5 == null) {
                Intrinsics.m123828w("filtersAppliedToSearch");
                list5 = null;
            }
            if (!list5.contains(lXReviewOptionValue)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.expedia.p125lx.infosite.reviews.filter.LXReviewsFilterMapper
    @NotNull
    public LXReviewsSortAndFilter getFilters() {
        LXReviewsSortAndFilter lXReviewsSortAndFilter = this.response;
        if (lXReviewsSortAndFilter != null) {
            return lXReviewsSortAndFilter;
        }
        Intrinsics.m123828w(ReqResponseLog.KEY_RESPONSE);
        return null;
    }

    @Override // com.expedia.p125lx.infosite.reviews.filter.LXReviewsFilterMapper
    @NotNull
    public C78332b<List<LXReviewOptionValue>> getMakeFiltersCall() {
        return this.makeFiltersCall;
    }

    @Override // com.expedia.p125lx.infosite.reviews.filter.LXReviewsFilterMapper
    @NotNull
    public List<LXReviewOptionValue> getNewFiltersApplied() {
        List<LXReviewOptionValue> list = this.newFiltersApplied;
        if (list != null) {
            return list;
        }
        Intrinsics.m123828w("newFiltersApplied");
        return null;
    }

    @Override // com.expedia.p125lx.infosite.reviews.filter.LXReviewsFilterMapper
    public void setFilterResponse(@NotNull LXReviewsSortAndFilter data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.response = data;
        List<LXReviewsSortOption> options = data.getOptions();
        ArrayList<LXReviewsSortOption> arrayList = new ArrayList();
        for (Object obj : options) {
            if (((LXReviewsSortOption) obj).getSelected()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        for (LXReviewsSortOption lXReviewsSortOption : arrayList) {
            arrayList2.add(new LXReviewOptionValue(lXReviewsSortOption.getSelectionId(), lXReviewsSortOption.getSelectionValue(), lXReviewsSortOption.getAnalytics()));
        }
        this.filtersAppliedToSearch = arrayList2;
    }

    @Override // com.expedia.p125lx.infosite.reviews.filter.LXReviewsFilterMapper
    public void setNewFiltersApplied(@NotNull List<LXReviewOptionValue> filters) {
        Intrinsics.checkNotNullParameter(filters, "filters");
        this.newFiltersApplied = filters;
    }
}
