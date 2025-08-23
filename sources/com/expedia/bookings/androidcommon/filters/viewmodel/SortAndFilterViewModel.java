package com.expedia.bookings.androidcommon.filters.viewmodel;

import com.expedia.android.design.C9671R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.util.Optional;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41068k;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: SortAndFilterViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\t¢\u0006\u0004\b\u000e\u0010\fJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R%\u0010\u001a\u001a\u0010\u0012\f\u0012\n \u0019*\u0004\u0018\u00010\u00180\u00180\u00178\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dRI\u0010 \u001a4\u00120\u0012.\u0012\u0004\u0012\u00020\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t \u0019*\u0016\u0012\u0004\u0012\u00020\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0018\u00010\u001e0\u001e0\u00178\u0006¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\u001dR%\u0010#\u001a\u0010\u0012\f\u0012\n \u0019*\u0004\u0018\u00010\"0\"0\u00178\u0006¢\u0006\f\n\u0004\b#\u0010\u001b\u001a\u0004\b$\u0010\u001dR%\u0010&\u001a\u0010\u0012\f\u0012\n \u0019*\u0004\u0018\u00010%0%0\u00178\u0006¢\u0006\f\n\u0004\b&\u0010\u001b\u001a\u0004\b'\u0010\u001dR%\u0010(\u001a\u0010\u0012\f\u0012\n \u0019*\u0004\u0018\u00010\r0\r0\u00178\u0006¢\u0006\f\n\u0004\b(\u0010\u001b\u001a\u0004\b)\u0010\u001dR%\u0010+\u001a\u0010\u0012\f\u0012\n \u0019*\u0004\u0018\u00010*0*0\u00178\u0006¢\u0006\f\n\u0004\b+\u0010\u001b\u001a\u0004\b,\u0010\u001dR5\u0010.\u001a \u0012\u001c\u0012\u001a\u0012\u0006\b\u0001\u0012\u00020\r \u0019*\f\u0012\u0006\b\u0001\u0012\u00020\r\u0018\u00010-0-0\u00178\u0006¢\u0006\f\n\u0004\b.\u0010\u001b\u001a\u0004\b/\u0010\u001dR5\u00100\u001a \u0012\u001c\u0012\u001a\u0012\u0006\b\u0001\u0012\u00020\r \u0019*\f\u0012\u0006\b\u0001\u0012\u00020\r\u0018\u00010-0-0\u00178\u0006¢\u0006\f\n\u0004\b0\u0010\u001b\u001a\u0004\b1\u0010\u001dR%\u00102\u001a\u0010\u0012\f\u0012\n \u0019*\u0004\u0018\u00010\u00060\u00060\u00178\u0006¢\u0006\f\n\u0004\b2\u0010\u001b\u001a\u0004\b2\u0010\u001dR5\u00103\u001a \u0012\u001c\u0012\u001a\u0012\u0006\b\u0001\u0012\u00020\r \u0019*\f\u0012\u0006\b\u0001\u0012\u00020\r\u0018\u00010-0-0\u00178\u0006¢\u0006\f\n\u0004\b3\u0010\u001b\u001a\u0004\b4\u0010\u001dR\u0017\u00106\u001a\u0002058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R&\u0010;\u001a\u0014\u0012\u0004\u0012\u00020\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006="}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/viewmodel/SortAndFilterViewModel;", "", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "", "areNonDefaultOptionsApplied", "()Z", "", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/SelectedOptionDetails;", "getSelectedFilterOptions", "()Ljava/util/List;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAnalytics;", "getAnalyticsOnFiltersApplied", "", "dispose", "()V", "", "title", "getNavIconContentDescription", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lvt3/b;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/CompositeFilterOptions;", "kotlin.jvm.PlatformType", "compositeFilterOptions", "Lvt3/b;", "getCompositeFilterOptions", "()Lvt3/b;", "Lkotlin/Pair;", "", "filterSectionState", "getFilterSectionState", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/SelectedSuggestion;", "suggestionSelectedSubject", "getSuggestionSelectedSubject", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterState;", "filterStateChange", "getFilterStateChange", "analyticsSubject", "getAnalyticsSubject", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterOptions;", "filterFieldClick", "getFilterFieldClick", "Lcom/expedia/util/Optional;", "doneButtonClick", "getDoneButtonClick", "clearButtonClick", "getClearButtonClick", "isClearButtonEnabled", "cancelButtonClick", "getCancelButtonClick", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "", "filterSelectionsMap", "Ljava/util/Map;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class SortAndFilterViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<FilterAnalytics> analyticsSubject;

    @NotNull
    private final C78332b<Optional<? extends FilterAnalytics>> cancelButtonClick;

    @NotNull
    private final C78332b<Optional<? extends FilterAnalytics>> clearButtonClick;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final C78332b<CompositeFilterOptions> compositeFilterOptions;

    @NotNull
    private final C78332b<Optional<? extends FilterAnalytics>> doneButtonClick;

    @NotNull
    private final C78332b<FilterOptions> filterFieldClick;

    @NotNull
    private final C78332b<Pair<Integer, List<SelectedOptionDetails>>> filterSectionState;

    @NotNull
    private final Map<Integer, List<SelectedOptionDetails>> filterSelectionsMap;

    @NotNull
    private final C78332b<FilterState> filterStateChange;

    @NotNull
    private final C78332b<Boolean> isClearButtonEnabled;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final C78332b<SelectedSuggestion> suggestionSelectedSubject;

    public SortAndFilterViewModel(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.stringSource = stringSource;
        C78332b<CompositeFilterOptions> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.compositeFilterOptions = c78332bM246056c;
        C78332b<Pair<Integer, List<SelectedOptionDetails>>> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.filterSectionState = c78332bM246056c2;
        C78332b<SelectedSuggestion> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.suggestionSelectedSubject = c78332bM246056c3;
        C78332b<FilterState> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.filterStateChange = c78332bM246056c4;
        C78332b<FilterAnalytics> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.analyticsSubject = c78332bM246056c5;
        C78332b<FilterOptions> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.filterFieldClick = c78332bM246056c6;
        C78332b<Optional<? extends FilterAnalytics>> c78332bM246056c7 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c7, "create(...)");
        this.doneButtonClick = c78332bM246056c7;
        C78332b<Optional<? extends FilterAnalytics>> c78332bM246056c8 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c8, "create(...)");
        this.clearButtonClick = c78332bM246056c8;
        C78332b<Boolean> c78332bM246056c9 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c9, "create(...)");
        this.isClearButtonEnabled = c78332bM246056c9;
        C78332b<Optional<? extends FilterAnalytics>> c78332bM246056c10 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c10, "create(...)");
        this.cancelButtonClick = c78332bM246056c10;
        C83961b c83961b = new C83961b();
        this.compositeDisposable = c83961b;
        this.filterSelectionsMap = new LinkedHashMap();
        InterfaceC83962c interfaceC83962cSubscribe = c78332bM246056c2.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Pair<Integer, ? extends List<SelectedOptionDetails>> pair) {
                int iIntValue = pair.m122967a().intValue();
                List<SelectedOptionDetails> listM122968b = pair.m122968b();
                SortAndFilterViewModel.this.filterSelectionsMap.put(Integer.valueOf(iIntValue), listM122968b);
                SortAndFilterViewModel.this.isClearButtonEnabled().onNext(Boolean.valueOf(SortAndFilterViewModel.this.areNonDefaultOptionsApplied()));
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, c83961b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean areNonDefaultOptionsApplied() {
        List<SelectedOptionDetails> selectedFilterOptions = getSelectedFilterOptions();
        if ((selectedFilterOptions instanceof Collection) && selectedFilterOptions.isEmpty()) {
            return false;
        }
        for (SelectedOptionDetails selectedOptionDetails : selectedFilterOptions) {
            if (!selectedOptionDetails.getDefault() && (!(selectedOptionDetails.getValue() instanceof ShoppingSortAndFilterValue) || !StringsKt.m130339n0(((ShoppingSortAndFilterValue) selectedOptionDetails.getValue()).getValue()))) {
                return true;
            }
        }
        return false;
    }

    public final void dispose() {
        this.compositeDisposable.dispose();
    }

    @NotNull
    public final List<FilterAnalytics> getAnalyticsOnFiltersApplied() {
        List<SelectedOptionDetails> selectedFilterOptions = getSelectedFilterOptions();
        ArrayList arrayList = new ArrayList();
        for (Object obj : selectedFilterOptions) {
            SelectedOptionDetails selectedOptionDetails = (SelectedOptionDetails) obj;
            if (selectedOptionDetails.getFireTrackingOnFiltersApplied() && (selectedOptionDetails.getValue() instanceof ShoppingSortAndFilterValue) && !StringsKt.m130339n0(((ShoppingSortAndFilterValue) selectedOptionDetails.getValue()).getValue())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            FilterAnalytics analytics = ((SelectedOptionDetails) it.next()).getAnalytics();
            if (analytics != null) {
                arrayList2.add(analytics);
            }
        }
        return arrayList2;
    }

    @NotNull
    public final C78332b<FilterAnalytics> getAnalyticsSubject() {
        return this.analyticsSubject;
    }

    @NotNull
    public final C78332b<Optional<? extends FilterAnalytics>> getCancelButtonClick() {
        return this.cancelButtonClick;
    }

    @NotNull
    public final C78332b<Optional<? extends FilterAnalytics>> getClearButtonClick() {
        return this.clearButtonClick;
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @NotNull
    public final C78332b<CompositeFilterOptions> getCompositeFilterOptions() {
        return this.compositeFilterOptions;
    }

    @NotNull
    public final C78332b<Optional<? extends FilterAnalytics>> getDoneButtonClick() {
        return this.doneButtonClick;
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
    public final String getNavIconContentDescription(String title) {
        if (title == null) {
            title = this.stringSource.fetch(C10001R.string.sort_and_filter);
        }
        return this.stringSource.fetchWithPhrase(C9671R.string.toolbar_nav_icon_close_cont_desc_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("toolbar_title", title)));
    }

    @NotNull
    public final List<SelectedOptionDetails> getSelectedFilterOptions() {
        Map<Integer, List<SelectedOptionDetails>> map = this.filterSelectionsMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Integer, List<SelectedOptionDetails>> entry : map.entrySet()) {
            if (!entry.getValue().isEmpty()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            C41068k.m123544E(arrayList, (Iterable) ((Map.Entry) it.next()).getValue());
        }
        return arrayList;
    }

    @NotNull
    public final C78332b<SelectedSuggestion> getSuggestionSelectedSubject() {
        return this.suggestionSelectedSubject;
    }

    @NotNull
    public final C78332b<Boolean> isClearButtonEnabled() {
        return this.isClearButtonEnabled;
    }
}
