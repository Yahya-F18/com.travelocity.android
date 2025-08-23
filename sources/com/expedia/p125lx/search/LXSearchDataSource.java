package com.expedia.p125lx.search;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: LXSearchDataSource.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H&J\n\u0010\b\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\t\u001a\u00020\u0003H&¨\u0006\n"}, m122960d2 = {"Lcom/expedia/lx/search/LXSearchDataSource;", "", "saveSearchData", "", "lxSearchData", "Lcom/expedia/lx/search/LXSearchData;", "currentDate", "Lorg/joda/time/LocalDate;", "getSearchData", "clearSearchData", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface LXSearchDataSource {

    /* compiled from: LXSearchDataSource.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void saveSearchData$default(LXSearchDataSource lXSearchDataSource, LXSearchData lXSearchData, LocalDate localDate, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: saveSearchData");
            }
            if ((i14 & 2) != 0) {
                localDate = LocalDate.now();
            }
            lXSearchDataSource.saveSearchData(lXSearchData, localDate);
        }
    }

    void clearSearchData();

    LXSearchData getSearchData();

    void saveSearchData(@NotNull LXSearchData lxSearchData, @NotNull LocalDate currentDate);
}
