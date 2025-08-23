package com.expedia.p125lx.infosite.reviews.filter;

import com.expedia.bookings.data.p075lx.LXReviewsSortAndFilter;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: LXReviewsFilterMapper.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012R \u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/lx/infosite/reviews/filter/LXReviewsFilterMapper;", "", "Lcom/expedia/bookings/data/lx/LXReviewsSortAndFilter;", "data", "", "setFilterResponse", "(Lcom/expedia/bookings/data/lx/LXReviewsSortAndFilter;)V", "", "Lcom/expedia/lx/infosite/reviews/filter/LXReviewOptionValue;", "filters", "setNewFiltersApplied", "(Ljava/util/List;)V", "getFilters", "()Lcom/expedia/bookings/data/lx/LXReviewsSortAndFilter;", "getNewFiltersApplied", "()Ljava/util/List;", "", "areNewFiltersApplied", "()Z", "Lvt3/b;", "getMakeFiltersCall", "()Lvt3/b;", "makeFiltersCall", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface LXReviewsFilterMapper {
    boolean areNewFiltersApplied();

    @NotNull
    LXReviewsSortAndFilter getFilters();

    @NotNull
    C78332b<List<LXReviewOptionValue>> getMakeFiltersCall();

    @NotNull
    List<LXReviewOptionValue> getNewFiltersApplied();

    void setFilterResponse(@NotNull LXReviewsSortAndFilter data);

    void setNewFiltersApplied(@NotNull List<LXReviewOptionValue> filters);
}
