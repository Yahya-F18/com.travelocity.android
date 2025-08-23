package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.filters.activity.FilterActivity;
import com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment;
import com.expedia.bookings.services.ISuggestionV4Services;
import com.expedia.p125lx.dependency.scope.LXScope;
import com.expedia.p125lx.infosite.viewmodel.LXInfositeActivityViewModelProvider;
import com.expedia.p125lx.main.viewmodel.LXActivityViewModel;
import com.expedia.p125lx.search.LXSearchActivityViewModel;
import com.expedia.p125lx.searchresults.viewmodel.LXResultsActivityViewModel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXComponent.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u0012J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u0011H&¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/dagger/LXComponent;", "", "inject", "", "sortAndFilterFragment", "Lcom/expedia/bookings/androidcommon/filters/activity/SortAndFilterFragment;", "filterActivity", "Lcom/expedia/bookings/androidcommon/filters/activity/FilterActivity;", "suggestionsService", "Lcom/expedia/bookings/services/ISuggestionV4Services;", "lxActivityViewModel", "Lcom/expedia/lx/main/viewmodel/LXActivityViewModel;", "lxSearchActivityViewModel", "Lcom/expedia/lx/search/LXSearchActivityViewModel;", "lxResultsActivityViewModel", "Lcom/expedia/lx/searchresults/viewmodel/LXResultsActivityViewModel;", "lxInfositeActivityVMProvider", "Lcom/expedia/lx/infosite/viewmodel/LXInfositeActivityViewModelProvider;", "Factory", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@LXScope
/* loaded from: classes4.dex */
public interface LXComponent {

    /* compiled from: LXComponent.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/bookings/dagger/LXComponent$Factory;", "", "create", "Lcom/expedia/bookings/dagger/LXComponent;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Factory {
        @NotNull
        LXComponent create();
    }

    void inject(@NotNull FilterActivity filterActivity);

    void inject(@NotNull SortAndFilterFragment sortAndFilterFragment);

    @NotNull
    LXActivityViewModel lxActivityViewModel();

    @NotNull
    LXInfositeActivityViewModelProvider lxInfositeActivityVMProvider();

    @NotNull
    LXResultsActivityViewModel lxResultsActivityViewModel();

    @NotNull
    LXSearchActivityViewModel lxSearchActivityViewModel();

    @NotNull
    ISuggestionV4Services suggestionsService();
}
