package com.expedia.search.recentsearches;

import com.expedia.search.p140ui.startsearch.StartSearchPresenter;
import com.expedia.search.p140ui.startsearch.StartSearchPresenterImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecentSearchesModule.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\bH'J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u000bH'J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u000eH'J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u0011H'¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/search/recentsearches/RecentSearchesModule;", "", "bindsRecentSearchItemFactory", "Lcom/expedia/search/recentsearches/RecentSearchItemFactory;", "impl", "Lcom/expedia/search/recentsearches/RecentSearchItemFactoryImpl;", "bindsRecentSearchSubsectionFactory", "Lcom/expedia/search/recentsearches/RecentSearchSubsectionFactory;", "Lcom/expedia/search/recentsearches/RecentSearchSubsectionFactoryImpl;", "bindsRecentSearchEmptyStateFactory", "Lcom/expedia/search/recentsearches/RecentSearchEmptyStateItemFactory;", "Lcom/expedia/search/recentsearches/RecentSearchEmptyStateItemFactoryImpl;", "bindsRecentSearchViewStateFactory", "Lcom/expedia/search/recentsearches/RecentSearchViewStateFactory;", "Lcom/expedia/search/recentsearches/RecentSearchViewStateFactoryImpl;", "bindsStatSearchPresenter", "Lcom/expedia/search/ui/startsearch/StartSearchPresenter;", "Lcom/expedia/search/ui/startsearch/StartSearchPresenterImpl;", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface RecentSearchesModule {
    @NotNull
    RecentSearchEmptyStateItemFactory bindsRecentSearchEmptyStateFactory(@NotNull RecentSearchEmptyStateItemFactoryImpl impl);

    @NotNull
    RecentSearchItemFactory bindsRecentSearchItemFactory(@NotNull RecentSearchItemFactoryImpl impl);

    @NotNull
    RecentSearchSubsectionFactory bindsRecentSearchSubsectionFactory(@NotNull RecentSearchSubsectionFactoryImpl impl);

    @NotNull
    RecentSearchViewStateFactory bindsRecentSearchViewStateFactory(@NotNull RecentSearchViewStateFactoryImpl impl);

    @NotNull
    StartSearchPresenter bindsStatSearchPresenter(@NotNull StartSearchPresenterImpl impl);
}
