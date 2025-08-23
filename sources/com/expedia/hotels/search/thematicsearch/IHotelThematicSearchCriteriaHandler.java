package com.expedia.hotels.search.thematicsearch;

import kotlin.Metadata;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelThematicSearchCriteriaHandler.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J!\u0010\u0005\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/hotels/search/thematicsearch/IHotelThematicSearchCriteriaHandler;", "", "Lmd0/ge3;", "oldSearchCriteria", "newSearchCriteria", "removeThematicSearchCriteriaWhenNeighborhoodIsChanged", "(Lmd0/ge3;Lmd0/ge3;)Lmd0/ge3;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface IHotelThematicSearchCriteriaHandler {
    @NotNull
    ShoppingSearchCriteriaInput removeThematicSearchCriteriaWhenNeighborhoodIsChanged(ShoppingSearchCriteriaInput oldSearchCriteria, @NotNull ShoppingSearchCriteriaInput newSearchCriteria);
}
