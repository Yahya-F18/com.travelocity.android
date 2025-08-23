package com.expedia.hotels.search.suggestion;

import com.expedia.bookings.androidcommon.search.suggestion.BaseSuggestionViewModel;
import com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapter;
import com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel;
import com.expedia.bookings.androidcommon.search.suggestion.adapter.viewtype.SuggestionDataItem;
import com.expedia.bookings.androidcommon.utils.suggestion.SuggestionTrackingData;
import com.expedia.bookings.data.SuggestionV4;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelSuggestionAdapter.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/hotels/search/suggestion/HotelSuggestionAdapter;", "Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapter;", "viewModel", "Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapterViewModel;", "<init>", "(Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapterViewModel;)V", "getSuggestionViewModel", "Lcom/expedia/bookings/androidcommon/search/suggestion/BaseSuggestionViewModel;", "getSuggestionTrackingData", "Lcom/expedia/bookings/androidcommon/utils/suggestion/SuggestionTrackingData;", "suggestion", "Lcom/expedia/bookings/data/SuggestionV4;", "position", "", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public class HotelSuggestionAdapter extends BaseSuggestionAdapter {
    public static final int $stable = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelSuggestionAdapter(@NotNull BaseSuggestionAdapterViewModel viewModel) {
        super(viewModel);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapter
    @NotNull
    public SuggestionTrackingData getSuggestionTrackingData(@NotNull SuggestionV4 suggestion, int position) {
        Intrinsics.checkNotNullParameter(suggestion, "suggestion");
        SuggestionTrackingData suggestionTrackingData = new SuggestionTrackingData();
        suggestionTrackingData.setUserSelectedEssQueryResponse(getViewModel().getIsShowingUserQueryEssResponse());
        suggestionTrackingData.setUserHadEditedQuery(getViewModel().getUserHadInputQuery());
        suggestionTrackingData.setSelectedSuggestionPosition(position);
        suggestionTrackingData.setChild(suggestion.isChild());
        boolean z14 = position >= 0 && position + 1 < getSuggestionItems().size();
        if (!suggestion.isChild() && z14) {
            int i14 = position + 1;
            if (getSuggestionItems().get(i14) instanceof SuggestionDataItem.SuggestionDropDownVariant) {
                SuggestionDataItem suggestionDataItem = getSuggestionItems().get(i14);
                Intrinsics.m123813h(suggestionDataItem, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.search.suggestion.adapter.viewtype.SuggestionDataItem.SuggestionDropDownVariant");
                suggestionTrackingData.setHasChildren(((SuggestionDataItem.SuggestionDropDownVariant) suggestionDataItem).getSuggestion().isChild());
            }
        }
        List<SuggestionDataItem> suggestionItems = getSuggestionItems();
        ArrayList arrayList = new ArrayList();
        for (Object obj : suggestionItems) {
            if (obj instanceof SuggestionDataItem.SuggestionDropDownVariant) {
                arrayList.add(obj);
            }
        }
        suggestionTrackingData.setSuggestionsShownCount(arrayList.size());
        suggestionTrackingData.updateData(suggestion);
        return suggestionTrackingData;
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapter
    @NotNull
    public BaseSuggestionViewModel getSuggestionViewModel() {
        return new HotelSuggestionViewModel(getViewModel().getStringSource());
    }
}
