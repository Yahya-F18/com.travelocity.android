package com.expedia.hotels.search.thematicsearch;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelThematicSearchCriteriaHandler.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0007\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/hotels/search/thematicsearch/NoOpHotelThematicSearchCriteriaHandler;", "Lcom/expedia/hotels/search/thematicsearch/IHotelThematicSearchCriteriaHandler;", "<init>", "()V", "Lmd0/ge3;", "oldSearchCriteria", "newSearchCriteria", "removeThematicSearchCriteriaWhenNeighborhoodIsChanged", "(Lmd0/ge3;Lmd0/ge3;)Lmd0/ge3;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class NoOpHotelThematicSearchCriteriaHandler implements IHotelThematicSearchCriteriaHandler {
    public static final int $stable = 0;

    @Override // com.expedia.hotels.search.thematicsearch.IHotelThematicSearchCriteriaHandler
    @NotNull
    public ShoppingSearchCriteriaInput removeThematicSearchCriteriaWhenNeighborhoodIsChanged(ShoppingSearchCriteriaInput oldSearchCriteria, @NotNull ShoppingSearchCriteriaInput newSearchCriteria) {
        Intrinsics.checkNotNullParameter(newSearchCriteria, "newSearchCriteria");
        return newSearchCriteria;
    }
}
