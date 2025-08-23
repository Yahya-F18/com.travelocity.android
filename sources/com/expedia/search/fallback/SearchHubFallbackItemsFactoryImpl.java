package com.expedia.search.fallback;

import com.expedia.bookings.data.sdui.search.SDUISearchFormElement;
import com.expedia.search.SearchFormLOB;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchHubFallbackItemsFactory.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/search/fallback/SearchHubFallbackItemsFactoryImpl;", "Lcom/expedia/search/fallback/SearchHubFallbackItemsFactory;", "dateFieldFactory", "Lcom/expedia/search/fallback/SearchHubFallbackDateFieldFactory;", "destinationFieldFactory", "Lcom/expedia/search/fallback/SearchHubFallbackDestinationFieldFactory;", "travelersFieldFactory", "Lcom/expedia/search/fallback/SearchHubFallbackTravelersFieldFactory;", "<init>", "(Lcom/expedia/search/fallback/SearchHubFallbackDateFieldFactory;Lcom/expedia/search/fallback/SearchHubFallbackDestinationFieldFactory;Lcom/expedia/search/fallback/SearchHubFallbackTravelersFieldFactory;)V", "createFallbackItems", "", "Lcom/expedia/bookings/data/sdui/search/SDUISearchFormElement;", "lob", "Lcom/expedia/search/SearchFormLOB;", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class SearchHubFallbackItemsFactoryImpl implements SearchHubFallbackItemsFactory {
    public static final int $stable = 0;

    @NotNull
    private final SearchHubFallbackDateFieldFactory dateFieldFactory;

    @NotNull
    private final SearchHubFallbackDestinationFieldFactory destinationFieldFactory;

    @NotNull
    private final SearchHubFallbackTravelersFieldFactory travelersFieldFactory;

    public SearchHubFallbackItemsFactoryImpl(@NotNull SearchHubFallbackDateFieldFactory dateFieldFactory, @NotNull SearchHubFallbackDestinationFieldFactory destinationFieldFactory, @NotNull SearchHubFallbackTravelersFieldFactory travelersFieldFactory) {
        Intrinsics.checkNotNullParameter(dateFieldFactory, "dateFieldFactory");
        Intrinsics.checkNotNullParameter(destinationFieldFactory, "destinationFieldFactory");
        Intrinsics.checkNotNullParameter(travelersFieldFactory, "travelersFieldFactory");
        this.dateFieldFactory = dateFieldFactory;
        this.destinationFieldFactory = destinationFieldFactory;
        this.travelersFieldFactory = travelersFieldFactory;
    }

    @Override // com.expedia.search.fallback.SearchHubFallbackItemsFactory
    @NotNull
    public List<SDUISearchFormElement> createFallbackItems(@NotNull SearchFormLOB lob) {
        Intrinsics.checkNotNullParameter(lob, "lob");
        return C41063f.m123530q(this.destinationFieldFactory.createDestinationField(lob), this.dateFieldFactory.createDateField(lob), this.travelersFieldFactory.createTravelerField(lob));
    }
}
