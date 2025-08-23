package com.expedia.productsearchresults.dagger;

import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.dagger.LineOfBusinessKey;
import com.expedia.keyComponents.KeyComponentsProvider;
import com.expedia.productsearchresults.keyComponents.CarsSearchResultsKeyComponents;
import com.expedia.productsearchresults.keyComponents.LodgingSearchResultsKeyComponents;
import com.expedia.productsearchresults.keyComponents.SearchResultsKeyComponentsProvider;
import com.expedia.productsearchresults.keyComponents.SearchResultsLoBKeyComponents;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchResultsKeyComponentsModule.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H'J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH'J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH'¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/productsearchresults/dagger/SearchResultsKeyComponentsModule;", "", "<init>", "()V", "bindCarsSearchFormsKeyComponents", "Lcom/expedia/productsearchresults/keyComponents/SearchResultsLoBKeyComponents;", "carSearchFormsKeyComponents", "Lcom/expedia/productsearchresults/keyComponents/CarsSearchResultsKeyComponents;", "bindLodgingSearchResultsKeyComponents", "lodgingSearchResultsKeyComponents", "Lcom/expedia/productsearchresults/keyComponents/LodgingSearchResultsKeyComponents;", "bindSearchResultsKeyComponentsProvider", "Lcom/expedia/keyComponents/KeyComponentsProvider;", "searchFormsKeyComponentsProvider", "Lcom/expedia/productsearchresults/keyComponents/SearchResultsKeyComponentsProvider;", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public abstract class SearchResultsKeyComponentsModule {
    public static final int $stable = 0;

    @LineOfBusinessKey(LineOfBusiness.CARS)
    @NotNull
    public abstract SearchResultsLoBKeyComponents bindCarsSearchFormsKeyComponents(@NotNull CarsSearchResultsKeyComponents carSearchFormsKeyComponents);

    @LineOfBusinessKey(LineOfBusiness.HOTELS)
    @NotNull
    public abstract SearchResultsLoBKeyComponents bindLodgingSearchResultsKeyComponents(@NotNull LodgingSearchResultsKeyComponents lodgingSearchResultsKeyComponents);

    @NotNull
    public abstract KeyComponentsProvider bindSearchResultsKeyComponentsProvider(@NotNull SearchResultsKeyComponentsProvider searchFormsKeyComponentsProvider);
}
