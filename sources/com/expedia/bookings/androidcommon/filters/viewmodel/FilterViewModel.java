package com.expedia.bookings.androidcommon.filters.viewmodel;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: FilterViewModel.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004J\u001b\u0010\t\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000b\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\u000b\u0010\nJ\u001b\u0010\f\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\f\u0010\nJ\u001f\u0010\u000e\u001a\u00020\u00022\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u0010\u0010\nR\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R \u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\r0\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0014¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterViewModel;", "", "", "initializeFilters", "()V", "destroy", "trackFilterPageLoad", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAnalytics;", "analytics", "trackFilterClearButtonClick", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAnalytics;)V", "trackFilterCancelButtonClick", "trackFilterApplyButtonClick", "", "trackOnFiltersApplied", "(Ljava/util/List;)V", "trackFiltersStateChange", "Lvt3/b;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/CompositeFilterOptions;", "getCompositeFilterOptions", "()Lvt3/b;", "compositeFilterOptions", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/SelectedOptionDetails;", "getFiltersApplied", "filtersApplied", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface FilterViewModel {

    /* compiled from: FilterViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void trackFilterApplyButtonClick$default(FilterViewModel filterViewModel, FilterAnalytics filterAnalytics, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackFilterApplyButtonClick");
            }
            if ((i14 & 1) != 0) {
                filterAnalytics = null;
            }
            filterViewModel.trackFilterApplyButtonClick(filterAnalytics);
        }

        public static /* synthetic */ void trackFilterCancelButtonClick$default(FilterViewModel filterViewModel, FilterAnalytics filterAnalytics, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackFilterCancelButtonClick");
            }
            if ((i14 & 1) != 0) {
                filterAnalytics = null;
            }
            filterViewModel.trackFilterCancelButtonClick(filterAnalytics);
        }

        public static /* synthetic */ void trackFilterClearButtonClick$default(FilterViewModel filterViewModel, FilterAnalytics filterAnalytics, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackFilterClearButtonClick");
            }
            if ((i14 & 1) != 0) {
                filterAnalytics = null;
            }
            filterViewModel.trackFilterClearButtonClick(filterAnalytics);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void trackOnFiltersApplied$default(FilterViewModel filterViewModel, List list, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackOnFiltersApplied");
            }
            if ((i14 & 1) != 0) {
                list = C41063f.m123527n();
            }
            filterViewModel.trackOnFiltersApplied(list);
        }
    }

    void destroy();

    @NotNull
    C78332b<CompositeFilterOptions> getCompositeFilterOptions();

    @NotNull
    C78332b<List<SelectedOptionDetails>> getFiltersApplied();

    void initializeFilters();

    void trackFilterApplyButtonClick(FilterAnalytics analytics);

    void trackFilterCancelButtonClick(FilterAnalytics analytics);

    void trackFilterClearButtonClick(FilterAnalytics analytics);

    void trackFilterPageLoad();

    void trackFiltersStateChange(@NotNull FilterAnalytics analytics);

    void trackOnFiltersApplied(@NotNull List<FilterAnalytics> analytics);
}
