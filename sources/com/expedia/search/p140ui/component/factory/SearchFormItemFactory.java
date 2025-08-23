package com.expedia.search.p140ui.component.factory;

import com.expedia.bookings.androidcommon.travelerselector.datamodels.TravelerSelectionInfo;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.sdui.search.SDUISearchFormElement;
import j23.AbstractC36062d;
import java.util.List;
import kotlin.Metadata;
import kotlin.ranges.LongRange;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchFormItemFactory.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001JM\u0010\u000e\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/search/ui/component/factory/SearchFormItemFactory;", "", "", "Lcom/expedia/bookings/data/sdui/search/SDUISearchFormElement;", "elements", "Lkotlin/ranges/LongRange;", "selectedDates", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectionInfo;", "travelers", "Lcom/expedia/bookings/data/SuggestionV4;", "destination", "", "submitButtonClicked", "Lj23/d;", "createEGCItems", "(Ljava/util/List;Lkotlin/ranges/LongRange;Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectionInfo;Lcom/expedia/bookings/data/SuggestionV4;Z)Ljava/util/List;", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface SearchFormItemFactory {
    @NotNull
    List<AbstractC36062d<?>> createEGCItems(@NotNull List<? extends SDUISearchFormElement> elements, LongRange selectedDates, TravelerSelectionInfo travelers, SuggestionV4 destination, boolean submitButtonClicked);
}
