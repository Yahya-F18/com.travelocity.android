package com.expedia.hotels.searchresults.widget;

import com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.hotels.search.suggestion.HotelSuggestionAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelMapSuggestionAdapter.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/widget/HotelMapSuggestionAdapter;", "Lcom/expedia/hotels/search/suggestion/HotelSuggestionAdapter;", "viewModel", "Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapterViewModel;", "<init>", "(Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapterViewModel;)V", "setDetailMapSelectedSearches", "", "detailSelectedSearches", "", "Lcom/expedia/bookings/data/SuggestionV4;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelMapSuggestionAdapter extends HotelSuggestionAdapter {
    public static final int $stable = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelMapSuggestionAdapter(@NotNull BaseSuggestionAdapterViewModel viewModel) {
        super(viewModel);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
    }

    public final void setDetailMapSelectedSearches(@NotNull List<? extends SuggestionV4> detailSelectedSearches) {
        Intrinsics.checkNotNullParameter(detailSelectedSearches, "detailSelectedSearches");
        getViewModel().setDetailMapSelectedSearches(detailSelectedSearches);
    }
}
