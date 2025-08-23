package com.expedia.search.p140ui.startsearch;

import androidx.view.AbstractC4086d1;
import aw3.InterfaceC5604i;
import com.expedia.search.p141vo.StartSearchState;
import com.expedia.search.performance.SearchKeyComponents;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: StartSearchViewModel.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/search/ui/startsearch/StartSearchViewModel;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", "forceRefresh", "fromPullRefresh", "", "refresh", "(ZZ)V", "Lcom/expedia/search/performance/SearchKeyComponents$SearchScreen;", "searchScreen", "startSearchPerformanceTracker", "(Lcom/expedia/search/performance/SearchKeyComponents$SearchScreen;)V", "Law3/i;", "Lcom/expedia/search/vo/StartSearchState;", "getState", "()Law3/i;", "state", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public abstract class StartSearchViewModel extends AbstractC4086d1 {
    public static final int $stable = 0;

    public static /* synthetic */ void refresh$default(StartSearchViewModel startSearchViewModel, boolean z14, boolean z15, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refresh");
        }
        if ((i14 & 2) != 0) {
            z15 = false;
        }
        startSearchViewModel.refresh(z14, z15);
    }

    @NotNull
    public abstract InterfaceC5604i<StartSearchState> getState();

    public abstract void refresh(boolean forceRefresh, boolean fromPullRefresh);

    public abstract void startSearchPerformanceTracker(@NotNull SearchKeyComponents.SearchScreen searchScreen);
}
