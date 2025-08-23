package com.expedia.p125lx.mapper;

import com.expedia.bookings.androidcommon.filters.utils.ShoppingFilterUtil;
import com.expedia.bookings.androidcommon.filters.viewmodel.ShoppingSortAndFilterValue;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.p125lx.common.LXFilterSelection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p431mf.AndroidActivityResultsActivitySearchQuery;
import p813zj.ShoppingSortAndFilters;
import p813zj.UiFloatingActionButton;

/* compiled from: LXResultsMapper.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\r\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\b\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\b\u0010\u001bR\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lcom/expedia/lx/mapper/LXResultsMapperImpl;", "Lcom/expedia/lx/mapper/LXResultsMapper;", "<init>", "()V", "", "saveUniversalFiltersAppliedToSearch", "Lmf/d$d;", ReqResponseLog.KEY_RESPONSE, "searchResponse", "(Lmf/d$d;)V", "", "Lcom/expedia/lx/common/LXFilterSelection;", "filters", "setNewFiltersApplied", "(Ljava/util/List;)V", "Lzj/cb;", "getUniversalFilters", "()Lzj/cb;", "getNewFiltersApplied", "()Ljava/util/List;", "", "getAppliedFilterCount", "()I", "reset", "", "areNewFiltersApplied", "()Z", "Lmf/d$d;", "newFiltersApplied", "Ljava/util/List;", "filtersAppliedToSearch", "appliedFilterCount", "I", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes13.dex */
public final class LXResultsMapperImpl implements LXResultsMapper {
    public static final int $stable = 8;
    private int appliedFilterCount;
    private List<LXFilterSelection> filtersAppliedToSearch;

    @NotNull
    private List<LXFilterSelection> newFiltersApplied = C41063f.m123527n();
    private AndroidActivityResultsActivitySearchQuery.ActivitySearch searchResponse;

    private final void saveUniversalFiltersAppliedToSearch() {
        ShoppingSortAndFilters.RevealAction revealAction;
        UiFloatingActionButton uiFloatingActionButton;
        Integer badge;
        ShoppingSortAndFilters universalFilters = getUniversalFilters();
        this.appliedFilterCount = (universalFilters == null || (revealAction = universalFilters.getRevealAction()) == null || (uiFloatingActionButton = revealAction.getUiFloatingActionButton()) == null || (badge = uiFloatingActionButton.getBadge()) == null) ? 0 : badge.intValue();
        List<ShoppingSortAndFilterValue> appliedSortAndFiltersFromResponse = ShoppingFilterUtil.INSTANCE.getAppliedSortAndFiltersFromResponse(getUniversalFilters());
        ArrayList arrayList = new ArrayList(C41064g.m123540y(appliedSortAndFiltersFromResponse, 10));
        for (ShoppingSortAndFilterValue shoppingSortAndFilterValue : appliedSortAndFiltersFromResponse) {
            arrayList.add(new LXFilterSelection(shoppingSortAndFilterValue.getId(), shoppingSortAndFilterValue.getValue()));
        }
        this.filtersAppliedToSearch = arrayList;
    }

    @Override // com.expedia.p125lx.mapper.LXResultsMapper
    public boolean areNewFiltersApplied() {
        int size = this.newFiltersApplied.size();
        List<LXFilterSelection> list = this.filtersAppliedToSearch;
        if (list == null) {
            Intrinsics.m123828w("filtersAppliedToSearch");
            list = null;
        }
        if (size != list.size()) {
            return true;
        }
        List<LXFilterSelection> list2 = this.newFiltersApplied;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        for (LXFilterSelection lXFilterSelection : list2) {
            List<LXFilterSelection> list3 = this.filtersAppliedToSearch;
            if (list3 == null) {
                Intrinsics.m123828w("filtersAppliedToSearch");
                list3 = null;
            }
            if (!list3.contains(lXFilterSelection)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.expedia.p125lx.mapper.LXResultsMapper
    public int getAppliedFilterCount() {
        return this.appliedFilterCount;
    }

    @Override // com.expedia.p125lx.mapper.LXResultsMapper
    @NotNull
    public List<LXFilterSelection> getNewFiltersApplied() {
        return this.newFiltersApplied;
    }

    @Override // com.expedia.p125lx.mapper.LXResultsMapper
    public ShoppingSortAndFilters getUniversalFilters() {
        AndroidActivityResultsActivitySearchQuery.ActivitySearch activitySearch = this.searchResponse;
        if (activitySearch == null) {
            Intrinsics.m123828w("searchResponse");
            activitySearch = null;
        }
        AndroidActivityResultsActivitySearchQuery.UniversalSortAndFilter universalSortAndFilter = activitySearch.getUniversalSortAndFilter();
        if (universalSortAndFilter != null) {
            return universalSortAndFilter.getShoppingSortAndFilters();
        }
        return null;
    }

    @Override // com.expedia.p125lx.mapper.LXResultsMapper
    public void reset() {
        this.newFiltersApplied = C41063f.m123527n();
        this.appliedFilterCount = 0;
    }

    @Override // com.expedia.p125lx.mapper.LXResultsMapper
    public void searchResponse(@NotNull AndroidActivityResultsActivitySearchQuery.ActivitySearch response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.m164097a().isEmpty()) {
            return;
        }
        this.searchResponse = response;
        saveUniversalFiltersAppliedToSearch();
    }

    @Override // com.expedia.p125lx.mapper.LXResultsMapper
    public void setNewFiltersApplied(@NotNull List<LXFilterSelection> filters) {
        Intrinsics.checkNotNullParameter(filters, "filters");
        this.newFiltersApplied = filters;
    }
}
