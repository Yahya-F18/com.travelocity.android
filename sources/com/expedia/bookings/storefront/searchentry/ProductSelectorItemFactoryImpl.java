package com.expedia.bookings.storefront.searchentry;

import com.expedia.bookings.androidcommon.uilistitem.SearchEntryLobItem;
import com.expedia.search.utils.SearchFormHelper;
import com.expedia.search.utils.SearchToolsLogger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductSelectorItemFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/storefront/searchentry/ProductSelectorItemFactoryImpl;", "Lcom/expedia/bookings/storefront/searchentry/ProductSelectorItemFactory;", "logger", "Lcom/expedia/search/utils/SearchToolsLogger;", "searchFormHelper", "Lcom/expedia/search/utils/SearchFormHelper;", "<init>", "(Lcom/expedia/search/utils/SearchToolsLogger;Lcom/expedia/search/utils/SearchFormHelper;)V", "create", "Lcom/expedia/bookings/androidcommon/uilistitem/SearchEntryLobItem;", "isLastActivitySignalWarm", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ProductSelectorItemFactoryImpl implements ProductSelectorItemFactory {
    public static final int $stable = SearchFormHelper.$stable | SearchToolsLogger.$stable;

    @NotNull
    private final SearchToolsLogger logger;

    @NotNull
    private final SearchFormHelper searchFormHelper;

    public ProductSelectorItemFactoryImpl(@NotNull SearchToolsLogger logger, @NotNull SearchFormHelper searchFormHelper) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(searchFormHelper, "searchFormHelper");
        this.logger = logger;
        this.searchFormHelper = searchFormHelper;
    }

    @Override // com.expedia.bookings.storefront.searchentry.ProductSelectorItemFactory
    @NotNull
    public SearchEntryLobItem create(boolean isLastActivitySignalWarm) {
        this.searchFormHelper.setHomeWarmState(isLastActivitySignalWarm);
        return new SearchEntryLobItem(null, this.logger, isLastActivitySignalWarm, this.searchFormHelper.isSearchLocationPackagesBFFEnabled(), 1, null);
    }
}
