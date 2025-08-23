package com.expedia.search.utils;

import com.expedia.bookings.data.hotels.SearchFormHelperAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchFormHelperAdapterImpl.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/search/utils/SearchFormHelperAdapterImpl;", "Lcom/expedia/bookings/data/hotels/SearchFormHelperAdapter;", "searchFormHelper", "Lcom/expedia/search/utils/SearchFormHelper;", "<init>", "(Lcom/expedia/search/utils/SearchFormHelper;)V", "shouldUseAutoCompletion", "", "isRecentSearchesWithNightsEnabled", "getAvailableFeatures", "", "", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class SearchFormHelperAdapterImpl implements SearchFormHelperAdapter {
    public static final int $stable = 8;

    @NotNull
    private final SearchFormHelper searchFormHelper;

    public SearchFormHelperAdapterImpl(@NotNull SearchFormHelper searchFormHelper) {
        Intrinsics.checkNotNullParameter(searchFormHelper, "searchFormHelper");
        this.searchFormHelper = searchFormHelper;
    }

    @Override // com.expedia.bookings.data.hotels.SearchFormHelperAdapter
    @NotNull
    public List<String> getAvailableFeatures() {
        List<String> listM123533t = C41063f.m123533t("PREFILL_PROPERTY_NAME");
        if (this.searchFormHelper.isFlexDateWithOneMonthDurationEnabled()) {
            listM123533t.add("ADDITIONAL_FLEX_NIGHTS_OPTIONS");
        }
        return listM123533t;
    }

    @Override // com.expedia.bookings.data.hotels.SearchFormHelperAdapter
    public boolean isRecentSearchesWithNightsEnabled() {
        return this.searchFormHelper.isRecentSearchesWithNightsEnabled();
    }

    @Override // com.expedia.bookings.data.hotels.SearchFormHelperAdapter
    public boolean shouldUseAutoCompletion() {
        return this.searchFormHelper.shouldUseAutoCompletion();
    }
}
