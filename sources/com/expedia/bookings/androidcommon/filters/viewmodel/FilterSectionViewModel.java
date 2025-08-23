package com.expedia.bookings.androidcommon.filters.viewmodel;

import com.expedia.util.Optional;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: FilterSectionViewModel.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003RI\u0010\n\u001a4\u00120\u0012.\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007 \t*\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0018\u00010\u00050\u00050\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR%\u0010\u000f\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\u000e0\u000e0\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u0010\u0010\rR%\u0010\u0011\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\u000e0\u000e0\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0012\u0010\rR%\u0010\u0014\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\u00130\u00130\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u000b\u001a\u0004\b\u0015\u0010\rR5\u0010\u0018\u001a \u0012\u001c\u0012\u001a\u0012\u0006\b\u0001\u0012\u00020\u0017 \t*\f\u0012\u0006\b\u0001\u0012\u00020\u0017\u0018\u00010\u00160\u00160\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u000b\u001a\u0004\b\u0019\u0010\rR%\u0010\u001b\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\u001a0\u001a0\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u000b\u001a\u0004\b\u001c\u0010\rR%\u0010\u001e\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\u001d0\u001d0\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u000b\u001a\u0004\b\u001f\u0010\rR%\u0010 \u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\u00170\u00170\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u000b\u001a\u0004\b!\u0010\rR\u0017\u0010\"\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterSectionViewModel;", "", "<init>", "()V", "Lvt3/b;", "Lkotlin/Pair;", "", "", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/SelectedOptionDetails;", "kotlin.jvm.PlatformType", "filterSectionState", "Lvt3/b;", "getFilterSectionState", "()Lvt3/b;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterState;", "filterStateChange", "getFilterStateChange", "otherFilterStateChange", "getOtherFilterStateChange", "", "setSelections", "getSetSelections", "Lcom/expedia/util/Optional;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAnalytics;", "clearFilter", "getClearFilter", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterOptions;", "filterFieldClick", "getFilterFieldClick", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/SelectedSuggestion;", "searchSuggestion", "getSearchSuggestion", "analyticsSubject", "getAnalyticsSubject", "sectionId", "I", "getSectionId", "()I", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class FilterSectionViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<FilterAnalytics> analyticsSubject;

    @NotNull
    private final C78332b<Optional<? extends FilterAnalytics>> clearFilter;

    @NotNull
    private final C78332b<FilterOptions> filterFieldClick;

    @NotNull
    private final C78332b<Pair<Integer, List<SelectedOptionDetails>>> filterSectionState;

    @NotNull
    private final C78332b<FilterState> filterStateChange;

    @NotNull
    private final C78332b<FilterState> otherFilterStateChange;

    @NotNull
    private final C78332b<SelectedSuggestion> searchSuggestion;
    private final int sectionId;

    @NotNull
    private final C78332b<Unit> setSelections;

    public FilterSectionViewModel() {
        C78332b<Pair<Integer, List<SelectedOptionDetails>>> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.filterSectionState = c78332bM246056c;
        C78332b<FilterState> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.filterStateChange = c78332bM246056c2;
        C78332b<FilterState> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.otherFilterStateChange = c78332bM246056c3;
        C78332b<Unit> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.setSelections = c78332bM246056c4;
        C78332b<Optional<? extends FilterAnalytics>> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.clearFilter = c78332bM246056c5;
        C78332b<FilterOptions> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.filterFieldClick = c78332bM246056c6;
        C78332b<SelectedSuggestion> c78332bM246056c7 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c7, "create(...)");
        this.searchSuggestion = c78332bM246056c7;
        C78332b<FilterAnalytics> c78332bM246056c8 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c8, "create(...)");
        this.analyticsSubject = c78332bM246056c8;
        this.sectionId = Random.INSTANCE.mo123907d();
    }

    @NotNull
    public final C78332b<FilterAnalytics> getAnalyticsSubject() {
        return this.analyticsSubject;
    }

    @NotNull
    public final C78332b<Optional<? extends FilterAnalytics>> getClearFilter() {
        return this.clearFilter;
    }

    @NotNull
    public final C78332b<FilterOptions> getFilterFieldClick() {
        return this.filterFieldClick;
    }

    @NotNull
    public final C78332b<Pair<Integer, List<SelectedOptionDetails>>> getFilterSectionState() {
        return this.filterSectionState;
    }

    @NotNull
    public final C78332b<FilterState> getFilterStateChange() {
        return this.filterStateChange;
    }

    @NotNull
    public final C78332b<FilterState> getOtherFilterStateChange() {
        return this.otherFilterStateChange;
    }

    @NotNull
    public final C78332b<SelectedSuggestion> getSearchSuggestion() {
        return this.searchSuggestion;
    }

    public final int getSectionId() {
        return this.sectionId;
    }

    @NotNull
    public final C78332b<Unit> getSetSelections() {
        return this.setSelections;
    }
}
