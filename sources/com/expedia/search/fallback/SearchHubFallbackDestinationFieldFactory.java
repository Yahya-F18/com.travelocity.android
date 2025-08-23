package com.expedia.search.fallback;

import com.expedia.bookings.data.sdui.search.SDUISearchFormInputField;
import com.expedia.search.SearchFormLOB;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchHubFallbackDestinationFieldFactory.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/search/fallback/SearchHubFallbackDestinationFieldFactory;", "", "createDestinationField", "Lcom/expedia/bookings/data/sdui/search/SDUISearchFormInputField;", "lob", "Lcom/expedia/search/SearchFormLOB;", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface SearchHubFallbackDestinationFieldFactory {
    @NotNull
    SDUISearchFormInputField createDestinationField(@NotNull SearchFormLOB lob);
}
